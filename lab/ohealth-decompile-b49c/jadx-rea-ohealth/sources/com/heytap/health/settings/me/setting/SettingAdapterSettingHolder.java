package com.heytap.health.settings.me.setting;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class SettingAdapterSettingHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public ImageView j;

    public SettingAdapterSettingHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.settings_title);
        this.j = (ImageView) view.findViewById(R$id.settings_image);
    }
}
