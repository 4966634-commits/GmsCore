package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.badlogic.gdx.Application;

/* loaded from: classes9.dex */
public interface ia0 extends Application {
    xhj<yta> G();

    Window J();

    bn0<Runnable> P();

    void Z(boolean z);

    Context getContext();

    Handler getHandler();

    yb0 getInput();

    WindowManager getWindowManager();

    bn0<Runnable> h();
}
