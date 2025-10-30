package mp.udistrital.projectMessenger.component;

import mp.udistrital.projectMessenger.mediator.Mediator;

public class Developer extends Component {
    
    public Developer(String name, Mediator mediator) {
        super(name, mediator);
    }
    
    @Override
    public void sendMessage(String message) {
        System.out.println("[Dev " + name + "] -> \"Ready the login module, please test.\"");
        mediator.sendMessage(message, this);
    }
    
    @Override
    public void receiveMessage(String message, String sender) {
        System.out.println("[PM] -> forwards to [" + name + "].");
    }
}