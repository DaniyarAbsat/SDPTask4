class BasicSound implements Sound {
    private final String name;
    private final double duration;

    public BasicSound(String name, double duration) {
        this.name = name;
        this.duration = duration;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void play() {
        System.out.println("🎵 Playing: " + name + " (" + duration + " mins)");
    }
}
