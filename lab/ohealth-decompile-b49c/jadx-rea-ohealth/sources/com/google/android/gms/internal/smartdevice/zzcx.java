package com.google.android.gms.internal.smartdevice;

import java.io.IOException;

/* loaded from: classes3.dex */
public class zzcx extends IOException {
    private boolean zza;

    public zzcx(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zzcx(String str) {
        super(str);
    }
}
