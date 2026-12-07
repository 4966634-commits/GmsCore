package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public interface zzdks {
    static /* synthetic */ Object zzi(zzdks zzdksVar, String str, SendChannel sendChannel, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar, String str2, zzdly zzdlyVar, CoroutineDispatcher coroutineDispatcher, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            zztVar = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            zzdlyVar = null;
        }
        if ((i & 32) != 0) {
            coroutineDispatcher = null;
        }
        return zzdksVar.zzh(str, sendChannel, zztVar, str2, zzdlyVar, coroutineDispatcher, continuation);
    }

    Object zza(String str, Continuation continuation);

    void zzb();

    Object zzc(Continuation continuation);

    Object zzd(Continuation continuation);

    void zze(zzdly zzdlyVar);

    Object zzf(String str, SendChannel sendChannel, String str2, zzdly zzdlyVar, Continuation continuation);

    Object zzg(String str, String str2, String str3, zzdly zzdlyVar, Continuation continuation);

    Object zzh(String str, SendChannel sendChannel, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar, String str2, zzdly zzdlyVar, CoroutineDispatcher coroutineDispatcher, Continuation continuation);

    Object zzj(String str, String str2, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation);

    Object zzk(String str, String str2, SendChannel sendChannel, zzdly zzdlyVar, Continuation continuation);

    void zzl(String str, zzdly zzdlyVar);

    Object zzm(String str, Configuration.CompanionService companionService, zzdly zzdlyVar, Continuation continuation);
}
