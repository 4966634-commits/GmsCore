package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.client.android.R$color;
import com.google.zxing.client.android.R$styleable;
import com.journeyapps.barcodescanner.CameraPreview;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.zpi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class ViewfinderView extends View {
    public static final int[] v = {0, 64, 128, 192, 255, 192, 128, 64};
    public final Paint i;
    public Bitmap j;
    public int k;
    public final int l;
    public final int m;
    public final int n;
    public boolean o;
    public int p;
    public List<v2h> q;
    public List<v2h> r;
    public CameraPreview s;
    public Rect t;
    public zpi u;

    public class a implements CameraPreview.f {
        public a() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void a() {
            ViewfinderView.this.b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void b() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void d() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void e() {
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_finder);
        this.k = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_viewfinder_mask, resources.getColor(R$color.zxing_viewfinder_mask));
        this.l = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_result_view, resources.getColor(R$color.zxing_result_view));
        this.m = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_viewfinder_laser, resources.getColor(R$color.zxing_viewfinder_laser));
        this.n = typedArrayObtainStyledAttributes.getColor(R$styleable.zxing_finder_zxing_possible_result_points, resources.getColor(R$color.zxing_possible_result_points));
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.p = 0;
        this.q = new ArrayList(20);
        this.r = new ArrayList(20);
    }

    public void a(v2h v2hVar) {
        if (this.q.size() < 20) {
            this.q.add(v2hVar);
        }
    }

    public void b() {
        CameraPreview cameraPreview = this.s;
        if (cameraPreview == null) {
            return;
        }
        Rect framingRect = cameraPreview.getFramingRect();
        zpi previewSize = this.s.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.t = framingRect;
        this.u = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        zpi zpiVar;
        b();
        Rect rect = this.t;
        if (rect == null || (zpiVar = this.u) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.i.setColor(this.j != null ? this.l : this.k);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.i);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.i);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.i);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.i);
        if (this.j != null) {
            this.i.setAlpha(Opcodes.IF_ICMPNE);
            canvas.drawBitmap(this.j, (Rect) null, rect, this.i);
            return;
        }
        if (this.o) {
            this.i.setColor(this.m);
            Paint paint = this.i;
            int[] iArr = v;
            paint.setAlpha(iArr[this.p]);
            this.p = (this.p + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.i);
        }
        float width2 = getWidth() / zpiVar.i;
        float height2 = getHeight() / zpiVar.j;
        if (!this.r.isEmpty()) {
            this.i.setAlpha(80);
            this.i.setColor(this.n);
            for (v2h v2hVar : this.r) {
                canvas.drawCircle((int) (v2hVar.c() * width2), (int) (v2hVar.d() * height2), 3.0f, this.i);
            }
            this.r.clear();
        }
        if (!this.q.isEmpty()) {
            this.i.setAlpha(Opcodes.IF_ICMPNE);
            this.i.setColor(this.n);
            for (v2h v2hVar2 : this.q) {
                canvas.drawCircle((int) (v2hVar2.c() * width2), (int) (v2hVar2.d() * height2), 6.0f, this.i);
            }
            List<v2h> list = this.q;
            List<v2h> list2 = this.r;
            this.q = list2;
            this.r = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.s = cameraPreview;
        cameraPreview.i(new a());
    }

    public void setLaserVisibility(boolean z) {
        this.o = z;
    }

    public void setMaskColor(int i) {
        this.k = i;
    }
}
