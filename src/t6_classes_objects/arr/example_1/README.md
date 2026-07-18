1. Создать класс `Product`
    ```java
    public class Product {
        String name;
        double price;
    }    
    ```

2. В main создать массив из Product на 6 ячеек
3. Заполнить массив 3 объектами
4. Вывести название и стоимость каждого товара
5. Вывести общую стоимость

6. Создать метод getProductsSum, который возвращает сумму всех товаров
```java
public static void main(String[] args) {
   Product[] products = new Product[6];
   // ...

   showProducts(products);

   double total = getProductsSum(products);
   System.out.println(total);

   Product expensiveProduct = getMostExpensiveProduct(products);
   System.out.println(expensiveProduct.name + " " + expensiveProduct.price);
}
```