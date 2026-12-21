# Tree

`IsnaBinaryTree<T extends Comparable<T>>` is a Binary Search Tree (BST). Duplicate values are rejected and not stored.

## Public API

| Method | Description | Time (average / worst) |
|---|---|---|
| `boolean insert(T value)` | Inserts a value. Returns `false` if it already exists | O(log n) / O(n) |
| `boolean contains(T value)` | Returns `true` if the value exists | O(log n) / O(n) |
| `boolean delete(T value)` | Removes a value. Returns `false` if not found | O(log n) / O(n) |
| `T min()` | Smallest value. Throws `NoSuchElementException` if empty | O(log n) / O(n) |
| `T max()` | Largest value. Throws `NoSuchElementException` if empty | O(log n) / O(n) |
| `List<T> inorder()` | Left, root, right (sorted order) | O(n) |
| `List<T> preorder()` | Root, left, right | O(n) |
| `List<T> postorder()` | Left, right, root | O(n) |
| `int size()` | Number of values | O(1) |
| `boolean isEmpty()` | Returns `true` if the tree is empty | O(1) |

## Example

```java
import tree.IsnaBinaryTree;

IsnaBinaryTree<Integer> tree = new IsnaBinaryTree<>();
tree.insert(50);
tree.insert(30);
tree.insert(70);
System.out.println(tree.inorder());  // [30, 50, 70]
System.out.println(tree.preorder()); // [50, 30, 70]
```

## Demo output (`demo/MainTree.java`)

```
Inorder   : [20, 30, 40, 50, 60, 70, 80]
Preorder  : [50, 30, 20, 40, 70, 60, 80]
Postorder : [20, 40, 30, 60, 80, 70, 50]
Cari 40   : true
Cari 45   : false
Setelah hapus 30: [20, 40, 50, 60, 70, 80]
Min: 20, Max: 80
```