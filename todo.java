
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class todo{

    /* private static void viewTask() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

   /* private static void addTask(Scanner scanner) {
        throw new UnsupportedOperationException("Not supported yet.");
    } */
    String description;
    int proiority;
    boolean ISdone;
    // define the array to store the tasks
    public static ArrayList<Task> tasks = new ArrayList<>();
    public static void main(String[] args){
        //System.out.println("hello how are you? ");
        // an arraylist to store tasks
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        // write a do while loop to keep printing as far as user does not input 0
        do{
            // print the first set of messages
            System.out.println("---TO-DO-LIST---");
            System.out.println("1. ADD TASK");
            System.out.println("2. VIEW TASK");
            System.out.println("3. DELETE TASK");
            System.out.println("4. DONE TASK");
            System.out.println("0. EXIT PROGRAM");
            System.out.println("ENTER YOUR CHOICE: ");
            try{
            choice = scanner.nextInt(); // quick change here
            }
            catch(InputMismatchException e){
                System.out.println("enter a valid number. ");
                scanner.nextLine();
            }

            // write the switch case for the scanner and add the functions to view the task and add task
            switch (choice){
                case 1 -> addTask(scanner);
                case 2 -> viewTask();
                case 3 -> deleteTask(scanner);
                case 4 -> markTaskDone(scanner);
                case 0 -> System.out.println("Good bye from the task viewer");
                default -> System.out.println("Invalid choice");

            }

        }
        while(choice != 0);
    }
    // implement the delete task yourself
    private static void addTask(Scanner scanner) {
       //throw new UnsupportedOperationException("Not supported yet.");
      System.out.println("add your task description: ");
      scanner.nextLine();
      String description = scanner.nextLine();
      tasks.add(new Task(description));
      System.out.println("New task added");
    }
  
    // the view task function
    private static void viewTask() {
        //throw new UnsupportedOperationException("Not supported yet.");
        if(tasks.isEmpty()){
            System.out.println("no current task to do here again! ");
        }
        else{
            for(int i = 0; i < tasks.size(); i++){
                System.out.println((i + 1) + "." + tasks.get(i).description);
            }
        }
    }
    // function to delete tasks
    private static void deleteTask(Scanner scanner){
        // print user instruction i.e which task are you deleting.
        // print all the current task available
        System.out.println("which of these tasks are you deleting! ");
        viewTask();
        scanner.nextLine();
        String description = scanner.nextLine();
       // if (words.contains(target)) {
        // check for the target
        boolean found = false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getDescription().equals(description)) {
                tasks.remove(i);
                found = true;
                System.out.println("Task deleted");
                break;
            }
        }
        if (!found) {
            System.out.println("task not found, re-check it well!!");
        }

    }
    // function to add new task
      private static void markTaskDone(Scanner scanner){
        viewTask();
        if(tasks.isEmpty()) return;
        // print a message for the user
        System.out.println("Enter the task you want to be done.");
        // scan for the user input
        int tasknumber = scanner.nextInt();
        scanner.nextLine();
        if(tasknumber > 0 && tasknumber <= tasks.size()){
           tasks.get(tasknumber -1).markDone();
           System.out.println("task done for the day! ");

        }
        else{
             System.out.println("Invalid task number.");
        }


      }


    static class Task {

        private final String description;
        private boolean isDone;

    public Task(String description) {
        this.description = description;
        this.isDone = false;
    }
    public String getDescription(){
        return description;
    }
    public void markDone(){
        isDone = true;
    }
    }
    // implement the delete task yourself.
    // implement prioritizing task too.
    // implement exceptions in java
}
