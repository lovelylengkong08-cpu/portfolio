# Restaurant Ordering System
Aplikasi console Java: OOP (inheritance, polymorphism, encapsulation), exception handling, file I/O.

## Menjalankan (JDK 17+)
    javac -d out src/*.java
    java -cp out Main

Menu disimpan di menu.txt, struk di struk.txt.

## Diagram kelas (gambar ulang di StarUML)
```mermaid
classDiagram
  class MenuItem { <<abstract>> -name -price +getCategory() +toFileLine() }
  MenuItem <|-- Food
  MenuItem <|-- Drink
  Order o-- MenuItem
  MenuRepository ..> MenuItem
  Main --> MenuRepository
  Main ..> Order
```
