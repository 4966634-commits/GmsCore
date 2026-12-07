package com.google.android.libraries.wear.companion.setup.status.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzgpt;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/status/impl/PersistentSetupStatusReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/google/android/libraries/wear/companion/setup/status/impl/SetupStatusModelImpl;", "setupStatusModel", "Lcom/google/android/libraries/wear/companion/setup/status/impl/SetupStatusModelImpl;", "getSetupStatusModel", "()Lcom/google/android/libraries/wear/companion/setup/status/impl/SetupStatusModelImpl;", "setSetupStatusModel", "(Lcom/google/android/libraries/wear/companion/setup/status/impl/SetupStatusModelImpl;)V", "Companion", "ReceiverSubcomponent", "java.com.google.android.libraries.wear.companion.setup.status.impl_impl"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PersistentSetupStatusReceiver extends BroadcastReceiver {
    public static final zza zza = new zza(null);
    public zzg zzb;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, final Intent intent) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!Intrinsics.areEqual(intent.getAction(), "com.google.android.libraries.wear.companion.setup.status.ACTION_SETUP_STATUS_CHANGED")) {
            zzf.zza.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.setup.status.impl.zzc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "Unknown action: ".concat(String.valueOf(intent.getAction()));
                }
            });
            return;
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(PersistentSetupStatusReceiver.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        Serializable serializableExtra = intent.getSerializableExtra("SETUP_STATUS");
        if (serializableExtra == null) {
            throw new IllegalStateException("Missing extra: setup status");
        }
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.setup.status.SetupStatus");
        final zzgpt zzgptVar = (zzgpt) serializableExtra;
        zzf.zza.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.setup.status.impl.zzb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgpt zzgptVar2 = zzgptVar;
                new StringBuilder(zzgptVar2.toString().length() + 31);
                zzgptVar2.toString();
                return "Received updated setup status: ".concat(zzgptVar2.toString());
            }
        });
        zzg zzgVar = this.zzb;
        if (zzgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setupStatusModel");
            zzgVar = null;
        }
        zzgVar.zza().tryEmit(zzgptVar);
    }
}
