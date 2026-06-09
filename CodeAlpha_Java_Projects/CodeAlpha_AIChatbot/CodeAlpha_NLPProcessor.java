public class CodeAlpha_NLPProcessor {

    public static String preprocess(String input) {

        input = input.toLowerCase();

        input = input.replace("?", "");
        input = input.replace(".", "");
        input = input.replace(",", "");

        return input.trim();
    }
}