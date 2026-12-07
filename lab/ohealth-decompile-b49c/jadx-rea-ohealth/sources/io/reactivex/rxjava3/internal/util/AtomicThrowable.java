package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.vv6;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == ExceptionHelper.a;
    }

    public Throwable terminate() {
        return ExceptionHelper.e(this);
    }

    public boolean tryAddThrowable(Throwable th) {
        return ExceptionHelper.a(this, th);
    }

    public boolean tryAddThrowableOrReport(Throwable th) {
        if (tryAddThrowable(th)) {
            return true;
        }
        gfh.u(th);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.a) {
            return;
        }
        gfh.u(thTerminate);
    }

    public void tryTerminateConsumer(itl<?> itlVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            itlVar.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            itlVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(bed<?> bedVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            bedVar.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            bedVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(ijb<?> ijbVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            ijbVar.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            ijbVar.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(eli<?> eliVar) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.a) {
            return;
        }
        eliVar.onError(thTerminate);
    }

    public void tryTerminateConsumer(bl3 bl3Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            bl3Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            bl3Var.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(vv6<?> vv6Var) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            vv6Var.onComplete();
        } else if (thTerminate != ExceptionHelper.a) {
            vv6Var.onError(thTerminate);
        }
    }
}
