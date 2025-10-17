public class Rock extends Musica {

    public Rock(String titulo,String artista) {
        super(titulo,artista);
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo Rock: " + titulo + "de" + artista);
    }
        @Override
                public void detener() {
            System.out.println("Deteniendo Rock: " + titulo + "de" + artista);
        }
    }

