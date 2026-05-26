package ch.hsr.geohash.util;

import ch.hsr.geohash.GeoHash;
import ch.hsr.geohash.util.TwoGeoHashBoundingBox;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Iterate over all of the values within a bounding box at a particular
 * resolution
 */
public class BoundingBoxGeoHashIterator implements Iterator<GeoHash> {

    private TwoGeoHashBoundingBox boundingBox;

    private GeoHash current;

    public BoundingBoxGeoHashIterator(TwoGeoHashBoundingBox bbox) {
        boundingBox = bbox;
        current = bbox.getSouthWestCorner();
    }

    public TwoGeoHashBoundingBox getBoundingBox() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GeoHash next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
