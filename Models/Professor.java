package Models;
import Interfaces.Payable;
import Interfaces.Researchable;
import Interfaces.Evaluatable;
import Interfaces.AttendanceTrackable;

public class Professor extends Person implements Payable, Researchable, Evaluatable, AttendanceTrackable {
    
    public Professor(String name, int id) {
        super(name, id);
    }

    public void displayInfo() {
        System.out.println("Professor Name: " + name + ", ID: " + id + "\n");
    }
    
    public void calculateSalary() {
        System.out.println(name + "'s salary calculated");
    }

    public void conductResearch() {
        System.out.println(name + " is conducting research");
    }

    public void evaluatePerformance() {
        System.out.println(name + "'s performance evaluated");
    }

    public void trackAttendance() {
        System.out.println(name + "'s attendance marked \n");
    }
}
