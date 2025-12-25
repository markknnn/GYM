public class Membership {

    private int membershipId;
    private String type;
    private double price;
    private int durationMonths;

    public Membership(int membershipId, String type, double price, int durationMonths) {
        this.membershipId = membershipId;
        this.type = type;
        this.price = price;
        this.durationMonths = durationMonths;
    }

    public Membership() {
        this.membershipId = 0;
        this.type = "Basic";
        this.price = 0.0;
        this.durationMonths = 1;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(int membershipId) {
        this.membershipId = membershipId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public void applyDiscount(double percent) {
        price = price * (1 - percent / 100);
    }

    public boolean isLongTerm() {
        return durationMonths > 6;
    }

    @Override
    public String toString() {
        return "Membership{membershipId=" + membershipId + ", type='" + type + '\'' + ", price=" + price + ", durationMonths=" + durationMonths + "}";
    }
}
