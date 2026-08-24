
class Shape{
    void draw(){System.out.println("Drawing Shape");}
    void erase(){System.out.println("Erasing Shape");}
}
class Circle extends Shape{
    @Override
    void draw(){System.out.println("Drawing Circle");}
    @Override
    void erase(){System.out.println("Erasing Circle");}
}   
class Triangle extends Shape{
    @Override
    void draw(){System.out.println("Drawing Triangle");}
    @Override
    void erase(){System.out.println("Erasing Triangle");}
} 
class Square extends Shape{
    @Override
    void draw(){System.out.println("Drawing Square");}
    @Override
    void erase(){System.out.println("Erasing Square");}
} 
public class Problem {
    public static void main(String[] args) {
        Shape sh= new Shape();
        Circle cr= new Circle();
        Triangle tri = new Triangle();
        Square sq = new Square();
        sh.draw();
        sh.erase();
        cr.draw();;
        cr.erase();
        tri.draw();
        tri.erase();
        sq.draw();
        sq.erase();
    }
}
