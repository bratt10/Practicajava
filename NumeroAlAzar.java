import java.util.Scanner;

public class NumeroAlAzar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean validar = false;
        int numero =  (int)(Math.random()*10);
        int intentos = 5;
        do {
            System.out.print("Ingrese un numero: ");
           int numero2=entrada.nextInt();
           if (numero2!=numero) {
            intentos--;
           }
           if (numero2<numero) {
            System.out.println("El numero es mayor");
            System.out.println("Te quedan intentos: "+intentos);
           }
           else if (numero<numero2) {
            System.out.println("El numero es menor ");
            System.out.println("Te quedan intentos: "+intentos);

           }
           else{
            System.out.println("Has encontrado el numero");
            validar=true;

           }

        } while (intentos!=0 && validar==false);
        System.out.println(numero);

    }
    
}
