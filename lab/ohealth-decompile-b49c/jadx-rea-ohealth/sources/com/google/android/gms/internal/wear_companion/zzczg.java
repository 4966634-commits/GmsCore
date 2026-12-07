package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzczg extends zzbld {
    final /* synthetic */ zzczj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzczg(zzczj zzczjVar, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = zzczjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(String str, String str2, byte[] bArr, Continuation continuation) {
        if (Intrinsics.areEqual(str2, zzczj.zzj)) {
            String str3 = zzczj.zzi;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("Received trigger_detach_prepare request from node: ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            zzczj zzczjVar = this.zza;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzczjVar.zzb), null, null, new zzczf(zzczjVar, str, null), 3, null);
            return new byte[0];
        }
        String str4 = zzczj.zzi;
        if (Log.isLoggable(str4, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 39 + String.valueOf(str).length());
            sb.append("Unsupported request path: ");
            sb.append(str2);
            sb.append(", from node: ");
            sb.append(str);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str4, it2.next());
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }
}
