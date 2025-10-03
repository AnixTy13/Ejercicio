package zoo;

public class Guepardo extends Felino {

    public Guepardo(String habitat, double altura, double largo, double peso, String nombreCientifico,
                    double tamanoGarras, int velocidad) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
    }

    @Override
    public String comer() {
        return "El Guepardo caza solo en " + getHabitat() + " usando su velocidad.";
    }

    @Override
    public String dormir() {
        return "El Guepardo descansa oculto en la hierba de " + getHabitat();
    }

    @Override
    public String correr() {
        return "El Guepardo alcanza hasta " + getVelocidad() + " km/h en una corta carrera.";
    }

    @Override
    public String comunicarse() {
        return "El Guepardo emite grunidos y maullidos suaves para comunicarse.";
    }
}
