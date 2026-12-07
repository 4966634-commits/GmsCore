package com.heytap.sporthealth.blib.weiget;

import android.view.ViewGroup;
import android.widget.MediaController;

/* loaded from: classes10.dex */
public interface IJmediaController {
    void b();

    void c(int i);

    void hide();

    boolean isShowing();

    void setAnchorView(ViewGroup viewGroup);

    void setEnabled(boolean z);

    void setMediaPlayer(MediaController.MediaPlayerControl mediaPlayerControl);

    void show();
}
