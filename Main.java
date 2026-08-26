public class Main {
    public static void main(String[] args) {

        Estudante estudante = new Estudante();
        String nomeEstudante = estudante.nomeEstudante;
        double[] notasEstudante = estudante.notas;
        double mediaEstudante = estudante.media;
        double menorEstudante = estudante.menor;
        int[] pesoNotas = estudante.peso;
        int pesoNotasTotal = estudante.pesoTotal;


        estudante.insereNotas(notasEstudante);
        estudante.calculaMedia(notasEstudante, mediaEstudante);
        estudante.calculaMedia(notasEstudante, mediaEstudante, pesoNotas, pesoNotasTotal);
        estudante.getNotas(notasEstudante);
        estudante.getNome(nomeEstudante);
        estudante.menorNota(notasEstudante, menorEstudante);
    }
}