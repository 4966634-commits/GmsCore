package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.MessageApi;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class zzkx implements MessageApi {
    private static final hbe zza(c cVar, MessageApi.MessageListener messageListener, IntentFilter[] intentFilterArr) {
        return cVar.a(new zzkv(cVar, messageListener, cVar.g(messageListener), intentFilterArr, null));
    }

    @Override // com.google.android.gms.wearable.MessageApi
    public final hbe<Status> addListener(c cVar, MessageApi.MessageListener messageListener) {
        return zza(cVar, messageListener, new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.MESSAGE_RECEIVED")});
    }

    @Override // com.google.android.gms.wearable.MessageApi
    public final hbe<Status> removeListener(c cVar, MessageApi.MessageListener messageListener) {
        return cVar.a(new zzku(this, cVar, messageListener));
    }

    @Override // com.google.android.gms.wearable.MessageApi
    public final hbe<MessageApi.SendMessageResult> sendMessage(c cVar, String str, String str2, byte[] bArr) {
        return cVar.a(new zzkt(this, cVar, str, str2, bArr));
    }

    @Override // com.google.android.gms.wearable.MessageApi
    public final hbe<Status> addListener(c cVar, MessageApi.MessageListener messageListener, Uri uri, int i) {
        ise.m(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return zza(cVar, messageListener, new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.MESSAGE_RECEIVED", uri, i)});
    }
}
