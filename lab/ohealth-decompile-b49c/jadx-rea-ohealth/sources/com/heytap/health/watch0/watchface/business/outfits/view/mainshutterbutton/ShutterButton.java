package com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class ShutterButton extends RotateImageView {
    public b p;
    public boolean q;
    public boolean r;

    public class a implements Runnable {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutterButton.this.c(this.i);
        }
    }

    public interface b {
        boolean a();

        void b(ShutterButton shutterButton);

        void c(ShutterButton shutterButton);

        void d(ShutterButton shutterButton);

        void e(ShutterButton shutterButton);

        void f(ShutterButton shutterButton, boolean z);

        void g(ShutterButton shutterButton);
    }

    public ShutterButton(Context context) {
        super(context);
        this.r = false;
    }

    public final void c(boolean z) {
        b bVar = this.p;
        if (bVar != null) {
            bVar.f(this, z);
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        boolean zIsPressed = isPressed();
        if (zIsPressed != this.q) {
            if (zIsPressed) {
                c(zIsPressed);
            } else {
                post(new a(zIsPressed));
            }
            this.q = zIsPressed;
        }
    }

    @Override // com.heytap.health.watch0.watchface.business.outfits.view.mainshutterbutton.RotateImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        b bVar2;
        hnp.f("ShutterButton", "onTouchEvent, isEnabled: " + isEnabled() + ", event.getAction: " + motionEvent.getAction() + ", getY: " + motionEvent.getY() + ", getRawY: " + motionEvent.getRawY());
        b bVar3 = this.p;
        if (bVar3 != null && !bVar3.a()) {
            return super.onTouchEvent(motionEvent);
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.r) {
            b bVar4 = this.p;
            if (bVar4 != null) {
                bVar4.d(this);
            }
            this.r = false;
        }
        if (motionEvent.getAction() == 0 && (bVar2 = this.p) != null) {
            bVar2.b(this);
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (bVar = this.p) != null) {
            bVar.c(this);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        b bVar = this.p;
        if (bVar != null) {
            bVar.e(this);
        }
        return zPerformClick;
    }

    @Override // android.view.View
    public boolean performLongClick() {
        this.r = true;
        b bVar = this.p;
        if (bVar != null) {
            bVar.g(this);
        }
        return true;
    }

    public void setOnShutterButtonListener(b bVar) {
        this.p = bVar;
    }

    public ShutterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = false;
    }

    public ShutterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = false;
    }
}
