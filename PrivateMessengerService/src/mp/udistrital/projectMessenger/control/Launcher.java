package mp.udistrital.projectMessenger.control;

import mp.udistrital.projectMessenger.mediator.Mediator;
import mp.udistrital.projectMessenger.mediator.ProjectManager;
import mp.udistrital.projectMessenger.component.Developer;
import mp.udistrital.projectMessenger.component.Tester;
import mp.udistrital.projectMessenger.component.Manager;

public class Launcher {
    
    public static void main(String[] args) {
        System.out.println(" -INTERNAL MESSAGING SYSTEM- ");
        System.out.println("");
        
        Mediator pm = new ProjectManager();
        
        Developer devJuan = new Developer("Juan", pm);
        Tester testerAna = new Tester("Ana", pm);
        Manager managerLuis = new Manager("Luis", pm);
        
        System.out.println("");
        System.out.println("Subscribe users to PM");
        pm.registerComponent(devJuan);
        pm.registerComponent(testerAna);
        pm.registerComponent(managerLuis);
        
        System.out.println("");
        System.out.println("Developer sends message");
        devJuan.sendMessage("Ready the login module, please test.");
        
        System.out.println("");
        System.out.println("Tester sends message");
        testerAna.sendMessage("Bug found in validation.");
        
        System.out.println("");
        System.out.println("Manager sends message");
        managerLuis.sendMessage("Sprint review tomorrow at 9am.");
        
        System.out.println("");
        System.out.println("-PM SYSTEM FINISHED-");
    }
}