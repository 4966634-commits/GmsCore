package autodispose2.androidx.lifecycle;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.l8b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.vv0;
import com.oplus.aiunit.vision.wj1;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes9.dex */
public class a extends ocd<Lifecycle.Event> {
    public final Lifecycle i;
    public final wj1<Lifecycle.Event> j = wj1.h1();

    /* renamed from: autodispose2.androidx.lifecycle.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0144a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Lifecycle.State.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b extends l8b implements LifecycleObserver {
        public final Lifecycle j;
        public final bed<? super Lifecycle.Event> k;
        public final wj1<Lifecycle.Event> l;

        public b(Lifecycle lifecycle, bed<? super Lifecycle.Event> bedVar, wj1<Lifecycle.Event> wj1Var) {
            this.j = lifecycle;
            this.k = bedVar;
            this.l = wj1Var;
        }

        @Override // com.oplus.aiunit.vision.l8b
        public void a() {
            this.j.removeObserver(this);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
        public void onStateChange(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (isDisposed()) {
                return;
            }
            if (event != Lifecycle.Event.ON_CREATE || this.l.i1() != event) {
                this.l.onNext(event);
            }
            this.k.onNext(event);
        }
    }

    public a(Lifecycle lifecycle) {
        this.i = lifecycle;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super Lifecycle.Event> bedVar) {
        b bVar = new b(this.i, bedVar, this.j);
        bedVar.onSubscribe(bVar);
        if (!vv0.b()) {
            bedVar.onError(new IllegalStateException("Lifecycles can only be bound to on the main thread!"));
            return;
        }
        this.i.addObserver(bVar);
        if (bVar.isDisposed()) {
            this.i.removeObserver(bVar);
        }
    }

    public void f1() {
        int i = C0144a.a[this.i.getCurrentState().ordinal()];
        this.j.onNext(i != 1 ? i != 2 ? (i == 3 || i == 4) ? Lifecycle.Event.ON_RESUME : Lifecycle.Event.ON_DESTROY : Lifecycle.Event.ON_START : Lifecycle.Event.ON_CREATE);
    }

    public Lifecycle.Event g1() {
        return this.j.i1();
    }
}
