package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdln extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzdlt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ zzdly zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdln(zzdlt zzdltVar, String str, zzdly zzdlyVar, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdltVar;
        this.zzd = str;
        this.zzg = zzdlyVar;
        this.zze = str2;
        this.zzf = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdln(this.zzc, this.zzd, this.zzg, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdln) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r9 == r0) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzfeb zzfebVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzfeb zzfebVar2 = new zzfeb();
            String str = this.zzf;
            zzfebVar2.zzl(str == null ? "" : str);
            zzfebVar2.zzo(str);
            zzdlt zzdltVar = this.zzc;
            String str2 = this.zzd;
            this.zza = zzfebVar2;
            this.zzb = 1;
            Object objZzW = zzdltVar.zzW(str2, this);
            if (objZzW != coroutine_suspended) {
                zzfebVar = zzfebVar2;
                obj = objZzW;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                zzfebVar = (zzfeb) this.zza;
                ResultKt.throwOnFailure(obj);
                if (!(obj instanceof zzdki)) {
                    zzdlt zzdltVar2 = this.zzc;
                    String str3 = this.zze;
                    zzfef zzfefVarZzw = zzdlt.zzw(zzdltVar2, zzdltVar2.zzd.zzL());
                    this.zza = null;
                    this.zzb = 3;
                    obj = zzdltVar2.zzY(str3, zzfebVar, zzfefVarZzw, this);
                }
                return zzdki.zza;
            }
            ResultKt.throwOnFailure(obj);
            zzfdh zzfdhVar = (zzfdh) obj;
            if (zzfdhVar == null) {
                String strZzb = zzdgx.zzb();
                if (Log.isLoggable(strZzb, 6)) {
                    Iterator<String> it = StringsKt.chunked("Change subscription failed", 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(strZzb, it.next());
                    }
                }
                return zzdki.zza;
            }
            zzdlt zzdltVar3 = this.zzc;
            String strZzb2 = zzdgx.zzb();
            if (zzbne.zza() ? Log.isLoggable(strZzb2, 3) : Log.isLoggable(strZzb2, 4)) {
                int iZzg = zzfdhVar.zzg();
                StringBuilder sb = new StringBuilder(String.valueOf(iZzg).length() + 34);
                sb.append("changeSubscription responded with ");
                sb.append(iZzg);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(strZzb2, it2.next());
                }
            }
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVarZzah = zzdltVar3.zzah(zzfdhVar.zzb(), zzfdhVar.zzg());
            int iZzg2 = zzfdhVar.zzg();
            if (iZzg2 == 1001) {
                return zzwVarZzah == null ? zzdkm.zza : new zzdkq(zzwVarZzah);
            }
            if (iZzg2 != 2001) {
                return iZzg2 != 3010 ? iZzg2 != 4001 ? iZzg2 != 1003 ? iZzg2 != 1004 ? iZzg2 != 3001 ? iZzg2 != 3002 ? zzdki.zza : zzdkd.zza : new zzdkc(zzwVarZzah) : zzdko.zza : zzwVarZzah == null ? zzdkm.zza : new zzdkn(zzwVarZzah) : zzdkm.zza : new zzdkk(zzwVarZzah);
            }
            zzfel zzfelVarZzh = zzfdhVar.zzh();
            return Intrinsics.areEqual(zzfelVarZzh != null ? zzfelVarZzh.zzc() : null, "403") ? zzdkj.zza : zzdkm.zza;
        }
        zzfebVar = (zzfeb) this.zza;
        ResultKt.throwOnFailure(obj);
        zzdlt zzdltVar4 = this.zzc;
        zzdly zzdlyVar = this.zzg;
        zzdme zzdmeVar = zzdltVar4.zzr;
        this.zza = zzfebVar;
        this.zzb = 2;
        obj = zzdmeVar.zzh((zzdlx) obj, zzdlyVar, this);
        if (obj != coroutine_suspended) {
            if (!(obj instanceof zzdki)) {
            }
            return zzdki.zza;
        }
        return coroutine_suspended;
    }
}
