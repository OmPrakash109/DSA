package Cryptograpgy.EncryptionProgram;

import java.util.*;

class EncryptionProgram {

    private Scanner sc;         //declaring Scanner class
    private Random rd;          //declaring Random class (though it's not used in this question)
    private ArrayList<Character> list;      //declaring first ArrayList (original one) of Character to store the characters whose ASCII value are from 32 to 126
    private ArrayList<Character> shuffledList;     // declaring second ArrayList (shuffled one) of characters which would store the shuffled characters from the first ArrayList
    private char character;     // declaring a character variable which we would use to get character value from its ASCII, using 'Character.valueOf(character)', while generating a new key
    private String line;       //declaring a String to store the String input from user to be encrypted
    private char[] letters;     //declaring a character array which we would use to store the characters of input value from user, so that we can search it in original ArrayList by comparing the character value in both the array and the list

    EncryptionProgram()     //constructor of the EncryptionProgram class to initialize the necessary things and calling necessary methods (which would be called on running the main program)
    {
        sc = new Scanner(System.in);        //initializing Scanner class
        rd = new Random();                  //initializing Random class
        list = new ArrayList<>();       //initializing original ArrayList
        shuffledList = new ArrayList<>();   //initializing shuffled ArrayList
        character = ' ';        //defining character variable with empty white space

        newKey();           //calling newKey() method inside the constructor so that a new key is already prepared for the user to use at the beginning
        askQuestion();  //calling askQuestion() which would prompt user as what user wanted to do, whether wanna make new key or get the already made key or first make new key then get that key or encrypt their message or decrypt their message or quit the program
    }

    private void askQuestion()
    {
        while(true)     //It will keep prompting user for response as while condition is true, so we have made a method named quit() and has written System.exit(0) to stop the loop and hence the program
        {
            System.out.println("What do you want to do ?");
            System.out.println("(N)ew Key, (G)et Key, (E)ncrypt, (D)ecrypt, (Q)uit");
            char response = Character.toUpperCase(sc.nextLine().charAt(0));     //storing user response by taking the first character of the user input

            switch(response)
            {
                case 'N':
                    newKey();
                    break;
                case 'G':
                    getKey();
                    break;
                case 'E':
                    encrypt();
                    break;
                case 'D':
                    decrypt();
                    break;
                case 'Q':
                    quit();
                    break;
            }
        }

    }

    private void newKey()
    {
        character = ' ';        //redefining character value as space and also clearing list and shuffledList as for everytime newKey() is called, these things should be empty
        list.clear();
        shuffledList.clear();

        for(int i = 32; i <= 126; i++)      // ASCII 32 to 126 -   !"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\]^_`abcdefghijklmnopqrstuvwxyz{|}~
        {                                   // 32: ' ' (white space) | 126: ~ (tilde)
            list.add(character);     //While adding a char to an ArrayList<Character>, Java can automatically box the char primitive to its Character wrapper class, so writing list.add(character) would still work due to autoboxing. The Character.valueOf(character) method explicitly converts the char into a Character object.
            character++;            // on doing character++, we're effectively adding 1 to the Unicode value of that character. So if character starts as ' ', which has a Unicode value of 32, after character++, it becomes '!', which has a Unicode value of 33.
        }

        shuffledList = new ArrayList<>(list);           //copying the list that contains characters from ' ' to ~ into another list names 'shuffledList'
        Collections.shuffle(shuffledList);              //shuffling the shuffledList using the .shuffle() method of Collections class

        System.out.println("*A new key has been generated*");

    }

    private void getKey()
    {
        System.out.println("Key: ");
        //printing the list that contains the characters from space(' ') to ~ in the order that they are in ASCII table from 32 to 126
        for(char ch : list)
        {
            System.out.print(ch);
        }
        System.out.println();

        //printing the shuffledList that contains the characters from original list but in shuffled/random order
        for(char ch : shuffledList)
        {
            System.out.print(ch);
        }
        System.out.println();
    }

    private void encrypt()
    {
        System.out.println("Enter the message: ");
        line = sc.nextLine();

        letters = line.toCharArray();       //converting the given input by user into a character array so that can compare it's value with corresponding value of original ArrayList list  and can encrypt the message with shuffled Arraylist

        for(int i = 0; i < letters.length; i++)
        {
            for(int j = 0; j < list.size(); j++)
            {
                if(letters[i] == list.get(j))           //FOR ENCRYPTION, searching the character of message in original list and getting it's index and putting the corresponding index character from shuffled list to the char array containing message
                {
                    letters[i] = shuffledList.get(j);
                    break;              //once the character is found in original list, no need to iterate further the original list for that character so break the inner loop after getting that
                }
            }
        }
        //IMPORTANT : Print the encrypted message outside the for loop
        System.out.println("Encrypted message: ");
        for(char ch : letters)
        {
            System.out.print(ch);
        }
        System.out.println();

    }

    private void decrypt()
    {
        System.out.println("Enter the encrypted message: ");
        line = sc.nextLine();

        letters = line.toCharArray();

        for(int i = 0; i < letters.length; i++)
        {
            for(int j = 0; j < shuffledList.size(); j++)
            {
                if(letters[i] == shuffledList.get(j))      //FOR DECRYPTION, searching the characters of the encrypted message in the shuffled list and getting its index and putting the corresponding index character from original list into the message array
                {
                    letters[i] = list.get(j);
                }
            }
            System.out.println("Decrypted message: ");

            String decryptedMessage = new String(letters);  //here we coverted character array to string and stored it in a String and then printed the decrypted message
            System.out.println(decryptedMessage);

        }

    }

    private void quit()
    {
        System.out.println("Thank you for using my Encryption Program");
        System.exit(0);
    }



}
