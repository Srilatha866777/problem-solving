import java.util.Scanner;
public class Areas {
    public double area_rect(double l,double b){
        return l*b;
    }
    public double area_square(double s){
        return s*s;
    }
    public  double area_circle(double r){
        return 3.14*(r*r);
    }
    public  double area_triangle(double b, double h){
        return (h * b) / 2;
    }
    public double Perimeter_rect(double l,double b){
        return 2*(l+b);
    }
    public double Perimeter_Square(double s){
        return 4*s;
    }
    public double Perimeter_circle(double r){
        return 2*3.14*r;
    }
    public double Perimeter_triangle(double s1,double s2,double s3){
        return s1+s2+s3;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner((System.in));
        Areas A=new Areas();
        System.out.println("enter option");
        System.out.println("1:Area of Rectangle");
        System.out.println("2:Area of square");
        System.out.println("3:Area of circle");
        System.out.println("4:Area of triangle");
        System.out.println("5:Perimeter of Rectangle");
        System.out.println("6:Perimeter of Square");
        System.out.println("7:Perimeter of circle");
        System.out.println("8:Perimeter of triangle");
        int option=sc.nextInt();
        switch (option) {
            case 1:
            System.out.println("enter the length");
            double l=sc.nextInt();
            System.out.println("enter the breadth");
            double b=sc.nextInt();
            System.out.println("area of rectangle:"+A.area_rect(l,b));
                break;
            case 2:
            System.out.println("enter the side");
            double s=sc.nextInt();
            System.out.println("area of square:"+A.area_square(s));
            break;
            case 3:
            System.out.println("enter the radius");
            double r=sc.nextInt();
            System.out.println("area of circle:"+A.area_circle(r));
            break;
            case 4:
            System.out.println("enter the base");
            double base=sc.nextInt();
            System.out.println("enter the height");
            double height=sc.nextInt();
            System.out.println("area of triangle:"+A.area_triangle(base,height));
                break;
            case 5:
             System.out.println("enter the length");
            double le=sc.nextInt();
            System.out.println("enter the breadth");
            double br=sc.nextInt();
            System.out.println("perimeter of rectangle:"+A.Perimeter_rect(le,br));
                break;
            case 6:
             System.out.println("enter the side");
            double side=sc.nextInt();
            System.out.println("perimeter of square:"+A.Perimeter_Square(side));
            break;
            case 7:
            System.out.println("enter the radius");
            double ra=sc.nextInt();
            System.out.println("perimeter of circle:"+A.Perimeter_circle(ra));
            break;
            case 8:
            System.out.println("enter the side1");
            double s1=sc.nextInt();
            System.out.println("enter the side2");
            double s2=sc.nextInt();
            System.out.println("enter the side3");
            double s3=sc.nextInt();
            System.out.println("perimeter of rectangle:"+A.Perimeter_triangle(s1,s2,s3));
                break;
            default:
                break;
        }
        
    }
}

