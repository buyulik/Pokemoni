package Timons;

public abstract class Pokemons {
    private String vards;
    private String treneris;
    private int limenis;
    private int dzivibasPunkti;
    private int maksimalieDzivibasPunkti;
    private int speks;
    public Pokemons(String vards, String treneris, int limenis, int dzivibasPunkti, int speks) {
        this.vards = vards;
        this.treneris = treneris;
        this.limenis = limenis;
        this.dzivibasPunkti = dzivibasPunkti;
        this.maksimalieDzivibasPunkti = dzivibasPunkti;
        this.speks = speks;
    }
    public String dabutVardu() {
        return vards;
    }
    public String dabutTreneri() {
        return treneris;
    }
    public int dabutLimeni() {
        return limenis;
    }
    public int dabutDzivibasPunktus() {
        return dzivibasPunkti;
    }
    public int dabutMaksimalosDzivibasPunktus() {
        return maksimalieDzivibasPunkti;
    }
    public int dabutSpeku() {
        return speks;
    }
    public boolean irDzivs() {
        return dzivibasPunkti > 0;
    }
    public void sanemtBojajumus(int bojajumi) {
        if (bojajumi < 0 || !irDzivs()) {
            return;
        }
        dzivibasPunkti -= bojajumi;
        if (dzivibasPunkti < 0) {
            dzivibasPunkti = 0;
        }
    }
    public void stiprinat() {
        if (!irDzivs()) {
            return;
        }
        dzivibasPunkti += 20;
        if (dzivibasPunkti > maksimalieDzivibasPunkti) {
            dzivibasPunkti = maksimalieDzivibasPunkti;
        }
    }
    public void attistit() {
        if (!irDzivs()) {
            return;
        }
        limenis++;
        speks += 5;
        maksimalieDzivibasPunkti += 10;
        dzivibasPunkti += 10;
    }
    public void atjaunotDzivibas() {
        dzivibasPunkti = maksimalieDzivibasPunkti;
    }
    public String dabutInformaciju() {
        return "Vards: " + vards
                + "\nTreneris: " + treneris
                + "\nLimenis: " + limenis
                + "\nDzivibas punkti: " + dzivibasPunkti
                + "/" + maksimalieDzivibasPunkti
                + "\nSpeks: " + speks
                + "\nStatuss: " + (irDzivs() ? "Dzivs" : "Uzvarets");
    }
    public abstract void uzbrukt(Pokemons pretinieks);
    public abstract String izrunatVardu();
}
