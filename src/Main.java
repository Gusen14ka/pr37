import java.util.ArrayList;
import java.util.List;

public class Main {
    public abstract interface Shape {
        abstract double getArea();
    }

    public static class Square implements Shape{
        public Square(double sideLen){
            this.sideLen = sideLen;
        }

        private double sideLen;

        @Override // Указывает на то, что метод переопределяет метод суперкласса
        public double getArea(){
            return sideLen * sideLen;
        }
    }

    @Deprecated() // Помечает метод или класс как устаревший
    static void oldMethod() {
        System.out.println("Use newMethod instead");
    }


    @SuppressWarnings({"rawtypes", "unchecked"}) // Подавляет предупреждение (соответсвующие перечисленным ключевым словам в {}) компилятора
    static void unsafeCast() {
        List list = new ArrayList();
        list.add("hello");
    }

    public static void main(String[] args){
        Square sq = new Square(5);
        System.out.println("Area of sq = " + sq.getArea());

        oldMethod();

        unsafeCast();
    }
}
