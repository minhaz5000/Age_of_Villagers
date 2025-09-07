import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Age of Villagers (AoV) ===");
        System.out.print("Enter a name for your village: ");
        String name = scanner.nextLine();

        // House
        System.out.println("\nChoose a House:");
        System.out.println("1. Brick House");
        System.out.println("2. Mud House");
        System.out.print("Your choice: ");
        int houseChoice = scanner.nextInt();

        House house = switch (houseChoice) {
            case 1 -> new BrickHouse();
            case 2 -> new MudHouse();
            default -> {
                System.out.println("Invalid choice! Defaulting to Brick House.");
                yield new BrickHouse();
            }
        };

        // Tree
        System.out.println("\nChoose a Tree:");
        System.out.println("1. Orange Tree");
        System.out.println("2. Banana Tree");
        System.out.println("3. Peach Tree");
        System.out.print("Your choice: ");
        int treeChoice = scanner.nextInt();

        Tree tree = switch (treeChoice) {
            case 1 -> new OrangeTree();
            case 2 -> new BananaTree();
            case 3 -> new PeachTree();
            default -> {
                System.out.println("Invalid choice! Defaulting to BananaTree.");
                yield new BananaTree();
            }
        };

        // Water Source
        System.out.println("\nChoose a Water Source:");
        System.out.println("1. Swimming Pool");
        System.out.println("2. Pond");
        System.out.print("Your choice: ");
        int waterChoice = scanner.nextInt();

        WaterSource water = switch (waterChoice) {
            case 1 -> new SwimmingPool();
            case 2 -> new Pond();
            default -> {
                System.out.println("Invalid choice! Defaulting to Swimming Pool.");
                yield new SwimmingPool();
            }
        };

        // Build Village
        Village village = new Village(name);
        village.add(house);
        village.add(tree);
        village.add(water);

        // Display Info
        village.draw();
        System.out.println("Village successfully created!");
    }
}
