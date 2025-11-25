public class BST {
	Node root;

	public BST() {
		this.root = null;// initialize the root to null
	}

	public Node getRoot() {
		return root;// return the root of the tree
	}

	public void insertNode(int x) {
		root = insertNode(root, x);// insert the node with the given value in the tree
	}

	protected Node insertNode(Node root, int x) {
		if (root == null) {
			return new Node(x);
		}// if the root is null, create a new node and return it

		if (x < root.getKey()) {
			root.setLeft(insertNode(root.getLeft(), x));
		} else if (x > root.getKey()) {
			root.setRight(insertNode(root.getRight(), x));
		}// if the value is less than the root's key, insert it in the left subtree

		return root;// return the root after the insertion
	}

	public Node findNode(int x) {
		return findNode(root, x);// search for the node with the given value in the tree
	}

	protected Node findNode(Node root, int x) {
		if (root == null) {
			return null;// if the root is null, return null
		}

		if (x == root.getKey()) {
			return root;// if the value is found, return the node
		} else if (x < root.getKey()) {
			return findNode(root.getLeft(), x);// if the value is less than the root's key, search in the left subtree
		} else {
			return findNode(root.getRight(), x);// if the value is greater than the root's key, search in the right subtree
		}
	}

	public void deleteNode(int x) {
		root = deleteNode(root, x);
	}// delete the node with the given value from the tree

	protected Node deleteNode(Node root, int x) {
		if (root == null) {
			return null;// if the root is null, return null
		}

		if (x < root.getKey()) {
			root.setLeft(deleteNode(root.getLeft(), x));// if the value is less than the root's key, delete it in the left subtree
		} else if (x > root.getKey()) {
			root.setRight(deleteNode(root.getRight(), x));// if the value is less than the root's key, delete it in the left subtree
		} else {
			if (root.getLeft() == null && root.getRight() == null) {
				return null;// if the node has no children, return null
			} else if (root.getLeft() == null) {
				return root.getRight();// if the node has only a right child, return the right child
			} else if (root.getRight() == null) {
				return root.getLeft();// if the node has only a left child, return the left child
			} else {
				Node minNode = findMin(root.getRight());// find the minimum node in the right subtree
				root.setkey(minNode.getKey());// replace the root's key with the minimum key in the right subtree
				root.setRight(deleteNode(root.getRight(), minNode.getKey()));// delete the minimum node from the right subtree
			}
		}
		return root;
	}

	private Node findMin(Node node) {
		while (node.getLeft() != null) {
			node = node.getLeft();// traverse to the leftmost node
		}
		return node;// return the minimum node
	}

	private Node findMax(Node node) {
		while (node.getRight() != null) {
			node = node.getRight();// traverse to the rightmost node
		}
		return node;// return the maximum node
	}

	public static void main(String[] args) {
		BST bst = new BST();
		System.out.println("The initial tree is empty:");// print the initial tree
		BinaryTreePrinter.printTree(bst);

		System.out.println("After inserting 10:");
		bst.insertNode(10);
		BinaryTreePrinter.printTree(bst);// print the updated tree

		System.out.println("\nAfter inserting 5:");
		bst.insertNode(5);
		BinaryTreePrinter.printTree(bst);// print the updated tree

		System.out.println("\nAfter inserting 15:");
		bst.insertNode(15);
		BinaryTreePrinter.printTree(bst);// print the updated tree

		System.out.println("\nAfter inserting another 15 (which should fail):");
		bst.insertNode(15);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter inserting 9, 13:");
		bst.insertNode(9);
		bst.insertNode(13);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter inserting 2, 6, 12, 14:");
		bst.insertNode(2);
		bst.insertNode(6);
		bst.insertNode(12);
		bst.insertNode(14);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nSearching for 10, 6, 13, 14, 1, 3, 11, 16:");// search for nodes in the tree
		System.out.println(bst.findNode(10) != null && bst.findNode(10).getKey() == 10 ? "true" : "false");
		System.out.println(bst.findNode(6) != null && bst.findNode(6).getKey() == 6 ? "true" : "false");
		System.out.println(bst.findNode(13) != null && bst.findNode(13).getKey() == 13 ? "true" : "false");
		System.out.println(bst.findNode(14) != null && bst.findNode(14).getKey() == 14 ? "true" : "false");
		System.out.println(bst.findNode(1) == null ? "true" : "false");
		System.out.println(bst.findNode(3) == null ? "true" : "false");
		System.out.println(bst.findNode(11) == null ? "true" : "false");
		System.out.println(bst.findNode(16) == null ? "true" : "false");

		System.out.println("\nAfter deleting 12 (which has no children):");// delete nodes from the tree
		bst.deleteNode(12);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter deleting 13 (which has a right child):");// delete nodes from the tree
		bst.deleteNode(13);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter deleting 9 (which has a left child):");
		bst.deleteNode(9);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter deleting 5 (which has two children):");
		bst.deleteNode(5);
		BinaryTreePrinter.printTree(bst);

		System.out.println("\nAfter deleting 10 (which has two children):");
		bst.deleteNode(10);
		BinaryTreePrinter.printTree(bst);
	}
}