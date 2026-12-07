package com.google.android.gms.wearable;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;

@zzv
/* loaded from: classes3.dex */
public interface ConsentInfo {

    @zzv
    public static final int OPTIN_CLOUDSYNC = 2;

    @zzv
    public static final int OPTIN_LOCATION = 3;

    @zzv
    public static final int OPTIN_LOGGING = 1;

    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface OptInType {
    }

    @Nullable
    @zzv
    Instant getLastUpdateRequestedTime();

    @Nullable
    @zzv
    String getNodeId();

    @zzv
    boolean hasOptIn(int i);

    @zzv
    boolean hasTermOfServiceConsent();
}
