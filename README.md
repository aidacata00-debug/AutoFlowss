1. Contexto del problema
En talleres mecánicos pequeños y medianos, el control de clientes, vehículos, mecánicos y órdenes de servicio suele llevarse en cuadernos, hojas sueltas o mensajes informales. Esto provoca:
•	Cruce de asignaciones y sobrecarga: asignar vehículos sin verificar disponibilidad real de los mecánicos.
•	Falta de trazabilidad: dificultad para saber si un vehículo está pendiente, en revisión, en reparación, listo para entrega o entregado.
•	Errores en cobros e historial: omisiones al sumar mano de obra y repuestos, y complicaciones para consultar servicios previos por placa o cliente.
AutoFlowss resuelve esto centralizando la operación en una aplicación de consola en Java con validaciones, cálculo automático de totales con listas internas en memoria.
2. Análisis de requerimientos
Requerimientos funcionales (RF)
•	RF-01. Clientes: registrar, consultar y actualizar datos (ID, nombre, teléfono, correo).
•	RF-02. Vehículos: registrar y consultar vehículos (placa, marca, modelo, año) vinculados a un cliente existente.
•	RF-03. Mecánicos: registrar, consultar y cambiar disponibilidad (Disponible / Ocupado).
•	RF-04. Órdenes de servicio: crear órdenes asociadas a un vehículo, motivo, fecha, costos iniciales y mecánico disponible.
•	RF-05. Estados de la orden: actualizar y consultar entre Pendiente, En revisión, En reparación, Listo para entrega, Entregado y Cancelado, liberando al mecánico al cerrar (Entregado o Cancelado).
•	RF-06. Cálculo de costos: registrar mano de obra y repuestos y calcular el total automáticamente.
•	RF-07. Consultas y reportes: listar todas las órdenes o filtrar por placa, ID de cliente o estado.
Requerimientos no funcionales (RNF)
•	RNF-01. Persistencia: guardar y cargar la información en listas internas en memoria durante la ejecución
•	RNF-02. Integridad y validación: impedir IDs/placas duplicadas, campos vacíos o números negativos, y bloquear órdenes sin vehículo previo.
•	RNF-03. Usabilidad: menús numerados con mensajes claros de confirmación, aviso y error.
•	RNF-04. Mantenibilidad: separación clara por entidades (Cliente, Vehiculo, Mecanico, OrdenServicio) y métodos de apoyo.
3. Diagrama de flujo
 ![Diagrama de flujo](Autoflowss%20Service%20Management%20Platform-2026-12-18-032732.png)

