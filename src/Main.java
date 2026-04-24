//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        dog = dog * 4;
        cat = cat * 4;
        paper = paper * 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        dog = dog / 3.5;
        cat = cat / 1.6;
        paper = paper / 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        var friend = 19;
        System.out.println(friend);
        friend = friend * 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);
        var box1 = 78.2;
        var box2 = 82.7;
        var allBox = box1 + box2;
        System.out.println("Общая масса боксеров - " + allBox + " кг.");
        var raznicaMass = box2 - box1;
        System.out.println("Разница в массе бойцов - " + raznicaMass + " кг.");
        var ostatok = box2 % box1;
        System.out.println("Остаток от деления масс бойцов - " + ostatok);

        var allTime = 640;
        var timeRab = 8;
        var kolSotr = allTime / timeRab;
        System.out.println("Всего сотрудников в компании - " + kolSotr + " человек");
        kolSotr = kolSotr + 94;
        timeRab = 640 / kolSotr;
        System.out.println("Если в компании работает "+ kolSotr + " человек, то всего " + timeRab +
                " часов работы может быть поделено между сотрудниками");

        }
    }
