drop database if exists sistemaventas;
create database sistemaventas;
use sistemaventas;

create table Clientes (
    dpi_cliente int primary key,
    nombre_cliente varchar(50),
    apellido_cliente varchar(50),
    direccion varchar(100),
    estado boolean 
);

create table Usuarios (
    codigo_usuario int primary key auto_increment,
    username varchar(100),
    password varchar(255), 
    email varchar(60) unique,
    rol varchar(45),
    estado boolean 
);

create table Productos (
    codigo_producto int primary key auto_increment,
    nombre_producto varchar(60),
    precio decimal(10,2),
    stock int,
    estado boolean 
);

create table Ventas (
    codigo_venta int primary key auto_increment,
    fecha_venta date,
    total decimal(10,2),
    estado boolean, 
    clientes_dpi_cliente int,
    usuarios_codigo_usuario int,
    foreign key (clientes_dpi_cliente) references Clientes(dpi_cliente),
    foreign key (usuarios_codigo_usuario) references Usuarios(codigo_usuario)
);

create table DetalleVenta (
    codigo_detalle_venta int primary key auto_increment,
    cantidad int,
    precio_unitario decimal(10,2),
    subtotal decimal(10,2),
    productos_codigo_producto int,
    ventas_codigo_venta int,
    foreign key (productos_codigo_producto) references Productos(codigo_producto),
    foreign key (ventas_codigo_venta) references Ventas(codigo_venta)
);


select * from Usuarios;