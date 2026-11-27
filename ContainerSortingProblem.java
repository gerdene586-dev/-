import java.util.Random;

public class ContainerSortingProblem {
    private static final int MIN_TRAIN_SIZE = 20;
    private static final int MAX_TRAIN_SIZE = 30;

    public static void run() {
        Random random = new Random();
        int directionCount = random.nextInt(11) + 10;
        int incomingTrainCount = random.nextInt(6) + 5;

        Train[] incomingTrains = new Train[incomingTrainCount];
        MyChain stationIncomingTrains = new MyChain();
        MyChain[] directionTracks = new MyChain[directionCount];
        for (int i = 0; i < directionCount; i++) {
            directionTracks[i] = new MyChain();
        }

        int containerId = 1;
        for (int i = 0; i < incomingTrains.length; i++) {
            int trainSize = random.nextInt(MAX_TRAIN_SIZE - MIN_TRAIN_SIZE + 1)
                    + MIN_TRAIN_SIZE;
            Train train = new Train("In" + (i + 1), '\0');

            for (int j = 0; j < trainSize; j++) {
                char destination = (char) ('A' + random.nextInt(directionCount));
                train.addContainer(new Container("C" + containerId++, destination));
            }

            incomingTrains[i] = train;
            stationIncomingTrains.add(train);
        }

        System.out.println("\n--- Чингэлэг эрэмбэлэх бодлого ---");
        System.out.println("Чиглэлийн тоо (M): " + directionCount);
        System.out.println("Ирсэн цувааны тоо (N): " + incomingTrainCount);
        System.out.println("\nИрсэн цуваанууд (вагонууд массив дүрслэлтэй):");
        for (Train train : incomingTrains) {
            train.display();
        }

        while (!stationIncomingTrains.isEmpty()) {
            Train incomingTrain = (Train) stationIncomingTrains.removeFirst();
            for (int i = 0; i < incomingTrain.size(); i++) {
                Container container = incomingTrain.getContainer(i);
                directionTracks[container.getDestination() - 'A'].add(container);
            }
        }

        MyChain outgoingTrains = new MyChain();
        MyChain waitingTrains = new MyChain();
        int outgoingNumber = 1;
        int waitingNumber = 1;

        for (int i = 0; i < directionTracks.length; i++) {
            MyChain track = directionTracks[i];

            while (track.size() >= MIN_TRAIN_SIZE) {
                int remaining = track.size();
                int trainSize;
                if (remaining <= MAX_TRAIN_SIZE) {
                    trainSize = remaining;
                } else if (remaining - MAX_TRAIN_SIZE >= MIN_TRAIN_SIZE) {
                    trainSize = MAX_TRAIN_SIZE;
                } else {
                    trainSize = MIN_TRAIN_SIZE;
                }

                Train outgoingTrain = new Train("Out" + outgoingNumber++, (char) ('A' + i));
                moveContainers(track, outgoingTrain, trainSize);
                outgoingTrains.add(outgoingTrain);
            }

            if (!track.isEmpty()) {
                Train waitingTrain = new Train("Wait" + waitingNumber++, (char) ('A' + i));
                moveContainers(track, waitingTrain, track.size());
                waitingTrains.add(waitingTrain);
            }
        }

        System.out.println("\nЯвах цуваанууд (өртөөн дээрх холбоост жагсаалт):");
        displayTrainList(outgoingTrains);
        System.out.println("\nХүлээх цуваанууд (20-оос цөөн вагонтой):");
        if (waitingTrains.isEmpty()) {
            System.out.println("Хүлээх цуваа алга.");
        } else {
            displayTrainList(waitingTrains);
        }
    }

    private static void moveContainers(MyChain source, Train destination, int count) {
        for (int i = 0; i < count; i++) {
            destination.addContainer((Container) source.removeFirst());
            destination.recordRemove();
        }
    }

    private static void displayTrainList(MyChain trains) {
        for (Object item : trains.toArray()) {
            ((Train) item).display();
        }
    }

    private static class Train {
        private final String name;
        private final char destination;
        private final Container[] containers = new Container[MAX_TRAIN_SIZE];
        private int size;
        private int addCount;
        private int removeCount;

        private Train(String name, char destination) {
            this.name = name;
            this.destination = destination;
        }

        private void addContainer(Container container) {
            containers[size++] = container;
            addCount++;
        }

        private void recordRemove() {
            removeCount++;
        }

        private int size() {
            return size;
        }

        private Container getContainer(int index) {
            return containers[index];
        }

        private void display() {
            String destinationText = destination == '\0'
                    ? ""
                    : " | Чиглэл: " + destination;
            System.out.println(name + destinationText + " | Вагон: " + size
                    + " | Add: " + addCount + " | Remove: " + removeCount);
            System.out.print("  ");
            for (int i = 0; i < size; i++) {
                System.out.print(containers[i] + " ");
            }
            System.out.println();
        }
    }

    private static class Container {
        private final String id;
        private final char destination;

        private Container(String id, char destination) {
            this.id = id;
            this.destination = destination;
        }

        private char getDestination() {
            return destination;
        }

        @Override
        public String toString() {
            return id + "(" + destination + ")";
        }
    }
}
