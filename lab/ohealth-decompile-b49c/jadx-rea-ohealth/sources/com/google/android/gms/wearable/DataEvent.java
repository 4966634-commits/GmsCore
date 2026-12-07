package com.google.android.gms.wearable;

import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public interface DataEvent {
    public static final int TYPE_CHANGED = 1;
    public static final int TYPE_DELETED = 2;

    @NonNull
    /* synthetic */ Object freeze();

    @NonNull
    DataItem getDataItem();

    int getType();

    /* synthetic */ boolean isDataValid();
}
