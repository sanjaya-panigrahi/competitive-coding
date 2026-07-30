public class MergeAlternately {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < word1.length() || i < word2.length()) {
            if (i < word1.length()) {
                result.append(word1.charAt(i));
            }
            if (i < word2.length()) {
                result.append(word2.charAt(i));
            }
            i++;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        MergeAlternately merger = new MergeAlternately();
        String word1 = "bc"; 
        String word2 = "pqrfg";
        String merged = merger.mergeAlternately(word1, word2);
        System.out.println(merged); // Output: "apbqcr"
    }
}
