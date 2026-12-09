public class Triangle {
    public float cote1;
    public float cote2;
    public float cote3;
    public float hauteur;
    public Triangle (float cote1, float cote2, float cote3, float hauteur){
        this.cote1=cote1;
        this.cote2=cote2;
        this.cote3=cote3;
        this.hauteur=hauteur;
        
    }
    public float Aire(){
        return (cote1*hauteur)/2;
    }
    public float Perimetre(){
        return (cote1+cote2+cote3);

    }


}
