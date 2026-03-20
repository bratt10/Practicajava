import java.util.Scanner;
public class PiedraPapeloTigeras{
    public static void main(String[] args) {
        //JUEGO PIEDRA PAPEL O TIJERAS 
        Scanner entrada = new Scanner(System.in);
        int opcion;
        String [] juego = {"Piedra","Papel","Tigera"};
        System.out.println("Por favor elija una opcion: \n1. Piedra \n2. Papel \n3. Tigera");
        System.out.print("Ingrese opcion: ");
        opcion=entrada.nextInt()-1;
        int indice = (int)(Math.random()*juego.length);
        System.out.println("La computadora eligió: " + juego[indice]);
        if (opcion==indice) {
            System.out.println("Empate");
        }        
        else if (opcion==0 && indice==2 || opcion==1 && indice==0 || opcion==2 && indice==1 ){
            System.out.println("GANASTE");
        }
        else{
            System.out.println("Gano la computadora");
        entrada.close();
    }
    }
}