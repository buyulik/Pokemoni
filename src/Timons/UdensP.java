package Timons;

public class UdensP extends Pokemons {

    public UdensP(String vards, String treneris, int limenis) {
        super(vards, treneris, limenis, 120, 15 + limenis * 5);
    }

    public void uzbrukt(Pokemons pretinieks) {

        if (!irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        pretinieks.sanemtBojajumus(dabutSpeku());
    }

    public void udensVilnis(Pokemons pretinieks) {

        if (!irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        pretinieks.sanemtBojajumus(dabutSpeku() + 15);
    }

    public void peldet() {
        dziedet();
    }

    public String izrunatVardu() {
        return dabutVardu() + ": Splash!";
    }
}

}
