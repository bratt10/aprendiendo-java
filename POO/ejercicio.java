package POO;

public class ejercicio {
    int promedio;
    int numero_mayor;
    int numero_menor;

    public void promedio(int numero1, int numero2, int numero3){
        promedio=(numero1+numero2+numero3)/3;
    }
    public void numero_mayor(int numero1, int numero2, int numero3){
        if (numero1>numero2 && numero1>numero3) {
            numero_mayor=numero1;
        }
        else if (numero2>numero1 && numero2>numero3) {
            numero_mayor=numero2;
        }
        else{
            numero_mayor=numero3;
        }
    }
    public void numero_menor(int numero1, int numero2, int numero3){
        if (numero1<numero2 && numero1<numero3) {
            numero_menor=numero1;
        }
        else if (numero2<numero1 && numero2<numero3) {
            numero_menor=numero2;
        }
        else if(numero3<numero1 && numero3<numero2){
            numero_menor=numero3;
        }
    }
    public void orden(int numero1, int numero2, int numero3){
        int arreglo []={numero1,numero2,numero3};
        int aux = 0;
        for(int i=0;i<arreglo.length-1;i++){
            for(int j=0;j<arreglo.length-1;j++){
                if (arreglo[j]>arreglo[j+1]) {
                    aux=arreglo[j];
                    arreglo[j]=arreglo[j+1];
                    arreglo[j+1]=aux;
                }
            }
        }
    System.out.println("Números ordenados:");
    for (int i = 0; i < arreglo.length; i++) {
        System.out.print(arreglo[i] + " ");
    }
    System.out.println();

        
    }
    public void mostraresultados(){
        System.out.println("El promedio es de: "+promedio);
        System.out.println("El numero mayor es: "+numero_mayor);
        System.out.println("El numero menor es: "+numero_menor);
    }
    
}
