public class Main {
    
    public static void main(String[] args) {

      //Variables op = new Variables();
      //op.setA(14f);
      //op.setB(10f);
      //System.out.println("Suma: " + op.suma());

      //op = new Variables();
      //op.setA(24f);
      //op.setB(50f);
      //System.out.println("Resta: " + op.resta());

      for (Operaciones menu: Operaciones.values()) {
        System.out.println(menu);
      }
    }
}
