package ud4;

import java.util.Scanner;

public class v_3 {
//	3. Calcula la suma de todos los elementos de la matriz.
//	Matriz:
//	1 2 3
//	4 5 6
//	Resultado: 21
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int alva[][]=new int[2][3];
		 int suma=1,valor=0;
		for (int i =0;i<alva.length;i++) {
			for(int j=0;j<alva[i].length;j++) {
				alva[i][j]=suma;
						suma++;
						valor=valor+alva[i][j];
						System.out.print(alva[i][j]+"  ");
			}
			System.out.println();
		}
		
	System.out.println(valor);
	
	
	}
}
