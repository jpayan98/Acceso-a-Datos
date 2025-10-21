import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Path path= Path.of("notas.txt");

        try {
            BufferedReader br = new BufferedReader(new FileReader(path.toFile()));
            HashMap<String, List<Double>> notasAlumnos = new HashMap<>();
              for (String line; (line = br.readLine()) != null; ) {
                  String[] lineSplit = line.split(" ");
                  String nombre = lineSplit[0];
                  double nota = Double.parseDouble(lineSplit[1]);
                  notasAlumnos.computeIfAbsent(nombre,k->new ArrayList<>()).add(nota);
                  System.out.println(line);
              }
              HashMap<String, Double> medias= new HashMap<>();
              for(String alumno: notasAlumnos.keySet()){
                  List<Double> listaNotas = notasAlumnos.get(alumno);
                  double suma=0;
                  for(Double d: listaNotas){suma+=d;}
                  double media=suma/listaNotas.size();
                  medias.put(alumno,media);
              }
            System.out.println("Medias de los alumnos:");
              for(Map.Entry<String,Double> entry: medias.entrySet()){
                  System.out.printf("%s -> %.2f%n", entry.getKey(), entry.getValue());
              }

        } catch (FileNotFoundException e) {
            e.printStackTrace();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    }
