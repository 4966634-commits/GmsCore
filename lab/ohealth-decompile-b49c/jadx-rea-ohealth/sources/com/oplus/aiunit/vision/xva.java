package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class xva implements io.reactivex.rxjava3.disposables.a, fc6 {
    public List<io.reactivex.rxjava3.disposables.a> i;
    public volatile boolean j;

    @Override // com.oplus.aiunit.vision.fc6
    public boolean a(io.reactivex.rxjava3.disposables.a aVar) {
        Objects.requireNonNull(aVar, "d is null");
        if (!this.j) {
            synchronized (this) {
                try {
                    if (!this.j) {
                        List linkedList = this.i;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.i = linkedList;
                        }
                        linkedList.add(aVar);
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
        Objects.requireNonNull(aVar, "Disposable item is null");
        if (this.j) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.j) {
                    return false;
                }
                List<io.reactivex.rxjava3.disposables.a> list = this.i;
                if (list != null && list.remove(aVar)) {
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

    public void d(List<io.reactivex.rxjava3.disposables.a> list) {
        if (list == null) {
            return;
        }
        Iterator<io.reactivex.rxjava3.disposables.a> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                u17.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.h((Throwable) arrayList.get(0));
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
                List<io.reactivex.rxjava3.disposables.a> list = this.i;
                this.i = null;
                d(list);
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
