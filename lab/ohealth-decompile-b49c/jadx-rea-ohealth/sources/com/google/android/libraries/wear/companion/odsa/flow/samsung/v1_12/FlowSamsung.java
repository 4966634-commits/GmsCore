package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.wear_companion.zzfez;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfit;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfjv;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageServiceRequest;

/* loaded from: classes4.dex */
public class FlowSamsung extends com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung {
    public static final zzfkg VERSION = new zzfkg("1.12");

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar) {
        this(context, i, zzfhdVar, VERSION);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public ManageServiceRequest createManageServiceRequest() throws IllegalArgumentException {
        return ManageServiceRequest.make(zzfhd.zza().zzaj(), 10, zzfhd.zza().zzu(), this.mSubscriptionId, this.mTerminal_iccid, this.mTerminal_Imsi, zzfhd.zza().zzD(), null, zzfhd.zza().zzA(), this.mCompanionServiceType, zzfhd.zza().zzE(), zzfhd.zza().zzG(), zzfit.zzd());
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public void init(Context context, Looper looper) {
        OdsaLog.d("SAMSUNG - v1_12/FlowSamsung");
        FlowSamsung.FlowSamsungHandler flowSamsungHandler = new FlowSamsung.FlowSamsungHandler(looper);
        this.mFlowHandler = flowSamsungHandler;
        this.mAuthManager = new zzfez(context, flowSamsungHandler, this.mTelephonyManagerWrapper);
        this.mRestService = new zzfjv(this);
        String strZzap = zzfhd.zza().zzap();
        this.mSubscriptionIdPolicy = strZzap;
        OdsaLog.d("SubscriptionIdPolicy : ".concat(String.valueOf(strZzap)));
        this.mTerminal_Imsi = zzfkj.zzf(this.mTelephonyManagerWrapper.zzh());
        this.mSubscriptionId = null;
        String str = this.mSubscriptionIdPolicy;
        if (str == null || str.equals(zzfjs.zzaR)) {
            this.mTerminal_iccid = null;
        } else if (this.mSubscriptionIdPolicy.equals("ICCID")) {
            this.mTerminal_iccid = zzfhd.zza().zzv();
        }
        this.mCompanionAppEligibility = 0;
    }

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar, zzfkg zzfkgVar) {
        super(context, i, zzfhdVar, zzfkgVar);
    }
}
