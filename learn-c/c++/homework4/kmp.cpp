#include<iostream>
#include<vector>
#include<string>

std::vector<int> buildNext(std::string pattern);
std::vector<int> findMatches(std::string pattern,std::string src);

// 知识点
// 1. 如果在函数里面创建一个普通数组，然后返回该数组，那么该数组指针指向的栈内存会被销毁同时该指针会变成悬空指针
// 2. 如果在函数里创建一个std::vector对象，然后返回该对象，这是正确且安全的操作，因为std::vector的内容存放在堆，并且它自动管理堆内存，所以返回的对象（类似引用变量）其实是值传递

int main() {
    std::string src; // c++的字符串是可变字符串
    std::string pattern;
    std::cout << "请输入文本字符串(不带空格)：";
    std::cin >> src;
    std::cout << "请输入模式串(不带空格)：";
    std::cin >> pattern; 


    std::vector<int> matches = findMatches(pattern,src);

    int len = pattern.length();
    for(int i=matches.size()-1; i >= 0; i--) {
        std::cout << matches[i] << " ";
        src.erase(matches[i],len);
    }
    std::cout << std::endl;

    std::cout << "处理后的文本字符串：" <<src << std::endl;
}

std::vector<int> buildNext(std::string pattern) {
    std::vector<int> next;
    // vector数组支持索引访问，但是不会进行边界检查可能会数组越界
    next.push_back(0);
    next.push_back(0);
    for(int i=1; i<pattern.length(); i++) { // 每个位置对应最长相同前后缀
        int j = next.at(i);
        if(pattern[j] == pattern[i]) {
            next.push_back(next.at(i)+1);
        } else {
            next.push_back(0);
        }
    }

    return next;
}

std::vector<int> findMatches(std::string pattern,std::string src) {
    std::vector<int> next = buildNext(pattern);
    std::vector<int> matches;
    int len = pattern.length();
    int j = 0;
    int i = 0;
    while(i < src.length()) { // 不回退，遍历src
        while(src[i] == pattern[j]) {
            i++;
            j++;
            if(j == len) {
                matches.push_back(i-len);
                break;
            }
        }

        if(j == 0) i++;
        else if(j > 0) {
             j = next[j];
        }
    }

    return matches;
}