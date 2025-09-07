public class BrickBananaPoolFactory implements VillageFactory {
    @Override public House createHouse() { return new BrickHouse(); }
    @Override public Tree createTree() { return new BananaTree(); }
    @Override public WaterSource createWaterSource() { return new SwimmingPool(); }
}