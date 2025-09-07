import java.util.ArrayList;
import java.util.List;

public class Village implements VillageComponent {
    private final String name;
    private final List<VillageComponent> components = new ArrayList<>();

    public Village(String name) {
        this.name = name;
    }

    public void add(VillageComponent c) {
        components.add(c);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public void draw() {
        System.out.println("=== Village: " + name + " ===");
        for (VillageComponent c : components) {
            System.out.println("- " + c.name());
            c.draw();
            System.out.println();
        }
        System.out.println("=== End of " + name + " ===\n");
    }
}
