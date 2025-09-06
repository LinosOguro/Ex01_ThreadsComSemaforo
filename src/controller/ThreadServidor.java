package controller;

import java.util.concurrent.Semaphore;

public class ThreadServidor extends Thread {

	private int id;
	private Semaphore semaforo;

	public ThreadServidor(int id, Semaphore semaforo) {
		this.id = id;
		this.semaforo = semaforo;
	}
	
	public void run() {
		int tipo = id % 3;
		
		try {
			if (tipo == 1) {
				for (int i = 1; i < 2; i++) {
					exCalc(200, 1000);
					accessBD(1000);
				}
			} else if (tipo == 2) {
				for (int i = 1; i < 3; i++) {
					exCalc(500, 1500);
					accessBD(1500);
				}
			} else {
				for (int i = 1; i < 3; i++) {
					exCalc(1000, 2000);
					accessBD(1500);
				}
			}
			
			log("Finalizou execução.");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void exCalc(int min, int max) throws InterruptedException {
		int tempo = (int)(min + (Math.random() * (max - min)));
		log("Realizando cálculos por " + tempo + "ms...");
		sleep(tempo);
	}
	
	private void accessBD(int tempo) throws InterruptedException {
		semaforo.acquire();
		log("ACESSANDO BANCO DE DADOS...");
		sleep(tempo);
		log("BANCO DE DADOS liberado.");
		semaforo.release();
	}
	
	private void log(String msg) {
		System.out.println("Thread " + id + " >>> " + msg);
	}
}
