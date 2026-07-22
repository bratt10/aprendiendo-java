
public class finalmetodoburbuja {
    public static void main(String[] args) {
        int [] arreglo = {10,3,6,1,8,4};
        int aux;
        for(int i=0;i<arreglo.length-1;i++){
            for(int j=0;j<arreglo.length-1;j++){
                if (arreglo[j]>arreglo[j+1]) {
                    aux=arreglo[j];
                    arreglo[j]=arreglo[j+1];
                    arreglo[j+1]=aux;
                }
            }
        }
        for(int i:arreglo){
            System.out.print(i + " ");
        }
        System.out.println("\nDESENCENTE");
        for(int i=arreglo.length-1;i>=0;i--){
            System.out.print(arreglo[i]+" ");
        }
    }
    
}
