package com.heytap.health.healthbase.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.health_base.R$id;
import com.heytap.health.health_base.R$layout;

/* loaded from: classes10.dex */
public class ErrorView extends FrameLayout implements View.OnClickListener {
    public LinearLayout i;
    public LinearLayout j;

    public interface a {
    }

    public ErrorView(@NonNull Context context) {
        super(context);
        b();
    }

    public void a() {
        this.i.setVisibility(8);
        this.j.setVisibility(8);
    }

    public void b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.health_base_layout_error, (ViewGroup) this, true);
        this.i = (LinearLayout) viewInflate.findViewById(R$id.view_loading);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.view_network_error);
        this.j = linearLayout;
        linearLayout.findViewById(R$id.bt_retry).setOnClickListener(this);
    }

    public void c() {
        this.i.setVisibility(8);
        this.j.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    public void setOnErrorViewClickListener(a aVar) {
    }

    public void setViewBgColor(int i) {
        this.i.setBackgroundColor(i);
        this.j.setBackgroundColor(i);
    }

    public ErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public ErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
