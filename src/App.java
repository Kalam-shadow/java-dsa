import com.example.linky.LinkyBT;

public class App {
    public static void main(String[] args) throws Exception {
        LinkyBT<Integer> tree = new LinkyBT<>();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        tree.insert(6);
        tree.insert(7);
        tree.insert(8);
        tree.insert(-1);
        tree.insert(-1);
        tree.insert(-1);
        tree.insert(-1);
        tree.insert(-1);
        tree.insert(-1);
        tree.insert(9);

        tree.BFS(-1);
        tree.displaySpiral2(-1);
    }
}
