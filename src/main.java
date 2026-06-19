import java.sql.*;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database Connection Failed!");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. New Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Get Room Number");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("0. Exit");
            System.out.print("Choose Option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    reserveRoom(connection, scanner);
                    break;

                case 2:
                    viewReservations(connection);
                    break;

                case 3:
                    getRoomNumber(connection, scanner);
                    break;

                case 4:
                    updateReservation(connection, scanner);
                    break;

                case 5:
                    deleteReservation(connection, scanner);
                    break;

                case 0:
                    System.out.println("Thank You!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private static void reserveRoom(Connection connection, Scanner scanner) {
        try {

            scanner.nextLine();

            System.out.print("Enter Guest Name: ");
            String guestName = scanner.nextLine();

            System.out.print("Enter Room Number: ");
            int roomNumber = scanner.nextInt();

            System.out.print("Enter Contact Number: ");
            String contactNumber = scanner.next();

            String sql = "INSERT INTO reservations(guest_name, room_number, contact_number) VALUES (?, ?, ?)";

            PreparedStatement pstmt = connection.prepareStatement(sql);

            pstmt.setString(1, guestName);
            pstmt.setInt(2, roomNumber);
            pstmt.setString(3, contactNumber);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Reservation Successful!");
            } else {
                System.out.println("Reservation Failed!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void viewReservations(Connection connection) {

        String query = "SELECT * FROM reservations";

        try {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("\nCurrent Reservations:");
            System.out.println("-------------------------------------------------------------");

            while (resultSet.next()) {

                int id = resultSet.getInt("reservation_id");
                String guestName = resultSet.getString("guest_name");
                int roomNumber = resultSet.getInt("room_number");
                String contactNumber = resultSet.getString("contact_number");
                Timestamp reservationDate = resultSet.getTimestamp("reservation_date");

                System.out.println(
                        "ID: " + id +
                                " | Guest: " + guestName +
                                " | Room: " + roomNumber +
                                " | Contact: " + contactNumber +
                                " | Date: " + reservationDate
                );
            }

            System.out.println("-------------------------------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void getRoomNumber(Connection connection, Scanner scanner) {

        try {

            System.out.print("Enter Reservation ID: ");
            int reservationId = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Enter Guest Name: ");
            String guestName = scanner.nextLine();

            String query = "SELECT room_number FROM reservations WHERE reservation_id = ? AND guest_name = ?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, reservationId);
            pstmt.setString(2, guestName);

            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next()) {
                int roomNumber = resultSet.getInt("room_number");
                System.out.println("Room Number: " + roomNumber);
            } else {
                System.out.println("Reservation Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateReservation(Connection connection, Scanner scanner) {

        try {

            System.out.print("Enter Reservation ID to Update: ");
            int reservationId = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Enter New Guest Name: ");
            String guestName = scanner.nextLine();

            System.out.print("Enter New Room Number: ");
            int roomNumber = scanner.nextInt();

            System.out.print("Enter New Contact Number: ");
            String contactNumber = scanner.next();

            String query =
                    "UPDATE reservations SET guest_name=?, room_number=?, contact_number=? WHERE reservation_id=?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setString(1, guestName);
            pstmt.setInt(2, roomNumber);
            pstmt.setString(3, contactNumber);
            pstmt.setInt(4, reservationId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Reservation Updated Successfully!");
            } else {
                System.out.println("Reservation Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteReservation(Connection connection, Scanner scanner) {

        try {

            System.out.print("Enter Reservation ID to Delete: ");
            int reservationId = scanner.nextInt();

            String query = "DELETE FROM reservations WHERE reservation_id=?";

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, reservationId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Reservation Deleted Successfully!");
            } else {
                System.out.println("Reservation Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}