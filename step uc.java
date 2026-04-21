public class HelloApp {
    public static void main(String[] args) {

        // Case 1: No arguments provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Case 2: Arguments provided
        StringBuilder nameBuilder = new StringBuilder();

        boolean first = true;

        // Enhanced for loop to iterate through arguments
        for (String name : args) {
            if (!first) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(name);
            first = false;
        }

        // Print final greeting
        System.out.println("Hello, " + nameBuilder.toString() + "!");
    }
}