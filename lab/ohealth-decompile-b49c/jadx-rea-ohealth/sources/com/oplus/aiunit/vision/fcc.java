package com.oplus.aiunit.vision;

import android.view.View;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class fcc implements View.OnClickListener {
    public final b i;
    public final a j;

    public static final class a extends ocd<Object> {
        public b i;

        /* renamed from: com.oplus.aiunit.vision.fcc$a$a, reason: collision with other inner class name */
        public class C0530a implements b.a, io.reactivex.rxjava3.disposables.a {
            public bed<? super Object> i;
            public boolean j;

            public C0530a(bed<? super Object> bedVar) {
                this.i = bedVar;
            }

            @Override // com.oplus.aiunit.vision.fcc.b.a
            public void a(Object obj) {
                if (isDisposed()) {
                    return;
                }
                this.i.onNext(obj);
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public void dispose() {
                this.j = true;
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public boolean isDisposed() {
                return this.j;
            }
        }

        public a(b bVar) {
            this.i = bVar;
        }

        @Override // com.oplus.aiunit.vision.ocd
        public void C0(bed<? super Object> bedVar) {
            C0530a c0530a = new C0530a(bedVar);
            bedVar.onSubscribe(c0530a);
            this.i.setOnClickListener(c0530a);
        }
    }

    public static final class b {
        public a a;

        public interface a {
            void a(Object obj);
        }

        public void a(Object obj) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(obj);
            }
        }

        public void setOnClickListener(a aVar) {
            this.a = aVar;
        }

        public b() {
        }
    }

    public fcc() {
        b bVar = new b();
        this.i = bVar;
        this.j = new a(bVar);
    }

    public static ocd<Object> c(View view) {
        fcc fccVar = new fcc();
        view.setOnClickListener(fccVar);
        return fccVar.b(1);
    }

    public void a(Object obj) {
        this.i.a(obj);
    }

    public ocd<Object> b(int i) {
        return this.j.G0(i, TimeUnit.SECONDS);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a(view);
    }
}
