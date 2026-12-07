package com.coui.appcompat.stepper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.stepper.COUIStepperView;
import com.oplus.aiunit.vision.ax9;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.mgd;
import com.oplus.aiunit.vision.q3b;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.vdd;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.stepper.R$dimen;
import com.support.stepper.R$id;
import com.support.stepper.R$layout;
import com.support.stepper.R$style;
import com.support.stepper.R$styleable;
import java.util.Observable;
import java.util.Observer;

/* loaded from: classes9.dex */
public class COUIStepperView extends ConstraintLayout implements ax9, Observer {
    public final String i;
    public Context j;
    public vdd k;
    public ImageView l;
    public ImageView m;
    public TextView n;
    public mgd o;
    public int p;
    public final Runnable q;
    public final Runnable r;
    public q3b s;
    public q3b t;
    public int u;

    public COUIStepperView(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ void b(COUIStepperView cOUIStepperView) {
        cOUIStepperView.performHapticFeedback(308, 0);
        cOUIStepperView.j();
    }

    public static /* synthetic */ boolean c(yg2 yg2Var, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            yg2Var.h(true);
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return false;
        }
        yg2Var.h(false);
        return false;
    }

    public static /* synthetic */ void d(COUIStepperView cOUIStepperView) {
        cOUIStepperView.performHapticFeedback(308, 0);
        cOUIStepperView.i();
    }

    private int getNumForMaxWidth() {
        int i = 1;
        float f = 0.0f;
        for (int i2 = 0; i2 < 10; i2++) {
            float fMeasureText = this.n.getPaint().measureText(String.valueOf(i2));
            if (fMeasureText > f) {
                i = i2;
                f = fMeasureText;
            }
        }
        return i;
    }

    public final void e() throws Resources.NotFoundException {
        f(this.m, this.t);
        f(this.l, this.s);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void f(ImageView imageView, q3b q3bVar) throws Resources.NotFoundException {
        float dimension = getContext().getResources().getDimension(R$dimen.stepper_button_size);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        RectF rectF = new RectF(0.0f, 0.0f, dimension, dimension);
        shapeDrawable.getPaint().setColor(zb2.a(getContext(), R$attr.couiColorPressBackground));
        int i = (int) dimension;
        shapeDrawable.setBounds(0, 0, i, i);
        vd2 vd2Var = new vd2(getContext(), 0);
        float f = dimension / 2.0f;
        vd2Var.D(rectF, f, f);
        dh2 dh2Var = new dh2(getContext());
        dh2Var.w(rectF, f, f);
        final yg2 yg2Var = new yg2(new Drawable[]{shapeDrawable, vd2Var, dh2Var});
        yg2Var.c(imageView, 2);
        imageView.setBackground(yg2Var);
        q3bVar.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.ch2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return COUIStepperView.c(yg2Var, view, motionEvent);
            }
        });
    }

    public void g(@Nullable AttributeSet attributeSet, int i) {
        int i2 = R$style.COUIStepperViewDefStyle;
        this.u = i2;
        LayoutInflater.from(getContext()).inflate(R$layout.coui_stepper_view, this);
        this.l = (ImageView) findViewById(R$id.plus);
        this.m = (ImageView) findViewById(R$id.minus);
        this.n = (TextView) findViewById(R$id.indicator);
        this.s = new q3b(this.l, this.q);
        this.t = new q3b(this.m, this.r);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIStepperView, i, i2);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMaximum, 9999);
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMinimum, -999);
        int i5 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiDefStep, 0);
        this.p = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiUnit, 1);
        h(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        vdd vddVar = new vdd();
        this.k = vddVar;
        vddVar.addObserver(this);
        setMaximum(i3);
        setMinimum(i4);
        setCurStep(i5);
    }

    public int getCurStep() {
        return this.k.c();
    }

    public int getMaximum() {
        return this.k.a();
    }

    public int getMinimum() {
        return this.k.b();
    }

    public int getUnit() {
        return this.p;
    }

    public final void h(TypedArray typedArray) {
        try {
            int resourceId = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperTextStyle, 0);
            int resourceId2 = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperPlusImage, 0);
            int resourceId3 = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperMinusImage, 0);
            if (resourceId != 0) {
                this.n.setTextAppearance(resourceId);
            }
            if (resourceId2 != 0) {
                this.l.setImageDrawable(ContextCompat.getDrawable(getContext(), resourceId2));
            }
            if (resourceId3 != 0) {
                this.m.setImageDrawable(ContextCompat.getDrawable(getContext(), resourceId3));
            }
            e();
        } catch (Resources.NotFoundException e) {
            Log.e("COUIStepperView", e.getMessage());
        }
    }

    public void i() {
        vdd vddVar = this.k;
        vddVar.f(vddVar.c() - getUnit());
    }

    public void j() {
        vdd vddVar = this.k;
        vddVar.f(vddVar.c() + getUnit());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int numForMaxWidth = getNumForMaxWidth();
        String[] strArrSplit = String.valueOf(getMaximum()).split("");
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            sb.append(numForMaxWidth);
        }
        this.n.setWidth(Math.round(this.n.getPaint().measureText(sb.toString())));
        super.onMeasure(i, i2);
    }

    public void release() {
        this.s.f();
        this.t.f();
        this.k.deleteObservers();
        this.o = null;
    }

    public void setCurStep(int i) {
        this.k.f(i);
    }

    public void setMaximum(int i) {
        this.k.d(i);
    }

    public void setMinimum(int i) {
        this.k.e(i);
    }

    @Override // com.oplus.aiunit.vision.ax9
    public void setOnStepChangeListener(mgd mgdVar) {
        this.o = mgdVar;
    }

    public void setUnit(int i) {
        this.p = i;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        int iC = ((vdd) observable).c();
        int iIntValue = ((Integer) obj).intValue();
        boolean z = false;
        this.l.setEnabled(iC < getMaximum() && isEnabled());
        ImageView imageView = this.m;
        if (iC > getMinimum() && isEnabled()) {
            z = true;
        }
        imageView.setEnabled(z);
        this.n.setText(String.valueOf(iC));
        mgd mgdVar = this.o;
        if (mgdVar != null) {
            mgdVar.a(iC, iIntValue);
        }
    }

    public COUIStepperView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.support.stepper.R$attr.couiStepperViewStyle);
    }

    public COUIStepperView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = "COUIStepperView";
        this.q = new Runnable() { // from class: com.oplus.aiunit.vision.ah2
            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView.b(this.i);
            }
        };
        this.r = new Runnable() { // from class: com.oplus.aiunit.vision.bh2
            @Override // java.lang.Runnable
            public final void run() {
                COUIStepperView.d(this.i);
            }
        };
        this.j = context;
        g(attributeSet, i);
    }
}
