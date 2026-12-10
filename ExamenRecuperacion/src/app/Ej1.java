package app;

import java.util.Scanner;

public class Ej1 {

	public void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		while(true) {
			int numEquipos = in.nextInt();
			int numGlobos = in.nextInt();
			
			if(numEquipos == 0 && numGlobos == 0) {
				break;
			}
			
			int[] globos = new int[numEquipos+1];
			
			for(int i = 0; i < numGlobos; i++) {
				int equipo = in.nextInt();
				in.nextLine();
				globos[equipo]++;
			}
			
			int ganador = 0;
			int max = 0;
			boolean empate = false;
			
			for(int j = 1; j <= numEquipos; j++) {
				
				if(globos[j] > max) {
					ganador = j;
					max = globos[j];
					empate = false;
				} else if(globos[j] == max) {
					empate = true;
				}
				
			}
			
			if (empate) {
				System.out.println("EMPATE");
			} else {
				System.out.println(ganador);
			}
			
		}
		
		
		
		
	}
	
}
