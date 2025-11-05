public class DemoGitar {
    public static void main(String[] args) {
        Gitar g = new Gitar("Gitar Akustik", 6);
        g.info();      // method dari superclass
        g.bunyi();     // override
        g.petik();     // method khusus Gitar
    }
}
