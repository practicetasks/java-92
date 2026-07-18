
1. Создать класс `Book` - `String title`, `int releaseYear`
2. Создать класс `Student`
   - `String name` - имя
   - `String faculty` - факультет
   - `Book[] books = new Book[100]` - массив книг
   - `void display()` - метод должен распечатать информацию
     ```
     Имя студента: ___
     Факультет: ___
     Книга: <название_книги>
     ```
   - `void add(Book book)` - добавляет книгу
   - `void remove(Book book)` - удалить книгу
3. Создать в main два объекта класса Student и три книги
    - Присвоить каждому студенту две книги
4. Вызвать от каждого студента метод display() и убедиться что не будет исключения

student1.books[0] = book;

student1.add(book);