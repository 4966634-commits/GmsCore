package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

@zzv
/* loaded from: classes3.dex */
public interface App {

    @zzv
    public interface WearDetails {
        @Nullable
        @zzv
        List<String> getWatchfaceCategories();

        @zzv
        boolean isWatchface();
    }

    @NonNull
    @zzv
    String getDeepLinkUri();

    @NonNull
    @zzv
    String getDeveloperName();

    @Nullable
    @zzv
    String getFormattedPrice();

    @NonNull
    @zzv
    WebIcon getIcon();

    @Nullable
    @zzv
    Float getStarRating();

    @NonNull
    @zzv
    String getTitle();

    @Nullable
    @zzv
    WearDetails getWearDetails();
}
