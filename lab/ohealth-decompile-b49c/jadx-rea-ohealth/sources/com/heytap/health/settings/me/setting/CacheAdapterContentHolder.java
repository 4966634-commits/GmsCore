package com.heytap.health.settings.me.setting;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.progressbar.COUICircleProgressBar;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class CacheAdapterContentHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public TextView j;
    public TextView k;
    public COUICircleProgressBar l;

    public CacheAdapterContentHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.clean_cache_title);
        this.j = (TextView) view.findViewById(R$id.clean_cache_value);
        this.k = (TextView) view.findViewById(R$id.clean_cache_unit);
        this.l = (COUICircleProgressBar) view.findViewById(R$id.clear_progress);
    }
}
