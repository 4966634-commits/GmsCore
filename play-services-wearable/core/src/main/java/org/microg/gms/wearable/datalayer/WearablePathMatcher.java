/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.datalayer;

import android.net.Uri;
import android.text.TextUtils;

/** Path/host matching for Wear data-item and listener URI filters (prefix and literal). */
public final class WearablePathMatcher {
    public static final int FILTER_PATTERN_LITERAL = 2;
    public static final int FILTER_PATTERN_PREFIX = 3;

    private WearablePathMatcher() {}

    public static boolean matches(Uri filterUri, int filterType, Uri eventUri) {
        if (filterUri == null || eventUri == null) return false;
        if (!schemeMatches(filterUri, eventUri)) return false;

        String filterHost = filterUri.getAuthority();
        if (!TextUtils.isEmpty(filterHost)
                && !filterHost.equals(eventUri.getAuthority())
                && !"*".equals(filterHost)) {
            return false;
        }

        return pathMatches(filterUri.getPath(), filterType, eventUri.getPath());
    }

    public static boolean pathMatches(String filterPath, int filterType, String path) {
        if (filterPath == null || filterPath.isEmpty()) return true;
        if (path == null) return false;

        if (filterType == FILTER_PATTERN_LITERAL) {
            return filterPath.equals(path);
        }
        if (!path.startsWith(filterPath)) return false;
        return path.length() == filterPath.length()
                || filterPath.endsWith("/")
                || path.charAt(filterPath.length()) == '/';
    }

    public static boolean schemeMatches(Uri filterUri, Uri eventUri) {
        String scheme = filterUri.getScheme();
        if (TextUtils.isEmpty(scheme)) return true;
        return scheme.equals(eventUri.getScheme());
    }

    public static Uri wearUri(String host, String path) {
        Uri.Builder builder = new Uri.Builder().scheme("wear");
        if (!TextUtils.isEmpty(host)) builder.authority(host);
        if (path != null) builder.path(path);
        return builder.build();
    }

    public static Uri messageEventUri(String sourceNodeId, String path) {
        return wearUri(sourceNodeId, path);
    }
}