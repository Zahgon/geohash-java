package ch.hsr.geohash.util;

import ch.hsr.geohash.BoundingBox;
import ch.hsr.geohash.GeoHash;

/**
 * Created by IntelliJ IDEA. User: kevin Date: Jan 17, 2011 Time: 12:03:47 PM
 */
public class TwoGeoHashBoundingBox {

    private BoundingBox boundingBox;

    private GeoHash southWestCorner;

    private GeoHash northEastCorner;

    public static TwoGeoHashBoundingBox withCharacterPrecision(BoundingBox bbox, int numberOfCharacters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TwoGeoHashBoundingBox withBitPrecision(BoundingBox bbox, int numberOfBits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TwoGeoHashBoundingBox(GeoHash southWestCorner, GeoHash northEastCorner) {
        if (southWestCorner.significantBits() != northEastCorner.significantBits()) {
            throw new IllegalArgumentException("Does it make sense to iterate between hashes that have different precisions?");
        }
        this.southWestCorner = GeoHash.fromLongValue(southWestCorner.longValue(), southWestCorner.significantBits());
        this.northEastCorner = GeoHash.fromLongValue(northEastCorner.longValue(), northEastCorner.significantBits());
        boundingBox = new BoundingBox(southWestCorner.getBoundingBox().getSouthLatitude(), northEastCorner.getBoundingBox().getNorthLatitude(), southWestCorner.getBoundingBox().getWestLongitude(), northEastCorner.getBoundingBox().getEastLongitude());
    }

    public BoundingBox getBoundingBox() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getSouthWestCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoHash getNorthEastCorner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toBase32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
