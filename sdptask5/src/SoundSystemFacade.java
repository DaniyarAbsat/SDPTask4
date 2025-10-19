class SoundSystemFacade {
    public void playRelaxationMix() {
        Sound rainSound = new BasicSound("Rain Ambience", 10);
        Sound relaxingMix = new NatureMixEffect(new SoftBassEffect(new EchoEffect(rainSound)));

        System.out.println("\n🎶 Starting Relaxation Mix...");
        relaxingMix.play();
        System.out.println("Description: " + relaxingMix.getDescription());
    }

    public void playFocusTrack() {
        Sound whiteNoise = new BasicSound("White Noise", 15);
        Sound focusSound = new EchoEffect(new SoftBassEffect(whiteNoise));

        System.out.println("\n🎶 Starting Focus Track...");
        focusSound.play();
        System.out.println("Description: " + focusSound.getDescription());
    }

    public void playSimpleSound() {
        Sound oceanSound = new BasicSound("Ocean Waves", 8);

        System.out.println("\n🎶 Playing Simple Sound...");
        oceanSound.play();
        System.out.println("Description: " + oceanSound.getDescription());
    }
}