import java.io.*;
import java.util.*;
import java.io.*;
import java.util.*;

public class GestionAlumnos {

    public static void main(String[] args) {

        String ficheroEntrada = "alumnos.txt";
        String ficheroSalida = "resultado.txt";

        Map<String, List<Double>> datos = new HashMap<>();

        // Leer fichero
        try (BufferedReader br = new BufferedReader(new FileReader(ficheroEntrada))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(";");

                if (partes.length < 2) continue;

                String nombre = partes[0].trim();
                Double nota = Double.valueOf(partes[1].trim());

                datos.putIfAbsent(nombre, new ArrayList<>());
                datos.get(nombre).add(nota);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el fichero");
            return;
        }

        // Calcular medias
        Map<String, Double> medias = new HashMap<>();

        for (String nombre : datos.keySet()) {

            List<Double> notas = datos.get(nombre);
            double suma = 0;

            for (double n : notas) {
                suma += n;
            }

            Double media = (Double) (suma / notas.size());
            medias.put(nombre, media);
        }

        // Lista aprobados
        List<String> aprobados = new ArrayList<>();

        for (String nombre : medias.keySet()) {
            if (medias.get(nombre) >= 5) {
                aprobados.add(nombre);
            }
        }

        // Ordenar por nota
        List<Map.Entry<String, Double>> orden =
                new ArrayList<>(medias.entrySet());

        orden.sort(Map.Entry.comparingByValue());

        if (orden.isEmpty()) {
            System.out.println("No hay alumnos");
            return;
        }

        // Mejor alumno
        Map.Entry<String, Double> mejor =
                Collections.max(orden, Map.Entry.comparingByValue());

        System.out.println("Mejor alumno: " + mejor.getKey());

        // Escribir fichero
        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(ficheroSalida))) {

            bw.write("=== MEDIAS DE LOS ALUMNOS ===\n");
            for (Map.Entry<String, Double> entry : orden) {
                bw.write(entry.getKey() + " -> " +
                        String.format("%.2f", entry.getValue()) + "\n");
            }

            bw.write("\n=== ALUMNOS APROBADOS ===\n");
            for (String nombre : aprobados) {
                bw.write(nombre + "\n");
            }

            bw.write("\n=== MEJOR ALUMNO ===\n");
            bw.write(mejor.getKey() + " -> " +
                    String.format("%.2f", mejor.getValue()) + "\n");

            System.out.println("Resultado escrito");

        } catch (IOException e) {
            System.out.println("Error al escribir el fichero");
        }
    }
}
