package com.oplus.aiunit.vision;

import android.app.Application;
import android.os.Process;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.common.zzy;

/* loaded from: classes3.dex */
public class d0f {
    public static String a;
    public static Boolean b;

    @Nullable
    public static String a() {
        if (a == null) {
            a = Application.getProcessName();
        }
        return a;
    }

    public static boolean b() {
        Boolean boolValueOf = b;
        if (boolValueOf == null) {
            if (zoe.f()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = f2s.a(Process.class, "isIsolated", new nxr[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new zzy(m5t.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            b = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
