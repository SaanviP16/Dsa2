package dsa;

class AVLNode {

    int id;
    AVLNode left,right;

    int height;

    AVLNode(int id) {

        this.id=id;
        height=1;
    }
}
