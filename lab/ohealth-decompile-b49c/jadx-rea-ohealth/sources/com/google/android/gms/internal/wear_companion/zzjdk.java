package com.google.android.gms.internal.wear_companion;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes3.dex */
public final class zzjdk {
    public static zzjar zza(zzjgw zzjgwVar) throws zzjav {
        boolean z;
        try {
            try {
                zzjgwVar.zzu();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return (zzjar) zzjgf.zzV.zza(zzjgwVar);
            } catch (EOFException e2) {
                e = e2;
                if (z) {
                    return zzjat.zza;
                }
                throw new zzjba(e);
            }
        } catch (zzjgz e3) {
            throw new zzjba(e3);
        } catch (IOException e4) {
            throw new zzjas(e4);
        } catch (NumberFormatException e5) {
            throw new zzjba(e5);
        }
    }

    public static Writer zzb(Appendable appendable) {
        return new zzjdj(appendable);
    }
}
