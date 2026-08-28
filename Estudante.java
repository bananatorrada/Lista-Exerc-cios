import java.util.Scanner;
public class Estudante {

    //ATRIBUTOS DA CLASS
    public String nomeEstudante;
    public double[] notas;
    private int tamanho;
    private int cont;
    public double media;
    public double menor;
    public int[] peso;
    public int pesoTotal;
    //SCANNER QUE SERÁ USADO PARA A LEITURA DAS NOTAS
    Scanner scan = new Scanner(System.in);

    //CONSTUTOR, DEFINE O TAMANHO DO ARRAY COMO 5
    public Estudante(){

        this.nomeEstudante = "Guilherme Pereira";
        this.tamanho = 5;
        this.notas = new double[this.tamanho];
        this.media = 0;
        cont = 0;
        this.peso = new int[this.tamanho];
        this.pesoTotal = 0;
    }

    //MÉTODOS
    public void insereNotas(double[] notas){
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("\nInsira o valor da %d° nota: ", cont+1);
            this.notas[cont] = scan.nextDouble();
        }
    }

    public void calculaMedia(double[] notas, double media){
        this.media = 0;
        for (int cont = 0; cont < 5; cont++){
            this.media = this.media + this.notas[cont];
        }
        this.media = this.media/tamanho;
        System.out.printf("\nA média das notas é %.2f.", this.media);
    }

    public void calculaMedia(double[] notas, double media, int[] peso, int pesoTotal){
        this.media = 0;
        this.pesoTotal = 0;
        for(int cont = 0; cont < 5; cont++){
            System.out.printf("\nInsira o peso da %d° nota: ", cont+1);
            this.peso[cont] = scan.nextInt();
            this.pesoTotal = this.pesoTotal + this.peso[cont];
            this.media = this.media + (this.notas[cont]* this.peso[cont]);
        }
        this.media = this.media/this.pesoTotal;
        System.out.printf("\nA média ponderada das notas é %.2f.\n", this.media);
    }

    public void getNotas(double[] notas){
        System.out.printf("\nNOTAS:\n");
        for (int cont = 0; cont < 5; cont++){
            System.out.printf("%.2f ", notas[cont]);
        }
    }

    public void getNome(String nome){
        System.out.printf("\nNOME DO ALUNO: %s\n", nome);
    }

    public void menorNota(double[] notas, double menor){
        menor = notas[0];
        for(int cont = 0; cont < 5; cont++){
            if(notas[cont] < menor){
                menor = notas[cont];
            }
        }
        System.out.printf("\nA menor nota é: %.2f", menor);
    }

    public Estudante[] alunosAprovados(Estudante[] estudantes) {
        int quantidadeAprovados = 0;
        for (Estudante estudante : estudantes) {
            if (estudante.media >= 6.0) {
                quantidadeAprovados++;
            }
        }
        if (quantidadeAprovados == 0) {
            System.out.println("Nenhum estudante foi aprovado.");
            return null;
        }
        Estudante[] aprovados = new Estudante[quantidadeAprovados];
        int posicao = 0;
        for (Estudante estudante : estudantes) {
            if (estudante.media >= 6.0) {
                aprovados[posicao] = estudante;
                posicao++;
            }
        }
        System.out.println("Estudantes aprovados:");

        for (Estudante estudante : aprovados) {
            System.out.printf(
                    "%s - Média: %.2f%n",
                    estudante.nomeEstudante,
                    estudante.media
            );
        }

        return aprovados;
    }

}
