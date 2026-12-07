package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.AccessibleObject;

/* loaded from: classes3.dex */
abstract class zzjdg {
    static final zzjdg zzb;

    static {
        zzjdg zzjdeVar = null;
        if (zzjcr.zza()) {
            try {
                zzjdeVar = new zzjde(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
            }
        }
        if (zzjdeVar == null) {
            zzjdeVar = new zzjdf();
        }
        zzb = zzjdeVar;
    }

    public /* synthetic */ zzjdg(byte[] bArr) {
    }

    public abstract boolean zza(AccessibleObject accessibleObject, Object obj);
}
