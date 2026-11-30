package ud4;

public class iv_10 {
//	10.Crea un array de 10 enteros. Reorganiza sus elementos para que todos los
//	pares aparezcan al principio y los impares al final.
//	Original: [3, 8, 5, 2, 7, 4]
//	Resultado: [8, 2, 4, 3, 5, 7]
	public static void main(String[] args) {

		int reorga[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		
		 int posi=0;
		
		for (int i = 0; i < reorga.length; i++) {
			
			posi=reorga[i];
			
			
			if (posi % 2 == 0) {
				reorga[i]=posi;
			}
		}
		for (int i =0;i<reorga.length;i++) {
			System.out.println();
		}

	}
}
