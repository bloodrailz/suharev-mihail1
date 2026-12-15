public class BasicPhone extends Phone implements PhotoCapable, CallCapable {
    public BasicPhone(String model, int charge) {
        super(model, charge);
    }
    @Override public boolean makeCall() { return spend(10); }
    @Override public boolean takePhoto() { return spend(5); }
    @Override public String describeFeatures() { return "obichnaya model"; }
}
