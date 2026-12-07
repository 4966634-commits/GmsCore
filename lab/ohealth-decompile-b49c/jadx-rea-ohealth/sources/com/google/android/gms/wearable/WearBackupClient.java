package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.google.android.gms.wearable.internal.zzih;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public abstract class WearBackupClient extends b<Wearable.WearableOptions> {

    @zzv
    public interface RestoreCompletedListener {
        @zzv
        void onRestoreCompleted(@NonNull RestoreCompletedEvent restoreCompletedEvent);
    }

    public WearBackupClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<zzih> getCachedBackups(@NonNull String str, @NonNull String str2);

    @NonNull
    @zzv
    public abstract nkm<Boolean> hasAvailableBackups(@NonNull String str, @NonNull String str2);

    @NonNull
    @zzv
    public abstract nkm<Boolean> isBackupEnabled(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> isCompanionBackupSettingsSupported(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> isRestoreOngoing(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> isRestoreSupported();

    @NonNull
    @zzv
    public abstract nkm<Void> registerRestoreCompletedListener(@NonNull String str, @NonNull RestoreCompletedListener restoreCompletedListener);

    @NonNull
    @zzv
    public abstract nkm<Void> startRestoreSession(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> unregisterRestoreCompletedListener(@NonNull RestoreCompletedListener restoreCompletedListener);

    public WearBackupClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
