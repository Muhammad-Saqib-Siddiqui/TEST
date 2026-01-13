

// ==========================================================================================================
//                 LAB 3
// ==========================================================================================================
class MyThread extends Thread {

    public void run() {
        System.out.println(
            Thread.currentThread().getName() +
            " Priority: " +
            Thread.currentThread().getPriority()
        );
    }

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setPriority(10); // High priority
        t2.setPriority(1);  // Low priority

        t1.start();
        t2.start();
    }
}




class Main extends Thread {

    public void run() {
        System.out.println("running...");
    }

    public static void main(String args[]) {

        Main t1 = new Main();
        Main t2 = new Main();

        // default names
        System.out.println("Name of t1: " + t1.getName());
        System.out.println("Name of t2: " + t2.getName());

        t1.start();
        t2.start();

        // change name of t1
        t1.setName("Hiba Fatima");

        System.out.println("After changing name of t1: " + t1.getName());
    }
}



// ==========================================================================================================
//                 LAB 4
// ==========================================================================================================
class AlphabetThread extends Thread {

    boolean running = true;

    public void run() {
        int count = 0;

        while (running && count < 26) {

            // random number between 0 to 25
            int random = (int)(Math.random() * 26);

            // convert number to alphabet
            char ch = (char) ('A' + random);

            System.out.println("Alphabet: " + ch);

            count++;

            try {
                Thread.sleep(500); // fluctuating visualization
            } catch (Exception e) {
            }
        }
    }

    // safe stop method
    public void stopThread() {
        running = false;
    }

    public static void main(String[] args) throws Exception {

        AlphabetThread t1 = new AlphabetThread();

        t1.start();   // start thread

        Thread.sleep(14000); // main thread waits
        t1.stopThread();     // stop thread safely
    }
}

// ==========================================================================================================
//                 LAB 5
// ==========================================================================================================



//==========================    1    =================================

class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    // Synchronized method ensures only one thread accesses at a time
    public synchronized void withdraw(String user, int amount) {
        System.out.println(user + " is trying to withdraw: " + amount);
        if (balance >= amount) {
            System.out.println(user + " withdrawal successful!");
            balance -= amount;
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println(user + " cannot withdraw " + amount + ". Insufficient balance!");
        }
    }
}

class UserThread extends Thread {
    private BankAccount account;
    private String userName;
    private int amount;

    public UserThread(BankAccount account, String userName, int amount) {
        this.account = account;
        this.userName = userName;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(userName, amount);
    }
}

public class JointAccountDemo {
    public static void main(String[] args) {
        BankAccount jointAccount = new BankAccount(50000);

        UserThread userA = new UserThread(jointAccount, "User A", 45000);
        UserThread userB = new UserThread(jointAccount, "User B", 20000);

        userA.start();
        userB.start();
    }
}





//==========================    2     =================================
class Printer {
    private int totalPages;

    public Printer(int totalPages) {
        this.totalPages = totalPages;
    }

