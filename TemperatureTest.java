class Celsius {
    private float temp;

    void setTemp(float t) {
        temp = t;
    }

    float toFahrenheit() {
        return (temp * 9 / 5) + 32;
    }
}

class Fahrenheit {
    private float temp;

    void setTemp(float t) {
        temp = t;
    }

    float toCelsius() {
        return (temp - 32) * 5 / 9;
    }
}

 public class TemperatureTest {
    public static void main(String[] args) {
        Celsius c = new Celsius();
        Fahrenheit f = new Fahrenheit();

        c.setTemp(25);
        System.out.println("25°C in Fahrenheit = " + c.toFahrenheit());

        f.setTemp(80);
        System.out.println("77°F in Celsius = " + f.toCelsius());
    }
}