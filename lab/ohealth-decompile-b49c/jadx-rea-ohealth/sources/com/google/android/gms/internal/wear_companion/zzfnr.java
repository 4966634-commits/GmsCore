package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzfnr extends zzbld {
    public zzfnr(CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(String str, String str2, byte[] bArr, Continuation continuation) {
        try {
            zzamu zzamuVarZzb = zzamu.zzb(bArr);
            Intrinsics.checkNotNull(zzamuVarZzb);
            int iZze = zzamuVarZzb.zza().zze();
            int[] iArr = zzfnq.zza;
            int i = iZze - 1;
            if (iZze == 0) {
                throw null;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                String str3 = zzfns.zzi;
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it = StringsKt.chunked("Awaiting OTA status", 4064 - str3.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str3, it.next());
                    }
                }
            } else {
                if (i2 != 2) {
                    String str4 = zzfns.zzi;
                    if (Log.isLoggable(str4, 6)) {
                        Iterator<String> it2 = StringsKt.chunked("Received unsupported OTA status", 4064 - str4.length()).iterator();
                        while (it2.hasNext()) {
                            Log.e(str4, it2.next());
                        }
                    }
                    return Result.INSTANCE.createFailure(Unit.INSTANCE);
                }
                String str5 = zzfns.zzi;
                if (Log.isLoggable(str5, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Received NON_DAY_ZERO_OTA status", 4064 - str5.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str5, it3.next());
                    }
                }
            }
            zzamr zzamrVarZza = zzamr.zza();
            Intrinsics.checkNotNullExpressionValue(zzamrVarZza, "getDefaultInstance(...)");
            return zzamrVarZza.zzah();
        } catch (zzjkj e) {
            String str6 = zzfns.zzi;
            if (Log.isLoggable(str6, 6)) {
                Iterator<String> it4 = StringsKt.chunked("Invalid protobuf.", 4064 - str6.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str6, it4.next(), e);
                }
            }
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
    }
}
