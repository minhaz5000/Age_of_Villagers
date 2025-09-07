public class VillageBuilder {
    private VillageFactory factory;
    private String villageName = "Unnamed Village";

    public VillageBuilder withFactory(VillageFactory factory) {
        this.factory = factory;
        return this;
    }

    public VillageBuilder named(String name) {
        this.villageName = name;
        return this;
    }

    public Village build() {
        if (factory == null) {
            throw new IllegalStateException("Factory not set in VillageBuilder");
        }
        Village v = new Village(villageName);
        v.add(factory.createHouse());
        v.add(factory.createTree());
        v.add(factory.createWaterSource());
        return v;
    }
}
