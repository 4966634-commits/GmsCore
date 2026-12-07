package com.google.android.gms.internal.wear_companion;

import androidx.annotation.AnyThread;
import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public interface zzbkz {
    @AnyThread
    nkm zza(String str, MessageClient.OnMessageReceivedListener onMessageReceivedListener);

    @AnyThread
    void zzb(String str, MessageClient.OnMessageReceivedListener onMessageReceivedListener);

    @AnyThread
    void zzc(String str, zzbld zzbldVar, String str2);

    @AnyThread
    void zzd(String str, zzbld zzbldVar, String str2);
}
