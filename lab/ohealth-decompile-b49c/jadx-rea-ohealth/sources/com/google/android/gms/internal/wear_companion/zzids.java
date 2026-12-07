package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzids implements ComplicationProviderApp {
    private final String zza;
    private final String zzb;
    private final Drawable zzc;
    private final List zzd;

    public zzids(String packageName, String name, Drawable drawable, List providers) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.zza = packageName;
        this.zzb = name;
        this.zzc = drawable;
        this.zzd = providers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzids)) {
            return false;
        }
        zzids zzidsVar = (zzids) obj;
        return Intrinsics.areEqual(this.zza, zzidsVar.zza) && Intrinsics.areEqual(this.zzb, zzidsVar.zzb) && Intrinsics.areEqual(this.zzc, zzidsVar.zzc) && Intrinsics.areEqual(this.zzd, zzidsVar.zzd);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp
    public final Drawable getIcon() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp
    public final String getName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp
    public final String getPackageName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp
    public final List<ComplicationProvider> getProviders() {
        return this.zzd;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (((iHashCode * 31) + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        Drawable drawable = this.zzc;
        int length3 = String.valueOf(drawable).length();
        List list = this.zzd;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 7 + length3 + 12 + list.toString().length() + 1);
        sb.append("ComplicationProviderAppImpl(packageName=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", providers=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
