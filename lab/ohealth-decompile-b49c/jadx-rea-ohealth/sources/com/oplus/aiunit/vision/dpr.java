package com.oplus.aiunit.vision;

import android.os.Binder;

/* loaded from: classes3.dex */
public final /* synthetic */ class dpr {
    public static <V> V a(spr<V> sprVar) {
        try {
            return sprVar.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return sprVar.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
