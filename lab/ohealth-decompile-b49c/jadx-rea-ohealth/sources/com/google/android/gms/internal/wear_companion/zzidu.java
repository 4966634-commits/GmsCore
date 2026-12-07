package com.google.android.gms.internal.wear_companion;

import android.graphics.Rect;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.Complication;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidu implements ComplicationSlot {
    private final int zza;
    private final Rect zzb;
    private final List zzc;
    private final Complication zzd;

    public zzidu(int i, Rect rect, List providerApps, Complication currentComplication) {
        Intrinsics.checkNotNullParameter(providerApps, "providerApps");
        Intrinsics.checkNotNullParameter(currentComplication, "currentComplication");
        this.zza = i;
        this.zzb = rect;
        this.zzc = providerApps;
        this.zzd = currentComplication;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidu)) {
            return false;
        }
        zzidu zziduVar = (zzidu) obj;
        return this.zza == zziduVar.zza && Intrinsics.areEqual(this.zzb, zziduVar.zzb) && Intrinsics.areEqual(this.zzc, zziduVar.zzc) && Intrinsics.areEqual(this.zzd, zziduVar.zzd);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot
    public final Rect getBounds() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot
    public final Complication getCurrentComplication() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot
    public final List<ComplicationProviderApp> getProviderApps() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot
    public final int getSlotId() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.zza) * 31;
        Rect rect = this.zzb;
        return ((((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        Rect rect = this.zzb;
        int length2 = String.valueOf(rect).length();
        List list = this.zzc;
        int length3 = String.valueOf(list).length();
        Complication complication = this.zzd;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 15 + length3 + 22 + complication.toString().length() + 1);
        sb.append("ComplicationSlotImpl(slotId=");
        sb.append(i);
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", providerApps=");
        sb.append(list);
        sb.append(", currentComplication=");
        sb.append(complication);
        sb.append(")");
        return sb.toString();
    }
}
