package com.google.android.gms.wearable;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@zzv
/* loaded from: classes3.dex */
public abstract class ConsentClient extends b<Wearable.WearableOptions> {

    @zzv
    public interface OnConsentChangedListener {
        @zzv
        void onConsentChanged(@NonNull ConsentInfo consentInfo);
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TermsContext {
        public static final int DEFAULT_V1 = 0;
        public static final int SUPERVISED_CHILD_V1 = 1;
    }

    public ConsentClient(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @NonNull
    @zzv
    public abstract nkm<Void> addListener(@NonNull OnConsentChangedListener onConsentChangedListener);

    @NonNull
    @zzv
    @Deprecated
    public abstract nkm<ConsentInfo> getConsentStatus();

    @NonNull
    @zzv
    public abstract nkm<ConsentInfo> getConsentStatusForWatch(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> migrateToConsentsPerWatch(@NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Void> recordAccount(@NonNull String str, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> recordAccountSupervised(@NonNull String str, @NonNull String str2, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> recordConsentUntetheredSupervisedAccountTransfer(@NonNull String str, @NonNull String str2, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> recordOptIn(@NonNull String str, int i, boolean z);

    @NonNull
    @zzv
    public abstract nkm<Void> recordOptInForWatch(int i, boolean z, @NonNull String str);

    @NonNull
    @zzv
    public abstract nkm<Boolean> removeListener(@NonNull OnConsentChangedListener onConsentChangedListener);

    public ConsentClient(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }
}
