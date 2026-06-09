import java.time.LocalTime;
import java.util.regex.*;

public class CodeAlpha_BotEngine {

    private CodeAlpha_FAQDatabase database;

    private String userName = "";

    public CodeAlpha_BotEngine() {
        database = new CodeAlpha_FAQDatabase();
    }

    public String getResponse(String userInput) {

        userInput =
                CodeAlpha_NLPProcessor
                        .preprocess(userInput);

        String faqAnswer =
                database.findAnswer(userInput);

        if (faqAnswer != null)
            return faqAnswer;

        // Name Memory

        if (userInput.startsWith("my name is")) {

            userName =
                    userInput.replace(
                            "my name is",
                            "").trim();

            return "Nice to meet you, "
                    + userName + "!";
        }

        if (userInput.contains("what is my name")) {

            if (!userName.isEmpty())
                return "Your name is "
                        + userName + ".";

            return "You haven't told me your name yet.";
        }

        // Greetings

        if (userInput.contains("hello")
                || userInput.contains("hi")
                || userInput.contains("hey")) {

            return "Hello! How are you today?";
        }

        // Small Talk

        if (userInput.contains("how are you")) {

            return "I'm doing great. Thanks for asking!";
        }

        if (userInput.contains("i am fine")) {

            return "That's good to hear!";
        }

        if (userInput.contains("i am sad")) {

            return "I'm sorry to hear that. Want to talk about it?";
        }

        if (userInput.contains("bored")) {

            return "Maybe try learning something new or tell me a topic you enjoy.";
        }

        if (userInput.contains("nothing")
                || userInput.contains("just chatting")) {

            return "That's okay. I'm happy to chat with you.";
        }

        if (userInput.contains("help")) {

            return "Sure. What would you like help with?";
        }

        // Programming

        if (userInput.contains("java")) {

            return "Java is a popular object-oriented programming language.";
        }

        if (userInput.contains("c programming")) {

            return "C is a powerful procedural programming language used in systems programming.";
        }

        if (userInput.contains("oop")) {

            return "OOP stands for Object-Oriented Programming.";
        }

        // AI

        if (userInput.contains("artificial intelligence")
                || userInput.contains("ai")) {

            return "AI enables machines to perform tasks that normally require human intelligence.";
        }

        // Time

        if (userInput.contains("time")) {

            return "Current Time: "
                    + LocalTime.now().withNano(0);
        }

        // Math Solver

        String mathResult =
                solveMath(userInput);

        if (mathResult != null)
            return mathResult;

        // Farewell

        if (userInput.contains("bye")
                || userInput.contains("goodbye")) {

            return "Goodbye! Have a great day.";
        }

        // Default Response Pool

        String[] replies = {

                "Interesting. Tell me more.",

                "Could you explain that differently?",

                "I'm still learning, but I'd like to understand.",

                "That's a good point.",

                "Can you give me more details?"
        };

        int index =
                (int)(Math.random()
                        * replies.length);

        return replies[index];
    }

    private String solveMath(String input) {

        Pattern pattern =
                Pattern.compile(
                        "(\\d+)\\s*([+\\-*/])\\s*(\\d+)");

        Matcher matcher =
                pattern.matcher(input);

        if (matcher.matches()) {

            double a =
                    Double.parseDouble(
                            matcher.group(1));

            double b =
                    Double.parseDouble(
                            matcher.group(3));

            String op =
                    matcher.group(2);

            switch(op) {

                case "+":
                    return "The answer is "
                            + (a + b);

                case "-":
                    return "The answer is "
                            + (a - b);

                case "*":
                    return "The answer is "
                            + (a * b);

                case "/":

                    if(b == 0)
                        return "Division by zero is not allowed.";

                    return "The answer is "
                            + (a / b);
            }
        }

        return null;
    }
}