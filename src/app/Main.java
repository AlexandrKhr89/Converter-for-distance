package app;

public class Main {

    private static final double CONV_K  = 1.60934;

    public static void main(String[] args) {
        System.out.println("App for distance converting");
        System.out.println("Version 1.0");

        double miles = 12;
        double kms = 80;

        double kilometers = convMilesToKilometers(miles);
        double milesInKilometers = convKilometersToMiles(miles);

        System.out.println("Result is " + kilometers + " kilometers and " +
                milesInKilometers + " miles");

    }

    private static double convMilesToKilometers(double miles){
        return miles * CONV_K;
    }

    private static double convKilometersToMiles(double kms){
        return kms / CONV_K;
    }
}
