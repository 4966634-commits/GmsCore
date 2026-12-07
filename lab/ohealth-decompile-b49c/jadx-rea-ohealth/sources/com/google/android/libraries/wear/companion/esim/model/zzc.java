package com.google.android.libraries.wear.companion.esim.model;

import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzc extends EsimModel.DownloadResult {
    private final String zza;
    private final String zzb;
    private final String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(String iccid, String carrierName, boolean z, String mccMnc, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        this.zza = iccid;
        this.zzb = carrierName;
        this.zzc = mccMnc;
    }
}
