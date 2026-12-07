package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public abstract class WifiClient extends b<Wearable.WearableOptions> {
    public WifiClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<Void> syncConnectedWifiCredential(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> syncWifiCredential(@NonNull String str, @NonNull String str2);

    @NonNull
    @zzv
    public abstract nkm<Void> syncWifiCredentials();

    public WifiClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
