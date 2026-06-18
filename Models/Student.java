package Models;
import Interfaces.Evaluatable;
import Interfaces.AttendanceTrackable;

public class Student extends Person implements Evaluatable, AttendanceTrackable {
    
    public Student(String name, int id) {
        super(name, id);
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name + ", ID: " + id + "\n");
    }

    public void evaluatePerformance() {
        System.out.println(name + "'s performance evaluated");
    }

    public void trackAttendance() {
        System.out.println(name + "'s attendance marked \n");
    }
}
