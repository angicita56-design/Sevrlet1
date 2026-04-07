package Dominio;
import java.util.Date;


    public class Envios {
        private int id_envio;
        private Date fecha_envio;
        private String origen;
        private String destino;
        private int id_cliente;
        private int id_conductor;
        private int id_vehiculo;
        private String estado;

        public Envios(int id_envio, Date fecha_envio, String origen, String destino, int id_cliente, int id_conductor, int id_vehiculo, String estado) {
            this.id_envio = id_envio;
            this.fecha_envio = fecha_envio;
            this.origen = origen;
            this.destino = destino;
            this.id_cliente = id_cliente;
            this.id_conductor = id_conductor;
            this.id_vehiculo = id_vehiculo;
            this.estado = estado;
        }

        public Envios(int id_envio) {
            this.id_envio = id_envio;
        }

        public int getId_envio() {
            return id_envio;
        }

        public void setId_envio(int id_envio) {
            this.id_envio = id_envio;
        }

        public Date getFecha_envio() {
            return fecha_envio;
        }

        public void setFecha_envio(Date fecha_envio) {
            this.fecha_envio = fecha_envio;
        }

        public String getOrigen() {
            return origen;
        }

        public void setOrigen(String origen) {
            this.origen = origen;
        }

        public String getDestino() {
            return destino;
        }

        public void setDestino(String destino) {
            this.destino = destino;
        }

        public int getId_cliente() {
            return id_cliente;
        }

        public void setId_cliente(int id_cliente) {
            this.id_cliente = id_cliente;
        }

        public int getId_conductor() {
            return id_conductor;
        }

        public void setId_conductor(int id_conductor) {
            this.id_conductor = id_conductor;
        }

        public int getId_vehiculo() {
            return id_vehiculo;
        }

        public void setId_vehiculo(int id_vehiculo) {
            this.id_vehiculo = id_vehiculo;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }
    }






