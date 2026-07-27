import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TicketReservation {

    Connection con;

    public TicketReservation() {
        con = DBConnection.getConnection();
    }

    // View All Trains
    public void viewTrains() {

        String query = "SELECT * FROM trains";

        try {

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n================ TRAIN LIST ================");

            while (rs.next()) {

                System.out.println("--------------------------------------------");
                System.out.println("Train ID        : " + rs.getInt("train_id"));
                System.out.println("Train Name      : " + rs.getString("train_name"));
                System.out.println("Source          : " + rs.getString("source"));
                System.out.println("Destination     : " + rs.getString("destination"));
                System.out.println("Total Seats     : " + rs.getInt("total_seats"));
                System.out.println("Available Seats : " + rs.getInt("available_seats"));

            }

            System.out.println("--------------------------------------------");

        } catch (Exception e) {

            System.out.println("Unable to fetch train details.");
            e.printStackTrace();

        }

    }
}