class SoftBassEffect extends SoundDecorator {
    public SoftBassEffect(Sound sound) {
        super(sound);
    }

    @Override
    public String getDescription() {
        return decoratedSound.getDescription() + " + Soft Bass";
    }

    @Override
    public void play() {
        decoratedSound.play();
        System.out.println("🎧 Enhancing with soft bass...");
    }
}