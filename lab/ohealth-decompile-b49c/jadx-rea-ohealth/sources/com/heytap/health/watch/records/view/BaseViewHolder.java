package com.heytap.health.watch.records.view;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {
    public final SparseArray<View> i;
    public final View j;

    public BaseViewHolder(View view) {
        super(view);
        this.j = view;
        this.i = new SparseArray<>();
    }

    public static BaseViewHolder G(View view) {
        return new BaseViewHolder(view);
    }
}
