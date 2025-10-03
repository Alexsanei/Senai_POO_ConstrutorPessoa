public class Main {
    public static void main(String[] args) {
        Pessoa.Aluno aluno = new Pessoa.Aluno("ALex", 20,"Engenharia de Software");
        Pessoa.Aluno aluno2 = new Pessoa.Aluno("Cassio","Análise e desenvolvimento de sistemas");

        aluno.mostrarInfo();

        System.out.println("-----------------------------");

        aluno2.mostrarInfo();
    }
}
