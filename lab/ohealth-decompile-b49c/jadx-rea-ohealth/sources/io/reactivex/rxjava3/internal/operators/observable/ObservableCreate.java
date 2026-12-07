package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.it2;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableCreate<T> extends ocd<T> {
    public final odd<T> i;

    public static final class CreateEmitter<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements add<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -3434801548987643227L;
        final bed<? super T> observer;

        public CreateEmitter(bed<? super T> bedVar) {
            this.observer = bedVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.add, io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.observer.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onNext(T t) {
            if (t == null) {
                onError(ExceptionHelper.b("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.observer.onNext(t);
            }
        }

        public add<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // com.oplus.aiunit.vision.add
        public void setCancellable(it2 it2Var) {
            setDisposable(new CancellableDisposable(it2Var));
        }

        @Override // com.oplus.aiunit.vision.add
        public void setDisposable(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.set(this, aVar);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        @Override // com.oplus.aiunit.vision.add
        public boolean tryOnError(Throwable th) {
            if (th == null) {
                th = ExceptionHelper.b("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th);
                dispose();
                return true;
            } catch (Throwable th2) {
                dispose();
                throw th2;
            }
        }
    }

    public static final class SerializedEmitter<T> extends AtomicInteger implements add<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final add<T> emitter;
        final AtomicThrowable errors = new AtomicThrowable();
        final c4l<T> queue = new c4l<>(16);

        public SerializedEmitter(add<T> addVar) {
            this.emitter = addVar;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            add<T> addVar = this.emitter;
            c4l<T> c4lVar = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            int iAddAndGet = 1;
            while (!addVar.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    c4lVar.clear();
                    atomicThrowable.tryTerminateConsumer(addVar);
                    return;
                }
                boolean z = this.done;
                T tPoll = c4lVar.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    addVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    addVar.onNext(tPoll);
                }
            }
            c4lVar.clear();
        }

        @Override // com.oplus.aiunit.vision.add, io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onComplete() {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.vv6
        public void onNext(T t) {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            if (t == null) {
                onError(ExceptionHelper.b("onNext called with a null value."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.emitter.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c4l<T> c4lVar = this.queue;
                synchronized (c4lVar) {
                    c4lVar.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public add<T> serialize() {
            return this;
        }

        @Override // com.oplus.aiunit.vision.add
        public void setCancellable(it2 it2Var) {
            this.emitter.setCancellable(it2Var);
        }

        @Override // com.oplus.aiunit.vision.add
        public void setDisposable(io.reactivex.rxjava3.disposables.a aVar) {
            this.emitter.setDisposable(aVar);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        @Override // com.oplus.aiunit.vision.add
        public boolean tryOnError(Throwable th) {
            if (!this.done && !this.emitter.isDisposed()) {
                if (th == null) {
                    th = ExceptionHelper.b("onError called with a null Throwable.");
                }
                if (this.errors.tryAddThrowable(th)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }
    }

    public ObservableCreate(odd<T> oddVar) {
        this.i = oddVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        CreateEmitter createEmitter = new CreateEmitter(bedVar);
        bedVar.onSubscribe(createEmitter);
        try {
            this.i.a(createEmitter);
        } catch (Throwable th) {
            u17.b(th);
            createEmitter.onError(th);
        }
    }
}
