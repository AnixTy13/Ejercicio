package zoo;

public class Leon extends Felino {
    private int numManada;
    private double potenciaRugido;

    public Leon(String habitat, double altura, double largo, double peso, String nombreCientifico,
                double tamanoGarras, int velocidad, int numManada, double potenciaRugido) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.numManada = numManada;
        this.potenciaRugido = potenciaRugido;
    }

    public int getNumManada() { return numManada; }
    public double getPotenciaRugido() { return potenciaRugido; }

    @Override
    public String comer() {
        return "El León caza junto a su grupo de " + numManada + " individuos en " + getHabitat();
    }

    @Override
    public String dormir() {
        return "El León duerme bajo los árboles en " + getHabitat();
    }

    @Override
    public String correr() {
        return "El León corre a una velocidad de " + getVelocidad() + " km/h para atrapar presas.";
    }

    @Override
    public String comunicarse() {
        return "El León ruge con una potencia de " + potenciaRugido + " decibelios.";
    }
}
