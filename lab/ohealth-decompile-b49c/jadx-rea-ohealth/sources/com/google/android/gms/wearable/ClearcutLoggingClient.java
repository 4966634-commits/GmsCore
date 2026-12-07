package com.google.android.gms.wearable;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.d;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public interface ClearcutLoggingClient extends d<Wearable.WearableOptions> {
    @NonNull
    @zzv
    nkm<Void> flushAll();

    @Override // com.google.android.gms.common.api.d
    @NonNull
    /* synthetic */ bg0 getApiKey();

    @NonNull
    @zzv
    nkm<Void> incrementCounter(@NonNull String str, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j);

    @NonNull
    @zzv
    nkm<Void> incrementCounter(@NonNull String str, @NonNull byte[] bArr, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j);

    @NonNull
    @zzv
    nkm<Void> incrementHistogram(@NonNull String str, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j2);

    @NonNull
    @zzv
    nkm<Void> incrementHistogram(@NonNull String str, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j, @NonNull byte[] bArr, @IntRange(from = Long.MIN_VALUE, to = Long.MAX_VALUE) long j2);

    @NonNull
    @zzv
    nkm<Void> logEvent(@NonNull byte[] bArr);

    @NonNull
    @zzv
    nkm<Void> recordTimer(@NonNull String str, long j);

    @NonNull
    @zzv
    nkm<Void> recordTimer(@NonNull String str, @NonNull byte[] bArr, long j);
}
