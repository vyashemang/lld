# Adapter

This pattern allows objects of incompatible interfaces to collaborate.

![alt text](image-1.png)

### Step 1: The client is a class that contains the existing business logic of the program

### Step 2: The Client intergace describes a protocol that other classes must follow to be able to collaborate with the client code

### Step 3: The service is some useful class (3rd Party Service). The client can's use this directly because of the incompatibility.

### Step 4: The Adapter is a class that's able to work with both the client and the service: it implements the client interface while wrapping the service object. The adapter receives calls from the client via the client interface and translates them into calls to the wrapped service object in a format it can understand.

### Step 5: The client code doesn’t get coupled to the concrete adapter class as long as it works with the adapter via the client interface. Thanks to this, you can introduce new types of adapters into the program without breaking the existing client code. This can be useful when the interface of the service class gets changed or replaced: you can just create a new adapter class without changing the client code.

## How to Implement
Make sure that you have at least two classes with incompatible interfaces:

A useful service class, which you can’t change (often 3rd-party, legacy or with lots of existing dependencies).
One or several client classes that would benefit from using the service class.
Declare the client interface and describe how clients communicate with the service.

Create the adapter class and make it follow the client interface. Leave all the methods empty for now.

Add a field to the adapter class to store a reference to the service object. The common practice is to initialize this field via the constructor, but sometimes it’s more convenient to pass it to the adapter when calling its methods.

One by one, implement all methods of the client interface in the adapter class. The adapter should delegate most of the real work to the service object, handling only the interface or data format conversion.

Clients should use the adapter via the client interface. This will let you change or extend the adapters without affecting the client code.

