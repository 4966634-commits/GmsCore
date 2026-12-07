package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhyf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzhyg zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhyf(zzhyg zzhygVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhygVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhyf zzhyfVar = new zzhyf(this.zzc, continuation);
        zzhyfVar.zze = obj;
        return zzhyfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhyf) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0152, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r3, r6, r17) != r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzf;
        ProducerScope producerScope;
        final zzhye zzhyeVar;
        ProducerScope producerScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope3 = (ProducerScope) this.zze;
            zzhyg zzhygVar = this.zzc;
            zzhye zzhyeVar2 = new zzhye(zzhygVar, producerScope3);
            String[] strArr = zzhygVar.zzf;
            boolean z = false;
            if (Log.isLoggable(strArr[0], 3)) {
                for (String str : StringsKt.chunked("Registering for data events", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[z2 ? 1 : 0], sb.toString());
                    z = z2 ? 1 : 0;
                }
            }
            boolean z3 = z;
            zzhygVar.zzd.zzc(zzhygVar.zzb, "settings/home_info", zzhyeVar2);
            String[] strArr2 = zzhygVar.zzf;
            if (Log.isLoggable(strArr2[z3 ? 1 : 0], 3)) {
                for (String str3 : StringsKt.chunked("Read version info from data client", (4063 - strArr2[1].length()) - strArr2[z3 ? 1 : 0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.d(strArr2[z3 ? 1 : 0], sb2.toString());
                }
            }
            zzbjd zzbjdVar = zzhygVar.zzc;
            String str5 = zzhygVar.zzb;
            this.zze = producerScope3;
            this.zza = zzhyeVar2;
            this.zzb = 1;
            objZzf = zzbjdVar.zzf(str5, "settings/home_info", this);
            if (objZzf != coroutine_suspended) {
                producerScope = producerScope3;
                zzhyeVar = zzhyeVar2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzhyeVar = (zzhye) this.zza;
            producerScope = (ProducerScope) this.zze;
            ResultKt.throwOnFailure(obj);
            objZzf = obj;
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzhyeVar = (zzhye) this.zza;
            producerScope2 = (ProducerScope) this.zze;
            ResultKt.throwOnFailure(obj);
            final zzhyg zzhygVar2 = this.zzc;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhyd
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhyg zzhygVar3 = zzhygVar2;
                    zzhygVar3.zzd.zzf(zzhygVar3.zzb, "settings/home_info", zzhyeVar);
                    return Unit.INSTANCE;
                }
            };
            this.zze = null;
            this.zza = null;
            this.zzb = 3;
        }
        zzhyc zzhycVar = new zzhyc(this.zzc, producerScope, null);
        this.zze = producerScope;
        this.zza = zzhyeVar;
        this.zzb = 2;
        if (((zzbja) objZzf).zze(zzhycVar, this) != coroutine_suspended) {
            producerScope2 = producerScope;
            final zzhyg zzhygVar22 = this.zzc;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhyd
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhyg zzhygVar3 = zzhygVar22;
                    zzhygVar3.zzd.zzf(zzhygVar3.zzb, "settings/home_info", zzhyeVar);
                    return Unit.INSTANCE;
                }
            };
            this.zze = null;
            this.zza = null;
            this.zzb = 3;
        }
        return coroutine_suspended;
    }
}
