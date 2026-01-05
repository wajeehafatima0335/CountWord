
package WordCount;

public class WordCounter {
    private String[] text;
    private int[] counts;
    private int size;

    public WordCounter(int capacity) {
        text = new String[capacity];
        counts = new int[capacity];
        size = 0;
    }

    //method to add words and count
    public void addWords(String words) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (text[i].equals(words)) {
                counts[i]++;
                found = true;
                break;
            }
        }
        if (!found) {
            text[size] = words;
            counts[size] = 1;
            size++;
        }
    }
    public String toString(){
        String result= "word count: \n";
        for(int i = 0; i<size; i++){
            result += text[i] +" : " + counts[i] +"\n";
        }
        return result;
    }
}

