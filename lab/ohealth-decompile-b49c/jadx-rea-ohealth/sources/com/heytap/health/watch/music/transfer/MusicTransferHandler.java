package com.heytap.health.watch.music.transfer;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.ofl;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/music/transfer")
/* loaded from: classes2.dex */
public class MusicTransferHandler extends DMIMessageHandler {
    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        f2b.v("MusicTransferHandler", "onMessageReceived messageEvent = [" + messageEvent + "]");
        switch (messageEvent.getCommandId()) {
            case 10:
                try {
                    MusicProto.MusicTransErrorCode from = MusicProto.MusicTransErrorCode.parseFrom(messageEvent.getData());
                    if (from.getErrorCode() != 100000) {
                        f2b.v("MusicTransferHandler", "requesting transfer file returns error: " + from.getErrorCode());
                        jnc.G(str).r();
                        break;
                    } else {
                        jnc.G(str).e0();
                        break;
                    }
                } catch (Exception e) {
                    f2b.g("MusicTransferHandler", "onMessageReceived MUSIC_TRANSFER_REQUEST with exception" + e.getMessage());
                }
            case 11:
            case 13:
                try {
                    MusicProto.RspMusicFiles from2 = MusicProto.RspMusicFiles.parseFrom(messageEvent.getData());
                    jnc.G(str).W(from2);
                    if (from2.getDataIndex() == from2.getPackTotal()) {
                        ofl.a();
                        break;
                    }
                } catch (Exception e2) {
                    f2b.g("MusicTransferHandler", "onMessageReceived SYNC_MUSIC_LIST_INFO with exception" + e2.getMessage());
                    return;
                }
                break;
            case 14:
            case 15:
                try {
                    jnc.G(str).X(MusicProto.RspSyncMusicBook.parseFrom(messageEvent.getData()));
                    break;
                } catch (Exception e3) {
                    f2b.g("MusicTransferHandler", "onMessageReceived SYNC_PLAY_LIST_INFO with exception" + e3.getMessage());
                    return;
                }
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void f4(String str, yn7 yn7Var) {
        f2b.c("MusicTransferHandler", "onProgressChanged with progress: " + yn7Var.f());
        jnc.G(str).S(yn7Var);
        super.f4(str, yn7Var);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void g4(final String str, final yn7 yn7Var) {
        f2b.c("MusicTransferHandler", "onTransferCompleted with status: " + yn7Var.a());
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.uoc
            @Override // java.lang.Runnable
            public final void run() {
                jnc.G(str).U(yn7Var);
            }
        });
        super.g4(str, yn7Var);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void h4(String str, yn7 yn7Var) {
        f2b.c("MusicTransferHandler", "onTransferRequested");
        super.h4(str, yn7Var);
    }
}
