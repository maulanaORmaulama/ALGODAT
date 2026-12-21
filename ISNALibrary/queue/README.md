# Queue

`IsnaQueue<T>` is a FIFO queue backed by a circular array. The array doubles in size when it is full.

## Public API

| Method | Description | Time |
|---|---|---|
| `void enqueue(T item)` | Adds an item to the back | O(1) amortized |
| `T dequeue()` | Removes and returns the front item. Throws `EmptyQueueException` if empty | O(1) |
| `T peek()` | Returns the front item without removing it. Throws `EmptyQueueException` if empty | O(1) |
| `boolean isEmpty()` | Returns `true` if the queue is empty | O(1) |
| `int size()` | Number of items in the queue | O(1) |

## Example

```java
import queue.IsnaQueue;

IsnaQueue<String> queue = new IsnaQueue<>();
queue.enqueue("A");
queue.enqueue("B");
System.out.println(queue.dequeue()); // A
```

## Demo output (`demo/MainQueue.java`)

```
Antrian    : [A, B, C]
Peek       : A
Dequeue    : A
Setelahnya : [B, C], size=2
Error (diharapkan): Antrian kosong
```