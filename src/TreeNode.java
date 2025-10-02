class TreeNode {
    String name;
    LinkedList files;

    TreeNode(String name) {
        this.name = name;
        this.files = new LinkedList();
    }

    void addFile(File file) {
        files.add(file);
    }

    void displayFiles() {
        files.display();
    }
}