package com.google.android.gms.wearable;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.d;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.nkm;

@zzv
/* loaded from: classes3.dex */
public interface ExperienceClient extends d<Wearable.WearableOptions> {
    @Override // com.google.android.gms.common.api.d
    @NonNull
    /* synthetic */ bg0 getApiKey();

    @NonNull
    @zzv
    nkm<AppTheme> getAppTheme(@NonNull String str);

    @NonNull
    @zzv
    nkm<AppTheme> getCanonicalAppTheme(@NonNull AppTheme appTheme);

    @NonNull
    @zzv
    nkm<Void> setAppTheme(@NonNull AppTheme appTheme);
}
