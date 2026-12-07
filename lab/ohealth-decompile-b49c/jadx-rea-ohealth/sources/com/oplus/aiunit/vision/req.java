package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* loaded from: classes3.dex */
public final class req implements View.OnClickListener {
    public final /* synthetic */ Context i;
    public final /* synthetic */ Intent j;

    public req(Context context, Intent intent) {
        this.i = context;
        this.j = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.i.startActivity(this.j);
        } catch (ActivityNotFoundException e) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
        }
    }
}
