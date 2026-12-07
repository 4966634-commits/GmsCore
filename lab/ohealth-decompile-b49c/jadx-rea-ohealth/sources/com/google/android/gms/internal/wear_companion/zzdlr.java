package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdlr extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    int zzf;
    final /* synthetic */ zzdlt zzg;
    final /* synthetic */ String zzh;
    final /* synthetic */ String zzi;
    final /* synthetic */ SendChannel zzj;
    final /* synthetic */ zzdly zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdlr(zzdlt zzdltVar, String str, zzdly zzdlyVar, String str2, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.zzg = zzdltVar;
        this.zzh = str;
        this.zzk = zzdlyVar;
        this.zzi = str2;
        this.zzj = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdlr(this.zzg, this.zzh, this.zzk, this.zzi, this.zzj, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdlr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x02b0, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdks.zzi(r8, r6, r5, null, null, r9, null, r16, 44, null) == r10) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x030c, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzdks.zzi(r8, r6, r5, r3, null, r9, null, r16, 40, null) == r10) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0280, code lost:
    
        if (r0 != r10) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[PHI: r0 r4
  0x008f: PHI (r0v5 com.google.android.gms.internal.wear_companion.zzfeb) = 
  (r0v2 com.google.android.gms.internal.wear_companion.zzfeb)
  (r0v8 com.google.android.gms.internal.wear_companion.zzfeb)
 binds: [B:18:0x008d, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r4v7 java.lang.Object) = (r4v5 java.lang.Object), (r4v10 java.lang.Object) binds: [B:18:0x008d, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0266  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzfeb zzfebVar;
        Object objZzW;
        Object objZzh;
        Object objZzX;
        zzfdw zzfdwVar;
        zzdlt zzdltVar;
        String str;
        SendChannel sendChannel;
        zzdly zzdlyVar;
        Object objZzf;
        List list;
        WatchProfileInfo watchProfileInfo;
        Object objZzao;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.zzf) {
            case 0:
                ResultKt.throwOnFailure(obj);
                zzfebVar = new zzfeb();
                String str2 = this.zzi;
                zzfebVar.zzl(str2 == null ? "" : str2);
                zzfebVar.zzo(str2);
                zzdlt zzdltVar2 = this.zzg;
                String str3 = this.zzh;
                this.zza = zzfebVar;
                this.zzf = 1;
                objZzW = zzdltVar2.zzW(str3, this);
                if (objZzW != coroutine_suspended) {
                    zzdlt zzdltVar3 = this.zzg;
                    zzdly zzdlyVar2 = this.zzk;
                    zzdme zzdmeVar = zzdltVar3.zzr;
                    this.zza = zzfebVar;
                    this.zzf = 2;
                    objZzh = zzdmeVar.zzh((zzdlx) objZzW, zzdlyVar2, this);
                    if (objZzh != coroutine_suspended) {
                        if (!(objZzh instanceof zzdki)) {
                            zzdlt zzdltVar4 = this.zzg;
                            zzfef zzfefVarZzw = zzdlt.zzw(zzdltVar4, zzdltVar4.zzd.zzL());
                            this.zza = null;
                            this.zzf = 3;
                            objZzX = zzdltVar4.zzX(zzfebVar, zzfefVarZzw, this);
                            if (objZzX != coroutine_suspended) {
                                zzfdwVar = (zzfdw) objZzX;
                                if (zzfdwVar == null) {
                                    zzdltVar = this.zzg;
                                    str = this.zzh;
                                    sendChannel = this.zzj;
                                    zzdlyVar = this.zzk;
                                    com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVarZzah = zzdltVar.zzah(zzfdwVar.zzb(), zzfdwVar.zzg());
                                    String strZzb = zzdgx.zzb();
                                    if (zzbne.zza() ? Log.isLoggable(strZzb, 3) : Log.isLoggable(strZzb, 4)) {
                                        int iZzg = zzfdwVar.zzg();
                                        StringBuilder sb = new StringBuilder(String.valueOf(iZzg).length() + 29);
                                        sb.append("Start subscription response: ");
                                        sb.append(iZzg);
                                        Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
                                        while (it.hasNext()) {
                                            Log.d(strZzb, it.next());
                                        }
                                    }
                                    int iZzg2 = zzfdwVar.zzg();
                                    if (iZzg2 == 1007) {
                                        if (zzdltVar.zzd.zzu() == com.google.android.libraries.wear.companion.esim.carrier.zzg.zzd) {
                                            com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzr zzrVar = zzdnr.zze;
                                            this.zzf = 7;
                                            break;
                                        }
                                        return zzdko.zza;
                                    }
                                    if (iZzg2 == 2001) {
                                        zzfel zzfelVarZzh = zzfdwVar.zzh();
                                        return Intrinsics.areEqual(zzfelVarZzh != null ? zzfelVarZzh.zzc() : null, "403") ? zzdkj.zza : zzdkm.zza;
                                    }
                                    if (iZzg2 == 3010) {
                                        return new zzdkk(zzwVarZzah);
                                    }
                                    if (iZzg2 == 4001) {
                                        return zzdkm.zza;
                                    }
                                    if (iZzg2 == 3001) {
                                        return new zzdkc(zzwVarZzah);
                                    }
                                    if (iZzg2 == 3002) {
                                        return zzdkd.zza;
                                    }
                                    switch (iZzg2) {
                                        case 1001:
                                            return zzwVarZzah == null ? zzdkm.zza : new zzdkq(zzwVarZzah);
                                        case 1002:
                                        case 1005:
                                            this.zzf = 6;
                                            break;
                                        case 1003:
                                            return zzwVarZzah == null ? zzdkm.zza : new zzdkn(zzwVarZzah);
                                        case 1004:
                                            zzdey zzdeyVar = zzdltVar.zze;
                                            this.zza = zzdltVar;
                                            this.zzb = str;
                                            this.zzc = sendChannel;
                                            this.zzd = zzdlyVar;
                                            this.zze = zzfdwVar;
                                            this.zzf = 4;
                                            objZzf = zzdeyVar.zzf(str, this);
                                            if (objZzf != coroutine_suspended) {
                                                list = (List) objZzf;
                                                if (list == null) {
                                                    Iterator it2 = list.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            next = it2.next();
                                                            String iccid = ((WatchProfileInfo) next).getIccid();
                                                            zzfeg zzfegVarZzc = zzfdwVar.zzc();
                                                            if (Intrinsics.areEqual(iccid, zzfegVarZzc != null ? zzfegVarZzc.zzc() : null)) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    watchProfileInfo = (WatchProfileInfo) next;
                                                } else {
                                                    watchProfileInfo = null;
                                                }
                                                if (watchProfileInfo != null) {
                                                    zzfeg zzfegVarZzc2 = zzfdwVar.zzc();
                                                    this.zza = null;
                                                    this.zzb = null;
                                                    this.zzc = null;
                                                    this.zzd = null;
                                                    this.zze = null;
                                                    this.zzf = 5;
                                                    objZzao = zzdltVar.zzao(str, zzfegVarZzc2, sendChannel, zzdlyVar, this);
                                                    break;
                                                } else {
                                                    String strZzb2 = zzdgx.zzb();
                                                    if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                                                        Iterator<String> it3 = StringsKt.chunked("Profile already installed", 4064 - strZzb2.length()).iterator();
                                                        while (it3.hasNext()) {
                                                            Log.d(strZzb2, it3.next());
                                                        }
                                                    }
                                                    return zzdko.zza;
                                                }
                                            }
                                            break;
                                        default:
                                            if (zzfdwVar.zzf() != zzfeo.SUCCESS) {
                                                String strZzb3 = zzdgx.zzb();
                                                if (Log.isLoggable(strZzb3, 6)) {
                                                    int iZzg3 = zzfdwVar.zzg();
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzg3).length() + 36);
                                                    sb2.append("Start subscription failed with code ");
                                                    sb2.append(iZzg3);
                                                    Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - strZzb3.length()).iterator();
                                                    while (it4.hasNext()) {
                                                        Log.e(strZzb3, it4.next());
                                                    }
                                                }
                                                return zzdki.zza;
                                            }
                                            String strZzb4 = zzdgx.zzb();
                                            if (zzbne.zza() ? Log.isLoggable(strZzb4, 3) : Log.isLoggable(strZzb4, 4)) {
                                                int iZzg4 = zzfdwVar.zzg();
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(iZzg4).length() + 46);
                                                sb3.append("Start subscription succeeded, result code = (");
                                                sb3.append(iZzg4);
                                                sb3.append(")");
                                                Iterator<String> it5 = StringsKt.chunked(sb3.toString(), 4064 - strZzb4.length()).iterator();
                                                while (it5.hasNext()) {
                                                    Log.d(strZzb4, it5.next());
                                                }
                                            }
                                            return zzdko.zza;
                                    }
                                } else {
                                    String strZzb5 = zzdgx.zzb();
                                    if (Log.isLoggable(strZzb5, 6)) {
                                        Iterator<String> it6 = StringsKt.chunked("Start subscription failed", 4064 - strZzb5.length()).iterator();
                                        while (it6.hasNext()) {
                                            Log.e(strZzb5, it6.next());
                                        }
                                    }
                                }
                            }
                        }
                        return zzdki.zza;
                    }
                }
                return coroutine_suspended;
            case 1:
                zzfebVar = (zzfeb) this.zza;
                ResultKt.throwOnFailure(obj);
                objZzW = obj;
                zzdlt zzdltVar32 = this.zzg;
                zzdly zzdlyVar22 = this.zzk;
                zzdme zzdmeVar2 = zzdltVar32.zzr;
                this.zza = zzfebVar;
                this.zzf = 2;
                objZzh = zzdmeVar2.zzh((zzdlx) objZzW, zzdlyVar22, this);
                if (objZzh != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                zzfebVar = (zzfeb) this.zza;
                ResultKt.throwOnFailure(obj);
                objZzh = obj;
                if (!(objZzh instanceof zzdki)) {
                }
                return zzdki.zza;
            case 3:
                ResultKt.throwOnFailure(obj);
                objZzX = obj;
                zzfdwVar = (zzfdw) objZzX;
                if (zzfdwVar == null) {
                }
                break;
            case 4:
                zzfdwVar = (zzfdw) this.zze;
                zzdly zzdlyVar3 = (zzdly) this.zzd;
                sendChannel = (SendChannel) this.zzc;
                str = (String) this.zzb;
                zzdltVar = (zzdlt) this.zza;
                ResultKt.throwOnFailure(obj);
                zzdlyVar = zzdlyVar3;
                objZzf = obj;
                list = (List) objZzf;
                if (list == null) {
                }
                if (watchProfileInfo != null) {
                }
                break;
            case 5:
                ResultKt.throwOnFailure(obj);
                objZzao = obj;
                zzdkr zzdkrVar = (zzdkr) objZzao;
                return zzdkrVar instanceof zzdkg ? zzdko.zza : zzdkrVar instanceof zzdkf ? zzdkm.zza : zzdkp.zza;
            case 6:
                ResultKt.throwOnFailure(obj);
                return zzdko.zza;
            default:
                ResultKt.throwOnFailure(obj);
                return zzdko.zza;
        }
    }
}
