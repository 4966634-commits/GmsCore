package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public class zzjkj extends IOException {
    private zzjlg zza;
    private boolean zzb;

    public zzjkj(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.zza = null;
    }

    public final zzjkj zza(zzjlg zzjlgVar) {
        this.zza = zzjlgVar;
        return this;
    }

    public final void zzb() {
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public zzjkj(String str) {
        super(str);
        this.zza = null;
    }

    public zzjkj(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
        this.zza = null;
    }
}
