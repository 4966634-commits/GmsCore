package org.threeten.bp.format;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.e55;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.z75;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;

/* loaded from: classes6.dex */
public final class a {
    public Locale a;
    public z75 b;
    public org.threeten.bp.chrono.b c;
    public ZoneId d;
    public boolean e;
    public boolean f;
    public final ArrayList<b> g;

    public final class b extends nd5 {
        public org.threeten.bp.chrono.b i;
        public ZoneId j;
        public final Map<f5n, Long> k;
        public boolean l;
        public Period m;
        public List<Object[]> n;

        public b a() {
            b bVar = a.this.new b();
            bVar.i = this.i;
            bVar.j = this.j;
            bVar.k.putAll(this.k);
            bVar.l = this.l;
            return bVar;
        }

        public e55 c() {
            e55 e55Var = new e55();
            e55Var.i.putAll(this.k);
            e55Var.j = a.this.h();
            ZoneId zoneId = this.j;
            if (zoneId != null) {
                e55Var.k = zoneId;
            } else {
                e55Var.k = a.this.d;
            }
            e55Var.n = this.l;
            e55Var.o = this.m;
            return e55Var;
        }

        @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
        public int get(f5n f5nVar) {
            if (this.k.containsKey(f5nVar)) {
                return oha.q(this.k.get(f5nVar).longValue());
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
        }

        @Override // com.oplus.aiunit.vision.b5n
        public long getLong(f5n f5nVar) {
            if (this.k.containsKey(f5nVar)) {
                return this.k.get(f5nVar).longValue();
            }
            throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
        }

        @Override // com.oplus.aiunit.vision.b5n
        public boolean isSupported(f5n f5nVar) {
            return this.k.containsKey(f5nVar);
        }

        @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
        public <R> R query(h5n<R> h5nVar) {
            return h5nVar == g5n.a() ? (R) this.i : (h5nVar == g5n.g() || h5nVar == g5n.f()) ? (R) this.j : (R) super.query(h5nVar);
        }

        public String toString() {
            return this.k.toString() + Consistents.CONTACT_DOS + this.i + Consistents.CONTACT_DOS + this.j;
        }

        public b() {
            this.i = null;
            this.j = null;
            this.k = new HashMap();
            this.m = Period.ZERO;
        }
    }

    public a(DateTimeFormatter dateTimeFormatter) {
        this.e = true;
        this.f = true;
        ArrayList<b> arrayList = new ArrayList<>();
        this.g = arrayList;
        this.a = dateTimeFormatter.h();
        this.b = dateTimeFormatter.g();
        this.c = dateTimeFormatter.f();
        this.d = dateTimeFormatter.k();
        arrayList.add(new b());
    }

    public static boolean d(char c, char c2) {
        return c == c2 || Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }

    public void b(DateTimeFormatterBuilder.n nVar, long j, int i, int i2) {
        b bVarF = f();
        if (bVarF.n == null) {
            bVarF.n = new ArrayList(2);
        }
        bVarF.n.add(new Object[]{nVar, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2)});
    }

    public boolean c(char c, char c2) {
        return l() ? c == c2 : d(c, c2);
    }

    public a e() {
        return new a(this);
    }

    public final b f() {
        return this.g.get(r1.size() - 1);
    }

    public void g(boolean z) {
        if (z) {
            this.g.remove(r0.size() - 2);
        } else {
            this.g.remove(r0.size() - 1);
        }
    }

    public org.threeten.bp.chrono.b h() {
        org.threeten.bp.chrono.b bVar = f().i;
        if (bVar != null) {
            return bVar;
        }
        org.threeten.bp.chrono.b bVar2 = this.c;
        return bVar2 == null ? IsoChronology.INSTANCE : bVar2;
    }

    public Locale i() {
        return this.a;
    }

    public Long j(f5n f5nVar) {
        return f().k.get(f5nVar);
    }

    public z75 k() {
        return this.b;
    }

    public boolean l() {
        return this.e;
    }

    public boolean m() {
        return this.f;
    }

    public void n(boolean z) {
        this.e = z;
    }

    public void o(ZoneId zoneId) {
        oha.i(zoneId, "zone");
        f().j = zoneId;
    }

    public void p(org.threeten.bp.chrono.b bVar) {
        oha.i(bVar, "chrono");
        b bVarF = f();
        bVarF.i = bVar;
        if (bVarF.n != null) {
            ArrayList<Object[]> arrayList = new ArrayList(bVarF.n);
            bVarF.n.clear();
            for (Object[] objArr : arrayList) {
                ((DateTimeFormatterBuilder.n) objArr[0]).c(this, ((Long) objArr[1]).longValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
            }
        }
    }

    public int q(f5n f5nVar, long j, int i, int i2) {
        oha.i(f5nVar, DataCollection.FIELD);
        Long lPut = f().k.put(f5nVar, Long.valueOf(j));
        return (lPut == null || lPut.longValue() == j) ? i2 : ~i;
    }

    public void r() {
        f().l = true;
    }

    public void s(boolean z) {
        this.f = z;
    }

    public void t() {
        this.g.add(f().a());
    }

    public String toString() {
        return f().toString();
    }

    public boolean u(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 > charSequence.length() || i2 + i3 > charSequence2.length()) {
            return false;
        }
        if (l()) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (charSequence.charAt(i + i4) != charSequence2.charAt(i2 + i4)) {
                    return false;
                }
            }
            return true;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            char cCharAt = charSequence.charAt(i + i5);
            char cCharAt2 = charSequence2.charAt(i2 + i5);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    public b v() {
        return f();
    }

    public a(a aVar) {
        this.e = true;
        this.f = true;
        ArrayList<b> arrayList = new ArrayList<>();
        this.g = arrayList;
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        arrayList.add(new b());
    }
}
