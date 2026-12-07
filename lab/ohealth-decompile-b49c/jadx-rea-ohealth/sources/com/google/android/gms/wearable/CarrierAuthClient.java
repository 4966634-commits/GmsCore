package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public abstract class CarrierAuthClient extends b<Wearable.WearableOptions> {
    public CarrierAuthClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, (a<a.d>) Wearable.API, (a.d) null, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<String> getEapId(int i);

    @NonNull
    @zzv
    public abstract nkm<String> performEapAka(int i, @NonNull String str);

    public CarrierAuthClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, (a.d) null, aVar);
    }
}
