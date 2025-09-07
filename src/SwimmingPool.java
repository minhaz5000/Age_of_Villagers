public class SwimmingPool implements WaterSource {
    @Override public String name() { return "Swimming Pool"; }
    @Override public void draw() {
        System.out.println("A Swimming Pool full of water is drawn here");
    }
}