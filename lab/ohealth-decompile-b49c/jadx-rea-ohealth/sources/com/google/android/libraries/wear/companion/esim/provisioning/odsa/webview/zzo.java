package com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzo extends zzv {
    private final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zza;

    public zzo() {
        super(null);
        this.zza = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzo) && Intrinsics.areEqual(this.zza, ((zzo) obj).zza);
    }

    public final int hashCode() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar = this.zza;
        if (zztVar == null) {
            return 0;
        }
        return zztVar.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zztVar).length() + 24);
        sb.append("Finished(pollingMethod=");
        sb.append(zztVar);
        sb.append(")");
        return sb.toString();
    }

    public final com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zza() {
        return this.zza;
    }

    public zzo(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar) {
        super(null);
        this.zza = zztVar;
    }
}
