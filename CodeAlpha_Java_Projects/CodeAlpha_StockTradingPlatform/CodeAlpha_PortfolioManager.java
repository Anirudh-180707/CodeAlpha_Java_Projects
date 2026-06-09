import java.io.*;
import java.util.Map;

public class CodeAlpha_PortfolioManager {

    public static void savePortfolio(CodeAlpha_User user) {

        try {

            FileWriter writer =
                    new FileWriter("portfolio.txt");

            writer.write(
                    "Portfolio Owner : "
                            + user.getName()
                            + "\n");

            writer.write(
                    "Balance : ₹"
                            + user.getBalance()
                            + "\n\n");

            writer.write(
                    "STOCK HOLDINGS\n");

            writer.write(
                    "---------------------\n");

            for (Map.Entry<String, Integer> entry :
                    user.getPortfolio().entrySet()) {

                writer.write(
                        entry.getKey()
                                + " : "
                                + entry.getValue()
                                + " shares\n");
            }

            writer.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}