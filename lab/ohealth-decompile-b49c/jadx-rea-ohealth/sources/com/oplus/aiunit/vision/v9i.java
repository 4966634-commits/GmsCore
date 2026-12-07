package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class v9i {
    public static int b = 0;
    public static float c = -1.0f;
    public a a;

    public static final class a {
        public Bitmap a;
        public Resources b;
        public int c;
        public int d;
        public int e;
        public boolean f;
        public float g;
        public float h;
        public List<Drawable> i;
        public List<Bitmap> j;
        public List<b> k;
        public String l;
        public ImageView.ScaleType m;

        public a(Bitmap bitmap) {
            int i = v9i.b;
            this.c = i;
            this.d = i;
            this.e = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
            this.f = true;
            float f = v9i.c;
            this.g = f;
            this.h = f;
            this.i = new ArrayList();
            this.j = new ArrayList();
            this.k = new ArrayList();
            this.m = null;
            this.a = bitmap;
        }

        public a p(View view) {
            Bitmap bitmapV = v(view);
            if (bitmapV != null) {
                this.j.add(bitmapV);
            }
            return this;
        }

        public v9i q() {
            v9i v9iVar = new v9i(this);
            v9iVar.a = this;
            return v9iVar;
        }

        public a r(int i, int i2) {
            this.g = i;
            this.h = i2;
            return this;
        }

        public a s(int i) {
            this.d = i;
            return this;
        }

        public a t(boolean z) {
            this.f = z;
            return this;
        }

        public a u(ImageView.ScaleType scaleType) {
            this.m = scaleType;
            return this;
        }

        public final Bitmap v(View view) {
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                return null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }
    }

    public static class b {
        public Drawable a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
    }

    public final boolean b() {
        if ((this.a.b == null || this.a.c == b) && this.a.a == null) {
            return (this.a.b == null || TextUtils.isEmpty(this.a.l)) ? false : true;
        }
        return true;
    }

    public final boolean c() {
        return (bwa.a(this.a.k) || this.a.a == null) ? false : true;
    }

    public final void d(Canvas canvas, Bitmap bitmap) {
        if (!b()) {
            f2b.g("ShareBgProcessor", "drawBitmapBg resource or bgPic or srcBitmap == null");
            return;
        }
        try {
            if (this.a.c != b) {
                f(canvas, BitmapFactory.decodeResource(this.a.b, this.a.c), bitmap, (this.a.e / this.a.b.getDisplayMetrics().densityDpi) * ResourcesCompat.getDrawable(this.a.b, this.a.c, null).getIntrinsicWidth(), (this.a.e / this.a.b.getDisplayMetrics().densityDpi) * ResourcesCompat.getDrawable(this.a.b, this.a.c, null).getIntrinsicHeight());
                return;
            }
            if (!bwa.a(this.a.j)) {
                h(canvas, bitmap, this.a.j);
            } else if (bwa.a(this.a.i)) {
                f2b.g("ShareBgProcessor", "not valid drawable");
            } else {
                i(canvas, bitmap, this.a.i);
            }
        } catch (Resources.NotFoundException unused) {
            f2b.g("ShareBgProcessor", "can not found this drawable bg!");
        }
    }

    public final void e(Canvas canvas, Bitmap bitmap, Bitmap bitmap2, float f, float f2) {
        float f3;
        float f4;
        float f5;
        if (this.a.m == null || bitmap == null) {
            return;
        }
        int iRound = Math.round(f);
        int iRound2 = Math.round(f2);
        int iRound3 = this.a.g == c ? Math.round(bitmap2.getWidth()) : Math.round(Math.min(this.a.g, bitmap2.getWidth()));
        int iRound4 = this.a.h == c ? Math.round(bitmap2.getHeight()) : Math.round(Math.min(this.a.h, bitmap2.getHeight()));
        Matrix matrix = new Matrix();
        matrix.reset();
        if (iRound <= 0 || iRound2 <= 0 || ImageView.ScaleType.FIT_XY == this.a.m) {
            this.a.g = iRound3;
            this.a.h = iRound4;
            return;
        }
        bitmap.setWidth(Math.min(bitmap.getWidth(), iRound));
        bitmap.setHeight(Math.min(bitmap.getHeight(), iRound2));
        if (ImageView.ScaleType.CENTER == this.a.m) {
            matrix.postTranslate(Math.round((iRound3 - iRound) * 0.5f), Math.round((iRound4 - iRound2) * 0.5f));
        } else if (ImageView.ScaleType.CENTER_CROP == this.a.m) {
            if (iRound * iRound4 > iRound3 * iRound2) {
                f4 = iRound4 / iRound2;
                f5 = (iRound3 - (iRound * f4)) * 0.5f;
                f3 = 0.0f;
            } else {
                float f6 = iRound3 / iRound;
                f3 = (iRound4 - (iRound2 * f6)) * 0.5f;
                f4 = f6;
                f5 = 0.0f;
            }
            matrix.setScale(f4, f4);
            matrix.postTranslate(Math.round(f5), Math.round(f3));
        } else if (ImageView.ScaleType.CENTER_INSIDE == this.a.m) {
            float fMin = (iRound > iRound3 || iRound2 > iRound4) ? Math.min(iRound3 / iRound, iRound4 / iRound2) : 1.0f;
            float fRound = Math.round((iRound3 - (iRound * fMin)) * 0.5f);
            float fRound2 = Math.round((iRound4 - (iRound2 * fMin)) * 0.5f);
            matrix.setScale(fMin, fMin);
            matrix.postTranslate(fRound, fRound2);
        }
        if (this.a.g == c || this.a.h == c) {
            canvas.drawBitmap(bitmap, matrix, null);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(new RectF(0.0f, 0.0f, this.a.g, this.a.h));
        canvas.drawBitmap(bitmap, matrix, null);
        canvas.restoreToCount(iSave);
    }

    public final void f(Canvas canvas, Bitmap bitmap, Bitmap bitmap2, float f, float f2) {
        if (bitmap == null) {
            return;
        }
        if (this.a.f) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return;
        }
        if (this.a.g == c) {
            this.a.g = bitmap2.getWidth();
        }
        if (this.a.h == c) {
            float f3 = this.a.g / f;
            if (f3 < 1.0f) {
                f3 = 1.0f;
            }
            this.a.h = f3 * f2;
        }
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, this.a.g, this.a.h), (Paint) null);
    }

    public final void g(Canvas canvas, Bitmap bitmap) {
        if (!c()) {
            f2b.g("ShareBgProcessor", "drawDrawableForeGround resource or bgPic or srcBitmap == null");
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (b bVar : this.a.k) {
            Drawable drawable = bVar.a;
            Bitmap bitmapCopy = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap().copy(Bitmap.Config.ARGB_8888, true) : null;
            if (bitmapCopy != null) {
                if (bVar.g == b || bVar.f == b) {
                    bVar.g = bitmapCopy.getHeight();
                    bVar.f = bitmapCopy.getWidth();
                }
                canvas.drawBitmap(bitmapCopy, (Rect) null, new RectF(bVar.b == 0 ? (width - bVar.c) - bVar.f : bVar.b, bVar.d == 0 ? (height - bVar.e) - bVar.g : bVar.c, r3 + bVar.f, r5 + bVar.g), (Paint) null);
            }
        }
    }

    public final void h(Canvas canvas, Bitmap bitmap, List<Bitmap> list) {
        if (bwa.a(list)) {
            return;
        }
        Iterator<Bitmap> it = list.iterator();
        while (it.hasNext()) {
            canvas.drawBitmap(it.next(), 0.0f, 0.0f, (Paint) null);
        }
    }

    public final void i(Canvas canvas, Bitmap bitmap, List<Drawable> list) {
        v9i v9iVar;
        Canvas canvas2;
        Bitmap bitmap2;
        v9i v9iVar2;
        Canvas canvas3;
        if (bwa.a(list)) {
            return;
        }
        Bitmap bitmapCopy = null;
        for (Drawable drawable : list) {
            if (drawable instanceof BitmapDrawable) {
                bitmapCopy = ((BitmapDrawable) drawable).getBitmap().copy(Bitmap.Config.ARGB_8888, true);
            } else {
                if (drawable instanceof GradientDrawable) {
                    drawable.draw(canvas);
                    v9iVar = this;
                    canvas2 = canvas;
                    bitmap2 = bitmap;
                } else if (drawable instanceof ColorDrawable) {
                    drawable.draw(canvas);
                } else {
                    v9iVar = this;
                    canvas2 = canvas;
                    bitmap2 = bitmap;
                    f2b.g("ShareBgProcessor", "builder.drawBgDrawable convert error!!!");
                }
                this = v9iVar;
                canvas = canvas2;
                bitmap = bitmap2;
            }
            Bitmap bitmap3 = bitmapCopy;
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.a.m != null) {
                v9iVar2 = this;
                canvas3 = canvas;
                bitmap2 = bitmap;
                v9iVar2.e(canvas3, bitmap3, bitmap2, intrinsicWidth, intrinsicHeight);
            } else {
                v9iVar2 = this;
                canvas3 = canvas;
                bitmap2 = bitmap;
                v9iVar2.f(canvas3, bitmap3, bitmap2, intrinsicWidth, intrinsicHeight);
            }
            this = v9iVar2;
            canvas = canvas3;
            bitmapCopy = bitmap3;
            bitmap = bitmap2;
        }
    }

    public Bitmap j() {
        Bitmap bitmap = this.a.a;
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        if (this.a.d != b) {
            canvas.drawColor(this.a.d);
        }
        d(canvas, bitmapCopy);
        canvas.drawBitmap(this.a.a, 0.0f, 0.0f, (Paint) null);
        g(canvas, bitmapCopy);
        return bitmapCopy;
    }

    public v9i(a aVar) {
        this.a = aVar;
    }
}
