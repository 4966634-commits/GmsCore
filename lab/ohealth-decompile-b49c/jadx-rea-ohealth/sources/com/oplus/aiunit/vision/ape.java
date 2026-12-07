package com.oplus.aiunit.vision;

import com.heytap.wearable.music.proto.MusicProto;

/* loaded from: classes2.dex */
public class ape {
    public final ync a;

    public ape() {
        ync yncVarL = ync.l();
        this.a = yncVarL;
        com.heytap.health.watch.notification.a.a.h(yncVarL);
    }

    public void a(MusicProto.ControlVolumeAction controlVolumeAction) {
        int controlVolumeActionTypeValue = controlVolumeAction.getControlVolumeActionTypeValue();
        if (controlVolumeActionTypeValue == 0) {
            this.a.f(-1);
        } else {
            if (controlVolumeActionTypeValue != 1) {
                return;
            }
            this.a.f(1);
        }
    }

    public void b(MusicProto.MusicControlAction musicControlAction) {
        int musicControlActionTypeValue = musicControlAction.getMusicControlActionTypeValue();
        int i = musicControlActionTypeValue != 0 ? musicControlActionTypeValue != 1 ? musicControlActionTypeValue != 2 ? -1 : 87 : 88 : 85;
        if (i != -1) {
            this.a.h(i);
        }
    }

    public boolean c() {
        return this.a.k();
    }

    public void d() {
        this.a.m();
    }

    public void e() {
        this.a.n();
    }

    public void f() {
        this.a.o();
    }

    public void g() {
        this.a.p();
    }

    public void h(MusicProto.VolumeInfo volumeInfo) {
        this.a.q(volumeInfo);
    }

    public void i() {
        this.a.s();
    }

    public void j() {
        f2b.o("music_control", "sendPauseAction");
        this.a.h(127);
    }

    public void k() {
        this.a.t();
    }
}
