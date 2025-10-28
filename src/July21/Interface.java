package July21;

interface ParentPaper {
    void display();
}

class ChildColor implements ParentPaper { // instead oif extends we have implements
    public void display() {
        System.out.println("Print output class color");
    }
}

class ChildReport implements ParentPaper {
    public void display() {
        System.out.println("Print output class report");
    }
}

