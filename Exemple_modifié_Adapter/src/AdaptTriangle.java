public class AdaptTriangle implements Icarre {
    Triangle tri;
    public AdaptTriangle(Triangle tri){
        this.tri=tri;

    }
     public float Aire(){
        return tri.Aire();
    }
    public float Perimetre(){
        return tri.Perimetre();
    }



}
