package com.google.android.gms.internal.wear_companion;

import androidx.media3.extractor.ts.TsExtractor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjcm implements zzjbn, Cloneable {
    public static final zzjcm zza = new zzjcm();
    private final List zzb;
    private final List zzc;

    public zzjcm() {
        List list = Collections.EMPTY_LIST;
        this.zzb = list;
        this.zzc = list;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Class clsZza = zzjguVar.zza();
        boolean zZzd = zzd(clsZza, true);
        boolean zZzd2 = zzd(clsZza, false);
        if (zZzd || zZzd2) {
            return new zzjcl(this, zZzd2, zZzd, zzjalVar, zzjguVar);
        }
        return null;
    }

    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzjcm clone() {
        try {
            return (zzjcm) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean zzc(Field field, boolean z) {
        if ((field.getModifiers() & TsExtractor.TS_STREAM_TYPE_DTS_HD) != 0 || field.isSynthetic() || zzd(field.getType(), z)) {
            return true;
        }
        List list = z ? this.zzb : this.zzc;
        if (list.isEmpty()) {
            return false;
        }
        zzjaa zzjaaVar = new zzjaa(field);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((zzizz) it.next()).zza(zzjaaVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzd(Class cls, boolean z) {
        List list;
        if (z) {
            list = this.zzb;
        } else {
            if (!Enum.class.isAssignableFrom(cls) && zzjgk.zze(cls)) {
                return true;
            }
            list = this.zzc;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((zzizz) it.next()).zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
