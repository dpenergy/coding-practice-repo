#include <iostream>
#include <string>
#include <vector>
#include <algorithm>
#include <cstdlib>

struct Node
{
	int coef;
	int way;   // 1: +, 2: -
	int index;
	Node *next;
};

std::vector<std::string> handleRow(std::string row);
Node * handleTerms(std::vector<std::string> terms);
Node * concatList(Node * head1, Node * head2);
Node * concatSame(Node * p1, Node * p2);
void printRes(Node * resHead);
void freeList(Node * head);

int main()
{
	std::cout << "请输入一元多项式如：1+x+3x^2-4x^5+x^2+x^3+x^7" << std::endl;
	std::string row1, row2;
	std::cout << "P(x)=";
	std::getline(std::cin, row1);
	std::cout << "Y(x)=";
	std::getline(std::cin, row2);

	if (row1.empty() || row2.empty())
	{
		std::cout << "输入不能为空" << std::endl;
		return 0;
	}

	if (row1[0] != '+' && row1[0] != '-') row1 = "+" + row1;
	if (row2[0] != '+' && row2[0] != '-') row2 = "+" + row2;

	std::cout << "----------------" << std::endl;
	std::cout << "P(x)=" << row1 << std::endl;
	std::cout << "Y(x)=" << row2 << std::endl;

	Node *head1 = handleTerms(handleRow(row1));
	Node *head2 = handleTerms(handleRow(row2));

	Node *resHead = concatList(head1, head2);

	std::cout << "P(x)+Y(x)=";
	if (resHead == nullptr) std::cout << "0";
	else printRes(resHead);
	std::cout << std::endl;

	if (resHead != head1) freeList(resHead);
	freeList(head1);
	freeList(head2);
	return 0;
}

// 按值返回，拷贝或者移动
std::vector<std::string> handleRow(std::string row)
{
	std::vector<size_t> places;
	for (size_t i = 0; i < row.size(); i++)
	{
		if (row[i] == '+' || row[i] == '-')
			places.push_back(i);
	}

	std::vector<std::string> terms;
	int size = places.size();
	for (int i = 0; i < size; i++)
	{
		int start = places[i];
		int end = i + 1 < size ? places[i + 1] : row.size();
		terms.push_back(row.substr(start, end - start));
	}
	return terms;
}

Node * handleTerms(std::vector<std::string> terms)
{
	std::vector<Node*> nodes;
	for (std::string term : terms)
	{
		Node *node = new Node();
		node->way = term.front() == '+' ? 1 : 2;
		node->next = nullptr;

		std::vector<size_t> places;
		for (size_t i = 0; i < term.size(); i++)
			if (term[i] == 'x' || term[i] == '^')
				places.push_back(i);

		if (places.size() == 0)
		{
			node->coef = std::stoi(term.substr(1, term.size() - 1));
			node->index = 0;
		}
		else if (places.size() == 1)
		{
			// 系数可能省略，如 "+x"
			std::string coefStr = term.substr(1, places[0] - 1);
			node->coef = coefStr.empty() ? 1 : std::stoi(coefStr);
			node->index = 1;
		}
		else // == 2
		{
			std::string coefStr = term.substr(1, places[0] - 1);
			node->coef = coefStr.empty() ? 1 : std::stoi(coefStr);
			node->index = std::stoi(term.substr(places[1] + 1, term.size() - places[1] - 1));
		}
		nodes.push_back(node);
	}

	std::sort(nodes.begin(), nodes.end(),
		[](Node* a, Node* b) { return a->index < b->index; });

	if (nodes.empty()) return nullptr;

	for (size_t i = 1; i < nodes.size(); i++)
		nodes[i - 1]->next = nodes[i];

	return nodes[0];
}

Node * concatList(Node *head1, Node *head2)
{
	Node * p1 = head1;
	Node * p2 = head2;

	Node * resHead = nullptr;
	Node * cur = nullptr;

	while (p1 != nullptr && p2 != nullptr)
	{
		if (p1->index < p2->index)
		{
			if (resHead == nullptr) { resHead = p1; cur = p1; }
			else { cur->next = p1; cur = p1; }
			p1 = p1->next;
		}
		else if (p1->index > p2->index)
		{
			if (resHead == nullptr) { resHead = p2; cur = p2; }
			else { cur->next = p2; cur = p2; }
			p2 = p2->next;
		}
		else
		{
			Node * temp = concatSame(p1, p2);
			if (temp != nullptr)
			{
				if (resHead == nullptr) { resHead = temp; cur = temp; }
				else { cur->next = temp; cur = temp; }
			}
			// 无论是否生成新节点，都要推进两个指针
			p1 = p1->next;
			p2 = p2->next;
		}
	}

	while (p1 != nullptr)
	{
		if (resHead == nullptr) { resHead = p1; cur = p1; }
		else { cur->next = p1; cur = p1; }
		p1 = p1->next;
	}
	while (p2 != nullptr)
	{
		if (resHead == nullptr) { resHead = p2; cur = p2; }
		else { cur->next = p2; cur = p2; }
		p2 = p2->next;
	}

	if (cur != nullptr) cur->next = nullptr;
	return resHead;
}

Node * concatSame(Node * p1, Node * p2)
{
	if (p1 == nullptr || p2 == nullptr || p1->index != p2->index)
		return nullptr;

	int coef1 = p1->way == 1 ? p1->coef : -p1->coef;
	int coef2 = p2->way == 1 ? p2->coef : -p2->coef;
	int coef = coef1 + coef2;
	if (coef == 0) return nullptr;

	Node * temp = new Node();
	temp->way = coef > 0 ? 1 : 2;
	temp->coef = std::abs(coef);
	temp->index = p1->index;
	temp->next = nullptr;
	return temp;
}

void printRes(Node * resHead)
{
	Node * p = resHead;
	while (p != nullptr)
	{
		std::cout << (p->way == 1 ? "+" : "-");
		if (!(p->coef == 1 && p->index > 0))  // 系数 1 的非常数项省略
			std::cout << p->coef;
		if (p->index > 0) std::cout << "x";
		if (p->index > 1) std::cout << "^" << p->index;
		p = p->next;
	}
}

void freeList(Node * head)
{
	while (head != nullptr)
	{
		Node * nxt = head->next;
		delete head;
		head = nxt;
	}
}