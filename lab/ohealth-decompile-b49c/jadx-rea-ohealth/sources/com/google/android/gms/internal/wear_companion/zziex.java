package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziex extends DoubleRangeUserStyleSetting {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final double zze;
    private final double zzf;
    private final double zzg;
    private final List zzh;
    private final DoubleRangeStyleOption zzi;

    public zziex(String id, String displayName, String description, Drawable drawable, double d, double d2, double d3, List options, DoubleRangeStyleOption currentOption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        this.zza = id;
        this.zzb = displayName;
        this.zzc = description;
        this.zzd = drawable;
        this.zze = d;
        this.zzf = d2;
        this.zzg = d3;
        this.zzh = options;
        this.zzi = currentOption;
    }

    public static /* synthetic */ zziex zza(zziex zziexVar, String str, String str2, String str3, Drawable drawable, double d, double d2, double d3, List list, DoubleRangeStyleOption currentOption, int i, Object obj) {
        String id = zziexVar.zza;
        String displayName = zziexVar.zzb;
        String description = zziexVar.zzc;
        Drawable drawable2 = zziexVar.zzd;
        double d4 = zziexVar.zze;
        double d5 = zziexVar.zzf;
        double d6 = zziexVar.zzg;
        List options = zziexVar.zzh;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        return new zziex(id, displayName, description, drawable2, d4, d5, d6, options, currentOption);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziex)) {
            return false;
        }
        zziex zziexVar = (zziex) obj;
        return Intrinsics.areEqual(this.zza, zziexVar.zza) && Intrinsics.areEqual(this.zzb, zziexVar.zzb) && Intrinsics.areEqual(this.zzc, zziexVar.zzc) && Intrinsics.areEqual(this.zzd, zziexVar.zzd) && Double.compare(this.zze, zziexVar.zze) == 0 && Double.compare(this.zzf, zziexVar.zzf) == 0 && Double.compare(this.zzg, zziexVar.zzg) == 0 && Intrinsics.areEqual(this.zzh, zziexVar.zzh) && Intrinsics.areEqual(this.zzi, zziexVar.zzi);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final DoubleRangeStyleOption getCurrentOption() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting
    public final double getDefaultValue() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final String getDescription() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final String getDisplayName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final Drawable getIcon() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final String getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting
    public final double getMaximumValue() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting
    public final double getMinimumValue() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final List<DoubleRangeStyleOption> getOptions() {
        return this.zzh;
    }

    public final int hashCode() {
        return (((((((((((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + Double.hashCode(this.zze)) * 31) + Double.hashCode(this.zzf)) * 31) + Double.hashCode(this.zzg)) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        int length3 = String.valueOf(str3).length();
        Drawable drawable = this.zzd;
        int length4 = drawable.toString().length();
        double d = this.zze;
        int length5 = String.valueOf(d).length();
        double d2 = this.zzf;
        int length6 = String.valueOf(d2).length();
        double d3 = this.zzg;
        int length7 = String.valueOf(d3).length();
        List list = this.zzh;
        int length8 = list.toString().length();
        DoubleRangeStyleOption doubleRangeStyleOption = this.zzi;
        StringBuilder sb = new StringBuilder(length + 49 + length2 + 14 + length3 + 7 + length4 + 15 + length5 + 15 + length6 + 15 + length7 + 10 + length8 + 16 + String.valueOf(doubleRangeStyleOption).length() + 1);
        sb.append("DoubleRangeUserStyleSettingImpl(id=");
        sb.append(str);
        sb.append(", displayName=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", minimumValue=");
        sb.append(d);
        sb.append(", maximumValue=");
        sb.append(d2);
        sb.append(", defaultValue=");
        sb.append(d3);
        sb.append(", options=");
        sb.append(list);
        sb.append(", currentOption=");
        sb.append(doubleRangeStyleOption);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ StyleOption getCurrentOption() {
        return this.zzi;
    }
}
