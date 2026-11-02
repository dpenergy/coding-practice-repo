#include<iostream>
#include<stack>

// 手动实现一个栈结构（顺序栈和链栈）
// 定义两个类，在类中实现栈类
// 然后再用自己实现的这个栈来完成题目中的算法题

// [c++事多]
// 1. 成员变量和成员方法不可以同名，会导致歧义
class SequenceStack {
private:
    // 定义一个int capacity;size就会立即从栈里面获取4字节的空间
    int capacity;
    int stackTop;
    // 使用new就是从堆里面获取内存空间，不使用new就是从栈里面获取空间
    int* stack; // 手动创建，手动释放delete[] stack

    void copy(int *src, int *purpose, int counts) {
        for (size_t i = 0; i < counts; i++){
            purpose[i] = src[i];
        }
    }
public:
    // 和Java一样，如果没有定义任何的构造函数，编译器会自动生成一个默认的空参构造函数，如果定义了构造函数就不会自动生成
    // C++使用初始化列表初始化成员变量,单也相当于定义了空参构造函数
    SequenceStack():capacity(10),stackTop(-1),stack(new int[10]){}

    void push(int num) {
        if(stackTop == capacity -1) {
            // 扩增空间，拷贝原始数据，释放原始空间
            capacity *= 2;
            int * newStack = new int[capacity];
            copy(stack,newStack,stackTop+1);
            delete[] stack;
            stack = newStack;
        }

        stack[++stackTop] = num;
    }

    // C++提供的栈，pop方法并不会返回弹出的值，所以我门自己用c++写的栈也尽量符合C++的风格以免和记混淆
    void pop() {
        if(stackTop != -1) {
            stackTop--;
        } else {
            std::cout << "栈为空" << std::endl;
        }
    }

    int top() {
        if(stackTop != -1) {
            return stack[stackTop];
        } else {
            std::cout << "栈为空" << std::endl;
            return INT32_MIN; // 返回c++中的最小整数常量
        }
    }

    void clear() {
        stackTop = -1;
        delete[] stack; // 释放为stack分配的堆内存空间
        stack = new int[10];
    }

    int size() {
        return stackTop+1;
    }

    bool empty() {
        if(stackTop > -1) {
            return false;
        } else {
            return true;
        }
    }

    // Rule of Three (析构，拷贝，赋值运算)：如果不完成可能导致双重释放内存导致程序直接崩溃
    // 析构函数主要是用与手动处理对象内存释放的
    // 如果没有使用手动管理的堆内存就不需要写析构函数，如果用了就需要手动释放内存
    ~SequenceStack() {
        delete[] stack; // 手动释放内存空间
        stack = nullptr; // 避免野指针
    }
    // 现代做法，直接禁用拷贝构造和赋值运算符
    SequenceStack(const SequenceStack&) = delete;
    SequenceStack& operator=(const SequenceStack&)=delete;
    // 其它运算没有语义，同时也不会直接导致程序崩溃，至少可见，而非重复释放内存这样的不可见bug
};

struct Node {
    int value;
    Node* next;
};

class ListStack {
private:
    Node* stackTop;
    int capacity;
public:
    // 参数列表初始化
    ListStack():stackTop(nullptr),capacity(0){}
    // Rule of Three
    ~ListStack() {
        while(stackTop != nullptr) {
            Node * temp = stackTop;
            stackTop = stackTop->next;
            delete temp;
        }
    }
    // 现代做法，直接禁用拷贝构造和赋值运算符
    ListStack(const ListStack&) = delete;
    ListStack& operator=(const ListStack&)=delete;


    void push(int num) {
        Node * newNode = new Node();
        newNode->value = num;
        newNode->next = nullptr;   // c++不会进行默认赋值，如果不手动设置为nullptr的话，可能指向一个其它节点的位置
        capacity++;
        if(stackTop == nullptr) {
            stackTop = newNode;
        } else {
            newNode->next = stackTop;
            stackTop = newNode;
        }
    }

    int top() {
        if(capacity > 0) {
            return stackTop->value;
        } else {
            return INT32_MIN;
        }
    }

    void pop() {
        Node * temp = stackTop;
        stackTop = stackTop->next;
        capacity--;
        delete temp;
    }

    bool empty() {
        return capacity == 0 ? true : false; 
    }

    int size() {
        return capacity;
    }
    
    void clear() {
        while(stackTop != nullptr) {
            Node * temp = stackTop;
            stackTop = stackTop->next;
            delete temp;
            capacity--;
        }
    }
};

struct MNStatus {
    int m;
    int n;
    int res; // 子任务的结果
    bool is_Returning; // 子任务是否已经返回结果

    // 定义构造函数，方便声明结构体变量
    MNStatus(int m,int n): m(m),n(n),res(-1),is_Returning(false){}
};

void testSequenceStack();
void testListStack();
int ackermann(int m, int n);
int myAckermann(int m, int n);

