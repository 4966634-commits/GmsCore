package com.heytap.health.zxing.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.heytap.health.base.R$string;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.oplus.aiunit.vision.a6;
import com.oplus.aiunit.vision.axe;
import com.oplus.aiunit.vision.b5f;
import com.oplus.aiunit.vision.cqh;
import com.oplus.aiunit.vision.dr3;
import com.oplus.aiunit.vision.fs2;
import com.oplus.aiunit.vision.hw9;

/* loaded from: classes2.dex */
public abstract class BaseCameraView extends ConstraintLayout implements Handler.Callback {
    public Handler i;
    public b5f j;
    public Context k;
    public a6 l;
    public hw9 m;
    public Rect n;
    public Observer<Boolean> o;

    public BaseCameraView(@NonNull Context context) {
        this(context, null);
    }

    private void l(Context context) {
        axe axeVar = new axe(this.i, context);
        this.l = axeVar;
        View viewA = axeVar.a();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        layoutParams.startToStart = 0;
        layoutParams.topToTop = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        viewA.setLayoutParams(layoutParams);
        addView(viewA);
        h(context);
        g();
    }

    public final void g() {
        this.m = t();
        if (this.o == null) {
            this.o = new Observer() { // from class: com.oplus.aiunit.vision.u41
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws Resources.NotFoundException {
                    this.i.n((Boolean) obj);
                }
            };
        }
        this.l.c().observeForever(this.o);
        post(new Runnable() { // from class: com.oplus.aiunit.vision.v41
            @Override // java.lang.Runnable
            public final void run() {
                this.i.o();
            }
        });
    }

    public abstract void h(Context context);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1) {
            cqh cqhVar = (cqh) message.obj;
            fs2.a("BaseCameraView", "qrcode result:" + cqhVar);
            b5f b5fVar = this.j;
            if (b5fVar != null) {
                boolean zP0 = b5fVar.P0(cqhVar);
                if (zP0) {
                    v();
                }
                a6 a6Var = this.l;
                if (a6Var instanceof axe) {
                    ((axe) a6Var).s().postValue(Boolean.valueOf(zP0));
                }
            }
        }
        return true;
    }

    public final void i() {
        Context context = this.k;
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).finish();
        }
    }

    public void j() throws Resources.NotFoundException {
        Context context = getContext();
        if ((context instanceof AppCompatActivity) && ((AppCompatActivity) context).isFinishing()) {
            fs2.b("BaseCameraView", "displayFrameworkBugMessageAndExit isFinish");
            return;
        }
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(this.k);
        healthAlertDialogBuilder.setTitle(this.k.getResources().getString(R$string.lib_base_share_no_camera));
        healthAlertDialogBuilder.setPositiveButton(R$string.lib_base_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.x41
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.p(dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.y41
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.i.q(dialogInterface);
            }
        });
        healthAlertDialogBuilder.show();
    }

    public final float[] k(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int[] iArr2 = {i3, i4, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + i4};
        int[] iArr3 = new int[2];
        getLocationOnScreen(iArr3);
        float[] fArr = new float[4];
        int i5 = iArr2[0];
        int i6 = iArr3[0];
        float f = i;
        fArr[0] = (i5 - i6) / f;
        int i7 = iArr2[1];
        int i8 = iArr3[1];
        float f2 = i2;
        fArr[1] = (i7 - i8) / f2;
        fArr[2] = (iArr2[2] - i6) / f;
        fArr[3] = (iArr2[3] - i8) / f2;
        for (int i9 = 0; i9 < 4; i9++) {
            if (fArr[i9] < 0.0f) {
                fArr[i9] = 0.0f;
            }
            if (fArr[i9] > 1.0f) {
                fArr[i9] = 1.0f;
            }
        }
        return fArr;
    }

    public final /* synthetic */ void m() {
        Rect rect = this.n;
        if (rect == null || rect.isEmpty()) {
            View viewB = this.m.b();
            this.n = new Rect(viewB.getLeft(), viewB.getTop(), viewB.getLeft() + viewB.getMeasuredWidth(), viewB.getTop() + viewB.getMeasuredHeight());
        }
    }

    public final /* synthetic */ void n(Boolean bool) throws Resources.NotFoundException {
        if (bool.booleanValue()) {
            this.m.c();
            this.m.b().post(new Runnable() { // from class: com.oplus.aiunit.vision.w41
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.m();
                }
            });
        } else {
            this.m.a();
            j();
        }
    }

    public final /* synthetic */ void o() {
        dr3.a.c(s(this));
        dr3.a.d(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i.removeCallbacksAndMessages(null);
        a6 a6Var = this.l;
        if (a6Var != null) {
            if (this.o != null) {
                a6Var.c().removeObserver(this.o);
            }
            this.l.f();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (isInEditMode()) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
        dr3.a.a(getMeasuredWidth());
        dr3.a.b(getMeasuredHeight());
    }

    public final /* synthetic */ void p(DialogInterface dialogInterface, int i) {
        i();
    }

    public final /* synthetic */ void q(DialogInterface dialogInterface) {
        i();
    }

    public void r(Intent intent) {
        this.l.g(intent);
    }

    public RectF s(View view) {
        RectF rectF = new RectF();
        float[] fArrK = k(view, getMeasuredWidth(), getMeasuredHeight());
        rectF.left = fArrK[0];
        rectF.right = fArrK[2];
        rectF.top = fArrK[1];
        rectF.bottom = fArrK[3];
        return rectF;
    }

    public void setQRResultCallback(b5f b5fVar) {
        this.j = b5fVar;
    }

    public abstract hw9 t();

    public void u() {
        this.l.b();
    }

    public void v() {
        this.l.e();
        this.m.a();
    }

    public BaseCameraView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public BaseCameraView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Handler(Looper.getMainLooper(), this);
        this.k = context;
        setBackgroundColor(0);
        l(context);
        if (isForceDarkAllowed()) {
            setForceDarkAllowed(false);
        }
    }
}
