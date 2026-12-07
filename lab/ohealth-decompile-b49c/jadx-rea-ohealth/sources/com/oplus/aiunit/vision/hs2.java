package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.OrientationEventListener;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;

/* loaded from: classes2.dex */
public abstract class hs2 extends OrientationEventListener {
    public int a;

    public hs2(Context context) {
        super(context);
    }

    public final int a(int i, int i2) {
        if (i2 != -1) {
            int iAbs = Math.abs(i - i2);
            if (Math.min(iAbs, 360 - iAbs) < 65) {
                return i2;
            }
        }
        return (((i + 30) / 90) * 90) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
    }

    public abstract void b(int i);

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        int iA;
        if (i == -1 || this.a == (iA = a(i, this.a))) {
            return;
        }
        this.a = iA;
        b(iA);
    }
}
