package com.heytap.health.operation.medal.holder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.operation.R$id;

/* loaded from: classes10.dex */
public class MedalWallItemHolder extends RecyclerView.ViewHolder {
    public ImageView i;
    public TextView j;

    public MedalWallItemHolder(Context context, View view) {
        super(view);
        this.i = (ImageView) view.findViewById(R$id.item_icon);
        this.j = (TextView) view.findViewById(R$id.item_text);
    }
}
