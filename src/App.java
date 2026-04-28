// Miguel José
//1261944632

public class App {

    public static double calcularmedia(int[] array){
        int soma = 0;
        for(int i : array){
            soma += i;
        }
        double media = soma / array.length;
        return media;
    }
    public static void main(String[] args) throws Exception {

        int numeros[] = {10,20,30,10,45};
        
        System.err.println(calcularmedia(numeros));
    }
}
