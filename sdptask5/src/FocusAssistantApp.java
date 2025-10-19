public class FocusAssistantApp {
    public static void main(String[] args) {
        SoundSystemFacade facade = new SoundSystemFacade();

        facade.playSimpleSound();
        facade.playFocusTrack();
        facade.playRelaxationMix();
    }
}