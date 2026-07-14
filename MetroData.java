public class MetroData {

    public static void loadMetro(MetroGraph metro) {

        // =========================
        // ADD STATIONS
        // =========================

        metro.addStation("rajiv chowk");
        metro.addStation("new delhi");
        metro.addStation("chandni chowk");
        metro.addStation("kashmere gate");
        metro.addStation("civil lines");
        metro.addStation("vidhan sabha");
        metro.addStation("vishwavidyalaya");
        metro.addStation("gtb nagar");
        metro.addStation("model town");
        metro.addStation("azadpur");
        metro.addStation("adarsh nagar");

        metro.addStation("patel chowk");
        metro.addStation("central secretariat");
        metro.addStation("udyog bhawan");
        metro.addStation("mandi house");
        metro.addStation("barakhamba road");
        metro.addStation("pragati maidan");
        metro.addStation("yamuna bank");
        metro.addStation("akshardham");

        metro.addStation("aiims");
        metro.addStation("green park");
        metro.addStation("hauz khas");
        metro.addStation("malviya nagar");
        metro.addStation("saket");
        metro.addStation("qutub minar");

        // =========================
        // YELLOW LINE
        // =========================

        metro.addConnection("rajiv chowk", "new delhi");
        metro.addConnection("new delhi", "chandni chowk");
        metro.addConnection("chandni chowk", "kashmere gate");
        metro.addConnection("kashmere gate", "civil lines");
        metro.addConnection("civil lines", "vidhan sabha");
        metro.addConnection("vidhan sabha", "vishwavidyalaya");
        metro.addConnection("vishwavidyalaya", "gtb nagar");
        metro.addConnection("gtb nagar", "model town");
        metro.addConnection("model town", "azadpur");
        metro.addConnection("azadpur", "adarsh nagar");

        // =========================
        // BLUE LINE
        // =========================

        metro.addConnection("rajiv chowk", "patel chowk");
        metro.addConnection("patel chowk", "central secretariat");
        metro.addConnection("central secretariat", "mandi house");
        metro.addConnection("mandi house", "barakhamba road");
        metro.addConnection("barakhamba road", "pragati maidan");
        metro.addConnection("pragati maidan", "yamuna bank");
        metro.addConnection("yamuna bank", "akshardham");

        // =========================
        // GREEN LINE
        // =========================

        metro.addConnection("central secretariat", "udyog bhawan");

        // =========================
        // PINK LINE
        // =========================

        metro.addConnection("central secretariat", "aiims");
        metro.addConnection("aiims", "green park");
        metro.addConnection("green park", "hauz khas");
        metro.addConnection("hauz khas", "malviya nagar");
        metro.addConnection("malviya nagar", "saket");
        metro.addConnection("saket", "qutub minar");

    }

}