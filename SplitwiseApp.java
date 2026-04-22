import java.util.*;

// ============================================================
// OOP CONCEPT 1: ABSTRACTION (using Abstract Class)
// An abstract class is a class that cannot be directly created.
// It gives a common base for other classes to build on.
// We are saying: "Every split type MUST have a calculateSplit method"
// ============================================================
abstract class SplitStrategy {

    // This method has no body here - each child class must write its own version
    // OOP CONCEPT 5: ABSTRACT METHOD
    public abstract List<Double> calculateSplit(double totalAmount, int numberOfMembers);

    // A normal method that all child classes can use directly
    public void showSplitType() {
        System.out.println("Split strategy is being used.");
    }
}


// ============================================================
// OOP CONCEPT 2: INHERITANCE
// EqualSplit is a child class of SplitStrategy (parent class)
// EqualSplit "inherits" from SplitStrategy using the keyword "extends"
// ============================================================
class EqualSplit extends SplitStrategy {

    // OOP CONCEPT 3: METHOD OVERRIDING (using @Override)
    // We are overriding the abstract method from the parent class SplitStrategy
    // The child class gives its own implementation of calculateSplit
    @Override
    public List<Double> calculateSplit(double totalAmount, int numberOfMembers) {

        List<Double> amounts = new ArrayList<>();

        // Each person pays equal share
        double share = totalAmount / numberOfMembers;

        for (int i = 0; i < numberOfMembers; i++) {
            amounts.add(share);
        }

        return amounts;
    }

    // OOP CONCEPT 3: METHOD OVERRIDING
    // We are overriding the showSplitType method from parent class
    @Override
    public void showSplitType() {
        System.out.println("This is Equal Split - everyone pays the same amount.");
    }
}


// ============================================================
// OOP CONCEPT 2: INHERITANCE (again - second child class)
// SmartSplit also extends SplitStrategy
// This is how Polymorphism works - same parent, different children
// ============================================================
class SmartSplit extends SplitStrategy {

    // We store custom amounts that the user will provide
    private List<Double> customAmounts;

    // Constructor to receive custom amounts
    SmartSplit(List<Double> customAmounts) {
        this.customAmounts = customAmounts;
    }

    // OOP CONCEPT 3: METHOD OVERRIDING
    // SmartSplit gives its own version of calculateSplit
    @Override
    public List<Double> calculateSplit(double totalAmount, int numberOfMembers) {
        // Just return the custom amounts the user entered
        return customAmounts;
    }

    // OOP CONCEPT 3: METHOD OVERRIDING
    @Override
    public void showSplitType() {
        System.out.println("This is Smart Split - each person pays a custom amount.");
    }
}


// ============================================================
// OOP CONCEPT 1: ABSTRACTION (using Interface)
// An interface is like a "contract" - any class that implements it
// MUST provide these methods. It is 100% abstract.
// ============================================================
interface Displayable {
    // Any class that "implements" this interface must have a display() method
    void display();
}


public class SplitwiseApp {

    // ============================================================
    // OOP CONCEPT 4: ENCAPSULATION
    // All fields are private - they cannot be accessed directly from outside.
    // We use getter and setter methods to access them.
    // ============================================================
    static class Person implements Displayable {  // Person now uses the Displayable interface

        private String name;    // private = hidden from outside
        private double balance; // private = hidden from outside

        // OOP CONCEPT 6: CONSTRUCTOR OVERLOADING
        // Two constructors with the same name but different parameters
        Person(String name) {
            this(name, 0.0); // Calls the second constructor
        }

        Person(String name, double balance) {
            // OOP CONCEPT 7: FINAL KEYWORD
            // We use a local final variable to make sure name is cleaned once and reused
            final String cleanedName = (name == null) ? "" : name.trim();
            this.name = cleanedName;
            this.balance = balance;
        }

        // Getter method - used to READ the private field 'name'
        String getName() {
            return name;
        }

        // Getter method - used to READ the private field 'balance'
        double getBalance() {
            return balance;
        }

