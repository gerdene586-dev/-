import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int songolt = -1;

        while (songolt != 0) {

            System.out.println("\nсонголт оруулах цэс");
            System.out.println("1.оюутны голч бодох:");
            System.out.println("2.шугаман жагсаалт:");
            System.out.println("3.шугаман жагсаалт холболт хэрэгжүүлэлт");
            System.out.println("4.cтек");
            System.out.println("5.Чингэлэг эрэмбэлэх бодлого");
            System.out.println("0.гарна");

            System.out.print("сонголт оруулна уу : ");

            if (sc.hasNextInt()) {

                songolt = sc.nextInt();

                switch (songolt) {
                    case 3: {
                        MyChain chain1 = new MyChain();
                        int chainSongolt = -1;

                        while (chainSongolt != 0) {
                            System.out.println("\n--- Холбоотой жагсаалтын цэс (MyChain) ---");
                            System.out.println("1. Элемент нэмэх (add)");
                            System.out.println("2. Жагсаалтыг хэвлэх (display)");
                            System.out.println("3. Массив руу хөрвүүлэх (toArray)");
                            System.out.println("4. Олон элемент ар араас нь нэмэх (addRange)");
                            System.out.println("5. Хоёр жагсаалтыг нэгтгэх (Union)");
                            System.out.println("6. Хоёр жагсаалтын огтлолцол олох (Intersection)");
                            System.out.println("0. Үндсэн цэс рүү буцах");
                            System.out.print("Сонголтоо оруулна уу: ");

                            if (sc.hasNextInt()) {
                                chainSongolt = sc.nextInt();
                                switch (chainSongolt) {
                                    case 1:
                                        System.out.print("Нэмэх утгаа оруул (тоо эсвэл үг): ");
                                        String val = sc.next();
                                        chain1.add(val);
                                        System.out.println("Амжилттай нэмэгдлээ.");
                                        break;

                                    case 2:
                                        chain1.display();
                                        break;

                                    case 3:
                                        Object[] arrRes = chain1.toArray();
                                        System.out.print("Массив руу хөрвүүлсэн үр дүн: [ ");
                                        for (Object o : arrRes) {
                                            System.out.print(o + " ");
                                        }
                                        System.out.println("]");
                                        break;

                                    case 4:
                                        System.out.print("Хэдэн элемент оруулах вэ? ");
                                        if (sc.hasNextInt()) {
                                            int count = sc.nextInt();
                                            Object[] elements = new Object[count];
                                            for (int i = 0; i < count; i++) {
                                                System.out.print((i + 1) + "-р элементийг оруул: ");
                                                elements[i] = sc.next();
                                            }
                                            chain1.addRange(elements);
                                            System.out.println("Элементүүд нэмэгдлээ.");
                                        } else {
                                            System.out.println("Буруу утга орууллаа!");
                                            sc.next();
                                        }
                                        break;

                                    case 5: {
                                        MyChain chain2 = new MyChain();
                                        System.out.print("Хоёр дахь жагсаалтад хэдэн элемент оруулах вэ? ");
                                        if (sc.hasNextInt()) {
                                            int c2Count = sc.nextInt();
                                            for (int i = 0; i < c2Count; i++) {
                                                System.out.print((i + 1) + "-р элементийг оруул: ");
                                                chain2.add(sc.next());
                                            }
                                            MyChain unionResult = chain1.union(chain2);
                                            System.out.print("Нэгтгэсэн жагсаалт (Union): ");
                                            unionResult.display();
                                        } else {
                                            System.out.println("Буруу утга!");
                                            sc.next();
                                        }
                                        break;
                                    }

                                    case 6: {
                                        MyChain chain2 = new MyChain();
                                        System.out.print("Харьцуулах хоёр дахь жагсаалтад хэдэн элемент оруулах вэ? ");
                                        if (sc.hasNextInt()) {
                                            int c2Count = sc.nextInt();
                                            for (int i = 0; i < c2Count; i++) {
                                                System.out.print((i + 1) + "-р элементийг оруул: ");
                                                chain2.add(sc.next());
                                            }
                                            MyChain interResult = chain1.intersection(chain2);
                                            System.out.print("Огтлолцсон жагсаалт (Intersection): ");
                                            interResult.display();
                                        } else {
                                            System.out.println("Буруу утга!");
                                            sc.next();
                                        }
                                        break;
                                    }

                                    case 0:
                                        System.out.println("Үндсэн цэс рүү буцлаа.");
                                        break;

                                    default:
                                        System.out.println("Сонголт буруу!");
                                }
                            } else {
                                System.out.println("Зөвхөн тоо оруулна уу!");
                                sc.next();
                            }
                        }
                        break;
                    }

                    case 2: {

                        ArrayLinearList arr = new ArrayLinearList(sc);

                        int listSongolt = -1;

                        while (listSongolt != 0) {

                            System.out.println("\nШугаман жагсаалтын цэс");

                            System.out.println("1. Хамгийн их утга олох");

                            System.out.println("2. Хамгийн бага утга олох");

                            System.out.println("3. Элементүүдийн нийлбэр олох");

                            System.out.println("4. Элементүүдийн дундаж олох");

                            System.out.println("5. Сондгой элементүүд устгах");

                            System.out.println("6. Өсөх эрэмбээр эрэмбэлэх");

                            System.out.println("0. Буцах");

                            System.out.print("Сонголтоо оруулна уу: ");

                            if (sc.hasNextInt()) {

                                listSongolt = sc.nextInt();

                                switch (listSongolt) {

                                    case 1:

                                        System.out.println("Хамгийн их утга: " + arr.Max());

                                        break;

                                    case 2:

                                        System.out.println("Хамгийн бага утга: " + arr.Min());

                                        break;

                                    case 3:

                                        System.out.println("Нийлбэр: " + arr.Sum());

                                        break;

                                    case 4:

                                        System.out.println("Дундаж: " + arr.Average());

                                        break;

                                    case 5:

                                        arr.RemoveOdd();

                                        arr.Display();

                                        break;

                                    case 6:

                                        arr.Sort();

                                        arr.Display();

                                        break;

                                    case 0:

                                        System.out.println("Үндсэн цэс рүү буцлаа.");

                                        break;

                                    default:

                                        System.out.println("Сонголт буруу!");

                                }

                            } else {

                                System.out.println("Зөвхөн тоо оруулна уу!");

                                sc.next();

                            }

                        }

                        break;
                    }

                    case 1:
                        Oyutan.golchBodoh(sc);
                        break;

                    case 5:
                        ContainerSortingProblem.run();
                        break;

                    case 4: {
                        MyStack stack = new MyStack();
                        int stackSongolt = -1;

                        System.out.println("\n--- Стек (MyStack) цэс ---");
                        System.out.println("1. Нэг эсвэл олон элемент нэмэх (push)");
                        System.out.println("2. Оройн элементийг устгах (pop)");
                        System.out.println("3. Оройн элементийг харах (peek)");
                        System.out.println("4. Стек харуулах");
                        System.out.println("5. Элементийн тоо харах");
                        System.out.println("6. Хоосон эсэхийг шалгах");
                        System.out.println("7. Стек хоёр хуваах");
                        System.out.println("8. Өөр стек нэгтгэх");
                        System.out.println("0. Үндсэн цэс рүү буцах");
                        System.out.println("Олон утгыг нэг мөрөнд зайгаар тусгаарлан оруулна (жишээ: 8 9 89 98).");
                        System.out.println("Эхний утга стек рүү хамгийн түрүүнд орж, доод талд байрлана.");

                        while (stackSongolt != 0) {
                            System.out.print("Сонголтоо оруулна уу: ");

                            if (!sc.hasNextInt()) {
                                System.out.println("Зөвхөн тоо оруулна уу!");
                                sc.next();
                                continue;
                            }

                            stackSongolt = sc.nextInt();
                            switch (stackSongolt) {
                                case 1:
                                    stack.inputStack(sc);
                                    break;

                                case 2:
                                    if (stack.isEmpty()) {
                                        System.out.println("Стек хоосон байна.");
                                    } else {
                                        System.out.println("Устгасан элемент: " + stack.pop());
                                    }
                                    break;

                                case 3:
                                    if (stack.isEmpty()) {
                                        System.out.println("Стек хоосон байна.");
                                    } else {
                                        System.out.println("Оройн элемент: " + stack.peek());
                                    }
                                    break;

                                case 4:
                                    stack.printStack();
                                    break;

                                case 5:
                                    System.out.println("Стек дэх элементийн тоо: " + stack.size());
                                    break;

                                case 6:
                                    System.out.println(stack.isEmpty()
                                            ? "Стек хоосон байна."
                                            : "Стек хоосон биш байна.");
                                    break;

                                case 7: {
                                    MyStack[] parts = stack.splitStack();
                                    System.out.println("Эхний хэсэг:");
                                    parts[0].printStack();
                                    System.out.println("Хоёр дахь хэсэг:");
                                    parts[1].printStack();
                                    break;
                                }

                                case 8: {
                                    MyStack otherStack = new MyStack();
                                    otherStack.inputStack(sc);
                                    MyStack combinedStack = stack.combineStack(otherStack);
                                    System.out.println("Нэгтгэсэн стек:");
                                    combinedStack.printStack();
                                    break;
                                }

                                case 0:
                                    System.out.println("Үндсэн цэс рүү буцлаа.");
                                    break;

                                default:
                                    System.out.println("Сонголт буруу!");
                            }
                        }
                        break;
                    }

                    case 0:
                        System.out.println("ажилгаа дууслаа.");
                        break;

                    default:

                        System.out.println("");
                        System.out.println("");
                        System.out.println("сонголт буруу!");
                }

            } else {

                System.out.println("");
                System.out.println("");
                System.out.println("гараас өгөх утга тоо байх ёстой!");
                sc.next();
            }

        }

        sc.close();
    }
}