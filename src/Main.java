import  java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println(" SISTEMA INTEGRADO DE ATENDIMENTO HOSPITALAR ");

        System.out.println(" Nome do paciente: ");
        String nome = scanner.nextLine();

        System.out.println(" Idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        System.out.println(" Genero (M/F): ");
        String genero = scanner.nextLine();

        Paciente paciente = new Paciente( nome, idade , genero);

        System.out.println(" Digite os sintomas (um por linha) e fim para terminar");
        while (true){
            String sintoma = scanner.nextLine().trim();
            if (sintoma.equalsIgnoreCase("fim")) break;
            paciente.adicionarSintomas(sintoma);
        }
        SistemaAtendimentoHospitalar sistema = new SistemaAtendimentoHospitalar();
        sistema.iniciarAtendimento(paciente);
        sistema = new SistemaAtendimentoHospitalar();
        sistema.iniciarSistema();
        scanner.close();
    }
}
