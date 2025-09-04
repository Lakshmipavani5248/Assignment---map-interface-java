--->Java Collections Framework (JCF)

->Definition:
The Java Collections Framework (JCF) is a unified architecture for storing and manipulating groups of objects.
It provides:

Interfaces (to define abstract data types like List, Set, Queue, Map).

Classes (implementations like ArrayList, HashSet, PriorityQueue, HashMap).

Algorithms (utility methods in Collections class like sorting, searching, etc.).

It helps developers:
✅ Write reusable and efficient code
✅ Reduce programming effort
✅ Ensure high performance and flexibility

Hierarchy of Collections Framework

...>At the top level, we have the Collection interface and the Map interface.

             ....Collection Interface → Groups of objects (like List, Set, Queue).

             ....Map Interface → Key-Value pairs.

--->Hierarchy Diagram:

              Iterable (root interface)
                   |
              Collection
         /          |         \
      List         Set        Queue
       |            |           |
 ArrayList     HashSet     PriorityQueue
 LinkedList    LinkedHashSet   ArrayDeque
 Vector        TreeSet      
 Stack
