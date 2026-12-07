package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
final class zzirx {
    private static final zzirz zza = zzb(zzirz.zzd);

    private static zzirz zzb(String[] strArr) {
        zzisg zzisgVar;
        try {
            zzisgVar = zzish.zza;
        } catch (NoClassDefFoundError unused) {
            zzisgVar = null;
        }
        if (zzisgVar != null) {
            return zzisgVar;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzirz) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb.append('\n');
                sb.append(str);
                sb.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb.append(th);
            }
        }
        throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
    }
}
