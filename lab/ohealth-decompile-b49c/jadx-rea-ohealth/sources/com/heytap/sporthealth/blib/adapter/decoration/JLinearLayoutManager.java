package com.heytap.sporthealth.blib.adapter.decoration;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.xma;

@Keep
/* loaded from: classes10.dex */
public class JLinearLayoutManager extends LinearLayoutManager {
    public JLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            xma.a(Log.getStackTraceString(e));
        }
    }

    public JLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public JLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
