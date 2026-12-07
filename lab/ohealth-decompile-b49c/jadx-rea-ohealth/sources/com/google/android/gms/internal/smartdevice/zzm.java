package com.google.android.gms.internal.smartdevice;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.b;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lrg;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.x1o;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzm {
    private static zzm zza;
    private final Map zzb = new ArrayMap();
    private final Set zzc = new ArraySet();

    private zzm() {
    }

    public static synchronized zzm zzb() {
        try {
            if (zza == null) {
                zza = new zzm();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    @Nullable
    public final synchronized twa zza(b bVar, String str) {
        if (this.zzb.containsKey(str)) {
            return null;
        }
        twa twaVarRegisterListener = bVar.registerListener(new Object(), str);
        this.zzb.put(str, (twa.a) ise.m(twaVarRegisterListener.b(), "Key must not be null"));
        return twaVarRegisterListener;
    }

    public final synchronized nkm zzc(final b bVar, lrg lrgVar, x1o x1oVar) {
        final twa.a aVar;
        aVar = (twa.a) ise.m(lrgVar.getListenerKey(), "Key must not be null");
        this.zzc.add(aVar);
        return bVar.doRegisterEventListener(lrgVar, x1oVar).d(new tfd() { // from class: com.google.android.gms.internal.smartdevice.zzl
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                this.zza.zzd(bVar, aVar);
            }
        });
    }

    public final synchronized nkm zzd(b bVar, twa.a aVar) {
        this.zzc.remove(aVar);
        if (aVar != null) {
            return bVar.doUnregisterEventListener(aVar);
        }
        return mmm.f(Boolean.FALSE);
    }

    public final synchronized nkm zze(b bVar, String str) {
        twa.a<?> aVar = (twa.a) this.zzb.get(str);
        if (aVar == null) {
            return mmm.f(null);
        }
        if (!this.zzc.contains(aVar)) {
            return mmm.f(null);
        }
        this.zzc.remove(aVar);
        this.zzb.remove(str);
        return bVar.doUnregisterEventListener(aVar);
    }

    @VisibleForTesting
    public final boolean zzf(String str) {
        return this.zzb.containsKey(str);
    }
}
