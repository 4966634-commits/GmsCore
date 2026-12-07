package com.heytap.health.step.detail.ui.stephistory2.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;

/* loaded from: classes11.dex */
public class StepResItemView extends ConstraintLayout {
    public ImageView i;
    public TextView j;
    public TextView k;
    public TextView l;

    public StepResItemView(@NonNull Context context) {
        super(context);
        b(context, null);
    }

    private void b(Context context, AttributeSet attributeSet) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.step_res_detail_item, this);
        this.i = (ImageView) viewInflate.findViewById(R$id.device_img);
        this.j = (TextView) viewInflate.findViewById(R$id.device_name);
        this.k = (TextView) viewInflate.findViewById(R$id.device_desc);
        this.l = (TextView) viewInflate.findViewById(R$id.device_step);
    }

    public StepResItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public StepResItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context, attributeSet);
    }
}
