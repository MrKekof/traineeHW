package stringsPractice;

import java.util.Scanner;

public class StringsClassTask {
    Scanner scanner = new Scanner(System.in);

//task1
    void nameInformation(){
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        if (name.length() == 0) {
            System.out.println("Name is empty.");
            return;
        }
        System.out.println("Length: "+name.length());
        System.out.println("First character: " + name.charAt(0));
        System.out.println("Last character: " + name.charAt(name.length() - 1));
        System.out.println("Uppercase: "+ name.toUpperCase());
    }

    //task 2
    void usernameChecker() {
        System.out.print("Enter username: ");
        String username= scanner.nextLine();
        if (username.length()>=5 && !username.contains(" ") ){
            System.out.println("Valid username");
        }
        else {
            System.out.println("Invalid username");
        }

    }


 //task3
    void universityEmail() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        if ( email.endsWith("@university.edu")) {
            System.out.println("Valid university email");
        } else {
            System.out.println("Not a university email");
        }
    }

    //task4
    void initials(){
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();
        if (firstName.length() == 0 || lastName.length() == 0){
            System.out.println("Invalid input");
            return;
        }
        char firstInitial = firstName.toUpperCase().charAt(0);
         char lastInitial = lastName.toUpperCase().charAt(0);
        System.out.println(firstInitial + "." + lastInitial + ".");
    }


    //task5

    void replaceWord() {
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        String result =text.replace("Java", "Programming");
        System.out.println("Result: " +result);
    }

    //task 6
    void extractText() {
        System.out.print("Enter a word (length >= 4): ");
        String word = scanner.nextLine();
        if (word.length() < 4) {
            System.out.println("Word is too short");
            return;
        }
        String firstThree = word.substring(0, 3);
        String lastTwo = word.substring(word.length() - 2);
        System.out.println("First 3 characters: "+ firstThree);
        System.out.println("Last 2 characters: " + lastTwo);
    }
    //task7
    void countVowels() {
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        String lower = word.toLowerCase();
        int count=0;
        for ( int i = 0 ; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        System.out.println("Vowels: "+count);
    }


    //task8
    void countDigits(){
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        int count =0;
        for (int i = 0; i < text.length(); i++){
            char c = text.charAt(i);
            if (c >= '0' && c <= '9') {
                count++;
            }

        }
        System.out.println("Digits: " + count);
    }

//task9
    void reverseWord() {
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed+=word.charAt(i);
        }
        System.out.println("Reversed: " + reversed);
    }

    //task 10
    void palindromeChecker() {
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        String reversed ="";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        if (word.equalsIgnoreCase(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }

    }


    //task11
    void countWords() {
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
            	if (!inWord) {
                    count++;
                    inWord = true;
                }
            }
            else {
                inWord = false;
            }
        }
        System.out.println("Words: "+ count);
    }

    //task12
    void mostFrequentChar(){
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        if (word.length() == 0) {
            System.out.println("Word is empty.");
            return;
        }
        char mostFrequent = word.charAt(0);
        int maxCount = 0;

        for (int i = 0; i < word.length(); i++) {
            int count =0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
               mostFrequent = word.charAt(i);
            }

        }
        System.out.println("Most frequent character: " + mostFrequent + " (" + maxCount + ")");
    }


//optional challenges

    //challenge A
    void passwordRules() {
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit =false;

        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            } else if (c >= 'a' && c <= 'z') {
                hasLower = true;
            } else if ( c >= '0' && c <= '9') {
                hasDigit = true;
            }
        }

        if (password.length() >= 8 && hasUpper && hasLower && hasDigit) {
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");
        }
    }


    //challenge B
    void simpleEncoder(){
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        String encoded = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Y') {
            	    encoded += (char) (c + 1);
            }
            else if (c == 'Z') {
                encoded += 'A';
            } else {
                encoded += c;
            }
        }
        System.out.println("Encoded: "+encoded);
    }

    //challenge C


    void characterFrequency() {
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        String result = "";

        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            boolean alreadyChecked = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(k) == current) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }

            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == current) {
                    count++;
                }
            }

            if (result.length() > 0) {
                result += ", ";
            }
            result += current + ":" + count;

        }
        System.out.println(result);
    }
}
