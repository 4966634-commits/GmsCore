package com.heytap.health.band.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.band.R$dimen;
import com.heytap.health.band.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class SideIndexBar extends View {
    public static final String[] w = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, UserInfo.SEX_FEMALE, "G", "H", "I", "J", "K", "L", "M", "N", UserInfo.SEX_OTHER, "P", "Q", "R", "S", ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};
    public List<String> i;
    public float j;
    public int k;
    public int l;
    public int m;
    public int n;
    public Paint o;
    public Paint p;
    public int q;
    public int r;
    public float s;
    public TextView t;
    public a u;
    public int v;

    public interface a {
        void S(String str, int i);
    }

    public SideIndexBar(Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet, int i) {
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        arrayList.addAll(Arrays.asList(w));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.band_sideindexBar);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.band_sideindexBar_band_IndexBarTextSize, getResources().getDimensionPixelSize(R$dimen.band_tv_12sp));
        this.l = typedArrayObtainStyledAttributes.getColor(R$styleable.band_sideindexBar_band_IndexBarNormalTextColor, -7829368);
        this.m = typedArrayObtainStyledAttributes.getColor(R$styleable.band_sideindexBar_band_IndexBarSelectedTextColor, -16711936);
        Paint paint = new Paint(1);
        this.o = paint;
        paint.setTextSize(this.k);
        this.o.setColor(this.l);
        Paint paint2 = new Paint(1);
        this.p = paint2;
        paint2.setTextSize(this.k);
        this.p.setColor(this.m);
        typedArrayObtainStyledAttributes.recycle();
    }

    public SideIndexBar b(a aVar) {
        this.u = aVar;
        return this;
    }

    public SideIndexBar c(TextView textView) {
        this.t = textView;
        return this;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 0;
        while (i < this.i.size()) {
            String str = this.i.get(i);
            Paint.FontMetrics fontMetrics = this.o.getFontMetrics();
            float fMeasureText = (this.q - this.o.measureText(str)) / 2.0f;
            float f = this.j;
            float f2 = fontMetrics.bottom;
            canvas.drawText(str, fMeasureText, (((f / 2.0f) + ((f2 - fontMetrics.top) / 2.0f)) - f2) + (f * i) + this.s, i == this.n ? this.p : this.o);
            i++;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.q = getWidth();
        if (Math.abs(i2 - i4) == this.v) {
            this.r = i2;
        } else {
            this.r = Math.max(getHeight(), i4);
        }
        float size = this.r / this.i.size();
        this.j = size;
        this.s = (this.r - (size * this.i.size())) / 2.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        performClick();
        int action = motionEvent.getAction();
        if (action == 0) {
            float y = motionEvent.getY();
            int size = this.i.size();
            int i = (int) (y / this.j);
            if (i < 0) {
                i = 0;
            } else if (i >= size) {
                i = size - 1;
            }
            if (this.u != null && i >= 0 && i < size && i != this.n) {
                this.n = i;
                TextView textView = this.t;
                if (textView != null) {
                    textView.setVisibility(0);
                    this.t.setText(this.i.get(i));
                    this.t.setY(y + ((this.t.getBottom() - this.t.getTop()) / 2.0f));
                }
                this.u.S(this.i.get(i), i);
                invalidate();
            }
        } else if (action == 1) {
            this.n = -1;
            TextView textView2 = this.t;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            invalidate();
        } else if (action != 2) {
            if (action == 3) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setNavigationBarHeight(int i) {
        this.v = i;
    }

    public SideIndexBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SideIndexBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = -1;
        a(context, attributeSet, i);
    }
}
