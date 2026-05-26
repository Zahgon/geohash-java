/*
 * Copyright 2010, Silvio Heuberger @ IFS www.ifs.hsr.ch
 *
 * This code is release under the Apache License 2.0.
 * You should have received a copy of the license
 * in the LICENSE file. If you have not, see
 * http://www.apache.org/licenses/LICENSE-2.0
 */
package ch.hsr.geohash.util;

import ch.hsr.geohash.WGS84Point;

/**
 * Ecapsulates Vincety's geodesy algorithm .
 */
public class VincentyGeodesy {

    static final double equatorRadius = 6378137, poleRadius = 6356752.3142, f = 1 / 298.257223563;

    public static final double degToRad = 0.0174532925199433;

    static final double equatorRadiusSquared = equatorRadius * equatorRadius, poleRadiusSquared = poleRadius * poleRadius;

    public static final double EPSILON = 1e-12;

    /**
     * returns the {@link WGS84Point} that is in the given direction at the
     * following distance of the given point.<br>
     * Uses Vincenty's formula and the WGS84 ellipsoid.
     *
     * @param bearingInDegrees
     *            : must be within 0 and 360
     * @param point : where to start
     * @param distanceInMeters: How far to move in the given direction
     */
    public static WGS84Point moveInDirection(WGS84Point point, double bearingInDegrees, double distanceInMeters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double distanceInMeters(WGS84Point foo, WGS84Point bar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
