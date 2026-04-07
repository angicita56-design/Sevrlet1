package Dominio;


    public class Cliente {
        private int idcliente;
        private String nombre;
        private String telefono;
        private String direccion;
        private String email;

        public Cliente(int idcliente, String nombre, String telefono, String direccion, String email) {
            this.idcliente = idcliente;
            this.nombre = nombre;
            this.telefono = telefono;
            this.direccion = direccion;
            this.email = email;


    }

        public Cliente(int id_cliente) {
            this.idcliente = id_cliente;
        }

        public int getId_cliente() {
            return idcliente;
        }

        public void setId_cliente(int id_cliente) {
            this.idcliente = id_cliente;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getTelefono() {
            return telefono;
        }

        public void setTelefono(String telefono) {
            this.telefono = telefono;
        }

        public String getDireccion() {
            return direccion;
        }

        public void setDireccion(String direccion) {
            this.direccion = direccion;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }


