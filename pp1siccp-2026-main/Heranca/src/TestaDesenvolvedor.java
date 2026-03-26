import java.util.ArrayList;

public class TestaDesenvolvedor {

    // Polimorfismo =  Ao inves de fazer um por um, usar camaleao para ser mais simples
    // Porque a herança são as mesmas para todos (jr1, pl1, sr1)
    public static void exibir(Desenvolvedor camaleao ){
        camaleao.codar();
        System.out.println(camaleao.toString() + "Bonus Senior: " + camaleao.calcularBonus());
    }
    public static void main(String[] args){
        Junior jr1 =
       new Junior("Fulano", "Java", 4000, "Beltrano");
        exibir(jr1);


        Pleno pl1 =
       new Pleno("Beltrano", "Java", 6000, 5);
        exibir(pl1);

        Senior sr1 =
       new Senior("Ciclano", "Java", 8000, 2000);
        exibir(sr1);


        // Teste q ele cria uma empresa de desenvolvimento de software
        ArrayList<Desenvolvedor> empresa = new ArrayList<Desenvolvedor>();
        empresa.add(jr1);
        empresa.add(pl1);
        empresa.add(sr1);

        // Como todos sao filhos do desenvolvedor, todos podem criar na msm base

    }
}
