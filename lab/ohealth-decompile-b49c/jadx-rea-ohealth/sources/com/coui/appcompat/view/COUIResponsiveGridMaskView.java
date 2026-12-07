package com.coui.appcompat.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ViewUtils;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.zb2;
import com.support.responsiveui.R$color;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class COUIResponsiveGridMaskView extends View {
    public int i;
    public int[] j;
    public int k;
    public int l;
    public MarginType m;
    public final Rect n;
    public final Rect o;
    public final Paint p;
    public final Paint q;
    public ResponsiveUIModel r;
    public Context s;

    public COUIResponsiveGridMaskView(Context context) {
        super(context);
        this.i = 0;
        this.k = 0;
        this.l = 0;
        this.m = MarginType.MARGIN_SMALL;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Paint();
        this.q = new Paint();
        a(context);
    }

    public final void a(Context context) {
        this.s = context;
        this.r = new ResponsiveUIModel(context, 0, 0);
        b();
        this.p.setColor(zb2.h(context, R$color.responsive_ui_column_hint_margin));
        this.q.setColor(zb2.h(context, R$color.responsive_ui_column_hint_column));
    }

    public final void b() {
        this.r.chooseMargin(this.m);
        this.i = this.r.columnCount();
        this.j = this.r.columnWidth();
        this.k = this.r.gutter();
        this.l = this.r.margin();
        int i = 0;
        for (int i2 : this.j) {
            Log.d("COUIResponsiveGridMaskView", "requestLatestGridParams: " + i2);
            i += i2;
        }
        Log.d("COUIResponsiveGridMaskView", "requestLatestGridParams: \ngetMeasureWidth() = " + getMeasuredWidth() + "\nmMargin = " + this.l + "\nmGutter = " + this.k + "\nmColumnWidth = " + Arrays.toString(this.j) + "\nmColumnCount = " + this.i + "\nsum(columnWidth) = " + i + "\ntotal = (mMargin * 2) + (mColumnWidth * mColumnCount) + (mGutter * (mColumnCount - 1)) = " + ((this.l * 2) + i + (this.k * (this.i - 1))));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.s = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (ViewUtils.isLayoutRtl(this)) {
            int measuredWidth = getMeasuredWidth();
            Log.d("COUIResponsiveGridMaskView", "onDraw: total" + getMeasuredWidth());
            this.n.set(measuredWidth, 0, measuredWidth - ((int) (((float) this.l) + 0.0f)), getHeight());
            canvas.drawRect(this.n, this.p);
            Log.d("COUIResponsiveGridMaskView", "onDraw: right margin:0.0 - " + (this.l + 0.0f));
            float f = ((float) this.l) + 0.0f;
            int i = 0;
            while (i < this.i) {
                this.o.set(measuredWidth - ((int) f), 0, measuredWidth - ((int) (this.j[i] + f)), getHeight());
                canvas.drawRect(this.o, this.q);
                Log.d("COUIResponsiveGridMaskView", "onDraw: column:" + f + " - " + (this.j[i] + f));
                if (i != this.i - 1) {
                    Log.d("COUIResponsiveGridMaskView", "onDraw: gap:" + (this.j[i] + f) + " - " + (this.j[i] + f + this.k));
                }
                f += this.j[i] + (i == this.i + (-1) ? 0 : this.k);
                i++;
            }
            this.n.set(measuredWidth - ((int) f), 0, measuredWidth - ((int) (this.l + f)), getHeight());
            canvas.drawRect(this.n, this.p);
            Log.d("COUIResponsiveGridMaskView", "onDraw: left margin:" + f + " - " + (this.l + f));
            return;
        }
        Log.d("COUIResponsiveGridMaskView", "onDraw: total width: " + getMeasuredWidth());
        this.n.set(0, 0, (int) (((float) this.l) + 0.0f), getHeight());
        canvas.drawRect(this.n, this.p);
        Log.d("COUIResponsiveGridMaskView", "onDraw: left margin: 0.0 - " + (this.l + 0.0f) + " width: " + this.l);
        float f2 = ((float) this.l) + 0.0f;
        int i2 = 0;
        while (i2 < this.i) {
            this.o.set((int) f2, 0, (int) (this.j[i2] + f2), getHeight());
            canvas.drawRect(this.o, this.q);
            Log.d("COUIResponsiveGridMaskView", "onDraw: column " + i2 + " :" + f2 + " - " + (this.j[i2] + f2) + " width: " + this.j[i2]);
            if (i2 != this.i - 1) {
                Log.d("COUIResponsiveGridMaskView", "onDraw: gap " + i2 + " :" + (this.j[i2] + f2) + " - " + (this.j[i2] + f2 + this.k) + " width: " + this.k);
            }
            f2 += this.j[i2] + (i2 == this.i + (-1) ? 0 : this.k);
            i2++;
        }
        this.n.set((int) f2, 0, (int) (this.l + f2), getHeight());
        canvas.drawRect(this.n, this.p);
        Log.d("COUIResponsiveGridMaskView", "onDraw: right margin:" + f2 + " - " + (this.l + f2) + " width:" + this.l);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.r.rebuild(getMeasuredWidth(), getMeasuredHeight());
        b();
    }

    public void setMarginType(MarginType marginType) {
        this.m = marginType;
    }

    public COUIResponsiveGridMaskView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0;
        this.k = 0;
        this.l = 0;
        this.m = MarginType.MARGIN_SMALL;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Paint();
        this.q = new Paint();
        a(context);
    }

    public COUIResponsiveGridMaskView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.k = 0;
        this.l = 0;
        this.m = MarginType.MARGIN_SMALL;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Paint();
        this.q = new Paint();
        a(context);
    }
}
