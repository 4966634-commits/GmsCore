package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziew extends CustomValueUserStyleSetting {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final List zze;
    private final CustomValueStyleOption zzf;

    public zziew(String id, String displayName, String description, Drawable drawable, List options, CustomValueStyleOption currentOption) {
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

    public static /* synthetic */ zziew zza(zziew zziewVar, String str, String str2, String str3, Drawable drawable, List list, CustomValueStyleOption currentOption, int i, Object obj) {
        String id = zziewVar.zza;
        String displayName = zziewVar.zzb;
        String description = zziewVar.zzc;
        Drawable drawable2 = zziewVar.zzd;
        List options = zziewVar.zze;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        return new zziew(id, displayName, description, drawable2, options, currentOption);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziew)) {
            return false;
        }
        zziew zziewVar = (zziew) obj;
        return Intrinsics.areEqual(this.zza, zziewVar.zza) && Intrinsics.areEqual(this.zzb, zziewVar.zzb) && Intrinsics.areEqual(this.zzc, zziewVar.zzc) && Intrinsics.areEqual(this.zzd, zziewVar.zzd) && Intrinsics.areEqual(this.zze, zziewVar.zze) && Intrinsics.areEqual(this.zzf, zziewVar.zzf);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final CustomValueStyleOption getCurrentOption() {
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final List<CustomValueStyleOption> getOptions() {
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
        CustomValueStyleOption customValueStyleOption = this.zzf;
        return zzifb.zza(customValueStyleOption, list, drawable, str3, str2, new StringBuilder(length + 49 + length2 + 14 + length3 + 7 + length4 + 10 + length5 + 16 + String.valueOf(customValueStyleOption).length() + 1), str, "CustomValueUserStyleSettingImpl(id=");
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ StyleOption getCurrentOption() {
        return this.zzf;
    }
}
