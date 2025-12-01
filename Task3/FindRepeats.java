package Task3;

public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;
        while (text.contains(substring)){
            count++;
           text =  text.replaceFirst(substring, " ");

        }
        return count;
    }
}

