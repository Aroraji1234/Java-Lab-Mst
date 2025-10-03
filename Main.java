import java.util.*;
class EmptyStudentListException extends Exception {
    public EmptyStudentListException(String message) {
        super(message);
    }
}
class StudentManager {
    private ArrayList<String> studentList = new ArrayList<>();
    public void addStudent(String name) {
        studentList.add(name);
        System.out.println(name + " added successfully!");
    }
    public void removeStudent(String name) {
        if (studentList.remove(name)) {
            System.out.println(name + " removed successfully!");
        } else {
            System.out.println(name + " not found in the list.");
        }
    }
    public void displayStudents() throws EmptyStudentListException {
        if (studentList.isEmpty()) {
            throw new EmptyStudentListException("Student list is empty!");
        }
        Collections.sort(studentList);
        System.out.println("Sorted names: " + studentList);
    }
    public void clearStudents() {
        studentList.clear();
        System.out.println("All students cleared!");
    }
}
class NumberManager {
    private ArrayList<Integer> numbers = new ArrayList<>();
    public void addNumber(String input) {
        try {
            int num = Integer.parseInt(input);
            numbers.add(num);
            System.out.println(num + " added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input, please enter a valid integer.");
        }
    }
    public void displayNumbers() {
        if (numbers.isEmpty()) {
            System.out.println("Number list is empty!");
        } else {
            System.out.println("Numbers: " + numbers);
        }
    }
    public void calculateAverage() {
        try {
            if (numbers.isEmpty()) {
                throw new ArithmeticException("List is empty, cannot divide by zero.");
            }
            double sum = 0;
            for (int num : numbers) sum += num;
            double avg = sum / numbers.size();
            System.out.println("Average: " + avg);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void clearNumbers() {
        numbers.clear();
        System.out.println("All numbers cleared!");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        NumberManager nm = new NumberManager();
        int choice;

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Student Manager");
            System.out.println("2. Number Manager");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1: 
                    int studentChoice;
                    do {
                        System.out.println("\n--- Student Menu ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. Remove Student");
                        System.out.println("3. Display Students");
                        System.out.println("4. Clear Students");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        studentChoice = sc.nextInt();
                        sc.nextLine();

                        switch (studentChoice) {
                            case 1:
                                System.out.print("Enter student name: ");
                                String name = sc.nextLine();
                                sm.addStudent(name);
                                break;
                            case 2:
                                System.out.print("Enter student name to remove: ");
                                String removeName = sc.nextLine();
                                sm.removeStudent(removeName);
                                break;
                            case 3:
                                try {
                                    sm.displayStudents();
                                } catch (EmptyStudentListException e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;
                            case 4:
                                sm.clearStudents();
                                break;
                            case 5:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice! Try again.");
                        }
                    } while (studentChoice != 5);
                    break;

                case 2: 
                    int numberChoice;
                    do {
                        System.out.println("\n--- Number Menu ---");
                        System.out.println("1. Add Number");
                        System.out.println("2. Display Numbers");
                        System.out.println("3. Calculate Average");
                        System.out.println("4. Clear Numbers");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        numberChoice = sc.nextInt();
                        sc.nextLine();

                        switch (numberChoice) {
                            case 1:
                                System.out.print("Enter number (or type anything invalid to test exception): ");
                                String input = sc.nextLine();
                                nm.addNumber(input);
                                break;
                            case 2:
                                nm.displayNumbers();
                                break;
                            case 3:
                                nm.calculateAverage();
                                break;
                            case 4:
                                nm.clearNumbers();
                                break;
                            case 5:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice! Try again.");
                        }
                    } while (numberChoice != 5);
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
