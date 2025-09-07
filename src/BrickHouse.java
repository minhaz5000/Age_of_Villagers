public class BrickHouse implements House {
    @Override public String name() { return "Brick House"; }
    @Override public void draw() {
        System.out.println("A house made of bricks is drawn here");
    }
}