package Records;

public record Vector(double x, double y) {

    public Vector {
        if (Double.isNaN(x) || Double.isNaN(y)) {
            throw new IllegalArgumentException("Vector components must be real numbers");
        }
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public Vector normalized() {
        double len = length();
        if (len == 0) return this;
        return new Vector(x / len, y / len);
    }

    public Vector add(Vector other) {
        return new Vector(x + other.x, y + other.y);
    }

    public Vector subtract(Vector other) {
        return new Vector(x - other.x, y - other.y);
    }

    public Vector scale(double factor) {
        return new Vector(x * factor, y * factor);
    }

    public double dot(Vector other) {
        return x * other.x + y * other.y;
    }

    public double distanceTo(Vector other) {
        double dx = x - other.x;
        double dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
