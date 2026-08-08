public class UserProfile {
    public static void main(String[] args) {
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine(); // Consume the newline character
        System.out.print("Enter the city you live in: ");
        String city = input.nextLine();

        System.out.println();
        System.out.println("=== User Profile Summary ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        input.close();
    }
    
}