package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DatosClinica {
    public static final List<String> ESPECIES = List.of("Perro", "Gato", "Conejo", "Ave", "Otro");
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private static int contadorMascotas = 0;
    private static int contadorVisitas = 0;

    static {
        cargarEjemplo();
    }

    public static ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public static int nuevoIdMascota() {
        contadorMascotas++;
        return contadorMascotas;
    }

    public static int nuevoIdVisita() {
        contadorVisitas++;
        return contadorVisitas;
    }

    public static String formatear(LocalDate fecha) {
        if (fecha == null) {
            return "-";
        }
        return fecha.format(FORMATO);
    }

    public static int getTotalVisitas() {
        int total = 0;
        for (Mascota m : mascotas) {
            total += m.getVisitas().size();
        }
        return total;
    }

    public static double getTotalFacturado() {
        double total = 0;
        for (Mascota m : mascotas) {
            total += m.getTotalFacturado();
        }
        return total;
    }

    private static Mascota crear(String nombre, String especie, LocalDate nacimiento, String dueno, String telefono) {
        Mascota m = new Mascota(nuevoIdMascota(), nombre, especie, nacimiento, dueno, telefono);
        mascotas.add(m);
        return m;
    }

    private static void visita(Mascota m, LocalDate fecha, String motivo, double importe) {
        m.anadirVisita(new Visita(nuevoIdVisita(), fecha, motivo, importe));
    }

    private static void cargarEjemplo() {
        Mascota luna = crear("Luna", "Perro", LocalDate.of(2019, 3, 12), "Marta Gil", "600111222");
        visita(luna, LocalDate.of(2026, 2, 10), "Vacunación", 35.00);
        visita(luna, LocalDate.of(2026, 9, 18), "Revisión", 25.50);

        Mascota milo = crear("Milo", "Gato", LocalDate.of(2021, 7, 1), "Carlos Ruiz", "611222333");
        visita(milo, LocalDate.of(2026, 5, 20), "Desparasitación", 18.00);

        Mascota rocky = crear("Rocky", "Perro", LocalDate.of(2017, 11, 23), "Lucía Torres", "622333444");
        visita(rocky, LocalDate.of(2026, 3, 3), "Cirugía", 220.00);
        visita(rocky, LocalDate.of(2026, 4, 1), "Revisión", 30.00);

        crear("Nala", "Gato", LocalDate.of(2023, 1, 15), "Pablo Ortega", "633444555");

        Mascota copito = crear("Copito", "Conejo", LocalDate.of(2022, 5, 9), "Ana Medina", "644555666");
        visita(copito, LocalDate.of(2026, 11, 12), "Revisión", 28.00);

        crear("Kiwi", "Ave", LocalDate.of(2024, 8, 30), "Sergio Vega", "655666777");

        Mascota bruno = crear("Bruno", "Perro", LocalDate.of(2020, 12, 2), "Elena Cano", "666777888");
        visita(bruno, LocalDate.of(2026, 12, 1), "Vacunación", 40.00);
    }
}