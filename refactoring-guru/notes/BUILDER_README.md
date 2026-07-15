# Builder

The pattern is useful to create the objects that needs some sort of steps to be created. Where all the steps are not necessary though. For example, to build the house, we might need walls, doors, windows, roof, garage etc. but all the types of house might not need all of these things. So the important part is to take the construction steps out of it's own class. 

It gives the flexibility to implement the each step based on the requirement. E.g. walls could be of brick, stone, paper etc. 

Director class orchastrates the steps to be performed to build the object.

![Alt text](builder.png)

### Step 1: The builder interface declares the product construction steps that are common to all types of builders.

### Step 2: Concrete builders provides the implementation of the construction steps. Concrete builders may produce the products that don't follow the common interface.

### Step 3: Products are resulting objects. Products constructed by different builders don't have to belong to the same class hierarchy or interface.

### Step 4: The director class defines the order in which to all construction steps, so you can create and reuse specific configurations of products. 

### Step 5: The client muse associate one of the builder objects with the director. Usually, it’s done just once, via parameters of the director’s constructor. Then the director uses that builder object for all further construction. However, there’s an alternative approach for when the client passes the builder object to the production method of the director. In this case, you can use a different builder each time you produce something with the director.

## Applicability;

**Use the Builder pattern to get rid of a “telescoping constructor”.**

Say you have a constructor with ten optional parameters. Calling such a beast is very inconvenient; therefore, you overload the constructor and create several shorter versions with fewer parameters. These constructors still refer to the main one, passing some default values into any omitted parameters.

 ```
 class Pizza {
    Pizza(int size) { ... }
    Pizza(int size, boolean cheese) { ... }
    Pizza(int size, boolean cheese, boolean pepperoni) { ... }
    // ...
```

**Use the Builder pattern when you want your code to be able to create different representations of some product (for example, stone and wooden houses).**

The Builder pattern can be applied when construction of various representations of the product involves similar steps that differ only in the details.

The base builder interface defines all possible construction steps, and concrete builders implement these steps to construct particular representations of the product. Meanwhile, the director class guides the order of construction.

**Use the Builder to construct Composite trees or other complex objects.**

The Builder pattern lets you construct products step-by-step. You could defer execution of some steps without breaking the final product. You can even call steps recursively, which comes in handy when you need to build an object tree.

A builder doesn’t expose the unfinished product while running construction steps. This prevents the client code from fetching an incomplete result.

## How to Implement
Make sure that you can clearly define the common construction steps for building all available product representations. Otherwise, you won’t be able to proceed with implementing the pattern.

Declare these steps in the base builder interface.

Create a concrete builder class for each of the product representations and implement their construction steps.

Don’t forget about implementing a method for fetching the result of the construction. The reason why this method can’t be declared inside the builder interface is that various builders may construct products that don’t have a common interface. Therefore, you don’t know what would be the return type for such a method. However, if you’re dealing with products from a single hierarchy, the fetching method can be safely added to the base interface.

Think about creating a director class. It may encapsulate various ways to construct a product using the same builder object.

The client code creates both the builder and the director objects. Before construction starts, the client must pass a builder object to the director. Usually, the client does this only once, via parameters of the director’s class constructor. The director uses the builder object in all further construction. There’s an alternative approach, where the builder is passed to a specific product construction method of the director.

The construction result can be obtained directly from the director only if all products follow the same interface. Otherwise, the client should fetch the result from the builder.