import java.util.Scanner;

public class ArrayLinearList {
public int[] list;
public int size;

// Конструктор
public ArrayLinearList(Scanner sc) {

    System.out.print("Жагсаалтад хэдэн элемент оруулах вэ? ");
    size = sc.nextInt();

    list = new int[size];

    for (int i = 0; i < size; i++) {
        System.out.print((i + 1) + "-р элементийг оруул: ");
        list[i] = sc.nextInt();
    }
}

// Хамгийн их утга олох
public int Max() {

    int max = list[0];

    for (int i = 1; i < size; i++) {
        if (list[i] > max) {
            max = list[i];
        }
    }

    return max;
}

// Хамгийн бага утга олох
public int Min() {

    int min = list[0];

    for (int i = 1; i < size; i++) {
        if (list[i] < min) {
            min = list[i];
        }
    }

    return min;
}

// Элементүүдийн нийлбэр олох
public int Sum() {

    int sum = 0;

    for (int i = 0; i < size; i++) {
        sum += list[i];
    }

    return sum;
}

// Элементүүдийн дундаж олох
public double Average() {

    return (double) Sum() / size;
}

// Сондгой утгатай элементүүдийг устгах
public void RemoveOdd() {

    int j = 0;

    for (int i = 0; i < size; i++) {

        if (list[i] % 2 == 0) {
            list[j] = list[i];
            j++;
        }
    }

    size = j;

    System.out.println("Сондгой элементүүд устгагдлаа.");
}

// Өсөх эрэмбээр эрэмбэлэх
public void Sort() {

    for (int i = 0; i < size - 1; i++) {

        for (int j = 0; j < size - 1 - i; j++) {

            if (list[j] > list[j + 1]) {

                int temp = list[j];
                list[j] = list[j + 1];
                list[j + 1] = temp;
            }
        }
    }

    System.out.println("Жагсаалтыг өсөх эрэмбээр эрэмбэллээ.");
}

// Жагсаалтыг хэвлэх
public void Display() {

    System.out.print("Жагсаалт: ");

    for (int i = 0; i < size; i++) {
        System.out.print(list[i] + " ");
    }

    System.out.println();
}
}