import java.util.Scanner;

public class MiClase {
    private int edadR = 34; 
    private double altura = 1.65;  
    private char sexoF = 'M';
    private char sexoM = 'F';
    private boolean aprobacion = true;
    private boolean certificado = false;
    private String nombre = "Juan";
    private String saludo = "Hola, cómo estás " + nombre; // Concatenar
    private double nota = 4.5;
    private double calculo;
    
    private int a = 10, b = 3;
    public  void main(String[] args) {
        calculo = a / b;
        System.out.println("El resultado de la división es: " + calculo);
        System.out.println(aprobacion && certificado); // Operador logico And
        System.out.println(aprobacion || certificado); // Operador logico Or

        Scanner sc = new Scanner (System.in);

         /* System.out.print("Como te llamas? ");
         String nombre = sc.nextLine();

         System.out.print("Cuantos años tienes? ");
        int edad = sc.nextInt();

         System.out.println("Hola " + nombre + ", tienes " + edad + " años.");

        System.out.print("Ingresa la altura en metros: ");
        double altura = sc.nextDouble();

        System.out.print("Ingresa la base en metros: ");
        double base = sc.nextDouble();

        Double area = (base * altura) / 2;
        System.out.println("El área del triángulo es: " + area); */

        System.out.print("Nota 1: ");
        double nota1 = sc.nextDouble();

        System.out.print("Nota 2: ");
        double nota2 = sc.nextDouble();

        System.out.print("Nota 3: ");
        double nota3 = sc.nextDouble();

        double promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("Tu promedio quedo en " + promedio);

        if (promedio >= 90){
            System.out.print("Tu resultado es Excelente");
        } else if (promedio >= 70){
            System.out.print("Tu resultado es bueno");
        } else if (promedio >= 60){
            System.out.print("Tu resultado es Aprobado");
        }  else {
            System.out.print("Tu resultado es Reprobado");
        }
        sc.close();

    }
}
