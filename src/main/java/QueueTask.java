import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Класс QueueTask реализует интерфейс Task и использует BlockingQueue
 * для хранения и обработки данных обобщённого типа в отдельном потоке.
 * Метод start() запускает поток, который извлекает и печатает данные из очереди.
 * Метод stop() останавливает поток.
 * Метод addData(T item) добавляет строку в очередь.
 */
class QueueTask<T> implements Task {
    private final BlockingQueue<T> dataQueue;

    private volatile boolean isStopped = false;

    private Thread worker;

    /**
     * Конструктор класса QueueTask.
     * @param capacity максимальный размер очереди
     */
    public QueueTask(int capacity) {
        this.dataQueue = new ArrayBlockingQueue<>(capacity);
    }

    /**
     * Запускает поток, который извлекает и печатает данные из очереди.
     */
    @Override
    public void start() {
        if (worker != null && worker.isAlive()) {
            return;
        }
        isStopped = false;

        worker = new Thread(() -> {
            T data;
            try {
                while (!isStopped) {
                    data = dataQueue.take();
                    System.out.println(data);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.start();
    }

    /**
     * Останавливает поток.
     */
    @Override
    public void stop() {
        isStopped = true;
        worker.interrupt();
    }

    /**
     * Добавляет строку в очередь.
     * @param item элемент данных для добавления в очередь
     */
    public void addData(T item) {
        dataQueue.add(item);
    }
}