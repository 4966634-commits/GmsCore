package com.oplus.aiunit.vision;

import android.telephony.PhoneStateListener;
import com.lifesense.plugin.ble.device.ancs.MediaPlayerService;

/* loaded from: classes7.dex */
public class h9q extends PhoneStateListener {
    public final /* synthetic */ MediaPlayerService a;

    public h9q(MediaPlayerService mediaPlayerService) {
        this.a = mediaPlayerService;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) throws IllegalStateException {
        MediaPlayerService.h("onCallStateChanged >>" + i + "; player=" + this.a.i + ";playPermission=" + this.a.q);
        if (this.a.q) {
            if (i == 0) {
                if (this.a.i == null || !this.a.m) {
                    return;
                }
                MediaPlayerService.h("onCallStateChanged >> resume mediaPlayer");
                this.a.m = false;
                this.a.o();
                return;
            }
            if ((i == 1 || i == 2) && this.a.i != null) {
                MediaPlayerService.h("onCallStateChanged >> pause mediaPlayer");
                this.a.i();
                this.a.m = true;
            }
        }
    }
}
