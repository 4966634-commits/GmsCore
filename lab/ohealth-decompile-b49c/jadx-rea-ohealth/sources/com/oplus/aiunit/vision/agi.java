package com.oplus.aiunit.vision;

import android.view.View;

/* loaded from: classes8.dex */
public abstract class agi implements View.OnClickListener {
    public long i;
    public long j = 1000;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.i) > this.j) {
            a(view);
            this.i = jCurrentTimeMillis;
        }
    }
}
