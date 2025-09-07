public class Pond implements WaterSource {
    @Override public String name() { return "Pond"; }
    @Override public void draw() {
        System.out.println("A Pond full of water is drawn here");
    }
}
