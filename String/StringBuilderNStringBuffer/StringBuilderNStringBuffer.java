package String.StringBuilderNStringBuffer;

public class StringBuilderNStringBuffer
{
    public static void main(String[] args) {
        StringBuilder str1 = new StringBuilder("Hello");
        StringBuilder str2 = new StringBuilder("hey");
        String str3 = "Hello";

        System.out.println(str1.equals(str3));  //false - even though both have same value but StringBuilder and String are not equal for same
        System.out.println(str1.toString().equals(str3));  //true - as we converted StringBuilder to String

        str1.reverse();
        System.out.println(str1);

        str1.repeat(str1, 4);
        System.out.println(str1);

        str2.append("Bye");
        System.out.println(str2);

        str2.replace(1, 3, ""); // deletes/removes index 1 to 2 from str2
        System.out.println(str2);

        System.out.println(str2.charAt(0));


        StringBuffer str4 = new StringBuffer("class");
        //NOTE THAT ALL THE METHODS OF StringBuilder and StringBuffer ARE SAME
        System.out.println(str4);

        //convert String to StringBuilder
        String str5 = "say something";
        StringBuilder str6 = new StringBuilder(str5);
        System.out.println(str6);

    }
}
