package com.heytap.health.watch.watchface.utils;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class NoCrashLinearLayoutManager extends LinearLayoutManager {
    public NoCrashLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            hnp.b("NoCrashLinearLayoutManager", "[onLayoutChildren] --> error=" + e.getMessage());
        }
    }

    public NoCrashLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
