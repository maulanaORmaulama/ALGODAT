package demo;

import linkedlist.IsnaLinkedList;

public class MainLinkedList {

    public static void main(String[] args) {
        IsnaLinkedList<Integer> list = new IsnaLinkedList<>();
        list.addLast(10);
        list.addLast(30);
        list.addFirst(5);
        list.insert(2, 20);
        System.out.println("List          : " + list);
        System.out.println("get(2)        : " + list.get(2));
        System.out.println("removeFirst() : " + list.removeFirst());
        System.out.println("remove(1)     : " + list.remove(1));
        System.out.println("removeLast()  : " + list.removeLast());
        System.out.println("Akhir         : " + list + ", size=" + list.size());

        System.out.print("Iterasi       : ");
        for (int value : list) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}