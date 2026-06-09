import javax.swing.*;
import java.awt.*;

public class CodeAlpha_AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private CodeAlpha_BotEngine bot;

    public CodeAlpha_AIChatbot() {

        bot = new CodeAlpha_BotEngine();

        setTitle("CodeAlpha AI Chatbot");
        setSize(700, 500);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(chatArea);

        add(scrollPane,
                BorderLayout.CENTER);

        JPanel bottomPanel =
                new JPanel(new BorderLayout());

        inputField =
                new JTextField();

        sendButton =
                new JButton("Send");

        bottomPanel.add(
                inputField,
                BorderLayout.CENTER);

        bottomPanel.add(
                sendButton,
                BorderLayout.EAST);

        add(bottomPanel,
                BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        chatArea.append(
                "Bot: Hello! I am CodeAlpha AI Chatbot.\n");

        setVisible(true);
    }

    private void sendMessage() {

        String userText =
                inputField.getText();

        if (userText.trim().isEmpty()) {
            return;
        }

        chatArea.append(
                "\nYou: "
                        + userText
                        + "\n");

        String response =
                bot.getResponse(userText);

        chatArea.append(
                "Bot: "
                        + response
                        + "\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                CodeAlpha_AIChatbot::new);
    }
}