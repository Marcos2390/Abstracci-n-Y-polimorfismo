public class Pop extends Musica{
    public Pop(String titulo, String artista){
    super(titulo,artista);
    }

    @Override
    public void reproducir(){
        System.out.println("Reproducir Pop: "+ titulo + "de" + artista);
    }

    @Override
    public void detener(){
        System.out.println("Detener Pop: " + titulo + "de" + artista);
    }
}