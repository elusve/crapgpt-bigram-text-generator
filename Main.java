import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;


public class Main {

    public static final String filePath = "C:\\Users\\User\\Downloads\\Downloaded_txt\\fileName.txt";

    public static void main(String[] args) {

//        test();
        StringBuilder fileText = new StringBuilder(); // single-threaded, more efficient than StringBuffer

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = reader.readLine()) != null) {
                fileText.append(line).append(" ");
            }

            String text = fileText.toString().toLowerCase().replaceAll("[^a-z.!? ]", " ").replaceAll("[.!?]", " # ");
            text = "# " + text;

            String[] words = text.split("\\s+");

            Map<String, List<String>> bigram = new HashMap<>();
            List<String> sentenceStart = new ArrayList<>();

            for (int i = 0; i < words.length - 1; i++) {
                String inputWord = words[i];
                String outputWord = words[i + 1];

                if (inputWord.equals("#")) {
                    sentenceStart.add(outputWord);
                }

                if (!bigram.containsKey(inputWord)) {
                    bigram.put(inputWord, new ArrayList<>());
                }

                bigram.get(inputWord).add(outputWord);
            }

            Random random = new Random();
            String currentWord = sentenceStart.get(random.nextInt(sentenceStart.size()));

            for (int i = 0; i < 200; i++) {
                List<String> nextWords = bigram.get(currentWord);

                if (nextWords == null || nextWords.isEmpty()) {
                    currentWord = sentenceStart.get(random.nextInt(sentenceStart.size()));
                    continue;
                }

                String nextWord = nextWords.get(random.nextInt(nextWords.size()));

                if (nextWord.equals("#")) {
                    typingAnimation(".\n");
                    currentWord = sentenceStart.get(random.nextInt(sentenceStart.size()));
                } else {
                    typingAnimation(nextWord + " ");
                    currentWord = nextWord;
                }
            }

        }

        catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        catch (IOException e) {
            System.out.println("I/O error");
        }

    }

    public static void pause() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void typingAnimation(String text) {
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            System.out.flush();
            pause();
        }
    }


//    public static void test() {
//
//        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
//            System.out.println("File found.");
//        }
//        catch (FileNotFoundException e) {
//            System.out.println("File not found.");
//        }
//        catch (IOException e) {
//            System.out.println("I/O error");
//        }
//
//    }

}
