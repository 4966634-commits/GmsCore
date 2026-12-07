package com.oplus.aiunit.vision;

import android.view.View;
import com.badlogic.gdx.Input;

/* loaded from: classes9.dex */
public interface yb0 extends Input, View.OnTouchListener, View.OnKeyListener, View.OnGenericMotionListener {
    void A0(boolean z);

    void B6();

    void E7();

    void U2();

    void addGenericMotionListener(View.OnGenericMotionListener onGenericMotionListener);

    void addKeyListener(View.OnKeyListener onKeyListener);

    void onPause();

    void onResume();
}
