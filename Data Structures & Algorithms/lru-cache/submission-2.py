class Node: 
    def __init__(self, key: int, val: int): 
        self.key = key
        self.val = val
        self.prev = None
        self.next = None
class LRUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.cache = {}
        self.head = Node(0,0)
        self.tail = Node(0,0)
        self.head.next = self.tail
        self.tail.perv = self.head

    def get(self, key: int) -> int:
        if key not in self.cache: 
            return -1
        node = self.cache[key]
        self._remove(node)
        self._add_to_front(node)
        return node.val

    def put(self, key: int, value: int) -> None:
        if key in self.cache: 
            node = self.cache[key]
            self._remove(node)
            node.val = value
            self._add_to_front(node)
        else:
            node = Node(key, value)
            self.cache[key] = node
            self._add_to_front(node)
            if (len(self.cache) > self.capacity):
                lru = self.tail.prev
                self._remove(lru)
                del self.cache[lru.key]
    def _remove(self, node):
        node.next.prev = node.prev
        node.prev.next = node.next
        node.next = None
        node.prev = None

    def _add_to_front(self, node):
        front = self.head.next
        front.prev = node
        node.next = front
        node.prev = self.head
        self.head.next = node
        


