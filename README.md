# pruebaTecnica-Sinergia
# Proyecto de logística

Este proyecto es una aplicación desarrollada en **Spring Boot** que permite gestionar el sistema de logística, 
implementando arquitectura hexagonal, persistencia de datos y servicios REST.

## Requisitos previos

### 1- Instalación del IDE - IntelliJ IDEA
  
  Se recomienda utilizar **IntelliJ IDEA** como entorno de desarrollo.

  Descarga: [IntelliJ IDEA Download](https://www.jetbrains.com/es-es/idea/download/?section=windows)

### 2- Instalación de Java 17
    
  El proyecto está desarrollado con **Java 17**, por lo que es necesario tenerlo instalado. 
  --elegir versión según el sistema operativo

  Descarga: [Java 17 JDK](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)

  ## Estructura del proyecto
  Para este paso dentro de la ruta geationLogistica/src/main/java/com.empresa.gestionLogistica se crearon los siguientes paquetes:
    -Dominio
    -aplicacion
    -infraestructura


## Configuración de la base de datos
  En el archivo application.properties (o application.yml) se debe configurar el acceso a la base de datos, la conexión se realizará con MySQL:
  
    - Base de datos de manera local 
    
  <img width="1125" height="352" alt="image" src="https://github.com/user-attachments/assets/4c7772fa-003b-48d5-81a6-d95edb02aaa8" />


## Ejecutar proyecto en local

  - Ingresar en la clase GestionLogisticaApplication y ejecutar el método main
<img width="1337" height="318" alt="image" src="https://github.com/user-attachments/assets/16d49dea-4d21-44a7-9d82-0ee59232d238" />



## Ejemplos uso de la API:

### Endpoint para el API de clientes

  -Obtener todos los clientes: Este endpoint devolverá una lista con todos los clientes
  
  Local:
    -http://localhost:8080/ clientes/listarClientes
    
    Resultado
<img width="427" height="501" alt="image" src="https://github.com/user-attachments/assets/4082ce83-4930-4f6d-85fb-4ea86352dcbf" />

  
  -Crear un cliente: Este endpoint recibirá un json body con la información del cliente

  Local:
    -http://localhost:8080/clientes/crearCliente


    Body
      {
        "nombre": "Carlos",
        "apellido": "Pérez",
        "telefono": "3001234567",
        "direccion": "Calle 123 #45-67"
      }

    Resultado
<img width="653" height="610" alt="image" src="https://github.com/user-attachments/assets/1dac21d4-2c46-4d99-875d-1eee59fe2802" />

    



### Endpoint para el API de productos

  -Obtener todos los productos: Este endpoint devolverá una lista con todos los productos
  
  Local:
    -http://localhost:8080/productos/listarProductos
    
    Resultado
<img width="496" height="483" alt="image" src="https://github.com/user-attachments/assets/ddbe0658-abc7-4ebc-91e1-0892a1abecf3" />

  
  -Crear un cliente: Este endpoint recibirá un json body con la información del producto

  Local:
    -http://localhost:8080/productos/crearProducto


    Body
      {
        "nombre": "Computador",
        "descripcion": "Computador para trabajar",
        "tipoProducto": "tecnología"
      }

    Resultado
<img width="612" height="505" alt="image" src="https://github.com/user-attachments/assets/92bf2972-ed3b-407a-93fd-fd0c887db6fc" />




### Endpoint para el API de bodegas

  -Obtener todas las bodegas: Este endpoint devolverá una lista con todas las bodegas
  
  Local:
    -http://localhost:8080/bodegas/listarBodegas
    
    Resultado
<img width="590" height="437" alt="image" src="https://github.com/user-attachments/assets/9d1b066a-6cb2-4efe-9517-ee2a9c1e7c6f" />

  

  -Crear una bodega: Este endpoint recibirá un json body con la información de la bodega

  Local:
    -http://localhost:8080/bodegas/crearBodega


    Body
      {
        "nombre": "bodega Medellin",
        "ubicacion": "Medellin"
      }

    Resultado
<img width="622" height="443" alt="image" src="https://github.com/user-attachments/assets/9c18654a-9563-435d-b5af-47684653e954" />



### Endpoint para el API de puertos

  -Obtener todos los puertos: Este endpoint devolverá una lista con todos los puertos
  
  Local:
    -http://localhost:8080/puertos/listarPuertos
    
    Resultado
<img width="386" height="420" alt="image" src="https://github.com/user-attachments/assets/c4446070-5b4a-4440-aa14-35b1f8efce59" />

  

  -Crear una bodega: Este endpoint recibirá un json body con la información del puerto

  Local:
    -http://localhost:8080/puertos/crearPuerto


    Body
      {
        "nombre": "puerto Cartagena",
        "ubicacion": "Cartagena"
      }

    Resultado
<img width="628" height="437" alt="image" src="https://github.com/user-attachments/assets/c97b5cdb-9d84-44f6-b37f-d83b667f6f0d" />



### Endpoint para el API de enviosTerrestres

  -Obtener todos los envios terrestres: Este endpoint devolverá una lista con todos envios terrestres
  
  Local:
    -http://localhost:8080/enviosTerrestres/listarEnviosTerrestres
    
    Resultado
<img width="591" height="599" alt="image" src="https://github.com/user-attachments/assets/04e67384-799a-4f7a-acc0-0e470fff5a99" />

  
  -Crear un envío terrestre: Este endpoint recibirá un json body con la información del envío terrestre

  Local:
    -http://localhost:8080/enviosTerrestres/crearEnvioTerrestre


    Body
      {
        "fechaRegistro": "2025-08-06",
        "fechaEntrega": "2025-09-06",
        "precioEnvio": 2700,
        "placaVehiculo": "AFJ356",
        "cantidadProducto": 10,
        "cliente": 1,
        "producto": 1,
        "bodega": 1
      }

    Resultado
<img width="609" height="630" alt="image" src="https://github.com/user-attachments/assets/e3778818-62ee-4f4e-b338-9af779d6d3c1" />


l
  -Actualizar un envío terrestre: Este endpoint recibirá cómo parámetro el numeroGuia del envío terrestre y un json body con la nueva información deseada

  Local:
    -http://localhost:8080/enviosTerrestres/modificarEnvioTerrestre/{numeroGuia}


    Body
      {
        "fechaRegistro": "2025-08-06",
        "fechaEntrega": "2025-09-06",
        "precioEnvio": 2700,
        "placaVehiculo": "AFJ356",
        "cantidadProducto": 11,
        "cliente": 1,
        "producto": 1,
        "bodega": 1
      }

    Resultado
<img width="631" height="648" alt="image" src="https://github.com/user-attachments/assets/2235dca9-9715-408a-9fbb-6e6aed66032c" />




 -Eliminar un envío terrestre: Este endpoint recibirá cómo parámetro el numeroGuia del envío terrestre

  Local:
    -http://localhost:8080/enviosTerrestres/eliminarEnvioTerrestre/{numeroGuia}


    Resultado
<img width="578" height="542" alt="image" src="https://github.com/user-attachments/assets/520994cb-57c9-4998-9c0a-f380e19f038f" />



### Endpoint para el API de enviosMaritimos

  -Obtener todos los envios maritimos: Este endpoint devolverá una lista con todos envios maritimos
  
  Local:
    -http://localhost:8080/enviosMaritimos/listarEnviosMaritimos
    
    Resultado
<img width="567" height="595" alt="image" src="https://github.com/user-attachments/assets/5b861565-eb26-47e8-9150-2719eba7a518" />


  -Crear un envío maritimo: Este endpoint recibirá un json body con la información del envío maritimo

  Local:
    -http://localhost:8080/enviosMaritimos/crearEnvioMaritimo


    Body
      {
        "fechaRegistro": "2025-08-06",
        "fechaEntrega": "2025-09-06",
        "precioEnvio": 2700,
        "numeroFlota": "AFJ356A",
        "cantidadProducto": 10,
        "cliente": 1,
        "producto": 1,
        "puerto": 1
      }

    Resultado
<img width="620" height="630" alt="image" src="https://github.com/user-attachments/assets/0fd96239-9ce7-40ee-a19b-0c06cee589b5" />


  -Actualizar un envío maritimo: Este endpoint recibirá cómo parámetro el numeroGuia del envío maritimo y un json body con la nueva información deseada

  Local:
    -http://localhost:8080/enviosMaritimos/modificarEnvioMaritimo/{numeroGuia}


    Body
      {
        "fechaRegistro": "2025-08-06",
        "fechaEntrega": "2025-09-06",
        "precioEnvio": 2700,
        "numeroFlota": "AFJ356A",
        "cantidadProducto": 11,
        "cliente": 1,
        "producto": 1,
        "puerto": 1
      }

    Resultado
<img width="623" height="646" alt="image" src="https://github.com/user-attachments/assets/7931a736-a51a-4cfd-baad-24910e1fa02c" />



 -Eliminar un envío maritimo: Este endpoint recibirá cómo parámetro el numeroGuia del envío maritimo

  Local:
    -http://localhost:8080/enviosMaritimos/eliminarEnvioMaritimo/{numeroGuia}


    Resultado
<img width="573" height="548" alt="image" src="https://github.com/user-attachments/assets/4f474ac4-4310-4ce9-a1d3-4ca03cf826cc" />

  
  
