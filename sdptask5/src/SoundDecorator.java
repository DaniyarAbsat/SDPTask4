abstract class SoundDecorator implements Sound {
    protected final Sound decoratedSound;

    protected SoundDecorator(Sound sound) {
        this.decoratedSound = sound;
    }

    @Override
    public String getDescription() {
        return decoratedSound.getDescription();
    }

    @Override
    public double getDuration() {
        return decoratedSound.getDuration();
    }

    @Override
    public void play() {
        decoratedSound.play();
    }
}