package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzieu extends ComplicationsStyleOption {
    private final byte[] zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final List zze;

    public zzieu(byte[] id, String displayName, String screenReaderName, Drawable icon, List complicationOverlays) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(screenReaderName, "screenReaderName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(complicationOverlays, "complicationOverlays");
        this.zza = id;
        this.zzb = displayName;
        this.zzc = screenReaderName;
        this.zzd = icon;
        this.zze = complicationOverlays;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzieu)) {
            return false;
        }
        zzieu zzieuVar = (zzieu) obj;
        return Intrinsics.areEqual(this.zza, zzieuVar.zza) && Intrinsics.areEqual(this.zzb, zzieuVar.zzb) && Intrinsics.areEqual(this.zzc, zzieuVar.zzc) && Intrinsics.areEqual(this.zzd, zzieuVar.zzd) && Intrinsics.areEqual(this.zze, zzieuVar.zze);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption
    public final String getDisplayName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption
    public final Drawable getIcon() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption
    public final byte[] getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption
    public final String getScreenReaderName() {
        return this.zzc;
    }

    public final int hashCode() {
        return (((((((Arrays.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode();
    }

    public final String toString() {
        String string = Arrays.toString(this.zza);
        int length = String.valueOf(string).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        Drawable drawable = this.zzd;
        int length4 = drawable.toString().length();
        List list = this.zze;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 19 + length3 + 7 + length4 + 23 + list.toString().length() + 1);
        sb.append("ComplicationsStyleOptionImpl(id=");
        sb.append(string);
        sb.append(", displayName=");
        sb.append(str);
        sb.append(", screenReaderName=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", complicationOverlays=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zze;
    }
}
