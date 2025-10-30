package mp.udistrital.projectMessenger.mediator;

import mp.udistrital.projectMessenger.component.Component;

public interface Mediator {
    void sendMessage(String message, Component sender);
    void registerComponent(Component component);
}