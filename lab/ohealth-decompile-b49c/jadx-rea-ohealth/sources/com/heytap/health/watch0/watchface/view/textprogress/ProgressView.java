package com.heytap.health.watch0.watchface.view.textprogress;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;

/* loaded from: classes2.dex */
public class ProgressView extends FrameLayout {
    public TextProgressButton i;
    public COUIButton j;

    public ProgressView(Context context) {
        this(context, null);
    }

    public void a(String str, float f) {
        this.j.setText(str);
        this.i.v(str, f);
    }

    public int getState() {
        return this.i.getState();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setCompleteText(String str) {
        a(str, 100.0f);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.j.setOnClickListener(onClickListener);
    }

    public void setState(int i) {
        if (i == 0) {
            this.i.setVisibility(8);
            this.j.setVisibility(0);
        } else {
            this.i.setVisibility(0);
            this.j.setVisibility(8);
        }
        this.i.setState(i);
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.watch_face_op_view_progress_text, this);
        this.i = (TextProgressButton) findViewById(R$id.txt_progress);
        this.j = (COUIButton) findViewById(R$id.btn_progress);
    }
}
