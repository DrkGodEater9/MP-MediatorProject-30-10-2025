package mp.udistrital.projectMessenger.component;

import mp.udistrital.projectMessenger.mediator.Mediator;

public abstract class Component {
    protected Mediator mediator;
    protected String name;
    
    public Component(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }
    
    public abstract void sendMessage(String message);
    public abstract void receiveMessage(String message, String sender);
    
    public String getName() {
        return name;
    }
}