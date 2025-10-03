package zoo;

public class PerroSalvajeAfricano extends Canino {
    private int fuerzaMordida;

    public PerroSalvajeAfricano(String habitat, double altura, double largo, double peso, String nombreCientifico,
                                String color, double tamanoColmillos, int fuerzaMordida) {
        super(habitat, altura, largo, peso, nombreCientifico, color, tamanoColmillos);
        this.fuerzaMordida = fuerzaMordida;
    }

    public int getFuerzaMordida() { return fuerzaMordida; }

    @Override
    public String comer() {
        return "El Perro Salvaje Africano caza en grupo usando su poderosa mordida de " + fuerzaMordida + " psi.";
    }

    @Override
    public String dormir() {
        return "El Perro Salvaje Africano descansa en las llanuras de " + getHabitat();
    }

    @Override
    public String correr() {
        return "El Perro Salvaje Africano corre en manada para alcanzar presas.";
    }

    @Override
    public String comunicarse() {
        return "El Perro Salvaje Africano se comunica con chillidos y ladridos agudos.";
    }
}
