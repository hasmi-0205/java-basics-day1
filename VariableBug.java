public class VariableBug {

    public static void main(String[] args) {
        int number = 10;

        double price = 99.99;
        System.out.println(price);

        String name = "Hasmika";

        final int constantValue = 100;


        System.out.println("Number: " + number);
        System.out.println("Name: " + name);
        System.out.println("Constant: " + constantValue);
    }
}