
public class Pessoa{
    String nome;
    int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;    
    }

    public static class Aluno extends Pessoa{
        String curso;

        public Aluno(String nome, int idade, String curso){
            super(nome,idade);
            this.curso = curso;
        }
            public Aluno(String nome, String curso){
                super(nome, 18);
                this.curso = curso;
        }
            public void mostrarInfo(){
                System.out.println("Nome do aluno: " + nome +"\nIdade: " + idade +"\nCurso: " + curso);
        }
    } 
}    