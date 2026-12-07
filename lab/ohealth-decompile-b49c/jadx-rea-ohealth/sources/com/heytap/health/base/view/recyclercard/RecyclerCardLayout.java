package com.heytap.health.base.view.recyclercard;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public class RecyclerCardLayout extends RecyclerView {
    public final String i;

    public RecyclerCardLayout(@NonNull Context context) {
        super(context);
        this.i = getClass().getSimpleName();
    }

    public RecyclerCardLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = getClass().getSimpleName();
    }

    public RecyclerCardLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = getClass().getSimpleName();
    }
}
