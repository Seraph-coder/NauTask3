package task1;

import java.util.Arrays;
import java.util.Random;

/**
 * Класс для нахождения последнего положительного элемента в массиве
 */
public class WorkWithArray {
    /**
     * Главный метод для запуска программы, генерирующий массив из 100_000 случайных чисел
     * и вызывающий метод {@link #findLastPositiveElement(int[])} для нахождения последнего положительного элемента
     */
    public static void main(String[] args) {
        Random rand = new Random();
        int[] randomArray = rand.ints(100_000).toArray();
        findLastPositiveElement(randomArray);
    }

    /**
     * <p>Метод для нахождения последнего положительного элемента в массиве</p>
     *
     * <p>Проходит по массиву с конца к началу и выводит сам массив и первый найденный
     * положительный элемент.
     * Если положительных элементов нет, выводит соответствующее сообщение.</p>
     *
     * @param array массив целых чисел, в котором нужно найти последний положительный элемент
     */
    public static void findLastPositiveElement(int[] array) {
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] > 0) {
                System.out.println(Arrays.toString(array) + "\n" +
                        "Последний положительный элемент в массиве " + array[i]);
                return;
            }
        }
        System.out.println("В массиве нет положительных элементов");
    }
}
