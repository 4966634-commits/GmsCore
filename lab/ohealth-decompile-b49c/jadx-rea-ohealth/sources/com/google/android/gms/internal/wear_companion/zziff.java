package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceFlavor;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziff implements FavoriteWatchFace {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final int zzd;
    private final zzchg zze;
    private final boolean zzf;
    private final boolean zzg;
    private final ThirdPartyWatchFaceConfigModel zzh;
    private final String zzi;
    private final double zzj;
    private final int zzk;
    private final RecyclableDrawable zzl;
    private final String zzm;
    private final Set zzn;
    private final zzhyt zzo;
    private final List zzp;
    private LiveWatchFaceEditor zzq;
    private final ComponentName zzr;
    private final zzifj zzs;

    public zziff(String displayName, String packageName, String className, int i, zzchg zzchgVar, boolean z, boolean z2, ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel, String companionConfigAction, double d, int i2, zzifj zzifjVar, RecyclableDrawable recyclablePreview, String instanceId, Set watchCapabilities, zzhyt zzhytVar) {
        List listZza;
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(thirdPartyWatchFaceConfigModel, "thirdPartyWatchFaceConfigModel");
        Intrinsics.checkNotNullParameter(companionConfigAction, "companionConfigAction");
        Intrinsics.checkNotNullParameter(recyclablePreview, "recyclablePreview");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(watchCapabilities, "watchCapabilities");
        this.zza = displayName;
        this.zzb = packageName;
        this.zzc = className;
        this.zzd = i;
        this.zze = zzchgVar;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = thirdPartyWatchFaceConfigModel;
        this.zzi = companionConfigAction;
        this.zzj = d;
        this.zzk = i2;
        this.zzs = zzifjVar;
        this.zzl = recyclablePreview;
        this.zzm = instanceId;
        this.zzn = watchCapabilities;
        this.zzo = zzhytVar;
        this.zzp = (zzhytVar == null || (listZza = zzhytVar.zza()) == null) ? CollectionsKt.emptyList() : listZza;
        this.zzr = new ComponentName(packageName, className);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziff)) {
            return false;
        }
        zziff zziffVar = (zziff) obj;
        return Intrinsics.areEqual(this.zza, zziffVar.zza) && Intrinsics.areEqual(this.zzb, zziffVar.zzb) && Intrinsics.areEqual(this.zzc, zziffVar.zzc) && this.zzd == zziffVar.zzd && Intrinsics.areEqual(this.zze, zziffVar.zze) && this.zzf == zziffVar.zzf && this.zzg == zziffVar.zzg && Intrinsics.areEqual(this.zzh, zziffVar.zzh) && Intrinsics.areEqual(this.zzi, zziffVar.zzi) && Double.compare(this.zzj, zziffVar.zzj) == 0 && this.zzk == zziffVar.zzk && Intrinsics.areEqual(this.zzs, zziffVar.zzs) && Intrinsics.areEqual(this.zzl, zziffVar.zzl) && Intrinsics.areEqual(this.zzm, zziffVar.zzm) && Intrinsics.areEqual(this.zzn, zziffVar.zzn) && Intrinsics.areEqual(this.zzo, zziffVar.zzo);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getClassName() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getDisplayName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace
    public final int getFavoriteId() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final List<WatchFaceFlavor> getFlavors() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace
    public final String getInstanceId() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace
    public final LiveWatchFaceEditor getLiveEditor() {
        LiveWatchFaceEditor liveWatchFaceEditorZza = this.zzq;
        if (liveWatchFaceEditorZza == null) {
            zzifj zzifjVar = this.zzs;
            liveWatchFaceEditorZza = zzifjVar != null ? zzifjVar.zza(this) : null;
        }
        this.zzq = liveWatchFaceEditorZza;
        return liveWatchFaceEditorZza;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final String getPackageName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final /* synthetic */ Drawable getPreviewImageDrawable() {
        zzchg zzchgVar = this.zze;
        if (zzchgVar != null) {
            return zzchgVar.zza();
        }
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.WatchFace
    public final RecyclableDrawable getRecyclablePreview() {
        return this.zzl;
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
        int iHashCode = (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Integer.hashCode(this.zzd);
        zzchg zzchgVar = this.zze;
        int iHashCode2 = ((((((((((((((iHashCode * 31) + (zzchgVar == null ? 0 : zzchgVar.hashCode())) * 31) + Boolean.hashCode(this.zzf)) * 31) + Boolean.hashCode(this.zzg)) * 31) + this.zzh.hashCode()) * 31) + this.zzi.hashCode()) * 31) + Double.hashCode(this.zzj)) * 31) + Integer.hashCode(this.zzk)) * 31;
        zzifj zzifjVar = this.zzs;
        int iHashCode3 = (((((((iHashCode2 + (zzifjVar == null ? 0 : zzifjVar.hashCode())) * 31) + this.zzl.hashCode()) * 31) + this.zzm.hashCode()) * 31) + this.zzn.hashCode()) * 31;
        zzhyt zzhytVar = this.zzo;
        return iHashCode3 + (zzhytVar != null ? zzhytVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        int length3 = String.valueOf(str3).length();
        int i = this.zzd;
        int length4 = String.valueOf(i).length();
        boolean z = this.zzg;
        int length5 = String.valueOf(z).length();
        ThirdPartyWatchFaceConfigModel thirdPartyWatchFaceConfigModel = this.zzh;
        int length6 = String.valueOf(thirdPartyWatchFaceConfigModel).length();
        String str4 = this.zzi;
        int length7 = String.valueOf(str4).length();
        double d = this.zzj;
        int length8 = String.valueOf(d).length();
        int i2 = this.zzk;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 14 + length3 + 14 + length4 + 24 + length5 + 33 + length6 + 25 + length7 + 8 + length8 + 16 + String.valueOf(i2).length() + 1);
        sb.append("FavoriteWatchFace(displayName='");
        sb.append(str);
        sb.append("', packageName='");
        sb.append(str2);
        sb.append("', className='");
        sb.append(str3);
        sb.append("', favoriteId=");
        sb.append(i);
        sb.append(", supportsBuiltInEditor=");
        sb.append(z);
        sb.append(", thirdPartyWatchFaceConfigModel=");
        sb.append(thirdPartyWatchFaceConfigModel);
        sb.append(", companionConfigAction='");
        sb.append(str4);
        sb.append("', rank=");
        sb.append(d);
        sb.append(", promoPosition=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public final Set zza() {
        return this.zzn;
    }

    public final zzhyt zzb() {
        return this.zzo;
    }

    public final void zzc(LiveWatchFaceEditor liveWatchFaceEditor) {
        this.zzq = liveWatchFaceEditor;
    }

    public final ComponentName zzd() {
        return this.zzr;
    }

    public final zzifj zze() {
        return this.zzs;
    }
}
