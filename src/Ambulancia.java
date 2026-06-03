public interface Ambulancia {
    String getTipo();
    void despachar(Paciente paciente);
    int getTempoEstimadoChegada();
}
  class AmbulanciaSuporteAvancado implements Ambulancia {
     @Override
     public String getTipo() {
         return " Suporte Avancado de Vida (SAV)";
     }

     @Override
     public void despachar(Paciente p) {
         System.out.println(" → Ambulancia SAV despachada para " +p.getNome());
     }

     @Override
     public int getTempoEstimadoChegada() {
         return 8;

     }
 }
class AmbulanciaSuporteBasico implements Ambulancia{
        @Override
        public String getTipo(){
            return "Suporte Basico de Vida (SBV)";
        }
         @Override
        public  void despachar(Paciente p) {
             System.out.println(" →  Ambulancia SBV despachada para " + p.getNome());
        }
        @Override
         public int getTempoEstimadoChegada(){
            return  15;
        }
    }

