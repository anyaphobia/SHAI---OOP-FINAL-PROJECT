import java.util.ArrayList;
import java.util.Scanner;

public class UserManager {
    private ArrayList<Person> users;
    private Scanner input;

    public UserManager() {
        users = new ArrayList<>(); // allow multiple users
        input = new Scanner(System.in);
    }

    // -------------------- MAIN MENU LOOP --------------------
    public void startMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n================================");
            System.out.println("         ACCOUNT MANAGEMENT     ");
            System.out.println("================================");
            System.out.println("1 - Add Account Information"); 
            System.out.println("2 - View / Edit / Delete Accounts");
            System.out.println("0 - Return to Main Menu");
            System.out.print("Enter choice: ");

            int choice = readInt("");
            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    viewUsers();
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // -------------------- ADD USER --------------------
    private void addUser() {
        System.out.println("\n===== Enter Account Information =====");

        int id;
        String email;
        int cnumber;

        while (true) {
            id = readInt("Enter ID: ");
            cnumber = readInt("Enter Contact Number: ");
            email = readString("Enter Email Address: ");

            boolean exists = false;

            for (Person p : users) {
                if (p.getID() == id) {
                    System.out.println("Error: ID already exists. Please enter a different ID."); // avoid duplicate IDs
                    exists = true;
                    break;
                }
                if (p.getCnumber() == cnumber) {
                    System.out.println("Error: Contact Number already exists. Please enter a different number."); // avoid duplicate contact numbers
                    exists = true;
                    break;
                }
                if (p.getEmail().equalsIgnoreCase(email)) {
                    System.out.println("Error: Email already exists. Please enter a different email."); //avoid duplicate emails
                    exists = true;
                    break;
                }
            }

            if (!exists) break; // unique info, proceed
        }

        String fname = readString("Enter First Name: ");
        String mname = readString("Enter Middle Name: ");
        String lname = readString("Enter Last Name: ");
        String gender = readString("Enter Gender: ");
        String bday = readString("Enter Birthday (e.g., YYYY/MM/DD or DD-MM-YYYY): "); // accept as string for flexibility

        Person person = new Person();
        person.setID(id);
        person.setFname(fname);
        person.setMname(mname);
        person.setLname(lname);
        person.setGender(gender);
        person.setBday(bday);
        person.setCnumber(cnumber);
        person.setEmail(email);

        users.add(person);
        System.out.println("Account added successfully!");
    }

    // -------------------- VIEW / EDIT / DELETE USERS --------------------
    private void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No accounts yet.");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");
        for (Person p : users) {
            p.displayInfo();
            System.out.println("----------------------------");
        }

        int selID = readInt("Enter the ID of the account to Edit/Delete (or 0 to go back): ");
        if (selID == 0) return;

        // checks if ID exists
        Person selectedPerson = null;
        for (Person p : users) {
            if (p.getID() == selID) {
                selectedPerson = p;
                break;
            }
        }

        if (selectedPerson == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("Selected: " + selectedPerson.getFname() + " " + selectedPerson.getLname());
        System.out.println("1 - Edit this account");
        System.out.println("2 - Delete this account");
        System.out.println("0 - Cancel");

        int action = readInt("Choose an action: ");
        switch (action) {
            case 1:
                editUser(selectedPerson);
                break;
            case 2:
                users.remove(selectedPerson);
                System.out.println("Account deleted successfully!");
                break;
            case 0:
                System.out.println("Cancelled.");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // -------------------- EDIT USER --------------------
    private void editUser(Person person) {
        String fname = readString("Enter new First Name (" + person.getFname() + "): ");
        if (!fname.isEmpty()) person.setFname(fname);

        String mname = readString("Enter new Middle Name (" + person.getMname() + "): ");
        if (!mname.isEmpty()) person.setMname(mname);

        String lname = readString("Enter new Last Name (" + person.getLname() + "): ");
        if (!lname.isEmpty()) person.setLname(lname);

        String gender = readString("Enter new Gender (" + person.getGender() + "): ");
        if (!gender.isEmpty()) person.setGender(gender);

        String bday = readString("Enter new Birthday (" + person.getBday() + "): ");
        if (!bday.isEmpty()) person.setBday(bday);

        // Contact Number (unique)
        String cnumStr = readString("Enter new Contact Number (" + person.getCnumber() + "): ");
        if (!cnumStr.isEmpty()) {
            try {
                int cnumber = Integer.parseInt(cnumStr);
                boolean exists = false;
                for (Person p : users) {
                    if (p != person && p.getCnumber() == cnumber) {
                        System.out.println("Error: Contact number already exists. Not updated.");
                        exists = true;
                        break;
                    }
                }
                if (!exists) person.setCnumber(cnumber);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Contact number not updated.");
            }
        }

        // Email (unique)
        String email = readString("Enter new Email (" + person.getEmail() + "): ");
        if (!email.isEmpty()) {
            boolean exists = false;
            for (Person p : users) {
                if (p != person && p.getEmail().equalsIgnoreCase(email)) {
                    System.out.println("Error: Email already exists. Not updated.");
                    exists = true;
                    break;
                }
            }
            if (!exists) person.setEmail(email);
        }

        System.out.println("Account updated successfully!");
    }

    // -------------------- SAFE INPUT METHODS --------------------
    // exception handling for integer and string inputs
    private int readInt(String prompt) {
        int value = 0;
        while (true) {
            try {
                if (!prompt.isEmpty()) System.out.print(prompt);
                value = Integer.parseInt(input.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
        return value;
    }

    private String readString(String prompt) {
        if (!prompt.isEmpty()) System.out.print(prompt);
        return input.nextLine();
    }
}