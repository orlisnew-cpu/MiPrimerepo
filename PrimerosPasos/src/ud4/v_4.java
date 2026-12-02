package ud4;

public class v_4 {
//	4. Encuentra el mayor y el menor valor de la matriz, indicando su posición (fila y
//	columna).
//	Matriz:
//	7 2 9
//	4 1 6
//	Resultado:
//	Máximo: 9 (fila 0, columna 2)
//	Mínimo: 1 (fila 1, columna 1)
	public static void main(String[] args) {
		int encu[][] = { { 77, 2, 9 }, { 4, 10, 6 } };
		int mayor = encu[0][0], menor = encu[0][0], auxi = 0, auxj = 0, auxi2 = 0, auxj2 = 0;
		for (int i = 0; i < encu.length; i++) {
			for (int j = 0; j < encu[i].length; j++) {
				if (encu[i][j] > mayor) {
					mayor = encu[i][j];
					auxi = i;
					auxj = j;
				}
				if (encu[i][j] < menor) {
					menor = encu[i][j];
					auxi2 = i;
					auxj2 = j;
				}
			}
		}
		System.out.println("Maximo " + mayor + " -- fila " + auxi + "columna " + auxj);
		System.out.println("Minimo " + menor + " -- fila " + auxi2 + "columna " + auxj2);
	}
}
