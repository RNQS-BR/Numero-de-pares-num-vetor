package controller;

public class Metodos {
    public Metodos(){
        
    }
    
    public int ContaPar(int[] vet, int indicie, int npar){
      if(indicie<0){
          return npar;
      }else{
          if(vet[indicie] % 2 == 0){
              npar += 1;
          }
          return ContaPar(vet, indicie-1,npar);
      }
    }

}
