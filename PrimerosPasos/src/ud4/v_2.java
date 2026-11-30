package ud4;

public class v_2 {
//	2. Crea una matriz de 5x5 con números aleatorios entre 1 y 100 y muéstrala.
//	Resultado (los valores cambian en cada ejecución):
//	47 12 88 3 65
//	91 30 56 74 19
//	 8 62 25 99 40
//	77 14 53 36 82
//	21 68 95 10 59
	public static void main(String[] args) {
		int matriz[][]=new int[5][5];
		for(int i =0;i<matriz.length;i++) {
			for(int j =0;j<matriz[i].length;j++) {
				matriz[i][j]=(int)(Math.random()*(100+1));
				System.out.print(matriz[i][j]+"  ");
			}
			System.out.println();
		}
	}
}
