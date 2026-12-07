package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.auth.cnb.model.CnbResult;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.CnbSecondRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class zzffl extends zzfex implements zzffi {
    private zzfjv zza;
    private zzffh zzb;

    public zzffl(Context context, Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
        this.zzb = new zzffh(context, handler, zzfjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CnbResult zzl(List<Rcc14Response.Characteristic> list) {
        CnbResult cnbResult = new CnbResult();
        Iterator<Rcc14Response.Characteristic> it = list.iterator();
        while (it.hasNext()) {
            List<Rcc14Response.Parm> parms = it.next().getParms();
            if (parms != null) {
                for (Rcc14Response.Parm parm : parms) {
                    String name = parm.getName();
                    if (name.hashCode() == 110541305 && name.equals(zzfjs.zzad)) {
                        cnbResult.setToken(parm.getValue());
                    }
                }
            }
        }
        if (cnbResult.getToken() != null) {
            return cnbResult;
        }
        OdsaLog.d("CnbSecond Response does not contain token");
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzm(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.zza.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(43);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.zza = (zzfjv) zzfjhVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zza(int i, int i2, int i3) {
        this.zzb.zza(i, i2, i3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zzb(String str) {
        this.zza.zze(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zzc(String str) {
        this.zza.zzf(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zzd() {
        zzffj zzffjVar = new zzffj(this);
        try {
            String strZzZ = zzfhd.zza().zzZ();
            String strZzc = null;
            if (strZzZ != null && !strZzZ.isEmpty() && strZzZ.equalsIgnoreCase("true")) {
                OdsaLog.d("CnbIPInsert is true");
                strZzc = this.zzb.zzc();
            }
            if (strZzc != null) {
                this.zza.zzl(strZzc, zzffjVar);
            } else {
                this.zza.zzk(zzffjVar);
            }
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - CNB InitRequest failed : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(43);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zze() {
        zzffk zzffkVar = new zzffk(this);
        try {
            this.zza.zzf(null);
            String strZzf = zzfkj.zzf(getImsiInNai());
            if (zzfhd.zza().zzJ() == 3 && !FlowTS43.TS43_IMSI_NAI.equals(zzfhd.zza().zzae())) {
                strZzf = getSubscriberID();
            }
            this.zza.zzm(CnbSecondRequest.make(getDeviceId(), getSubscriberID(), strZzf), zzffkVar);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - CNB Second Request failed : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(43);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffi
    public void zzf() {
        this.zzb.zzb();
    }
}
