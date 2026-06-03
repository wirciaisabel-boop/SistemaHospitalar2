import java.util.List;
import  java.util.ArrayList;

public class Paciente {
    private String nome;
    private int idade;
    private String genero;
    private  List<String> sintomas;
    private IndicadoresVitais indicadoresVitais;
    private Prioridade prioridadeTriagem;

    public Paciente (String nome, int idade , String genero){
        this.nome = nome;
        this.idade = idade;
        this.genero = genero;
        this.sintomas = new ArrayList<>();
    }
    public void adicionarSintomas( String sintoma){
        if( sintoma != null && !sintoma.trim().isEmpty()){
            sintomas.add(sintoma.trim().toLowerCase());
        }
    }

    public void setIndicadoresVitais( IndicadoresVitais iv){
        this.indicadoresVitais = iv;
    }
    public void  setPrioridadeTriagem( Prioridade prioridade){
        this.prioridadeTriagem = prioridade;
    }

   public String getNome(){
        return nome;
   }

    public int getIdade() {
        return idade;
    }

    public List<String> getSintomas(){
        return new ArrayList<>(sintomas);
    }

    public IndicadoresVitais getIndicadoresVitais() {
        return indicadoresVitais;
    }

    public Prioridade getPrioridadeTriagem() {
        return prioridadeTriagem;
    }

    @Override
     public String toString(){
        return "Paciente: " +nome+ " | Idade: " +idade+ "| Prioridade: " +( prioridadeTriagem != null ? prioridadeTriagem.getCor() : "Nao triado");
    }
}
