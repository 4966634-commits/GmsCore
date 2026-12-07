package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageOptions;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzczp implements zzczl {
    public static final zzczm zza = new zzczm(null);
    private static final String zzc;
    private final zzbla zzb;

    static {
        String strZzb = zzbne.zzb("DeviceInfoManager");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzczp(zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = messageClientSender;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzczl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Continuation continuation) throws zzjkj {
        zzczo zzczoVar;
        if (continuation instanceof zzczo) {
            zzczoVar = (zzczo) continuation;
            int i = zzczoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzczoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzczoVar = new zzczo(this, continuation);
            }
        }
        zzczo zzczoVar2 = zzczoVar;
        Object objZzd = zzczoVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzczoVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzbla zzblaVar = this.zzb;
            MessageOptions messageOptions = new MessageOptions(1);
            zzczoVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, "/device_info/android_id", null, messageOptions, zzczoVar2, 4, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        byte[] bArr = (byte[]) objZzd;
        long jZza = 0;
        if (bArr == null) {
            return Boxing.boxLong(0L);
        }
        zzlw zzlwVarZzc = zzlw.zzc(bArr);
        Intrinsics.checkNotNullExpressionValue(zzlwVarZzc, "parseFrom(...)");
        int i3 = zzczn.zza[zzlwVarZzc.zzb().ordinal()];
        if (i3 == 1) {
            String str2 = zzc;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Android Id does not exist.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String str3 = zzc;
            if (Log.isLoggable(str3, 4)) {
                long jZza2 = zzlwVarZzc.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(jZza2).length() + 16);
                sb.append("got Android ID: ");
                sb.append(jZza2);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
            }
            jZza = zzlwVarZzc.zza();
        }
        return Boxing.boxLong(jZza);
    }
}
