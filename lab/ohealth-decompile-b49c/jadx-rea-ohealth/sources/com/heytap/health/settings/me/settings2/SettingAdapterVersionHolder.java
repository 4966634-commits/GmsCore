package com.heytap.health.settings.me.settings2;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class SettingAdapterVersionHolder extends RecyclerView.ViewHolder {
    public RelativeLayout i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ImageView m;

    public SettingAdapterVersionHolder(@NonNull View view) {
        super(view);
        this.i = (RelativeLayout) view.findViewById(R$id.rl_app_check_upgrade);
        this.j = (TextView) view.findViewById(R$id.tv_app_version_des);
        this.k = (TextView) view.findViewById(R$id.tv_app_version_value);
        this.l = (TextView) view.findViewById(R$id.tv_app_upgrade_state);
        this.m = (ImageView) view.findViewById(R$id.upgradeLoadingView);
    }
}
