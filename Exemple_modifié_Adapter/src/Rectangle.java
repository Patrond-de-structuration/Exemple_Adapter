public class Rectangle {
    public float Longeur;
    public float largeur;
    public Rectangle(float Longeur, float largeur){
        this.Longeur = Longeur;
        this.largeur= largeur;

    }
    public float Aire(){
        return Longeur*largeur;
    }
    public float Perimetre(){
        return (largeur+Longeur)*2;
    }

}
