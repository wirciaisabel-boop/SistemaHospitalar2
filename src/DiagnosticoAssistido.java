public abstract class DiagnosticoAssistido {
    protected Paciente paciente;

    public DiagnosticoAssistido(Paciente paciente) {
        this.paciente = paciente;
    }

    public abstract String sugerirDiagnostico();

    public abstract String sugerirMedicacaoInicial();

    protected String getSintomasComoString() {

        return String.join(", ", paciente.getSintomas());
    }

}