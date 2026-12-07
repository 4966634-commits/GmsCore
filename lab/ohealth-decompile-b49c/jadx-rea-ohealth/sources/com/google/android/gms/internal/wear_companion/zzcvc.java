package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcvc {
    public static final ConsentInfo zza(com.google.android.gms.wearable.ConsentInfo consentInfo) {
        Intrinsics.checkNotNullParameter(consentInfo, "<this>");
        return new zzcvd(consentInfo.getNodeId(), consentInfo.hasOptIn(1), consentInfo.hasOptIn(3), consentInfo.hasOptIn(2));
    }
}
