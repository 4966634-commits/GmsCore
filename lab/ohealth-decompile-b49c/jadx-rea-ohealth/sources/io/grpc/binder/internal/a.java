package io.grpc.binder.internal;

import android.os.IBinder;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import io.grpc.Status;

/* loaded from: classes12.dex */
public interface a {

    /* renamed from: io.grpc.binder.internal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0609a {
        @MainThread
        void a(Status status);

        @MainThread
        void c(IBinder iBinder);
    }

    @AnyThread
    void bind();

    @AnyThread
    void unbind();
}
