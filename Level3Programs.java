import java.util.Scanner;

class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double celsius = input.nextDouble();
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("The " + celsius + " celsius is " + fahrenheit + " fahrenheit");
    }
}

class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fahrenheit = input.nextDouble();
        double celsius = (fahrenheit - 32) * 5/9;
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsius + " celsius");
    }
}

class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double salary = input.nextDouble();
        double bonus = input.nextDouble();
        double income = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + income);
    }
}

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = input.next();
        String fromCity = input.next();
        String viaCity = input.next();
        String toCity = input.next();

        double distance1 = input.nextDouble();
        double distance2 = input.nextDouble();

        int time1 = input.nextInt();
        int time2 = input.nextInt();

        double totalDistance = distance1 + distance2;
        int totalTime = time1 + time2;

        System.out.println("The Total Distance travelled by " + name + " from " +
                fromCity + " to " + toCity + " via " + viaCity +
                " is " + totalDistance + " km and the Total Time taken is " + totalTime + " minutes");
    }
}

class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);
    }
}

class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = 5000 / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");
    }
}

class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int chocolates = input.nextInt();
        int children = input.nextInt();

        int each = chocolates / children;
        int remaining = chocolates % children;

        System.out.println("The number of chocolates each child gets is " + each +
                " and the number of remaining chocolates are " + remaining);
    }
}

class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        double si = (principal * rate * time) / 100;

        System.out.println("The Simple Interest is " + si +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);
    }
}

class PoundsToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pounds = input.nextDouble();
        double kg = pounds / 2.2;

        System.out.println("The weight of the person in pounds is " + pounds +
                " and in kg is " + kg);
    }
}

class Handshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int handshakes = (n * (n - 1)) / 2;

        System.out.println("The maximum number of handshakes is " + handshakes);
    }
}

class PoundsToKg2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pounds = input.nextDouble();
        double kg = pounds / 2.2;

        System.out.println("The weight of the person in pound is " + pounds +
                " and in kg is " + kg);
    }
}