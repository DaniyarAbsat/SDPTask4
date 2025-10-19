class EchoEffect extends SoundDecorator {
    public EchoEffect(Sound sound) {
        super(sound);
    }

    @Override
    public String getDescription() {
        return decoratedSound.getDescription() + " + Echo Effect";
    }

    @Override
    public void play() {
        decoratedSound.play();
        System.out.println("✨ Adding echo effect...");
    }
}
