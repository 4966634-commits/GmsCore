package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzifa extends LongRangeUserStyleSetting {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final long zze;
    private final long zzf;
    private final long zzg;
    private final List zzh;
    private final LongRangeStyleOption zzi;

    public zzifa(String id, String displayName, String description, Drawable drawable, long j, long j2, long j3, List options, LongRangeStyleOption currentOption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        this.zza = id;
        this.zzb = displayName;
        this.zzc = description;
        this.zzd = drawable;
        this.zze = j;
        this.zzf = j2;
        this.zzg = j3;
        this.zzh = options;
        this.zzi = currentOption;
    }

    public static /* synthetic */ zzifa zza(zzifa zzifaVar, String str, String str2, String str3, Drawable drawable, long j, long j2, long j3, List list, LongRangeStyleOption currentOption, int i, Object obj) {
        String id = zzifaVar.zza;
        String displayName = zzifaVar.zzb;
        String description = zzifaVar.zzc;
        Drawable drawable2 = zzifaVar.zzd;
        long j4 = zzifaVar.zze;
        long j5 = zzifaVar.zzf;
        long j6 = zzifaVar.zzg;
        List options = zzifaVar.zzh;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        return new zzifa(id, displayName, description, drawable2, j4, j5, j6, options, currentOption);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzifa)) {
            return false;
        }
        zzifa zzifaVar = (zzifa) obj;
        return Intrinsics.areEqual(this.zza, zzifaVar.zza) && Intrinsics.areEqual(this.zzb, zzifaVar.zzb) && Intrinsics.areEqual(this.zzc, zzifaVar.zzc) && Intrinsics.areEqual(this.zzd, zzifaVar.zzd) && this.zze == zzifaVar.zze && this.zzf == zzifaVar.zzf && this.zzg == zzifaVar.zzg && Intrinsics.areEqual(this.zzh, zzifaVar.zzh) && Intrinsics.areEqual(this.zzi, zzifaVar.zzi);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final LongRangeStyleOption getCurrentOption() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting
    public final long getDefaultValue() {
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting
    public final long getMaximumValue() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting
    public final long getMinimumValue() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final List<LongRangeStyleOption> getOptions() {
        return this.zzh;
    }

    public final int hashCode() {
        return (((((((((((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + Long.hashCode(this.zze)) * 31) + Long.hashCode(this.zzf)) * 31) + Long.hashCode(this.zzg)) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode();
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
        long j = this.zze;
        int length5 = String.valueOf(j).length();
        long j2 = this.zzf;
        int length6 = String.valueOf(j2).length();
        long j3 = this.zzg;
        int length7 = String.valueOf(j3).length();
        List list = this.zzh;
        int length8 = list.toString().length();
        LongRangeStyleOption longRangeStyleOption = this.zzi;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 14 + length3 + 7 + length4 + 15 + length5 + 15 + length6 + 15 + length7 + 10 + length8 + 16 + String.valueOf(longRangeStyleOption).length() + 1);
        sb.append("LongRangeUserStyleSettingImpl(id=");
        sb.append(str);
        sb.append(", displayName=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", minimumValue=");
        sb.append(j);
        sb.append(", maximumValue=");
        sb.append(j2);
        sb.append(", defaultValue=");
        sb.append(j3);
        sb.append(", options=");
        sb.append(list);
        sb.append(", currentOption=");
        sb.append(longRangeStyleOption);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ StyleOption getCurrentOption() {
        return this.zzi;
    }
}
