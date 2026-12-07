package com.oplus.aiunit.vision;

import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;

/* loaded from: classes12.dex */
public final /* synthetic */ class jb8 implements MessageClient.OnMessageReceivedListener {
    public final /* synthetic */ mb8 i;

    public /* synthetic */ jb8(mb8 mb8Var) {
        this.i = mb8Var;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws IllegalArgumentException {
        this.i.g(messageEvent);
    }
}
