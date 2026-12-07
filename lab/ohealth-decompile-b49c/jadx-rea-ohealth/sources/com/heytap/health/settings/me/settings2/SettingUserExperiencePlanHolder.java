package com.heytap.health.settings.me.settings2;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class SettingUserExperiencePlanHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public TextView j;
    public TextView k;
    public COUISwitch l;

    public SettingUserExperiencePlanHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.tv_title);
        this.j = (TextView) view.findViewById(R$id.tv_description);
        this.k = (TextView) view.findViewById(R$id.tv_detail);
        this.l = (COUISwitch) view.findViewById(R$id.cl_switch);
    }
}
