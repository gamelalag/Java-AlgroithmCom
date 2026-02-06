import java.util.Scanner;

public class AlgroithmCom {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String");
        String input = sc.nextLine();
        int[] frequentChar = new int[255];
        for(int i = 0; i < input.length(); i++){
            int ascii = (int) input.charAt(i);
            frequentChar[ascii]++;
        }
        int max = 0;
        char character = (char) 255;
        for(int i = 0; i < frequentChar.length; i++){
            if(frequentChar[i] > max){
                max = frequentChar[i];
                character = (char) i;
        }
    }
        System.out.println("The most appearing letter is '" + character + "' with a frequency of " + max + " times");
}
}
