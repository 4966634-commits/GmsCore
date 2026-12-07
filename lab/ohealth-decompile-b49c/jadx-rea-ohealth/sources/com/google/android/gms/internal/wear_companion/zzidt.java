package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidt implements ComplicationProvider {
    private final String zza;
    private final String zzb;
    private final Drawable zzc;
    private final List zzd;

    public zzidt(String componentName, String name, Drawable drawable, List supportedTypes) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        this.zza = componentName;
        this.zzb = name;
        this.zzc = drawable;
        this.zzd = supportedTypes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidt)) {
            return false;
        }
        zzidt zzidtVar = (zzidt) obj;
        return Intrinsics.areEqual(this.zza, zzidtVar.zza) && Intrinsics.areEqual(this.zzb, zzidtVar.zzb) && Intrinsics.areEqual(this.zzc, zzidtVar.zzc) && Intrinsics.areEqual(this.zzd, zzidtVar.zzd);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider
    public final String getComponentName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider
    public final Drawable getIcon() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider
    public final String getName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider
    public final List<ComplicationType> getSupportedTypes() {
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
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 7 + length3 + 17 + String.valueOf(list).length() + 1);
        sb.append("ComplicationProviderImpl(componentName=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", supportedTypes=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
