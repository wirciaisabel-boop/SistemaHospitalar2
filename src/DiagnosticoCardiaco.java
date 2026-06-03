public  class DiagnosticoCardiaco extends DiagnosticoAssistido{
public  DiagnosticoCardiaco( Paciente paciente){

    super(paciente);
}

    @Override
    public String sugerirDiagnostico() {
        return "Suspeita de Sindrome Coronariana Aguda/ Infarto Agudo do Miocardio( baseado em dor toracica + sinais vitais).";

    }

 @Override
     public  String sugerirMedicacaoInicial(){
    return  " Aspirina 300mg + Nitroglicerina sublingual (se PA permitir) + Oxigenio.";
 }
}

