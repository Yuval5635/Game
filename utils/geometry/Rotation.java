package utils.geometry;

public class Rotation {

    public static final Rotation PI = new Rotation(Math.PI);
    public static final Rotation ZERO = new Rotation(0);

    /**
     * Convert degrees to radians.
     * 
     * @param degrees - the angle in degrees
     * @return double - the angle in radians
     */
    public static double toRadians(double degrees) {
        return degrees * (Math.PI / 180);
    }

    /**
     * Convert radians to degrees.
     * 
     * @param radians - the angle in radians
     * @return double - the angle in degrees
     */
    public static double toDegrees(double radians) {
        return radians * (180 / Math.PI);
    }

    /**
     * Normalize an angle to be within the range of -π to π.
     * 
     * @param angle - the angle to normalize
     * @return double - the normalized angle
     */
    public static double normalize(double angle) {
        return (angle % (2 * Math.PI)) - Math.PI;
    }

    private double angle;

    public Rotation(double angle) {
        this.angle = normalize(angle);
    }

    /**
     * Get the angle in radians.
     * 
     * @return double - the angle in radians
     */
    public double getRadians() {
        return this.angle;
    }

    public double getDegrees() {
        return toDegrees(angle);
    }

    /**
     * Set the angle in radians.
     * 
     * @param angle - the new angle in radians
     */
    public Rotation setAngle(double angle) {
        return new Rotation(angle);
    }

    /**
     * Rotate the angle by a given amount.
     * 
     * @param delta - the amount to rotate by
     */
    public Rotation rotate(double delta) {
        return new Rotation(this.angle + delta);
    }

    /**
     * Rotate the angle by a given angle.
     * 
     * @param delta - the angle to rotate by
     */
    public Rotation rotate(Rotation delta) {
        return new Rotation(this.angle + delta.getRadians());
    }

    /**
     * Scale the angle by a given factor.
     * 
     * @param factor - the factor to scale by
     */
    public Rotation times(double factor) {
        return new Rotation(this.angle * factor);
    }

    /**
     * Divide the angle by a given factor.
     * 
     * @param factor - the factor to divide by
     */
    public Rotation divide(double factor) {
        return new Rotation(this.angle / factor);
    }

    /**
     * Return a string representation of the angle.
     * 
     * @return String - the string representation of the angle
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [angle=" + angle + "]";
    }
}