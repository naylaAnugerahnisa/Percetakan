class PrintingSystem {
    TreeNode root;
    TreeNode nonMember;
    TreeNode memberGold;
    TreeNode memberSilver;
    Queue printQueue;

    PrintingSystem() {
        root = new TreeNode("Percetakan");
        nonMember = new TreeNode("Non-Member");
        memberGold = new TreeNode("Member-Gold");
        memberSilver = new TreeNode("Member-Silver");
        printQueue = new Queue();
    }

    // ini nge add file kedalam tree
    void addFile(String category, File file) {
        if (!isValidCategory(category)) {
            System.out.println("Invalid category: " + category);
            return;
        }

        switch (category) {
            case "Non-Member":
                nonMember.addFile(file);
                break;
            case "Member-Gold":
                memberGold.addFile(file);
                break;
            case "Member-Silver":
                memberSilver.addFile(file);
                break;
        }
        printQueue.enqueue(file);
        System.out.println("File added to " + category + " and added to the print queue.");
    }

    private boolean isValidCategory(String category) {
        return category.equals("Non-Member") || 
               category.equals("Member-Gold") || 
               category.equals("Member-Silver");
    }

    // ini untuk nampilin struktur tree nya
    void displayTree() {
        System.out.println(root.name);
        System.out.println("  " + nonMember.name);
        nonMember.displayFiles();
        System.out.println("  " + memberGold.name);
        memberGold.displayFiles();
        System.out.println("  " + memberSilver.name);
        memberSilver.displayFiles();
    }

    // ini nampilin queue tadi, dia manggil ulang function sendiri
    void displayQueue() {
        printQueue.display();
    }
}
