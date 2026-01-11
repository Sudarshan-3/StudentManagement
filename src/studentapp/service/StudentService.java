package studentapp.service;

import studentapp.dao.StudentDAO;
import studentapp.model.Student;
import java.util.*;

public class StudentService
{
    private StudentDAO dao = new StudentDAO();

    // Id exists
    public boolean idExists(int id)
    {
        return dao.idExists(id);
    }

    // Add students
    public void addStudent(Student s)
    {
        dao.addStudent(s);
    }

    // Get all Students
    public List<Student> getAllStudents()
    {
        return dao.getAllStudents();
    }

    // Find by Id
    public List<Student> searchById(int id)
    {
       return dao.searchById(id);
    }

    // By name
    public List<Student> searchByName(String name)
    {
        return dao.searchByName(name);
    }

    // Update marks
    public boolean updateMarks(int id, int newMarks)
    {
        return dao.updateMarks(id, newMarks);
    }

    public void marksSummary()
    {



        System.out.println("\nHighest Marks:");
        dao.getHighestMarks()
        .forEach(System.out::println);

        System.out.println("\nLowest Marks:");
        dao.getLowestMarks()
        .forEach(System.out::println);

        System.out.println("\nTop 3 Students:");
        dao.getTop3Students()
        .forEach(System.out::println);

        System.out.println("-------------------------\n");
    }

    // Delete Student
    public boolean deleteStudent(int id)
    {
        return dao.deleteStudent(id);
    }

    // Avg and max marks using Threads and stream
    public void analyzeMarks() throws Exception
    {
        System.out.println("\n---- MARKS SUMMARY ----");
        List<Student> snap = new ArrayList<>(dao.getAllStudents());
        Thread avgMarks = new Thread(() ->{
            double avg = snap.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);
            

            System.out.printf("\nAverage Marks: %.2f%n",avg);
        });

        Thread maxMarks = new Thread(() -> {
            double max = snap.stream()
                .mapToInt(Student::getMarks)
                .max()
                .orElse(0);
            System.out.println("\nMaximum marks: "+max);
        });

        //maxMarks.getPriority();
        avgMarks.start();
        maxMarks.start();


        avgMarks.join();
        maxMarks.join();

    }


}
