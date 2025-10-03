package zoo;

public class Tigre extends Felino {
    private String especieTigre;

    public Tigre(String habitat, double altura, double largo, double peso, String nombreCientifico,
                 double tamanoGarras, int velocidad, String especieTigre) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.especieTigre = especieTigre;
    }

    public String getEspecieTigre() { return especieTigre; }

    @Override
    public String comer() {
        return "El Tigre de la especie " + especieTigre + " acecha en " + getHabitat() + " y caza sigilosamente.";
    }

    @Override
    public String dormir() {
        return "El Tigre " + especieTigre + " descansa entre la vegetación de " + getHabitat();
    }

    @Override
    public String correr() {
        return "El Tigre corre con gran fuerza alcanzando " + getVelocidad() + " km/h.";
    }

    @Override
    public String comunicarse() {
        return "El Tigre ruge profundamente para marcar su territorio.";
    }
}
