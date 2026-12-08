package utils.geometry;

public class Translation {
    private double x;
    private double y;
    private double distance;
    private Rotation angle;

    public Translation(double x, double y) {
        this.x = x;
        this.y = y;
        this.distance = Math.hypot(x, y);
        this.angle = new Rotation(Math.atan2(y, x));
    }

    public Translation(double distance, Rotation angle) {
        this.x = distance * Math.cos(angle.getRadians());
        this.y = distance * Math.sin(angle.getRadians());
        this.distance = distance;
        this.angle = angle;
    }

    /**
     * Get the x component of the vector.
     * 
     * @return double - the x component of the vector
     */
    public double getX() {
        return x;
    }

    /**
     * Get the y component of the vector.
     * 
     * @return double - the y component of the vector
     */
    public double getY() {
        return y;
    }

    /**
     * Get the distance of the vector.
     * 
     * @return double - the distance of the vector
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Get the angle of the vector.
     * 
     * @return Angle - the angle of the vector
     */
    public Rotation getAngle() {
        return angle;
    }

    /**
     * Set the x component of the vector.
     * 
     * @param x - the new x component of the vector
     */
    public Translation setX(double x) {
        return new Translation(x, this.y);
    }

    /**
     * Set the y component of the vector.
     * 
     * @param y - the new y component of the vector
     */
    public Translation setY(double y) {
        return new Translation(this.x, y);
    }

    /**
     * Set the distance of the vector.
     * 
     * @param distance - the new distance of the vector
     */
    public Translation setDistance(double distance) {
        return new Translation(distance, this.angle);
    }

    /**
     * Set the angle of the vector.
     * 
     * @param angle - the new angle of the vector
     */
    public Translation setAngle(Rotation angle) {
        return new Translation(this.distance, angle);
    }

    /**
     * Set the angle of the vector.
     * 
     * @param angle - the new angle of the vector
     */
    public Translation setAngle(double angle) {
        return setAngle(new Rotation(angle));
    }

    /**
     * Add another vector to this vector.
     * 
     * @param other - the vector to add
     */
    public Translation plus(Translation other) {
        return new Translation(other.getX() + this.x, other.getY() + this.y);
    }

    /**
     * Subtract another vector from this vector.
     * 
     * @param other - the vector to subtract
     */
    public Translation minus(Translation other) {
        return new Translation(this.x - other.getX(), this.y - other.getY());
    }

    /**
     * Multiply the vector by a scalar.
     * 
     * @param scalar - the scalar to multiply the vector by
     */
    public Translation mult(double scalar) {
        return new Translation(scalar * this.distance, this.angle);
    }

    /**
     * Divide the vector by a scalar.
     * 
     * @param scalar - the scalar to divide the vector by
     */
    public Translation divide(double scalar) {
        return new Translation(scalar * this.distance, this.angle);
    }

    /**
     * Rotate the vector by a certain angle.
     * 
     * @param delta - the angle to rotate the vector by
     */
    public Translation rotate(Rotation delta) {
        return rotate(delta.getRadians());
    }

    /**
     * Rotate the vector by a certain angle.
     * 
     * @param delta - the angle to rotate the vector by
     */
    public Translation rotate(double delta) {
        return new Translation(distance, angle.rotate(delta));
    }

    /**
     * Return a string representation of the vector.
     * 
     * @return String - the string representation of the vector
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [x=" + x + ", y=" + y + "]";
    }
}