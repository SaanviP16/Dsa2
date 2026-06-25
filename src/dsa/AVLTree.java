package dsa;

public class AVLTree {

    AVLNode root;

    int height(AVLNode n) {

        if(n==null)
            return 0;

        return n.height;
    }

    int balance(AVLNode n) {

        if(n==null)
            return 0;

        return height(n.left)
                - height(n.right);
    }

    AVLNode rightRotate(
            AVLNode y) {

        AVLNode x=y.left;

        AVLNode t=x.right;

        x.right=y;

        y.left=t;

        y.height=
                Math.max(
                        height(y.left),
                        height(y.right))+1;

        x.height=
                Math.max(
                        height(x.left),
                        height(x.right))+1;

        return x;
    }

    AVLNode leftRotate(
            AVLNode x) {

        AVLNode y=x.right;

        AVLNode t=y.left;

        y.left=x;

        x.right=t;

        x.height=
                Math.max(
                        height(x.left),
                        height(x.right))+1;

        y.height=
                Math.max(
                        height(y.left),
                        height(y.right))+1;

        return y;
    }

    AVLNode insert(
            AVLNode node,
            int id) {

        if(node==null)
            return new AVLNode(id);

        if(id<node.id)
            node.left=
                    insert(node.left,id);

        else
            node.right=
                    insert(node.right,id);

        node.height=
                1+
                        Math.max(
                                height(node.left),
                                height(node.right));

        int balance=
                balance(node);

        if(balance>1 &&
                id<node.left.id)

            return rightRotate(node);

        if(balance<-1 &&
                id>node.right.id)

            return leftRotate(node);

        return node;
    }

    public void add(int id) {

        root=
                insert(root,id);
    }
}
