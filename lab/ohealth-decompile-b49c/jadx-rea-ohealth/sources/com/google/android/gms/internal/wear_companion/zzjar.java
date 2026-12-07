package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public class zzjar {
    @Deprecated
    public zzjar() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzjgy zzjgyVar = new zzjgy(zzjdk.zzb(sb));
            zzjgyVar.zzb(zzjbi.LENIENT);
            zzjgf.zzV.zzb(zzjgyVar, this);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public String zzb() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final zzjau zzc() {
        if (this instanceof zzjau) {
            return (zzjau) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }

    public final zzjao zzd() {
        if (this instanceof zzjao) {
            return (zzjao) this;
        }
        throw new IllegalStateException("Not a JSON Array: ".concat(toString()));
    }
}
