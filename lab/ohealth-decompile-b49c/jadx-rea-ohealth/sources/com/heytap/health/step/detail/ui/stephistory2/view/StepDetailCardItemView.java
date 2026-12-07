package com.heytap.health.step.detail.ui.stephistory2.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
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
import com.heytap.health.step.R$styleable;

/* loaded from: classes11.dex */
public class StepDetailCardItemView extends ConstraintLayout {
    public ImageView i;
    public TextView j;
    public TextView k;
    public String l;
    public String m;
    public int n;

    public StepDetailCardItemView(@NonNull Context context) {
        super(context);
        b(context, null);
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.step_StepDetailCardItemView, 0, 0);
        try {
            this.l = typedArrayObtainStyledAttributes.getString(R$styleable.step_StepDetailCardItemView_step_card_mainMsg);
            this.m = typedArrayObtainStyledAttributes.getString(R$styleable.step_StepDetailCardItemView_step_card_subMsg);
            typedArrayObtainStyledAttributes.recycle();
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.step_card_detail_item, this);
            TextView textView = (TextView) viewInflate.findViewById(R$id.detail_item_main_msg);
            this.j = textView;
            textView.setText(!TextUtils.isEmpty(this.l) ? this.l : "");
            this.k = (TextView) viewInflate.findViewById(R$id.detail_item_sub_msg);
            this.i = (ImageView) viewInflate.findViewById(R$id.arrow);
            if (TextUtils.isEmpty(this.m)) {
                this.k.setVisibility(8);
            } else {
                this.k.setVisibility(0);
                this.k.setText(this.m);
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public StepDetailCardItemView c(int i) {
        this.n = i;
        return this;
    }

    public StepDetailCardItemView d(String str) {
        this.l = str;
        this.j.setText(str);
        return this;
    }

    public StepDetailCardItemView e(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
        return this;
    }

    public StepDetailCardItemView f(String str) {
        this.m = str;
        this.k.setText(str);
        this.k.setVisibility(0);
        return this;
    }

    public int getCardId() {
        return this.n;
    }

    public String getSubMsg() {
        return this.m;
    }

    public StepDetailCardItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public StepDetailCardItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context, attributeSet);
    }
}
