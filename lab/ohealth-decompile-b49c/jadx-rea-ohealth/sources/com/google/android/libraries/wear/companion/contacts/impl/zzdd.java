package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcyb;
import com.google.android.gms.internal.wear_companion.zziy;
import com.google.android.gms.internal.wear_companion.zzkg;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzdd implements zzcyb {
    private final zzbib zza;
    private final String zzb;

    public zzdd(zzbib capabilityManager) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        this.zza = capabilityManager;
        String strZzb = zzbne.zzb("WatchSyncCapabilityChec");
        zzbni.zzb(strZzb);
        this.zzb = strZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzcyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzdb zzdbVar;
        if (continuation instanceof zzdb) {
            zzdbVar = (zzdb) continuation;
            int i = zzdbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdbVar = new zzdb(this, continuation);
            }
        }
        zzdb zzdbVar2 = zzdbVar;
        Object objZzc = zzdbVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdbVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zza;
            String strZza = zzkg.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzdbVar2.zzc = 1;
            objZzc = zzbibVar.zzc(strZza, false, zzdbVar2);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(!((Collection) objZzc).isEmpty());
        if (!boolBoxBoolean.booleanValue()) {
            String str = this.zzb;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Periodic full sync is supported on watch.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
        }
        return boolBoxBoolean;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzcyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzdc zzdcVar;
        Set set;
        Set set2;
        if (continuation instanceof zzdc) {
            zzdcVar = (zzdc) continuation;
            int i = zzdcVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdcVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdcVar = new zzdc(this, continuation);
            }
        }
        zzdc zzdcVar2 = zzdcVar;
        Object objZzc = zzdcVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdcVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zza;
            String strZza = zzkg.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzdcVar2.zzd = 1;
            objZzc = zzbibVar.zzc(strZza, false, zzdcVar2);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) zzdcVar2.zza;
            ResultKt.throwOnFailure(objZzc);
            set2 = (Set) objZzc;
            if (!set.isEmpty() || set2.isEmpty()) {
                if (set.isEmpty()) {
                    String str = this.zzb;
                    if (Log.isLoggable(str, 4)) {
                        Iterator<String> it = StringsKt.chunked("Skip periodic full sync v2 because watches do not support v1.", 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.i(str, it.next());
                        }
                    }
                }
                if (set2.isEmpty()) {
                    String str2 = this.zzb;
                    if (Log.isLoggable(str2, 4)) {
                        Iterator<String> it2 = StringsKt.chunked("Skip periodic full sync v2 because watches do not support v2.", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.i(str2, it2.next());
                        }
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (set.size() == set2.size()) {
                String str3 = this.zzb;
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Support periodic full sync v2 because all watches support both v1 and v2.", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str3, it3.next());
                    }
                }
                return Boxing.boxBoolean(true);
            }
            String str4 = this.zzb;
            if (Log.isLoggable(str4, 4)) {
                Iterator<String> it4 = StringsKt.chunked("Skip periodic full sync v2 because not all watches support both v1 and v2.", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str4, it4.next());
                }
            }
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(objZzc);
        zzbib zzbibVar2 = this.zza;
        Set set3 = (Set) objZzc;
        String strZza2 = zzkg.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getCapability(...)");
        zzdcVar2.zza = set3;
        zzdcVar2.zzd = 2;
        Object objZzc2 = zzbibVar2.zzc(strZza2, false, zzdcVar2);
        if (objZzc2 != coroutine_suspended) {
            set = set3;
            objZzc = objZzc2;
            set2 = (Set) objZzc;
            if (set.isEmpty()) {
            }
            if (set.isEmpty()) {
            }
            if (set2.isEmpty()) {
            }
            return Boxing.boxBoolean(false);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzcyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Continuation continuation) {
        zzda zzdaVar;
        if (continuation instanceof zzda) {
            zzdaVar = (zzda) continuation;
            int i = zzdaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdaVar = new zzda(this, continuation);
            }
        }
        zzda zzdaVar2 = zzdaVar;
        Object objZzc = zzdaVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdaVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzbib zzbibVar = this.zza;
            String strZza = zziy.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzdaVar2.zzc = 1;
            objZzc = zzbibVar.zzc(strZza, false, zzdaVar2);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        String str = this.zzb;
        Set set = (Set) objZzc;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(set).length() + 51);
            Objects.toString(set);
            Iterator<String> it = StringsKt.chunked("Tethered two way sync is supported on watch nodes: ".concat(String.valueOf(set)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return set;
    }
}
