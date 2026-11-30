package ud4;

public class iv_12 {
//	12.Intercambia los elementos consecutivos de dos en dos.
//	Original: [1, 2, 3, 4, 5, 6]
//	Resultado: [2, 1, 4, 3, 6, 5]
	
	public static void main(String[] args) {
		 int intercambia[]= {1,2,3,4,5,6};
		 int posi=0,suma=0;
		 
		 for (int i =0;i<intercambia .length;i++) {
			 if(intercambia[i]%2!=0) {
				 suma=intercambia[i];
					for(int j=0;j<intercambia.length;j++) {

							if(intercambia[j]%2==0) {
								intercambia[j-1]=intercambia[j];
								suma=intercambia[j];
								intercambia[j+1]=intercambia[i];
								intercambia[j]=suma;
							}
							
							
						}
			 }
		 }
		 

		
		for (int i =0;i<intercambia.length;i++) {
			System.out.print(intercambia[i]);
		}
	}
	
	
}
