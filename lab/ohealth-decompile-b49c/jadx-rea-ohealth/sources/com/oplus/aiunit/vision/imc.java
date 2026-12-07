package com.oplus.aiunit.vision;

import android.util.ArraySet;
import androidx.annotation.NonNull;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes2.dex */
public class imc implements up4.b {
    public static volatile imc j;
    public ape i = new ape();

    public static imc a() {
        if (j == null) {
            synchronized (imc.class) {
                try {
                    if (j == null) {
                        j = new imc();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NonNull Node node, @NonNull mvc mvcVar) {
        if (mvcVar == mvc.a.e) {
            e(node);
        }
    }

    public boolean b() {
        return this.i.c();
    }

    public void c() {
        this.i.d();
    }

    public void d() {
        this.i.e();
    }

    public void e(Node node) {
        f2b.o("music_control", "MusicControlManager onConnect");
        this.i.k();
    }

    public void f(String str, MessageEvent messageEvent) {
        f2b.o("music_control", "MusicControlManager onMessageReceived messageEvent = [" + messageEvent + "]");
        int commandId = messageEvent.getCommandId();
        if (commandId == 1) {
            try {
                this.i.b(MusicProto.MusicControlAction.parseFrom(messageEvent.getData()));
                return;
            } catch (Exception e) {
                f2b.v("music_control", "MusicControlManager onMessageReceived CHANGE_PLAY_STATE Exception: " + e.getMessage());
                return;
            }
        }
        if (commandId == 5) {
            try {
                this.i.a(MusicProto.ControlVolumeAction.parseFrom(messageEvent.getData()));
                return;
            } catch (Exception e2) {
                f2b.v("music_control", "MusicControlManager onMessageReceived CHANGE_PLAY_VOLUME Exception: " + e2.getMessage());
                return;
            }
        }
        if (commandId == 8) {
            this.i.i();
            return;
        }
        if (commandId != 17) {
            return;
        }
        try {
            this.i.h(MusicProto.VolumeInfo.parseFrom(messageEvent.getData()));
        } catch (Exception e3) {
            f2b.v("music_control", "MusicControlManager onMessageReceived SLIDE_CHANGE_VOLUME exception: " + e3.getMessage());
        }
    }

    public void g() {
        this.i.f();
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
        arraySet.add(mvc.a.e);
    }

    public void h() {
        this.i.g();
    }

    public void i() {
        this.i.j();
    }
}
