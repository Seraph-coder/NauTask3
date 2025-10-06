package task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Класс для работы со списком случайных чисел.
 * Генерирует список из 100000 случайных чисел от - 10_000 до + 10_000,
 * сортирует его методом выбора {@link #selectionSort(List)} и выводит на экран до и после сортировки.
 */
public class WorkWithList {
    public static void main(String[] args) {
        Random random = new Random();
        List<Double> rndList = new ArrayList<>(random
                .doubles(100_000, -10_000, 10_000)
                .boxed()
                .toList());
        System.out.println("Не отсортированный список: " + rndList);
        selectionSort(rndList);
        System.out.println("Отсортированный список: " + rndList);
    }

    /**
     * Сортировка списка методом выбора.
     *
     * @param rndList список чисел для сортировки
     * @return отсортированный список
     */
    private static List<Double> selectionSort(List<Double> rndList) {
        for (int i = 0; i < rndList.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < rndList.size(); j++) {
                if (rndList.get(j) < rndList.get(minIndex)) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                double temp = rndList.get(i);
                rndList.set(i, rndList.get(minIndex));
                rndList.set(minIndex, temp);
            }
        }
        return rndList;
    }
}
