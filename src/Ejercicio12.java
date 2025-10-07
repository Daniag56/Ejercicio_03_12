import java.util.Scanner;

public class Ejercicio12 {
    
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        double nota1,notaDeseada,nota2;
       
        System.out.print("Introduce la nota del primer examen: ");
        nota1 = sc.nextDouble();
        System.out.print("¿Que nota quieres sacar en el trimestre?: ");
        notaDeseada = sc.nextDouble();

        nota2 = (notaDeseada - (nota1*0.4))/0.6;

        System.out.printf("Para tener un %.2f en el trimestre necesitaras sacar un %.2f en el segundo examen",notaDeseada,nota2);

        sc.close();
    }
}
