package com.oplus.aiunit.vision;

import com.google.common.base.AbstractIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class dvj {
    public final l43 a;
    public final boolean b;
    public final c c;
    public final int d;

    public class a implements c {
        public final /* synthetic */ l43 a;

        /* renamed from: com.oplus.aiunit.vision.dvj$a$a, reason: collision with other inner class name */
        public class C0520a extends b {
            public C0520a(dvj dvjVar, CharSequence charSequence) {
                super(dvjVar, charSequence);
            }

            @Override // com.oplus.aiunit.vision.dvj.b
            public int e(int i) {
                return i + 1;
            }

            @Override // com.oplus.aiunit.vision.dvj.b
            public int f(int i) {
                return a.this.a.e(this.k, i);
            }
        }

        public a(l43 l43Var) {
            this.a = l43Var;
        }

        @Override // com.oplus.aiunit.vision.dvj.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(dvj dvjVar, CharSequence charSequence) {
            return new C0520a(dvjVar, charSequence);
        }
    }

    public static abstract class b extends AbstractIterator<String> {
        public final CharSequence k;
        public final l43 l;
        public final boolean m;
        public int n = 0;
        public int o;

        public b(dvj dvjVar, CharSequence charSequence) {
            this.l = dvjVar.a;
            this.m = dvjVar.b;
            this.o = dvjVar.d;
            this.k = charSequence;
        }

        @Override // com.google.common.base.AbstractIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iF;
            int i = this.n;
            while (true) {
                int i2 = this.n;
                if (i2 == -1) {
                    return b();
                }
                iF = f(i2);
                if (iF == -1) {
                    iF = this.k.length();
                    this.n = -1;
                } else {
                    this.n = e(iF);
                }
                int i3 = this.n;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.n = i4;
                    if (i4 > this.k.length()) {
                        this.n = -1;
                    }
                } else {
                    while (i < iF && this.l.g(this.k.charAt(i))) {
                        i++;
                    }
                    while (iF > i && this.l.g(this.k.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.m || i != iF) {
                        break;
                    }
                    i = this.n;
                }
            }
            int i5 = this.o;
            if (i5 == 1) {
                iF = this.k.length();
                this.n = -1;
                while (iF > i && this.l.g(this.k.charAt(iF - 1))) {
                    iF--;
                }
            } else {
                this.o = i5 - 1;
            }
            return this.k.subSequence(i, iF).toString();
        }

        public abstract int e(int i);

        public abstract int f(int i);
    }

    public interface c {
        Iterator<String> a(dvj dvjVar, CharSequence charSequence);
    }

    public dvj(c cVar) {
        this(cVar, false, l43.i(), Integer.MAX_VALUE);
    }

    public static dvj d(char c2) {
        return e(l43.f(c2));
    }

    public static dvj e(l43 l43Var) {
        jse.s(l43Var);
        return new dvj(new a(l43Var));
    }

    public List<String> f(CharSequence charSequence) {
        jse.s(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Iterator<String> g(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public dvj h() {
        return i(l43.k());
    }

    public dvj i(l43 l43Var) {
        jse.s(l43Var);
        return new dvj(this.c, this.b, l43Var, this.d);
    }

    public dvj(c cVar, boolean z, l43 l43Var, int i) {
        this.c = cVar;
        this.b = z;
        this.a = l43Var;
        this.d = i;
    }
}
