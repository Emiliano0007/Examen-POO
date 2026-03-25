public class Punto {
    public double rad;
    public double angGrad;

    public Punto(double rad, double angGrad) {
        this.rad = rad;
        this.angGrad = angGrad;
    }

    public Punto() {
        this.rad = 1;
        this.angGrad = 0;
    }

    public double[] convertirACoordenadasRectangulares() { 
        double angRad = Math.toRadians(angGrad);
        double x = rad * Math.cos(angRad); 
        double y = rad * Math.sin(angRad);
        return new double[]{x, y};
    }

    public String detCuadrante() {
        double[] coord = convertirACoordenadasRectangulares();
        double x = coord[0];
        double y = coord[1];

        if (x > 0 && y > 0) {
            return "Primer cuadrante";
        } else if (x < 0 && y > 0) {
            return "Segundo cuadrante";
        } else if (x < 0 && y < 0) {
            return "Tercer cuadrante";
        } else if (x > 0 && y < 0) {
            return "Cuarto cuadrante";
        } else if (x == 0 && y != 0) {
            return "Eje Y";
        } else if (y == 0 && x != 0) {
            return "Eje X";
        } else {
            return "Origen";
        }
    }

    public String toString() {
        return "Punto en coordenadas polares [Radio: " + rad + ", Angulo (grados): " + angGrad + "]";
    }

}



