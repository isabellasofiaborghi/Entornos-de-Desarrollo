
/*
*
*@author IsabellaB
*
*/
public class CalculadoraDivisas {
 public static final double TASA_DOLAR = 1.08;
 public static final double TASA_LIBRA = 0.85;
 public static final double TASA_YEN = 165.00;
 public static double eurosADolares(double euros) {
 return euros * TASA_DOLAR;
 }
 public static double eurosALibras(double euros) {
 return euros * TASA_LIBRA;
 }
 public static double eurosAYenes(double euros) {
 return euros * TASA_YEN;
 }
}
