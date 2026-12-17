# Listas encadeadas

Uma lista encadeada guarda os elementos em **nós** espalhados na memória, cada um apontando para o seguinte. A lista conhece só as pontas: o primeiro nó (`head`) e o último (`tail`).

Comparada a um array:

- inserir ou remover nas pontas é O(1), sem precisar deslocar nada;
- não existe acesso direto por índice, então achar um elemento exige percorrer a lista (O(n)).

As duas listas deste pacote guardam valores `int` e oferecem a mesma base: `addHead`, `addTail`, `removeHead`, `removeTail`, `getHead`, `getTail`, `indexOf`, `reverse`, `size`, `isEmpty` e `showList`.

## Nós

Cada lista tem a sua classe de nó, em arquivo próprio. A lista cuida da estrutura (`head`, `tail`, `size` e as operações) e o nó só guarda o valor e as ligações, acessadas por getters e setters.

| Classe | Arquivo | Campos | Usada por |
|---|---|---|---|
| `SinglyNode` | [`SinglyNode.java`](SinglyNode.java) | `value`, `next` | `SinglyLinkedList` |
| `DoublyNode` | [`DoublyNode.java`](DoublyNode.java) | `value`, `next`, `prev` | `DoublyLinkedList` |

São duas classes, e não uma só, porque o nó da lista simplesmente encadeada não deve ter `prev`. Em ambas o `value` é imutável (`final`); só as ligações mudam.

## SinglyLinkedList (lista simplesmente encadeada)

Usa o [`SinglyNode`](SinglyNode.java): cada nó conhece apenas o **próximo**.

```
head                     tail
 [1] -> [2] -> [3] -> null
```

| Operação | Complexidade | Observação |
|---|---|---|
| `addHead` / `removeHead` | O(1) | |
| `addTail` | O(1) | graças ao ponteiro `tail` |
| `removeTail` | O(n) | sem `prev`, é preciso andar até o penúltimo nó |
| `indexOf` | O(n) | |
| `reverse` | O(n) | inverte os ponteiros no lugar, sem memória extra |
| `findMiddle` | O(n) | técnica dos ponteiros lento e rápido |

O `getHeadNode` e o `findMiddle` devolvem um `SinglyNode`, porque o [Merge Sort](../../algorithms/sorting/README.md#merge-sort) trabalha direto com os nós.

## DoublyLinkedList (lista duplamente encadeada)

Usa o [`DoublyNode`](DoublyNode.java): cada nó conhece o **próximo** e o **anterior**.

```
        head                 tail
null <- [1] <-> [2] <-> [3] -> null
```

| Operação | Complexidade | Observação |
|---|---|---|
| `addHead` / `removeHead` | O(1) | |
| `addTail` / `removeTail` | O(1) | o `prev` dá acesso direto ao penúltimo nó |
| `indexOf` | O(n) | |
| `reverse` | O(n) | troca `next` e `prev` de cada nó |

Ela também tem `showListBackward`, que percorre a lista de trás para frente pelos ponteiros `prev`. O custo dessa flexibilidade é guardar um ponteiro a mais por nó.

## Como rodar

```bash
./mvnw test -Dtest='*LinkedListTest'                                    # testes
./mvnw compile && java -cp target/classes dsa.datastructures.linkedlist.Main   # demonstração
```
