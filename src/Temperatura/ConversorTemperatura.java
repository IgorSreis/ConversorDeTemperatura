package Temperatura;

public class ConversorTemperatura {
    private double celsius;
    private double kelvin;
    private double fahrenheit;

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    public double getKelvin() {
        return kelvin;
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return fahrenheit;
    }

    public void conversaoCK() {
        kelvin = celsius + 273.15;
    }

    public void conversaoCF() {
        fahrenheit = (celsius * 1.8) + 32;
    }

    public void conversaoTotal() {
        conversaoCK();
        conversaoCF();
    }

    public void chamada() {
        System.out.println("O valor em Celsius é, " + celsius + ", em fahrenheit é " + fahrenheit + ", em kelvin é " + kelvin);
    }
}
