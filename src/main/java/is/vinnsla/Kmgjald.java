package is.vinnsla;


public class Kmgjald {

    private int heildEknirKm = 0;
    private int heildarGreidsla = 0;
    private int fjoldiManada = 0;

    public int getHeildEknirKm() {
        return heildEknirKm;
    }

    public int getHeildarGreidsla() {
        return heildarGreidsla;
    }

    public int getFjoldiManada() {
        return fjoldiManada;
    }

    public boolean erLoglegt(String flokkur) {
        return flokkur != null &&
                (flokkur.equalsIgnoreCase("A") || flokkur.equalsIgnoreCase("C"));
    }

    public double getGjaldKilometra(String flokkur) {
        return flokkur.equalsIgnoreCase("A") ? 6.95 : 4.15;
    }

    public int reiknaManGjald(int km, String flokkur) {
        return (int) Math.round(km * getGjaldKilometra(flokkur));
    }

    public void skraManud(int upphaf, int lok, String flokkur) {
        int km = lok - upphaf;
        int gjald = reiknaManGjald(km, flokkur);
        heildEknirKm += km;
        heildarGreidsla += gjald;
        fjoldiManada++;
    }
}
