public class Relatorio {
    private  Paciente paciente;

    public Relatorio( Paciente paciente){

        this.paciente = paciente;
    }
     public void  gerarRelatorio(){
         System.out.println("\n" + "=".repeat(60));
         System.out.println(" RELATORIO DE ALTA - SISTEMA HOSPITALAR");
         System.out.println("=".repeat(60));
         System.out.println("Paciente: " + paciente.getNome());
         System.out.println("Prioridade: " + (paciente.getPrioridadeTriagem() != null ? paciente.getPrioridadeTriagem().getCor() : "N/A"));
         System.out.println("Sintomas: " + paciente.getSintomas());
         if ( paciente.getIndicadoresVitais() !=null){
             System.out.println(paciente.getIndicadoresVitais());
             System.out.println(paciente.getIndicadoresVitais().avaliarEstado());
         }
         System.out.println("\nRecomendacoes: Seguir tratamento prescrito e retonanr em caso de piora.");
         System.out.println("=".repeat(60));


     }
}
