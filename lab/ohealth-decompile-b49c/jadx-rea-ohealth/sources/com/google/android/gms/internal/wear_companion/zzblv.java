package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.OpenForTesting;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzblv {
    public static final zzblt zza = new zzblt(null);
    private static final String zzd;
    private final NodeClient zzb;
    private String zzc;

    static {
        String strZzb = zzbne.zzb("LocalNodeIdProvider");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzblv(NodeClient nodeClient) {
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        this.zzb = nodeClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzblv zzblvVar, Continuation continuation) {
        zzblu zzbluVar;
        Object objZzc;
        if (continuation instanceof zzblu) {
            zzbluVar = (zzblu) continuation;
            int i = zzbluVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbluVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbluVar = new zzblu(zzblvVar, continuation);
            }
        }
        Object obj = zzbluVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbluVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = zzblvVar.zzc;
            if (str != null) {
                String str2 = zzd;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked("Cached node Id: ".concat(str), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str2, it.next());
                    }
                }
                return str;
            }
            String str3 = zzd;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Requesting node Id...", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str3, it2.next());
                }
            }
            nkm<Node> localNode = zzblvVar.zzb.getLocalNode();
            Intrinsics.checkNotNullExpressionValue(localNode, "getLocalNode(...)");
            zzbluVar.zzd = zzblvVar;
            zzbluVar.zzc = 1;
            objZzc = zzbiy.zzc(localNode, zzbluVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzblvVar = zzbluVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            objZzc = ((Node) objZzc).getId();
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            String str4 = (String) objZzc;
            String str5 = zzd;
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Retrieved node Id: ".concat(String.valueOf(str4)), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str5, it3.next());
                }
            }
            zzblvVar.zzc = str4;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str6 = zzd;
            if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                Iterator<String> it4 = StringsKt.chunked("Failed to fetch node Id", 4064 - str6.length()).iterator();
                while (it4.hasNext()) {
                    Log.d(str6, it4.next(), exc);
                }
            }
        }
        return objZzc;
    }

    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }
}
