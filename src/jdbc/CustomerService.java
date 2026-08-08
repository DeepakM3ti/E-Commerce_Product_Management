package jdbc;

public class CustomerService {

    public Customer login() {

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("            CUSTOMER LOGIN");
            System.out.println("========================================");

            String username =
                    InputValidation.getUsername(
                            "Enter Username : "
                    );

            String password =
                    InputValidation.getPassword(
                            "Enter Password : "
                    );

            Customer customer =
                    CustomerCRD.login(
                            username,
                            password
                    );

            if (customer != null) {

                System.out.println();
                System.out.println(
                        "Login successful."
                );

                System.out.println(
                        "Welcome, " +
                        customer.getCustomerName()
                );

                return customer;
            }

            System.out.println();
            System.out.println(
                    "Invalid username or password."
            );

            boolean retry =
                    InputValidation.getYesNo(
                            "Try again? (Y/N) : "
                    );

            if (!retry) {

                return null;
            }
        }
    }

    public void register() {

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("          CUSTOMER REGISTRATION");
            System.out.println("========================================");

            String username;

            while (true) {

                username =
                        InputValidation.getUsername(
                                "Enter Username : "
                        );

                if (CustomerCRD.isUsernameExists(username)) {

                    System.out.println(
                            "Username already exists. Please re-enter."
                    );

                } else {

                    break;
                }
            }

            String password =
                    InputValidation.getPassword(
                            "Enter Password : "
                    );

            String customerName;

            while (true) {

                customerName =
                        InputValidation.getNonEmptyString(
                                "Enter Customer Name : "
                        );

                if (customerName.matches(
                        "[a-zA-Z ]+")) {

                    break;
                }

                System.out.println(
                        "Invalid name. Please enter letters only."
                );
            }

            String email;

            while (true) {

                email =
                        InputValidation.getEmail(
                                "Enter Gmail : "
                        );

                if (CustomerCRD.isEmailExists(email)) {

                    System.out.println(
                            "Gmail already exists. Please re-enter."
                    );

                } else {

                    break;
                }
            }

            String phone;

            while (true) {

                phone =
                        InputValidation.getMobile(
                                "Enter Mobile Number : "
                        );

                if (CustomerCRD.isPhoneExists(phone)) {

                    System.out.println(
                            "Mobile number already exists. Please re-enter."
                    );

                } else {

                    break;
                }
            }

            String address;

            while (true) {

                address =
                        InputValidation.getAddress(
                                "Enter Address : "
                        );

                if (!address.trim().isEmpty()) {

                    break;
                }

                System.out.println(
                        "Address cannot be empty. Please re-enter."
                );
            }

            Customer customer =
                    new Customer();

            customer.setUsername(username);
            customer.setPassword(password);
            customer.setCustomerName(customerName);
            customer.setEmail(email);
            customer.setPhone(phone);
            customer.setAddress(address);

            boolean result =
                    CustomerCRD.register(customer);

            if (result) {

                System.out.println();
                System.out.println(
                        "========================================"
                );

                System.out.println(
                        "Registration successful."
                );

                System.out.println(
                        "You can now login."
                );

                System.out.println(
                        "========================================"
                );

                return;
            }

            System.out.println();
            System.out.println(
                    "Registration failed. Please try again."
            );

            boolean retry =
                    InputValidation.getYesNo(
                            "Try again? (Y/N) : "
                    );

            if (!retry) {

                return;
            }
        }
    }

    public void start() {

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("          CUSTOMER ACCOUNT");
            System.out.println("========================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.println("========================================");

            int choice =
                    InputValidation.getInt(
                            "Enter choice : "
                    );

            switch (choice) {

                case 1:

                    register();

                    break;

                case 2:

                    Customer customer =
                            login();

                    if (customer != null) {

                        CustomerMenu customerMenu =
                                new CustomerMenu();

                        customerMenu.start(customer);
                    }

                    break;

                case 3:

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