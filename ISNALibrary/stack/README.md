# Stack

`IsnaStack<T>` is a LIFO stack backed by an array. The array doubles in size when it is full.

## Public API

| Method | Description | Time |
|---|---|---|
| `void push(T item)` | Pushes an item onto the top | O(1) amortized |
| `T pop()` | Removes and returns the top item. Throws `EmptyStackException` if empty | O(1) |
| `T peek()` | Returns the top item without removing it. Throws `EmptyStackException` if empty | O(1) |
| `boolean isEmpty()` | Returns `true` if the stack is empty | O(1) |
| `int size()` | Number of items in the stack | O(1) |

## Example

```java
import stack.IsnaStack;

IsnaStack<String> stack = new IsnaStack<>();
stack.push("A");
stack.push("B");
System.out.println(stack.pop()); // B
```

## Demo output (`demo/MainStack.java`)

```
Stack      : [C, B, A]
Peek       : C
Pop        : C
Setelahnya : [B, A], size=2
Error (diharapkan): Stack kosong
```