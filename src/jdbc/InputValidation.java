package jdbc;

import java.util.Scanner;

public class InputValidation {

    private static final Scanner sc =
            new Scanner(System.in);

    public static int getInt(String message) {

        while (true) {

            System.out.print(message);

            String input =
                    sc.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (Exception e) {

                System.out.println(
                        "Invalid input. Please re-enter."
                );
            }
        }
    }

    public static int getPositiveInt(String message) {

        while (true) {

            int value =
                    getInt(message);

            if (value > 0) {

                return value;
            }

            System.out.println(
                    "Value must be greater than 0. Please re-enter."
            );
        }
    }

    public static int getNonNegativeInt(String message) {

        while (true) {

            int value =
                    getInt(message);

            if (value >= 0) {

                return value;
            }

            System.out.println(
                    "Value cannot be negative. Please re-enter."
            );
        }
    }

    public static double getPositiveDouble(
            String message) {

        while (true) {

            System.out.print(message);

            String input =
                    sc.nextLine().trim();

            try {

                double value =
                        Double.parseDouble(input);

                if (value > 0) {

                    return value;
                }

                System.out.println(
                        "Value must be greater than 0. Please re-enter."
                );

            } catch (Exception e) {

                System.out.println(
                        "Invalid number. Please re-enter."
                );
            }
        }
    }

    public static String getNonEmptyString(
            String message) {

        while (true) {

            System.out.print(message);

            String value =
                    sc.nextLine().trim();

            if (!value.isEmpty()) {

                return value;
            }

            System.out.println(
                    "Input cannot be empty. Please re-enter."
            );
        }
    }

    public static String getUsername(
            String message) {

        while (true) {

            System.out.print(message);

            String username =
                    sc.nextLine().trim();

            if (username.isEmpty()) {

                System.out.println(
                        "Username cannot be empty. Please re-enter."
                );

                continue;
            }

            if (username.length() < 4) {

                System.out.println(
                        "Username must contain at least 4 characters. Please re-enter."
                );

                continue;
            }

            if (username.length() > 50) {

                System.out.println(
                        "Username cannot exceed 50 characters. Please re-enter."
                );

                continue;
            }

            if (!username.matches(
                    "[A-Za-z0-9_]+")) {

                System.out.println(
                        "Username can contain only letters, numbers and underscore. Please re-enter."
                );

                continue;
            }

            return username;
        }
    }

    public static String getPassword(
            String message) {

        while (true) {

            System.out.print(message);

            String password =
                    sc.nextLine();

            if (password.isEmpty()) {

                System.out.println(
                        "Password cannot be empty. Please re-enter."
                );

                continue;
            }

            if (password.length() < 6) {

                System.out.println(
                        "Password must contain at least 6 characters. Please re-enter."
                );

                continue;
            }

            if (password.length() > 100) {

                System.out.println(
                        "Password cannot exceed 100 characters. Please re-enter."
                );

                continue;
            }

            return password;
        }
    }

    public static String getEmail(
            String message) {

        while (true) {

            System.out.print(message);

            String email =
                    sc.nextLine()
                      .trim()
                      .toLowerCase();

            if (email.isEmpty()) {

                System.out.println(
                        "Gmail cannot be empty. Please re-enter."
                );

                continue;
            }

            if (!email.matches(
                    "^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

                System.out.println(
                        "Please enter a valid Gmail address. Example: abc@gmail.com"
                );

                continue;
            }

            return email;
        }
    }

    public static String getMobile(
            String message) {

        while (true) {

            System.out.print(
                    message + "+91 "
            );

            String input =
                    sc.nextLine().trim();

            String number;

            if (input.startsWith("+91")) {

                number =
                        input.substring(3).trim();

            } else {

                number = input;
            }

            if (!number.matches(
                    "[6-9][0-9]{9}")) {

                System.out.println(
                        "Invalid mobile number. Enter a valid 10-digit number. Please re-enter."
                );

                continue;
            }

            return "+91" + number;
        }
    }

    public static String getPhone(
            String message) {

        return getMobile(message);
    }

    public static String getAddress(
            String message) {

        while (true) {

            System.out.print(message);

            String address =
                    sc.nextLine().trim();

            if (address.isEmpty()) {

                System.out.println(
                        "Address cannot be empty. Please re-enter."
                );

                continue;
            }

            if (address.length() < 5) {

                System.out.println(
                        "Please enter a valid address. Please re-enter."
                );

                continue;
            }

            if (address.length() > 255) {

                System.out.println(
                        "Address cannot exceed 255 characters. Please re-enter."
                );

                continue;
            }

            return address;
        }
    }

    public static boolean getYesNo(
            String message) {

        while (true) {

            System.out.print(message);

            String input =
                    sc.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {

                return true;
            }

            if (input.equalsIgnoreCase("N")) {

                return false;
            }

            System.out.println(
                    "Please enter Y or N."
            );
        }
    }
}