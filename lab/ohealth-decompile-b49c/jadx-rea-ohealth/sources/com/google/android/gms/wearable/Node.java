package com.google.android.gms.wearable;

import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public interface Node {
    @NonNull
    String getDisplayName();

    @zzv
    int getHopCount();

    @NonNull
    String getId();

    boolean isNearby();
}
