import java.util.Scanner;

public class SistemaAtendimentoHospitalar {

    private final Triagem triagem = new Triagem();
    private int contadorAtendimentos = 0;

    /**
     * Processa o atendimento completo de um paciente
     */
    public void iniciarAtendimento(Paciente paciente) {

        System.out.println("\n" + "=".repeat(65));
        System.out.println("          ATENDIMENTO " + (++contadorAtendimentos) + " - " + paciente.getNome().toUpperCase());
        System.out.println("=".repeat(65));

        try {
            // ==================== TRIAGEM ====================
            Prioridade prioridade = triagem.classificar(paciente);
            paciente.setPrioridadeTriagem(prioridade);

            System.out.println("Triagem Manchester: " + prioridade.getCor() +
                    " - " + prioridade.getDescricao());

            // ==================== DESPACHO DE AMBULÂNCIA ====================
            Ambulancia amb = (prioridade == Prioridade.VERMELHO || prioridade == Prioridade.LARANJA)
                    ? new AmbulanciaSuporteAvancado()
                    : new AmbulanciaSuporteBasico();

            amb.despachar(paciente);
            System.out.println("Tempo estimado de chegada da ambulância: " +
                    amb.getTempoEstimadoChegada() + " minutos");

            // ==================== CONSULTA E AVALIAÇÃO ====================
            Consulta consulta = new Consulta(paciente);
            consulta.realizarAvaliacao();

            // ==================== DIAGNÓSTICO ASSISTIDO ====================
            DiagnosticoAssistido diagnostico = new DiagnosticoCardiaco(paciente);
            System.out.println("\nDiagnóstico Assistido: " + diagnostico.sugerirDiagnostico());
            System.out.println("Sugestão de Medicação Inicial: " + diagnostico.sugerirMedicacaoInicial());

            // ==================== RELATÓRIO FINAL ====================
            Relatorio relatorio = new Relatorio(paciente);
            relatorio.gerarRelatorio();

            System.out.println("\n Atendimento finalizado com sucesso!");

        } catch (Exception e) {
            System.out.println(" Erro durante o atendimento: " + e.getMessage());
        }
    }

    /**
     * Método principal para rodar múltiplos atendimentos sem fechar o programa
     */
    public void iniciarSistema() {
        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(70));
        System.out.println("   SISTEMA INTEGRADO DE ATENDIMENTO HOSPITALAR");
        System.out.println("=".repeat(70));

        while (true) {
            // Criar novo paciente
            System.out.println("\n--- Dados do Paciente ---");
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Idade: ");
            int idade = Integer.parseInt(sc.nextLine());

            System.out.print("Género (M/F): ");
            String genero = sc.nextLine();

            Paciente paciente = new Paciente(nome, idade, genero);

            // Adicionar sintomas
            System.out.println("\nDigite os sintomas (um por linha). Digite 'fim' para terminar:");
            String sintoma;
            while (!(sintoma = sc.nextLine().trim()).equalsIgnoreCase("fim")) {
                if (!sintoma.isEmpty()) {
                    paciente.adicionarSintomas(sintoma);
                }
            }

            // Iniciar atendimento completo
            iniciarAtendimento(paciente);

            // Perguntar se deseja continuar
            System.out.print("\nDeseja atender outro paciente? (S/N): ");
            String resposta = sc.nextLine().trim().toUpperCase();

            if (!resposta.equals("S") && !resposta.equals("SIM")) {
                System.out.println("\nSistema encerrado.");
                break;
            }
        }

        sc.close();
    }
}