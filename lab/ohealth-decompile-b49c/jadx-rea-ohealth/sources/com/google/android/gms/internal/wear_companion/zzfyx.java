package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.google.android.gms.activeunlock.SettingsClient;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfyx implements ActiveUnlockModel {
    public zzbmi zza;
    public Context zzb;
    public SettingsClient zzc;
    private final String zzd;
    private boolean zze;
    private final zzboq zzf;
    private final zzboq zzg;
    private final ValueStream zzh;
    private final ValueStream zzi;

    public zzfyx(String str) {
        zzdss zzdssVar;
        this.zzd = str;
        zzboq zzboqVar = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfyq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zza();
                return Unit.INSTANCE;
            }
        }, zzfyn.zza, null);
        this.zzf = zzboqVar;
        zzboq zzboqVar2 = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfyo
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zza();
                return Unit.INSTANCE;
            }
        }, zzfyp.zza, null);
        this.zzg = zzboqVar2;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzfyx.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        this.zzh = zzboqVar.zzc();
        this.zzi = zzboqVar2.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel
    public final Intent createActiveUnlockSettingsIntent() {
        Intent intentPutExtra = new Intent("com.google.android.gms.trustagent.activeunlock.primary.ui.activity.ActiveUnlockSettingsActivity.START").putExtra("EXTRA_COMPANION_DEVICE_BT_ADDRESS", this.zzd);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel
    public final ValueStream<String> getActiveUnlockTileSummary() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel
    public final String getActiveUnlockTileTitle() {
        Context context = this.zzb;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getString(R.string.active_unlock_brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel
    public final ValueStream<Boolean> isActiveUnlockSupported() {
        return this.zzh;
    }

    public final void zza() {
        String str = this.zzd;
        if (str == null || this.zze) {
            return;
        }
        this.zze = true;
        DeviceIdentifier deviceIdentifier = new DeviceIdentifier(str);
        zzbmi zzbmiVar = this.zza;
        if (zzbmiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
            zzbmiVar = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzfyw(this, deviceIdentifier, null), 3, null);
    }
}
