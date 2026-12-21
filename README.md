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

## LAB 9
### Reflection 
1. "Extends" is use for extending a class while "implements" is used for implementing an interface.
2. Invoice is not a subclass of class product because an invoice is not a product, extending product classes could work to display text but could lead to confusion. 
Book and Invoice can implement printable because it is an interface
3. java rejects first.calculatePrice() because Printable does not have a calculatePrice() method.
4. The loop in DisplayService gets passed an ArrayList which stores the references to any object implementing Printable.
5. The error that I observed was " Class 'Invoice' must either be declared abstract or implement abstract method 'getDisplayText()' in 'Printable' ", this occurred as you have to implement all the methods of an interface in an inheriting class . 
6. Customer could be added without modifying DisplayService because a for loop that goes through all elements in an array list is utilized to print text instead of printing each object manually e.g. "System.out.println(1.getDisplayText());"