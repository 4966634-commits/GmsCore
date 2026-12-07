package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdlb extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzdlt zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ SendChannel zzf;
    final /* synthetic */ com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zzg;
    final /* synthetic */ String zzh;
    final /* synthetic */ String zzi;
    final /* synthetic */ zzdly zzj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdlb(zzdlt zzdltVar, String str, SendChannel sendChannel, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar, String str2, zzdly zzdlyVar, String str3, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzdltVar;
        this.zze = str;
        this.zzf = sendChannel;
        this.zzg = zztVar;
        this.zzh = str2;
        this.zzj = zzdlyVar;
        this.zzi = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdlb(this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzj, this.zzi, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdlb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
    
        if (r3 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x011d, code lost:
    
        if (r4.zza(r2, r3, r17) != r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0172, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r2, r4, r17) == r1) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[PHI: r2 r3
  0x00b6: PHI (r2v11 kotlin.jvm.internal.Ref$ObjectRef) = (r2v9 kotlin.jvm.internal.Ref$ObjectRef), (r2v18 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:31:0x00b4, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]
  0x00b6: PHI (r3v8 kotlin.jvm.functions.Function1) = (r3v3 kotlin.jvm.functions.Function1), (r3v13 kotlin.jvm.functions.Function1) binds: [B:31:0x00b4, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt] */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZze;
        zzdla zzdlaVar;
        Ref.ObjectRef objectRef;
        Object objInvoke;
        Function1 function1;
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzq zzqVar;
        String strZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdlt zzdltVar = this.zzd;
            String str = this.zze;
            zzdey zzdeyVar = zzdltVar.zze;
            this.zzc = 1;
            objZze = zzdeyVar.zze(str, this);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objZze = obj;
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 3) {
                objectRef = (Ref.ObjectRef) this.zzb;
                ?? r3 = (Function1) this.zza;
                ResultKt.throwOnFailure(obj);
                zzdlaVar = r3;
                objInvoke = obj;
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzx zzxVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzx) objInvoke;
                if (!(zzxVar instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzw)) {
                    return Unit.INSTANCE;
                }
                objectRef.element = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzw) zzxVar).zza();
                function1 = zzdlaVar;
                zzqVar = this.zzd.zzq;
                this.zza = function1;
                this.zzb = objectRef;
                this.zzc = 4;
                if (zzqVar.zzb(this) != coroutine_suspended) {
                    strZzb = zzdgx.zzb();
                    if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                    }
                    com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzq zzqVar2 = this.zzd.zzq;
                    com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt) objectRef.element;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = 5;
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            objectRef = (Ref.ObjectRef) this.zzb;
            function1 = (Function1) this.zza;
            ResultKt.throwOnFailure(obj);
            strZzb = zzdgx.zzb();
            if (!zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                Object obj2 = objectRef.element;
                new StringBuilder(String.valueOf(obj2).length() + 32);
                Objects.toString(obj2);
                Iterator<String> it = StringsKt.chunked("Start polling with poll method: ".concat(String.valueOf(obj2)), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.d(strZzb, it.next());
                }
            }
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzq zzqVar22 = this.zzd.zzq;
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt zztVar2 = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzt) objectRef.element;
            this.zza = null;
            this.zzb = null;
            this.zzc = 5;
        }
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) objZze;
        if (esimDeviceInfo != null) {
            zzdlt zzdltVar2 = this.zzd;
            if (zzdltVar2.zzaj(esimDeviceInfo)) {
                zzdlaVar = new zzdla(this.zzh, zzdltVar2, this.zze, esimDeviceInfo, this.zzj, this.zzf, new Ref.ObjectRef(), this.zzi, null);
                objectRef = new Ref.ObjectRef();
                ?? r32 = this.zzg;
                objectRef.element = r32;
                if (r32 == 0) {
                    this.zza = zzdlaVar;
                    this.zzb = objectRef;
                    this.zzc = 3;
                    objInvoke = zzdlaVar.invoke(this);
                } else {
                    function1 = zzdlaVar;
                    zzqVar = this.zzd.zzq;
                    this.zza = function1;
                    this.zzb = objectRef;
                    this.zzc = 4;
                    if (zzqVar.zzb(this) != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, 6)) {
            new StringBuilder(String.valueOf(esimDeviceInfo).length() + 55);
            Objects.toString(esimDeviceInfo);
            Iterator<String> it2 = StringsKt.chunked("Cannot checkProfilesStatus due to invalid device info: ".concat(String.valueOf(esimDeviceInfo)), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(strZzb2, it2.next());
            }
        }
        SendChannel sendChannel = this.zzf;
        zzdke zzdkeVar = zzdke.zza;
        this.zzc = 2;
    }
}
