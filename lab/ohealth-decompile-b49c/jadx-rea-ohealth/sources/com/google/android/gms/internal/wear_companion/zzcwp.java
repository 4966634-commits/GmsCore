package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ConsentClient;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzcwp {
    @Deprecated(message = "Use getConsentStatusForWatch", replaceWith = @ReplaceWith(expression = "getConsentStatusWatch(peerId)", imports = {}))
    Object zza(Continuation continuation);

    Object zzb(String str, Continuation continuation);

    Object zzc(ConsentClient.OnConsentChangedListener onConsentChangedListener, Continuation continuation);

    Object zzd(ConsentClient.OnConsentChangedListener onConsentChangedListener, Continuation continuation);

    Object zze(String str, String str2, boolean z, Continuation continuation);

    Object zzf(String str, String str2, boolean z, Continuation continuation);

    @Deprecated(message = "Use recordOptInForWatch")
    Object zzg(String str, int i, boolean z, Continuation continuation);

    Object zzh(int i, boolean z, String str, Continuation continuation);

    Object zzi(String str, Continuation continuation);
}
