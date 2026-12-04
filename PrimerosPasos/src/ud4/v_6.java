package ud4;

public class v_6 {
	public static void main(String[] args) {
		int sum[][]=new int [2][3];
		 int valor=1,suma=0;
		 
		 for ( int i=0;i<sum.length;i++) {
			 for(int j=0;j<sum[i].length;j++) {
				 sum[i][j]=valor;
				 valor++;
				System.out.print(sum[i][j]);
				
			 }
			
			 System.out.println();
		 }
		 for ( int i=0;i<sum.length;i++) {
			 for(int j=0;j<sum[i].length;j++) {
				 
				 suma=suma+sum[i][j];
			 }
			 System.out.println("La suma de la fila "+i+ " es"+suma);
			 suma=0;
		 }
		 
		
		 
	}
}
