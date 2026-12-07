/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.media;

import org.microg.gms.wearable.databundle.DataBundle;
import org.microg.gms.wearable.databundle.DataBundleEntry;

import java.io.IOException;

/** Parses Wear OS media control commands sent over the Data Layer (DataBundle payload). */
public final class MediaCommandParser {
    private MediaCommandParser() {}

    public enum Command { PLAY, PAUSE, NEXT, PREVIOUS, VOLUME_UP, VOLUME_DOWN }

    public static Command parse(byte[] payload) {
        if (payload == null || payload.length == 0 || payload.length > 256) return null;
        final String value;
        try {
            String found = null;
            for (DataBundleEntry entry : DataBundle.ADAPTER.decode(payload).entries) {
                if (!"command".equals(entry.key) || entry.typedValue == null
                        || entry.typedValue.type == null || entry.typedValue.type != 2
                        || entry.typedValue.value == null) continue;
                if (found != null) return null;
                found = entry.typedValue.value.stringVal;
            }
            value = found;
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (value == null) return null;
        switch (value) {
            case "play": return Command.PLAY;
            case "pause": return Command.PAUSE;
            case "next": return Command.NEXT;
            case "previous": return Command.PREVIOUS;
            case "volume_up":
            case "volumeup":
            case "volume_up_pressed":
                return Command.VOLUME_UP;
            case "volume_down":
            case "volumedown":
            case "volume_down_pressed":
                return Command.VOLUME_DOWN;
            default: return null;
        }
    }
}