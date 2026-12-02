package ud4;

public class v_5C {
//	5. Calcula la media aritmética de todos los elementos.
//	Matriz:
//	1 2 3
//	4 5 6
//	Resultado: 3.5
	public static void main(String[] args) {
		double media[][]=new double[2][3];
		double valor=1, suma=0, tamaño=0;
		for (int i =0;i<media.length;i++) {
			for(int j=0;j<media[i].length;j++) {
				media[i][j]=valor;
				valor++;
				suma=suma+media[i][j];
				tamaño++;
			}
			
		}
		suma=suma/tamaño;
		System.out.println("La media aritmetica es: "+ suma);
		
	}
}
