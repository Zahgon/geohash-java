/*
 * Copyright 2010, Silvio Heuberger @ IFS www.ifs.hsr.ch
 *
 * This code is release under the Apache License 2.0.
 * You should have received a copy of the license
 * in the LICENSE file. If you have not, see
 * http://www.apache.org/licenses/LICENSE-2.0
 */
package ch.hsr.geohash.util;

import ch.hsr.geohash.BoundingBox;

public class GeoHashSizeTable {

    private static final int NUM_BITS = 64;

    private static final double[] dLat = new double[NUM_BITS];

    private static final double[] dLon = new double[NUM_BITS];

    static {
        for (int i = 0; i < NUM_BITS; i++) {
            dLat[i] = dLat(i);
            dLon[i] = dLon(i);
        }
    }

    protected static final double dLat(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static final double dLon(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int numberOfBitsForOverlappingGeoHash(BoundingBox boundingBox) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
