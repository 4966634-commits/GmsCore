package com.oplus.aiunit.vision;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class beq extends xfq {
    public final /* synthetic */ ceq b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public beq(ceq ceqVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(ceqVar);
        this.b = ceqVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
                throw runtimeException;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 59);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i);
            Log.e("TransformedResultImpl", sb.toString());
            return;
        }
        hbe hbeVar = (hbe) message.obj;
        ceq ceqVar = this.b;
        synchronized (ceqVar.g()) {
            try {
                ceq ceqVar2 = (ceq) ise.l(ceqVar.f());
                if (hbeVar == null) {
                    ceqVar2.d(new Status(13, "Transform returned null"));
                } else if (hbeVar instanceof wdq) {
                    ceqVar2.d(((wdq) hbeVar).a());
                } else {
                    ceqVar2.c(hbeVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
