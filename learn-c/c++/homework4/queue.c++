#include<iostream>
#include<queue>
#include<vector>

int resort(int arr[],int n);

int main() {
    std::cout << "请输入车厢的节数：" ;
    int n;
    std::cin >> n ;
    
    std::cout << "请依次输入车厢序号并用空格隔开:" << std::endl;
    int arr[n];
    for(int i=0; i<n; i++) {
        std::cin >> arr[i];
    }

    int k = resort(arr,n);
    if(k == 0) {
        std::cout << "不需要缓冲轨道。" << std::endl;
    } else {
        std::cout << "需要" << k << "条轨缓冲道才能完成重排。" << std::endl;
    }
    
}

/**
 * 模拟火车重排列过程，返回需要的轨道条数
 */
int resort(int arr[],int n) {
    std::vector<std::queue<int>*> tracks;
    int index = 0;

    for(int outNum=1; outNum <= n; outNum++) {
        if(arr[index] == outNum) {
            // std::cout << "??????2" << std::endl;
            index++;
        } else { // 当前值不是要输出的值
            // std::cout << "??????3" << std::endl;
            // 查看每个缓冲队列的首元素，看有没有
            bool outputted = false;
            if(!tracks.empty()) {
                for(std::queue<int>* track : tracks) {
                    if(track->front() == outNum) {
                        track->pop();
                        outputted = true;
                        break;
                    }
                }
            }

            // 继续遍历arr,找到目标车厢
            if(!outputted) {
                 while(index < n && arr[index] != outNum) {
                    // 遍历所有缓冲轨道，看能不能直接将当前车厢放到队尾
                    bool handled = false;
                    for(std::queue<int>* track : tracks) {
                        if(track->empty() || track->back() < arr[index]) {
                            track->push(arr[index]);
                            handled = true;
                            break;
                        }
                    }

                    if(!handled) {
                        std::queue<int> * track = new std::queue<int>();
                        track->push(arr[index]);
                        tracks.push_back(track);
                    }

                    index++;
                }
            }
        } 
    }

    int k = tracks.size();

    for(std::queue<int>* track : tracks) {
        delete track;
    }

    return k;
}