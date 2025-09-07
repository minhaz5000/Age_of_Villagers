public class MudHouse implements House {
    @Override
    public String name() {
        return "Mud House";
    }
    @Override
    public void draw() {
        System.out.println("A house made of mud is drawn here");
    }
}