        // Setter method - used to CHANGE the private field 'balance'
        void setBalance(double balance) {
            this.balance = balance;
        }

        // Method to add or subtract from balance
        void addToBalance(double amount) {
            this.balance = this.balance + amount;
        }

        // OOP CONCEPT 3: METHOD OVERRIDING
        // toString() is a method from the built-in Object class.
        // We are overriding it to show our own message.
        @Override
        public String toString() {
            return "Person{name='" + name + "', balance=" + balance + "}";
        }

        // OOP CONCEPT 1: ABSTRACTION (implementing the interface)
        // We are giving our own implementation of the display() method from Displayable interface
        @Override
        public void display() {
            System.out.println("Member: " + name + " | Balance: " + balance);
        }
    }


    // ============================================================
    // Expense class - stores info about one expense
    // OOP CONCEPT 4: ENCAPSULATION - all fields are private
    // ============================================================
    static class Expense implements Displayable {  // Expense also uses the Displayable interface

        private double amount;
        private Person paidBy;
        private List<Person> splitAmong;
        private List<Double> splitAmounts;
        private String splitType;

        Expense(double amount, Person paidBy, List<Person> splitAmong, List<Double> splitAmounts, String splitType) {
            this.amount = amount;
            this.paidBy = paidBy;
            this.splitAmong = splitAmong;
            this.splitAmounts = splitAmounts;
            this.splitType = splitType;
        }

        double getAmount() {
            return amount;
        }

        Person getPaidBy() {
            return paidBy;
        }

        List<Person> getSplitAmong() {
            return splitAmong;
        }

        List<Double> getSplitAmounts() {
            return splitAmounts;
        }

        String getSplitType() {
            return splitType;
        }

        // OOP CONCEPT 1: ABSTRACTION (implementing the interface method)
        // display() is required because Expense implements Displayable
        @Override
        public void display() {
            System.out.println("Amount: " + amount);
            System.out.println("Paid by: " + paidBy.getName());
            System.out.println("Split type: " + splitType);
            System.out.println("Split details:");
            for (int j = 0; j < splitAmong.size(); j++) {
                System.out.println("  - " + splitAmong.get(j).getName() + " : " + splitAmounts.get(j));
            }
        }
    }


    // ============================================================
    // Group class - stores members and expenses
    // OOP CONCEPT 4: ENCAPSULATION - private fields with public methods
    // ============================================================
    static class Group {

        private String name;
        private List<Person> members;
        private List<Expense> expenses;

        Group(String name) {
            this.name = (name == null) ? "" : name.trim();
            this.members = new ArrayList<>();
            this.expenses = new ArrayList<>();
        }

        String getName() {
            return name;
        }

        List<Person> getMembers() {
            return Collections.unmodifiableList(members);
        }

        void addMember(Person person) {
            if (person == null || person.getName().isEmpty()) {
                return;
            }
            members.add(person);
        }

        Person getPerson(String personName) {
            if (personName == null) {
                return null;
            }

            for (Person member : members) {
                if (member.getName().equalsIgnoreCase(personName.trim())) {
                    return member;
                }
            }
            return null;
        }

        List<Expense> getExpenses() {
            return expenses;
        }

        // ============================================================
        // OOP CONCEPT 5: POLYMORPHISM (Method call through parent reference)
        // splitStrategy can be EqualSplit OR SmartSplit
        // We don't care which one it is - we just call calculateSplit()
        // The correct version runs automatically. This is Polymorphism!
        // ============================================================
        void addExpense(double amount, Person paidBy, List<Person> splitAmong, SplitStrategy splitStrategy, String splitType) {

            if (paidBy == null || splitAmong == null || splitAmong.size() == 0) {
                return;
            }

            // Polymorphism in action: calculateSplit works for both EqualSplit and SmartSplit
            List<Double> splitAmounts = splitStrategy.calculateSplit(amount, splitAmong.size());

            // Show which split type is being used (Polymorphism again - overridden method)
            splitStrategy.showSplitType();

            if (splitAmounts == null || splitAmounts.size() != splitAmong.size()) {
                return;
            }

            Expense expense = new Expense(amount, paidBy, splitAmong, splitAmounts, splitType);
            expenses.add(expense);

            paidBy.addToBalance(amount);

            for (int i = 0; i < splitAmong.size(); i++) {
                Person person = splitAmong.get(i);
                double splitAmount = splitAmounts.get(i);
                person.addToBalance(-splitAmount);
            }
        }
    }


