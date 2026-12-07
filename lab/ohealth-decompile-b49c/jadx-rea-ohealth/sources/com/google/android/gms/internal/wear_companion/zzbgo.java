package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.annotation.GuardedBy;
import com.oplus.aiunit.vision.axa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbgo {

    @GuardedBy("this")
    private final List zza;
    private final zzbgr zzb;

    public zzbgo(Context context, axa axaVar, String str, String str2, int i, int i2) {
        zzbgr zzbgrVar = new zzbgr(context, str, "lib_v1.0_log", 1280000, 5, axaVar);
        this.zza = new ArrayList();
        this.zzb = zzbgrVar;
    }

    public final List zza() {
        ArrayList arrayList;
        synchronized (this) {
            try {
                arrayList = new ArrayList();
                Iterator it = this.zza.iterator();
                while (it.hasNext()) {
                    arrayList.add(((zzbgs) it.next()).zza());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0031, code lost:
    
        throw r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzb(zzbgs zzbgsVar) {
        synchronized (this) {
            try {
                List list = this.zza;
                list.add(zzbgsVar);
                if (list.size() >= 200) {
                    synchronized (this) {
                        List list2 = this.zza;
                        if (!list2.isEmpty()) {
                            ArrayList arrayList = new ArrayList(list2);
                            list2.clear();
                            this.zzb.zza(arrayList);
                        }
                    }
                }
            } finally {
            }
        }
    }
}
