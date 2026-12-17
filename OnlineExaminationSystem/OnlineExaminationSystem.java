import java.util.Scanner;

// PARENT CLASS
class User {
    private String name;
    private String username;
    private String password;

    // CONSTRUCTOR 1
    User(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;
    }

    // CONSTRUCTOR 2 - CONSTRUCTOR OVERLOADING
    User(String username, String password) {
        this("User", username, password);
    }

    public String getName() {
        return name;
    }

    public boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    public void displayRole() {
        System.out.println("Logged in as User");
    }
}

// CHILD CLASS - INHERITANCE
class Student extends User {

    Student(String name, String username, String password) {
        super(name, username, password);
    }

    // METHOD OVERRIDING
    @Override
    public void displayRole() {
        System.out.println("Logged in as Student");
    }
}

// CHILD CLASS - INHERITANCE
class Admin extends User {

    Admin(String name, String username, String password) {
        super(name, username, password);
    }

    // METHOD OVERRIDING
    @Override
    public void displayRole() {
        System.out.println("Logged in as Admin");
    }
}

// QUESTION CLASS
class Question {
    private String questionText;
    private String[] options;
    private int correctAnswer;

    Question(String questionText, String[] options, int answer) {
        this.questionText = questionText;
        this.options = options;
        correctAnswer = answer;
    }

    public void displayQuestion(int number) {
        System.out.println("\n" + number + ". " + questionText);

        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean isCorrect(int answer) {
        return answer == correctAnswer;
    }
}

// EXAM CLASS
class Exam {
    private String examName;
    private Question[] questions;
    private int questionCount;

    Exam(String name) {
        examName = name;
        questions = new Question[50];
        questionCount = 0;
    }

    public void addQuestion(Question q) {
        if (questionCount < 50) {
            questions[questionCount] = q;
            questionCount++;

        } else {
            System.out.println("Question limit reached!");
        }
    }

    public String getExamName() {
        return examName;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    public Question getQuestion(int index) {
        return questions[index];
    }

    public void displayQuestions() {
        System.out.println("\nExam: " + examName);

        for (int i = 0; i < questionCount; i++) {
            questions[i].displayQuestion(i + 1);
        }
    }
}

// RESULT CLASS
class Result {
    private String studentName;
    private int score;
    private int totalQuestions;

    Result(String name, int score, int total) {
        studentName = name;
        this.score = score;
        totalQuestions = total;
    }

    public void displayResult() {
        double percentage = 0;

        if (totalQuestions != 0) {
            percentage = score * 100.0 / totalQuestions;
        }

        System.out.println("\n========== EXAM RESULT ==========");
        System.out.println("Student Name : " + studentName);
        System.out.println("Marks        : " + score + "/" + totalQuestions);
        System.out.printf("Percentage   : %.2f%%\n", percentage);
        System.out.println("=================================");
    }
}

// MAIN CLASS
public class OnlineExaminationSystem {

    Scanner sc = new Scanner(System.in);

    Student[] students = new Student[10];
    Result[] results = new Result[100];

    int studentCount = 0;
    int resultCount = 0;

    Exam exam = new Exam("Java Fundamentals");

    // MAIN CLASS CONSTRUCTOR
    OnlineExaminationSystem() {

        // SAMPLE STUDENT ACCOUNT
       // SAMPLE STUDENT ACCOUNTS

students[studentCount] =
    new Student("Student One", "student", "1234");
studentCount++;

students[studentCount] =
    new Student("Student Two", "student2", "2345");
studentCount++;

students[studentCount] =
    new Student("Student Three", "student3", "3456");
studentCount++;

students[studentCount] =
    new Student("Student Four", "student4", "4567");
studentCount++;

        addSampleQuestions();
    }

    // ADDING SAMPLE QUESTIONS
    void addSampleQuestions() {

        exam.addQuestion(new Question(
            "Which language is used for Java programming?",
            new String[]{"Java", "HTML", "CSS", "SQL"}, 1));

        exam.addQuestion(new Question(
            "Which keyword is used to create a class in Java?",
            new String[]{"define", "class", "new", "object"}, 2));

        exam.addQuestion(new Question(
            "Which method is the entry point of a Java program?",
            new String[]{"start()", "run()", "main()", "print()"}, 3));

        exam.addQuestion(new Question(
            "Which concept allows one class to acquire another class's properties?",
            new String[]{"Encapsulation", "Inheritance",
                          "Abstraction", "Compilation"}, 2));

        exam.addQuestion(new Question(
            "Which symbol is used to end a Java statement?",
            new String[]{".", ",", ":", ";"}, 4));
    }

