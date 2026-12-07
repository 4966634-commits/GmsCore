package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziez extends ListUserStyleSetting {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final Drawable zzd;
    private final List zze;
    private final ListStyleOption zzf;

    public zziez(String id, String displayName, String description, Drawable drawable, List options, ListStyleOption currentOption) {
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

    public static /* synthetic */ zziez zza(zziez zziezVar, String str, String str2, String str3, Drawable drawable, List list, ListStyleOption currentOption, int i, Object obj) {
        String id = zziezVar.zza;
        String displayName = zziezVar.zzb;
        String description = zziezVar.zzc;
        Drawable drawable2 = zziezVar.zzd;
        List options = zziezVar.zze;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(currentOption, "currentOption");
        return new zziez(id, displayName, description, drawable2, options, currentOption);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziez)) {
            return false;
        }
        zziez zziezVar = (zziez) obj;
        return Intrinsics.areEqual(this.zza, zziezVar.zza) && Intrinsics.areEqual(this.zzb, zziezVar.zzb) && Intrinsics.areEqual(this.zzc, zziezVar.zzc) && Intrinsics.areEqual(this.zzd, zziezVar.zzd) && Intrinsics.areEqual(this.zze, zziezVar.zze) && Intrinsics.areEqual(this.zzf, zziezVar.zzf);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final ListStyleOption getCurrentOption() {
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

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting, com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final List<ListStyleOption> getOptions() {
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
        ListStyleOption listStyleOption = this.zzf;
        return zzifb.zza(listStyleOption, list, drawable, str3, str2, new StringBuilder(length + 42 + length2 + 14 + length3 + 7 + length4 + 10 + length5 + 16 + String.valueOf(listStyleOption).length() + 1), str, "ListUserStyleSettingImpl(id=");
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting
    public final /* synthetic */ StyleOption getCurrentOption() {
        return this.zzf;
    }
}
