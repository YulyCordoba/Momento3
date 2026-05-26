package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.model.Administrador;
import com.example.demo.model.Cliente;
import com.example.demo.model.Pedido;
import com.example.demo.model.Producto;
import com.example.demo.service.AdministradorService;
import com.example.demo.service.ClienteService;
import com.example.demo.service.PedidoService;
import com.example.demo.service.ProductoService;

@Component
public class MenuConsola implements CommandLineRunner {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private AdministradorService administradorService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private PedidoService pedidoService;

    private Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        int opcion;
        do {
            System.out.println("\n==============================");
            System.out.println("     MENÚ PRINCIPAL");
            System.out.println("==============================");
            System.out.println("1. Gestionar Clientes");
            System.out.println("2. Gestionar Administradores");
            System.out.println("3. Gestionar Productos");
            System.out.println("4. Gestionar Pedidos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> menuClientes();
                case 2 -> menuAdministradores();
                case 3 -> menuProductos();
                case 4 -> menuPedidos();
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void menuClientes() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE CLIENTES ---");
            System.out.println("1. Crear cliente");
            System.out.println("2. Listar todos los clientes");
            System.out.println("3. Buscar cliente por ID");
            System.out.println("4. Actualizar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> crearCliente();
                case 2 -> listarClientes();
                case 3 -> buscarCliente();
                case 4 -> actualizarCliente();
                case 5 -> eliminarCliente();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void crearCliente() {
        scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        System.out.print("Tipo de cliente (VIP/Regular): ");
        String tipoCliente = scanner.nextLine();

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setEmail(email);
        cliente.setTelefono(telefono);
        cliente.setDireccion(direccion);
        cliente.setContrasena(contrasena);
        cliente.setTipoCliente(tipoCliente);

        clienteService.guardar(cliente);
        System.out.println("✔ Cliente guardado exitosamente.");
    }

    private void listarClientes() {
        List<Cliente> clientes = clienteService.listarTodos();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            clientes.forEach(c -> System.out.println(
                "ID: " + c.getIdUsuario() + " | " + c.getNombre() + " " + c.getApellido() +
                " | Email: " + c.getEmail() + " | Tipo: " + c.getTipoCliente()
            ));
        }
    }

    private void buscarCliente() {
        System.out.print("Ingrese el ID del cliente: ");
        int id = scanner.nextInt();
        Optional<Cliente> cliente = clienteService.buscarPorId(id);
        if (cliente.isPresent()) {
            Cliente c = cliente.get();
            System.out.println("ID: " + c.getIdUsuario());
            System.out.println("Nombre: " + c.getNombre() + " " + c.getApellido());
            System.out.println("Email: " + c.getEmail());
            System.out.println("Teléfono: " + c.getTelefono());
            System.out.println("Dirección: " + c.getDireccion());
            System.out.println("Tipo: " + c.getTipoCliente());
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    private void actualizarCliente() {
        System.out.print("ID del cliente a actualizar: ");
        int id = scanner.nextInt();
        Optional<Cliente> opcional = clienteService.buscarPorId(id);
        if (opcional.isPresent()) {
            scanner.nextLine();
            Cliente cliente = opcional.get();
            System.out.print("Nuevo nombre (" + cliente.getNombre() + "): ");
            String nombre = scanner.nextLine();
            if (!nombre.isBlank()) cliente.setNombre(nombre);

            System.out.print("Nuevo apellido (" + cliente.getApellido() + "): ");
            String apellido = scanner.nextLine();
            if (!apellido.isBlank()) cliente.setApellido(apellido);

            System.out.print("Nuevo email (" + cliente.getEmail() + "): ");
            String email = scanner.nextLine();
            if (!email.isBlank()) cliente.setEmail(email);

            System.out.print("Nuevo teléfono (" + cliente.getTelefono() + "): ");
            String telefono = scanner.nextLine();
            if (!telefono.isBlank()) cliente.setTelefono(telefono);

            System.out.print("Nueva dirección (" + cliente.getDireccion() + "): ");
            String direccion = scanner.nextLine();
            if (!direccion.isBlank()) cliente.setDireccion(direccion);

            System.out.print("Nuevo tipo de cliente (" + cliente.getTipoCliente() + "): ");
            String tipo = scanner.nextLine();
            if (!tipo.isBlank()) cliente.setTipoCliente(tipo);

            clienteService.guardar(cliente);
            System.out.println("✔ Cliente actualizado.");
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    private void eliminarCliente() {
        System.out.print("ID del cliente a eliminar: ");
        int id = scanner.nextInt();
        clienteService.eliminar(id);
        System.out.println("✔ Cliente eliminado.");
    }

    private void menuAdministradores() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE ADMINISTRADORES ---");
            System.out.println("1. Crear administrador");
            System.out.println("2. Listar todos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar administrador");
            System.out.println("5. Eliminar administrador");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> crearAdministrador();
                case 2 -> listarAdministradores();
                case 3 -> buscarAdministrador();
                case 4 -> actualizarAdministrador();
                case 5 -> eliminarAdministrador();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void crearAdministrador() {
        scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        System.out.print("Rol (SUPER_ADMIN/ADMIN): ");
        String rol = scanner.nextLine();

        Administrador admin = new Administrador();
        admin.setNombre(nombre);
        admin.setApellido(apellido);
        admin.setEmail(email);
        admin.setTelefono(telefono);
        admin.setDireccion(direccion);
        admin.setContrasena(contrasena);
        admin.setRol(rol);

        administradorService.guardar(admin);
        System.out.println("✔ Administrador guardado exitosamente.");
    }

    private void listarAdministradores() {
        List<Administrador> admins = administradorService.listarTodos();
        if (admins.isEmpty()) {
            System.out.println("No hay administradores registrados.");
        } else {
            admins.forEach(a -> System.out.println(
                "ID: " + a.getIdUsuario() + " | " + a.getNombre() + " " + a.getApellido() +
                " | Rol: " + a.getRol()
            ));
        }
    }

    private void buscarAdministrador() {
        System.out.print("ID del administrador: ");
        int id = scanner.nextInt();
        Optional<Administrador> admin = administradorService.buscarPorId(id);
        if (admin.isPresent()) {
            Administrador a = admin.get();
            System.out.println("ID: " + a.getIdUsuario());
            System.out.println("Nombre: " + a.getNombre() + " " + a.getApellido());
            System.out.println("Email: " + a.getEmail());
            System.out.println("Rol: " + a.getRol());
        } else {
            System.out.println("Administrador no encontrado.");
        }
    }

    private void actualizarAdministrador() {
        System.out.print("ID del administrador a actualizar: ");
        int id = scanner.nextInt();
        Optional<Administrador> opcional = administradorService.buscarPorId(id);
        if (opcional.isPresent()) {
            scanner.nextLine();
            Administrador admin = opcional.get();

            System.out.print("Nuevo nombre (" + admin.getNombre() + "): ");
            String nombre = scanner.nextLine();
            if (!nombre.isBlank()) admin.setNombre(nombre);

            System.out.print("Nuevo rol (" + admin.getRol() + "): ");
            String rol = scanner.nextLine();
            if (!rol.isBlank()) admin.setRol(rol);

            administradorService.guardar(admin);
            System.out.println("✔ Administrador actualizado.");
        } else {
            System.out.println("Administrador no encontrado.");
        }
    }

    private void eliminarAdministrador() {
        System.out.print("ID del administrador a eliminar: ");
        int id = scanner.nextInt();
        administradorService.eliminar(id);
        System.out.println("✔ Administrador eliminado.");
    }

    private void menuProductos() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
            System.out.println("1. Crear producto");
            System.out.println("2. Listar todos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> listarProductos();
                case 3 -> buscarProducto();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void crearProducto() {
        scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setCategoria(categoria);
        producto.setStock(stock);

        productoService.guardar(producto);
        System.out.println("✔ Producto guardado exitosamente.");
    }

    private void listarProductos() {
        List<Producto> productos = productoService.listarTodos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            productos.forEach(p -> System.out.println(
                "ID: " + p.getIdProducto() + " | " + p.getNombre() +
                " | Precio: $" + p.getPrecio() + " | Stock: " + p.getStock() +
                " | Categoría: " + p.getCategoria()
            ));
        }
    }

    private void buscarProducto() {
        System.out.print("ID del producto: ");
        int id = scanner.nextInt();
        Optional<Producto> producto = productoService.buscarPorId(id);
        if (producto.isPresent()) {
            Producto p = producto.get();
            System.out.println("ID: " + p.getIdProducto());
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Descripción: " + p.getDescripcion());
            System.out.println("Precio: $" + p.getPrecio());
            System.out.println("Categoría: " + p.getCategoria());
            System.out.println("Stock: " + p.getStock());
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void actualizarProducto() {
        System.out.print("ID del producto a actualizar: ");
        int id = scanner.nextInt();
        Optional<Producto> opcional = productoService.buscarPorId(id);
        if (opcional.isPresent()) {
            scanner.nextLine();
            Producto producto = opcional.get();

            System.out.print("Nuevo nombre (" + producto.getNombre() + "): ");
            String nombre = scanner.nextLine();
            if (!nombre.isBlank()) producto.setNombre(nombre);

            System.out.print("Nueva descripción (" + producto.getDescripcion() + "): ");
            String descripcion = scanner.nextLine();
            if (!descripcion.isBlank()) producto.setDescripcion(descripcion);

            System.out.print("Nuevo precio (" + producto.getPrecio() + "): ");
            String precioStr = scanner.nextLine();
            if (!precioStr.isBlank()) producto.setPrecio(Double.parseDouble(precioStr));

            System.out.print("Nueva categoría (" + producto.getCategoria() + "): ");
            String categoria = scanner.nextLine();
            if (!categoria.isBlank()) producto.setCategoria(categoria);

            System.out.print("Nuevo stock (" + producto.getStock() + "): ");
            String stockStr = scanner.nextLine();
            if (!stockStr.isBlank()) producto.setStock(Integer.parseInt(stockStr));

            productoService.guardar(producto);
            System.out.println("✔ Producto actualizado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void eliminarProducto() {
        System.out.print("ID del producto a eliminar: ");
        int id = scanner.nextInt();
        productoService.eliminar(id);
        System.out.println("✔ Producto eliminado.");
    }

    private void menuPedidos() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE PEDIDOS ---");
            System.out.println("1. Crear pedido");
            System.out.println("2. Listar todos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> crearPedido();
                case 2 -> listarPedidos();
                case 3 -> buscarPedido();
                case 4 -> actualizarPedido();
                case 5 -> eliminarPedido();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void crearPedido() {
        scanner.nextLine();
        System.out.print("Dirección de envío: ");
        String direccion = scanner.nextLine();
        System.out.print("Estado (Pendiente/Confirmado/Enviado): ");
        String estado = scanner.nextLine();
        System.out.print("ID del cliente: ");
        int idCliente = scanner.nextInt();

        Optional<Cliente> cliente = clienteService.buscarPorId(idCliente);
        if (cliente.isEmpty()) {
            System.out.println("Cliente no encontrado. Pedido no creado.");
            return;
        }

        Pedido pedido = new Pedido();
        pedido.setDireccionEnvio(direccion);
        pedido.setEstado(estado);
        pedido.setCliente(cliente.get());

        pedidoService.guardar(pedido);
        System.out.println("✔ Pedido guardado exitosamente.");
    }

    private void listarPedidos() {
        List<Pedido> pedidos = pedidoService.listarTodos();
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
        } else {
            pedidos.forEach(p -> System.out.println(
                "ID: " + p.getIdPedido() +
                " | Dirección: " + p.getDireccionEnvio() +
                " | Estado: " + p.getEstado() +
                " | Cliente ID: " + p.getCliente().getIdUsuario()
            ));
        }
    }

    private void buscarPedido() {
        System.out.print("ID del pedido: ");
        int id = scanner.nextInt();
        Optional<Pedido> pedido = pedidoService.buscarPorId(id);
        if (pedido.isPresent()) {
            Pedido p = pedido.get();
            System.out.println("ID: " + p.getIdPedido());
            System.out.println("Dirección: " + p.getDireccionEnvio());
            System.out.println("Estado: " + p.getEstado());
            System.out.println("Cliente: " + p.getCliente().getNombre() + " " + p.getCliente().getApellido());
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }

    private void actualizarPedido() {
        System.out.print("ID del pedido a actualizar: ");
        int id = scanner.nextInt();
        Optional<Pedido> opcional = pedidoService.buscarPorId(id);
        if (opcional.isPresent()) {
            scanner.nextLine();
            Pedido pedido = opcional.get();

            System.out.print("Nueva dirección de envío (" + pedido.getDireccionEnvio() + "): ");
            String direccion = scanner.nextLine();
            if (!direccion.isBlank()) pedido.setDireccionEnvio(direccion);

            System.out.print("Nuevo estado (" + pedido.getEstado() + "): ");
            String estado = scanner.nextLine();
            if (!estado.isBlank()) pedido.setEstado(estado);

            pedidoService.guardar(pedido);
            System.out.println("✔ Pedido actualizado.");
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }

    private void eliminarPedido() {
        System.out.print("ID del pedido a eliminar: ");
        int id = scanner.nextInt();
        pedidoService.eliminar(id);
        System.out.println("✔ Pedido eliminado.");
    }
}