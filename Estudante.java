import java.util.Scanner;
public class Estudante {

    //ATRIBUTOS DA CLASS
    private String nomeEstudante;
    private double[] notas;
    private int cont;
    //SCANNER QUE SERÁ USADO PARA A LEITURA DAS NOTAS
    Scanner scan = new Scanner(System.in);

    //CONSTUTOR, DEFINE O TAMANHO DO ARRAY COMO 5
    public Estudante(){

        this.nomeEstudante = "Guilherme Pereira";
        this.notas = new double[4];
    }

    //MÉTODOS
    public void insereNotas(double[] notas){
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("Insira o valor da %d° nota: \n", cont+1);
            this.notas[cont] = Double.parseDouble(scan.next());
            System.out.println("\n");
        }
    }

    public void calculaMedia(double[] notas){

    }
}
