package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzctp implements FlowCollector {
    final /* synthetic */ zzcts zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;

    public zzctp(zzcts zzctsVar, String str, int i) {
        this.zza = zzctsVar;
        this.zzb = str;
        this.zzc = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(zzgpt zzgptVar, Continuation continuation) {
        zzcto zzctoVar;
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        long j;
        if (continuation instanceof zzcto) {
            zzctoVar = (zzcto) continuation;
            int i = zzctoVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzctoVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzctoVar = new zzcto(this, continuation);
            }
        }
        Object obj = zzctoVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzctoVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (zzgptVar == zzgpt.zzb) {
                String[] strArr = zzcts.zzg;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked("WatchSetup flow has finished, starting CDM Permission Sync", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                Ref.LongRef longRef3 = new Ref.LongRef();
                zzcts zzctsVar = this.zza;
                String str3 = this.zzb;
                int i3 = this.zzc;
                long jNanoTime = System.nanoTime();
                zzctoVar.zze = longRef3;
                zzctoVar.zzf = longRef3;
                zzctoVar.zza = jNanoTime;
                zzctoVar.zzd = 1;
                if (zzctsVar.zzh(str3, i3, zzctoVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef3;
                longRef2 = longRef;
                j = jNanoTime;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = zzctoVar.zza;
        longRef2 = zzctoVar.zzf;
        longRef = zzctoVar.zze;
        ResultKt.throwOnFailure(obj);
        longRef2.element = System.nanoTime() - j;
        longRef.element /= 1000000;
        String[] strArr2 = zzcts.zzg;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            long j2 = longRef.element;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 28);
            sb2.append("CDM Permission Sync took ");
            sb2.append(j2);
            sb2.append(" ms");
            for (String str4 : StringsKt.chunked(sb2.toString(), length)) {
                String str5 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.i(strArr2[0], sb3.toString());
            }
        }
        return Unit.INSTANCE;
    }
}
