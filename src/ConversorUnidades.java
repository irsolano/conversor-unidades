public class ConversorUnidades {

  private static final double FACTOR_CONVERSION_FAHRENHEIT = 9.0 / 5.0;
  private static final double PUNTO_CONGELACION_FAHRENHEIT = 32.0;

  // Módulo 1 - Ivan Solano (feature/km-a-millas)
  public double convertirKilometrosAMillas(double kilometros) {
    return 0;
  }

  // Módulo 2 - laura Ramirez (feature/celsius-a-fahrenheit)
  public double convertirCelsiusAFahrenheit(double celsius) {
    return (celsius * FACTOR_CONVERSION_FAHRENHEIT) + PUNTO_CONGELACION_FAHRENHEIT;
  }

  // Módulo 3 - Felipe Martinez (feature/kg-a-libras)
    public double convertirKilogramosALibras(double kilogramos) {
        return 0;
    }
    
    // Módulo 4 - Ivan Solano  (feature/cm-a-pulgadas)
    public double convertirCentimetrosAPulgadas(double centimetros) {
    return centimetros * 0.393701;
    }
}
