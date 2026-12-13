package review;

import review.util.Utils;

// 复习简单排序：冒泡，选择，插入
// 使用排序：归并，快排，堆排
// 特定情况下的排序：桶排
// 并进行性能测试
public class Sort {
    // 我去，就写了两天c++，java不会写了都

    public static void main(String[] args) {
        // ----------- test -----------
        // testBubbleSort();
        //testChoiceSort();
        //testInsertionSort();
        //testMergeSort();
        //testQuickSort();
        //testBucketSort();
        testHeapSort();
    }

    private static void testBubbleSort() {
        // java的数组变量本质是一个引用，变量本身存放在栈空间
        // java里面new出来的对象，一般都是从堆空间分配出来的空间，再由JVM的GC机制自动管理
        // 底层还是会去创建一个对象返回，所以是由一些属性值的
        int[] arr = new int[]{5,4,2,1,9,0,5,3,7,8,1};

        bubbleSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testChoiceSort() {
        int[] arr = new int[]{5,4,100,2,1,9,0,5,3,7,8,1};

        choiceSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testInsertionSort() {
        int[] arr = new int[]{5,4,100,200,35,1,9,0,-1,5,3,7,8,1};

        insertionSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testMergeSort() {
        int[] arr = new int[]{5,4,100,200,1,35,9,0,-2,-1,5,3,7,8,1};

        mergeSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testQuickSort() {
        int[] arr = new int[]{5,4,100,200,11,1,35,9,0,-2,-1,5,3,7,8,1};

        quickSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testBucketSort() {
        int[] arr = new int[]{5,4,1000,100,200,11,1,35,9,23,45,99,0,5,3,7,8,1};

        bucketSort(arr,0,arr.length-1);

        Utils.printArray(arr);
    }

    private static void testHeapSort() {
        int[] arr = new int[]{5,4,1000,100,200,2500,11,1,35,9,23,45,99,0,5,3,7,8,1};

        heapSort(arr,arr.length-1);

        Utils.printArray(arr);
    }



    /**
     *在指定范围内，进行有序化
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void bubbleSort(int[] arr,int start,int end) {
        for(int i=start; i<end+1;i++) {
            for(int j=start + 1; j < end + 1 - (i-start); j++) {
                if(arr[j] < arr[j-1]) Utils.swap(arr,j,j-1);
            }
        }
    }

    /**
     *在指定范围内，进行有序化
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void choiceSort(int[] arr,int start,int end) {
        int maxIndex = start;
        for(int i=start; i<end+1;i++) {
            for(int j=start; j<end+1 -(i-start); j++) {
                if(arr[j] > arr[maxIndex]) maxIndex = j;
            }
            Utils.swap(arr,maxIndex,end-(i-start));
            maxIndex = start;
        }
    }

    /**
     *在指定范围内，进行有序化
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void insertionSort(int[] arr,int start,int end) {
        for(int i=start+1; i<end+1;i++) {
            int j = i;
            while(j > start && arr[j] < arr[j-1]) {
                Utils.swap(arr,j,j-1);
                j--;
            }
        }
    }

    /**
     * 使指定范围内的数据有序
     * 借助辅助空间和递归，先递归细分数据再有序合并依次返回，最终实现排序
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void mergeSort(int[] arr,int start,int end) {
        if(start == end) return ;
        int mid = start + (end - start)/2; // 不直接相加确保数据不溢出
        mergeSort(arr,start,mid); // 使左半部分自有序
        mergeSort(arr,mid+1,end); // 使得右半部分自有序

        // 合并两个部分
        merge(arr,start,mid,end);
    }
    public static void merge(int[] arr,int start,int mid,int end) {
        // 辅助空间
        int[] help = new int[end-start+1];
        int i = 0; // 维护辅助空间
        int p1 = start;
        int p2 = mid+1;
        while(p1<=mid &&p2<=end) {
            if(arr[p1] > arr[p2]) {
                help[i++] = arr[p2++];
            } else if(arr[p1] < arr[p2]) {
                help[i++] = arr[p1++];
            } else {
                help[i++] = arr[p1++];
            }
        }

        // 处理剩余的
        while(p1<=mid) {
            help[i++] = arr[p1++];
        }
        while(p2<=end) {
            help[i++] = arr[p2++];
        }

        // 最后将help数组拷贝到arr数组
        System.arraycopy(help,0,arr,start,end-start+1);
    }

    /**
     * 快排，将数简单的分层，在数组中随机选择分层边界，然后按照<=>三层将数据进行简单划分，可以确保等于的部分在有序位置，然后递归处理<和>的部分再次确保=的部分在有序位置，最终使得整个数组有序
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void quickSort(int[] arr,int start,int end) {
        if(start == end) return;
        int[] res = partition(arr, start, end);
        if(res[0] > start) quickSort(arr,start,res[0]);
        if(res[1] < end) quickSort(arr,res[1],end);
    }
    public static int[] partition(int[] arr,int start,int end) {
        // 范围内随机抽取一个数，然后放到范围内数组末尾
        Utils.swap(arr,(int)(Math.random() * (end-start+1)) + start,end);

        int p1 = start -1; // 记录<区域右边界
        int p2 = end; // 记录>区域左边界
        int i = start; // 用于遍历数组
        int num = arr[end];
        while(i < p2) {
            if(arr[i] < num)  {
                Utils.swap(arr,i++,++p1);
            } else if(arr[i] > num) {
                Utils.swap(arr,i,--p2);
            } else {
                i++;
            }
        }

        Utils.swap(arr,p2++,end);
        return new int[]{p1,p2};
    }

    /**
     * 桶排序
     * 处理范围：正整数和0
     * @param start 起始索引
     * @param end 结束索引
     */
    public static void bucketSort(int[] arr,int start,int end) {
        int max = arr[start];
        for(int i=start; i<end+1;i++) {
            max = Math.max(max,arr[i]);
        }

        int d = getDegree(max);

        // 进行d次，入桶出桶
        for (int i = 1; i <= d; i++) {
            // 统计对应位的数量
            int[] counts = new int[10];
            for(int j=start; j<end+1;j++) {
                counts[digit(arr[j],i)]++;
            }

            // 前缀和化
            for (int j = 1; j < counts.length; j++) {
                counts[j] += counts[j-1];
            }

            // 从后遍历数组(可以让排序具有稳定性)，通过counts数组获取位置，放入桶中
            // 确保稳定性的说明：将最右边的放到最右边能够让5 5依然是原来的5 5
            int[] bucket = new int[end - start + 1];
            for (int j = end; j >= start; j--) {
                bucket[--counts[digit(arr[j],i)]] = arr[j];
            }

            System.arraycopy(bucket,0,arr,start,end-start+1);
        }
    }
    public static int digit(int num, int degree) {
        for (int i = 0; i < degree - 1; i++) {
            num /=10;
        }

        return num % 10;
    }
    public static int getDegree(int num) {
        if(num == 0) return 1;

        int degree = 0;
        while(num != 0) {
            degree++;
            num /= 10;
        }

        return degree;
    }

    /**
     * 大根堆能直接实现升序排序，小根堆是直接实现倒叙排序
     * 堆排序，利用堆结构的有序性维护，实现排序功能，但堆结构功能不止这些
     * 堆排序的起始索引必须是0
     * @param end 结束索引
     */
    public static void heapSort(int[] arr,int end) {
        int[] heap = new int[end+1];
        for (int i = 0; i < end+1; i++) {
            heapInsert(heap,i,arr[i]);
        }

        for(int i = end; i > 0; i--) { // 当i=0时就是自己和自己交换，所以不用等于0
            Utils.swap(heap,0,i);
            heapify(heap,0,i); // 原本的size是i+1，但是移动后size应该变小一所以是i
        }

        System.arraycopy(heap,0,arr,0,end+1);
    }
    public static void heapInsert(int[] arr, int heapSize, int num) {
        // 程序员自己确保heapSize再arr的长度范围内
        if(heapSize == arr.length) {
            System.out.println("arr堆空间已经满了！！！");
            return;
        }

        arr[heapSize] = num;
        int index = heapSize;
        while(arr[(index-1)/2] < arr[index]) { // -1/2=0(向0取整) 所以 index等于0之后是arr[0] < arr[0] 条件不会通过所以会停止
            Utils.swap(arr,index,(index-1)/2);
            index =  (index-1)/2;
        }
    }
    public static void heapify(int[] arr,int index,int heapSize) {
        // 当前的使用环境，index都是0，不需要向上调整，但是为了功能的健壮性保留了这部分代码
        // 首先判断是否需要向上调整
        while(arr[(index-1)/2] < arr[index]) {
            Utils.swap(arr,index,(index-1)/2);
            index =  (index-1)/2;
        }

        // 判断是否需要向下调整
        while(index * 2 +1 < heapSize) {
            int maxIndex = index * 2 +1;
            if(index * 2 +2 < heapSize) {
                maxIndex = arr[index*2+1] > arr[index*2+2] ? index * 2 +1 : index*2+2;
            }

            maxIndex = arr[index] > arr[maxIndex] ? index : maxIndex;
            Utils.swap(arr,index,maxIndex);

            if(index == maxIndex) break;
            index = maxIndex;
        }

    }
}
