public class matriz5ejemplo2 {
    public static void main(String[] args) {
        int matriz [] []=new int[7][7];
        for(int i=6;i>=0;i--){
            for(int j=6;j>=0;j--){
                if (i+j==6) {
                    matriz[i][j]=1;
                }
            System.out.print(matriz[i][j]);
            }
            System.out.println("");
        }
    }
    
}
