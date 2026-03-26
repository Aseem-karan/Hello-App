public class SubstringMethod {
    public static void main(String[] args) {

        // No arguments → default greeting
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } 
        else {
            String result = "";

            // Enhanced for-each loop to build names
            for (String name : args) {
                result += name + ", ";
            }

            // Remove trailing ", " using substring
            result = result.substring(0, result.length() - 2);

            System.out.println("Hello, " + result + "!");
        }
    }
}