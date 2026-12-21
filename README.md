## Polymorphism

### reflection
1. The reference controls which methods can be called while the object type Controls which overridden instance method runs.
2. p.getAuthor() fails because the Product class does not have the method getAuthor() , that method
is stored in Book.
3. product.calculatePrice()  returns different results due to some product
overwriting the calculatePrice() method to apply discounts.
4. The purpose of @override is to be able to change a parents class's inherited
   implementation of a method. @Override can help detect mistakes by comparing the method to parents
 implementation e.g. spelling mistakes.
5. ProductService does not need to change as Electronics is a child of the product class which is 
used in the method addProduct in the ProductService class.

### Debugger observations
The runtime object type changes from book to software as the variable item is assigned a new
object the reference remains as product as it is never changed. 

### Output

Final price: 380.00 \
Total: 589.50

