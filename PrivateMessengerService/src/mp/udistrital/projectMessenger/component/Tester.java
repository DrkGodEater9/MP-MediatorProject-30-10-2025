package mp.udistrital.projectMessenger.component;

import mp.udistrital.projectMessenger.mediator.Mediator;

public class Tester extends Component {
    
    public Tester(String name, Mediator mediator) {
        super(name, mediator);
    }
    
    @Override
    public void sendMessage(String message) {
        System.out.println("[Tester " + name + "] -> \"Bug found in validation.\"");
        mediator.sendMessage(message, this);
    }
    
    @Override
    public void receiveMessage(String message, String sender) {
        System.out.println("[PM] -> forwards to [Tester " + name + "].");
    }
}