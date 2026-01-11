package studentapp.main;

import studentapp.model.*;
import studentapp.service.*;
import java.util.*;

public class StudentApp
{
    public void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while(true)
        {
            System.out.println("--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View all Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Analyze Marks");
            System.out.println("7. Exit");
            System.out.print("Choose a number : ");

            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    int id;
                    while(true)
                    {
                        System.out.print("Enter Id: ");
                        id = sc.nextInt();
                        if(service.idExists(id))
                        {
                            System.out.println("ID already exista. Enter new ID");
                        }
                        else{
                            break;
                        }
                    }
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    service.addStudent(new Student(id, name, marks));
                    System.out.println("Student added");
                    break;
                case 2:
                    List<Student> list = service.getAllStudents();
                    if(list.isEmpty())
                    {
                        System.out.println("No students found");
                    }
                    else
                    {
                        System.out.println();
                        list.forEach(System.out::println);  
                        System.out.println();  
                    }
                    break;
                case 3:
                    System.out.println("1.Search by ID  2.Search by Name");
                    System.out.println("Enter(1 or 2): ");
                    int opt = sc.nextInt();
                    sc.nextLine();

                    if (opt == 1)
                    {
                        System.out.print("Enter ID: ");
                        service.searchById(sc.nextInt())
                                .forEach(System.out::println);
                    }
                    else
                    {
                        System.out.print("Enter Name: ");
                        service.searchByName(sc.nextLine())
                            .forEach(System.out::println);
                    }
                    break;
                case 4:
                    System.out.print("Enter Id: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter new Marks: ");
                    int newMarks = sc.nextInt();
                    System.out.println(service.updateMarks(uid, newMarks)?"Updated":"Student not found");
                    break;
                case 5:
                    System.out.print("Enter Id: ");
                    System.err.println(service.deleteStudent(sc.nextInt())?"Deleted":"Student not found");
                    break;
                case 6:
                    service.analyzeMarks();
                    service.marksSummary();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }  
    }
}
