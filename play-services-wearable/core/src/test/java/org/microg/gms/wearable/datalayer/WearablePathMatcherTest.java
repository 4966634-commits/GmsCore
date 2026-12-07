/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.datalayer;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class WearablePathMatcherTest {
    @Test public void literalPathMatch() {
        assertTrue(WearablePathMatcher.pathMatches("/sleep/track", WearablePathMatcher.FILTER_PATTERN_LITERAL,
                "/sleep/track"));
        assertFalse(WearablePathMatcher.pathMatches("/sleep/track", WearablePathMatcher.FILTER_PATTERN_LITERAL,
                "/sleep/other"));
    }

    @Test public void prefixPathMatch() {
        assertTrue(WearablePathMatcher.pathMatches("/sleep/", WearablePathMatcher.FILTER_PATTERN_PREFIX,
                "/sleep/track"));
        assertTrue(WearablePathMatcher.pathMatches("/sleep", WearablePathMatcher.FILTER_PATTERN_PREFIX,
                "/sleep/track"));
        assertFalse(WearablePathMatcher.pathMatches("/sleep", WearablePathMatcher.FILTER_PATTERN_PREFIX,
                "/snore/track"));
    }

    /** Sleep as Android WearMessageClientService: wear://* pathPrefix /sleep */
    @Test public void sleepAsAndroidMessagePrefix() {
        assertTrue(WearablePathMatcher.pathMatches("/sleep", WearablePathMatcher.FILTER_PATTERN_PREFIX,
                "/sleep/startTrack"));
        assertTrue(WearablePathMatcher.pathMatches("/sleep/", WearablePathMatcher.FILTER_PATTERN_PREFIX,
                "/sleep/startTrack"));
    }

    @Test public void emptyFilterMatchesAnyPath() {
        assertTrue(WearablePathMatcher.pathMatches(null, WearablePathMatcher.FILTER_PATTERN_PREFIX, "/any"));
        assertTrue(WearablePathMatcher.pathMatches("", WearablePathMatcher.FILTER_PATTERN_PREFIX, "/any"));
    }
}