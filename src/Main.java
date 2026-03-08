//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.text.DecimalFormat;
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1" +"\n");
        int firstFriday = 3;
        for (; firstFriday <= 31; firstFriday += 7) {
            System.out.println("Сегодня пятница, " + firstFriday + "-е число. Необходимо подготовить отчет.");
        }

        System.out.println("Задача 2.1" + "\n");
        int distance = 42195;
        int step = 500;
        int distanceTraveled = 0;
        int distanceLeft = distance;
        do {System.out.println("Держитесь! Осталось " + distanceLeft + " метров");
            distanceTraveled += step;
            distanceLeft = distance - distanceTraveled;
        }
        while (distanceTraveled <= distance);
        System.out.println("\n");

        System.out.println("Задача 2.2" + "\n");
        int distance1 = 42195;
        int step1 = 500;
        int distanceTraveled1 = 0;
        int distanceLeft1 = distance1;
        for (; distanceTraveled1 <= distance1; distanceTraveled1 += step1) {
            distanceLeft1 = distance1 - distanceTraveled1;
            System.out.println("Держитесь! Осталось " + distanceLeft1 + " метров");
        }
        System.out.println("\n");

        System.out.println("Задача 3.1" + "\n");
        int budget = 2000;
        int days = 0;
        int budgetEnd = budget;
        while (budgetEnd > 0) {
            days++;
            if (days % 5 == 0) {
                continue;
            }
            budgetEnd = budgetEnd - 100;
        }
        System.out.println(budget + " рублей вам хватит на " + days + " дней парковки");

        System.out.println("Задача 3.2" + "\n");
        int budget1 = 500;
        int days1 = 0;
        int days2 = 0;
        int budget2 = 0;
        for (; budget2 < budget1; days1++) {
            budget2 = budget2 + 100;
            days2++;
            if (days1 % 5 == 0) {
                days2++;
            }
        }
        System.out.println(budget1 + " рублей вам хватит на " + days2 + " дней парковки");


        System.out.println("Задача 4" + "\n");
        int month = 0;
        int payment = 15000;
        double capital = 12000000;
        double interestRate = 0.07;
        double total = 0;
        DecimalFormat df = new DecimalFormat ("0.00");
        while (true) {
            month++;
            total += payment;
            if (month % 6 ==0) {
                double interest = total * interestRate;
                interest = Math.round(interest * 100.0) / 100.0;
                total += interest;
                System.out.println("Месяц: " + month + ", начислены проценты: " + interest + " рублей");
            }
            System.out.println("Сумма накоплений за " + month + " месяц составила " + df.format(total) + " рублей");
            if (total >= capital)
            {
                System.out.println("Цель достигнута через " + month + " месяцев");
                System.out.println("Итоговая сумма " + df.format(total) + " рублей" + "\n");
                break;
            }
        }

        System.out.println("Задача 5" + "\n");
        int charge = 20;
        int totalCharge = 100;
        int minute = 0;
        int overheats = 0;
        int totalMinute = 0;
        System.out.println("Начало зарядки. Текущий заряд " + charge + "%");
        System.out.println("Процесс зарядки ...\n");
        while (charge < totalCharge && overheats < 3) {
            for (; minute <= 10 && charge < totalCharge; minute++) {
                if (minute  == 10) {
                    System.out.println("Минута " + (totalMinute + minute) + ": Обнаружен перегрев! " +
                            "Прерывание зарядки на 2 минуты");
                    overheats++;
                    System.out.println("Предупреждение о перегреве №" + overheats);
                    if (overheats >= 3) {
                        charge += 2;
                        totalMinute += minute;
                        System.out.println("Зарядка после 10 минут: " + charge + "%");
                        break;
                    }
                    charge += 2;
                    totalMinute += minute;
                    System.out.println("Текущий заряд: " + charge + "%");
                    System.out.println("Пауза на 2 минуты...");
                    totalMinute += 2;
                    minute = 10;
                } else {
                    charge += 2;
                    totalMinute++;
                    System.out.println("Минута " + totalMinute + ": Зарядка " + charge + "%");
                }
                if (charge >= totalCharge) {
                    charge = totalCharge;
                    break;
                }
            }
        }
        System.out.println("\n" + "Результат");
        if (overheats >= 3) {
            System.out.println("Зарядка прекращена из-за превышения лимита перегревов!");
        } else { System.out.println("Зарядка завершена!");
        }
        System.out.println("Текущий заряд: " + totalCharge + "%");
        System.out.println("Общее время зарядки: " + totalMinute + "минут");
        System.out.println("Количество перегревов: " + overheats);
    }
}