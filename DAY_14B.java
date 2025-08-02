import java.util.Scanner;

public class DAY_14B {
    public static void main(String[] args) {
        // String using user input
        Scanner sc0 = new Scanner(System.in);
        System.out.print(" Enter the string : ");
        String name = sc0.nextLine();
        System.out.println(name.length()); // length of string
        System.out.println(name.toLowerCase());  // to lower case
        System.out.println(name.toUpperCase());  // to uppercase
        System.out.println(name.trim());  // trimming the string

        System.out.print("Enter the index 1 : ");
        int a = sc0.nextInt();
        System.out.print("Enter the index 2 : ");
        int b = sc0.nextInt();
        System.out.println(name.subSequence(a, b));  // subsequence of string
        System.out.println(name.substring(a));      // substring of the string
        System.out.println(name.substring(a, b));    // substring of the string from a particular sequence

        System.out.print("Enter the character to replace :  "); //   character to replace
        String char1 = sc0.next();
        System.out.print("Enter the replacement : ");    // replacing character
        String char2 = sc0.next();
        System.out.println(name.replace(char1, char2)); // replace
        System.out.print("Enter the first char to repace : ");
        String char3 = sc0.next();
        System.out.println(name.replaceFirst(char3, char2)); // replace the first chr only

        System.out.print("Enter the starting word : "); // starting char
        String start = sc0.next();
        System.out.print("Enter the ending word : ");  // ending char
        String end = sc0.next();
        if (name.startsWith(start)) {
            System.out.println("The name strts with " + start); // checking if starts with user input
        } else if (name.endsWith(end)) {
            System.out.println("The name ends with " + end);  // checking if ends with user input
        } else {
            System.out.println(" Invalid name ");
        }

        System.out.print("Enter the char index : "); // to find char at
        int index = sc0.nextInt();
        System.out.println(name.charAt(index));

        System.out.print("Enter the CHARACTER : ");
        String one = sc0.next();
        System.out.println(name.indexOf(one)); // index of method
        System.out.print("Enter the INDEX : ");
        int two = sc0.nextInt();
        System.out.println(name.indexOf(one,two));  // index of method from particular sequence
        System.out.println(name.lastIndexOf(one));  // last index of method
        System.out.println(name.lastIndexOf(one, two));  // last index of method from particular sequence


        System.out.print("Enter the contain char: ");
        String contain = sc0.next();
        System.out.println(name.contains(contain));  // contain method

        System.out.print("Enter the repeating number : ");
        int repeat = sc0.nextInt();
        System.out.println(name.repeat(repeat)); // repeat method



        // concat method and + operator
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = sc1.nextLine();
        System.out.print("Enter the string 2 : ");
        String str1 = sc1.nextLine();
        System.out.println(str.concat(" ".concat(str1))); //concating two strings
        System.out.println(str + " " + str1);  // + operator
        System.out.println(str + 18);


        // split method
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Enter any sequence of characters : ");
        String seq = sc2.nextLine();
        System.out.println("Enter any 5  char index to extract ");
        System.out.print("1. = ");
        int a1 = sc2.nextInt();
        System.out.print("2. = " );
        int a2 = sc2.nextInt();
        System.out.print("3. = " );
        int a3 = sc2.nextInt();
        System.out.print("4. = " );
        int a4 = sc2.nextInt();
        System.out.print("5. = ");
        int a5 = sc2.nextInt();
        System.out.println(seq.split(" ")[a1]);
        System.out.println(seq.split(" ")[a2]);
        System.out.println(seq.split(" ")[a3]);
        System.out.println(seq.split(" ")[a4]);
        System.out.println(seq.split(" ")[a5]);


        //join method
        Scanner sc3 = new Scanner(System.in);
        System.out.println("Enter the birtday deatils : ");
        System.out.print("Enter your name : ");
        String birth = sc3.nextLine();
        System.out.print("1.Date = ");
        String birthday = sc3.next();
        System.out.print("2.Month = ");
        String month = sc3.next();
        System.out.print("3.Year = ");
        String year = sc3.next();
        System.out.println(birth + " HELLO \n .Your birthdate is = " + String.join("-", birthday, month, year));

        //intern method
        String str2 = new String("hello ");
        String str3 = new String("hello");
        System.out.println(str2 == str3);
        String str4 = str3.intern();
        System.out.println(str2 == str4);


        //is blank and is empty
        Scanner sc4 = new Scanner(System.in);
        System.out.print("Enter the string to check : ");
        String str5 = sc4.nextLine();
        if (str5.isEmpty()) {
            System.out.println("String is empty ");
            System.out.println(str5.length());
        } else if (str5.isBlank()) {
            System.out.println("String is blank ");
            System.out.println(str5.length());
        } else {
            System.out.println("valid string ");
            System.out.println(str5.length());
        }


        // format method
        Scanner sc5 = new Scanner(System.in);
        System.out.print("Enter your  ID number :  ");
        String id = sc5.next();
        if (id.endsWith("06")) {
            System.out.println(String.format("NAME : %s \n AGE : %d \n BLOOD GROUP : %s+ve \n BIRTHDATE : %s \n GENDER : %s ", "Siddhi", 18, 'A', "18-05-2006", "Female"));
        } else if (id.endsWith("05")) {
            System.out.println(String.format("NAME : %s \n AGE : %d \n BLOOD GROUP : %s+ve \n BIRTHDATE : %s \n GENDER : %s ", "Rutuja ", 19, 'B', "25-11-2005", "female"));
        } else {
            System.out.println("INVALID ID ");
        }


        // value of
        Scanner sc6 = new Scanner(System.in);
        System.out.print("Enter the fruit name : ");
        String veges = sc6.nextLine();
        int f1 = 45;
        String f11 = String.valueOf(f1);
        int f2 = 30;
        String f22 = String.valueOf(f2);
        int f3 = 20;
        String f33 = String.valueOf(f3);
        int f4 = 15;
        String f44 = String.valueOf(f4);
        if (veges.startsWith("s")){
            System.out.println("RATE of "+veges+" is : "+f11);
        } else if (veges.startsWith("a")) {
            System.out.println("RATE of "+veges+" is : "+f22);
        } else if (veges.startsWith("o")) {
            System.out.println("RATE of "+veges+" is : "+f33);
        } else if (veges.startsWith("b")) {
            System.out.println("RATE of "+veges+" is : "+f44);
        }




    }

}

