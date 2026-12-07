/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.media;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class MediaPublicationTest {
    @Test public void coalescesUpdatesForSameOwner() {
        MediaPublication publication = new MediaPublication();
        Object owner = new Object();
        assertTrue(publication.offer(owner, new byte[]{1}));
        assertFalse(publication.offer(owner, new byte[]{2}));
        assertArrayEquals(new byte[]{2}, publication.take(owner));
        assertNull(publication.take(owner));
    }

    @Test public void cancelClearsPendingState() {
        MediaPublication publication = new MediaPublication();
        Object owner = new Object();
        publication.offer(owner, new byte[]{1});
        publication.cancel(owner);
        assertNull(publication.take(owner));
    }
}