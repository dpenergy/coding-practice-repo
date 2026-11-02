#include <iostream>
#include <string>
#include <vector>
#include <algorithm> // 引入std::sort
#include <cstdlib>

struct Node
{
	// 因为这些系数需要进行加减所以使用int类型
	// 常数项的指数为符号：#
	int coef;  // 系数coefficient
	int way;   // 符号 1：+ ；2：-
	int index; // 指数,要依靠这个来确定排序，所以还是得用int类型来存储，不适合用字符串
	Node *next;
};

std::vector<std::string> handleRow(std::string row);
Node * handleTerms(std::vector<std::string> terms);
Node * concatList(Node * head1,Node * head2);
Node * concatSame(Node * p1, Node * p2);
void freeList(Node * head);
void printRes(Node * resHead);

int main()
{
	std::cout << "请输入一元多项式如：1+x+3x^2-4x^5+x^2+x^3+x^7" << std::endl;
	std::string row1, row2;
	std::cout << "P(x)=";
	std::getline(std::cin, row1);
	std::cout << "Y(x)=";
	std::getline(std::cin, row2);

	// 处理一元多项式
	if (row1[0] != '+' && row1[0] != '-')
	{
		row1 = "+" + row1;
	}
	if (row2[0] != '+' && row2[0] != '-')
	{
		row2 = "+" + row2;
	}

	// 检查结果
	std::cout << "----------------" << std::endl;
	std::cout << "P(x)=" << row1 << std::endl;
	std::cout << "Y(x)=" << row2 << std::endl;

	// 分割提取单项式
	//   按照符号记录切分点
	//   使用符号位置来切分字符串，得到每一个单项式子
	Node *head1 = handleTerms(handleRow(row1));
	Node *head2 = handleTerms(handleRow(row2));

	Node *resHead = concatList(head1,head2);

	printRes(resHead);

    freeList(resHead);
}

/**
 * 输入一行一元多项式，返回一个vector字符串数组，每个元素都是单项式
 */
// 正常工作✔

std::vector<std::string> handleRow(std::string row)
{
	std::vector<size_t> places;

	for (size_t i = 0; i < row.size(); i++)
	{
		if (row[i] == '+' || row[i] == '-')
		{
			places.push_back(i);
		}
	}

	std::vector<std::string> terms;
	int size = places.size();
	for (int i = 0; i < size; i++)
	{
		int start = places[i];
		int end = i + 1 < size ? places[i + 1] : row.size();
		terms.push_back(row.substr(start, end - start - 1));
	}

	return terms;
}


// 我们就在vscode里面写代码就行了，虽然没有安装mingw的c++开发者工具包，但是在vscode里面写好的c++文件我们拿到devc++里面去运行其实也是一样的，
// 后面我们应该在U盘里面把开发环境准备好，这样机房上课的时候就可以直接从我们的U盘里面去把开发环境装好


/**
 * 处理单项式，并按照指数拼接成一条链表，返回头节点
 */
Node * handleTerms(std::vector<std::string> terms)
{
	// c++里面分为栈空间和堆空间，栈空间自动局部，堆空间手动

	std::vector<Node*> nodes; // 这样直接定义的变量是局部变量，作用域离开就会销毁
	// java中的基础类型都存储在栈空间里面用完就释放掉，然后引用变量本身存放在堆空间引用变量所指向的值存放在堆空间，java的虚拟机的GC机制实现了自动维护堆空间，所以平时根本没有意识到对空间内存
	for(std::string term : terms) {
		Node * node = new Node();
		// 1. 提取符号(预处理使得每一个单项式前面都有符号)
		node->way = term.front() == '+' ? 1 : 2;


		// 2. 提取系数  3. 提取指数 可能是一位也可能是多为的系数
		std::vector<size_t> places;
		for(int i = 0; i < term.size(); i++) {
			if(term[i] == 'x' || term[i] == '^') {
				places.push_back(i);
			}
		}

		// 现在places可能有三种情况size=0(常数项)，size=1(一次项)，size=2(高次项)
		if(places.size() == 0) {
			std::string coef = term.substr(1,term.size()-1);
			node->coef = std::stoi(coef);
			node->index = 0;
		} else if (places.size() == 1) {
			std::string coef = term.substr(1,places[0]-1);
			node->coef = std::stoi(coef);
			node->index = 1;
		} else if (places.size() ==2) {
			std::string coef = term.substr(1,places[0]-1);
			node->coef = std::stoi(coef);
			node->index = std::stoi(term.substr(places[1]+1,term.size() - places[1]-1));
		}

		nodes.push_back(node);
	} 

	// 将单项式按照指数的级数从小到大确保有序，然后连成一条链表，返回
	std::sort(nodes.begin(),nodes.end(),
	[](const Node * a, const Node * b) {
        return a->index < b->index; // 如果a小于b那么a在b的前面，如果a大于b那么a在b的后面
    }
	);

	// 串成一个链表
	for(size_t i = 1; i < nodes.size(); i++) {
		nodes[i-1]->next = nodes[i];
	}

	return nodes[0]; // 返回头节点
}


