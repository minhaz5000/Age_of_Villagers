public class MudPeachPondFactory implements VillageFactory {
    @Override public House createHouse() { return new MudHouse(); }
    @Override public Tree createTree() { return new PeachTree(); }
    @Override public WaterSource createWaterSource() { return new Pond(); }
}