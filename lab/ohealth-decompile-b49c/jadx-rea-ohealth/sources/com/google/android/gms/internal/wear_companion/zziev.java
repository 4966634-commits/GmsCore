package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziev extends ComplicationsUserStyleSetting {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final List zze;
    private final zzieu zzf;

    public zziev(String id, String displayName, String description, Drawable drawable, List options, zzieu currentOption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        this.zza = id;
        this.zzb = displayName;
        this.zzc = description;
        this.zzd = drawable;
        this.zze = options;
        this.zzf = currentOption;
    }

    public static /* synthetic */ zziev zzb(zziev zzievVar, String str, String str2, String str3, Drawable drawable, List list, zzieu currentOption, int i, Object obj) {
        String id = zzievVar.zza;
        String displayName = zzievVar.zzb;
        String description = zzievVar.zzc;
        Drawable drawable2 = zzievVar.zzd;
        List options = zzievVar.zze;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        return new zziev(id, displayName, description, drawable2, options, currentOption);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziev)) {
            return false;
        }
        zziev zzievVar = (zziev) obj;
        return Intrinsics.areEqual(this.zza, zzievVar.zza) && Intrinsics.areEqual(this.zzb, zzievVar.zzb) && Intrinsics.areEqual(this.zzc, zzievVar.zzc) && Intrinsics.areEqual(this.zzd, zzievVar.zzd) && Intrinsics.areEqual(this.zze, zzievVar.zze) && Intrinsics.areEqual(this.zzf, zzievVar.zzf);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ ComplicationsStyleOption getCurrentOption() {
        return this.zzf;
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final List<ComplicationsStyleOption> getOptions() {
        return this.zze;
    }

    public final int hashCode() {
        return (((((((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode();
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
        List list = this.zze;
        int length5 = list.toString().length();
        zzieu zzieuVar = this.zzf;
        return zzifb.zza(zzieuVar, list, drawable, str3, str2, new StringBuilder(length + 51 + length2 + 14 + length3 + 7 + length4 + 10 + length5 + 16 + String.valueOf(zzieuVar).length() + 1), str, "ComplicationsUserStyleSettingImpl(id=");
    }

    public final zzieu zza() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ StyleOption getCurrentOption() {
        return this.zzf;
    }
}
