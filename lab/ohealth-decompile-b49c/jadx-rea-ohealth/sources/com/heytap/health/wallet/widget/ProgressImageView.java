package com.heytap.health.wallet.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;

/* loaded from: classes10.dex */
public class ProgressImageView extends CircleNetworkImageView {
    public float l;
    public boolean m;
    public Paint n;
    public Paint o;
    public Rect p;
    public float q;
    public float r;
    public Path s;
    public boolean t;
    public float u;
    public float[] v;
    public int w;

    public ProgressImageView(Context context) {
        super(context);
        this.m = false;
        this.v = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.w = 0;
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(-1);
        this.n.setAlpha(77);
        Paint paint2 = new Paint();
        this.o = paint2;
        paint2.setColor(-12303292);
        this.o.setTextSize(25.0f);
        this.p = new Rect();
        this.s = new Path();
        this.u = getResources().getDimension(R.dimen.card_corner_radius);
    }

    public int getProgress() {
        return this.w;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.m) {
            return;
        }
        this.q = getWidth() * this.l;
        this.r = getHeight();
        float width = getWidth();
        if (!this.t) {
            float[] fArr = this.v;
            float f = this.u;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
            this.s.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.v, Path.Direction.CW);
            this.t = true;
        }
        canvas.save();
        canvas.clipPath(this.s);
        canvas.drawRect(this.q, this.r, width, 0.0f, this.n);
        canvas.restore();
    }

    public void setPer(float f) {
        this.l = f;
        y1b.c("ProgressImage", "per:" + f);
        postInvalidate();
    }

    public void setProgress(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.w = i;
        setPer(i / 100.0f);
    }

    public ProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = false;
        this.v = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.w = 0;
        init();
    }

    public ProgressImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = false;
        this.v = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.w = 0;
        init();
    }
}