    public synchronized void printJob(int pages) {
        System.out.println("Request to print " + pages + " pages");
        while (pages > totalPages) {
            System.out.println("Not enough pages. Waiting for refill...");
            try {
                wait(); // Wait until pages are refilled
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        totalPages -= pages;
        System.out.println(pages + " pages printed. Remaining pages: " + totalPages);
    }

    public synchronized void refillPages(int pages) {
        totalPages += pages;
        System.out.println("Printer refilled with " + pages + " pages. Total pages: " + totalPages);
        notifyAll(); // Notify waiting threads
    }
}

class PrintThread extends Thread {
    private Printer printer;
    private int pages;

    public PrintThread(Printer printer, int pages) {
        this.printer = printer;
        this.pages = pages;
    }

    public void run() {
        printer.printJob(pages);
    }
}

class RefillThread extends Thread {
    private Printer printer;
    private int pages;

    public RefillThread(Printer printer, int pages) {
        this.printer = printer;
        this.pages = pages;
    }

    public void run() {
        printer.refillPages(pages);
    }
}

public class PrinterDemo {
    public static void main(String[] args) throws InterruptedException {
        Printer printer = new Printer(10);

        PrintThread printJob = new PrintThread(printer, 15); // Trying to print 15 pages
        RefillThread refill = new RefillThread(printer, 10); // Refill 10 pages

        printJob.start();

        Thread.sleep(2000); // Delay to simulate refill after some time
        refill.start();
    }
}

// ==========================================================================================================
//                 LAB 6
// ==========================================================================================================
class AlphabetThread extends Thread {

    public void run() {
        for (int i = 1; i <= 26; i++) {
            int randomNum = (int)(Math.random() * 26) + 65; // 65 = 'A'
            char ch = (char) randomNum;

            System.out.println(ch);

            try {
                Thread.sleep(500); // delay for visualization
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        stop(); // thread stop (for learning purpose)
    }
}

public class PrintAlphabets {
    public static void main(String[] args) {
        AlphabetThread t = new AlphabetThread();
        t.start(); // start thread
    }
}

// ==========================================================================================================
//                 LAB 7
// ==========================================================================================================
class DeadlockSolution {

    static final Object Lock1 = new Object();
    static final Object Lock2 = new Object();
    static final Object Lock3 = new Object();

    public static void main(String[] args) {

        Runnable task = () -> {
            synchronized (Lock1) {
                System.out.println(Thread.currentThread().getName() + " locked Lock1");
                synchronized (Lock2) {
                    System.out.println(Thread.currentThread().getName() + " locked Lock2");
                    synchronized (Lock3) {
                        System.out.println(Thread.currentThread().getName() + " locked Lock3");
                    }
                }
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        Thread t3 = new Thread(task, "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}

// ==========================================================================================================
//                 LAB 8
// ==========================================================================================================

class GenericReverse {

    // Generic method
    public static <T> void printReverse(T[] array) {
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Integer[] intArray = {1, 2, 3, 4, 5};
        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4};
        Character[] charArray = {'A', 'B', 'C', 'D'};

        System.out.println("Integer Array (Reverse):");
        printReverse(intArray);

        System.out.println("Double Array (Reverse):");
        printReverse(doubleArray);

        System.out.println("Character Array (Reverse):");
        printReverse(charArray);
    }
}

//==========================================================================================================
//											LAB 9
//==========================================================================================================
                                  //=======================
                                  //QUESTION 1
                                  //Mutability & Immutability
                                  //=======================
                               
                               //Immutable class (Failed Student)
final class FailedStudent {

 private final String rollNo;
 private final String subjectCode;
 private final String subjectName;

 public FailedStudent(String rollNo, String subjectCode, String subjectName) {
     this.rollNo = rollNo;
     this.subjectCode = subjectCode;
     this.subjectName = subjectName;
 }

 // getters only (no setters)
 public String getRollNo() {
     return rollNo;
 }

 public String getSubjectCode() {
     return subjectCode;
 }

 public String getSubjectName() {
     return subjectName;
 }
}

=========================================//Mutable class (Promoted Student)
class PromotedStudent {

 private String rollNo;
 private String subjectCode;
 private String subjectName;

 public PromotedStudent(String rollNo, String subjectCode, String subjectName) {
     this.rollNo = rollNo;
     this.subjectCode = subjectCode;
     this.subjectName = subjectName;
 }

 // getters
 public String getRollNo() {
     return rollNo;
 }

 public String getSubjectCode() {
     return subjectCode;
 }

 public String getSubjectName() {
     return subjectName;
 }

 // setters (mutable behavior)
 public void setSubjectCode(String subjectCode) {
     this.subjectCode = subjectCode;
 }

 public void setSubjectName(String subjectName) {
     this.subjectName = subjectName;
 }
}

//========================================/Main class
public class Question1 {

 public static void main(String[] args) {

     System.out.println("=== Failed Student (Immutable) ===");

     FailedStudent fs =
         new FailedStudent("2019-SE-092", "CS101", "OOP");

     System.out.println("Roll No: " + fs.getRollNo());
     System.out.println("Subject Code: " + fs.getSubjectCode());
     System.out.println("Subject Name: " + fs.getSubjectName());

     System.out.println("\n=== Promoted Student (Mutable) ===");

     PromotedStudent ps =
         new PromotedStudent("2019-SE-050", "CS201", "DSA");

     // changing values (allowed)
     ps.setSubjectName("Operating Systems");

     System.out.println("Roll No: " + ps.getRollNo());
     System.out.println("Subject Code: " + ps.getSubjectCode());
     System.out.println("Subject Name: " + ps.getSubjectName());
 }
}
//====================================================================================================================
//=======================
//QUESTION 2
//Mathematical Formulas
//=======================

//Immutable constant class
final class MathConstant {
 public static final double PI = 3.14159;
}

//Mutable radius class
class Radius {

 private double r;

 public Radius(double r) {
     this.r = r;
 }

 public double getR() {
     return r;
 }

 public void setR(double r) {
     this.r = r;
 }
}

//Calculator class
class FormulaCalculator {

 public static double circumference(Radius rad) {
     return 2 * MathConstant.PI * rad.getR();
 }

 public static double areaOfCircle(Radius rad) {
     return MathConstant.PI * rad.getR() * rad.getR();
 }

 public static double volumeOfSphere(Radius rad) {
     return (4.0 / 3.0) * MathConstant.PI * Math.pow(rad.getR(), 3);
 }

 public static double surfaceAreaOfSphere(Radius rad) {
     return 4 * MathConstant.PI * rad.getR() * rad.getR();
 }
}

//Main class
public class Question2 {

 public static void main(String[] args) {

     Radius r = new Radius(5);

     System.out.println("Radius: " + r.getR());

     System.out.println("Circumference of Circle: " +
         FormulaCalculator.circumference(r));

     System.out.println("Area of Circle: " +
         FormulaCalculator.areaOfCircle(r));

     System.out.println("Volume of Sphere: " +
         FormulaCalculator.volumeOfSphere(r));

     System.out.println("Surface Area of Sphere: " +
         FormulaCalculator.surfaceAreaOfSphere(r));
 }
}

//==========================================================================================================
//                                          LAB 10
//==========================================================================================================

import java.util.*;

public class Lab11_Collections {

    public static void main(String[] args) {

        /* ================= LIST ================= */
        System.out.println("----- LIST (ArrayList) -----");

        List<String> students = new ArrayList<>();

        students.add("Ali");
        students.add("Ahmed");
        students.add("Sara");
        students.add("Ali");   // duplicate allowed

        System.out.println("Student List: " + students);
        System.out.println("Student at index 1: " + students.get(1));

        students.remove("Ahmed");
        System.out.println("After removing Ahmed: " + students);
        System.out.println("Total Students: " + students.size());


        /* ================= STACK ================= */
        System.out.println("\n----- STACK -----");

        Stack<Integer> marks = new Stack<>();

        marks.push(70);
        marks.push(80);
        marks.push(90);

        System.out.println("Stack: " + marks);
        System.out.println("Top element (peek): " + marks.peek());

        marks.pop();
        System.out.println("After pop: " + marks);


        /* ================= QUEUE ================= */
        System.out.println("\n----- QUEUE -----");

        Queue<String> queue = new LinkedList<>();

        queue.add("Student 1");
        queue.add("Student 2");
        queue.add("Student 3");

        System.out.println("Queue: " + queue);
        System.out.println("Front element (peek): " + queue.peek());

        queue.poll();
        System.out.println("After poll: " + queue);
    }
}
