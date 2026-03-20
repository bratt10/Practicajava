import java.util.Scanner;

public class Juegoavanzado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;
        int contadorpc=0;
        int contador=0;
        String [] pc = {"Piedra","Papel","Tijeras"};
        try {
        do {
        System.out.println("Por favor elija una opcion: \n1. Piedra \n2. Papel \n3. Tigera");
        System.out.print("Ingrese opcion: ");
        opcion = entrada.nextInt() -1;
        if (opcion<4) {
        int indice = (int) (Math.random()*pc.length);
        System.out.println("La computadora escogio "+pc[indice]);
        if(indice==opcion){
            System.out.println("Empate");
        }
        else if(opcion==0 && indice==2 || opcion==1 && indice==0 || opcion == 2 && indice == 1){
            System.out.println("Punto para ti");
            contador++;
        }
        else{
            System.out.println("Punto para la computadora");
            contadorpc++;
        }
        }
        else{
            System.out.println("Ingrese un numero entre 1 y 3 ");
        }
        } while (contador<3 && contadorpc<3);
        if (contador==3) {
            System.out.println("Ganaste");
        }
        else{
            System.out.println("Gano el computador");
        }
        
        } catch (Exception e) {
            System.out.println("Algo salio mal");
        }
        entrada.close();
    }    
}
