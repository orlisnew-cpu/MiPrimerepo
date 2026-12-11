package ud4;

public class vi_3 {
	//genera la traspuesta de una  matriz(Las filas pasan a ser columnas)
	public static void main(String[] args) {
		int casa[][]=new int [2][3];
		
		int valor=1,aux=0,auxA=0;
		
		
		for (int i=0;i<casa.length;i++) {
			for(int j=0;j<casa[i].length;j++) {
				casa[i][j]=valor;
				System.out.print(casa[i][j]+"	");
				valor++;
				
			}
			System.out.println();
		}
		for(int i=0;i<casa.length;i++) {
			
			aux=i;
			
			for(int j =0;j<casa[aux].length;j++) {
				auxA=j;
				casa[i][j]=casa[auxA	][aux];
				System.out.print(casa[i][j]+"\t");
			}
			System.out.println();
		}
		
		
		
		
	}
}
