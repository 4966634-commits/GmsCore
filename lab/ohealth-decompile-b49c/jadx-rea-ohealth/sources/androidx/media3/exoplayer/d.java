package androidx.media3.exoplayer;

import android.media.AudioManager;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ AudioFocusManager i;

    public /* synthetic */ d(AudioFocusManager audioFocusManager) {
        this.i = audioFocusManager;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.i.handlePlatformAudioFocusChange(i);
    }
}
