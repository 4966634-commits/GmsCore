package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.editor.complications.Complication;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidr implements Complication {
    private final ComplicationProviderApp zza;
    private final ComplicationProvider zzb;
    private final ComplicationType zzc;

    public zzidr(ComplicationProviderApp complicationProviderApp, ComplicationProvider complicationProvider, ComplicationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = complicationProviderApp;
        this.zzb = complicationProvider;
        this.zzc = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidr)) {
            return false;
        }
        zzidr zzidrVar = (zzidr) obj;
        return Intrinsics.areEqual(this.zza, zzidrVar.zza) && Intrinsics.areEqual(this.zzb, zzidrVar.zzb) && this.zzc == zzidrVar.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.Complication
    public final ComplicationProvider getProvider() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.Complication
    public final ComplicationProviderApp getProviderApp() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.Complication
    public final ComplicationType getType() {
        return this.zzc;
    }

    public final int hashCode() {
        ComplicationProviderApp complicationProviderApp = this.zza;
        int iHashCode = complicationProviderApp == null ? 0 : complicationProviderApp.hashCode();
        ComplicationProvider complicationProvider = this.zzb;
        return (((iHashCode * 31) + (complicationProvider != null ? complicationProvider.hashCode() : 0)) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        ComplicationProviderApp complicationProviderApp = this.zza;
        int length = String.valueOf(complicationProviderApp).length();
        ComplicationProvider complicationProvider = this.zzb;
        int length2 = String.valueOf(complicationProvider).length();
        ComplicationType complicationType = this.zzc;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 7 + String.valueOf(complicationType).length() + 1);
        sb.append("ComplicationImpl(providerApp=");
        sb.append(complicationProviderApp);
        sb.append(", provider=");
        sb.append(complicationProvider);
        sb.append(", type=");
        sb.append(complicationType);
        sb.append(")");
        return sb.toString();
    }
}
