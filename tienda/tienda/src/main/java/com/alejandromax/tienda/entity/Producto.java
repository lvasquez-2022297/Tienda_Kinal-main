    package com.alejandromax.tienda.entity;

    import jakarta.persistence.*;

    @Entity
    @Table(name = "productos")
    public class Producto {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "codigo_producto")
        private Integer codigoProducto;

        @Column(name = "nombre_producto", length = 60)
        private String nombreProducto;

        private Double precio;
        private Integer stock;
        private Boolean estado;


        public Integer getCodigoProducto() {
            return codigoProducto;
        }

        public void setCodigoProducto(Integer codigoProducto) {
            this.codigoProducto = codigoProducto;
        }

        public String getNombreProducto() {
            return nombreProducto;
        }

        public void setNombreProducto(String nombreProducto) {
            this.nombreProducto = nombreProducto;
        }

        public Double getPrecio() {
            return precio;
        }

        public void setPrecio(Double precio) {
            this.precio = precio;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

        public Boolean getEstado() {
            return estado;
        }

        public void setEstado(Boolean estado) {
            this.estado = estado;
        }
    }