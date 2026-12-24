public class Variables {
    
    private Float a;        //declaracion de variables, son nulos xq son privados
    private Float b;

    public Variables(Float a, Float b) {
        this.a = a;
        this.b = b;
    }

    public Variables(){}
    
    public Float getA() {
        return this.a;
    }

    public Float getB() {
        return this.b;
    }

    public Float suma() {
        return this.a + this.b;
    }
    
    public Float resta() {
        return this.a - this.b;
    }

        public Float multiplicacion() {
        return this.a * this.b;
    }

        public Float division() {
        if (this.b != 0) {
            return this.a / this.b;
        } else {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
    }
}
