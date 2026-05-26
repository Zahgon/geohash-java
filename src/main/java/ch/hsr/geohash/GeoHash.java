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
import java.util.Arrays;

@SuppressWarnings("javadoc")
public final class GeoHash implements Comparable<GeoHash>, Serializable {

    public static final int MAX_BIT_PRECISION = 64;

    public static final int MAX_CHARACTER_PRECISION = 12;

    private static final long serialVersionUID = -8553214249630252175L;

    private static final int[] BITS = { 16, 8, 4, 2, 1 };

    private static final int BASE32_BITS = 5;

    public static final long FIRST_BIT_FLAGGED = 0x8000000000000000l;

    private static final char[] base32 = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };

    private static final int[] decodeArray = new int['z' + 1];

    static {
        Arrays.fill(decodeArray, -1);
        int sz = base32.length;
        for (int i = 0; i < sz; i++) {
            decodeArray[base32[i]] = i;
        }
    }

    protected long bits = 0;

    private WGS84Point point;

    private BoundingBox boundingBox;

    protected byte significantBits = 0;

    protected GeoHash() {
    }

    /**
     * This method uses the given number of characters as the desired precision
     * value. The hash can only be 64bits long, thus a maximum precision of 12
     * characters can be achieved.
     */
    public static GeoHash withCharacterPrecision(double latitude, double longitude, int numberOfCharacters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * create a new {@link GeoHash} with the given number of bits accuracy. This
     * at the same time defines this hash's bounding box.
     */
    public static GeoHash withBitPrecision(double latitude, double longitude, int numberOfBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeoHash fromBinaryString(String binaryString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * build a new {@link GeoHash} from a base32-encoded {@link String}.<br>
     * This will also set up the hashes bounding box and other values, so it can
     * also be used with functions like within().
     */
    public static GeoHash fromGeohashString(String geohash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeoHash fromLongValue(long hashVal, int significantBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method uses the given number of characters as the desired precision
     * value. The hash can only be 64bits long, thus a maximum precision of 12
     * characters can be achieved.
     */
    public static String geoHashStringWithCharacterPrecision(double latitude, double longitude, int numberOfCharacters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeoHash(double latitude, double longitude, int desiredPrecision) {
        point = new WGS84Point(latitude, longitude);
        desiredPrecision = Math.min(desiredPrecision, MAX_BIT_PRECISION);
        boolean isEvenBit = true;
        double[] latitudeRange = { -90, 90 };
        double[] longitudeRange = { -180, 180 };
        while (significantBits < desiredPrecision) {
            if (isEvenBit) {
                divideRangeEncode(longitude, longitudeRange);
            } else {
                divideRangeEncode(latitude, latitudeRange);
            }
            isEvenBit = !isEvenBit;
        }
        setBoundingBox(this, latitudeRange, longitudeRange);
        bits <<= (MAX_BIT_PRECISION - desiredPrecision);
    }

    private static void setBoundingBox(GeoHash hash, double[] latitudeRange, double[] longitudeRange) {
        hash.boundingBox = new BoundingBox(latitudeRange[0], latitudeRange[1], longitudeRange[0], longitudeRange[1]);
    }

    public GeoHash next(int step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash prev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long ord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the number of characters that represent this hash.
     *
     * @throws IllegalStateException
     *             when the hash cannot be encoded in base32, i.e. when the
     *             precision is not a multiple of 5.
     */
    public int getCharacterPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeoHash fromOrd(long ord, int significantBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Counts the number of geohashes contained between the two (ie how many
     * times next() is called to increment from one to two) This value depends
     * on the number of significant bits.
     *
     * @param one
     * @param two
     * @return number of steps
     */
    public static long stepsBetween(GeoHash one, GeoHash two) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void divideRangeEncode(double value, double[] range) {
        double mid = (range[0] + range[1]) / 2;
        if (value >= mid) {
            addOnBitToEnd();
            range[0] = mid;
        } else {
            addOffBitToEnd();
            range[1] = mid;
        }
    }

    private static void divideRangeDecode(GeoHash hash, double[] range, boolean b) {
        double mid = (range[0] + range[1]) / 2;
        if (b) {
            hash.addOnBitToEnd();
            range[0] = mid;
        } else {
            hash.addOffBitToEnd();
            range[1] = mid;
        }
    }

    /**
     * returns the 8 adjacent hashes for this one. They are in the following
     * order:<br>
     * N, NE, E, SE, S, SW, W, NW
     */
    public GeoHash[] getAdjacent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * how many significant bits are there in this {@link GeoHash}?
     */
    public int significantBits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get the base32 string for this {@link GeoHash}.<br>
     * this method only makes sense, if this hash has a multiple of 5
     * significant bits.
     *
     * @throws IllegalStateException
     *             when the number of significant bits is not a multiple of 5.
     */
    public String toBase32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * returns true iff this is within the given geohash bounding box.
     */
    public boolean within(GeoHash boundingBox) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * find out if the given point lies within this hashes bounding box.<br>
     * <i>Note: this operation checks the bounding boxes coordinates, i.e. does
     * not use the {@link GeoHash}s special abilities.s</i>
     */
    public boolean contains(WGS84Point point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * returns the {@link WGS84Point} that was originally used to set up this.<br>
     * If it was built from a base32-{@link String}, this is the center point of
     * the bounding box.
     */
    public WGS84Point getOriginatingPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * return the center of this {@link GeoHash}s bounding box. this is rarely
     * the same point that was used to build the hash.
     */
    // TODO: make sure this method works as intented for corner cases!
    public WGS84Point getBoundingBoxCenter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoundingBox getBoundingBox() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean enclosesCircleAroundPoint(WGS84Point point, double radius) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GeoHash recombineLatLonBitsToHash(long[] latBits, long[] lonBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getNorthernNeighbour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getSouthernNeighbour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getEasternNeighbour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getWesternNeighbour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long[] getRightAlignedLatitudeBits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long[] getRightAlignedLongitudeBits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long extractEverySecondBit(long copyOfBits, int numberOfBits) {
        long value = 0;
        for (int i = 0; i < numberOfBits; i++) {
            if ((copyOfBits & FIRST_BIT_FLAGGED) == FIRST_BIT_FLAGGED) {
                value |= 0x1;
            }
            value <<= 1;
            copyOfBits <<= 2;
        }
        value >>>= 1;
        return value;
    }

    protected int[] getNumberOfLatLonBits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void addOnBitToEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void addOffBitToEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String padLeft(String s, int n, String pad) {
        return String.format("%" + n + "s", s).replace(" ", pad);
    }

    public String toBinaryString() {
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

    /**
     * return a long mask for this hashes significant bits.
     */
    private long mask() {
        if (significantBits == 0) {
            return 0;
        } else {
            long value = FIRST_BIT_FLAGGED;
            value >>= (significantBits - 1);
            return value;
        }
    }

    private long maskLastNBits(long value, long n) {
        long mask = 0xffffffffffffffffl;
        mask >>>= (MAX_BIT_PRECISION - n);
        return value & mask;
    }

    @Override
    public int compareTo(GeoHash o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
