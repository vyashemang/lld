# Decorator

This pattern allows us to attach new behaviours to the objects by placing these objects inside the special wrapper objects that contain the behaviours.

![alt text](image-2.png)

### Step 1: The component declares the common interface for both wrappers and wrapped objects.

### Step 2: Concrete Component is a class of objects being wrapped. It defines the basic behaviour, which can be altered by decorators.

### Step 3: The base decorator class has a field of referencing a wrapped object. The field's type should be declared as the component interface so it can contain both concrete components and decorators. The base decorator delegates all operations to the wrapped object.

### Step 4: Concrete Decorators define extra behaviors that can be added to components dynamically. Concrete decorators override methods of the base decorator and execute their behavior either before or after calling the parent method.
---

### How to Implement
Make sure your business domain can be represented as a primary component with multiple optional layers over it.

Figure out what methods are common to both the primary component and the optional layers. Create a component interface and declare those methods there.

Create a concrete component class and define the base behavior in it.

Create a base decorator class. It should have a field for storing a reference to a wrapped object. The field should be declared with the component interface type to allow linking to concrete components as well as decorators. The base decorator must delegate all work to the wrapped object.

Make sure all classes implement the component interface.

Create concrete decorators by extending them from the base decorator. A concrete decorator must execute its behavior before or after the call to the parent method (which always delegates to the wrapped object).

The client code must be responsible for creating decorators and composing them in the way the client needs.