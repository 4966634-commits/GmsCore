package com.heytap.health.daily.view.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.heytap.health.daily.R$color;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import com.oplus.aiunit.vision.jg3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public class DailyActivityDrawableViewOnePlus extends AppCompatImageView {
    public final Context i;
    public final List<Integer> j;
    public final List<Integer> k;
    public final float[] l;
    public final int[] m;
    public int[] n;
    public int[] o;
    public DailyActivityDayBean p;
    public final RectF q;
    public final Paint r;
    public boolean s;

    public DailyActivityDrawableViewOnePlus(Context context) {
        this(context, null);
    }

    public final float d(float f) {
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.1f || f > 1.0f) {
            return 0.1f;
        }
        return f;
    }

    public final synchronized void e() {
        for (int i = 0; i < 4; i++) {
            try {
                int iIntValue = this.j.get(i).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                this.m[i] = iIntValue;
                float[] fArr = this.l;
                float f = iIntValue;
                if (fArr[i] > f) {
                    fArr[i] = f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        int i;
        for (int i2 = 0; i2 < 4; i2++) {
            int iIntValue = this.k.get(i2).intValue();
            if (iIntValue <= 0 || (i = this.m[i2]) == 0) {
                this.l[i2] = 0.0f;
            } else if (iIntValue > i) {
                this.l[i2] = 0.99f;
            } else {
                float[] fArr = this.l;
                float f = (iIntValue * 1.0f) / i;
                fArr[i2] = f;
                fArr[i2] = d(f);
                float[] fArr2 = this.l;
                fArr2[i2] = Math.min(0.99f, fArr2[i2]);
            }
        }
    }

    public void init() {
        Arrays.fill(this.l, 0.0f);
        jg3 jg3Var = new jg3(this.i);
        this.n = new int[]{jg3Var.a(), jg3Var.c(), jg3Var.g(), jg3Var.e()};
        this.o = new int[]{getResources().getColor(R$color.health_daily_activity_activity_frequency_gradient_end_one_plus_back, null), getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_calories_OPlus_back, null), getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_step_In, null), getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_In, null)};
        this.r.setStyle(Paint.Style.FILL);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.s || getVisibility() == 8) {
            return;
        }
        this.j.clear();
        this.j.addAll(Arrays.asList(Integer.valueOf(this.p.getTargetActive()), Integer.valueOf(this.p.getTargetCalorie()), Integer.valueOf(this.p.getTargetStep()), Integer.valueOf(this.p.getTargetTime())));
        e();
        this.k.clear();
        this.k.addAll(Arrays.asList(Integer.valueOf(this.p.getCurrentActive()), Integer.valueOf(this.p.getCurrentCalorie()), Integer.valueOf(this.p.getCurrentStep()), Integer.valueOf(this.p.getCurrentTime())));
        f();
        for (int i = 0; i < 4; i++) {
            if (this.l[i] < 0.99f) {
                float width = (getWidth() * 0.00999999f) / 2.0f;
                RectF rectF = this.q;
                rectF.top = width;
                rectF.left = width;
                rectF.right = getWidth() - width;
                this.q.bottom = getHeight() - width;
                this.r.setColor(this.o[i]);
                canvas.drawArc(this.q, i * 90, 90.0f, true, this.r);
            }
            float width2 = ((1.0f - this.l[i]) * getWidth()) / 2.0f;
            RectF rectF2 = this.q;
            rectF2.top = width2;
            rectF2.left = width2;
            rectF2.right = getWidth() - width2;
            this.q.bottom = getHeight() - width2;
            this.r.setColor(this.n[i]);
            canvas.drawArc(this.q, i * 90, 90.0f, true, this.r);
        }
    }

    public void setData(DailyActivityDayBean dailyActivityDayBean) {
        this.p = dailyActivityDayBean;
        this.s = true;
    }

    public DailyActivityDrawableViewOnePlus(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DailyActivityDrawableViewOnePlus(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new float[4];
        this.m = new int[]{30, 12, 300, 8000};
        this.p = new DailyActivityDayBean();
        this.q = new RectF();
        this.r = new Paint(1);
        this.s = false;
        this.i = context;
        init();
    }
}
