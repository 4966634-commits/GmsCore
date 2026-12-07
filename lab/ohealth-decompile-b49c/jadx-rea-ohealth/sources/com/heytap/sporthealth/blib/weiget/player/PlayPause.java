package com.heytap.sporthealth.blib.weiget.player;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.heytap.health.ui.R$drawable;

/* loaded from: classes10.dex */
public class PlayPause extends AppCompatImageView implements View.OnClickListener {
    public OnStateChangeListener i;
    public boolean j;

    public interface OnStateChangeListener {
        void a(boolean z);
    }

    public PlayPause(Context context) {
        super(context);
        this.j = true;
    }

    public void d() {
        setImageResource(R$drawable.lib_ui_ic_play);
        this.j = false;
    }

    public void e() {
        setImageResource(R$drawable.lib_ui_ic_pause);
        this.j = true;
    }

    public PlayPause f(OnStateChangeListener onStateChangeListener) {
        this.i = onStateChangeListener;
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.j) {
            d();
        } else {
            e();
        }
        OnStateChangeListener onStateChangeListener = this.i;
        if (onStateChangeListener != null) {
            onStateChangeListener.a(this.j);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(this);
        setImageResource(R$drawable.lib_ui_ic_pause);
    }

    public PlayPause(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = true;
    }
}
