package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class i6c implements su9<IWearableListener> {
    public String a;
    public MessageEvent b;

    public i6c(String str, MessageEvent messageEvent) {
        this.a = str;
        this.b = messageEvent;
    }

    public static i6c a(String str, MessageEvent messageEvent) {
        return new i6c(str, messageEvent);
    }

    @Override // com.oplus.aiunit.vision.su9
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void execute(IWearableListener iWearableListener) {
        if (iWearableListener == null) {
            return;
        }
        try {
            iWearableListener.onMessageReceived(this.a, this.b);
        } catch (RemoteException e) {
            r6p.b("MessageTask", "onMessageReceived RemoteException : " + e.getMessage());
        }
    }

    public String toString() {
        return "MessageTask{mNodeId='" + this.a + "', mMessageEvent=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
