package mj4_herencia;

public class Gimnasio {
    public static void main(String[] args) {
        Membresia laura = new Membresia("Laura Pérez");
        System.out.println(laura);

        MembresiaEstudiante andres = new MembresiaEstudiante("Andrés Pinzón", "Universidad Nacional");
        System.out.println(andres);

        MembresiaPremium camila = new MembresiaPremium("Camila Rojas");
        System.out.println(camila);
    }
}