package mp.udistrital.projectMessenger.mediator;

import mp.udistrital.projectMessenger.component.Component;
import java.util.ArrayList;
import java.util.List;

public class ProjectManager implements Mediator {
    private List<Component> components = new ArrayList<>();
    
    @Override
    public void registerComponent(Component component) {
        components.add(component);
        System.out.println("New user registered in the system");
    }
    
    @Override
    public void sendMessage(String message, Component sender) {
        System.out.println("[PM] receives message from " + sender.getName());
        System.out.println("[PM] forwards to " + sender.getName());
        
        String senderType = sender.getClass().getSimpleName();
        
        for (Component component : components) {
            if (component != sender) {
                String destinationType = component.getClass().getSimpleName();
                
                if (canReceive(senderType, destinationType)) {
                    component.receiveMessage(message, sender.getName());
                }
            }
        }
    }
    
    private boolean canReceive(String senderType, String destinationType) {
        if (senderType.equals("Developer")) {
            return destinationType.equals("Tester") || destinationType.equals("ProjectManager");
        }
        
        if (senderType.equals("Tester")) {
            return destinationType.equals("Developer") || destinationType.equals("ProjectManager");
        }
        
        if (senderType.equals("Manager")) {
            return true;
        }
        
        return false;
    }
}