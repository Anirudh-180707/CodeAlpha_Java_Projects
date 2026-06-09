import java.util.HashMap;

public class CodeAlpha_FAQDatabase {

    private HashMap<String, String> faq;

    public CodeAlpha_FAQDatabase() {

        faq = new HashMap<>();

        faq.put("what is python",
                "Python is a popular high-level programming language.");

        faq.put("what is database",
                "A database is an organized collection of data.");

        faq.put("what is sql",
                "SQL is used to manage and query databases.");

        faq.put("what is html",
                "HTML is the standard markup language for web pages.");

        faq.put("what is css",
                "CSS is used to style web pages.");

        faq.put("what is javascript",
                "JavaScript adds interactivity to web pages.");

        faq.put("what is machine learning",
                "Machine Learning is a subset of AI that learns from data.");
    }

    public String findAnswer(String question) {

        question = question.toLowerCase();

        for (String key : faq.keySet()) {

            if (question.contains(key)) {
                return faq.get(key);
            }
        }

        return null;
    }
}