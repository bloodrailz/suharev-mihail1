public abstract class Phone {
    private final String model;
    private int charge;

    public Phone(String model, int charge) {
        this.model = model;
        this.charge = Math.max(0, Math.min(100, charge));
    }
    public void recharge(int amount) {
        if (amount > 0) {
            charge = Math.min(100, charge + amount);
        }
    }
    protected boolean spend(int cost) {
        if (charge > cost) {
            return false;
        }
        charge -= cost;
        return true;
    }
    public int getCharge() {return charge; }
    public String getModel() {return model; }

    public void printInfo() {
        System.out.println(model + "|" + describeFeatures() + "| заряд:" + charge);
    }
    public abstract String describeFeatures();
}
