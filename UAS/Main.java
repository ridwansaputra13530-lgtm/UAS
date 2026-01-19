class DatabaseConnection {
    private static DatabaseConnection instance;

    // Private constructor agar tidak bisa di-instantiate dari luar
    private DatabaseConnection() {
        System.out.println("Koneksi Database Dibuat.");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Halo dari instance yang sama!");
    }
}

public class Main {
    public static void main(String[] args) {
        // DatabaseConnection db = new DatabaseConnection(); // Ini akan error
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        db1.showMessage();
        
        // Membuktikan bahwa db1 dan db2 adalah objek yang sama
        System.out.println(db1 == db2); // Output: true
    }
}
