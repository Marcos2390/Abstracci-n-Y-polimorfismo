public abstract class Musica {
    protected String titulo;
    protected String artista;

    public Musica(String titulo,String artista) {
     this.titulo=titulo;
     this.artista=artista;
    }
     public abstract void reproducir();
     public abstract void detener();

     public void motrarInfo(){
         System.out.println("Titulo: " + titulo + " , Artista " + artista);
         }

}




