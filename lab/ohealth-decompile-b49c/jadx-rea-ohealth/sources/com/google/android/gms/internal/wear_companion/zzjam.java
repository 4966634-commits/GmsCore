package com.google.android.gms.internal.wear_companion;

import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjam {
    private String zzf;
    private boolean zzg;
    private final zzjad zzh;
    private final zzjbk zzi;
    private final zzjbk zzj;
    private final ArrayDeque zzk;
    private final zzjcm zza = zzjcm.zza;
    private final int zzl = zzjbb.zza;
    private final zzjac zzb = zzjab.IDENTITY;
    private final Map zzc = new HashMap();
    private final List zzd = new ArrayList();
    private final List zze = new ArrayList();

    public zzjam() {
        zzjbh zzjbhVar = zzjal.zzq;
        this.zzf = null;
        this.zzg = true;
        this.zzh = zzjal.zza;
        this.zzi = zzjal.zzc;
        this.zzj = zzjal.zzd;
        this.zzk = new ArrayDeque();
    }

    public final zzjam zza() {
        this.zzg = false;
        return this;
    }

    public final zzjam zzb(String str) {
        try {
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            this.zzf = "yyyy-MM-dd HH:mm:ss";
            return this;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("The date pattern 'yyyy-MM-dd HH:mm:ss' is not valid", e);
        }
    }

    public final zzjal zzc() {
        zzjbn zzjbnVarZzb;
        boolean z;
        zzjbn zzjbnVarZzb2;
        List list = this.zze;
        List list2 = this.zzd;
        ArrayList arrayList = new ArrayList(list2.size() + list.size() + 3);
        arrayList.addAll(list2);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(list);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = this.zzf;
        boolean z2 = zzjgt.zza;
        if (str != null && !str.trim().isEmpty()) {
            zzjbn zzjbnVarZzb3 = zzjdw.zza.zzb(str);
            if (z2) {
                zzjbnVarZzb = zzjgt.zzc.zzb(str);
                zzjbnVarZzb2 = zzjgt.zzb.zzb(str);
                z = true;
            } else {
                zzjbnVarZzb = null;
                z = false;
                zzjbnVarZzb2 = null;
            }
            arrayList.add(zzjbnVarZzb3);
            if (z) {
                arrayList.add(zzjbnVarZzb);
                arrayList.add(zzjbnVarZzb2);
            }
        }
        return new zzjal(this.zza, this.zzb, new HashMap(this.zzc), false, false, false, this.zzg, this.zzh, null, false, true, this.zzl, this.zzf, 2, 2, new ArrayList(list2), new ArrayList(list), arrayList, this.zzi, this.zzj, new ArrayList(this.zzk));
    }
}
