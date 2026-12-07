package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.wearable.linkservice.sdk.IWearableCallback;
import com.oplus.wearable.linkservice.sdk.common.Status;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class k6p implements wo2<Void> {
    public IWearableCallback a;

    public k6p(IWearableCallback iWearableCallback) {
        this.a = iWearableCallback;
    }

    @Override // com.oplus.aiunit.vision.wo2
    public void a(Throwable th, int i) {
        String localizedMessage;
        if (this.a != null) {
            if (th == null) {
                localizedMessage = AbstractJsonLexerKt.NULL;
            } else {
                try {
                    localizedMessage = th.getLocalizedMessage();
                } catch (RemoteException e) {
                    r6p.b("WearableCallback", "onError: " + e.getMessage());
                }
            }
            this.a.onResult(new Status(i, localizedMessage));
            r6p.k("WearableCallback", "onError dispatch code=" + i + " " + localizedMessage);
        }
        this.a = null;
    }

    @Override // com.oplus.aiunit.vision.wo2
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onSuccess(Void r4) {
        IWearableCallback iWearableCallback = this.a;
        if (iWearableCallback != null) {
            try {
                iWearableCallback.onResult(Status.SUCCESS);
                r6p.a("WearableCallback", "onSuccess dispatch");
            } catch (RemoteException e) {
                r6p.b("WearableCallback", "onSuccess: " + e.getMessage());
            }
        }
        this.a = null;
    }
}
