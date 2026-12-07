package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.google.android.libraries.wear.companion.privacy.PrivacyApi;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* loaded from: classes3.dex */
public final class zzfrp implements PrivacyApi {
    private final zzfyj zza;
    private final Uri zzb;

    public zzfrp(zzfyj rowLe) {
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        this.zza = rowLe;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(true != rowLe.zza() ? "https://www.google.com/intl/%s/privacy.html" : "https://www.google.cn/intl/%s/privacy.html", Arrays.copyOf(new Object[]{Locale.getDefault().toLanguageTag()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.zzb = uri;
    }

    @Override // com.google.android.libraries.wear.companion.privacy.PrivacyApi
    public final Uri getPrivacyPolicyUri() {
        return this.zzb;
    }
}
