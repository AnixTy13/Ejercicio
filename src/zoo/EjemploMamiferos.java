package zoo;

public class EjemploMamiferos {
    public static void main(String[] args) {
        Mamifero[] mamiferos = new Mamifero[5];

        mamiferos[0] = new Leon("Sabana africana", 1.2, 2.4, 190, "Panthera leo",
                                7.5, 80, 10, 114);
        mamiferos[1] = new Tigre("Selva", 1.1, 2.2, 220, "Panthera tigris",
                                 8.0, 65, "Bengala");
        mamiferos[2] = new Guepardo("Llanuras", 0.9, 1.5, 72, "Acinonyx jubatus",
                                    5.0, 120);
        mamiferos[3] = new Lobo("Bosque", 0.8, 1.6, 50, "Canis lupus",
                                "gris", 4.5, 5, "Ártico");
        mamiferos[4] = new PerroSalvajeAfricano("Sabana", 0.75, 1.4, 40, "Lycaon pictus",
                                               "moteado", 3.5, 340);

        for (Mamifero m : mamiferos) {
            System.out.println("[" + m.getNombreCientifico() + "]");
            System.out.println(m.comer());
            System.out.println(m.dormir());
            System.out.println(m.correr());
            System.out.println(m.comunicarse());
            System.out.println("------------------------------------------------");
        }
    }
}
