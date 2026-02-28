import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1=new Aluno("123456", "Jander");
        Aluno aluno2=new Aluno("234567", "Gabriel");
        Aluno aluno3=new Aluno("345678", "Vanusa");
        Aluno aluno4=new Aluno("456789", "Jerônimo");

        aluno1.setNota(4.5);
        aluno1.setNota(4.5);
        aluno2.setNota(5.6);
        aluno2.setNota(5.6);
        aluno3.setNota(6.0);
        aluno3.setNota(6.0);
        aluno4.setNota(7.8);
        aluno4.setNota(7.8);

        HashMap<String, Aluno> alunos=new HashMap<>();
        alunos.put(aluno1.getMatricula(), aluno1);
        alunos.put(aluno2.getMatricula(), aluno2);
        alunos.put(aluno3.getMatricula(), aluno3);
        alunos.put(aluno4.getMatricula(), aluno4);

        alunos.get("123456").setNota(5.0);
        alunos.get("234567").setNota(7.0);
        alunos.get("345678").setNota(6.0);
        alunos.get("456789").setNota(7.0);

        Sistema sistema=new Sistema(alunos);
        sistema.aprovados();
        sistema.ordenar();
    }
}
