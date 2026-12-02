package ud4;

public class v_4 {
//	4. Encuentra el mayor y el menor valor de la matriz, indicando su posición (fila y
//			columna).
//			Matriz:
//			7 2 9
//			4 1 6
//			Resultado:
//			Máximo: 9 (fila 0, columna 2)
//			Mínimo: 1 (fila 1, columna 1)
	
	public static void main(String[] args) {
		int compa[][]=new int [2][3];
		int max=compa[0][0], min=compa[0][0];
		for(int i=0;i<compa.length;i++) {
			for(int j=0;j<compa[i].length;j++) {
				compa[i][j]=(int)(1+ Math.random()* (100 - 1 +1));
				System.out.print(compa[i][j]+" ");
			}
			
		}
		
		for(int i =0;i<compa.length;i++) {
			for(int j =0;j<compa[i].length;j++) {
				if(compa[i][j]>max) {
					max=compa[i][j];
				}
				if(compa[i][j]<min) {
					min=compa[i][j];
				}
				
				
			}
			
		}
		
		}
		
	}
}
