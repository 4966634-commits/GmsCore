package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.psn;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes12.dex */
public final class ObservableObserveOn<T> extends k8<T, T> {
    public final fqh j;
    public final boolean k;
    public final int l;

    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements bed<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final bed<? super T> downstream;
        Throwable error;
        boolean outputFused;
        sji<T> queue;
        int sourceMode;
        io.reactivex.rxjava3.disposables.a upstream;
        final fqh.c worker;

        public ObserveOnObserver(bed<? super T> bedVar, fqh.c cVar, boolean z, int i) {
            this.downstream = bedVar;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        public boolean checkTerminated(boolean z, boolean z2, bed<? super T> bedVar) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.disposed = true;
                if (th != null) {
                    bedVar.onError(th);
                } else {
                    bedVar.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th != null) {
                this.disposed = true;
                this.queue.clear();
                bedVar.onError(th);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.disposed = true;
            bedVar.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainNormal() {
            sji<T> sjiVar = this.queue;
            bed<? super T> bedVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, sjiVar.isEmpty(), bedVar)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        T tPoll = sjiVar.poll();
                        boolean z2 = tPoll == null;
                        if (checkTerminated(z, z2, bedVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            bedVar.onNext(tPoll);
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.disposed = true;
                        this.upstream.dispose();
                        sjiVar.clear();
                        bedVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.done) {
                gfh.u(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            schedule();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                if (aVar instanceof c6f) {
                    c6f c6fVar = (c6f) aVar;
                    int iRequestFusion = c6fVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new c4l(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            return this.queue.poll();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }
    }

    public ObservableObserveOn(udd<T> uddVar, fqh fqhVar, boolean z, int i) {
        super(uddVar);
        this.j = fqhVar;
        this.k = z;
        this.l = i;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        fqh fqhVar = this.j;
        if (fqhVar instanceof psn) {
            this.i.subscribe(bedVar);
        } else {
            this.i.subscribe(new ObserveOnObserver(bedVar, fqhVar.createWorker(), this.k, this.l));
        }
    }
}
