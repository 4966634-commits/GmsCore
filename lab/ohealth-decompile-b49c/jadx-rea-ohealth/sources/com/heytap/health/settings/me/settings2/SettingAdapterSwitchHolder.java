package com.heytap.health.settings.me.settings2;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$id;

/* loaded from: classes11.dex */
public class SettingAdapterSwitchHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public COUISwitch j;

    public SettingAdapterSwitchHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.settings_title);
        this.j = (COUISwitch) view.findViewById(R$id.settings_switch);
    }
}
