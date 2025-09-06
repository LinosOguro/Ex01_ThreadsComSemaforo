package view;

import java.util.concurrent.Semaphore;

import controller.ThreadServidor;

public class Servidor {
	
	public static void main(String[] args) {
		
		int permissoes = 1;
		int qtdThread = 21;
		Semaphore semaforo = new Semaphore(permissoes);
		for (int id = 0; id < qtdThread; id++) {
			Thread tServ = new ThreadServidor(id, semaforo);
			tServ.start();
		}
	}
}
