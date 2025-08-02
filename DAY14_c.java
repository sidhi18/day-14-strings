import java.util.Scanner;
import java.util.SplittableRandom;

public class DAY14_c {
    public static void main(String[] args) {
        Scanner sc0 = new Scanner(System.in);
        // COMPARING METHODS
        System.out.print("Enter string1 :");
        String name = sc0.nextLine();
        System.out.print("Enter another string2 : ");
        String name3 = sc0.nextLine();
        if (name.compareTo(name3) == 0) {  // compare case
            System.out.println("Strings are equal");
        } else if (name.compareTo(name3) > 0) {    // compare case
            System.out.println("string1 is greater ");
        } else if (name.compareTo(name3) < 0) {    // compare case
            System.out.println("string2 is greater");
        } else if (name.compareToIgnoreCase(name3) > 0) {  // compareToIgnoreCase case
            System.out.println("string1 is greater ");
        } else if (name.compareToIgnoreCase(name3) < 0) {  // compareToIgnoreCase case
            System.out.println("string2 is greater");
        } else if (name.compareToIgnoreCase(name3) == 0) {  // compareToIgnoreCase case
            System.out.println("Strings are equal");
        }

        Scanner sc1 = new Scanner(System.in);
        System.out.print(" Enter new string : ");
        String name2 = sc1.next();
        System.out.print("Enter new string : ");
        String name4 = sc1.next();
        if (name4 == name2) {
            System.out.println("Both strings are equal"); // == operatar
    } else if (name4.equals(name2)) {
            System.out.println("Both have same content "); // equal method
        } else if (name4.equalsIgnoreCase(name2)) {
            System.out.println("Both strings are totally equal");  // equal ignore case
        }


    }
}
