package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfmm implements zzfkk {
    public zzbpe zza;
    public zzfmp zzb;
    private final Context zzc;
    private final zzcta zzd;
    private final zzdsw zze;
    private ComponentActivity zzf;
    private final zzfmr zzg;
    private final zzfmv zzh;
    private final DefaultLifecycleObserver zzi;
    private final zzfml zzj;

    public zzfmm(Context appContext, zzcta companionDeviceManagerWrapper, zzgcu appsModel, zzdsw invisibleActivityProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(companionDeviceManagerWrapper, "companionDeviceManagerWrapper");
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        this.zzc = appContext;
        this.zzd = companionDeviceManagerWrapper;
        this.zze = invisibleActivityProvider;
        this.zzg = new zzfmr(appContext, appsModel);
        this.zzh = new zzfmv(appContext, companionDeviceManagerWrapper);
        this.zzj = new zzfml(this);
        this.zzi = new zzfmk(this);
    }

    public static /* synthetic */ void zzh(zzfmm zzfmmVar, ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
        Intrinsics.checkNotNullParameter(componentActivity, "componentActivity");
        Intrinsics.checkNotNullParameter(zzeVar, "<unused var>");
        zzfmmVar.zzf = componentActivity;
        zzfmmVar.zze(zzfmmVar.zzd.zza() ? zzfmmVar.zzh : zzfmmVar.zzg);
        componentActivity.getLifecycle().addObserver(zzfmmVar.zzi);
        zzfmmVar.zzd().zze(zzfmmVar.zzj);
        zzfmmVar.zzd().zzc(componentActivity);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final boolean zza() {
        return this.zzg.zzf();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final SingleValueStream zzb() {
        this.zze.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzfmj
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzfmm.zzh(this.zza, componentActivity, zzeVar);
            }
        });
        zzbpe zzbpeVar = new zzbpe(null);
        Intrinsics.checkNotNullParameter(zzbpeVar, "<set-?>");
        this.zza = zzbpeVar;
        return zzc().zzc();
    }

    public final zzbpe zzc() {
        zzbpe zzbpeVar = this.zza;
        if (zzbpeVar != null) {
            return zzbpeVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessGrantedStreamSource");
        return null;
    }

    public final zzfmp zzd() {
        zzfmp zzfmpVar = this.zzb;
        if (zzfmpVar != null) {
            return zzfmpVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationAccessRequestModel");
        return null;
    }

    public final void zze(zzfmp zzfmpVar) {
        Intrinsics.checkNotNullParameter(zzfmpVar, "<set-?>");
        this.zzb = zzfmpVar;
    }

    public final void zzf(boolean z) {
        Lifecycle lifecycle;
        zzc().zzb(Boolean.valueOf(z));
        ComponentActivity componentActivity = this.zzf;
        if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.zzi);
        }
        ComponentActivity componentActivity2 = this.zzf;
        if (componentActivity2 != null) {
            componentActivity2.finish();
        }
        this.zzf = null;
        zzd().zzd();
    }

    public final void zzg() {
        String str = zzfmn.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Fallback model required.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzd().zzd();
        zze(this.zzg);
        zzd().zze(this.zzj);
        if (this.zzf != null) {
            zzfmp zzfmpVarZzd = zzd();
            ComponentActivity componentActivity = this.zzf;
            Intrinsics.checkNotNull(componentActivity);
            zzfmpVarZzd.zzc(componentActivity);
        }
    }
}
