## Parcial Kevyn Forero
# Problema:
Diseñe un prototipo de sistema de microservicios que tenga un servicio (En la figura se representa con el nombre Math Services) para computar las funciones numéricas.  El servicio de las funciones numéricas debe estar desplegado en al menos dos instancias virtuales de EC2. Adicionalmente, debe implementar un service proxy que reciba las solicitudes de llamado desde los clientes  y se las delegue a las dos instancias del servicio numérico usando un algoritmo de activo-pasivo. Si uno de los servicios está caido debe dirigirla al otro.  El proxy deberá estar desplegado en otra máquina EC2. Asegúrese de poder configurar las direcciones y puertos de las instancias del servicio en el proxy usando variables de entorno del sistema operativo.  Finalmente, construya un cliente Web mínimo con un formulario que reciba el valor y de manera asíncrona invoke el servicio en el PROXY. Puede hacer un formulario para cada una de las funciones. El cliente debe ser escrito en HTML y JS.

![img_10.png](images%2Fimg_10.png)

Se creo la estructura del parcial
![img.png](images%2Fimg.png)
![img_5.png](images%2Fimg_5.png)

Realizamos la busqueda binaria
![img_8.png](images%2Fimg_8.png)

probamos mvn
![img_11.png](images%2Fimg_11.png)

# AWS
## Como correrlo
Primero debemos iniciar el lab en AWS, despues deberemos ir a EC2 y buscar las instancias
Una vez tengamos localizado las instancias deberemos crear tres instancias dos seran MATH y una sera del PROXY
Luego se les agregara el puerto 8080 para que pueda conectar
y por ultimo instalamos java en todas

1. se crearon las istancias
![img_1.png](images%2Fimg_1.png)
![img_2.png](images%2Fimg_2.png)

2. Se agrego el puerto 8080
![img_3.png](images%2Fimg_3.png)
3. Nos conectamos a la primera
![img_4.png](images%2Fimg_4.png)
4. instalamos java
![img_6.png](images%2Fimg_6.png)
5. Nos conectamos a la 2 instancia y hacemos lo mismo
![img_7.png](images%2Fimg_7.png)
6. Nos conectamos a la 3 instancia y repetimos una vez mas
![img_9.png](images%2Fimg_9.png)