    // ============================================================
    // main method - program starts from here
    // ============================================================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Group group = null;

        while (true) {
            System.out.println("\n1. Create Group");
            System.out.println("2. Add Members");
            System.out.println("3. View Members");
            System.out.println("4. Add Expense");
            System.out.println("5. View Expenses");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = getIntInput(scanner);

            if (choice == 1) {
                group = createGroup(scanner);
            } else if (choice == 2) {
                addMembersToGroup(scanner, group);
            } else if (choice == 3) {
                viewMembers(group);
            } else if (choice == 4) {
                addExpenseToGroup(scanner, group);
            } else if (choice == 5) {
                viewExpenses(group);
            } else if (choice == 6) {
                System.out.println("Thank you for using Smart Split.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    static Group createGroup(Scanner scanner) {
        System.out.print("Enter group name: ");
        String groupName = scanner.nextLine();

        Group group = new Group(groupName);
        System.out.println("Group created successfully.");
        return group;
    }

    static void addMembersToGroup(Scanner scanner, Group group) {
        if (group == null) {
            System.out.println("Please create a group first.");
            return;
        }

        System.out.print("How many members do you want to add? ");
        int memberCount = getIntInput(scanner);

        if (memberCount <= 0) {
            System.out.println("Please enter a valid member count.");
            return;
        }

        for (int i = 1; i <= memberCount; i++) {
            System.out.print("Enter member " + i + " name: ");
            String memberName = scanner.nextLine();

            if (memberName.trim().isEmpty()) {
                System.out.println("Member name cannot be empty.");
                return;
            }

            if (group.getPerson(memberName) != null) {
                System.out.println("Member '" + memberName + "' already exists.");
                return;
            }

            // OOP CONCEPT 2: OBJECT CREATION
            // Creating a new Person object using the constructor
            Person person = new Person(memberName);
            group.addMember(person);
        }

        System.out.println("Members added successfully.");
    }

    static void viewMembers(Group group) {
        if (group == null) {
            System.out.println("Please create a group first.");
            return;
        }

        if (group.getMembers().size() == 0) {
            System.out.println("No members added yet.");
            return;
        }

        System.out.println("Members in group " + group.getName() + ":");

        // OOP CONCEPT 1: ABSTRACTION - calling display() from the Displayable interface
        // We don't need to know HOW it works inside, we just call display()
        for (int i = 0; i < group.getMembers().size(); i++) {
            Person person = group.getMembers().get(i);
            person.display();
        }

        // ============================================================
        // SETTLEMENT SUMMARY - shows who owes whom in plain English
        // balance > 0 means this person paid more than their share (others owe them)
        // balance < 0 means this person owes money to someone else
        // balance = 0 means this person is settled up
        // ============================================================
        System.out.println("\n--- Settlement Summary ---");

        List<Person> members = new ArrayList<>(group.getMembers());

        boolean anySettlement = false;

        for (int i = 0; i < members.size(); i++) {
            Person creditor = members.get(i);  // person who is owed money (positive balance)

            if (creditor.getBalance() > 0.001) {
                for (int j = 0; j < members.size(); j++) {
                    Person debtor = members.get(j);  // person who owes money (negative balance)

                    if (debtor.getBalance() < -0.001) {
                        double owedAmount = Math.min(creditor.getBalance(), Math.abs(debtor.getBalance()));
                        System.out.printf("%s owes %s : %.2f%n", debtor.getName(), creditor.getName(), owedAmount);
                        anySettlement = true;
                    }
                }
            }
        }

        if (!anySettlement) {
            System.out.println("Everyone is settled up!");
        }

        System.out.println("--------------------------");
    }

    static void addExpenseToGroup(Scanner scanner, Group group) {
        if (group == null) {
            System.out.println("Please create a group first.");
            return;
        }

        if (group.getMembers().size() == 0) {
            System.out.println("Please add members first.");
            return;
        }

        System.out.print("Enter expense amount: ");
        double amount = getDoubleInput(scanner);

        System.out.println("Members in group:");
        for (int i = 0; i < group.getMembers().size(); i++) {
            System.out.println((i + 1) + ". " + group.getMembers().get(i).getName());
        }

        System.out.print("Enter payer name: ");
        String payerName = scanner.nextLine();

        Person paidBy = group.getPerson(payerName);

        if (paidBy == null) {
            System.out.println("Invalid payer.");
            return;
        }

        System.out.println("Choose split option:");
        System.out.println("1. Split Equally");
        System.out.println("2. Smart Split");
        System.out.print("Enter your choice: ");
        int splitChoice = getIntInput(scanner);

        if (splitChoice == 1) {

            // OOP CONCEPT 5: POLYMORPHISM
            // splitStrategy variable is of type SplitStrategy (parent/abstract class)
            // But we are storing an EqualSplit object (child class) in it
            // This is called "Upcasting" and it is a form of Polymorphism
            SplitStrategy splitStrategy = new EqualSplit();

            List<Person> splitAmong = new ArrayList<>(group.getMembers());

            group.addExpense(amount, paidBy, splitAmong, splitStrategy, "Split Equally");
            System.out.println("Expense added with equal split.");

        } else if (splitChoice == 2) {

            System.out.print("How many members are included in smart split? ");
            int smartCount = getIntInput(scanner);

            if (smartCount <= 0) {
                System.out.println("Please enter a valid member count.");
                return;
            }

            List<Person> splitAmong = new ArrayList<>();
            List<Double> customAmounts = new ArrayList<>();
            double totalSplitAmount = 0;

            for (int i = 1; i <= smartCount; i++) {
                System.out.print("Enter member " + i + " name: ");
                String memberName = scanner.nextLine();

                Person person = group.getPerson(memberName);
                if (person == null) {
                    System.out.println("Invalid member name.");
                    return;
                }

                if (splitAmong.contains(person)) {
                    System.out.println("Member already added in smart split.");
                    return;
                }

                System.out.print("Enter amount for " + person.getName() + ": ");
                double personAmount = getDoubleInput(scanner);

                splitAmong.add(person);
                customAmounts.add(personAmount);
                totalSplitAmount = totalSplitAmount + personAmount;
            }

            if (Math.abs(totalSplitAmount - amount) > 0.01) {
                System.out.println("Split amounts must be equal to total expense amount.");
                return;
            }

            // OOP CONCEPT 5: POLYMORPHISM
            // Same variable type SplitStrategy, but now storing SmartSplit object
            // When calculateSplit() is called, Java will run SmartSplit's version automatically
            SplitStrategy splitStrategy = new SmartSplit(customAmounts);

            group.addExpense(amount, paidBy, splitAmong, splitStrategy, "Smart Split");
            System.out.println("Expense added with smart split.");

        } else {
            System.out.println("Invalid split option.");
        }
    }

    static void viewExpenses(Group group) {
        if (group == null) {
            System.out.println("Please create a group first.");
            return;
        }

        if (group.getExpenses().size() == 0) {
            System.out.println("No expenses added yet.");
            return;
        }

        System.out.println("Expenses in group " + group.getName() + ":");

        for (int i = 0; i < group.getExpenses().size(); i++) {
            Expense expense = group.getExpenses().get(i);
            System.out.println("Expense " + (i + 1) + ":");

            // OOP CONCEPT 1: ABSTRACTION - calling display() from the Displayable interface
            // Expense class has its own version of display() which runs here
            expense.display();
        }
    }

    static int getIntInput(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    static double getDoubleInput(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}


// usn HARSH PANCHAL 2410111074
// USN SWAR VANIA 2410111182
