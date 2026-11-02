#include<iostream>
#include<vector>

int main() {
    std::cout << "输入序列长度n:";
    int n;
    std::cin >> n;

    std::cout << "请严格有序的输入n个整数，构成一个长度为n的整数序列：" << std::endl;
    
    std::vector<int> numbers;
    for(int i=0; i<n; i++) {
        int num;
        std::cin >> num;
        numbers.push_back(num);
    }

    // 判断是升序还是降序; 1代表升序，2代表降序
    int orderWay = numbers[0] > numbers[numbers.size() -1] ? 2 : 1;


    std::cout << "输入k:";
    int k;
    std::cin >> k;
    int theNumber;

    if(orderWay == 1) {
        int count = 1;
        int min = numbers[0];
        for (size_t i = 1; i < numbers.size(); i++) {
            if(numbers[i] > min) {
                count++;
                min = numbers[i];

                if(count == k) {
                    std::cout << "第"<< k << "小的数是" << min;
                    break;
                }
            }
        }
    } else if (orderWay == 2) {
        int count = 1;
        int size = numbers.size();
        int min = numbers[size-1];
        for (size_t i = size-2; i >= 0; i--) {
            if(numbers[i] > min) {
                count++;
                min = numbers[i];

                if(count == k) {
                    std::cout << "第"<< k << "小的数是" << min;
                    break;
                }
            }
        }
    }
}