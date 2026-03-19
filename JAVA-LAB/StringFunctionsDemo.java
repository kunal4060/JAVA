public class StringFunctionsDemo {
    public static void main(String[] args) {
        String str = "apple";
        str = str.toUpperCase(); 
        // it will return new string with all upper cases
        System.out.println(str); 

        String name = "Hari";
        name = name.toLowerCase();
        // it will return new string with all lower cases
        System.out.println(name); 
        
        // length() method returns number of characters in the string 
        int strLength = str.length();  
        System.out.println("Length of string is:");
        System.out.println(strLength); 

        //Using substring we can get part of the string based on indexes
        System.out.println("Printing string from specific index:" );
        String s1 = "Java is fun";	
        String s2 = s1.substring(8); 		
        System.out.println(s2);

        //indexOf is used to get an index of a certain string or char
        String s3 = "apples"; 
        int index = s3.indexOf("e");
        System.out.println("Index of given character is:");
        System.out.println(index);

        //replace(oldChar, newChar)
        String names = "Hari-Prasad"; 
        System.out.println("Given String is:");
        System.out.println(names); 
        String s4 = names.replace("-", " ");  
        System.out.println("After replacing:");
        System.out.println(s4); 
    }
}