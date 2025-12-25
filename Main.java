public class Main {
    public static void main(String[] args) {

        System.out.println("=== Gym Management System ===\n");

        Member m1 = new Member(1, "Alex", 20, "Basic");
        Member m2 = new Member();

        Trainer t1 = new Trainer(101, "John", "Fitness", 7);

        Membership ms1 = new Membership(201, "Premium", 30000, 12);
        Membership ms2 = new Membership();

        System.out.println("--- MEMBERS ---");
        System.out.println(m1);
        System.out.println(m2);

        System.out.println("\n--- TRAINERS ---");
        System.out.println(t1);

        System.out.println("\n--- MEMBERSHIPS ---");
        System.out.println(ms1);
        System.out.println(ms2);

        System.out.println("\n--- TESTING METHODS ---");
        System.out.println("Is Alex adult? " + m1.isAdult());
        m1.upgradeMembership();
        System.out.println("Alex upgraded: " + m1);

        System.out.println("Trainer experienced: " + t1.isExperienced());
        ms1.applyDiscount(10);
        System.out.println("Price after discount: " + ms1.getPrice());

        System.out.println("\n=== Program Complete ===");
    }
}
