package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdqh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdqj zzb;
    final /* synthetic */ Watch zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdqh(zzdqj zzdqjVar, Watch watch, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdqjVar;
        this.zzc = watch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdqh(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdqh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            Watch watch = this.zzc;
            zzdqj zzdqjVar = this.zzb;
            String[] strArr = zzdqj.zzh;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String peerId = watch.getPeerId();
                com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = zzdqjVar.zzb;
                int iZzc = zzfVar.zzc();
                String strZzf = zzfVar.zzf();
                StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 3 + strZzf.length());
                sb.append(iZzc);
                sb.append(" / ");
                sb.append(strZzf);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(peerId).length() + 30 + string.length());
                sb2.append("[");
                sb2.append(peerId);
                sb2.append("] Writing carrier config for ");
                sb2.append(string);
                for (String str2 : StringsKt.chunked(sb2.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb3.append(str3);
                    sb3.append(" ");
                    sb3.append(str2);
                    Log.d(strArr[0], sb3.toString());
                }
            }
            zzdey zzdeyVar = zzdqjVar.zzd;
            int iZzc2 = zzdqjVar.zzb.zzc();
            List listZzd = zzdqjVar.zzb.zzd();
            boolean zZzs = zzdqjVar.zzb.zzs();
            boolean zZzt = zzdqjVar.zzb.zzt();
            this.zza = 1;
            if (zzdeyVar.zzq(iZzc2, listZzd, zZzs, zZzt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
