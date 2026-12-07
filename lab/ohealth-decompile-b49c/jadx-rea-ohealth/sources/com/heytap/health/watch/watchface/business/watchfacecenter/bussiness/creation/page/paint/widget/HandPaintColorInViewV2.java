package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class HandPaintColorInViewV2 extends View {
    public Paint i;
    public int j;
    public int k;

    public HandPaintColorInViewV2(Context context) {
        this(context, null);
    }

    public final void a() {
        this.i.setAntiAlias(true);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setStrokeWidth(0.0f);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        float f = measuredWidth;
        float measuredHeight = getMeasuredHeight();
        this.i.setShader(new LinearGradient(f, measuredHeight, 0.0f, 0.0f, this.j, this.k, Shader.TileMode.CLAMP));
        canvas.drawCircle(f / 2.0f, measuredHeight / 2.0f, Math.min(measuredWidth, r1) / 2.0f, this.i);
    }

    public HandPaintColorInViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public HandPaintColorInViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Paint();
        this.j = Color.parseColor("#F3B37B");
        this.k = Color.parseColor("#FFEDDB");
        a();
    }
}
