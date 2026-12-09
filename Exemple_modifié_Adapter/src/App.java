public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Carre carre= new Carre(10);
        System.out.println(carre.Aire());
        System.out.println(carre.Perimetre());
        // calculer l'aire et le perimètre d'un rectangle
        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("l'aire du rectangle est:" +adaptRectangle.Aire());
        System.out.println("le périmètre du rectangle est:" +adaptRectangle.Perimetre());
        // calculer le périmètre et l'aire du triangle
        AdaptTriangle adaptTriangle = new AdaptTriangle(new Triangle(5, 5, 5, 4));
        System.out.println("le périmètre du triangle est:" +adaptTriangle.Perimetre());
        System.out.println("l'aire du triangle est:" +adaptTriangle.Aire());
        




        
    }
}
