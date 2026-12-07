package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public interface zzdey {
    void zza(String str, Function1 function1);

    void zzb(String str, Function1 function1);

    void zzc(String str, Function1 function1);

    void zzd(Function2 function2);

    Object zze(String str, Continuation continuation);

    Object zzf(String str, Continuation continuation);

    Object zzg(String str, String str2, String str3, boolean z, boolean z2, Continuation continuation);

    Object zzh(String str, String str2, boolean z, boolean z2, Continuation continuation);

    Object zzi(String str, String str2, String str3, Continuation continuation);

    Object zzj(String str, String str2, Continuation continuation);

    Object zzk(String str, String str2, Continuation continuation);

    Object zzl(String str, String str2, boolean z, boolean z2, Continuation continuation);

    Object zzm(String str, String str2, boolean z, Continuation continuation);

    Object zzn(String str, String str2, Continuation continuation);

    Object zzo(String str, ProfileActivation profileActivation, Continuation continuation);

    Object zzp(String str, Continuation continuation);

    Object zzq(int i, List list, boolean z, boolean z2, Continuation continuation);

    Object zzr(List list, Continuation continuation);
}
