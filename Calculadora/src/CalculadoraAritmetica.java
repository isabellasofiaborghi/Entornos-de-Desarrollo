public class CalculadoraAritmetica {
 public static double sumar(double a, double b) {
 return a + b;
 }
 public static double restar(double a, double b) {
 return a - b;
 }
 public static double multiplicar(double a, double b) {
 return a * b;
}
public static double dividir(double a, double b) {
 if (b == 0) {
 throw new IllegalArgumentException("No se puede dividir por cero");
 }
 return a / b;
}
 public static void main(String[] args) {
 System.out.println("Suma: " + sumar(10, 5));
 System.out.println("Resta: " + restar(10, 5));
 }
}
