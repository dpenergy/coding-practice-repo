package binarytree;

public class Main03 {
    public static void main(String[] args) {
        printFold(7);
    }

    public static void printFold(int flodTimes) {
        process(1, flodTimes, false);
    }

    /**
     * 从上向下打印折痕
     *
     * @param i  当前的层数
     * @param N  总层数（折叠一次就加一层，折叠N次就有N层）
     * @param up 当前节点折痕为凸折痕则为true为凹折则为false
     */
    public static void process(int i, int N, boolean up) {
        if (i > N) return;

        process(i + 1, N, false); // 折痕的上方视为左方，这里的左方即为左子节点都是凹
        System.out.println(up ? "凸" : "凹");
        process(i + 1, N, true);
    }

}
