import java.util.Arrays;
import java.util.List;

public class Triagem {

    private static final List<String> SINTOMAS_VERMELHO = Arrays.asList("parada", "inconsciencia", "sangramento intenso", "dor no peito intensa", "dificuldade respiratoria grave" , "hemorragia");
    private static final List<String> SINTOMAS_LARANJA = Arrays.asList("dor no peito", "falta de ar", "desmaio", "febre alta", "trauma grave");

    public static Prioridade classificar(Paciente paciente) {
        List<String> sintomas = paciente.getSintomas();


        for (String s : sintomas) {
            if (SINTOMAS_VERMELHO.stream().anyMatch(s::contains)) {
                return Prioridade.VERMELHO;
            }
        }
        for (String s : sintomas) {
            if (SINTOMAS_LARANJA.stream().anyMatch(s::contains)) {
                return Prioridade.LARANJA;
            }
        }


        IndicadoresVitais iv = paciente.getIndicadoresVitais();
        if (iv != null) {
            if (iv.getSaturacaoOxigenio() < 90 || iv.getFrequenciaCardiaca() > 130 || iv.getTemperatura() > 39.5) {
                return Prioridade.LARANJA;
            }
            if (iv.getSaturacaoOxigenio() < 94) {
                return Prioridade.AMARELO;
            }
        }

        return Prioridade.VERDE;
    }

    public static int calcularTempoRespostaAmbulancia(Prioridade prioridade) {
        return switch (prioridade) {
            case VERMELHO -> 5;
            case LARANJA -> 10;
            case AMARELO -> 20;
            default -> 30;
        };
    }


}



