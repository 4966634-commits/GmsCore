package com.heytap.health.band.settings.about;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.band.R$id;

/* loaded from: classes8.dex */
public class UserExperiencePlanHolder extends RecyclerView.ViewHolder {
    public TextView i;
    public TextView j;
    public TextView k;
    public COUISwitch l;

    public UserExperiencePlanHolder(@NonNull View view) {
        super(view);
        this.i = (TextView) view.findViewById(R$id.tv_title);
        this.j = (TextView) view.findViewById(R$id.tv_description);
        this.k = (TextView) view.findViewById(R$id.tv_detail);
        this.l = (COUISwitch) view.findViewById(R$id.cl_switch);
    }
}
