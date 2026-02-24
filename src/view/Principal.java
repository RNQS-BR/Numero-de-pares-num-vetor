
package view;
import controller.Metodos;
import java.util.Random;
public class Principal {
    public static void main(String[] args){
    Metodos m = new Metodos();
    Random r = new Random();  
    int[] vet = new int[10];
    for(int i = 0; i<vet.length;i++){
        vet[i] = r.nextInt(1,101);
    }
     int npar = 0;
     int indicie = vet.length - 1;
     System.out.println("O numero de pares no vetor e: " + m.ContaPar(vet, indicie, npar));
    }
}
