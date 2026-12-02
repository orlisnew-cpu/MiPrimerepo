package ud4;

public class v_7 {
//	Muestra la suma de cada columna.
//	Matriz:
//	1 2 3
//	4 5 6
//	Resultado:
//	Columna 0: 5
//	Columna 1: 7
//	Columna 2: 9
	
	public static void main(String[] args) {
		int colum[][]=new int[2][3];
		int valor=1, suma=0;
		for (int i =0;i<colum.length;i++) {
			for(int j=0;j<colum[i].length;j++) {
				colum[i][j]=valor;
				valor++;
				suma=suma+colum[i][j];
			}
			System.out.println(suma);
			suma=0;
		}
		
		
		for(int i =0;i<colum.length;i++) {
			for(int j =0;j<colum[i].length;j++) {
				System.out.print(colum[i][j]+ "  ");
			}
			
		}
	}

}
