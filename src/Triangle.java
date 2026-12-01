public class Triangle extends Shape{

    public double base;
    public double height;
    public double sideofTriangle;


    Triangle(){
        this.base = 6.0;
        this.height = 4.0;
        this.sideofTriangle =5.0;
    }
    Triangle(double b, double h ,double side){
        this.base =b;
        this.height =h;
        this.sideofTriangle = side;
    }

    @Override
    void draw() {
        IO.println("Draw method of Triangle class is called ");
    }

    @Override
    void calculatePerimeter() {
        IO.println("Area of triangle is :"+(0.5 * (base * height)));
    }

    @Override
    void calculateArea() {
        IO.println("Perimeter is :"+ (3.0 * sideofTriangle));
    }
}





