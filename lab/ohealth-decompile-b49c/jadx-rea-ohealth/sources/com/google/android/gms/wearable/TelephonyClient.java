package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public abstract class TelephonyClient extends b<Wearable.WearableOptions> {
    public TelephonyClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<Void> acceptRingingCall();

    @NonNull
    @zzv
    public abstract nkm<Void> endCall();

    @NonNull
    @zzv
    public abstract nkm<Void> silenceRinger();

    public TelephonyClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
