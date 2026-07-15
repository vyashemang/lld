1. Make sure that you have at least two classes with incompatible interfaces:
    - A useful service class, which you can't change
    - One or several client classes that would benefit from using the service class
2. Declare the client interface and describe how clients communicate with the service.
3. Create the adapter class and amke it follow the client interface. leave all the methos empty for now
4. Add a field to the adapter class to store a reference to the service object. The common practice is to initialize this field via the constructor, but sometimes it's more convenient to pass it to the adapter when calling its methods.
5. One by one, implement all the methods of the client interface in the adapter class. The adapter should deletgate most of the real work to the service object, handling only the interface or data format conversion.
6. Clients should use the adapter via the client interface. This will let you change or extend the adapters without affecting the client code.