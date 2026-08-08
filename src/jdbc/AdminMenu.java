package jdbc;

public class AdminMenu {

    private final AdminService adminService =
            new AdminService();

    public void start() {

        adminService.start();
    }
}