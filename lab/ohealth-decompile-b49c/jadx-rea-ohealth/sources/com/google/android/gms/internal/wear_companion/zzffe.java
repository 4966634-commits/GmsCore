package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.Deque;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class zzffe {
    private Deque<zzffp> zza = new LinkedList();

    public zzffp zza() {
        return this.zza.peek();
    }

    public void zzb() {
        try {
            this.zza.remove();
        } catch (Exception unused) {
            OdsaLog.d("AuthTypePriorityList has nothing");
        }
    }

    public void zzc(zzffp zzffpVar) {
        try {
            this.zza.add(zzffpVar);
        } catch (Exception unused) {
            OdsaLog.d("AuthTypePriorityList can not add : ".concat(String.valueOf(zzffpVar.name())));
        }
    }

    public boolean zzd(zzffp zzffpVar) {
        return this.zza.contains(zzffpVar);
    }

    public void zze() {
        this.zza.clear();
    }

    public void zzf(zzffp zzffpVar) {
        this.zza.addFirst(zzffpVar);
    }

    public int zzg() {
        return this.zza.size();
    }
}