Node * concatList(Node *head1,Node *head2) {
	// head1和head2都是按照指数有序的排序的，所以应该可以单次遍历合并
	Node * p1 = head1;
	Node * p2 = head2;

	Node * resHead;
	Node * cur;
	// 有点像归并排序
	while(p1 != nullptr && p2 != nullptr) {
		if(resHead == nullptr) { // 确定头节点
			if(p1->index < p2->index) {
				resHead = p1;
				cur = p1;
				p1 = p1->next;
			} else if(p1->index == p2->index) {
				// 同次项，判断符号，进行合并,同时释放内存
				Node * temp = concatSame(p1,p2);
				if(temp != nullptr) {
					resHead = temp;
					cur = temp;
				}
                Node * temp1 = p1;
                Node * temp2 = p2;
				p1 = p1->next;
				p2 = p2->next;

                delete p1;
                delete p2;
			} else {
				resHead = p2;
				cur = p2;
				p2 = p2->next;
			}
			continue;
		}

		// 正常处理
		if(p1->index < p2->index) {
			cur->next = p1;
			cur = p1;
			p1 = p1->next;
		} else if(p1->index == p2->index) {
			// 同次项，判断符号，进行合并
			Node * temp = concatSame(p1,p2);
			if(temp != nullptr) {
				cur->next = temp;
				cur = temp;
			} 
            Node * temp1 = p1;
            Node * temp2 = p2;
			p1 = p1->next;
			p2 = p2->next;

            // temp节点是新分配的堆空间，代替了原来的两个堆空间，所以要释放掉
            delete temp1;
            delete temp2;
		} else {
			cur->next = p2;
			cur = p2;
			p2 = p2->next;
		}
	}

	// 将剩余的链条拼接上去
	while(p1 != nullptr) {
		cur->next = p1;
		cur = p1;
		p1 = p1->next;
	}

	while(p2 != nullptr) {
		cur->next = p2;
		cur = p2;
		p2 = p2->next;
	}

	return resHead;
}

Node * concatSame(Node * p1, Node * p2) {
	if(p1 == nullptr || p2==nullptr || p1->index != p2->index ) {
		return nullptr;
	}

	// 如果使用带符号的系数，那么再最后的打印过程中也需要去处理符号，所以并不会让整个过程的代码编写变得简洁，所以这里就进行判断处理就好了

	
	int coef1 = p1->coef;
	coef1 = p1->way == 1 ? coef1 : -1 * coef1;
	int coef2 = p2->coef;
	coef2 = p2->way == 1 ? coef2 : -1 * coef2;
	int coef = coef1+coef2;
	if(coef == 0) return nullptr;
	
	Node * temp = new Node();
	temp->way = coef > 0 ? 1 : 2;
	temp->coef = coef;
	temp->index = p1->index;

	return temp;
}

// 打印最终结果
void printRes(Node * resHead) {
	Node * p = resHead;
	while(p != nullptr) {
		if(p->way == 1) {
			std::cout << "+";
		} else {
			std::cout << "-";
		}

		std::cout << p->coef;
		if(p->index > 0) std::cout << "x";
		if(p->index > 1 ) std::cout << "^" << p->index;

		p = p->next;
	}
}

void freeList(Node * head) {
    while(head!=nullptr) {
        Node * temp = head;
        head = head->next;
        delete temp;
    }
}



