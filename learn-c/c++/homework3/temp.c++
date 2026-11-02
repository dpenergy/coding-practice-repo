#include <iostream>
#include <stack>

using namespace std;

// 定义栈中的元素结构
struct Task {
    int m;
    int n;
    int result; // 用于存储计算结果，初始为 -1 表示未计算
    bool is_returning; // 标记是否是子任务计算完返回后的状态

    Task(int m_val, int n_val) : m(m_val), n(n_val), result(-1), is_returning(false) {}
};

int ackermann_stack(int m, int n) {
    stack<Task> s;
    // 将初始任务压入栈
    s.push(Task(m, n));

    while (!s.empty()) {
        // 获取栈顶元素（引用，以便修改）
        Task& current = s.top();

        // 情况 A: 这是一个刚刚被弹出的子任务返回了结果，或者是初始任务
        // 如果 result != -1，说明它是回来汇报工作的，或者已经算完了
        // 但在这个逻辑里，我们主要看 m 和 n 的状态来决定下一步
        
        // 1. 基准情况 m == 0
        if (current.m == 0) {
            int res = current.n + 1;
            s.pop(); // 当前任务完成，弹出
            
            // 如果栈不为空，说明当前任务是子任务，结果要传给新的栈顶
            if (!s.empty()) {
                s.top().result = res; 
                s.top().is_returning = true; // 标记栈顶任务：你的子任务有结果了
            } else {
                return res; // 栈空了，说明这就是最终答案
            }
        }
        // 2. 这是一个“回归”的任务（子任务算完了，result 里有值）
        else if (current.is_returning) {
            // 此时 current.result 存有 Ack(m, n-1) 的值
            
            // 根据规则3: Ack(m, n) -> Ack(m-1, result)
            // 我们需要构造一个新的任务 Ack(m-1, current.result)
            // 注意：当前任务 current 的使命结束了，可以弹出了，
            // 或者我们可以直接修改 current 为 m-1, result 并重置状态。
            // 为了逻辑清晰，我们修改当前栈顶为新的任务状态：
            
            current.m = current.m - 1;
            current.n = current.result;
            current.result = -1; // 重置结果
            current.is_returning = false; // 重置状态，准备开始新一轮计算
            
            // 此时循环继续，会重新判断新的 m, n
        }
        // 3. 普通递归情况 (m > 0 且 n == 0)，且不是回归状态
        else if (current.n == 0) {
            // 规则2: Ack(m, 0) -> Ack(m-1, 1)
            // 直接修改当前栈顶即可，不需要压新栈
            current.m = current.m - 1;
            current.n = 1;
        }
        else {
            // 规则3: Ack(m, n) -> Ack(m-1, Ack(m, n-1))
            // 必须先算 Ack(m, n-1)
            
            // 步骤 1: 修改当前任务状态，让它准备好接收子任务的结果
            // 其实不需要改当前任务，只需要把子任务压进去。
            // 但是为了让当前任务知道“我在等结果”，我们可以保持不动，
            // 或者像上面那样利用 is_returning 机制。
            
            // 这里采用策略：保持当前任务在栈顶（作为父任务），
            // 将子任务 Ack(m, n-1) 压入栈顶。
            
            // 为了防止死循环或逻辑混乱，我们需要确保父任务处于“等待”状态。
            // 在这个简单的 struct 设计中，只要子任务在栈顶，父任务自然就在下面等着。
            // 当子任务 pop 后，父任务再次成为 top，我们需要一种机制告诉父任务“用刚才的结果”。
            // 上面的 is_returning 逻辑就是为了处理这一步。
            
            // 所以，这里只需压入子任务：
            s.push(Task(current.m, current.n - 1));
        }
    }
    return -1; // 理论上不会到这里
}

int main() {
    cout << "Ack(1, 2) using Stack: " << ackermann_stack(2, 1) << endl;
    // cout << "Ack(2, 2) using Stack: " << ackermann_stack(2, 2) << endl;
    // cout << "Ack(3, 4) using Stack: " << ackermann_stack(3, 4) << endl; // 这个会算很久
    return 0;
}