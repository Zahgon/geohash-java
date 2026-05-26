/*
 * Copyright 2010, Silvio Heuberger @ IFS www.ifs.hsr.ch
 *
 * This code is release under the Apache License 2.0.
 * You should have received a copy of the license
 * in the LICENSE file. If you have not, see
 * http://www.apache.org/licenses/LICENSE-2.0
 */
package ch.hsr.geohash;

import java.io.Serializable;
import ch.hsr.geohash.util.DoubleUtil;

public class BoundingBox implements Serializable {

    private static final long serialVersionUID = -7145192134410261076L;

    private double southLatitude;

    private double northLatitude;

    private double westLongitude;

    private double eastLongitude;

    private boolean intersects180Meridian;

    /**
     * create a bounding box defined by two coordinates
     */
    public BoundingBox(WGS84Point southWestCorner, WGS84Point northEastCorner) {
        this(southWestCorner.getLatitude(), northEastCorner.getLatitude(), southWestCorner.getLongitude(), northEastCorner.getLongitude());
    }

    /**
     * Create a bounding box with the specified latitudes and longitudes. This constructor takes the order of the points into account.
     *
     * @param northLatitude
     * @param southLatitude
     * @param westLongitude
     * @param eastLongitude
     *
     * @throws IllegalArgumentException
     *             When the defined BoundingBox would go over one of the poles. This kind of box is not supported.
     */
    public BoundingBox(double southLatitude, double northLatitude, double westLongitude, double eastLongitude) {
        if (southLatitude > northLatitude)
            throw new IllegalArgumentException("The southLatitude must not be greater than the northLatitude");
        if (Math.abs(southLatitude) > 90 || Math.abs(northLatitude) > 90 || Math.abs(westLongitude) > 180 || Math.abs(eastLongitude) > 180) {
            throw new IllegalArgumentException("The supplied coordinates are out of range.");
        }
        this.northLatitude = northLatitude;
        this.westLongitude = westLongitude;
        this.southLatitude = southLatitude;
        this.eastLongitude = eastLongitude;
        intersects180Meridian = eastLongitude < westLongitude;
    }

    /**
     * Clone constructor
     *
     * @param that
     */
    public BoundingBox(BoundingBox that) {
        this(that.southLatitude, that.northLatitude, that.westLongitude, that.eastLongitude);
    }

    /**
     * Returns the NorthWestCorner of this BoundingBox as a new Point.
     *
     * @return
     */
    public WGS84Point getNorthWestCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the NorthEastCorner of this BoundingBox as a new Point.
     *
     * @return
     */
    public WGS84Point getNorthEastCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the SouthEastCorner of this BoundingBox as a new Point.
     *
     * @return
     */
    public WGS84Point getSouthEastCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the SouthWestCorner of this BoundingBox as a new Point.
     *
     * @return
     */
    public WGS84Point getSouthWestCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the size of the bounding box in degrees of latitude. The value returned will always be positive.
     *
     * @return
     */
    public double getLatitudeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the size of the bounding box in degrees of longitude. The value returned will always be positive.
     *
     * @return
     */
    public double getLongitudeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int hashCode(double x) {
        long f = Double.doubleToLongBits(x);
        return (int) (f ^ (f >>> 32));
    }

    public boolean contains(WGS84Point point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects(BoundingBox other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WGS84Point getCenter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Expands this bounding box to include the provided point. The expansion is done in the direction with the minimal distance. If both distances are the same it'll expand
     * in east direction. It will not cross poles, but it will cross the 180-Meridian, if thats the shortest distance.<br>
     *
     * @param point The point to include
     */
    public void expandToInclude(WGS84Point point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Expands this bounding box to include the provided bounding box. The expansion is done in the direction with the minimal distance. If both distances are the same it'll expand
     * in east direction. It will not cross poles, but it will cross the 180-Meridian, if thats the shortest distance.<br>
     * If a precise specification of the northEast and southWest points is needed, please create a new bounding box where you can specify the points separately.
     *
     * @param other
     */
    public void expandToInclude(BoundingBox other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean containsLatitude(double latitude) {
        return latitude >= southLatitude && latitude <= northLatitude;
    }

    private boolean containsLongitude(double longitude) {
        if (intersects180Meridian) {
            return longitude <= eastLongitude || longitude >= westLongitude;
        } else {
            return longitude >= westLongitude && longitude <= eastLongitude;
        }
    }

    public double getEastLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWestLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getNorthLatitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getSouthLatitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean intersects180Meridian() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
