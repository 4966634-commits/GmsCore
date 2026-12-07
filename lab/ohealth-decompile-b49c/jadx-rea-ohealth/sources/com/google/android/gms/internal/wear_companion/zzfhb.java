package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class zzfhb {
    private Map<zzfkg, Constructor<?>> zza;

    public zzfhb() {
        TreeMap treeMap = new TreeMap(new zzfha(this));
        this.zza = treeMap;
        try {
            zzfkg zzfkgVar = FlowSamsung.VERSION;
            Class cls = Integer.TYPE;
            treeMap.put(zzfkgVar, FlowSamsung.class.getConstructor(Context.class, cls, zzfhd.class, zzfkg.class));
            this.zza.put(com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12.FlowSamsung.VERSION, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12.FlowSamsung.class.getConstructor(Context.class, cls, zzfhd.class, zzfkg.class));
            this.zza.put(com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung.VERSION, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung.class.getConstructor(Context.class, cls, zzfhd.class, zzfkg.class));
            this.zza.put(FlowTS43.VERSION, FlowTS43.class.getConstructor(Context.class, cls, zzfhd.class, zzfkg.class));
            this.zza.put(com.google.android.libraries.wear.companion.odsa.flow.samsung.v6_00.FlowTS43.VERSION, com.google.android.libraries.wear.companion.odsa.flow.samsung.v6_00.FlowTS43.class.getConstructor(Context.class, cls, zzfhd.class, zzfkg.class));
        } catch (NoSuchMethodException unused) {
        }
    }

    private zzfgz zzb(Context context, int i, zzfhd zzfhdVar) {
        zzfkg next;
        zzfkg zzfkgVarZzM = zzfhd.zza().zzM();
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
        OdsaLog.d("createSamsungFlow(): " + next + ", targetVer = " + zzfkgVarZzM);
        try {
            return (zzfgz) this.zza.get(next).newInstance(context, Integer.valueOf(i), zzfhdVar, zzfkgVarZzM);
        } catch (Exception unused) {
            OdsaLog.d("create base version FlowSamsung (1.11)");
            return new FlowSamsung(context, i, zzfhdVar);
        }
    }

    public zzfgz zza(Context context, int i, zzfhd zzfhdVar) {
        int iZzJ = zzfhd.zza().zzJ();
        if (iZzJ == 1) {
            OdsaLog.d("Create - ES_PROTOCOL_SAMSUNG");
            return zzb(context, i, zzfhdVar);
        }
        if (iZzJ == 2) {
            OdsaLog.d("Create - ES_PROTOCOL_ERICSSON");
            if (!zzfhd.zza().zzo()) {
                return new zzfhp(context, i, zzfhdVar);
            }
            OdsaLog.d("Create - FlowEricssonEE");
            return new zzfht(context, i, zzfhdVar);
        }
        if (iZzJ == 3) {
            OdsaLog.d("Create - ES_PROTOCOL_TS43");
            return zzb(context, i, zzfhdVar);
        }
        if (iZzJ == 4) {
            OdsaLog.d("Create - ES_PROTOCOL_MNOE");
            return new zzfil(context, i, zzfhdVar);
        }
        OdsaLog.e("NOT Supported Vendor");
        throw new IllegalArgumentException("NOT Supported Vendor");
    }
}
