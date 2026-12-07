package io.grpc.binder.internal;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.UserHandle;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.jl1;
import com.oplus.aiunit.vision.jse;
import io.grpc.Status;
import io.grpc.binder.internal.a;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class ServiceBinding implements io.grpc.binder.internal.a, ServiceConnection {
    public static final Logger r = Logger.getLogger(ServiceBinding.class.getName());
    public final jl1 i;
    public final Intent j;
    public final UserHandle k;
    public final int l;
    public final a.InterfaceC0609a m;
    public final Executor n;
    public State o;
    public Context p;
    public State q;

    public enum BindMethodType {
        BIND_SERVICE("bindService"),
        BIND_SERVICE_AS_USER("bindServiceAsUser"),
        DEVICE_POLICY_BIND_SEVICE_ADMIN("DevicePolicyManager.bindDeviceAdminServiceAsUser");

        private final String methodName;

        BindMethodType(String str) {
            this.methodName = str;
        }

        public String methodName() {
            return this.methodName;
        }
    }

    public enum State {
        NOT_BINDING,
        BINDING,
        BOUND,
        UNBOUND
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BindMethodType.values().length];
            a = iArr;
            try {
                iArr[BindMethodType.BIND_SERVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BindMethodType.BIND_SERVICE_AS_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BindMethodType.DEVICE_POLICY_BIND_SEVICE_ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @AnyThread
    public ServiceBinding(Executor executor, Context context, jl1 jl1Var, Intent intent, UserHandle userHandle, int i, a.InterfaceC0609a interfaceC0609a) {
        synchronized (this) {
            this.j = intent;
            this.l = i;
            this.m = interfaceC0609a;
            this.p = context;
            this.n = executor;
            this.i = jl1Var;
            this.k = userHandle;
            State state = State.NOT_BINDING;
            this.o = state;
            this.q = state;
        }
    }

    public static Status c(Context context, Intent intent, ServiceConnection serviceConnection, int i, jl1 jl1Var, UserHandle userHandle) {
        Intent intent2;
        BindMethodType bindMethodType = BindMethodType.BIND_SERVICE;
        boolean zBindService = false;
        try {
            if (userHandle == null) {
                jse.z(jl1Var.b() == null, "BindingChannelCredentials is expected to have null devicePolicyAdmin when targetUserHandle is not set");
            } else {
                bindMethodType = jl1Var.b() != null ? BindMethodType.DEVICE_POLICY_BIND_SEVICE_ADMIN : BindMethodType.BIND_SERVICE_AS_USER;
            }
            int i2 = a.a[bindMethodType.ordinal()];
            if (i2 == 1) {
                intent2 = intent;
                zBindService = context.bindService(intent2, serviceConnection, i);
            } else if (i2 == 2) {
                intent2 = intent;
                zBindService = context.bindServiceAsUser(intent2, serviceConnection, i, userHandle);
            } else if (i2 != 3) {
                intent2 = intent;
            } else {
                intent2 = intent;
                zBindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser(jl1Var.b(), intent2, serviceConnection, i, userHandle);
            }
            if (zBindService) {
                return Status.e;
            }
            return Status.r.r(bindMethodType.methodName() + "(" + intent2 + ") returned false");
        } catch (SecurityException e) {
            return Status.l.q(e).r("SecurityException from " + bindMethodType.methodName());
        } catch (RuntimeException e2) {
            return Status.s.q(e2).r("RuntimeException from " + bindMethodType.methodName());
        }
    }

    public static void e(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (RuntimeException e) {
            r.log(Level.FINE, "Could not clean up after bindService() failure.", (Throwable) e);
        }
    }

    @Override // io.grpc.binder.internal.a
    @AnyThread
    public synchronized void bind() throws Throwable {
        final ServiceBinding serviceBinding;
        try {
            try {
                if (this.o == State.NOT_BINDING) {
                    this.o = State.BINDING;
                    serviceBinding = this;
                    final Status statusC = c(this.p, this.j, serviceBinding, this.l, this.i, this.k);
                    if (!statusC.p()) {
                        e(serviceBinding.p, serviceBinding);
                        serviceBinding.o = State.UNBOUND;
                        serviceBinding.n.execute(new Runnable() { // from class: com.oplus.aiunit.vision.o3i
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.i.g(statusC);
                            }
                        });
                    }
                } else {
                    serviceBinding = this;
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    @MainThread
    public final void d() {
        this.p = null;
    }

    @MainThread
    public final void f(IBinder iBinder) {
        if (this.q == State.NOT_BINDING) {
            this.q = State.BOUND;
            r.log(Level.FINEST, "notify bound - notifying");
            this.m.c(iBinder);
        }
    }

    @MainThread
    public final void g(Status status) {
        Logger logger = r;
        Level level = Level.FINEST;
        logger.log(level, "notify unbound ", status);
        d();
        State state = this.q;
        State state2 = State.UNBOUND;
        if (state != state2) {
            this.q = state2;
            logger.log(level, "notify unbound - notifying");
            this.m.a(status);
        }
    }

    @AnyThread
    public void h(final Status status) {
        Context context;
        synchronized (this) {
            try {
                State state = this.o;
                context = (state == State.BINDING || state == State.BOUND) ? this.p : null;
                this.o = State.UNBOUND;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n.execute(new Runnable() { // from class: com.oplus.aiunit.vision.n3i
            @Override // java.lang.Runnable
            public final void run() {
                this.i.g(status);
            }
        });
        if (context != null) {
            context.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onBindingDied(ComponentName componentName) {
        h(Status.t.r("onBindingDied: " + componentName));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onNullBinding(ComponentName componentName) {
        h(Status.r.r("onNullBinding: " + componentName));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        synchronized (this) {
            try {
                if (this.o == State.BINDING) {
                    this.o = State.BOUND;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            f(iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public void onServiceDisconnected(ComponentName componentName) {
        h(Status.t.r("onServiceDisconnected: " + componentName));
    }

    @Override // io.grpc.binder.internal.a
    @AnyThread
    public void unbind() {
        h(Status.f);
    }
}
