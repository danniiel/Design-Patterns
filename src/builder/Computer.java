package builder;

public class Computer {

    private String procesador;
    private int ram;
    private String almacenamiento;
    private String gpu;
    private String so;
    private int precio;

    private Computer(Builder builder) {
        this.procesador = builder.procesador;
        this.ram = builder.ram;
        this.almacenamiento = builder.almacenamiento;
        this.gpu = builder.gpu;
        this.so = builder.so;
        this.precio = builder.precio;
    }

    @Override
    public String toString() {
        return "Computadora{" +
                "procesador='" + procesador + '\'' +
                ", ram='" + ram + '\'' +
                ", almacenamiento='" + almacenamiento + '\'' +
                ", gpu='" + gpu + '\'' +
                ", so='" + so + '\'' +
                ", precio='" + precio + '\'' +
                '}';
    }

    public static class Builder {
        private String procesador;
        private int ram;
        private String almacenamiento = "1TB SSD";
        private String gpu = "NVidia RTX 5090";
        private String so = "Linux Omarchi";
        private int precio = 15000000;

        public Builder procesador(String procesador) {
            this.procesador = procesador;
            return this;
        }

        public Builder ram(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder almacenamiento(String almacenamiento) {
            this.almacenamiento = almacenamiento;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder so(String so) {
            this.so = so;
            return this;
        }

        public Builder precio(int precio) {
            this.precio = precio;
            return this;
        }

        public Computer build() {
            if (procesador == null || procesador.isEmpty()) {
                throw new IllegalStateException("El procesador es obligatorio");
            }
            if (ram <= 0) {
                throw new IllegalStateException("La RAM es obligatoria");
            }
            return new Computer(this); // ← aquí sí puede llamar al constructor privado
        }

    }

}




