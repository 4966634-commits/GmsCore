package com.oplus.aiunit.vision;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes4.dex */
public class aia {
    public final String a;

    public class a extends aia {
        public final /* synthetic */ String b;
        public final /* synthetic */ aia c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(aia aiaVar, aia aiaVar2, String str) {
            super(aiaVar2, null);
            this.b = str;
            this.c = aiaVar;
        }

        @Override // com.oplus.aiunit.vision.aia
        public CharSequence i(Object obj) {
            return obj == null ? this.b : this.c.i(obj);
        }

        @Override // com.oplus.aiunit.vision.aia
        public aia j(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    public /* synthetic */ aia(aia aiaVar, a aVar) {
        this(aiaVar);
    }

    public static aia g(char c) {
        return new aia(String.valueOf(c));
    }

    public static aia h(String str) {
        return new aia(str);
    }

    public <A extends Appendable> A a(A a2, Iterator<? extends Object> it) throws IOException {
        jse.s(a2);
        if (it.hasNext()) {
            a2.append(i(it.next()));
            while (it.hasNext()) {
                a2.append(this.a);
                a2.append(i(it.next()));
            }
        }
        return a2;
    }

    public final StringBuilder b(StringBuilder sb, Iterable<? extends Object> iterable) {
        return c(sb, iterable.iterator());
    }

    public final StringBuilder c(StringBuilder sb, Iterator<? extends Object> it) {
        try {
            a(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String d(Iterable<? extends Object> iterable) {
        return e(iterable.iterator());
    }

    public final String e(Iterator<? extends Object> it) {
        return c(new StringBuilder(), it).toString();
    }

    public final String f(Object[] objArr) {
        return d(Arrays.asList(objArr));
    }

    public CharSequence i(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public aia j(String str) {
        jse.s(str);
        return new a(this, this, str);
    }

    public aia(String str) {
        this.a = (String) jse.s(str);
    }

    public aia(aia aiaVar) {
        this.a = aiaVar.a;
    }
}
