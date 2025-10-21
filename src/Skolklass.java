public class Skolklass {
    public String klassnamn;
    public Lärare lärare;
    public Elev[] elever;
    
    public Skolklass(String klassnamn, Lärare lärare, Elev[] elever) {
        this.klassnamn = klassnamn;
        this.lärare = lärare;
        this.elever = elever;
    }
}