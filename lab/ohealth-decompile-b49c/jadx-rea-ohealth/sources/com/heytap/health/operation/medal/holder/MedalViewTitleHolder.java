package com.heytap.health.operation.medal.holder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.operation.R$id;

/* loaded from: classes10.dex */
public class MedalViewTitleHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public TextView j;

    public MedalViewTitleHolder(View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.item_title);
        this.j = (TextView) view.findViewById(R$id.subheading);
    }
}
