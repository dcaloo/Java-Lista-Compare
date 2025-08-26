public class Aluno {
    private int rm;
    private String curso;

    public Aluno(int rm, String curso, String nome) {
        this.rm = rm;
        this.curso = curso;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return String.format("RM = %d | Nome = %s | Curso = %s", rm, nome, curso);
    }

    @Override
    public int hashCode() {
        return nome.hashCode()
    }

    private String nome;

    public int getRm() {
        return rm;
    }

    public void setRm(int rm) {
        this.rm = rm;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
