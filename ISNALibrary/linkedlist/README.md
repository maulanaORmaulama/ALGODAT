# Linked List

`IsnaLinkedList<T>` is a singly linked list. It keeps references to both the head and the tail, and implements `Iterable<T>`.

## Public API

| Method | Description | Time |
|---|---|---|
| `void addFirst(T value)` | Inserts at the front | O(1) |
| `void addLast(T value)` | Inserts at the back | O(1) |
| `T removeFirst()` | Removes the front item. Throws `NoSuchElementException` if empty | O(1) |
| `T removeLast()` | Removes the last item. Throws `NoSuchElementException` if empty | O(n) |
| `T get(int index)` | Returns the item at `index` | O(n) |
| `void insert(int index, T value)` | Inserts at `index` (0 to size) | O(n) |
| `T remove(int index)` | Removes the item at `index` and returns it | O(n) |
| `int size()` | Number of items | O(1) |
| `boolean isEmpty()` | Returns `true` if the list is empty | O(1) |
| `Iterator<T> iterator()` | Iterates from head to tail | O(n) in total |

Invalid indexes throw `IndexOutOfBoundsException`.

## Example

```java
import linkedlist.IsnaLinkedList;

IsnaLinkedList<Integer> list = new IsnaLinkedList<>();
list.addLast(10);
list.addFirst(5);
list.insert(1, 7);
System.out.println(list); // [5 -> 7 -> 10]
```

## Demo output (`demo/MainLinkedList.java`)

```
List          : [5 -> 10 -> 20 -> 30]
get(2)        : 20
removeFirst() : 5
remove(1)     : 20
removeLast()  : 30
Akhir         : [10], size=1
Iterasi       : 10
```