public class Sismo {
    private String region;
    private String epicentro;
    private float magnitud;


    public Sismo(String region, String epicentro, float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }

    @Override
    public String toString() {
        return "Region: " + region + "\n" + "Epicentro: " + epicentro + "\n" + "Magnitud: " + magnitud + "\n";
    }
}
