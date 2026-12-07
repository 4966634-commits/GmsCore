package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.aiunit.vision.gqq;
import com.oplus.aiunit.vision.kpq;
import com.oplus.aiunit.vision.noq;

/* loaded from: classes3.dex */
final class zzav extends zzaj {
    private final /* synthetic */ kpq zzcg;

    public zzav(kpq kpqVar) {
    }

    @Override // com.google.android.gms.internal.auth.zzaj, com.google.android.gms.internal.auth.zzal
    public final void zzb(String str) {
        if (str != null) {
            new gqq(str);
            throw null;
        }
        noq.a(new Status(MspSdkCode.CODE_CANCEL_DOWNLOAD_APK_FILE_BY_URSER));
        throw null;
    }
}
