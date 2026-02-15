import java.util.*;

public class KeywordPredictor {

    static HashMap<String, HashMap<String, Integer>> memory = new HashMap<>();

    public static void learn(String sentence) {
        String[] words = sentence.toLowerCase().split(" ");

        for (int i = 0; i < words.length - 1; i++) {
            memory.putIfAbsent(words[i], new HashMap<>());
            HashMap<String, Integer> nextWords = memory.get(words[i]);

            nextWords.put(words[i + 1], nextWords.getOrDefault(words[i + 1], 0) + 1);
        }
    }

    public static String predict(String word) {
        if (!memory.containsKey(word)) {
            return "🤔 I don't know yet.";
        }

        HashMap<String, Integer> map = memory.get(word);
        return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🧠 Mini Keyword Predictor (Type 'exit' to stop)");

        while (true) {
            System.out.print("\nEnter a sentence: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit"))
                break;

            learn(input);

            String[] words = input.split(" ");
            String lastWord = words[words.length - 1].toLowerCase();

            System.out.println("🔮 Prediction after '" + lastWord + "': " + predict(lastWord));
        }

        sc.close();
        System.out.println("\n✨ Program Ended. I learned something new today!");
    }
}