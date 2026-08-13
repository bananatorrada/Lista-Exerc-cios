import java.util.Scanner;
public class Estudante {

    //ATRIBUTOS DA CLASS
    private String nomeEstudante;
    private double[] notas;
    private int cont;
    private double media;
    //SCANNER QUE SERÁ USADO PARA A LEITURA DAS NOTAS
    Scanner scan = new Scanner(System.in);

    //CONSTUTOR, DEFINE O TAMANHO DO ARRAY COMO 5
    public Estudante(){

        this.nomeEstudante = "Guilherme Pereira";
        this.notas = new double[4];
        this.media = 0;
    }

    //MÉTODOS
    public void insereNotas(double[] notas){
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("Insira o valor da %d° nota: \n", cont+1);
            this.notas[cont] = Double.parseDouble(scan.next());
            System.out.println("\n");
        }
    }

    public void calculaMedia(double[] notas, double media){
        for (int cont = 0; cont < 5; cont++){
            this.media = this.media + this.notas[cont];
        }
        this.media = this.media/cont+1;
        System.out.printf("\nA média das notas é %d.\n", this.media);
    }
}
