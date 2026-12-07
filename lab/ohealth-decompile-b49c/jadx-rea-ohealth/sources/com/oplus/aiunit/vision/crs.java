package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class crs implements Handler.Callback {
    public final /* synthetic */ yts i;

    public /* synthetic */ crs(yts ytsVar, byte[] bArr) {
        Objects.requireNonNull(ytsVar);
        this.i = ytsVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            yts ytsVar = this.i;
            synchronized (ytsVar.i()) {
                try {
                    zks zksVar = (zks) message.obj;
                    los losVar = (los) ytsVar.i().get(zksVar);
                    if (losVar != null && losVar.g()) {
                        if (losVar.d()) {
                            losVar.a("GmsClientSupervisor");
                        }
                        ytsVar.i().remove(zksVar);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        yts ytsVar2 = this.i;
        synchronized (ytsVar2.i()) {
            try {
                zks zksVar2 = (zks) message.obj;
                los losVar2 = (los) ytsVar2.i().get(zksVar2);
                if (losVar2 != null && losVar2.e() == 3) {
                    String strValueOf = String.valueOf(zksVar2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentNameI = losVar2.i();
                    if (componentNameI == null) {
                        componentNameI = zksVar2.c();
                    }
                    if (componentNameI == null) {
                        String strB = zksVar2.b();
                        ise.l(strB);
                        componentNameI = new ComponentName(strB, "unknown");
                    }
                    losVar2.onServiceDisconnected(componentNameI);
                }
            } finally {
            }
        }
        return true;
    }
}
