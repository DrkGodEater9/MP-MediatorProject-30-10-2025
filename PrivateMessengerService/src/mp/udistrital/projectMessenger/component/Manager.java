package mp.udistrital.projectMessenger.component;

import mp.udistrital.projectMessenger.mediator.Mediator;

public class Manager extends Component {
    
    public Manager(String name, Mediator mediator) {
        super(name, mediator);
    }
    
    @Override
    public void sendMessage(String message) {
        System.out.println("[Manager " + name + "] -> \"Sprint review tomorrow at 9am.\"");
        mediator.sendMessage(message, this);
    }
    
    @Override
    public void receiveMessage(String message, String sender) {
        System.out.println("[PM] -> sends message to all members.");
    }
}