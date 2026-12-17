# Algoritmos de ordenação

Cada classe tem um `main` com um exemplo:

```bash
./mvnw compile
java -cp target/classes dsa.algorithms.sorting.BubbleSort
java -cp target/classes dsa.algorithms.sorting.MergeSort
java -cp target/classes dsa.algorithms.sorting.QuickSort
```

## Resumo

| Algoritmo | Melhor caso | Caso médio | Pior caso | Memória extra | Estável |
|---|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | sim |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(log n) (recursão) | sim, se o merge usar `<=` |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) (recursão) | não |

**Estável** quer dizer que elementos iguais mantêm a ordem em que estavam antes de ordenar.

## Bubble Sort

[`BubbleSort.java`](BubbleSort.java), ordena um array `int[]` em ordem crescente (`asc`) ou decrescente (`desc`).

Percorre o array comparando cada par de vizinhos e troca os dois se estiverem fora de ordem. A cada passada, o maior elemento que sobrou "borbulha" até o fim, então a passada seguinte pode parar uma posição antes.

A implementação para cedo quando uma passada inteira acontece sem nenhuma troca (flag `isSorted`): isso significa que o array já está ordenado. É o que dá O(n) no melhor caso.

## Merge Sort

[`MergeSort.java`](MergeSort.java), ordena uma [`SinglyLinkedList`](../../datastructures/linkedlist/README.md#singlylinkedlist-lista-simplesmente-encadeada) trabalhando direto com os nós ([`SinglyNode`](../../datastructures/linkedlist/SinglyNode.java)).

Segue a ideia de **dividir para conquistar**:

1. **Dividir:** acha o meio da lista com dois ponteiros, um que anda 1 nó por vez e outro que anda 2 (`findMiddle`), e corta a lista em duas metades.
2. **Conquistar:** ordena cada metade chamando o próprio `mergeSort`, até sobrarem listas de 0 ou 1 elemento, que já estão ordenadas.
3. **Combinar:** junta as duas metades ordenadas numa só (`merge`), sempre pegando o menor entre os primeiros de cada uma.

Em lista encadeada o merge não precisa de array auxiliar: basta religar os nós com `setNext`.

## Quick Sort

[`QuickSort.java`](QuickSort.java), ordena um array `int[]` no lugar.

Também é **dividir para conquistar**, mas o trabalho pesado acontece antes da recursão:

1. **Particionar:** escolhe o último elemento como pivô e reorganiza o trecho para que tudo que é `<=` pivô fique à esquerda e o resto à direita. O pivô vai para a posição final dele (partição de Lomuto).
2. **Recursão:** ordena o lado esquerdo e o lado direito do pivô.

O pior caso, O(n²), acontece quando o pivô é sempre o menor ou o maior elemento, por exemplo com o array já ordenado e o pivô no último elemento. Escolher o pivô aleatoriamente ou pela mediana de três evita esse caso na prática.
