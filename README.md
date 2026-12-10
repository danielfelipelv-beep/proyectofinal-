# proyectofinal
<details>
#Requerimientos de dominio 
  <details>
<summary>RD-01. Límite máximo de boletas por cliente</summary>

**Descripción:** El sistema debe permitir que cada cliente compre un máximo de tres (3) boletas por número de cédula, teniendo en cuenta las compras anteriores.

**Criterios de aceptación:**
- Permitir comprar hasta 3 boletas.
- Verificar las compras realizadas con la misma cédula.
- Rechazar compras que superen el límite.
- Mostrar un mensaje de advertencia.

</details>

<details>
<summary>RD-02. Identificación del cliente</summary>

**Descripción:** Cada cliente debe proporcionar su nombre, primer apellido y número de cédula para realizar una compra.

**Criterios de aceptación:**
- Solicitar los datos personales.
- No permitir campos vacíos.
- Asociar cada compra con una cédula.

</details>

<details>
<summary>RD-03. Selección de eventos</summary>

**Descripción:** El sistema debe ofrecer diferentes eventos musicales para que el cliente pueda seleccionar el concierto al que desea asistir.

**Criterios de aceptación:**
- Mostrar mínimo tres conciertos.
- Permitir seleccionar un evento.
- Mostrar el nombre y la fecha del concierto.

</details>

<details>
<summary>RD-04. Métodos de pago</summary>

**Descripción:** El sistema debe ofrecer dos métodos de pago: tarjeta débito y tarjeta crédito.

**Criterios de aceptación:**
- Mostrar las dos opciones de pago.
- Permitir seleccionar solamente una.
- Solicitar un método de pago antes de confirmar la compra.

</details>

<details>
<summary>RD-05. Registro de compras</summary>

**Descripción:** El sistema debe registrar la información de cada compra realizada.

**Criterios de aceptación:**
- Guardar los datos del cliente.
- Registrar el concierto seleccionado.
- Registrar la cantidad de boletas.
- Registrar el método de pago.

</details>  
#Requerimientos funcionales 
<details>
<summary>RF-01. Inicio de sesión</summary>

**Descripción:** El sistema debe permitir el ingreso mediante un usuario y contraseña establecidos.

**Criterios de aceptación:**
- Usuario: Usuario Operario.
- Contraseña: Caliventas.
- Validar los datos ingresados.
- Permitir el acceso si son correctos.
- Mostrar un mensaje si son incorrectos.

</details>

<details>
<summary>RF-02. Visualización de eventos</summary>

**Descripción:** El sistema debe mostrar los conciertos disponibles mediante imágenes e información de cada evento.

**Criterios de aceptación:**
- Mostrar mínimo tres eventos.
- Mostrar imágenes de los conciertos.
- Mostrar el nombre y la fecha.

</details>

<details>
<summary>RF-03. Navegación de eventos</summary>

**Descripción:** El sistema debe permitir navegar entre los diferentes conciertos disponibles.

**Criterios de aceptación:**
- Tener un botón para avanzar.
- Tener un botón para retroceder.
- Cambiar la imagen y la información del evento.

</details>

<details>
<summary>RF-04. Registro de clientes</summary>

**Descripción:** El sistema debe permitir ingresar los datos de los clientes que desean comprar boletas.

**Criterios de aceptación:**
- Solicitar nombre.
- Solicitar primer apellido.
- Solicitar número de cédula.
- Validar que los campos estén completos.

</details>

<details>
<summary>RF-05. Selección del concierto</summary>

**Descripción:** El sistema debe permitir seleccionar el concierto para el cual se desean comprar las boletas.

**Criterios de aceptación:**
- Mostrar los eventos disponibles.
- Permitir seleccionar un concierto.
- Asociar la compra con el evento seleccionado.

</details>

<details>
<summary>RF-06. Selección de cantidad de boletas</summary>

**Descripción:** El sistema debe permitir seleccionar la cantidad de boletas que desea comprar el cliente.

**Criterios de aceptación:**
- Permitir seleccionar mínimo una boleta.
- Permitir seleccionar máximo tres por compra.
- Verificar el límite acumulado por cédula.

</details>

<details>
<summary>RF-07. Habilitación de métodos de pago</summary>

**Descripción:** El sistema debe habilitar las opciones de pago después de registrar correctamente los datos del cliente.

**Criterios de aceptación:**
- Deshabilitar las opciones inicialmente.
- Habilitarlas después de validar el registro.
- Mostrar débito y crédito.

</details>

<details>
<summary>RF-08. Confirmación de compra</summary>

**Descripción:** El sistema debe permitir confirmar la compra cuando todos los datos estén completos y sean válidos.

**Criterios de aceptación:**
- Verificar los datos del cliente.
- Verificar el evento.
- Verificar la cantidad de boletas.
- Verificar el método de pago.
- Respetar el límite de tres boletas por cédula.

</details>

<details>
<summary>RF-09. Visualización de compras</summary>

**Descripción:** El sistema debe mostrar la información de las compras realizadas en un área de texto.

**Criterios de aceptación:**
- Mostrar nombre y apellido.
- Mostrar cédula.
- Mostrar concierto seleccionado.
- Mostrar cantidad de boletas.
- Mostrar método de pago.

</details>

<details>
<summary>RF-10. Cerrar sesión</summary>

**Descripción:** El sistema debe permitir cerrar la sesión y regresar a la ventana de inicio de sesión.

