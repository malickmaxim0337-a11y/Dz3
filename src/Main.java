import javax.swing.plaf.synth.SynthTextAreaUI;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

        // Задание 1
        System.out.println("\n\tЗадание №1\n");

        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("Значение переменной dog - " + dog);
        System.out.println("Значение переменной cat - " + cat);
        System.out.println("Значение переменной paper - " + paper);

        // Задание 2
        System.out.println("\n\tЗадание №2\n");

        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println("Значение переменной dog после увеличения - " + dog);
        System.out.println("Значение переменной cat после увеличения - " + cat);
        System.out.println("Значение переменной paper после увеличения - " + paper);

        // Задание 3
        System.out.println("\n\tЗадание №3\n");

        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println("Значение переменной dog после уменьшения - " + dog);
        System.out.println("Значение переменной cat после уменьшения - " + cat);
        System.out.println("Значение переменной paper после уменьшения - " + paper);

        // Задание 4
        System.out.println("\n\tЗадание №4\n");

        var friend = 19;
        System.out.println("Значение переменной friend - " + friend);

        friend = friend + 2;
        System.out.println("Значение переменной friend после увеличения - " + friend);

        friend = friend / 7;
        System.out.println("Значение переменной friend после деления - " + friend);

        // Задание 5
        System.out.println("\n\tЗадание №5\n");

        var frog = 3.5;
        System.out.println("Значение переменной frog - " + frog);

        frog = frog * 10;
        System.out.println("Значение переменной frog увеличенной в 10 раз - " + frog);

        frog = frog / 3.5;
        System.out.println("Значение переменной frog поделённой на 3.5 - " + frog);

        frog = frog + 4;
        System.out.println("Значение переменной frog увеличенной на 4 - " + frog);

        // Задание 6
        System.out.println("\n\tЗадание №6\n");

        var boxerNumberOne = 78.2;
        var boxerNumberTwo = 82.7;

        var totalBoxerWeight = boxerNumberOne + boxerNumberTwo;
        System.out.println("Общая масса боксёров - " + totalBoxerWeight);

        var boxerWeightDiff = boxerNumberTwo - boxerNumberOne;
        System.out.println("Разница между массами боксёров - " + boxerWeightDiff);

        // Задание 7
        System.out.println("\n\tЗадание №7\n");

        var weightRemain = boxerNumberTwo % boxerNumberOne;
        System.out.println("Остаток от деления масс двух боксёров - " + weightRemain);

        // Задание 8
        System.out.println("\n\tЗадание №8\n");

        var totalHours = 640;
        var hoursPerEmployee = 8;

        var employees = totalHours / hoursPerEmployee;
        System.out.println("Всего работников в компании — " + employees + " человек");

        var additionalEmployees = 94;
        var newEmployees = employees + additionalEmployees;
        var newTotalHours = newEmployees * hoursPerEmployee;

        System.out.println("Если в компании работает " + newEmployees + " человек, то всего " + newTotalHours + " часов работы может быть поделено между сотрудниками");








}
