package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.GestureDetectorCompat;

/* loaded from: classes9.dex */
public class q3b {
    public View a;
    public Runnable b;
    public GestureDetectorCompat c;
    public View.OnTouchListener f;
    public Handler e = new b(Looper.getMainLooper());
    public GestureDetector.OnGestureListener d = new a();

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            q3b.this.e.sendEmptyMessage(2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            q3b.this.e.sendEmptyMessage(1);
            return true;
        }
    }

    public class b extends Handler {
        public b(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                q3b.this.b.run();
            } else if (i == 2 && q3b.this.a.isEnabled()) {
                q3b.this.b.run();
                sendEmptyMessageDelayed(2, 100L);
            }
        }
    }

    public q3b(View view, Runnable runnable) {
        this.a = view;
        this.b = runnable;
        this.c = new GestureDetectorCompat(this.a.getContext(), this.d);
        e();
    }

    public static /* synthetic */ boolean a(q3b q3bVar, View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = q3bVar.f;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        q3bVar.c.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 3 && motionEvent.getActionMasked() != 1) {
            return true;
        }
        q3bVar.e.removeMessages(2);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void e() {
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.p3b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return q3b.a(this.i, view, motionEvent);
            }
        });
    }

    public void f() {
        this.e.removeCallbacksAndMessages(null);
        this.e = null;
        View view = this.a;
        if (view != null) {
            view.setOnTouchListener(null);
            this.a.removeCallbacks(this.b);
            this.a = null;
        }
        this.b = null;
        this.f = null;
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f = onTouchListener;
    }
}
