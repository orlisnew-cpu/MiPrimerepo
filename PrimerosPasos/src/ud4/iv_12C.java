package ud4;

public class iv_12C {
//	12. Intercambia los elementos consecutivos de dos en dos.
//	Original: [1, 2, 3, 4, 5, 6]
//	Resultado: [2, 1, 4, 3, 6, 5]

	public static void main(String[] args) {
		int inter[] = { 1, 2, 3, 4, 5, 6 };
		int aux = 0;
		for (int i = 0; i < inter.length; i += 2) {
			aux = inter[i];
			inter[i]=inter[i+1];
			inter[i+1]=aux;
			
//			System.out.println(inter[i]);
			
		}
		for (int i =0;i<inter.length;i++) {
					System.out.println(inter[i]);
		}
	}

}
