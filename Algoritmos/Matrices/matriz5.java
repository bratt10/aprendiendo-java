
public class matriz5 {
   public static void main(String[] args) {
    int matriz [] []=new int[7][7]; //creamos matriz
    for(int i=0;i<matriz.length;i++){
        for(int j=0;j<matriz.length;j++){   //se corre la matriz i corre filas y j columans
            if (i==j) { //decimos si la posicion i es igual a la de j
                matriz[i][j]=1; //si esto se cumple se cambia el valor por 1
            }
        System.out.print(matriz[i][j]); //se imprime la matriz ya cambiada el valor
        }
    System.out.println("");        //espacio entre lineas
    }
   } 
}
