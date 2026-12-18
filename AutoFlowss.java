/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.autoflowss;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Computer
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class AutoFlowss {
    private static final String DATA_FILE = "autoflowss_data.json";
    private static final List<String> ESTADOS_VALIDOS = Arrays.asList(
            "Pendiente",
            "En revisión",
            "En reparación",
            "Listo para entrega",
            "Entregado",
            "Cancelado"
    );

    static class Cliente {
        String id;
        String nombre;
        String telefono;
        String correo;

        Cliente(String id, String nombre, String telefono, String correo) {
            this.id = id;
            this.nombre = nombre;
            this.telefono = telefono;
            this.correo = correo;
        }
    }

    static class Vehiculo {
        String placa;
        String clienteId;
        String marca;
        String modelo;
        String anio;

        Vehiculo(String placa, String clienteId, String marca, String modelo, String anio) {
            this.placa = placa;
            this.clienteId = clienteId;
            this.marca = marca;
            this.modelo = modelo;
            this.anio = anio;
        }
    }

    static class Mecanico {
        String id;
        String nombre;
        String especialidad;
        boolean disponible;

        Mecanico(String id, String nombre, String especialidad, boolean disponible) {
            this.id = id;
            this.nombre = nombre;
            this.especialidad = especialidad;
            this.disponible = disponible;
        }
    }

    static class OrdenServicio {
        String id;
        String placa;
        String clienteId;
        String mecanicoId;
        String fecha;
        String motivo;
        double manoObra;
        double repuestos;
        double total;
        String estado;

        OrdenServicio(String id, String placa, String clienteId, String mecanicoId,
                      String fecha, String motivo, double manoObra, double repuestos,
                      double total, String estado) {
            this.id = id;
            this.placa = placa;
            this.clienteId = clienteId;
            this.mecanicoId = mecanicoId;
            this.fecha = fecha;
            this.motivo = motivo;
            this.manoObra = manoObra;
            this.repuestos = repuestos;
            this.total = total;
            this.estado = estado;
        }
    }

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private final List<Mecanico> mecanicos = new ArrayList<>();
    private final List<OrdenServicio> ordenes = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        AutoFlowss app = new AutoFlowss();
        app.cargarDatos();
        app.menuPrincipal();
    }

    private void menuPrincipal() {
        while (true) {
            System.out.println("\n=== AUTOFLOWSS — MENÚ PRINCIPAL (JAVA) ===");
            System.out.println("1. Gestionar clientes");
            System.out.println("2. Gestionar vehículos");
            System.out.println("3. Gestionar mecánicos");
            System.out.println("4. Gestionar órdenes de servicio");
            System.out.println("5. Consultar historial / reportes");
            System.out.println("6. Salir");
            String op = leerNoVacio("Seleccione una opción: ");

            switch (op) {
                case "1":
                    menuClientes();
                    break;
                case "2":
                    menuVehiculos();
                    break;
                case "3":
                    menuMecanicos();
                    break;
                case "4":
                    menuOrdenes();
                    break;
                case "5":
                    menuReportes();
                    break;
                case "6":
                    guardarDatos();
                    System.out.println("Saliendo de AutoFlowss...");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void menuClientes() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE CLIENTES ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("0. Volver");
            String op = leerNoVacio("Opción: ");

            switch (op) {
                case "1":
                    String id = leerNoVacio("ID/Cédula: ").toUpperCase(Locale.ROOT);
                    if (buscarCliente(id) != null) {
                        System.out.println("Error: ya existe un cliente con ese ID.");
                        break;
                    }
                    String nombre = leerNoVacio("Nombre completo: ");
                    String tel = leerNoVacio("Teléfono: ");
                    String correo = leerNoVacio("Correo: ");
                    clientes.add(new Cliente(id, nombre, tel, correo));
                    guardarDatos();
                    System.out.println("Cliente registrado.");
                    break;
                case "2":
                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.");
                    } else {
                        for (Cliente c : clientes) {
                            System.out.printf("[%s] %s | Tel: %s | Correo: %s%n",
                                    c.id, c.nombre, c.telefono, c.correo);
                        }
                    }
                    break;
                case "3":
                    String cid = leerNoVacio("ID del cliente a actualizar: ").toUpperCase(Locale.ROOT);
                    Cliente c = buscarCliente(cid);
                    if (c == null) {
                        System.out.println("Error: cliente no encontrado.");
                        break;
                    }
                    c.nombre = leerOpcional("Nombre (" + c.nombre + "): ", c.nombre);
                    c.telefono = leerOpcional("Teléfono (" + c.telefono + "): ", c.telefono);
                    c.correo = leerOpcional("Correo (" + c.correo + "): ", c.correo);
                    guardarDatos();
                    System.out.println("Cliente actualizado.");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void menuVehiculos() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE VEHÍCULOS ---");
            System.out.println("1. Registrar vehículo");
            System.out.println("2. Consultar vehículos");
            System.out.println("0. Volver");
            String op = leerNoVacio("Opción: ");

            switch (op) {
                case "1":
                    String clienteId = leerNoVacio("ID del cliente dueño: ").toUpperCase(Locale.ROOT);
                    if (buscarCliente(clienteId) == null) {
                        System.out.println("Error: registre primero al cliente antes de asociar un vehículo.");
                        break;
                    }
                    String placa = leerNoVacio("Placa: ").toUpperCase(Locale.ROOT);
                    if (buscarVehiculo(placa) != null) {
                        System.out.println("Error: ya existe un vehículo con esa placa.");
                        break;
                    }
                    String marca = leerNoVacio("Marca: ");
                    String modelo = leerNoVacio("Modelo: ");
                    String anio = leerNoVacio("Año: ");
                    vehiculos.add(new Vehiculo(placa, clienteId, marca, modelo, anio));
                    guardarDatos();
                    System.out.println("Vehículo registrado.");
                    break;
                case "2":
                    if (vehiculos.isEmpty()) {
                        System.out.println("No hay vehículos registrados.");
                    } else {
                        for (Vehiculo v : vehiculos) {
                            System.out.printf("Placa: %s | Cliente: %s | %s %s (%s)%n",
                                    v.placa, v.clienteId, v.marca, v.modelo, v.anio);
                        }
                    }
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void menuMecanicos() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE MECÁNICOS ---");
            System.out.println("1. Registrar mecánico");
            System.out.println("2. Consultar mecánicos");
            System.out.println("3. Cambiar disponibilidad");
            System.out.println("0. Volver");
            String op = leerNoVacio("Opción: ");

            switch (op) {
                case "1":
                    String id = leerNoVacio("ID del mecánico: ").toUpperCase(Locale.ROOT);
                    if (buscarMecanico(id) != null) {
                        System.out.println("Error: ya existe un mecánico con ese ID.");
                        break;
                    }
                    String nombre = leerNoVacio("Nombre: ");
                    String esp = leerNoVacio("Especialidad: ");
                    mecanicos.add(new Mecanico(id, nombre, esp, true));
                    guardarDatos();
                    System.out.println("Mecánico registrado como Disponible.");
                    break;
                case "2":
                    if (mecanicos.isEmpty()) {
                        System.out.println("No hay mecánicos registrados.");
                    } else {
                        for (Mecanico m : mecanicos) {
                            String estado = m.disponible ? "Disponible" : "Ocupado";
                            System.out.printf("[%s] %s | Esp: %s | Estado: %s%n",
                                    m.id, m.nombre, m.especialidad, estado);
                        }
                    }
                    break;
                case "3":
                    String mid = leerNoVacio("ID del mecánico: ").toUpperCase(Locale.ROOT);
                    Mecanico m = buscarMecanico(mid);
                    if (m == null) {
                        System.out.println("Error: mecánico no encontrado.");
                        break;
                    }
                    m.disponible = !m.disponible;
                    guardarDatos();
                    System.out.println("Nuevo estado: " + (m.disponible ? "Disponible" : "Ocupado"));
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void menuOrdenes() {
        while (true) {
            System.out.println("\n--- ÓRDENES DE SERVICIO ---");
            System.out.println("1. Crear orden");
            System.out.println("2. Actualizar orden (estado / costos)");
            System.out.println("0. Volver");
            String op = leerNoVacio("Opción: ");

            switch (op) {
                case "1":
                    crearOrden();
                    break;
                case "2":
                    actualizarOrden();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void crearOrden() {
        String placa = leerNoVacio("Placa del vehículo: ").toUpperCase(Locale.ROOT);
        Vehiculo v = buscarVehiculo(placa);
        if (v == null) {
            System.out.println("Error: vehículo no registrado. Regístrelo primero.");
            return;
        }

        String motivo = leerNoVacio("Motivo de ingreso: ");
        double manoObra = leerDouble("Costo inicial mano de obra: ");
        double repuestos = leerDouble("Costo inicial repuestos: ");

        Mecanico asignado = null;
        for (Mecanico m : mecanicos) {
            if (m.disponible) {
                asignado = m;
                m.disponible = false;
                break;
            }
        }

        String estadoInicial = (asignado != null) ? "En revisión" : "Pendiente";
        if (asignado == null) {
            System.out.println("Aviso: no hay mecánicos disponibles. La orden quedará en estado 'Pendiente'.");
        }

        String ordenId = String.format("ORD-%04d", ordenes.size() + 1);
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        double total = Math.round((manoObra + repuestos) * 100.0) / 100.0;

        OrdenServicio orden = new OrdenServicio(
                ordenId,
                placa,
                v.clienteId,
                asignado != null ? asignado.id : null,
                fecha,
                motivo,
                manoObra,
                repuestos,
                total,
                estadoInicial
        );
        ordenes.add(orden);
        guardarDatos();
        System.out.printf("Orden %s creada | Estado: %s | Total: $%.2f%n", ordenId, estadoInicial, total);
    }

    private void actualizarOrden() {
        String oid = leerNoVacio("ID de la orden (ej. ORD-0001): ").toUpperCase(Locale.ROOT);
        OrdenServicio orden = buscarOrden(oid);
        if (orden == null) {
            System.out.println("Error: orden no encontrada.");
            return;
        }

        System.out.printf("Orden %s | Placa: %s | Estado actual: %s | Total: $%.2f%n",
                orden.id, orden.placa, orden.estado, orden.total);
        System.out.println("Estados disponibles:");
        for (int i = 0; i < ESTADOS_VALIDOS.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, ESTADOS_VALIDOS.get(i));
        }

        System.out.print("Nuevo estado (Enter para mantener): ");
        String opEstado = scanner.nextLine().trim();
        if (!opEstado.isEmpty()) {
            try {
                int idx = Integer.parseInt(opEstado);
                if (idx >= 1 && idx <= ESTADOS_VALIDOS.size()) {
                    String nuevoEstado = ESTADOS_VALIDOS.get(idx - 1);
                    orden.estado = nuevoEstado;
                    if (("Entregado".equals(nuevoEstado) || "Cancelado".equals(nuevoEstado)) && orden.mecanicoId != null) {
                        Mecanico mec = buscarMecanico(orden.mecanicoId);
                        if (mec != null) {
                            mec.disponible = true;
                        }
                    }
                } else {
                    System.out.println("Número de estado fuera de rango; se mantiene el actual.");
                }
            } catch (NumberFormatException ignored) {
                System.out.println("Entrada no numérica; se mantiene el estado actual.");
            }
        }

        System.out.print("¿Actualizar costos? (s/n): ");
        String resp = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
        if ("s".equals(resp)) {
            orden.manoObra = leerDouble("Mano de obra: ");
            orden.repuestos = leerDouble("Repuestos: ");
            orden.total = Math.round((orden.manoObra + orden.repuestos) * 100.0) / 100.0;
        }

        guardarDatos();
        System.out.printf("Orden actualizada | Estado: %s | Total: $%.2f%n", orden.estado, orden.total);
    }

    private void menuReportes() {
        System.out.println("\n--- CONSULTAS Y REPORTES ---");
        System.out.println("1. Todas las órdenes");
        System.out.println("2. Filtrar por placa");
        System.out.println("3. Filtrar por cliente ID");
        System.out.println("4. Filtrar por estado");
        String op = leerNoVacio("Opción: ");

        List<OrdenServicio> filtradas = new ArrayList<>();
        if ("2".equals(op)) {
            String placa = leerNoVacio("Placa: ").toUpperCase(Locale.ROOT);
            for (OrdenServicio o : ordenes) {
                if (o.placa.equalsIgnoreCase(placa)) filtradas.add(o);
            }
        } else if ("3".equals(op)) {
            String cid = leerNoVacio("Cliente ID: ").toUpperCase(Locale.ROOT);
            for (OrdenServicio o : ordenes) {
                if (o.clienteId.equalsIgnoreCase(cid)) filtradas.add(o);
            }
        } else if ("4".equals(op)) {
            String est = leerNoVacio("Estado: ");
            for (OrdenServicio o : ordenes) {
                if (o.estado.equalsIgnoreCase(est)) filtradas.add(o);
            }
        } else {
            filtradas.addAll(ordenes);
        }

        if (filtradas.isEmpty()) {
            System.out.println("No se encontraron órdenes con ese criterio.");
            return;
        }

        for (OrdenServicio o : filtradas) {
            System.out.printf("[%s] %s | Placa: %s | Cliente: %s | Mecánico: %s | Estado: %s | Total: $%.2f%n",
                    o.id,
                    o.fecha,
                    o.placa,
                    o.clienteId,
                    o.mecanicoId != null ? o.mecanicoId : "Sin asignar",
                    o.estado,
                    o.total);
        }
    }

    private Cliente buscarCliente(String id) {
        for (Cliente c : clientes) {
            if (c.id.equalsIgnoreCase(id)) return c;
        }
        return null;
    }

    private Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.placa.equalsIgnoreCase(placa)) return v;
        }
        return null;
    }

    private Mecanico buscarMecanico(String id) {
        for (Mecanico m : mecanicos) {
            if (m.id.equalsIgnoreCase(id)) return m;
        }
        return null;
    }

    private OrdenServicio buscarOrden(String id) {
        for (OrdenServicio o : ordenes) {
            if (o.id.equalsIgnoreCase(id)) return o;
        }
        return null;
    }

    private String leerNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Error: este campo es obligatorio.");
        }
    }

    private String leerOpcional(String mensaje, String valorActual) {
        System.out.print(mensaje);
        String s = scanner.nextLine().trim();
        return s.isEmpty() ? valorActual : s;
    }

    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String raw = scanner.nextLine().trim().replace(",", ".");
            try {
                double val = Double.parseDouble(raw);
                if (val >= 0) return val;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Error: ingrese un número válido mayor o igual a 0.");
        }
    }

    private void guardarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        sb.append("  \"clientes\": [\n");
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            sb.append(String.format(Locale.ROOT,
                    "    {\"id\": \"%s\", \"nombre\": \"%s\", \"telefono\": \"%s\", \"correo\": \"%s\"}%s%n",
                    escapeJson(c.id), escapeJson(c.nombre), escapeJson(c.telefono), escapeJson(c.correo),
                    i < clientes.size() - 1 ? "," : ""));
        }
        sb.append("  ],\n");

        sb.append("  \"vehiculos\": [\n");
        for (int i = 0; i < vehiculos.size(); i++) {
            Vehiculo v = vehiculos.get(i);
            sb.append(String.format(Locale.ROOT,
                    "    {\"placa\": \"%s\", \"clienteId\": \"%s\", \"marca\": \"%s\", \"modelo\": \"%s\", \"anio\": \"%s\"}%s%n",
                    escapeJson(v.placa), escapeJson(v.clienteId), escapeJson(v.marca), escapeJson(v.modelo), escapeJson(v.anio),
                    i < vehiculos.size() - 1 ? "," : ""));
        }
        sb.append("  ],\n");

        sb.append("  \"mecanicos\": [\n");
        for (int i = 0; i < mecanicos.size(); i++) {
            Mecanico m = mecanicos.get(i);
            sb.append(String.format(Locale.ROOT,
                    "    {\"id\": \"%s\", \"nombre\": \"%s\", \"especialidad\": \"%s\", \"disponible\": %s}%s%n",
                    escapeJson(m.id), escapeJson(m.nombre), escapeJson(m.especialidad), m.disponible,
                    i < mecanicos.size() - 1 ? "," : ""));
        }
        sb.append("  ],\n");

        sb.append("  \"ordenes\": [\n");
        for (int i = 0; i < ordenes.size(); i++) {
            OrdenServicio o = ordenes.get(i);
            sb.append(String.format(Locale.ROOT,
                    "    {\"id\": \"%s\", \"placa\": \"%s\", \"clienteId\": \"%s\", \"mecanicoId\": %s, \"fecha\": \"%s\", \"motivo\": \"%s\", \"manoObra\": %.2f, \"repuestos\": %.2f, \"total\": %.2f, \"estado\": \"%s\"}%s%n",
                    escapeJson(o.id),
                    escapeJson(o.placa),
                    escapeJson(o.clienteId),
                    o.mecanicoId == null ? "null" : "\"" + escapeJson(o.mecanicoId) + "\"",
                    escapeJson(o.fecha),
                    escapeJson(o.motivo),
                    o.manoObra,
                    o.repuestos,
                    o.total,
                    escapeJson(o.estado),
                    i < ordenes.size() - 1 ? "," : ""));
        }
        sb.append("  ]\n");
        sb.append("}\n");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            bw.write(sb.toString());
        } catch (IOException e) {
            System.out.println("Error al guardar datos: " + e.getMessage());
        }
    }

    private void cargarDatos() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error al leer datos: " + e.getMessage());
            return;
        }

        String json = content.toString();
        cargarClientesJson(extraerSeccion(json, "clientes"));
        cargarVehiculosJson(extraerSeccion(json, "vehiculos"));
        cargarMecanicosJson(extraerSeccion(json, "mecanicos"));
        cargarOrdenesJson(extraerSeccion(json, "ordenes"));
    }

    private String extraerSeccion(String json, String clave) {
        String marker = "\"" + clave + "\"";
        int idx = json.indexOf(marker);
        if (idx == -1) return "[]";
        int start = json.indexOf('[', idx);
        int end = json.indexOf(']', start);
        if (start == -1 || end == -1) return "[]";
        return json.substring(start + 1, end);
    }

    private List<String> separarObjetos(String arrayBody) {
        List<String> objs = new ArrayList<>();
        int depth = 0;
        int start = -1;
        for (int i = 0; i < arrayBody.length(); i++) {
            char ch = arrayBody.charAt(i);
            if (ch == '{') {
                if (depth == 0) start = i;
                depth++;
            } else if (ch == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    objs.add(arrayBody.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        return objs;
    }

    private String campoString(String obj, String clave) {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher m = p.matcher(obj);
        return m.find() ? unescapeJson(m.group(1)) : "";
    }

    private String campoNullableString(String obj, String clave) {
        Pattern pNull = Pattern.compile("\"" + clave + "\"\\s*:\\s*null");
        if (pNull.matcher(obj).find()) return null;
        return campoString(obj, clave);
    }

    private boolean campoBoolean(String obj, String clave) {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*(true|false)");
        Matcher m = p.matcher(obj);
        return m.find() && Boolean.parseBoolean(m.group(1));
    }

    private double campoDouble(String obj, String clave) {
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)");
        Matcher m = p.matcher(obj);
        return m.find() ? Double.parseDouble(m.group(1)) : 0.0;
    }

    private void cargarClientesJson(String body) {
        for (String obj : separarObjetos(body)) {
            clientes.add(new Cliente(
                    campoString(obj, "id"),
                    campoString(obj, "nombre"),
                    campoString(obj, "telefono"),
                    campoString(obj, "correo")
            ));
        }
    }

    private void cargarVehiculosJson(String body) {
        for (String obj : separarObjetos(body)) {
            vehiculos.add(new Vehiculo(
                    campoString(obj, "placa"),
                    campoString(obj, "clienteId"),
                    campoString(obj, "marca"),
                    campoString(obj, "modelo"),
                    campoString(obj, "anio")
            ));
        }
    }

    private void cargarMecanicosJson(String body) {
        for (String obj : separarObjetos(body)) {
            mecanicos.add(new Mecanico(
                    campoString(obj, "id"),
                    campoString(obj, "nombre"),
                    campoString(obj, "especialidad"),
                    campoBoolean(obj, "disponible")
            ));
        }
    }

    private void cargarOrdenesJson(String body) {
        for (String obj : separarObjetos(body)) {
            ordenes.add(new OrdenServicio(
                    campoString(obj, "id"),
                    campoString(obj, "placa"),
                    campoString(obj, "clienteId"),
                    campoNullableString(obj, "mecanicoId"),
                    campoString(obj, "fecha"),
                    campoString(obj, "motivo"),
                    campoDouble(obj, "manoObra"),
                    campoDouble(obj, "repuestos"),
                    campoDouble(obj, "total"),
                    campoString(obj, "estado")
            ));
        }
    }

    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String unescapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}

