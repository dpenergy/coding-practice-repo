#include <iostream>

void method(int arr[], int n, int m);

int main()
{
    // 约瑟夫环问题
    int n, m;
    std::cout << "请输入人数n:";
    std::cin >> n;
    std::cout << "请输入m:";
    std::cin >> m;

    // 构建数组
    int arr[n];
    for (int i = 0; i < n; i++)
    {
        arr[i] = i + 1;
    }

    method(arr,n,m);

    for (int i = 0; i < n; i++)
    {
        std::cout << arr[i] << " ";
    }
    std::cout << std::endl;
}

void method(int arr[], int n, int m)
{
    int index = 0; // 记录真实位置
    int count = 0; // 计数,index指向的人和当前计数应该保持一致
    int newArr[n]; // 存放选出的人

    for (int i = 0; i < n; i++) 
    { // 每次内循环抽出一个人，总共n个人
        while (count < m)
        {
            if(arr[index] != -1) {
                count++;
                if(count == m) break; // 这里index就不用跟了，因为index当前位置已经是第m个人了
            }

            index++;
            index = index == n ? 0 : index;
        }

        newArr[i] = arr[index];
        arr[index] = -1;
        count = 0;
        index++;
        index = index == n ? 0 : index;
    }

    // 将newArr返回arr
    for (int i = 0; i < n; i++)
    {
        arr[i] = newArr[i];
    }
}
