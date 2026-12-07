package com.google.android.gms.wearable;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;

@zzv
/* loaded from: classes3.dex */
public abstract class AmsClient extends b<Wearable.WearableOptions> {

    @zzv
    public interface OnEntityUpdateListener {
    }

    public AmsClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
