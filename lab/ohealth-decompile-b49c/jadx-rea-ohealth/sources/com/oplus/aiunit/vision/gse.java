package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes9.dex */
public class gse {
    public View a;
    public c b;
    public float[] c = new float[2];
    public View.OnTouchListener d = new a();
    public View.OnClickListener e = new b();

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                gse.this.c[0] = motionEvent.getX();
                gse.this.c[1] = motionEvent.getY();
            }
            return false;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (j92.c(view.getContext()) || (gse.this.c[0] == 0.0f && gse.this.c[1] == 0.0f)) {
                gse.this.b.a(view, view.getWidth() / 2, view.getHeight() / 2);
                return;
            }
            gse.this.b.a(view, Math.round(gse.this.c[0]), Math.round(gse.this.c[1]));
        }
    }

    public interface c {
        void a(View view, int i, int i2);
    }

    public gse(View view, c cVar) {
        this.a = view;
        this.b = cVar;
    }

    public View c() {
        return this.a;
    }

    public void d() {
        this.a.setOnTouchListener(this.d);
        this.a.setOnClickListener(this.e);
    }

    public void e() {
        this.a.setOnClickListener(null);
        this.a.setOnTouchListener(null);
    }
}
