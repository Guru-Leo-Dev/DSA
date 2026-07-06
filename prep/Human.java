package prep;

class Human implements Comparable<Human> {
    int age;
    String name;

    Human(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return (this.name + "," + this.age);
    }

    @Override
    public int compareTo(Human that) {
        return this.age > that.age ? 1 : -1;
    }

    public String getName() {
        return this.name;
    }

}