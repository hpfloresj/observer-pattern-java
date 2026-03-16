# Patrón Observer
El patrón Observer es un patrón de diseño de comportamiento que define una relación de dependencia uno a muchos entre objetos, de manera que cuando un objeto cambia su estado, todos sus dependientes son notificados y actualizados automáticamente.

Algo así como: "No nos llames, nosotros te llamaremos".

## Problema a resolver
Estas atendiendo un requerimiento para desarrollar una aplicación de banca en línea, y necesitas implementar funcionalidades adicionales como:
- Registrar el evento de la transacción
- Enviar una notificación al usuario por email.
- Enviar una notificación al usuario por SMS.

Tradicionalmente esto se solucionaría agregando código para cada funcionalidad dentro de la clase principal, lo que puede llevar a un código difícil de mantener y escalar si aparecen nuevas funcionalidades en el futuro.

## Solución
En lugar de agregar código para cada funcionalidad dentro de la clase principal, puedes usar el patrón Observer para crear una relación de dependencia entre la cuenta bancaria y los observadores que se encargan de registrar

Ejemplo:

![observer-pattern.png](doc/observer-pattern.png)

