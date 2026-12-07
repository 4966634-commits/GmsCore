package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzcgr implements zzdsr {
    public static final zzcgm zza = new zzcgm(null);
    private static final String zzd;
    private final zzbib zzb;
    private final zzbmi zzc;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zze;

    static {
        String strZzb = zzbne.zzb("SdkCapabilitiesStartup");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzcgr(zzbib capabilityManager, zzbmi mainCoroutineDispatcher, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel) {
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        this.zzb = capabilityManager;
        this.zzc = mainCoroutineDispatcher;
        this.zze = setupStatusModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0072 -> B:21:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(Continuation continuation) {
        zzcgn zzcgnVar;
        Iterator it;
        zzcgn zzcgnVar2;
        if (continuation instanceof zzcgn) {
            zzcgnVar = (zzcgn) continuation;
            int i = zzcgnVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcgnVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcgnVar = new zzcgn(this, continuation);
            }
        }
        Object obj = zzcgnVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcgnVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            it = zzcgl.zza().iterator();
            zzcgnVar2 = zzcgnVar;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = zzcgnVar.zze;
            Iterator it2 = (Iterator) zzcgnVar.zza;
            ResultKt.throwOnFailure(obj);
            Object zza2 = ((Result) obj).getZza();
            zzcgnVar2 = zzcgnVar;
            if (Result.m4803isSuccessimpl(zza2)) {
                zzbia zzbiaVar = (zzbia) zza2;
                String str2 = zzd;
                if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                    Iterator<String> it3 = StringsKt.chunked(zzbiaVar == zzbia.zza ? "Capability added: ".concat(String.valueOf(str)) : "Capability already exists: ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.d(str2, it3.next());
                    }
                }
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str3 = zzd;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it4 = StringsKt.chunked("Failed to add capability: ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                    while (it4.hasNext()) {
                        Log.w(str3, it4.next(), exc);
                    }
                }
            }
            it = it2;
            if (it.hasNext()) {
                str = (String) it.next();
                String str4 = zzd;
                zzcgo zzcgoVar = new zzcgo(this, str, null);
                zzcgnVar2.zza = it;
                zzcgnVar2.zze = str;
                zzcgnVar2.zzd = 1;
                Object objZza = zzcjl.zza(str4, 1000L, 4000L, 2.0d, zzcgoVar, zzcgnVar2);
                if (objZza == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it2 = it;
                zza2 = objZza;
                if (Result.m4803isSuccessimpl(zza2)) {
                }
                Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(zza2);
                if (objM4798errorOrNullimpl2 != null) {
                }
                it = it2;
                if (it.hasNext()) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        zzbmi zzbmiVar = this.zzc;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzcgp(this, null), 3, null);
        FlowKt.launchIn(FlowKt.onEach(this.zze.zzb(), new zzcgq(this, null)), CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()));
    }
}
