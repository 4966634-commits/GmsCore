package com.google.android.libraries.wear.companion.watchlicenses;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Deprecated;
import kotlin.Metadata;

@Deprecated(message = "Use license v2 API instead")
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchlicenses/LicensesResult;", "", "licensesText", "", "<init>", "(Ljava/lang/String;)V", "getLicensesText", "()Ljava/lang/String;", "java.com.google.android.libraries.wear.companion.watchlicenses_watchlicenses"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LicensesResult {
    private final String zza;

    public LicensesResult(String str) {
        this.zza = str;
    }

    /* renamed from: getLicensesText, reason: from getter */
    public final String getZza() {
        return this.zza;
    }
}
