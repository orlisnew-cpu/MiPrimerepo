package ud4;

public class iv_10C {
//	. Crea un array de 10 enteros. Reorganiza sus elementos para que todos los
//	pares aparezcan al principio y los impares al final.
//	Original: [3, 8, 5, 2, 7, 4]
//	Resultado: [8, 2, 4, 3, 5, 7]
//	No es necesario mantener el orden original
	public static void main(String[] args) {

		int par[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
		int posi = 0, aux = 0;
		for (int i = 0; i < par.length; i++) {
			if (par[i] % 2 == 0) {
				aux = par[i];
				par[i] = par[posi];
				par[posi] = aux;

				posi++;
			}

		}

		for (int i = 0; i < par.length; i++) {
			System.out.print(par[i] + " ");
		}

	}
}
