package task3;
import java.util.ArrayList;
import java.util.Scanner;
class Task 
{
    String title;
    boolean isCompleted;
    Task(String title) 
    {
        this.title = title;
        this.isCompleted = false;
    }
    void markComplete() 
    {
        isCompleted = true;
    }
    void displayTask(int index) 
    {
        String status=isCompleted?"Completed":"Not Completed";
        System.out.println(index+"."+title+"-"+status);
    }
}
public class ToDoApp
{
    static ArrayList<Task> taskList = new ArrayList<>();
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        while(true) 
        {
            System.out.println("\n--TO-DO LIST MENU--");
            System.out.println("1.Add Task");
            System.out.println("2.View Tasks");
            System.out.println("3.Mark as Complete");
            System.out.println("4.Exit");
            System.out.print("Enter Your Choice:");
            String input=sc.nextLine();
            if(input.isEmpty()) 
            {
                System.out.println("Please enter a valid number!");
                continue;
            }
            int choice;
            try 
            {
                choice=Integer.parseInt(input);
            } 
            catch(NumberFormatException e) 
            {
                System.out.println("Invalid input! Enter numbers only.");
                continue;
            }
            switch(choice)
            {
              
             case 1:System.out.print("Enter task to add: ");
                    String title = sc.nextLine();
                    taskList.add(new Task(title));
                    System.out.println("Task added successfully");
                    break;
                
             case 2:if(taskList.isEmpty()) 
                    {
                      System.out.println("No tasks available.");
                    } 
                    else 
                    {
                      System.out.println("List of tasks");
                       for(int i=0;i<taskList.size();i++)
                       {
                            taskList.get(i).displayTask(i+1);
                        }
                    }
                    break;
             case 3:if(taskList.isEmpty()) 
                   {
                        System.out.println("No tasks available");
                        break;
                    }
                    System.out.print("Enter task number to mark complete: ");
                    String taskInput=sc.nextLine();
                    try 
                    {
                        int taskNumber=Integer.parseInt(taskInput);
                        if(taskNumber>0&&taskNumber<=taskList.size())
                        {
                            taskList.get(taskNumber-1).markComplete();
                            System.out.println("Task marked as completed!");
                        } 
                        else
                        {
                            System.out.println("Invalid task number");
                        }
                    } 
                    catch(NumberFormatException e) 
                    {
                        System.out.println("Please enter a valid number");
                    }
                    break;
             case 4:System.out.println("Exiting application...");
                    return;
             default:System.out.println("Invalid choice! Try again");
            }
        }
    }
}