    // MAIN MENU
    void start() {

        Admin admin = new Admin(
            "Administrator", "admin", "admin123");

        int choice;

        do {
            System.out.println("\n===== ONLINE EXAMINATION MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                adminLogin(admin);
            } else if (choice == 2) {
                studentLogin();
            } else if (choice == 3) {
                System.out.println("Thank you for using the system!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    // ADMIN LOGIN
    void adminLogin(Admin admin) {

        System.out.print("Enter admin username: ");
        String username = sc.nextLine();

        System.out.print("Enter admin password: ");
        String password = sc.nextLine();

        // POLYMORPHISM
        User currentUser = admin;

        if (currentUser.login(username, password)) {
            currentUser.displayRole();
            adminMenu();
        } else {
            System.out.println("Invalid admin username or password.");
        }
    }

    // ADMIN MENU
    void adminMenu() {

        int choice;

        do {
            System.out.println("\n----- ADMIN MENU -----");
            System.out.println("1. View Questions");
            System.out.println("2. Add Question");
            System.out.println("3. View Student Results");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                exam.displayQuestions();
            } else if (choice == 2) {
                addQuestion();
            } else if (choice == 3) {
                viewResults();
            } else if (choice == 4) {
                System.out.println("Admin logged out.");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    // ADD QUESTION
    void addQuestion() {

        System.out.print("Enter question: ");
        String questionText = sc.nextLine();

        String[] options = new String[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Enter option " + (i + 1) + ": ");
            options[i] = sc.nextLine();
        }

        System.out.print("Enter correct option number (1-4): ");
        int answer = sc.nextInt();
        sc.nextLine();

        if (answer >= 1 && answer <= 4) {
            Question q = new Question(questionText, options, answer);
            exam.addQuestion(q);
        } else {
            System.out.println("Invalid answer number. Question not added.");
        }
    }

    // VIEW STUDENT RESULTS
    void viewResults() {

        if (resultCount == 0) {
            System.out.println("No student results available.");
        } else {
            for (int i = 0; i < resultCount; i++) {
                results[i].displayResult();
            }
        }
    }

    // STUDENT LOGIN
    void studentLogin() {

        System.out.print("Enter student username: ");
        String username = sc.nextLine();

        System.out.print("Enter student password: ");
        String password = sc.nextLine();

        for (int i = 0; i < studentCount; i++) {

            // POLYMORPHISM
            User currentUser = students[i];

            if (currentUser.login(username, password)) {
                currentUser.displayRole();
                studentMenu(students[i]);
                return;
            }
        }

        System.out.println("Invalid student username or password.");
    }

    // STUDENT MENU
    void studentMenu(Student student) {

        int choice;

        do {
            System.out.println("\n----- STUDENT MENU -----");
            System.out.println("1. Take Examination");
            System.out.println("2. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                takeExam(student);
            } else if (choice == 2) {
                System.out.println("Student logged out.");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 2);
    }

    // TAKE EXAMINATION
    void takeExam(Student student) {

        int count = exam.getQuestionCount();

        if (count == 0) {
            System.out.println("No questions are available.");
            return;
        }

        int score = 0;

        System.out.println("\nStarting Exam: " + exam.getExamName());
        System.out.println("Answer each question by entering 1, 2, 3 or 4.");

        for (int i = 0; i < count; i++) {

            Question q = exam.getQuestion(i);
            q.displayQuestion(i + 1);

            System.out.print("Your answer: ");
            int answer = sc.nextInt();
            sc.nextLine();

            if (q.isCorrect(answer)) {
                score++;
            }
        }

        System.out.println("\nExam submitted successfully!");

        Result result = new Result(
            student.getName(), score, count);

        if (resultCount < 100) {
            results[resultCount] = result;
            resultCount++;
            result.displayResult();
        } else {
            System.out.println("Result storage is full.");
        }
    }

    // PROGRAM EXECUTION STARTS HERE
    public static void main(String[] args) {

        OnlineExaminationSystem system =
            new OnlineExaminationSystem();

        system.start();
    }
}
