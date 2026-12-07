package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzifg implements WatchFace {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final zzchg zzd;
    private final RecyclableDrawable zze;
    private final boolean zzf;
    private final boolean zzg;
    private final ThirdPartyWatchFaceConfigModel zzh;
    private final String zzi;
    private final double zzj;
    private final int zzk;
    private final List zzl;
    private final ComponentName zzm;

    public zzifg(String displayName, String packageName, String className, zzchg zzchgVar, RecyclableDrawable recyclablePreview, boolean z, boolean z2, ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel, String companionConfigAction, double d, int i, List flavors) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        Intrinsics.checkNotNullParameter(thirdPartyWatchFaceConfigModel, "thirdPartyWatchFaceConfigModel");
        Intrinsics.checkNotNullParameter(companionConfigAction, "companionConfigAction");
        Intrinsics.checkNotNullParameter(flavors, "flavors");
        this.zza = displayName;
        this.zzb = packageName;
        this.zzc = className;
        this.zzd = zzchgVar;
        this.zze = recyclablePreview;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = thirdPartyWatchFaceConfigModel;
        this.zzi = companionConfigAction;
        this.zzj = d;
        this.zzk = i;
        this.zzl = flavors;
        this.zzm = new ComponentName(packageName, className);
    }

    public static /* synthetic */ zzifg zze(zzifg zzifgVar, String str, String str2, String str3, zzchg zzchgVar, RecyclableDrawable recyclableDrawable, boolean z, boolean z2, ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel, String str4, double d, int i, List flavors, int i2, Object obj) {
        String displayName = zzifgVar.zza;
        String packageName = zzifgVar.zzb;
        String className = zzifgVar.zzc;
        zzchg zzchgVar2 = zzifgVar.zzd;
        RecyclableDrawable recyclablePreview = zzifgVar.zze;
        boolean z3 = zzifgVar.zzf;
        boolean z4 = zzifgVar.zzg;
        ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel2 = zzifgVar.zzh;
        String companionConfigAction = zzifgVar.zzi;
        double d2 = zzifgVar.zzj;
        int i3 = zzifgVar.zzk;
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        Intrinsics.checkNotNullParameter(thirdPartyWatchFaceConfigModel2, "thirdPartyWatchFaceConfigModel");
        Intrinsics.checkNotNullParameter(companionConfigAction, "companionConfigAction");
        Intrinsics.checkNotNullParameter(flavors, "flavors");
        return new zzifg(displayName, packageName, className, zzchgVar2, recyclablePreview, z3, z4, thirdPartyWatchFaceConfigModel2, companionConfigAction, d2, i3, flavors);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzifg)) {
            return false;
        }
        zzifg zzifgVar = (zzifg) obj;
        return Intrinsics.areEqual(this.zza, zzifgVar.zza) && Intrinsics.areEqual(this.zzb, zzifgVar.zzb) && Intrinsics.areEqual(this.zzc, zzifgVar.zzc) && Intrinsics.areEqual(this.zzd, zzifgVar.zzd) && Intrinsics.areEqual(this.zze, zzifgVar.zze) && this.zzf == zzifgVar.zzf && this.zzg == zzifgVar.zzg && Intrinsics.areEqual(this.zzh, zzifgVar.zzh) && Intrinsics.areEqual(this.zzi, zzifgVar.zzi) && Double.compare(this.zzj, zzifgVar.zzj) == 0 && this.zzk == zzifgVar.zzk && Intrinsics.areEqual(this.zzl, zzifgVar.zzl);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getClassName() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getDisplayName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final List<WatchFaceFlavor> getFlavors() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getPackageName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final /* synthetic */ Drawable getPreviewImageDrawable() {
        zzchg zzchgVar = this.zzd;
        if (zzchgVar != null) {
            return zzchgVar.zza();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final RecyclableDrawable getRecyclablePreview() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final boolean getSupportsBuiltInEditor() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final boolean getSupportsMultipleFavoriteInstances() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final ThirdPartyWatchFaceConfigModel getThirdPartyWatchFaceConfigModel() {
        return this.zzh;
    }

    public final int hashCode() {
        int iHashCode = (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
        zzchg zzchgVar = this.zzd;
        return (((((((((((((((((iHashCode * 31) + (zzchgVar == null ? 0 : zzchgVar.hashCode())) * 31) + this.zze.hashCode()) * 31) + Boolean.hashCode(this.zzf)) * 31) + Boolean.hashCode(this.zzg)) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode()) * 31) + Double.hashCode(this.zzj)) * 31) + Integer.hashCode(this.zzk)) * 31) + this.zzl.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        int length3 = String.valueOf(str3).length();
        boolean z = this.zzg;
        int length4 = String.valueOf(z).length();
        ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel = this.zzh;
        int length5 = String.valueOf(thirdPartyWatchFaceConfigModel).length();
        String str4 = this.zzi;
        int length6 = String.valueOf(str4).length();
        double d = this.zzj;
        int length7 = String.valueOf(d).length();
        int i = this.zzk;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 14 + length3 + 25 + length4 + 33 + length5 + 25 + length6 + 8 + length7 + 16 + String.valueOf(i).length() + 1);
        sb.append("WatchFace(displayName='");
        sb.append(str);
        sb.append("', packageName='");
        sb.append(str2);
        sb.append("', className='");
        sb.append(str3);
        sb.append("', supportsBuiltInEditor=");
        sb.append(z);
        sb.append(", thirdPartyWatchFaceConfigModel=");
        sb.append(thirdPartyWatchFaceConfigModel);
        sb.append(", companionConfigAction='");
        sb.append(str4);
        sb.append("', rank=");
        sb.append(d);
        sb.append(", promoPosition=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zzi;
    }

    public final double zzb() {
        return this.zzj;
    }

    public final int zzc() {
        return this.zzk;
    }

    public final ComponentName zzd() {
        return this.zzm;
    }

    public /* synthetic */ zzifg(String str, String str2, String str3, zzchg zzchgVar, RecyclableDrawable recyclableDrawable, boolean z, boolean z2, ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel, String str4, double d, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, zzchgVar, recyclableDrawable, z, z2, thirdPartyWatchFaceConfigModel, str4, d, i, CollectionsKt.emptyList());
    }
}
