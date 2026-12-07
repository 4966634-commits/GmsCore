package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class uy3 implements su9<IWearableListener> {
    public DeviceInfo a;
    public int b;

    public uy3(DeviceInfo deviceInfo, int i) {
        this.a = deviceInfo;
        this.b = i;
    }

    public static uy3 a(DeviceInfo deviceInfo, int i) {
        return new uy3(deviceInfo, i);
    }

    @Override // com.oplus.aiunit.vision.su9
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void execute(IWearableListener iWearableListener) {
        if (iWearableListener == null) {
            return;
        }
        int i = this.b;
        if (i == 2) {
            try {
                iWearableListener.onPeerConnected(this.a.toNode());
                return;
            } catch (RemoteException e) {
                r6p.b("ConnectionTask", "onPeerConnected Exception: " + e.getMessage());
                return;
            }
        }
        if (i != 3) {
            return;
        }
        try {
            iWearableListener.onPeerDisconnected(this.a.toNode());
        } catch (RemoteException e2) {
            r6p.b("ConnectionTask", "onPeerDisconnected Exception: " + e2.getMessage());
        }
    }

    public String toString() {
        return "ConnectionTask{mModuleInfo=" + this.a + ", mState=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
