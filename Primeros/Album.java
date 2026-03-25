public class Album {
    public String tit;
    public String genm;
    public int numcan;
    public String art;
    public String fechlanz; 

    public Album (String tit, String genm, int numcan, String art, String fechlanz) {
        this.tit = tit;
        this.genm = genm;
        this.numcan = numcan;
        this.art = art;
        this.fechlanz = fechlanz;
    }



    public String toString() {
        return "Album: \nTitulo: " + tit + "\nGenero: " + genm + "\nNumero de Canciones: " + numcan + 
        "\nArtista: " + art + "\nFecha de Lanzamiento: " + fechlanz;
    }
}

