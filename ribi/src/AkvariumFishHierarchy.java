public class AkvariumFishHierarchy {
    public static void main(String[] args) {

        Fish[] ryby = new Fish[] {
            new Piranya(150, new Razmer(5, 20)),
            new Piranya(160, new Razmer(5.5, 21)),
            new Guppi(50, new Razmer(3, 10)),
            new Guppi(60, new Razmer(3.2, 11)),
            new Skalyariya(70, new Razmer(4, 15)),
            new Skalyariya(80, new Razmer(4.2, 16)),
            new Barrakuda(200, new Razmer(6, 30)),
            new Barrakuda(210, new Razmer(6.2, 31)),
        };

        for (Fish ryba : ryby) {
            System.out.println("Vid: " + ryba.getVid() + ", Ves: " + ryba.getVes() + "g, Razmer: " + ryba.getRazmer().getDlinna() + "sm x " + ryba.getRazmer().getShirina() + "sm");
        }

        System.out.println("Khishchnye ryby tyazhelee 100g:");
        for (Fish ryba : ryby) {
            if (ryba.getVid().equals("Khishchnik") && ryba.getVes() > 100) {
                System.out.println("Vid: " + ryba.getVid() + ", Ves: " + ryba.getVes() + "g, Razmer: " + ryba.getRazmer().getDlinna() + "sm x " + ryba.getRazmer().getShirina() + "sm");
            }
        }
        Fish samayaDlinnayaRyba = ryby[0];
        for (Fish ryba : ryby) {
            if (ryba.getRazmer().getDlinna() > samayaDlinnayaRyba.getRazmer().getDlinna()) {
                samayaDlinnayaRyba = ryba;
            }
        }
        System.out.println("Samaya dlinnaya ryba: Dlinna " + samayaDlinnayaRyba.getRazmer().getDlinna() + "sm, Vid: " + samayaDlinnayaRyba.getVid() + ", Ves: " + samayaDlinnayaRyba.getVes() + "g");
    }
}