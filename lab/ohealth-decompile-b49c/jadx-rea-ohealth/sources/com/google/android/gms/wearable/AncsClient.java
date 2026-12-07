package com.google.android.gms.wearable;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.AncsApi;
import com.google.android.gms.wearable.Wearable;

@zzv
/* loaded from: classes3.dex */
public abstract class AncsClient extends b<Wearable.WearableOptions> {

    @zzv
    public interface OnNotificationReceivedListener extends AncsApi.AncsListener {
    }

    public AncsClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
