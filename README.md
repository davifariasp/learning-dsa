# Estruturas de Dados e Algoritmos

Implementações práticas feitas durante o estudo de Estruturas de Dados e Algoritmos, em Java 21.

## Requisitos

- JDK 21
- Maven (opcional: o projeto vem com o Maven Wrapper, `./mvnw`)

## Comandos

```bash
./mvnw compile                                  # só compila
./mvnw test                                     # compila e roda todos os testes
./mvnw test -Dtest=SinglyLinkedListTest         # roda uma classe de teste
java -cp target/classes dsa.algorithms.sorting.QuickSort   # roda o main de uma classe (depois de compilar)
```

## O que já foi implementado

### Estruturas de dados

| Estrutura | Arquivo | Descrição |
|---|---|---|
| Lista simplesmente encadeada | [`SinglyLinkedList`](src/main/java/dsa/datastructures/linkedlist/SinglyLinkedList.java) + [`SinglyNode`](src/main/java/dsa/datastructures/linkedlist/SinglyNode.java) | Cada nó aponta só para o próximo. |
| Lista duplamente encadeada | [`DoublyLinkedList`](src/main/java/dsa/datastructures/linkedlist/DoublyLinkedList.java) + [`DoublyNode`](src/main/java/dsa/datastructures/linkedlist/DoublyNode.java) | Cada nó aponta para o próximo e para o anterior. |

Mais detalhes em [`linkedlist/README.md`](src/main/java/dsa/datastructures/linkedlist/README.md).

### Algoritmos

| Algoritmo | Arquivo | Descrição |
|---|---|---|
| Bubble Sort | [`BubbleSort`](src/main/java/dsa/algorithms/sorting/BubbleSort.java) | Troca vizinhos fora de ordem até não haver mais trocas. |
| Merge Sort | [`MergeSort`](src/main/java/dsa/algorithms/sorting/MergeSort.java) | Divide a lista ao meio, ordena cada metade e junta as duas. |
| Quick Sort | [`QuickSort`](src/main/java/dsa/algorithms/sorting/QuickSort.java) | Escolhe um pivô, separa menores e maiores e ordena cada lado. |

Mais detalhes em [`sorting/README.md`](src/main/java/dsa/algorithms/sorting/README.md).

## Estrutura do projeto

```
src/
├── main/java/dsa/
│   ├── datastructures/
│   │   └── linkedlist/     # SinglyLinkedList + SinglyNode, DoublyLinkedList + DoublyNode
│   └── algorithms/
│       └── sorting/        # BubbleSort, MergeSort, QuickSort
└── test/java/dsa/          # testes JUnit 5, no mesmo pacote da classe testada
```
