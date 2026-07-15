public class Computer {

    double caculatePrice(double basePrice) {
        return basePrice;
    }

    double caculatePrice(double basePrice, double tax) {
        double finalPrice = basePrice + basePrice * tax / 100;
        return finalPrice;
    }

    double caculatePrice(double basePrice, double tax, double discount) {
        double finalPrince = basePrice + basePrice * tax / 100 - basePrice * discount / 100;
        return finalPrince;
    }
}
