# Chain of Responsibility

This pattern is used when the data needs to processed via multiple layers or hierarchy. E.g. ATM, vending machine, web service which performs auth, authz, filtering etc.

![alt text](image-6.png)

- The Handler declares the interface, common for all concrete handlers. It usually contains just a single method for handling requests, but sometimes it may also have another method for setting that next handler on the chain.

- The base handler is an optional class where you can put the boilerplate code that's common to all handler classes. Usually, the class defines the field for storing a reference to tht next handler. The clients can build a chain by passing a handler to the constructor or setter of the previous handler. The class may also implement the default handling behaviour, it can pass execution to the next handler after checking for its existence.

- Concrete Handlers contain the actual code for processing requests. Upon receiving a request, each handler must decide whether to process it and, additionally, whether to pass it along the chain. Handlers are usually self-contained and immutable, accepting all necessary data just once via the constructor.

- The Client may compose chains just once or compose them dynamically, depending on the application’s logic. Note that a request can be sent to any handler in the chain—it doesn’t have to be the first one.

