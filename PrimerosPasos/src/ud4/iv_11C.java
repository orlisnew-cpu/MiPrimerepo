package ud4;


public class iv_11C {
//	 Crea un array de 10 enteros que contenga algunos ceros. Mueve todos los
//	 ceros al final sin perder ningún otro valor.
//	 Original: [0, 3, 0, 5, 2, 0, 8]
//	 Resultado: [3, 5, 2, 8, 0, 0, 0]
	public static void main(String[] args) {
		int ceros[]= {1,2,0,4,0,7,0,0,1};
		int aux=0,posi=0;
		for(int i =0;i<ceros.length;i++) {
			if(ceros[i]!=0) {
					ceros[posi]=ceros[i];
					
					posi++;
					
			}
				
			}
		for(int i =posi;i<ceros.length;i++) {
			ceros[i]=0;
			
		}
		
		for(int i =0;i<ceros.length;i++) {
			System.out.println(ceros[i]);
		}
	}
}
