public class Main {
    public static void main(String[] args) {

        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();
        Estudante estudante3 = new Estudante();

        Estudante[] estudantes = {
                estudante1,
                estudante2,
                estudante3
        };

        estudante1.alunosAprovados(estudantes);
    }
}