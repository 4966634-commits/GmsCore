package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService;
import com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12.SamsungOpenIdService;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class zzffd {
    private Map<zzfkg, Constructor<?>> zza = new TreeMap(new zzffb(this));
    private Map<zzfkg, Constructor<?>> zzb = new TreeMap(new zzffc(this));

    public zzffd() {
        try {
            this.zza.put(FlowSamsung.VERSION, SamsungEapAkaService.class.getConstructor(Handler.class, zzfjx.class));
            this.zza.put(com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12.FlowSamsung.VERSION, com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_12.SamsungEapAkaService.class.getConstructor(Handler.class, zzfjx.class));
            this.zza.put(FlowTS43.VERSION, com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v5_00.SamsungEapAkaService.class.getConstructor(Handler.class, zzfjx.class));
            this.zzb.put(new zzfkg("1.12"), SamsungOpenIdService.class.getConstructor(Handler.class, zzfjx.class));
            this.zzb.put(new zzfkg("1.13"), com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_13.SamsungOpenIdService.class.getConstructor(Handler.class, zzfjx.class));
        } catch (NoSuchMethodException unused) {
        }
    }

    private zzffa zzb(Context context, Handler handler, zzfjx zzfjxVar) {
        zzfkg next;
        zzfkg zzfkgVarZzM = zzfhd.zza().zzM();
        zzfkg next2 = null;
        if (this.zza.keySet().contains(zzfkgVarZzM)) {
            next = zzfkgVarZzM;
        } else {
            Iterator<zzfkg> it = this.zza.keySet().iterator();
            next = null;
            while (it.hasNext()) {
                next = it.next();
                if (zzfkgVarZzM.compareTo(next) >= 0) {
                    break;
                }
            }
        }
        if (!this.zzb.keySet().contains(zzfkgVarZzM)) {
            Iterator<zzfkg> it2 = this.zzb.keySet().iterator();
            while (it2.hasNext()) {
                next2 = it2.next();
                if (zzfkgVarZzM.compareTo(next2) >= 0) {
                    break;
                }
            }
            zzfkgVarZzM = next2;
        }
        OdsaLog.s("create Samsung auth version : aka - " + next + " openid - " + zzfkgVarZzM);
        zzffa zzffaVar = new zzffa();
        zzffaVar.zzo(new zzfgq(context, handler));
        try {
            zzffaVar.zze((zzfgm) this.zzb.get(zzfkgVarZzM).newInstance(handler, zzfjxVar));
        } catch (Exception unused) {
            zzffaVar.zze(new SamsungOpenIdService(handler, zzfjxVar));
        }
        zzffaVar.zzi(new zzffl(context, handler, zzfjxVar));
        zzffaVar.zzk(new zzfgx(context, handler, zzfjxVar));
        try {
            zzffaVar.zzc((zzffu) this.zza.get(next).newInstance(handler, zzfjxVar));
        } catch (Exception unused2) {
            zzffaVar.zzc(new SamsungEapAkaService(handler, zzfjxVar));
        }
        return zzffaVar;
    }

    private zzffa zzc(Context context, Handler handler, zzfjx zzfjxVar) {
        zzffa zzffaVar = new zzffa();
        zzffaVar.zzc(new zzffx(handler, zzfjxVar));
        zzffaVar.zzg(new zzfgj(handler, zzfjxVar));
        zzffaVar.zzm(new zzfgg(context, handler, zzfjxVar));
        return zzffaVar;
    }

    public zzffa zza(Context context, Handler handler, zzfjx zzfjxVar) {
        int iZzJ = zzfhd.zza().zzJ();
        if (iZzJ == 1) {
            OdsaLog.d("ES_PROTOCOL_SAMSUNG - create auth module");
            return zzb(context, handler, zzfjxVar);
        }
        if (iZzJ == 2) {
            OdsaLog.d("ES_PROTOCOL_ERICSSON - create auth module");
            return zzc(context, handler, zzfjxVar);
        }
        if (iZzJ == 3) {
            OdsaLog.d("ES_PROTOCOL_TS43 - create auth module for TS.43");
            return zzb(context, handler, zzfjxVar);
        }
        OdsaLog.e("Protocol[" + zzfhd.zza().zzJ() + "] do not use auth module");
        throw new IllegalArgumentException("NOT Supported Vendor");
    }
}
