public class IndicadoresVitais {
    private double pressaoSistolica;
    private double pressaoDiastolica;
    private int frequenciaCardiaca;
    private double saturacaoOxigenio;
    private double temperatura;

    public IndicadoresVitais(double paSist, double paDiast, int fc, double spo2, double temp) {
        this.pressaoSistolica = paSist;
        this.pressaoDiastolica = paDiast;
        this.frequenciaCardiaca = fc;
        this.saturacaoOxigenio = spo2;
        this.temperatura = temp;
    }

    public double getPressaoSitolica() {
        return pressaoSistolica;
    }

    public double getPressaoDiastolica() {
        return pressaoDiastolica;
    }

    public int getFrequenciaCardiaca() {
        return frequenciaCardiaca;
    }

    public double getSaturacaoOxigenio() {
        return saturacaoOxigenio;
    }

    public double getTemperatura() {
        return temperatura;
    }
     public String avaliarEstado(){
        StringBuilder sb = new StringBuilder("Avaliacao de Sinais Vitais:\n");
        if ( pressaoSistolica > 140 || pressaoDiastolica > 90 ) sb.append(" - Hipertensao detectada\n ");
        if (frequenciaCardiaca > 100) sb.append(" -Taquicardia\n");
        if (frequenciaCardiaca < 60) sb.append( " - Bradicardia\n");
        if (saturacaoOxigenio < 95) sb.append(" - Hipoxemia (Sp02 baixa)\n");
        if (temperatura > 38) sb.append(" - Febre\n");
        if ( temperatura < 35) sb.append(" - Hipotermia\n");
        return sb.toString().isEmpty() ? "Sinais Vitais dentro da normalidade." : sb.toString();
     }

     @Override
    public String toString(){
        return String.format("PA: %.0f/%.0f mmHg | FC: %d bpm | SpO2: %.1f%% | Temp: %.1f°C",
                pressaoSistolica, pressaoDiastolica, frequenciaCardiaca, saturacaoOxigenio, temperatura);

     }
}

