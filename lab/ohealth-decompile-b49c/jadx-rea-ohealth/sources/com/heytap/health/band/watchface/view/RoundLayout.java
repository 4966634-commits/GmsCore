package com.heytap.health.band.watchface.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.band.R$styleable;

/* loaded from: classes8.dex */
public class RoundLayout extends FrameLayout {
    public final float[] i;
    public float j;
    public Paint k;
    public Path l;

    public RoundLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas) {
        this.l.reset();
        Path path = this.l;
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float[] fArr = this.i;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArr, direction);
        this.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Path path2 = new Path();
        path2.addRect(0.0f, 0.0f, getWidth(), getHeight(), direction);
        path2.op(this.l, Path.Op.DIFFERENCE);
        canvas.drawPath(path2, this.k);
        canvas.clipPath(this.l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
        super.dispatchDraw(canvas);
        a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l.reset();
        RectF rectF = new RectF();
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = getPaddingRight();
        rectF.bottom = getPaddingBottom();
        this.l.addRoundRect(rectF, this.i, Path.Direction.CW);
    }

    public RoundLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float[] fArr = new float[8];
        this.i = fArr;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.band_RoundLayout);
            this.j = typedArrayObtainStyledAttributes.getDimension(R$styleable.band_RoundLayout_band_roundradius, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        float f = this.j;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f;
        fArr[7] = f;
        Paint paint = new Paint();
        this.k = paint;
        paint.setColor(-1);
        this.k.setAntiAlias(true);
        this.k.setStyle(Paint.Style.FILL);
        this.l = new Path();
    }
}
