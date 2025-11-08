package design.structural;
class Celsius{
    private int temperature;

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
}
class Fahrenheit{
    private int temperature;

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
}

interface Adapter{
    int getTemperature();
}

class CelsiusToFahrenAdapter implements Adapter{

    int cnvtemperature;
    CelsiusToFahrenAdapter(Celsius celsiusTemperature){
         cnvtemperature=cnvTemperature(celsiusTemperature.getTemperature());
    }

    @Override
    public int getTemperature() {
        return cnvtemperature;
    }

    private int cnvTemperature(int temperature) {
        return 32+(9*temperature)/5;
    }
}


public class AdapterDemo {
    public static void main(String[] args) {
        Celsius celsius=new Celsius();
        celsius.setTemperature(40);
        System.out.println("Celsius"+celsius.getTemperature());
        Fahrenheit fahrenheit=new Fahrenheit();
        fahrenheit.setTemperature(100);
        System.out.println("Fahrenheit"+fahrenheit.getTemperature());
        CelsiusToFahrenAdapter celsiusToFahrenAdapter=new CelsiusToFahrenAdapter(celsius);
        System.out.println(celsiusToFahrenAdapter.getTemperature());
    }

}
