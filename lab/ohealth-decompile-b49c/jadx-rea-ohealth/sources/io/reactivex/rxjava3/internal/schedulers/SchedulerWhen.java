package io.reactivex.rxjava3.internal.schedulers;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.r28;
import com.oplus.aiunit.vision.sk3;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class SchedulerWhen extends fqh implements io.reactivex.rxjava3.disposables.a {
    public static final io.reactivex.rxjava3.disposables.a l = new d();
    public static final io.reactivex.rxjava3.disposables.a m = io.reactivex.rxjava3.disposables.a.u();
    public final fqh i;
    public final r28<f28<sk3>> j;
    public io.reactivex.rxjava3.disposables.a k;

    public static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        public DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j;
            this.unit = timeUnit;
        }

        @Override // io.reactivex.rxjava3.internal.schedulers.SchedulerWhen.ScheduledAction
        public io.reactivex.rxjava3.disposables.a callActual(fqh.c cVar, bl3 bl3Var) {
            return cVar.schedule(new b(this.action, bl3Var), this.delayTime, this.unit);
        }
    }

    public static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        public ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }

        @Override // io.reactivex.rxjava3.internal.schedulers.SchedulerWhen.ScheduledAction
        public io.reactivex.rxjava3.disposables.a callActual(fqh.c cVar, bl3 bl3Var) {
            return cVar.schedule(new b(this.action, bl3Var));
        }
    }

    public static abstract class ScheduledAction extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements io.reactivex.rxjava3.disposables.a {
        public ScheduledAction() {
            super(SchedulerWhen.l);
        }

        public void call(fqh.c cVar, bl3 bl3Var) {
            io.reactivex.rxjava3.disposables.a aVar;
            io.reactivex.rxjava3.disposables.a aVar2 = get();
            if (aVar2 != SchedulerWhen.m && aVar2 == (aVar = SchedulerWhen.l)) {
                io.reactivex.rxjava3.disposables.a aVarCallActual = callActual(cVar, bl3Var);
                if (compareAndSet(aVar, aVarCallActual)) {
                    return;
                }
                aVarCallActual.dispose();
            }
        }

        public abstract io.reactivex.rxjava3.disposables.a callActual(fqh.c cVar, bl3 bl3Var);

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            getAndSet(SchedulerWhen.m).dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    public static final class a implements g98<ScheduledAction, sk3> {
        public final fqh.c i;

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.SchedulerWhen$a$a, reason: collision with other inner class name */
        public final class C0639a extends sk3 {
            public final ScheduledAction i;

            public C0639a(ScheduledAction scheduledAction) {
                this.i = scheduledAction;
            }

            @Override // com.oplus.aiunit.vision.sk3
            public void j(bl3 bl3Var) {
                bl3Var.onSubscribe(this.i);
                this.i.call(a.this.i, bl3Var);
            }
        }

        public a(fqh.c cVar) {
            this.i = cVar;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public sk3 apply(ScheduledAction scheduledAction) {
            return new C0639a(scheduledAction);
        }
    }

    public static class b implements Runnable {
        public final bl3 i;
        public final Runnable j;

        public b(Runnable runnable, bl3 bl3Var) {
            this.j = runnable;
            this.i = bl3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.j.run();
            } finally {
                this.i.onComplete();
            }
        }
    }

    public static final class d implements io.reactivex.rxjava3.disposables.a {
        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SchedulerWhen(g98<f28<f28<sk3>>, sk3> g98Var, fqh fqhVar) {
        this.i = fqhVar;
        r28 r28VarB = UnicastProcessor.D().B();
        this.j = r28VarB;
        try {
            this.k = ((sk3) g98Var.apply(r28VarB)).h();
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        fqh.c cVarCreateWorker = this.i.createWorker();
        r28<T> r28VarB = UnicastProcessor.D().B();
        f28<sk3> f28VarM = r28VarB.m(new a(cVarCreateWorker));
        c cVar = new c(r28VarB, cVarCreateWorker);
        this.j.onNext(f28VarM);
        return cVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.k.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.k.isDisposed();
    }

    public static final class c extends fqh.c {
        public final AtomicBoolean i = new AtomicBoolean();
        public final r28<ScheduledAction> j;
        public final fqh.c k;

        public c(r28<ScheduledAction> r28Var, fqh.c cVar) {
            this.j = r28Var;
            this.k = cVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.i.compareAndSet(false, true)) {
                this.j.onComplete();
                this.k.dispose();
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.i.get();
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j, timeUnit);
            this.j.onNext(delayedAction);
            return delayedAction;
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.j.onNext(immediateAction);
            return immediateAction;
        }
    }
}
