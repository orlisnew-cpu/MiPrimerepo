package ud4;

import java.util.Arrays;
import java.util.Scanner;

public class v_1 {
//	1. Crea una matriz de 3x4 de enteros, introduce los valores por teclado (por filas)
//	y muéstrala en formato de tabla.
//	Valores introducidos: 1 2 3 4 5 6 7 8 9 10 11 12
//	Resultado:
//	1 2 3 4
//	5 6 7 8
//	9 10 11 12
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int valores[][]=new int[3][4];
		int val=1;
		
		for(int i=0;i<valores.length;i++) {
			for(int j=0;j<valores[i].length;j++) {
				
				valores[i][j]=val;
				val++;
			}
		}
		for(int i =0;i<valores.length;i++) {
			 for(int j=0;j<valores[i].length;j++) {
				 System.out.print(valores[i][j]+"	");
				 
			 }
			 System.out.println();
		}
	
	
	}
}
