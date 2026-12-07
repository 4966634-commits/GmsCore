package com.heytap.sports.home.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.sports.R$color;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import java.util.List;

/* loaded from: classes7.dex */
public class PhysiqueRadarChart extends View {
    public Paint i;
    public Path j;
    public List<Float> k;

    public PhysiqueRadarChart(Context context) {
        super(context);
        b();
    }

    public final float[] a(float f, int i, int i2, int i3, int i4) {
        float f2 = (float) ((f * 3.141592653589793d) / 180.0d);
        double d = i - i3;
        double d2 = f2;
        double d3 = i2 - i4;
        return new float[]{(float) ((i + (Math.cos(d2) * d)) - (Math.sin(d2) * d3)), (float) (i4 + (d * Math.sin(d2)) + (d3 * Math.cos(d2)))};
    }

    public final void b() {
        this.i = new Paint();
        this.j = new Path();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        char c;
        super.onDraw(canvas);
        if (this.k == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.i.reset();
        int iA = oth.a(getContext(), 71.0f);
        int i = width / 2;
        int i2 = height / 2;
        char c2 = 2;
        int i3 = (width - iA) / 2;
        int i4 = i3 + iA;
        int i5 = (height - iA) / 2;
        int i6 = i5 + iA;
        boolean z = true;
        this.i.setAntiAlias(true);
        this.i.setColor(getContext().getColor(R$color.sports_home_radar_bg));
        float f = i5;
        canvas.drawOval(i3, f, i4, i6, this.i);
        this.i.setColor(getContext().getColor(R$color.sports_home_radar_circle));
        float f2 = 1.3f;
        this.i.setStrokeWidth(oth.a(getContext(), 1.3f));
        this.i.setStyle(Paint.Style.STROKE);
        int i7 = iA / 10;
        int i8 = 0;
        while (i8 < 5) {
            canvas.drawOval(i3, i5, i4, i6, this.i);
            i3 += i7;
            i5 += i7;
            i4 -= i7;
            i6 -= i7;
            i8++;
            f2 = f2;
            z = z;
        }
        boolean z2 = z;
        float f3 = f2;
        float size = 360.0f / this.k.size();
        this.j.reset();
        float[] fArr = null;
        int i9 = 0;
        while (i9 < this.k.size()) {
            float fFloatValue = this.k.get(i9).floatValue();
            this.i.setStrokeWidth(oth.a(getContext(), f3));
            this.i.setStyle(Paint.Style.STROKE);
            this.i.setColor(getContext().getColor(R$color.sports_home_radar_circle));
            float f4 = i;
            float f5 = i2;
            canvas.drawLine(f4, f, f4, f5, this.i);
            int i10 = (int) (f5 - ((iA * fFloatValue) / 2.0f));
            int i11 = i;
            int i12 = i2;
            float[] fArrA = a(i9 * size, i11, i10, i, i12);
            float f6 = fArrA[0];
            float f7 = fArrA[z2 ? 1 : 0];
            if (fFloatValue != 0.0f) {
                this.i.setStyle(Paint.Style.FILL);
                this.i.setColor(getContext().getColor(R$color.sports_home_radar_line));
                canvas.drawCircle(f4, i10, 8.0f, this.i);
                c = 2;
                if (fArr == null) {
                    fArr = new float[2];
                    this.j.moveTo(f6, f7);
                    fArr[0] = f6;
                    fArr[z2 ? 1 : 0] = f7;
                }
                this.j.lineTo(f6, f7);
            } else {
                c = c2;
            }
            canvas.rotate(size, f4, f5);
            i9++;
            i = i11;
            c2 = c;
            i2 = i12;
            f3 = 1.3f;
        }
        if (fArr != null) {
            this.j.lineTo(fArr[0], fArr[z2 ? 1 : 0]);
        }
        this.i.setColor(getContext().getColor(R$color.sports_home_radar_scope));
        this.i.setStyle(Paint.Style.FILL);
        canvas.drawPath(this.j, this.i);
        this.i.setColor(getContext().getColor(R$color.sports_home_radar_line));
        this.i.setStyle(Paint.Style.STROKE);
        this.i.setStrokeWidth(oth.a(jf8.a(), 2.0f));
        canvas.drawPath(this.j, this.i);
    }

    public void setData(List<Float> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.k = list;
        postInvalidate();
    }

    public PhysiqueRadarChart(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public PhysiqueRadarChart(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
