public class CalculadoraAreas {
 public static double areaCuadrado(double lado) {
 return lado * lado;
 }
 public static double areaTriangulo(double base, double altura) {
 return (base * altura) / 2.0;
 }
 public static double areaCirculo(double radio) {
 return Math.PI * Math.pow(radio, 2);
 }
}
