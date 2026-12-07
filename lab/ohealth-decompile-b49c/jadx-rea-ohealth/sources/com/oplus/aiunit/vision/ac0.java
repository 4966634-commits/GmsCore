package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import autodispose2.OutsideScopeException;
import autodispose2.lifecycle.LifecycleEndedException;

/* loaded from: classes9.dex */
public final class ac0 implements aua<Lifecycle.Event> {
    public static final l84<Lifecycle.Event> c = new l84() { // from class: com.oplus.aiunit.vision.zb0
        @Override // com.oplus.aiunit.vision.l84, com.oplus.aiunit.vision.g98
        public final Object apply(Object obj) {
            return ac0.e((Lifecycle.Event) obj);
        }
    };
    public final l84<Lifecycle.Event> a;
    public final autodispose2.androidx.lifecycle.a b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class b implements l84<Lifecycle.Event> {
        public final Lifecycle.Event i;

        public b(Lifecycle.Event event) {
            this.i = event;
        }

        @Override // com.oplus.aiunit.vision.l84, com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Lifecycle.Event apply(Lifecycle.Event event) throws OutsideScopeException {
            return this.i;
        }
    }

    public ac0(Lifecycle lifecycle, l84<Lifecycle.Event> l84Var) {
        this.b = new autodispose2.androidx.lifecycle.a(lifecycle);
        this.a = l84Var;
    }

    public static /* synthetic */ Lifecycle.Event e(Lifecycle.Event event) {
        int i = a.a[event.ordinal()];
        if (i == 1) {
            return Lifecycle.Event.ON_DESTROY;
        }
        if (i == 2) {
            return Lifecycle.Event.ON_STOP;
        }
        if (i == 3) {
            return Lifecycle.Event.ON_PAUSE;
        }
        if (i == 4) {
            return Lifecycle.Event.ON_STOP;
        }
        throw new LifecycleEndedException("Lifecycle has ended! Last event was " + event);
    }

    public static ac0 f(Lifecycle lifecycle) {
        return h(lifecycle, c);
    }

    public static ac0 g(Lifecycle lifecycle, Lifecycle.Event event) {
        return h(lifecycle, new b(event));
    }

    public static ac0 h(Lifecycle lifecycle, l84<Lifecycle.Event> l84Var) {
        return new ac0(lifecycle, l84Var);
    }

    public static ac0 i(LifecycleOwner lifecycleOwner) {
        return f(lifecycleOwner.getLifecycle());
    }

    public static ac0 j(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        return g(lifecycleOwner.getLifecycle(), event);
    }

    @Override // com.oplus.aiunit.vision.aua
    public ocd<Lifecycle.Event> a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.msh
    public dl3 c() {
        return eua.c(this);
    }

    @Override // com.oplus.aiunit.vision.aua
    public l84<Lifecycle.Event> d() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.aua
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Lifecycle.Event b() {
        this.b.f1();
        return this.b.g1();
    }
}
