public class AdaptRectangle implements Icarre {
    Rectangle rect;
    public AdaptRectangle(Rectangle rect) {
        this.rect=rect;
    }
    public float Aire(){
        return rect.Aire();
    }
    public float Perimetre(){
        return rect.Perimetre();
    }

    

}
