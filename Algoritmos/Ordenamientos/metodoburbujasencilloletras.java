
public class metodoburbujasencilloletras {
    public static void main(String[] args) {
        String [] nombre={"Bratt","Maria","Alfonso","Roberto","Maria","Gaby","Andres"};
        String aux;
        for(int i=0;i<nombre.length-1;i++){
           for (int j=0;j<nombre.length-1;j++){
                if (nombre[j].compareTo(nombre[j+1])>0) {
                    aux=nombre[j];
                    nombre[j]=nombre[j+1];
                    nombre[j+1]=aux; 
                }           
        }
        }
        for(String i:nombre){
            System.out.println(i);
        }
    
}
}