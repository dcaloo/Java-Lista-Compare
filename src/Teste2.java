import java.util.HashSet;
import java.util.Set;

public class Teste2 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();
        lista.add(new Aluno(338291, "Sistemas de Informação", "Fernando Nakasone"));
        lista.add(new Aluno(838299, "Analise e Desenvolvimento de Sisitemas", "Joao Spadaro"));
        lista.add(new Aluno(555933, "Cyber Security", "Ana Maria"));
        lista.add(new Aluno(271278, "Administração", "Vargao Ferreira"));
        lista.add(new Aluno(264738, "Jornalismo", "Luisa Machado"));
        lista.add(new Aluno(784939, "Direito", "Mateus Ardito"));
        lista.add(new Aluno(394200, "Quimica", "Ana Maria"));

        lista.forEach(a -> {
            System.out.println(a);
        });
    }
}
