
public class matrizejerciciofinal {
    public static void main(String[] args) {
        int matriz [] []=new int [7][7];
        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz.length;j++){
                if (i==j) {
                    matriz[i][j]=1;
                }
            }
        }
        for(int i=matriz.length;i>=0;i--){
            for(int j=matriz.length;j>=0;j--){
                if (i+j==6) {
                    matriz[i][j]=1;
                }
            }
        }

        for(int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz.length;j++){
            System.out.print(matriz[i][j]);
            }
            System.out.println(" ");
    }    
    }
}
