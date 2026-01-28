class Fish {
    private String vid; 
    private double ves; 
    private Razmer razmer;

    public Fish(String vid, double ves, Razmer razmer) {
        this.vid = vid;
        this.ves = ves;
        this.razmer = razmer;
    }

    public String getVid() { return vid; }
    public double getVes() { return ves; }
    public Razmer getRazmer() { return razmer; }
}