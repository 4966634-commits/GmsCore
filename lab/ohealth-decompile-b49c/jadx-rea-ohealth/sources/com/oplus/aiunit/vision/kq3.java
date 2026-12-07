package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class kq3 implements io.reactivex.rxjava3.disposables.a, fc6 {
    public xld<io.reactivex.rxjava3.disposables.a> i;
    public volatile boolean j;

    @Override // com.oplus.aiunit.vision.fc6
    public boolean a(io.reactivex.rxjava3.disposables.a aVar) {
        Objects.requireNonNull(aVar, "disposable is null");
        if (!this.j) {
            synchronized (this) {
                try {
                    if (!this.j) {
                        xld<io.reactivex.rxjava3.disposables.a> xldVar = this.i;
                        if (xldVar == null) {
                            xldVar = new xld<>();
                            this.i = xldVar;
                        }
                        xldVar.a(aVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        aVar.dispose();
        return false;
    }

    @Override // com.oplus.aiunit.vision.fc6
    public boolean b(io.reactivex.rxjava3.disposables.a aVar) {
        Objects.requireNonNull(aVar, "disposable is null");
        if (this.j) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.j) {
                    return false;
                }
                xld<io.reactivex.rxjava3.disposables.a> xldVar = this.i;
                if (xldVar != null && xldVar.e(aVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fc6
    public boolean c(io.reactivex.rxjava3.disposables.a aVar) {
        if (!b(aVar)) {
            return false;
        }
        aVar.dispose();
        return true;
    }

    public void d() {
        if (this.j) {
            return;
        }
        synchronized (this) {
            try {
                if (this.j) {
                    return;
                }
                xld<io.reactivex.rxjava3.disposables.a> xldVar = this.i;
                this.i = null;
                e(xldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.j) {
            return;
        }
        synchronized (this) {
            try {
                if (this.j) {
                    return;
                }
                this.j = true;
                xld<io.reactivex.rxjava3.disposables.a> xldVar = this.i;
                this.i = null;
                e(xldVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(xld<io.reactivex.rxjava3.disposables.a> xldVar) {
        if (xldVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : xldVar.b()) {
            if (obj instanceof io.reactivex.rxjava3.disposables.a) {
                try {
                    ((io.reactivex.rxjava3.disposables.a) obj).dispose();
                } catch (Throwable th) {
                    u17.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.h((Throwable) arrayList.get(0));
        }
    }

    public int f() {
        if (this.j) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.j) {
                    return 0;
                }
                xld<io.reactivex.rxjava3.disposables.a> xldVar = this.i;
                return xldVar != null ? xldVar.g() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.j;
    }
}