int main() {
    std::cout << ackermann(2,1) << std::endl;
    // 计算过程如下：
    // 第一步：当前状态：m=1,n=2。匹配规则 3 (m>0,n>0)。公式：Ack(1−1,Ack(1,2−1))→Ack(0,Ack(1,1))。分析：要算出最终结果，必须先算出括号里的 Ack(1,1)。2.第二步（计算内层）：当前状态：m=1,n=1。匹配规则 3。公式：Ack(1−1,Ack(1,1−1))→Ack(0,Ack(1,0))。分析：现在必须先算出更深层的 Ack(1,0)。3.第三步（计算更深层）：当前状态：m=1,n=0。匹配规则 2 (m>0,n=0)。公式：Ack(1−1,1)→Ack(0,1)。4.第四步（触底反弹）：当前状态：m=0,n=1。匹配规则 1 (m=0)。结果：1+1=2。回溯：这个 2 就是第三步中 Ack(1,0) 的结果。5.第五步（回到第二步）：刚才算出 Ack(1,0)=2。代回第二步的公式：Ack(0,2)。匹配规则 1。结果：2+1=3。回溯：这个 3 就是第一步中 Ack(1,1) 的结果。6.第六步（回到第一步）：刚才算出 Ack(1,1)=3。代回第一步的公式：Ack(0,3)。匹配规则 1。结果：3+1=4。
    
    // 其实这里的递归是系统帮我们递归，我们可以使用栈自己来实现递归

    // 使用栈自己实现递归
    std::cout << myAckermann(2,1) << std::endl;

}

void testListStack()
{
    ListStack ls;
    for (size_t i = 0; i < 5; i++)
    {
        ls.push(i * 2 + 1);
    }

    std::cout << ls.size() << std::endl;

    while (!ls.empty())
    {
        std::cout << ls.top() << std::endl;
        ls.pop();
    }

    // ls.clear();
}

void testSequenceStack()
{
    // 直接使用声明就是从栈中获取内存空间，受栈自动内存管理
    SequenceStack ss;
    for (size_t i = 0; i < 10; i++)
    { // size_t是无符号整数，int是有符号整数
        ss.push(i * 2 + 1);
    }

    // for循环的条件ss.size()居然每一次都会被重新计算
    // 经典for循环会改变栈的size,所以不能使用经典for循环
    // for(size_t i = 0; i<ss.size(); i++) {
    //     std::cout << ss.top() << std::endl;
    //     ss.pop();
    // }

    while (!ss.empty())
    {
        std::cout << ss.top() << std::endl;
        ss.pop();
    }

    ss.clear();

    std::cout << "栈的大小：" << ss.size() << std::endl;
}


// ------------ Ackermann算法 ------------ 
// 用来折磨编译器的算法，测试编译器的递归优化能力
// 没有什么实际意义，特点就是空间增长速度极其快，如果编译器堆递归的优化能力过弱，会直接内存溢出报错
// 模拟该函数
int ackermann(int m, int n) {
    if(m == 0) return n+1;
    else if(m>0 && n==0) return ackermann(m-1,1);
    else if(m>0 && n>0) return ackermann(m-1,ackermann(m,n-1));
    else return INT32_MIN; // 异常情况返回极小值
}

int myAckermann(int m, int n) {
    // 我们自己定义的栈忘记泛型功能了，但是我们不想要回去再重新写了，所以就借用现成的stack
    std::stack<MNStatus> stack;
    stack.push(MNStatus(m,n));

    // 用栈模拟系统递归的核心思想是手动保存现场
    while(!stack.empty()) { 
        std::cout << "???" << std::endl;
        MNStatus& curTask = stack.top(); // 得是引用才能修改，不然就是拷贝了

        if(curTask.m == 0) { // m==0的时候一定没有子任务
            int res = curTask.n+1;
            stack.pop();

            if(stack.empty()) { // 当前就是最后的任务了，计算出的结果就是最终结果
                return res;
            }

            stack.top().res = res;
            stack.top().is_Returning = true;
        } else if(curTask.is_Returning) { // 当前任务的子任务有了结果，那么就需要调整参数,变成新任务，重新执行
            curTask.n = curTask.res;
            curTask.m = curTask.m -1;
            curTask.is_Returning = false;
            curTask.res = -1;
        } else if(curTask.m>0 && curTask.n==0) {
            // 如果用递归思想那么就行进入下一层
            // 如果不用递归思想，就是调整参数重新算
            // 所以这里就是调整参数，重新算
            curTask.m = curTask.m-1;
            curTask.n = 1;
        } else if (curTask.m>0 && curTask.n>0) {
            // 先执行子任务，拿到新参数，再执行本次任务
            stack.push({curTask.m,curTask.n-1});
        } 
    }

    return INT32_MIN; // 理论上不会执行到这里，应该再m==0的某一次返回最终值
}

