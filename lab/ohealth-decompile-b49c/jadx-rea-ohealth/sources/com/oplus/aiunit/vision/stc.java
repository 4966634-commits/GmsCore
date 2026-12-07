package com.oplus.aiunit.vision;

import android.view.View;
import java.util.Calendar;

/* loaded from: classes10.dex */
public abstract class stc implements View.OnClickListener {
    public int i = 500;
    public long j = 0;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.j > this.i) {
            this.j = timeInMillis;
            a(view);
        }
    }
}
