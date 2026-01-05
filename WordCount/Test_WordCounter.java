
package WordCount;
import  java.util.Scanner;
public class Test_WordCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //take input
        System.out.println("enter a sentence :");
        String text = sc.nextLine();

        //split input into  words
        String[] words = text.split(" ");

        //create object with enough capacity
        WordCounter wc = new WordCounter(words.length);

        //process words
        for(String w : words){
            wc.addWords(w);
        }
        //print result using toString
        System.out.println(wc.toString());
    }
}
