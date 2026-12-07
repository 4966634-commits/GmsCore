package com.heytap.sports.map.ui.movement;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import java.text.DecimalFormat;

/* loaded from: classes7.dex */
public class MovementDataCardView extends FrameLayout {
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;

    public MovementDataCardView(@NonNull Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        View.inflate(context, R$layout.sports_movement_track_data_card_view, this);
    }

    public void b(int i) {
        if (i == 2) {
            this.n.setText(R$string.sports_realtime_pace);
            this.m.setText("0’00”");
        } else {
            this.n.setText(R$string.sports_walk_step);
            this.m.setText("0");
        }
        if (fwk.L()) {
            this.j.setText(getResources().getString(R$string.sports_distance_with_unit_mile));
        } else {
            this.j.setText(getResources().getString(R$string.sports_distance_with_unit));
        }
    }

    public void c(DecimalFormat decimalFormat, Double d) {
        if (this.i != null) {
            this.i.setText(decimalFormat.format(fwk.c(d)));
        }
    }

    public void d(String str) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void e(String str, boolean z) throws NumberFormatException {
        if (this.m == null || TextUtils.isEmpty(str)) {
            f2b.o("MovementDataCardView", "mTvStep == null || TextUtils.isEmpty(stepText)");
            return;
        }
        String string = this.m.getText().toString();
        if (TextUtils.isEmpty(string)) {
            this.m.setText(str);
            return;
        }
        if (this.m.getText().equals(str)) {
            return;
        }
        if (z) {
            this.m.setText(str);
            return;
        }
        try {
            if (Integer.parseInt(str) - Integer.parseInt(string) > 8) {
                this.m.setText(str);
            }
        } catch (NumberFormatException e) {
            f2b.v("MovementDataCardView", e.getMessage());
            this.m.setText(str);
        }
    }

    public void f(String str) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(str);
            this.k.setTextSize(str.length() > 5 ? 28.0f : 30.0f);
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setTextSize(str.length() > 5 ? 28.0f : 30.0f);
        }
        TextView textView3 = this.m;
        if (textView3 != null) {
            textView3.setTextSize(str.length() > 5 ? 28.0f : 30.0f);
        }
    }

    public void g() {
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(R$string.sports_time_duration_hour_and_minute);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.i = (TextView) findViewById(R$id.tv_move_distance);
        this.j = (TextView) findViewById(R$id.tv_moving_data_des_1);
        this.k = (TextView) findViewById(R$id.tv_move_time);
        this.l = (TextView) findViewById(R$id.tv_moving_data_des_2);
        this.m = (TextView) findViewById(R$id.tv_move_speed);
        this.n = (TextView) findViewById(R$id.tv_moving_data_des_3);
    }

    public MovementDataCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public MovementDataCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
