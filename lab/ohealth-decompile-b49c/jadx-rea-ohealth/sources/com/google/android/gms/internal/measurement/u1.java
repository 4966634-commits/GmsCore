package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.u1.a;
import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.d1s;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.fvr;
import com.oplus.aiunit.vision.gis;
import com.oplus.aiunit.vision.gwr;
import com.oplus.aiunit.vision.j4s;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.jds;
import com.oplus.aiunit.vision.o2s;
import com.oplus.aiunit.vision.o5s;
import com.oplus.aiunit.vision.oas;
import com.oplus.aiunit.vision.pvr;
import com.oplus.aiunit.vision.qds;
import com.oplus.aiunit.vision.r8s;
import com.oplus.aiunit.vision.tas;
import com.oplus.aiunit.vision.tbs;
import com.oplus.aiunit.vision.u4s;
import com.oplus.aiunit.vision.uds;
import com.oplus.aiunit.vision.v0s;
import com.oplus.aiunit.vision.x2s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class u1<MessageType extends u1<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends n1<MessageType, BuilderType> {
    private static Map<Object, u1<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected bis zzb = bis.k();

    public static abstract class a<MessageType extends u1<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends fvr<MessageType, BuilderType> {
        public final MessageType i;
        public MessageType j;

        public a(MessageType messagetype) {
            this.i = messagetype;
            if (messagetype.D()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.j = (MessageType) messagetype.x();
        }

        public static <MessageType> void k(MessageType messagetype, MessageType messagetype2) {
            jds.a().c(messagetype).c(messagetype, messagetype2);
        }

        @Override // com.oplus.aiunit.vision.oas
        public final boolean c() {
            return u1.t(this.j, false);
        }

        @Override // com.oplus.aiunit.vision.fvr
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.i.p(f.e, null, null);
            aVar.j = (MessageType) zzah();
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.fvr
        public final /* synthetic */ fvr g(byte[] bArr, int i, int i2) throws zzjt {
            return p(bArr, 0, i2, r1.c);
        }

        @Override // com.oplus.aiunit.vision.fvr
        public final /* synthetic */ fvr i(byte[] bArr, int i, int i2, r1 r1Var) throws zzjt {
            return p(bArr, 0, i2, r1Var);
        }

        public final BuilderType j(MessageType messagetype) {
            if (this.i.equals(messagetype)) {
                return this;
            }
            if (!this.j.D()) {
                o();
            }
            k(this.j, messagetype);
            return this;
        }

        @Override // com.oplus.aiunit.vision.tas
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public final MessageType zzag() {
            MessageType messagetype = (MessageType) zzah();
            if (messagetype.c()) {
                return messagetype;
            }
            throw new zzmd(messagetype);
        }

        @Override // com.oplus.aiunit.vision.tas
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public MessageType zzah() {
            if (!this.j.D()) {
                return this.j;
            }
            this.j.B();
            return this.j;
        }

        public final void n() {
            if (this.j.D()) {
                return;
            }
            o();
        }

        public void o() {
            MessageType messagetype = (MessageType) this.i.x();
            k(messagetype, this.j);
            this.j = messagetype;
        }

        public final BuilderType p(byte[] bArr, int i, int i2, r1 r1Var) throws zzjt {
            if (!this.j.D()) {
                o();
            }
            try {
                jds.a().c(this.j).d(this.j, bArr, 0, i2, new gwr(r1Var));
                return this;
            } catch (zzjt e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzjt.zzh();
            }
        }
    }

    public static abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType> extends u1<MessageType, BuilderType> implements oas {
        protected o2s<e> zzc = o2s.i();

        public final o2s<e> E() {
            if (this.zzc.r()) {
                this.zzc = (o2s) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    public static class c<T extends u1<T, ?>> extends pvr<T> {
        public c(T t) {
        }
    }

    public static class d<ContainingType extends jas, Type> extends d1s<ContainingType, Type> {
    }

    public static final class e implements x2s<e> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final tbs d(tbs tbsVar, tbs tbsVar2) {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final tas g(tas tasVar, jas jasVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final zzmo zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final zzmy zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.oplus.aiunit.vision.x2s
        public final boolean zze() {
            throw new NoSuchMethodError();
        }
    }

    public enum f {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        public static final int f = 6;
        public static final int g = 7;
        public static final /* synthetic */ int[] h = {1, 2, 3, 4, 5, 6, 7};

        public static int[] a() {
            return (int[]) h.clone();
        }
    }

    public static <E> e5s<E> A() {
        return uds.c();
    }

    private final int l() {
        return jds.a().c(this).zzb(this);
    }

    public static <T extends u1<?, ?>> T m(Class<T> cls) throws ClassNotFoundException {
        T t = (T) zzc.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzc.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((u1) gis.b(cls)).p(f.f, null, null);
        if (t2 == null) {
            throw new IllegalStateException();
        }
        zzc.put(cls, t2);
        return t2;
    }

    public static <E> e5s<E> n(e5s<E> e5sVar) {
        int size = e5sVar.size();
        return e5sVar.zza(size == 0 ? 10 : size << 1);
    }

    public static o5s o(o5s o5sVar) {
        int size = o5sVar.size();
        return o5sVar.zza(size == 0 ? 10 : size << 1);
    }

    public static Object q(jas jasVar, String str, Object[] objArr) {
        return new qds(jasVar, str, objArr);
    }

    public static Object r(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <T extends u1<?, ?>> void s(Class<T> cls, T t) {
        t.C();
        zzc.put(cls, t);
    }

    public static final <T extends u1<T, ?>> boolean t(T t, boolean z) {
        byte bByteValue = ((Byte) t.p(f.a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = jds.a().c(t).b(t);
        if (z) {
            t.p(f.b, zB ? t : null, null);
        }
        return zB;
    }

    public static u4s y() {
        return j4s.b();
    }

    public static o5s z() {
        return r8s.b();
    }

    public final void B() {
        jds.a().c(this).zzc(this);
        C();
    }

    public final void C() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean D() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.oplus.aiunit.vision.jas
    public final int a() {
        return g(null);
    }

    @Override // com.oplus.aiunit.vision.jas
    public final /* synthetic */ tas b() {
        return (a) p(f.e, null, null);
    }

    @Override // com.oplus.aiunit.vision.oas
    public final boolean c() {
        return t(this, true);
    }

    @Override // com.oplus.aiunit.vision.jas
    public final /* synthetic */ tas d() {
        return ((a) p(f.e, null, null)).j(this);
    }

    @Override // com.oplus.aiunit.vision.jas
    public final void e(zzir zzirVar) throws IOException {
        jds.a().c(this).a(this, v0s.I(zzirVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return jds.a().c(this).zzb(this, (u1) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.n1
    public final int g(yds ydsVar) {
        if (!D()) {
            if (i() != Integer.MAX_VALUE) {
                return i();
            }
            int iU = u(ydsVar);
            k(iU);
            return iU;
        }
        int iU2 = u(ydsVar);
        if (iU2 >= 0) {
            return iU2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iU2);
    }

    public int hashCode() {
        if (D()) {
            return l();
        }
        if (this.zza == 0) {
            this.zza = l();
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.n1
    public final int i() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.n1
    public final void k(int i) {
        if (i >= 0) {
            this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    public abstract Object p(int i, Object obj, Object obj2);

    public String toString() {
        return w1.a(this, super.toString());
    }

    public final int u(yds<?> ydsVar) {
        return ydsVar == null ? jds.a().c(this).zza(this) : ydsVar.zza(this);
    }

    public final <MessageType extends u1<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType v() {
        return (BuilderType) p(f.e, null, null);
    }

    public final BuilderType w() {
        return (BuilderType) ((a) p(f.e, null, null)).j(this);
    }

    public final MessageType x() {
        return (MessageType) p(f.d, null, null);
    }

    @Override // com.oplus.aiunit.vision.oas
    public final /* synthetic */ jas zzai() {
        return (u1) p(f.f, null, null);
    }
}
