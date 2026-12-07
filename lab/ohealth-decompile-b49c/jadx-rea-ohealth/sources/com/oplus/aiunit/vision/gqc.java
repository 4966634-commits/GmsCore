package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public class gqc {

    public static class a {
        public View a;
        public final gqc b = new gqc();
        public final iqc c = new iqc();

        @SuppressLint({"ClickableViewAccessibility"})
        public gqc b() {
            this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.fqc
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.i.c(view, motionEvent);
                }
            });
            return this.b;
        }

        public final /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                f2b.o("NearPressFeedbackHelper", "MotionEvent.ACTION_DOWN");
                this.c.l(view);
                return false;
            }
            if (action == 1) {
                f2b.o("NearPressFeedbackHelper", "MotionEvent.ACTION_UP");
                this.c.m(view);
                return false;
            }
            if (action != 3) {
                return false;
            }
            f2b.o("NearPressFeedbackHelper", "MotionEvent.ACTION_CANCEL");
            this.c.k(view);
            return false;
        }

        public a d(View view) {
            this.a = view;
            return this;
        }
    }

    public gqc() {
    }
}
