package com.heytap.health.settings.me.datashare;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class DataShareSettingHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public TextView j;
    public ImageView k;
    public COUIHintRedDot l;

    public DataShareSettingHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.settings_title);
        this.j = (TextView) view.findViewById(R$id.settings_sub_text);
        this.k = (ImageView) view.findViewById(R$id.settings_image);
        this.l = (COUIHintRedDot) view.findViewById(R$id.settings_red_dot);
    }
}
