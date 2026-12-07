package com.heytap.health.watch.watchface.business.watchfacecenter.base;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class BaseRatioViewHolder extends RecyclerView.ViewHolder {
    public static float i = 0.85555553f;

    public BaseRatioViewHolder(@NonNull View view, int i2, int i3, float f) {
        super(view);
        int i4 = i3 * 2;
        int i5 = (int) ((i2 - i4) / (f <= 0.0f ? i : f));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i5 + i4;
        }
    }
}
