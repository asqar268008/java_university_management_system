package Models;
import Interfaces.Payable;
import Interfaces.AttendanceTrackable;
import Interfaces.LeaderShip;

public class Administrator extends Person implements Payable, AttendanceTrackable, LeaderShip {
    
    public Administrator(String name, int id) {
        super(name, id);
    }

    public void displayInfo() {
        System.out.println("Administrator Name: " + name + ", ID: " + id);
    }

    public void calculateSalary() {
        System.out.println(name + "'s salary calculated");
    }

    public void trackAttendance() {
        System.out.println(name + "'s attendance marked");
    }

    public void conductMeeting() {
        System.out.println(name + " is conducting a meeting \n");
    }
}
