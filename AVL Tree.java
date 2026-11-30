
#include <iostream>
#include <algorithm>
using namespace std;

// Structure of a node
struct Node {
    int data;
    Node* left;
    Node* right;
    int height;
};

// Get height of a node
int height(Node* n) {
    if (n == NULL)
        return 0;

    return n->height;
}

// Create a new node
Node* createNode(int value) {
    Node* node = new Node();

    node->data = value;
    node->left = NULL;
    node->right = NULL;
    node->height = 1;

    return node;
}

// Calculate balance factor
int getBalance(Node* n) {
    if (n == NULL)
        return 0;

    return height(n->left) - height(n->right);
}

// Right rotation (LL case)
Node* rightRotate(Node* y) {
    Node* x = y->left;
    Node* T2 = x->right;

    x->right = y;
    y->left = T2;

    y->height = 1 + max(height(y->left),
                        height(y->right));

    x->height = 1 + max(height(x->left),
                        height(x->right));

    return x;
}

// Left rotation (RR case)
Node* leftRotate(Node* x) {
    Node* y = x->right;
    Node* T2 = y->left;

    y->left = x;
    x->right = T2;

    x->height = 1 + max(height(x->left),
                        height(x->right));

    y->height = 1 + max(height(y->left),
                        height(y->right));

    return y;
}

// AVL insertion function
Node* insert(Node* node, int value) {

    // Normal BST insertion
    if (node == NULL)
        return createNode(value);

    if (value < node->data)
        node->left = insert(node->left, value);

    else if (value > node->data)
        node->right = insert(node->right, value);

    else
        return node;

    // Update height
    node->height = 1 + max(height(node->left),
                           height(node->right));

    // Get balance factor
    int balance = getBalance(node);

    // LL Case
    if (balance > 1 &&
        value < node->left->data)
        return rightRotate(node);

    // RR Case
    if (balance < -1 &&
        value > node->right->data)
        return leftRotate(node);

    // LR Case
    if (balance > 1 &&
        value > node->left->data) {

        node->left = leftRotate(node->left);
        return rightRotate(node);
    }

    // RL Case
    if (balance < -1 &&
        value < node->right->data) {

        node->right = rightRotate(node->right);
        return leftRotate(node);
    }

    return node;
}

// Display tree (inorder traversal)
void inorder(Node* root) {
    if (root != NULL) {
        inorder(root->left);
        cout << root->data << " ";
        inorder(root->right);
    }
}

// Display tree structure
void displayTree(Node* root, int space = 0) {

    if (root == NULL)
        return;

    space += 5;

    displayTree(root->right, space);

    cout << endl;

    for (int i = 5; i < space; i++)
        cout << " ";

    cout << root->data << endl;

    displayTree(root->left, space);
}

// Main function
int main() {

    Node* root = NULL;

    int elements[] = {
        40, 30, 50, 20, 60,
        35, 45, 46, 41, 70
    };

    int n = 10;

    // Insert initial elements
    for (int i = 0; i < n; i++) {
        root = insert(root, elements[i]);
    }

    cout << "AVL Tree before inserting 44:\n";
    displayTree(root);

    // Insert new element
    root = insert(root, 44);

    cout << "\nAVL Tree after inserting 44:\n";
    displayTree(root);

    cout << "\nInorder traversal:\n";
    inorder(root);

    cout << endl;

    return 0;
}

Constructing the AVL Tree
First, insert the original elements:

40, 30, 50, 20, 60, 35, 45, 46, 41, 70.

The resulting tree before inserting 44 is:

             40
           /    \
         30      50
        /  \    /  \
       20  35  45   60
                / \   \
               41 46   70

Insert the new element 44
We use Binary Search Tree insertion rules.

Compare 44 with the existing nodes:
1. 44 > 40: Move right.
2. 44 < 50: Move left.
3. 44 < 45: Move left.
4. 44 > 41: Move right.
Therefore, 44 becomes the right child of 41.

The tree becomes:
                  40
           /    \
         30      50
        /  \    /  \
       20  35  45   60
                / \   \
               41 46   70
                 \
                  44          

   Check for imbalance
The balance factor is calculated using:
\[
BF = Height(Left)-Height(Right)
\]
An AVL tree must satisfy:
\[
-1 \leq BF \leq 1
\]
At node 40:
- Left subtree height = 2
- Right subtree height = 4
Therefore:
\[
BF(40)=2-4=-2
\]
Since -2 is outside the acceptable range, the tree is unbalanced.
Identify the rotation
The insertion path is:

40 → 50 → 45 → 41 → 44

This produces a Right-Left (RL) imbalance at node 40.

We correct it using two rotations.

First rotation: Right rotation at node 50.

Second rotation: Left rotation at node 40.

These two rotations restore AVL balance.


 Final Balanced AVL Tree
After performing the RL rotation, we obtain:

                 45
               /    \
             40      50
            /  \    /  \
          30    41 46   60
         /  \     \       \
        20  35     44      70