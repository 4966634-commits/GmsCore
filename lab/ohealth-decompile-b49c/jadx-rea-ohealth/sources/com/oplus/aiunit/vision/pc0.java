package com.oplus.aiunit.vision;

import android.media.AudioManager;
import android.media.SoundPool;

/* loaded from: classes9.dex */
public final class pc0 implements utj {
    public final SoundPool i;
    public final AudioManager j;
    public final int k;
    public final gda l = new gda(8);

    public pc0(SoundPool soundPool, AudioManager audioManager, int i) {
        this.i = soundPool;
        this.j = audioManager;
        this.k = i;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        this.i.unload(this.k);
    }
}
