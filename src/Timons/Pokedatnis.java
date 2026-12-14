package Timons;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

public class Pokedatnis {
    private static ArrayList<Pokemons> pokemoni = new ArrayList<>();
    private static Random gadijums = new Random();

    public static void main(String[] args) {
        boolean darbojas = true;
        while (darbojas) {
            String[] izveles = {"Izveidot Pokemonu", "Apskatīt Pokemonus", "Pokemonu darbības", "Sākt cīņu", "Rīkot Pokemonu turnīru", "Iziet"};
            int izvelesIndekss = JOptionPane.showOptionDialog(null, "Laipni lūgti Pokemonu pasaulē!", "Pokemonu pokedatnis", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, izveles, izveles[0]);
            String izvele = izvelesIndekss == -1 ? "Iziet" : izveles[izvelesIndekss];

            switch (izvele) {
                case "Izveidot Pokemonu": {
                    String[] veidi = {"Elektriskais Pokemons", "Ūdens Pokemons"};
                    int veids = JOptionPane.showOptionDialog(null, "Izvēlies Pokemona tipu:", "Jauns Pokemons", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, veidi, veidi[0]);
                    if (veids == -1) {
                        break;
                    }
                    String vards = ievaditTekstu("Ievadi Pokemona vārdu:");
                    if (vards == null) {
                        break;
                    }
                    String treneris = ievaditTekstu("Ievadi trenera vārdu:");
                    if (treneris == null) {
                        break;
                    }
                    Integer limenis = ievaditSkaitli("Ievadi Pokemona līmeni (1-50):", 1, 50);
                    if (limenis == null) {
                        break;
                    }
                    if (veids == 0) {
                        pokemoni.add(new ElektriskaisP(vards, treneris, limenis));
                    } else {
                        pokemoni.add(new UdensP(vards, treneris, limenis));
                    }
                    JOptionPane.showMessageDialog(null, "Pokemons veiksmīgi izveidots!");
                    break;
                }

                case "Apskatīt Pokemonus": {
                    if (pokemoni.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav izveidots neviens Pokemons!");
                        break;
                    }
                    for (int i = 0; i < pokemoni.size(); i++) {
                        Pokemons p = pokemoni.get(i);
                        String tips;
                        if (p instanceof ElektriskaisP) {
                            tips = "Elektriskais";
                        } else {
                            tips = "Ūdens";
                        }
                        JOptionPane.showMessageDialog(null, "Tips: " + tips + "\n" + p.dabutInformaciju());
                    }
                    break;
                }

                case "Pokemonu darbības": {
                    Pokemons p = izveletiesPokemonu("Izvēlies Pokemonu, ar kuru vēlies darboties:");
                    if (p == null) {
                        break;
                    }
                    String[] darbibas = {"Apskatīt informāciju", "Izrunāt vārdu", "Stiprināt", "Attīstīt", "Īpašā spēja"};
                    int darbibasIndekss = JOptionPane.showOptionDialog(null, "Ko vēlies darīt ar " + p.dabutVardu() + "?", "Pokemonu darbības", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, darbibas, darbibas[0]);
                    String darbiba = darbibasIndekss == -1 ? "" : darbibas[darbibasIndekss];

                    switch (darbiba) {
                        case "Apskatīt informāciju":
                            JOptionPane.showMessageDialog(null, p.dabutInformaciju());
                            break;
                        case "Izrunāt vārdu":
                            JOptionPane.showMessageDialog(null, p.izrunatVardu());
                            break;
                        case "Stiprināt":
                            p.stiprinat();
                            JOptionPane.showMessageDialog(null, "Pokemons atjaunoja dzīvības!");
                            break;
                        case "Attīstīt":
                            p.attistit();
                            JOptionPane.showMessageDialog(null, "Pokemons tika attīstīts!");
                            break;
                        case "Īpašā spēja":
                            if (p instanceof ElektriskaisP) {
                                JOptionPane.showMessageDialog(null, "Elektriskā Pokemona īpašā spēja:\nZibens uzbrukums.\nTo var izmantot cīņas laikā.");
                            } else {
                                JOptionPane.showMessageDialog(null, "Ūdens Pokemona īpašās spējas:\nŪdens vilnis un peldēšana.\nTās var izmantot cīņas laikā.");
                            }
                            break;
                    }
                    break;
                }

                case "Sākt cīņu": {
                    if (pokemoni.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav pieejamu Pokemonu!");
                        break;
                    }
                    String[] pirmaIzvele = new String[pokemoni.size()];
                    for (int i = 0; i < pokemoni.size(); i++) {
                        Pokemons pokemon = pokemoni.get(i);
                        pirmaIzvele[i] = (i + 1) + ". " + pokemon.dabutVardu() + " (Līmenis " + pokemon.dabutLimeni() + ")";
                    }
                    String pirmaIzveleta = (String) JOptionPane.showInputDialog(null, "Izvēlies pirmo Pokemonu:", "Pokemona izvēle", JOptionPane.QUESTION_MESSAGE, null, pirmaIzvele, pirmaIzvele[0]);
                    if (pirmaIzveleta == null) {
                        break;
                    }
                    Pokemons pirmais = null;
                    for (int i = 0; i < pirmaIzvele.length; i++) {
                        if (pirmaIzveleta.equals(pirmaIzvele[i])) {
                            pirmais = pokemoni.get(i);
                        }
                    }
                    String[] otraIzvele = new String[pokemoni.size()];
                    for (int i = 0; i < pokemoni.size(); i++) {
                        Pokemons pokemon = pokemoni.get(i);
                        otraIzvele[i] = (i + 1) + ". " + pokemon.dabutVardu() + " (Līmenis " + pokemon.dabutLimeni() + ")";
                    }
                    String otraIzveleta = (String) JOptionPane.showInputDialog(null, "Izvēlies otro Pokemonu:", "Pokemona izvēle", JOptionPane.QUESTION_MESSAGE, null, otraIzvele, otraIzvele[0]);
                    if (otraIzveleta == null) {
                        break;
                    }
                    Pokemons otrais = null;
                    for (int i = 0; i < otraIzvele.length; i++) {
                        if (otraIzveleta.equals(otraIzvele[i])) {
                            otrais = pokemoni.get(i);
                        }
                    }
                    if (pirmais == otrais) {
                        JOptionPane.showMessageDialog(null, "Nevar cīnīties pašam ar sevi!");
                        break;
                    }
                    Pokemons uzvaretajs = cinities(pirmais, otrais, false);
                    if (uzvaretajs != null) {
                        JOptionPane.showMessageDialog(null, "Cīņas uzvarētājs: " + uzvaretajs.dabutVardu());
                    }
                    break;
                }

                case "Rīkot Pokemonu turnīru": {
                    if (pokemoni.size() < 2) {
                        JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz 2 Pokemoni!");
                        break;
                    }
                    ArrayList<Pokemons> dalibnieki = new ArrayList<>(pokemoni);
                    for (int i = 0; i < dalibnieki.size(); i++) {
                        int nejaušs = gadijums.nextInt(dalibnieki.size());
                        Pokemons pagaidu = dalibnieki.get(i);
                        dalibnieki.set(i, dalibnieki.get(nejaušs));
                        dalibnieki.set(nejaušs, pagaidu);
                    }
                    int karta = 1;
                    JOptionPane.showMessageDialog(null, "Pokemonu turnīrs sākas!\nDalībnieku skaits: " + dalibnieki.size());
                    while (dalibnieki.size() > 1) {
                        ArrayList<Pokemons> nakamaKarta = new ArrayList<>();
                        StringBuilder kartasRezultats = new StringBuilder();
                        kartasRezultats.append("Turnīra ").append(karta).append(". kārta\n\n");
                        int i = 0;
                        while (i + 1 < dalibnieki.size()) {
                            Pokemons pirmaisTurnira = dalibnieki.get(i);
                            Pokemons otraisTurnira = dalibnieki.get(i + 1);
                            kartasRezultats.append(pirmaisTurnira.dabutVardu()).append(" pret ").append(otraisTurnira.dabutVardu()).append("\n");
                            Pokemons uzvaretajsTurnira = cinities(pirmaisTurnira, otraisTurnira, true);
                            nakamaKarta.add(uzvaretajsTurnira);
                            kartasRezultats.append("Uzvarētājs: ").append(uzvaretajsTurnira.dabutVardu()).append("\n\n");
                            i += 2;
                        }
                        if (i < dalibnieki.size()) {
                            Pokemons brivais = dalibnieki.get(i);
                            nakamaKarta.add(brivais);
                            kartasRezultats.append(brivais.dabutVardu()).append(" tiek nākamajā kārtā bez cīņas.\n");
                        }
                        JOptionPane.showMessageDialog(null, kartasRezultats.toString(), "Turnīra rezultāti", JOptionPane.INFORMATION_MESSAGE);
                        dalibnieki = nakamaKarta;
                        karta++;
                    }
                    Pokemons turniraUzvaretajs = dalibnieki.get(0);
                    JOptionPane.showMessageDialog(null, "===== TURNĪRS BEIDZIES =====\n\nTURNĪRA UZVARĒTĀJS:\n" + turniraUzvaretajs.dabutVardu() + "\nTreneris: " + turniraUzvaretajs.dabutTreneri() + "\nLīmenis: " + turniraUzvaretajs.dabutLimeni(), "Turnīra uzvarētājs", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }

                case "Iziet":
                    darbojas = false;
                    break;
            }
        }
        JOptionPane.showMessageDialog(null, "Paldies par spēlēšanu!");
    }

    public static String ievaditTekstu(String jautajums) {
        while (true) {
            String ievade = JOptionPane.showInputDialog(null, jautajums);
            if (ievade == null) {
                return null;
            }
            ievade = ievade.trim();
            if (!ievade.isEmpty()) {
                return ievade;
            }
            JOptionPane.showMessageDialog(null, "Lauks nevar būt tukšs! Ievadi vēlreiz.");
        }
    }

    public static Integer ievaditSkaitli(String jautajums, int minimums, int maksimums) {
        while (true) {
            String ievade = JOptionPane.showInputDialog(null, jautajums);
            if (ievade == null) {
                return null;
            }
            try {
                int skaitlis = Integer.parseInt(ievade.trim());
                if (skaitlis >= minimums && skaitlis <= maksimums) {
                    return skaitlis;
                }
                JOptionPane.showMessageDialog(null, "Skaitlim jābūt no " + minimums + " līdz " + maksimums + "!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Nepareiza ievade! Ievadi veselu skaitli vēlreiz.");
            }
        }
    }

    public static Pokemons izveletiesPokemonu(String jautajums) {
        if (pokemoni.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nav pieejamu Pokemonu!");
            return null;
        }
        String[] saraksts = new String[pokemoni.size()];
        for (int i = 0; i < pokemoni.size(); i++) {
            Pokemons p = pokemoni.get(i);
            saraksts[i] = (i + 1) + ". " + p.dabutVardu() + " (Līmenis " + p.dabutLimeni() + ")";
        }
        String izvele = (String) JOptionPane.showInputDialog(null, jautajums, "Pokemona izvēle", JOptionPane.QUESTION_MESSAGE, null, saraksts, saraksts[0]);
        if (izvele == null) {
            return null;
        }
        for (int i = 0; i < saraksts.length; i++) {
            if (izvele.equals(saraksts[i])) {
                return pokemoni.get(i);
            }
        }
        return null;
    }

    public static Pokemons cinities(Pokemons pirmais, Pokemons otrais, boolean turnirs) {
        pirmais.atjaunotDzivibas();
        otrais.atjaunotDzivibas();
        StringBuilder rezultats = new StringBuilder();
        rezultats.append("Cīņa sākas!\n");
        rezultats.append(pirmais.dabutVardu());
        rezultats.append(" pret ");
        rezultats.append(otrais.dabutVardu());
        rezultats.append("\n\n");
        int karta = 1;
        while (pirmais.irDzivs() && otrais.irDzivs()) {
            rezultats.append("Kārta: ").append(karta).append("\n");
            veiktUzbrukumu(pirmais, otrais, turnirs, rezultats);
            if (otrais.irDzivs()) {
                veiktUzbrukumu(otrais, pirmais, turnirs, rezultats);
            }
            rezultats.append(pirmais.dabutVardu()).append(": ").append(pirmais.dabutDzivibasPunktus()).append(" HP\n");
            rezultats.append(otrais.dabutVardu()).append(": ").append(otrais.dabutDzivibasPunktus()).append(" HP\n\n");
            karta++;
        }
        Pokemons uzvaretajs;
        if (pirmais.irDzivs()) {
            uzvaretajs = pirmais;
        } else {
            uzvaretajs = otrais;
        }
        rezultats.append("Uzvarētājs: ").append(uzvaretajs.dabutVardu());
        JOptionPane.showMessageDialog(null, rezultats.toString(), "Cīņas rezultāts", JOptionPane.INFORMATION_MESSAGE);
        return uzvaretajs;
    }

    public static void veiktUzbrukumu(Pokemons uzbrucejs, Pokemons pretinieks, boolean turnirs, StringBuilder rezultats) {
        int izvele = 0;
        if (turnirs) {
            izvele = gadijums.nextInt(2);
        } else {
            String[] uzbrukumi = {"Parastais uzbrukums", "Īpašais uzbrukums"};
            izvele = JOptionPane.showOptionDialog(null, uzbrucejs.dabutVardu() + " dzīvības: " + uzbrucejs.dabutDzivibasPunktus() + "\nPretinieks: " + pretinieks.dabutVardu() + "\nPretinieka dzīvības: " + pretinieks.dabutDzivibasPunktus(), "Uzbrukuma izvēle", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, uzbrukumi, uzbrukumi[0]);
        }
        if (izvele == -1) {
            izvele = 0;
        }
        int pirms = pretinieks.dabutDzivibasPunktus();
        if (izvele == 1) {
            if (uzbrucejs instanceof ElektriskaisP) {
                ((ElektriskaisP) uzbrucejs).zibensUzbrukums(pretinieks);
            } else if (uzbrucejs instanceof UdensP) {
                ((UdensP) uzbrucejs).udensVilnis(pretinieks);
            }
        } else {
            uzbrucejs.uzbrukt(pretinieks);
        }
        int bojajumi = pirms - pretinieks.dabutDzivibasPunktus();
        rezultats.append(uzbrucejs.dabutVardu()).append(" uzbruka ").append(pretinieks.dabutVardu()).append(" un nodarīja ").append(bojajumi).append(" bojājumus.\n");
    }
}
