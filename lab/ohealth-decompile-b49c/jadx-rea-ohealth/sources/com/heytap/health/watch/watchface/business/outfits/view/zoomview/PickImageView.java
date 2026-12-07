package com.heytap.health.watch.watchface.business.outfits.view.zoomview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.R$drawable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.xim;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes2.dex */
public class PickImageView extends ImageView implements View.OnTouchListener {
    public static final int D = Color.parseColor("#66000000");
    public float A;
    public boolean B;
    public a C;
    public Context i;
    public Paint j;
    public Bitmap k;
    public Bitmap l;
    public Matrix m;
    public Matrix n;
    public PointF o;
    public PointF p;
    public PointF q;
    public PointF r;
    public ShapeDrawable s;
    public int t;
    public float[] u;
    public float[] v;
    public int w;
    public int x;
    public float y;
    public int z;

    public interface a {
        void C(Bitmap bitmap, int i, int i2, int i3);
    }

    public PickImageView(Context context) {
        this(context, null);
    }

    public static int c(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private Paint getPaint() {
        if (this.j == null) {
            Paint paint = new Paint(1);
            this.j = paint;
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            this.j.setStrokeWidth(2.0f);
        }
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        float f;
        float f2;
        float f3;
        float f4;
        float[] fArr = this.v;
        float f5 = fArr[8];
        int i = this.z;
        float f6 = 0.0f;
        if (f5 - i < 0.0f) {
            f2 = i;
        } else {
            float f7 = i + f5;
            int i2 = this.w;
            if (f7 <= i2) {
                f = 0.0f;
                f3 = fArr[9];
                if (f3 - i < 0.0f) {
                    float f8 = i + f3;
                    int i3 = this.x;
                    if (f8 > i3) {
                        f3 += i;
                        f4 = i3;
                    }
                    this.m.postTranslate(-f, -f6);
                }
                f4 = i;
                f6 = f3 - f4;
                this.m.postTranslate(-f, -f6);
            }
            f5 += i;
            f2 = i2;
        }
        f = f5 - f2;
        f3 = fArr[9];
        if (f3 - i < 0.0f) {
        }
        f6 = f3 - f4;
        this.m.postTranslate(-f, -f6);
    }

    public final float b(PointF pointF, PointF pointF2) {
        float f = pointF.x - pointF2.x;
        float f2 = pointF.y - pointF2.y;
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public final void d(MotionEvent motionEvent) {
        this.o.set(motionEvent.getX(0), motionEvent.getY(0));
        this.p.set(motionEvent.getX(1), motionEvent.getY(1));
        float fB = b(this.o, this.p);
        float f = fB / this.A;
        float f2 = this.y;
        if (f2 * f < 3.0f && f2 * f > 0.33d) {
            this.y = f2 * f;
            this.z = (int) (c(this.i, 60.0f) * this.y);
            a();
            i(f, f);
        }
        this.A = fB;
    }

    public final void e(MotionEvent motionEvent) {
        float x = motionEvent.getX() - this.r.x;
        float y = motionEvent.getY() - this.r.y;
        float[] fArr = this.v;
        int i = (int) (fArr[8] + x);
        int i2 = (int) (fArr[9] + y);
        int i3 = this.z;
        if (i - i3 < 0 || i + i3 > this.w) {
            x = 0.0f;
        }
        if (i2 - i3 < 0 || i2 + i3 > this.x) {
            y = 0.0f;
        }
        j(x, y);
        this.r.set(motionEvent.getX(), motionEvent.getY());
    }

    public final void f(Context context) {
        this.i = context;
        this.z = c(context, 60.0f);
        setOnTouchListener(this);
        this.m = new Matrix();
        this.n = new Matrix();
        this.l = BitmapFactory.decodeResource(getResources(), R$drawable.watch_face_zoom_bg_small);
        float[] fArr = {0.0f, 0.0f, r9.getWidth(), 0.0f, this.l.getWidth(), this.l.getHeight(), 0.0f, this.l.getHeight(), this.l.getWidth() / 2.0f, this.l.getHeight() / 2.0f};
        this.u = fArr;
        this.v = (float[]) fArr.clone();
    }

    public final Bitmap g(Bitmap bitmap, int i, int i2, int i3) {
        int i4;
        if (bitmap != null && i3 > 0) {
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            int i5 = i3 / 2;
            int i6 = i - i5;
            int i7 = i2 - i5;
            if (i6 < 0) {
                i4 = i6 + i3;
                i6 = 0;
            } else {
                int i8 = i + i5;
                if (i8 > width) {
                    int i9 = i3 - (i8 - width);
                    i6 = width - i9;
                    i4 = i9;
                } else {
                    i4 = i3;
                }
            }
            if (i7 < 0) {
                i3 += i7;
                i7 = 0;
            } else {
                int i10 = i2 + i5;
                if (i10 > height) {
                    i3 -= i10 - height;
                    i7 = height - i3;
                }
            }
            try {
                return Bitmap.createBitmap(bitmap, i6, i7, i4, i3);
            } catch (Exception e) {
                f2b.c("PickImageView", "[pickCenterSquareBitmap] Exception " + e.getMessage());
            }
        }
        return null;
    }

    public final void h() {
        this.r.set(0.0f, 0.0f);
        this.A = 0.0f;
        this.t = 0;
    }

    public final void i(float f, float f2) {
        Matrix matrix = this.m;
        PointF pointF = this.q;
        matrix.postScale(f, f2, pointF.x, pointF.y);
        k();
    }

    public final void j(float f, float f2) {
        this.m.postTranslate(f, f2);
        k();
    }

    public final void k() {
        this.m.mapPoints(this.v, this.u);
        PointF pointF = this.q;
        float[] fArr = this.v;
        pointF.set(fArr[8], fArr[9]);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(D);
        float[] fArr = this.v;
        float f = fArr[8];
        float f2 = fArr[9];
        if (this.s == null || !this.B) {
            return;
        }
        Matrix matrix = this.n;
        int i = this.z;
        matrix.setTranslate(i - f, i - f2);
        this.s.getPaint().getShader().setLocalMatrix(this.n);
        ShapeDrawable shapeDrawable = this.s;
        int i2 = this.z;
        shapeDrawable.setBounds((int) (f - i2), (int) (f2 - i2), (int) (f + i2), (int) (f2 + i2));
        this.s.draw(canvas);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.t = 1;
            this.r.set(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            h();
        } else if (action == 2) {
            int i = this.t;
            if (i == 1) {
                e(motionEvent);
            } else if (i == 2 && motionEvent.getPointerCount() == 2) {
                d(motionEvent);
            }
            a aVar = this.C;
            if (aVar != null) {
                Bitmap bitmap = this.k;
                float[] fArr = this.v;
                aVar.C(g(bitmap, (int) fArr[8], (int) fArr[9], this.z * 2), this.z, xim.H() ? getWidth() - ((int) this.v[8]) : (int) this.v[8], (int) this.v[9]);
            }
        } else if (action == 5 && motionEvent.getPointerCount() == 2) {
            this.t = 2;
            this.o.set(motionEvent.getX(0), motionEvent.getY(0));
            this.p.set(motionEvent.getX(1), motionEvent.getY(1));
            this.A = b(this.o, this.p);
        }
        invalidate();
        return true;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            hnp.b("PickImageView", "setImageBitmap Width " + measuredWidth + " Height " + measuredHeight);
            return;
        }
        super.setImageBitmap(in1.U(bitmap, measuredWidth, measuredHeight));
        Bitmap bitmap2 = ((BitmapDrawable) getDrawable()).getBitmap();
        this.w = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        this.x = height;
        this.k = Bitmap.createScaledBitmap(bitmap2, this.w, height, true);
        Bitmap bitmap3 = this.k;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        this.s = shapeDrawable;
        shapeDrawable.getPaint().setShader(bitmapShader);
        float[] fArr = this.v;
        int i = this.w;
        fArr[8] = i / 2;
        fArr[9] = this.x / 2;
        float width = (i / 2) - (this.l.getWidth() / 2);
        float width2 = (this.x / 2) - (this.l.getWidth() / 2);
        this.m.setTranslate(width, width2);
        this.n.setTranslate(width, width2);
        this.s.getPaint().getShader().setLocalMatrix(this.n);
        a aVar = this.C;
        if (aVar != null) {
            Bitmap bitmap4 = this.k;
            float[] fArr2 = this.v;
            Bitmap bitmapG = g(bitmap4, (int) fArr2[8], (int) fArr2[9], this.z * 2);
            int i2 = this.z;
            float[] fArr3 = this.v;
            aVar.C(bitmapG, i2, (int) fArr3[8], (int) fArr3[9]);
        }
    }

    public void setOnPickPictureListener(a aVar) {
        this.C = aVar;
    }

    public void setPickVisible(boolean z) {
        this.B = z;
        invalidate();
    }

    public PickImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new PointF();
        this.p = new PointF();
        this.q = new PointF();
        this.r = new PointF();
        this.y = 1.0f;
        this.B = true;
        f(context);
    }
}
