package com.google.android.gms.internal.wear_companion;

import androidx.annotation.AnyThread;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface zzbla {
    static /* synthetic */ SingleValueStream zzb(zzbla zzblaVar, String str, String str2, byte[] bArr, MessageOptions messageOptions, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = new byte[0];
        }
        return zzblaVar.zza(str, str2, bArr, null);
    }

    static /* synthetic */ Object zzd(zzbla zzblaVar, String str, String str2, byte[] bArr, MessageOptions messageOptions, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = new byte[0];
        }
        byte[] bArr2 = bArr;
        if ((i & 8) != 0) {
            messageOptions = null;
        }
        return zzblaVar.zzc(str, str2, bArr2, messageOptions, continuation);
    }

    @AnyThread
    SingleValueStream zza(String str, String str2, byte[] bArr, MessageOptions messageOptions);

    Object zzc(String str, String str2, byte[] bArr, MessageOptions messageOptions, Continuation continuation);
}
