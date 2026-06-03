import java.util.Scanner;

public class Consulta {
     private  Paciente paciente;

     public Consulta(Paciente paciente){
         this.paciente = paciente;
     }
      public void realizarAvaliacao(){
         Scanner sc = new Scanner(System.in);
          System.out.println("\n ---- Coleta de Indicadores Vitais ---- ");

          try {
              System.out.println("Pressao Arterial Sistolica (mmHg): ");
              double paS = Double.parseDouble(sc.nextLine());
              System.out.println("Pressao Arterial Diastolica (mmHg): ");
              double paD = Double.parseDouble(sc.nextLine());
              System.out.println("Frequencia Cardiaca (bpm): ");
              int fc = Integer.parseInt(sc.nextLine());
              System.out.println("Saturacao de Oxigenio (%): ");
              double spO2 = Double.parseDouble(sc.nextLine());
              System.out.println(" Temperatura (°C): ");
              double temp = Double.parseDouble(sc.nextLine());

               IndicadoresVitais iv = new IndicadoresVitais(paS, paD, fc , spO2 , temp );
               paciente.setIndicadoresVitais(iv);
              System.out.println(" Sinais vitais registados com sucesso. ");

          }
          catch (Exception e ){

              System.out.println(" Erro ao ler sinais . Usando valores padrao. ");
              paciente.setIndicadoresVitais( new IndicadoresVitais( 120 , 80, 85, 97, 36.5));
          }
      }
}
