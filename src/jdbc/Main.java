package jdbc;

public class Main {

    public static void main(String[] args) {

        CreateTables.createTables();

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("       E-COMMERCE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.println("========================================");

            int choice =
                    InputValidation.getInt(
                            "Enter choice : "
                    );

            switch (choice) {

                case 1:

                    CustomerService customerService =
                            new CustomerService();

                    customerService.start();

                    break;

                case 2:

                    AdminMenu adminMenu =
                            new AdminMenu();

                    adminMenu.start();

                    break;

                case 3:

                    System.out.println();
                    System.out.println(
                            "Thank you for using E-Commerce Management System."
                    );

                    System.out.println(
                            "Application closed."
                    );

                    return;

                default:

                    System.out.println();
                    System.out.println(
                            "Invalid choice. Please re-enter."
                    );
            }
        }
    }
}