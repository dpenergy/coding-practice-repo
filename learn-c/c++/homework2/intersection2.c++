#include<iostream>
#include<string>
#include<vector>

struct Node {
  int value;
  Node * next;  
};

Node * toList(std::string row);
void printList(Node * head);
Node * concatList(Node * head1,Node * head2);
void freeList(Node * head);

int main() {
    std::cout << "请严格输入两个递增的整数序列,如1，2，3，4，5，6，7" << std::endl;
    std::cout << "请输入第一个序列：";
    std::string row1;
    std::cin >> row1;
    // std::cout << row1;
    std::cout << "请输入第二个序列：";
    std::string row2;
    std::cin >> row2;

    Node * head1 = toList(row1);
    Node * head2 = toList(row2);
    
    // printList(head1);
    // printList(head2);

    Node * resHead = concatList(head1,head2);
    printList(resHead);

    freeList(head1);
    freeList(head2);
    freeList(resHead);
}

Node * toList(std::string row) { // 1,2,3,4
    std::vector<int> places;
    for(int i = 0; i<row.size();i++) {
        if(row[i] == ',') {
            places.push_back(i);
        }
    }

    // 特殊情况，只有一个数
    if(places.size() == 0) {
        Node * node = new Node();
        node->value = std::stoi(row);
        return node;
    }

    // 头
    Node * head = new Node();
    Node * cur = head;
    head->value = std::stoi(row.substr(0,places[0]));

    std::vector<int> values;
    for(int i=1; i < places.size(); i++) {
        Node * newNode = new Node;
        newNode->value = std::stoi(row.substr(places[i-1]+1,places[i] - places[i-1]-1));
        cur->next = newNode;
        cur = newNode;
    }

    // 尾巴
    Node * tail = new Node();
    tail->value = std::stoi(row.substr(places[places.size()-1]+1,row.size() - places[places.size()-1]));

    cur->next = tail;

    return head;
}

void printList(Node * head) {
    while(head != nullptr) {
        Node * temp = head;
        head = head->next;
        std::cout << temp->value << " "; 
    }
    std::cout << std::endl;
}

Node * concatList(Node * head1, Node * head2) {
    Node * p1 = head1;
    Node * p2 = head2;

    // c++的零开销原则，决定不会默认初始化
    // 局部变量如果不初始化会有随机值,而不是默认值
    Node * newHead = nullptr;
    Node * cur= nullptr;

    while(p1 != nullptr && p2 != nullptr) {
        if(p1->value < p2->value) {
            p1 = p1->next;
        } else if (p1->value > p2->value) {
            p2 = p2->next;
        } else {
            Node * newNode = new Node();
            newNode->value = p1->value;

            if(newHead == nullptr) {
                newHead = newNode;
                cur = newNode;
            } else {
                cur->next = newNode;
                cur = newNode;
            }

            p1 = p1->next;
            p2 = p2->next;
        }
    }

    return newHead;
}

void freeList(Node * head) {
    while(head != nullptr) {
        Node * temp = head;
        head = head->next;
        delete temp;
    }
}

