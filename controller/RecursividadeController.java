package controller;

public class RecursividadeController {
    public RecursividadeController(){
        super();
    }

    public double serieRecursiva(int numero,int contador){
        if(contador == numero){
            System.out.println("1 / "+numero+" = "+ 1 / (double) numero);
            return 1 / (double) numero; 
            // Condição de parada: as chamadas encerram quando o contador for igual ao numero passado
        }else{
            System.out.println("1 / "+contador+" = "+ 1 / (double) contador);
            return (1 / (double) contador) + serieRecursiva(numero, contador+1);
            // passo recursivo
        }
        
        // Ex: N = 3
        /* 
           (1 / 1) + Func(numero, 1 + 1)
                (1 / 2) + Func(numero, 2 + 1)
                    3 == 3, true, return 1 / 3

            retornando:

            1 / 3 = 0.3333~
            1 / 2 + 0.3333~ = 0.83333~
            1 / 3 + 0.83333~ = 1.83333~
        */
    }
}
