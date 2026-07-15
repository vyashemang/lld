# Proxy 

This is pattern is mainly used to hide the main business logic behind the wall. This could be used to cache, pre process or post process the data for the request.

![alt text](image-5.png)

- The service interface declares the interface of the Service, The proxy must follow this interface to be able to dispute itself as a service object.
- The service is a class that provices some useful business logic.
- The Proxy class has a reference field that points to a service object. After the proxt finishes its processing (e.g. lazy initialization, logging, access control, caching etc.) it passes the request to the service object. Usually, proxies manage the full lifecycle of their service objects.
- The Client should work with bith services and proxies via the same interface. This way you can pass a proxy into any code that expects a service object.