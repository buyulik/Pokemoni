package Timons;

import java.util.Random;

public class ElektriskaisP extends Pokemons {

    private Random gadijums = new Random();

    public ElektriskaisP(String vards, String treneris, int limenis) {
        super(vards, treneris, limenis, 100, 20 + limenis * 5);
    }

    public void uzbrukt(Pokemons pretinieks) {

        if (!irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        int bojajumi = dabutSpeku();

        pretinieks.sanemtBojajumus(bojajumi);

        if (pretinieks.irDzivs() && gadijums.nextInt(100) < 30) {
            pretinieks.sanemtBojajumus(10);
        }
    }

    public void zibensUzbrukums(Pokemons pretinieks) {

        if (!irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        pretinieks.sanemtBojajumus(dabutSpeku() + 15);
    }

    public String izrunatVardu() {
        return dabutVardu() + ": Pika Pika!";
    }
}

}
