package Dima.d.Basic.Variables;

public class Variables {
    public static void main(String[] args) {

        byte a = 0;
        short b = 2;
        int c = 9056000;
        long d = 384400000L;
        float e = 3.1415926f;
        double f = 3.141592653589793;
        char g = '$';
        boolean h = true;

        System.out.println("Выводим в консоль.... Первую цифру с начала - " + a);
        System.out.println("Выводим в консоль.... Среднее число детей в семье - " + b);
        System.out.println("Выводим в консоль.... Расстояние от Москвы до Владивостока по трассе в Метрах  - " + c + "м");
        System.out.println("Выводим в консоль.... Расстояние до Луны составляет(в метрах) " + d + "м " );
        System.out.println("Выводим в консоль.... Число ПИ  - " + e);
        System.out.println("Выводим в консоль.... Число ПИ - " + f);
        System.out.println("Выводим в консоль.... какой симвл используют для обозначения долларов - " + g);
        System.out.println("Выводим в консоль.... Дождь идет,когда нет грома - " + h);


        int y = (int) d;
        System.out.println("Пример явного приведения long в int без потери данных " + y);

        int x = b;
        System.out.println("Пример не явного приведения short в int без потери данных " + x);

        byte z = (byte) c;
        System.out.println("Пример явного приведения byte в int c потерей данных " + z);


        char name = 'A';
        System.out.println((int)name);
        System.out.println(name + 1);
        System.out.println((char) (name + 1));










    }
}
