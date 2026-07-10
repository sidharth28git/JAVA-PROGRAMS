// JAVA STRING PROGS. CASE STUDY

import java.util.*;
public class StringOperations {
    public static void main(String[] args){

        //1. Remove leading and trailing spaces from the employee name
        String name="   Sidharth  ";
        System.out.println(name.trim());

        //2. Convert the employee email address to lowercase.
        String email="SiD@Yahoo.com";
        System.out.println(email.toLowerCase());

        //3. Validate whether the email address is in a valid format.

        if(email.matches("^[A-Za-z0-9._-]+@[A-Za-z0-9._]+$")) {
            System.out.println("Valid email");
        }else{
            System.out.println("Invalid email");

            }

        //4. Validate that the Employee ID follows the format EMP-1234
        String empid="EMP-3032";

        if(empid.matches("EMP-\\d{4}"))
            System.out.println("Valid id");
        else
            System.out.println("Invalid id");

        //5. Generate a username using the employee's first and last name

        String uname = "Sid Tamang";

        String[] words = uname.split(" ");
        String username = words[0].toLowerCase() + "." + words[1].toLowerCase();

        System.out.println(username);

        //6. Count the number of words in the employee name.

        String[] words1 = uname.trim().split("\\s+");
        System.out.println(words1.length);

        //7. Determine whether the password is strong based on standard rules

        String password = "Siiudyubayudw_uhdwa_45243162";

        boolean strong =
                password.length() >= 8 &&
                        password.matches(".*[A-Z].*") &&
                        password.matches(".*[a-z].*") &&
                        password.matches(".*\\d.*") &&
                        password.matches(".*[@#$%^&+=!].*");

        if(strong)
            System.out.println("Strong");
        else
            System.out.println("Weak");

        //8. Mask the email address before displaying it

        int index = email.indexOf("@");
        String masked = email.substring(0,2) + "********" + email.substring(index);

        System.out.println(masked);

        //9. Identify duplicate email addresses from a list of employees.

        String[] mails = {
                "john@gmail.com",
                "mary@gmail.com",
                "john@gmail.com"
        };

        HashSet<String> set = new HashSet<>();

        for(String mail : mails) {
            if (!set.add(mail))
                System.out.println("Duplicate: " + mail);
        }

        //10. Extract the domain name from the email address
        String email3 = "sid@gmail.com";

        System.out.println(email.substring(email3.indexOf("@")+1));

        //11. Count the number of vowels in the employee name.

        String n = "sidharth";

        int count = 0;

        for(char ch : n.toCharArray()){
            if("aeiou".indexOf(ch)!=-1)
                count++;
        }

        System.out.println("No. of vowels in name:" +count);

        //12. Count the number of uppercase, lowercase, digits, and special characters in the password.

        String password1 = "Sid@123";

        int upper=0, lower=0, digit=0, special=0;

        for(char ch : password1.toCharArray()){

            if(Character.isUpperCase(ch))
                upper++;
            else if(Character.isLowerCase(ch))
                lower++;
            else if(Character.isDigit(ch))
                digit++;
            else
                special++;
        }

        System.out.println("Uppercase="+upper);
        System.out.println("Lowercase="+lower);
        System.out.println("Digits="+digit);
        System.out.println("Special="+special);

        //13. Reverse the employee name.
        String name4 = "Bhandup Singh";

        String reverse = "";

        for(int i=name4.length()-1;i>=0;i--){
            reverse += name4.charAt(i);
        }

        System.out.println(reverse);

        //14. Check whether the employee name is a palindrome after removing spaces and ignoring case
        String name5 = "nayan";

        String str = name5.replace(" ","").toLowerCase();

        String rev = "";

        for(int i=str.length()-1;i>=0;i--){
            rev += str.charAt(i);
        }

        if(str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        //15. Find the first non-repeated character in the employee name.
        String word = "swiss";

        for(int i=0;i<word.length();i++) {

            if (word.indexOf(word.charAt(i)) == word.lastIndexOf(word.charAt(i))){
                System.out.println(word.charAt(i));
                break;
            }
        }

        //16. Find the most frequently occurring character in the employee name.

        String str1 = "kikikat";

        int max = 0;
        char result=' ';

        for(int i=0;i<str1.length();i++){

            int counts=0;

            for(int j=0;j<str1.length();j++){

                if(str1.charAt(i)==str1.charAt(j))
                    counts++;
            }

            if(counts>max){
                max=counts;
                result=str1.charAt(i);
            }
        }

        System.out.println(result);

        //17. Replace all spaces in the employee name with underscores
        String a = "Sid Tamang";
        System.out.println(a.replace(" ","_"));

        //18. Compare two employee names using both == and equals(). Explain the difference

        String a1 = "Java";
        String a2 = new String("Java");

        System.out.println("equals() = " + a1.equals(a2));
        System.out.println("== = " + (a1==a2));

        //19. Sort a list of employee names alphabetically
        String[] names = {"Sid","Bharath","Rohit"};

        Arrays.sort(names);

        for(String n1 : names) {
            System.out.println(n1 + " ");
        }

        //20. Generate an employee code using the employee's initials and numeric part of the Employee ID
        String b = "Sidharth Tamang";
        String id= "EMP-3032";

        String[] w = b.split(" ");

        String code = "" +
                w[0].charAt(0) +
                w[1].charAt(0) +
                id.substring(id.indexOf("-")+1);

        System.out.println(code.toUpperCase());
        }
    }

