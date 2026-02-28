import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sistema {
    HashMap<String, Aluno> alunos= new HashMap<>();

    public Sistema(HashMap alunos){
        this.alunos=alunos;
    }

    public void aprovados(){
        for (Map.Entry<String, Aluno> aluno : this.alunos.entrySet()){
            if(aluno.getValue().getMedia()>=6.0){
                System.out.println("Aluno "+aluno.getValue().getNome()+" aprovado. Média: "+aluno.getValue().getMedia());
            }
        }
    }

    public void ordenar(){
        ArrayList<String> ordenado=new ArrayList<>();
        HashMap<String, Aluno> aux=new HashMap<>();
        for(Map.Entry<String, Aluno> aluno : this.alunos.entrySet()){
            aux.put(aluno.getKey(), aluno.getValue());
        }
        for(int i=0;i<this.alunos.size();i++){
            Double maior=-1.0;
            String matriMaior="";
            for(Map.Entry<String, Aluno> aluno : aux.entrySet()){
                if(aluno.getValue().getMaior()>maior){
                    maior=aluno.getValue().getMaior();
                    matriMaior=aluno.getKey();
                }
            }
            ordenado.add(matriMaior);
            aux.remove(matriMaior);
        }
        System.out.println("Classificação por maior nota:");
        for (int i=0; i<ordenado.size();i++){
            System.out.println("Aluno: "+this.alunos.get(ordenado.get(i)).getNome()+", nota: "+this.alunos.get(ordenado.get(i)).getMaior());
        }
    }
}
