
public class metodobuburjaejercicio2 {
    public static void main(String[] args) {
        int [] numero={4,1,3,5,2};
        int aux;
        for(int i=0;i<numero.length-1;i++){
            for(int j=0;j<numero.length-1;j++){
                if (numero[j]>numero[j+1]) {
                    aux = numero[j];
                    numero[j]=numero[j+1];
                    numero[j+1]=aux;
                    
                }
            }
        }
        for(int i=0;i<numero.length;i++){
            System.out.print(numero[i]+" ");
        }
    }
}
