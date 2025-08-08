import java.util.Scanner;

public class MultiSinOperador {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        try{
            System.out.println("Ingrese un numero: ");
            double numero = num.nextDouble();
            System.out.println("Ingrese otro numero: ");
            double numero2 = num.nextDouble();

            int a = (int) Math.abs(numero);
            int b = (int) Math.abs(numero2);
            double resultado = 0;
            for (int i = 0; i < b; i++) {
                if (i == 0) {
                    if ((numero < 0 && numero2 > 0) || (numero > 0 && numero2 < 0)) {
                        resultado = -a;
                    } else {
                        resultado = a;
                    }
                } else {
                    resultado += a;
                }
            }
            System.out.println("El resultado de la multiplicación es: " + resultado);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
