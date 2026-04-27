# pa2_api_u1_p6_js

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/pa2_api_u1_p6_js-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.


## DEBER

### APLICACIONES DE APLICATION SCOPPED
AuthService: Validación de credenciales para usuarios
PaymentService: Lógica para conexión a pasarelas de pago externas
MatchmakingService: Lógica para emparejamiento para juegos en tiempo real
PatientSearch: Servicio con consultas para historiales clínicos en un hospital
EmailService: Envío de correos electrónicos, como recuperación de contraseñas o correo de confirmación
NotificadorSalud: Servicio que envía alertas a personal de emergencia con códigos importantes.
LectorMetadatosDicom: Servicio que lee imágenes en formato DICOM, para extraer información

## APLICACIONES PARA SINGLETON
RenderEngine: Motor que carga texturas, shaders y primitivas en memoria directa para cargarlos sin latencia.
IAModel: Al arracar un servidor, carga un modelo pesado para mantenerlo listo en memoria RAM.
CleanModel: Una clase que se encarga de realizar una limpieza automática a una base de datos en una hora específica.
HardwareController: Una clase que controla la conexión directa con un dispositivo físico
GameLoop: Núcleo del juego donde se calculan continuamente las físicas o colisiones del juego.
SeedController: Núcleo matemático donde se grantiza que cada semilla de un juego se genere con la misma secuencia de aleatoriedad
RegistroRedClinicas: Al arrancar el servidor, lee de un archivo todas las IPS y configuraciones de centros médicos.

## APLICACIONES PARA DEPENDENT
PDFGenerator: Clase para inyectar datos durante peticiones y después se destruye para no mezclar información.
MatrizTranformacion3D: Objeto creado temporalmente para calcular rotación, traslación y escala antes de dibujar en pantallaa
SimuladorRefinamientoArmas: Crea una sesión temporal donde el usuario probará combinaciones diferentes de refinamiento antes de guardar el estado.
EvaluacionProficiencia: Objeto que rastrea el puntaje, errores gramaticales y tiempo transcurrido en un examen.
ConfiguracionesCielo: Instancia que guarda las configuraciones como ISO, apertura y velociodad de obturación para una foto en específico.
SesionPracticaSolo: Objeto que carga una pista de solo de guitara, que contiene la velocidad de reproducción y el punto de pausa.
EstadoRotacionInteractiva: Una instancia que rastea si un modelo 3D específico está siendo rotado o tocado en ese milisegundo.

