package com.google.android.gms.wearable;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes3.dex */
public interface DataItem {
    @NonNull
    /* synthetic */ Object freeze();

    @NonNull
    Map<String, DataItemAsset> getAssets();

    @Nullable
    byte[] getData();

    @NonNull
    Uri getUri();

    /* synthetic */ boolean isDataValid();

    @NonNull
    DataItem setData(@Nullable byte[] bArr);
}
