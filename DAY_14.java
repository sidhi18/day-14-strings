public class DAY_14 {
    public static void main(String[] args) {
        // Strings
        String name = " Siddhi Chandrashekhar Jadhav";
        System.out.println(name.length()); // size of string

        System.out.println(name.toLowerCase()); // to lowercase
        System.out.println(name.toUpperCase()); // to uppercase

        String name2 = "   candy   ";
        System.out.println(name2.trim());  // trimming the string name2

        System.out.println(name.substring(8)); // substring from beginning
        System.out.println(name.substring(4,16));  // substring up to a sequence of char

        System.out.println(name.replace("d","@"));  // replacing char
        System.out.println(name.replaceFirst("d","i"));  // replacing only first char
        System.out.println(name.replace("Siddhi","Sai")); // replacing a charSequence
        System.out.println(name.replaceAll("a","&")); // replaceAll string method

        System.out.println(name.startsWith("s"));   // startsWith method
        System.out.println(name.startsWith(" S"));  // stratsWith method
        System.out.println(name.endsWith("av"));   // endsWith method
        System.out.println(name.endsWith("J"));    // endsWith method

        System.out.println(name.charAt(12));  // checking the char at place 12

        System.out.println(name.indexOf("d"));  // checking position of d
        System.out.println(name.indexOf("a",15));  // checking position of a after 15
        System.out.println(name.lastIndexOf("i"));  // lastIndexOf method
        System.out.println(name.lastIndexOf("h",10));  // lastIndexOf method before the given index

        System.out.println(name.equals(" Siddhi"));  // equals method
        System.out.println(name.equalsIgnoreCase(" SIDdhi ChandraSHEKHAR jadhAV"));  // equalsIgnoreCase
        System.out.println(name.equals(" Siddhi Chandrashekhar Jadhav"));  // equals method

        System.out.println(name.contains("dd"));  // contains method --> checks wheather the number is present or not
        System.out.println(name.contains(" "));   // checking if it contains space

        System.out.println(name==name2); // == operator

        System.out.println(name.repeat(2)); // repeat method

        System.out.println(name.split(" ")[2]); // split method

        System.out.println(name.concat(". ").concat(" Is learning Java Language ")); // concat method

        System.out.println(String.join(name, "18","05","2006")); // join method

        int a = 18 ;
        System.out.println(name+" is "+String.valueOf(a)+"years old"); // + operator and valueOf method

        System.out.println(String.format("Name : %s \n Age : %d \n fav toy name : %s ",name,a,name2)); // format operator

        System.out.println(name.isBlank());  // checking if string  is blank
        System.out.println(name.isEmpty());  // checking if string  is empty

        String name3 = " SIDDHI Chandrashekhar Jadhav";
        System.out.println(name.compareTo(name3));  // comparing two strings
        System.out.println(name.compareToIgnoreCase(name3));   // comparing two strings
        System.out.println(name.subSequence(15,18));  // subsequence method




    }
}
