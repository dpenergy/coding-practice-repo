#include<iostream>
#include<stack> // 提供现成的栈结构让我们使用
#include<string>

// 用逆波兰表达式处理表达式计算，如1+2-3*(7+8)
// 需要考虑多为数的运算，比如：23-11+7*(34-90)
// 使用正则表达式对字符串进行处理

std::string toEndPreffix(std::string expression);
double calculateRes(std::string resString);

int main() {
    std::cout << "严格按照要求输入一个计算式，不带空格，只能包含+-*/以及()等运算符，如：11+2-23*(7+8)" << std::endl;
    std::string expression;
    std::cout << "请输入：";
    std::cin >> expression;

    // 1. 转换成后缀表达式（c++中的std::string是可变字符串）
    std::string resString = toEndPreffix(expression);

    std::cout << resString << std::endl;

    double res = calculateRes(resString);
    
    std::cout << res;
}


std::string toEndPreffix(std::string expression) {
    // 11+2-23*(17+8)
    std::stack<char> stack;
    std::string res = "";

    for(size_t i=0;i<expression.size();) { // i不是简单的++就行，所以这里就不用写i++了
        if(std::isdigit(expression[i])) {
            // 连续读取数字
            while(i < expression.size() && std::isdigit(expression[i])) {
                res += expression[i++];
            }
            res += " "; // 用空格分隔数字
        } else if(expression[i] == '+' || expression[i] == '-') {
            if(!stack.empty()) {
                res = res+ stack.top() + " ";
                stack.pop();
            }
            stack.push(expression[i++]);
        } else if(expression[i] == '*' || expression[i] == '/') {
            if(!stack.empty()) {
                if(stack.top() == '*' || stack.top() == '/') {
                    res = res+ stack.top() + " ";
                    stack.pop();
                } 
            }
            stack.push(expression[i++]);
        } else if(expression[i] == '(') {
            // 遇到左括号直接入栈，直到遇到右括号(遇到数字还是直接输出)
            while(i < expression.size() && expression[i] != ')') {
                if(std::isdigit(expression[i])) {
                    // 连续读取数字
                    while(i < expression.size() && std::isdigit(expression[i])) {
                        res += expression[i++];
                    }
                    res += " "; // 用空格分隔数字
                } else {
                    stack.push(expression[i++]); // 压入运算符
                }
            }

            while(stack.top() != '(') { // 栈中不存在数字，数字在转换为后缀表达式的过程中都是直接输出的
                res = res + stack.top() + " ";
                stack.pop();
            }

            stack.pop();
            i++; // 跳过')'
        } 
    }

    while(!stack.empty()) {
        // res += stack.top() + " ";会出问题， 这里的top()是字符可以变为整数类型，" "是字面量常量变成指针，结果变成了指针运算，所以得不到想要的结果
        res =res + stack.top() + " "; // 从左像右运算，确保是字符串拼接
        stack.pop();
    }

    return res;
}

double calculateRes(std::string resString) {
    // resString示例：
    // 3 7 - 1 22 - 10 * +
    std::stack<double> stack; // 接下来入栈的都是数字
    for(size_t i = 0; i < resString.size();) {
        if(std::isdigit(resString[i])) { // 连续读取
            std::string number = "";
            while(i < resString.size() && std::isdigit(resString[i])) {
                number = number + resString[i++];
            }

            stack.push(std::stoi(number));
        } else if(resString[i] == ' ') {
            i++;
        } else {
            double num2 = stack.top();
            stack.pop();
            // std::cout << "num1:" << num1 << std::endl;
            double num1 = stack.top();
            stack.pop();
            // std::cout << "num2:" << num2 << std::endl;
           switch (resString[i++]) {
            case '+':
                stack.push(num1 + num2);
                break;
            case '-':
                stack.push(num1 - num2);
                break;
            case '*':
                stack.push(num1 * num2);
                break;
            case '/':
                // std::cout << "num1:" << num1 << std::endl;
                // std::cout << "num2:" << num2 << std::endl;
                stack.push(num1 * 1.0 / num2);
                break;
           default:
                std::cout << "出现无法识别的运算符！！！" << std::endl;
                break;
           }
        }
    }

    return stack.top();
}
