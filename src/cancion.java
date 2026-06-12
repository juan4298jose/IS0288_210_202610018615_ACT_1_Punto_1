public class cancion{ 
    private String nombre;
    private String cans;
    private double tiempo;
    private static int numeroCanciones = 0;

    cancion(String nombre,String cans,duble tiempo){
        this.nombre=nombre;
        this.cans=cans;
        this.tiempo=tiempo;
        numeroCanciones++;
    }
    
        public String getNombre(){
            return this.nombre;
        }
     public String getCans(){
        return this.cans;
     }
     public double getTiempo(){
        return this.tiempo;
     }
     public  static int getNumeroCanciones(){
        return numeroCanciones;


     }

     public void setNombre(String nombre){
        this.nombre=nombre;
     }
     public void setCans(String cans){
         this.cans=cans;
   }
       public void setTiempo(double tiempo){
          this.tiempo=tiempo;
       }
       public void setNumeroCanciones(int numeroCanciones){
          this.numeroCanciones=numeroCanciones;
       }


}
