//import java.util.Scanner;

import java.util.Scanner;

public class Helloworld {
    public static void main(String[] args) {
        System.out.println("Hello World,");   
Scanner scanner = new Scanner(System.in); 
        System.out.print("What is your name? ");
        String name = scanner.nextLine(); 
        System.out.println("Hello, " + name + "! Welcome to the program."); 
        scanner.close(); 
    }
}
