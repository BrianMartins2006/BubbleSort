import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;
public class App {

     public static Pessoa[] vetorDePessoas() {
        return new Pessoa[]{
            new Pessoa("João", LocalDate.of(1990, 1, 1)),
            new Pessoa("Ana", LocalDate.of(1992, 2, 2)),
            new Pessoa("Maria", LocalDate.of(1995, 5, 5)),
            new Pessoa("Pedro", LocalDate.of(1993, 4, 4)),
            new Pessoa("Lucas", LocalDate.of(1991, 6, 6)),
            new Pessoa("Carlos", LocalDate.of(1988, 3, 3))
        };
    }

    public static Integer[] carregarArquivo(String numeros_aleatorios) throws IOException {
        List<String> linhas = Files.readAllLines(Paths.get(numeros_aleatorios));
        Integer[] numeros = new Integer[linhas.size()];
        for (int i = 0; i < linhas.size(); i++) {
            numeros[i] = Integer.valueOf(linhas.get(i).trim());
        }
        return numeros;
    }
    public static void main(String[] args)  {
        Scanner leia = new Scanner(System.in);
        try {
            // Carrega o vetor do arquivo
            Integer[] vetorInteiros = carregarArquivo("numeros_aleatorios.txt");
            System.out.println("Array carregado antes de ordenar: " + Arrays.toString(vetorInteiros));

            BubbleSortFlag<Integer> buSort = new BubbleSortFlag<>();
            Comparator<Integer> comparaTor = Integer::compareTo;

            buSort.sort(vetorInteiros, comparaTor);
            System.out.println("\nNúmeros depois da ordenadenação: " + Arrays.toString(vetorInteiros));
            System.out.println("Número de fases: " + buSort.getFases());
            System.out.println("Número de trocas: " + buSort.getTroca());
            System.out.println("Número de comparações: " + buSort.getComp());

        } catch (Exception e) {
            System.out.println("Erro: " + e.toString());
        } finally {
            leia.close();
        }
    }
}