
public enum  Prioridade {
    VERMELHO("Emergecia Imediata - atendimento em 0 min" , 0 ,"Vermelho"),
    LARANJA("Muito Urgente- Atendimento em 10 min" , 10, "Laranja"),
    AMARELO(" Urgente- Atendiemnto em 30 min", 30, "Amarelo"),
    VERDE("Normal- Atendimento em 90 min", 90, "Verde") ,
    AZUL(" Nao Urgente - Atendimento em 120 min" , 120, "Azul"),
    ;

    private final String descricao;
    private final int tempoMaximoMinutos;
    private final String cor;

    Prioridade( String descricao, int tempoMaximoMinutos, String cor){
        this.descricao = descricao;
        this.tempoMaximoMinutos = tempoMaximoMinutos;
        this.cor = cor;
    }

    public String getDescricao(){
        return descricao;
    }

    public int getTempoMaximoMinutos() {
        return tempoMaximoMinutos;
    }

    public String getCor() {
        return cor;
    }

}
