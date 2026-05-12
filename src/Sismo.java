public class Sismo {
    private String region;
    private String epicentro;
    private float magnitud;

    public Sismo(String region, String epicentro, float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
    }

    public String getRegion() {
        return region;
    }

    public String getEpicentro() {
        return epicentro;
    }

    public float getMagnitud() {
        return magnitud;
    }

    @Override
    public String toString() {
        return "Region: " + region + ", Epicentro: " + epicentro + ", Magnitud: " + magnitud;
    }
}