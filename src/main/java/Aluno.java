import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private List<Double> notas=new ArrayList<>();
    private String matricula=new String();
    private String nome=new String();

    public Aluno(String matricula, String nome){
        this.matricula=matricula;
        this.nome=nome;
    }

    public String getNome(){
        return this.nome;
    }

    public String getMatricula(){
        return this.matricula;
    }

    public Double getMedia(){
        Double media=0.0;
        for(int i=0;i<this.notas.size();i++){
            media+=this.notas.get(i);
        }
        media=media/this.notas.size();
        return media;
    }

    public Double getMaior(){
        Double maior=this.notas.get(0);
        for(int i=1;i<this.notas.size();i++){
            if(this.notas.get(i)>maior){
                maior=this.notas.get(i);
            }
        }
        return maior;
    }

    public void setNota(Double nota){
        this.notas.add(nota);
    }
}
