package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.time.Duration;

@zzv
/* loaded from: classes3.dex */
public abstract class ConnectionManager extends b<Wearable.WearableOptions> {

    @zzv
    public static class ConnectionCallback {
        @zzv
        public void onAvailable(@NonNull ConnectionInfo connectionInfo) {
        }

        @zzv
        public void onLost(@NonNull ConnectionInfo connectionInfo) {
        }

        @zzv
        public void onUnavailable() {
        }
    }

    public ConnectionManager(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<Void> releaseConnectionRequest(@NonNull ConnectionCallback connectionCallback);

    @NonNull
    @zzv
    public abstract nkm<Void> requestConnection(@NonNull ConnectionInfo connectionInfo, @NonNull ConnectionCallback connectionCallback, @NonNull Duration duration);

    public ConnectionManager(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
