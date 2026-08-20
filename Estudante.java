import java.util.Scanner;
public class Estudante {

    //ATRIBUTOS DA CLASS
    public String nomeEstudante;
    public double[] notas;
    private int tamanho;
    private int cont;
    public double media;
    public double menor;
    //SCANNER QUE SERÁ USADO PARA A LEITURA DAS NOTAS
    Scanner scan = new Scanner(System.in);

    //CONSTUTOR, DEFINE O TAMANHO DO ARRAY COMO 5
    public Estudante(){

        this.nomeEstudante = "Guilherme Pereira";
        this.tamanho = tamanho;
        this.notas = new double[this.tamanho];
        this.media = 0;
    }

    //MÉTODOS
    public void insereNotas(double[] notas){
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("Insira o valor da %d° nota: \n", cont+1);
            this.notas[cont] = scan.nextDouble();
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

    public void getNotas(double[] notas){
        System.out.printf("\nNOTAS:\n\n");
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("%d ", notas);
        }
    }

    public void getNome(String nome){
        System.out.printf("\n%s\n", nome);
    }

    public void menorNota(double[] notas, double menor){
        menor = notas[0];
        for(int cont = 0; cont < 5; cont++){
            if(notas[cont] < menor){
                menor = notas[cont];
            }
        }
    }
}
