package Models;
import Interfaces.LeaderShip;

public class HeadOfDepartment extends Professor implements LeaderShip {
    
    public HeadOfDepartment(String name, int id) {
        super(name, id);
    }

    public void displayInfo() {
        System.out.println("Head of Department Name: " + name + ", ID: " + id + "\n");
    }

    public void calculateSalary() {
        System.out.println(name + "'s salary calculated");
    }

    public void conductMeeting() {
        System.out.println(name + " is conducting a department meeting");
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
