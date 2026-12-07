package com.heytap.health.base.view.processbuttonview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;
import com.heytap.health.base.task.ThreadUtils;

/* loaded from: classes8.dex */
public class ProgressView extends FrameLayout {
    public TextProgressButton i;
    public COUIButton j;

    public ProgressView(Context context) {
        this(context, null);
    }

    public void c() {
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final /* synthetic */ void d(String str, float f) {
        this.j.setText(str);
        this.i.z(str, f);
    }

    public final /* synthetic */ void e(int i) {
        if (i == 0) {
            this.i.setVisibility(8);
            this.j.setVisibility(0);
        } else {
            this.i.setVisibility(0);
            this.j.setVisibility(8);
        }
        this.i.setState(i);
    }

    public void f(final String str, final float f) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d1f
            @Override // java.lang.Runnable
            public final void run() {
                this.i.d(str, f);
            }
        });
    }

    public COUIButton getNormalButton() {
        return this.j;
    }

    public TextProgressButton getProgressView() {
        return this.i;
    }

    public int getState() {
        return this.i.getState();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setCompleteText(String str) {
        f(str, 100.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.j.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.j.setOnClickListener(onClickListener);
    }

    public void setState(final int i) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.c1f
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e(i);
            }
        });
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.lib_base_progress_button_view, this);
        this.i = (TextProgressButton) findViewById(R$id.txt_progress);
        this.j = (COUIButton) findViewById(R$id.btn_progress);
    }
}
