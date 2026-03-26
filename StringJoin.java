public class StringJoin {
    public static void main(String[] args) {

        // No arguments → default greeting
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } 
        else {
            // Join names with comma and space
            String result = String.join(", ", args);

            System.out.println("Hello, " + result + "!");
        }
    }
}