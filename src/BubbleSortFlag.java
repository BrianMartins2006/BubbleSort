import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class BubbleSortFlag<T> {
    boolean flag;
    private int fases;
    private int troca;
    private int comp;

    private void troca(T[] array, int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        troca ++;
        flag = true;
    }   

    public T[] sort(T[] array, Comparator<T> comparator){
        this.fases = 0;
        this.troca = 0;
        this.comp = 0;
        int n = array.length;

        for(int fase=1; fase<n; fase++){
            flag = false;
            fases ++;
            for(int j=0; j<n-fase; j++){
                comp ++;
                if(comparator.compare(array[j], array[j+1]) > 0){
                    troca(array, j, j+1);
                }
            }
            if(!flag){ // nenhuma troca ocorreu
                break; // vetor já está ordenado
            }
        }
        return array;
    } 

    public T[] sort(T[] array, Comparator<T> comparator, boolean verbose){
        Scanner leia = new Scanner(System.in);
        this.fases = 0;
        this.troca = 0;
        this.comp = 0;
        if(verbose){
            int n = array.length;
            for(int fase=1; fase<n; fase++){
                flag = false;
                System.out.println("Fase: " + fase);
                System.out.println(Arrays.toString(array));
                leia.nextLine(); // pausa

                for(int j=0; j<n-fase; j++){
                    if(comparator.compare(array[j], array[j+1]) > 0){
                        troca(array, j, j+1);
                    }
                }
                if(!flag){
                    break;
                }
            }
        }
        return array;
    } 

    public T[] sort(T[] array, boolean verbose){
        if(verbose)
            return sort(array, (a,b)->((Comparable<T>) a).compareTo(b), true);
        else   
            return sort(array, (a,b)->((Comparable<T>) a).compareTo(b));
    }

    public T[] sort(T[] array){
        return sort(array, (a,b)->((Comparable<T>) a).compareTo(b));
    }

    public int getComp() {
        return comp;
    }

    public int getFases() {
        return fases;
    }

    public int getTroca() {
        return troca;
    }

}
