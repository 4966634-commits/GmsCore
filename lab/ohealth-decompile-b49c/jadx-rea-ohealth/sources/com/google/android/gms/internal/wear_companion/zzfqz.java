package com.google.android.gms.internal.wear_companion;

import android.companion.DeviceNotAssociatedException;
import android.util.Log;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzfqz extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ int zzb;
    final /* synthetic */ zzfrd zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfqz(zzfrd zzfrdVar, String str, Continuation continuation) {
        super(3, continuation);
        this.zzc = zzfrdVar;
        this.zzd = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        zzfqz zzfqzVar = new zzfqz(this.zzc, this.zzd, (Continuation) obj3);
        zzfqzVar.zze = (FlowCollector) obj;
        zzfqzVar.zzb = iIntValue;
        return zzfqzVar.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x013c, code lost:
    
        if (r2.emit(r4, r17) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x013e, code lost:
    
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01a7, code lost:
    
        if (r2.emit(r3, r17) != r1) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws DeviceNotAssociatedException {
        FlowCollector flowCollector;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        boolean z2 = true;
        boolean z3 = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.zze;
            int i2 = this.zzb;
            zzfrd zzfrdVar = this.zzc;
            String[] strArr = zzfrdVar.zzq;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 17);
                sb.append("connectionState: ");
                sb.append(i2);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    boolean z4 = z3;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[z4 ? 1 : 0], sb2.toString());
                    z3 = z4 ? 1 : 0;
                }
            }
            z = z3;
            if (i2 == -9) {
                String[] strArr2 = zzfrdVar.zzq;
                if (Log.isLoggable(strArr2[z ? 1 : 0], 4)) {
                    for (String str3 : StringsKt.chunked("Received FAILED_CANCELLED, aborting phone switching", (4063 - strArr2[1].length()) - strArr2[z ? 1 : 0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.i(strArr2[z ? 1 : 0], sb3.toString());
                    }
                }
                PhoneSwitchingStatus phoneSwitchingStatus = PhoneSwitchingStatus.ABORTED;
                this.zza = 3;
            } else if (i2 == 6) {
                String[] strArr3 = zzfrdVar.zzq;
                if (Log.isLoggable(strArr3[z ? 1 : 0], 4)) {
                    for (String str5 : StringsKt.chunked("Received ASSOCIATION_TERMINATED, old phone switching completed; dissociating watch", (4063 - strArr3[1].length()) - strArr3[z ? 1 : 0].length())) {
                        String str6 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb4.append(str6);
                        sb4.append(" ");
                        sb4.append(str5);
                        Log.i(strArr3[z ? 1 : 0], sb4.toString());
                    }
                }
                List listZzf = zzfrdVar.zze().zzf();
                String str7 = this.zzd;
                if (listZzf.contains(str7)) {
                    zzfrdVar.zze().zzi(str7);
                }
                this.zze = flowCollector;
                this.zza = 1;
                if (zzfrdVar.zzE(this) != coroutine_suspended) {
                    PhoneSwitchingStatus phoneSwitchingStatus2 = PhoneSwitchingStatus.COMPLETED;
                    this.zze = null;
                    this.zza = 2;
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            z2 = false;
        } else {
            flowCollector = (FlowCollector) this.zze;
            ResultKt.throwOnFailure(obj);
            z = false;
            PhoneSwitchingStatus phoneSwitchingStatus22 = PhoneSwitchingStatus.COMPLETED;
            this.zze = null;
            this.zza = 2;
        }
        return Boxing.boxBoolean(z2);
    }
}
