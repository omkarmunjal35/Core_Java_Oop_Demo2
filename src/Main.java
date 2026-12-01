void main(){
    Circle c= new Circle(5.0);
    c.draw();
    c.calculateArea();
    c.calculatePerimeter();

    Shape s1 = new Circle(2.0);
    s1.draw();
    s1.calculateArea();
    s1.calculatePerimeter();

    Shape s2 = new Rectangle(5,10);
    s2.draw();
    s2.calculateArea();
    s2.calculatePerimeter();

    Shape s3 = new Triangle(6.0,10.0,6.0);
    s3.draw();
    s3.calculateArea();
    s3.calculatePerimeter();

    Circle c2 = new Circle(10.0);
    c2.draw();
    c2.calculateArea();
    c2.calculatePerimeter();
}