**Criterios de aceptación:**
- Mostrar la opción de cerrar sesión.
- Regresar a la ventana de login.
- Cerrar la ventana principal.

</details>
#Requerimientos no funcionales 
<details>
<summary>RNF-01. Facilidad de uso</summary>

**Descripción:** La aplicación debe ser sencilla de utilizar y permitir que el usuario comprenda fácilmente sus funciones.

</details>

<details>
<summary>RNF-02. Diseño visual</summary>

**Descripción:** La aplicación debe contar con una interfaz organizada, colores adecuados, imágenes y elementos visuales relacionados con la empresa.

</details>

<details>
<summary>RNF-03. Organización del código</summary>

**Descripción:** El proyecto debe estar organizado en paquetes y clases, separando las responsabilidades del sistema mediante el patrón MVC.

</details>

<details>
<summary>RNF-04. Rendimiento</summary>

**Descripción:** El sistema debe responder correctamente a las acciones del usuario sin presentar demoras innecesarias.

</details>

<details>
<summary>RNF-05. Compatibilidad</summary>

**Descripción:** La aplicación debe ejecutarse en un entorno compatible con Java y sus bibliotecas gráficas Swing.

</details>

<details>
<summary>RNF-06. Mantenimiento</summary>

**Descripción:** El código debe estar organizado para facilitar futuras modificaciones y mejoras.

</details>

<details>
<summary>RNF-07. Mensajes al usuario</summary>

**Descripción:** El sistema debe mostrar mensajes claros cuando se realicen acciones correctamente o cuando se presente algún error.

</details>

<details>
<summary>RNF-08. Integridad de la información</summary>

**Descripción:** El sistema debe validar los datos antes de registrar una compra para evitar información incompleta o incorrecta.

</details>

<details>
<summary>RNF-09. Identidad visual</summary>

**Descripción:** El logo y los colores de CALIVENTAS deben mantenerse en la interfaz principal.

</details>

<details>
<summary>RNF-10. Almacenamiento temporal</summary>

**Descripción:** El sistema debe utilizar estructuras de datos para almacenar temporalmente la información de las compras durante la ejecución del programa.

</details>
#Requerimientos de interfaz
<details>
<summary>RI-01. Interfaz de inicio de sesión</summary>

**Descripción:** La ventana inicial debe mostrar los campos de usuario y contraseña, junto con el botón para ingresar.

</details>

<details>
<summary>RI-02. Encabezado principal</summary>

**Descripción:** La ventana principal debe mostrar el logo y el nombre de la empresa CALIVENTAS.

</details>

<details>
<summary>RI-03. Pestaña de eventos</summary>

**Descripción:** La interfaz debe mostrar imágenes, nombres y fechas de los conciertos, junto con botones para navegar.

</details>

<details>
<summary>RI-04. Formulario de compra</summary>

**Descripción:** La interfaz debe contener los campos necesarios para registrar clientes y realizar compras de boletas.

**Elementos:**
- Nombre.
- Primer apellido.
- Cédula.
- Selección del concierto.
- Cantidad de boletas.
- Método de pago.
- Botón registrar.
- Botón comprar.
- Área de información de compras.

</details>

<details>
<summary>RI-05. Pestaña cerrar sesión</summary>

**Descripción:** La interfaz debe contar con una opción que permita regresar al inicio de sesión.

</details>

<details>
<summary>RI-06. Colores y tipografía</summary>

**Descripción:** La aplicación debe utilizar colores y fuentes que permitan una lectura clara y mantengan una apariencia organizada.

</details>

<details>
<summary>RI-07. Imágenes y logo</summary>

**Descripción:** Las imágenes de los conciertos y el logo deben visualizarse correctamente dentro de la aplicación.

</details>
#Requerimientos de validacion 
<details>
<summary>VAL-01. Validación de usuario vacío</summary>

El sistema no debe permitir iniciar sesión si el campo de usuario está vacío.

</details>

<details>
<summary>VAL-02. Validación de contraseña vacía</summary>

El sistema debe solicitar la contraseña antes de permitir el ingreso.

</details>

<details>
<summary>VAL-03. Validación de credenciales</summary>

El sistema debe rechazar usuarios o contraseñas incorrectos.

</details>

<details>
<summary>VAL-04. Validación de nombre</summary>

El sistema debe impedir el registro si el nombre está vacío.

</details>

<details>
<summary>VAL-05. Validación de apellido</summary>

El sistema debe impedir el registro si el primer apellido está vacío.

</details>

<details>
<summary>VAL-06. Validación de cédula</summary>

El sistema debe solicitar la cédula para identificar al cliente.

</details>

<details>
<summary>VAL-07. Validación de cantidad mínima</summary>

El sistema no debe permitir comprar cero boletas.

</details>

<details>
<summary>VAL-08. Validación de cantidad máxima</summary>

El sistema no debe permitir seleccionar más de tres boletas en una compra.

</details>

<details>
<summary>VAL-09. Validación de límite por cédula</summary>

El sistema debe verificar que las compras acumuladas de una misma cédula no superen tres boletas.

</details>

<details>
<summary>VAL-10. Validación de método de pago</summary>

El sistema debe exigir que el cliente seleccione débito o crédito antes de confirmar.

</details>

<details>
<summary>VAL-11. Validación de imágenes</summary>

El sistema debe comprobar que las imágenes existan y mostrar una alternativa si no se encuentran.

</details>

<details>
<summary>VAL-12. Validación de evento</summary>

El sistema debe verificar que exista un concierto seleccionado antes de realizar la compra.

</details>
