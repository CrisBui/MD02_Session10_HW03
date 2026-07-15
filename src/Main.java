public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer();
        System.out.println("[Using basePrice only]");
        System.out.printf("Final Price = %.1f\n", computer.caculatePrice(1000.0f));
        System.out.println("[Using basePrice + tax]");
        System.out.printf("Final Price = %.1f\n", computer.caculatePrice(1000, 10));
        System.out.println("[Using basePrice + tax + discount]");
        System.out.printf("Final Price = %.1f\n", computer.caculatePrice(1000, 10, 5));
    }
}
