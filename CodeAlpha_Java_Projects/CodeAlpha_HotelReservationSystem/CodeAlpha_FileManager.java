import java.io.*;
import java.util.List;

public class CodeAlpha_FileManager {

    public static void saveReservations(
            List<CodeAlpha_Reservation> reservations) {

        try {

            FileWriter writer =
                    new FileWriter("reservations.txt");

            for (CodeAlpha_Reservation r : reservations) {

                writer.write(r.toString() + "\n");
            }

            writer.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}