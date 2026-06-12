 public interface IplayList {
    public void agregarcancion(cancion c);
     void eliminarcancion(String titulo);
     Cancion  reporducircancion();
     void vaciarLista();
     int obtenerCantidadCanciones();

 }