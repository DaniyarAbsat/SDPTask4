class NatureMixEffect extends SoundDecorator {
    public NatureMixEffect(Sound sound) {
        super(sound);
    }

    @Override
    public String getDescription() {
        return decoratedSound.getDescription() + " + Nature Mix";
    }

    @Override
    public void play() {
        decoratedSound.play();
        System.out.println("🌿 Mixing in natural ambient sounds...");
    }
}
