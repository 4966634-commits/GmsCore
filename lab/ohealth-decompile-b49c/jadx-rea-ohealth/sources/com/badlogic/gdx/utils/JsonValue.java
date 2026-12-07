package com.badlogic.gdx.utils;

import androidx.camera.video.AudioStats;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class JsonValue implements Iterable<JsonValue> {
    public ValueType i;
    public String j;
    public double k;
    public long l;
    public String m;
    public JsonValue n;
    public JsonValue o;
    public JsonValue p;
    public JsonValue q;
    public JsonValue r;
    public int s;

    public enum ValueType {
        object,
        array,
        stringValue,
        doubleValue,
        longValue,
        booleanValue,
        nullValue
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ValueType.values().length];
            a = iArr;
            try {
                iArr[ValueType.stringValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ValueType.doubleValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ValueType.longValue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ValueType.booleanValue.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ValueType.nullValue.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class b implements Iterator<JsonValue>, Iterable<JsonValue> {
        public JsonValue i;
        public JsonValue j;

        public b() {
            this.i = JsonValue.this.n;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JsonValue next() {
            JsonValue jsonValue = this.i;
            this.j = jsonValue;
            if (jsonValue == null) {
                throw new NoSuchElementException();
            }
            this.i = jsonValue.q;
            return jsonValue;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.i != null;
        }

        @Override // java.lang.Iterable
        public Iterator<JsonValue> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.j.L();
        }
    }

    public static class c {
        public JsonWriter$OutputType a;
        public int b;
        public boolean c;
    }

    public JsonValue(ValueType valueType) {
        this.i = valueType;
    }

    public static boolean C(JsonValue jsonValue) {
        for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
            if (!jsonValue2.B()) {
                return false;
            }
        }
        return true;
    }

    public static void u(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append('\t');
        }
    }

    public static boolean y(JsonValue jsonValue) {
        for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
            if (jsonValue2.D() || jsonValue2.v()) {
                return false;
            }
        }
        return true;
    }

    public boolean A() {
        return this.i == ValueType.nullValue;
    }

    public boolean B() {
        ValueType valueType = this.i;
        return valueType == ValueType.doubleValue || valueType == ValueType.longValue;
    }

    public boolean D() {
        return this.i == ValueType.object;
    }

    public boolean E() {
        return this.i == ValueType.stringValue;
    }

    public boolean F() {
        int i = a.a[this.i.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5;
    }

    @Override // java.lang.Iterable
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public b iterator() {
        return new b();
    }

    public String H() {
        return this.m;
    }

    public String I(c cVar) {
        StringBuilder sb = new StringBuilder(512);
        K(this, sb, 0, cVar);
        return sb.toString();
    }

    public String J(JsonWriter$OutputType jsonWriter$OutputType, int i) {
        c cVar = new c();
        cVar.a = jsonWriter$OutputType;
        cVar.b = i;
        return I(cVar);
    }

    public final void K(JsonValue jsonValue, StringBuilder sb, int i, c cVar) {
        JsonWriter$OutputType jsonWriter$OutputType = cVar.a;
        if (jsonValue.D()) {
            if (jsonValue.n == null) {
                sb.append("{}");
                return;
            }
            boolean z = !y(jsonValue);
            int length = sb.length();
            loop0: while (true) {
                sb.append(z ? "{\n" : "{ ");
                for (JsonValue jsonValue2 = jsonValue.n; jsonValue2 != null; jsonValue2 = jsonValue2.q) {
                    if (z) {
                        u(i, sb);
                    }
                    sb.append(jsonWriter$OutputType.quoteName(jsonValue2.m));
                    sb.append(": ");
                    K(jsonValue2, sb, i + 1, cVar);
                    if ((!z || jsonWriter$OutputType != JsonWriter$OutputType.minimal) && jsonValue2.q != null) {
                        sb.append(AbstractJsonLexerKt.COMMA);
                    }
                    sb.append(z ? '\n' : ' ');
                    if (z || sb.length() - length <= cVar.b) {
                    }
                }
                sb.setLength(length);
                z = true;
            }
            if (z) {
                u(i - 1, sb);
            }
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return;
        }
        if (!jsonValue.v()) {
            if (jsonValue.E()) {
                sb.append(jsonWriter$OutputType.quoteValue(jsonValue.l()));
                return;
            }
            if (jsonValue.x()) {
                double dE = jsonValue.e();
                double dI = jsonValue.i();
                if (dE == dI) {
                    dE = dI;
                }
                sb.append(dE);
                return;
            }
            if (jsonValue.z()) {
                sb.append(jsonValue.i());
                return;
            }
            if (jsonValue.w()) {
                sb.append(jsonValue.b());
                return;
            } else {
                if (jsonValue.A()) {
                    sb.append(AbstractJsonLexerKt.NULL);
                    return;
                }
                throw new SerializationException("Unknown object type: " + jsonValue);
            }
        }
        if (jsonValue.n == null) {
            sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        boolean z2 = !y(jsonValue);
        boolean z3 = cVar.c || !C(jsonValue);
        int length2 = sb.length();
        loop2: while (true) {
            sb.append(z2 ? "[\n" : "[ ");
            for (JsonValue jsonValue3 = jsonValue.n; jsonValue3 != null; jsonValue3 = jsonValue3.q) {
                if (z2) {
                    u(i, sb);
                }
                K(jsonValue3, sb, i + 1, cVar);
                if ((!z2 || jsonWriter$OutputType != JsonWriter$OutputType.minimal) && jsonValue3.q != null) {
                    sb.append(AbstractJsonLexerKt.COMMA);
                }
                sb.append(z2 ? '\n' : ' ');
                if (!z3 || z2 || sb.length() - length2 <= cVar.b) {
                }
            }
            sb.setLength(length2);
            z2 = true;
        }
        if (z2) {
            u(i - 1, sb);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
    }

    public void L() {
        JsonValue jsonValue = this.p;
        if (jsonValue == null) {
            throw new IllegalStateException();
        }
        if (jsonValue.o == this) {
            jsonValue.o = this.r;
        }
        JsonValue jsonValue2 = this.r;
        if (jsonValue2 == null) {
            JsonValue jsonValue3 = this.q;
            jsonValue.n = jsonValue3;
            if (jsonValue3 != null) {
                jsonValue3.r = null;
            }
        } else {
            jsonValue2.q = this.q;
            JsonValue jsonValue4 = this.q;
            if (jsonValue4 != null) {
                jsonValue4.r = jsonValue2;
            }
        }
        jsonValue.s--;
    }

    public JsonValue M(String str) {
        JsonValue jsonValueN = n(str);
        if (jsonValueN != null) {
            return jsonValueN;
        }
        throw new IllegalArgumentException("Child not found with name: " + str);
    }

    public void N(double d, String str) {
        this.k = d;
        this.l = (long) d;
        this.j = str;
        this.i = ValueType.doubleValue;
    }

    public void O(long j, String str) {
        this.l = j;
        this.k = j;
        this.j = str;
        this.i = ValueType.longValue;
    }

    public void P(String str) {
        this.j = str;
        this.i = str == null ? ValueType.nullValue : ValueType.stringValue;
    }

    public void Q(boolean z) {
        this.l = z ? 1L : 0L;
        this.i = ValueType.booleanValue;
    }

    public void R(String str) {
        this.m = str;
    }

    public String S() {
        JsonValue jsonValue = this.p;
        String str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        if (jsonValue == null) {
            ValueType valueType = this.i;
            return valueType == ValueType.array ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : valueType == ValueType.object ? "{}" : "";
        }
        if (jsonValue.i == ValueType.array) {
            JsonValue jsonValue2 = jsonValue.n;
            int i = 0;
            while (true) {
                if (jsonValue2 == null) {
                    break;
                }
                if (jsonValue2 == this) {
                    str = "[" + i + "]";
                    break;
                }
                jsonValue2 = jsonValue2.q;
                i++;
            }
        } else if (this.m.indexOf(46) != -1) {
            str = ".\"" + this.m.replace("\"", "\\\"") + "\"";
        } else {
            str = '.' + this.m;
        }
        return this.p.S() + str;
    }

    public void a(JsonValue jsonValue) {
        if (this.i == ValueType.object && jsonValue.m == null) {
            throw new IllegalStateException("An object child requires a name: " + jsonValue);
        }
        jsonValue.p = this;
        jsonValue.q = null;
        if (this.n == null) {
            jsonValue.r = null;
            this.n = jsonValue;
        } else {
            JsonValue jsonValue2 = this.o;
            jsonValue2.q = jsonValue;
            jsonValue.r = jsonValue2;
        }
        this.o = jsonValue;
        this.s++;
    }

    public boolean b() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return this.j.equalsIgnoreCase("true");
        }
        if (i == 2) {
            return this.k != AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (i == 3) {
            return this.l != 0;
        }
        if (i == 4) {
            return this.l != 0;
        }
        throw new IllegalStateException("Value cannot be converted to boolean: " + this.i);
    }

    public byte c() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Byte.parseByte(this.j);
        }
        if (i == 2) {
            return (byte) this.k;
        }
        if (i == 3) {
            return (byte) this.l;
        }
        if (i == 4) {
            return this.l != 0 ? (byte) 1 : (byte) 0;
        }
        throw new IllegalStateException("Value cannot be converted to byte: " + this.i);
    }

    public char d() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            if (this.j.length() == 0) {
                return (char) 0;
            }
            return this.j.charAt(0);
        }
        if (i == 2) {
            return (char) this.k;
        }
        if (i == 3) {
            return (char) this.l;
        }
        if (i == 4) {
            return this.l != 0 ? (char) 1 : (char) 0;
        }
        throw new IllegalStateException("Value cannot be converted to char: " + this.i);
    }

    public double e() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Double.parseDouble(this.j);
        }
        if (i == 2) {
            return this.k;
        }
        if (i == 3) {
            return this.l;
        }
        if (i == 4) {
            if (this.l != 0) {
                return 1.0d;
            }
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        throw new IllegalStateException("Value cannot be converted to double: " + this.i);
    }

    public float f() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Float.parseFloat(this.j);
        }
        if (i == 2) {
            return (float) this.k;
        }
        if (i == 3) {
            return this.l;
        }
        if (i == 4) {
            return this.l != 0 ? 1.0f : 0.0f;
        }
        throw new IllegalStateException("Value cannot be converted to float: " + this.i);
    }

    public float[] g() throws NumberFormatException {
        float f;
        if (this.i != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.i);
        }
        float[] fArr = new float[this.s];
        JsonValue jsonValue = this.n;
        int i = 0;
        while (jsonValue != null) {
            int i2 = a.a[jsonValue.i.ordinal()];
            if (i2 == 1) {
                f = Float.parseFloat(jsonValue.j);
            } else if (i2 == 2) {
                f = (float) jsonValue.k;
            } else if (i2 == 3) {
                f = jsonValue.l;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("Value cannot be converted to float: " + jsonValue.i);
                }
                f = jsonValue.l != 0 ? 1.0f : 0.0f;
            }
            fArr[i] = f;
            jsonValue = jsonValue.q;
            i++;
        }
        return fArr;
    }

    public float getFloat(int i) {
        JsonValue jsonValueM = m(i);
        if (jsonValueM != null) {
            return jsonValueM.f();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.m);
    }

    public int h() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Integer.parseInt(this.j);
        }
        if (i == 2) {
            return (int) this.k;
        }
        if (i == 3) {
            return (int) this.l;
        }
        if (i == 4) {
            return this.l != 0 ? 1 : 0;
        }
        throw new IllegalStateException("Value cannot be converted to int: " + this.i);
    }

    public long i() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Long.parseLong(this.j);
        }
        if (i == 2) {
            return (long) this.k;
        }
        if (i == 3) {
            return this.l;
        }
        if (i == 4) {
            return this.l != 0 ? 1L : 0L;
        }
        throw new IllegalStateException("Value cannot be converted to long: " + this.i);
    }

    public short j() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return Short.parseShort(this.j);
        }
        if (i == 2) {
            return (short) this.k;
        }
        if (i == 3) {
            return (short) this.l;
        }
        if (i == 4) {
            return this.l != 0 ? (short) 1 : (short) 0;
        }
        throw new IllegalStateException("Value cannot be converted to short: " + this.i);
    }

    public short[] k() throws NumberFormatException {
        short s;
        int i;
        if (this.i != ValueType.array) {
            throw new IllegalStateException("Value is not an array: " + this.i);
        }
        short[] sArr = new short[this.s];
        JsonValue jsonValue = this.n;
        int i2 = 0;
        while (jsonValue != null) {
            int i3 = a.a[jsonValue.i.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    i = (int) jsonValue.k;
                } else if (i3 == 3) {
                    i = (int) jsonValue.l;
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("Value cannot be converted to short: " + jsonValue.i);
                    }
                    s = jsonValue.l != 0 ? (short) 1 : (short) 0;
                }
                s = (short) i;
            } else {
                s = Short.parseShort(jsonValue.j);
            }
            sArr[i2] = s;
            jsonValue = jsonValue.q;
            i2++;
        }
        return sArr;
    }

    public String l() {
        int i = a.a[this.i.ordinal()];
        if (i == 1) {
            return this.j;
        }
        if (i == 2) {
            String str = this.j;
            return str != null ? str : Double.toString(this.k);
        }
        if (i == 3) {
            String str2 = this.j;
            return str2 != null ? str2 : Long.toString(this.l);
        }
        if (i == 4) {
            return this.l != 0 ? "true" : "false";
        }
        if (i == 5) {
            return null;
        }
        throw new IllegalStateException("Value cannot be converted to string: " + this.i);
    }

    public JsonValue m(int i) {
        if (i == this.s - 1) {
            return this.o;
        }
        JsonValue jsonValue = this.n;
        while (jsonValue != null && i > 0) {
            i--;
            jsonValue = jsonValue.q;
        }
        return jsonValue;
    }

    public JsonValue n(String str) {
        JsonValue jsonValue = this.n;
        while (jsonValue != null) {
            String str2 = jsonValue.m;
            if (str2 != null && str2.equals(str)) {
                break;
            }
            jsonValue = jsonValue.q;
        }
        return jsonValue;
    }

    public JsonValue o(String str) {
        JsonValue jsonValueN = n(str);
        if (jsonValueN == null) {
            return null;
        }
        return jsonValueN.n;
    }

    public float p(String str, float f) {
        JsonValue jsonValueN = n(str);
        return (jsonValueN == null || !jsonValueN.F() || jsonValueN.A()) ? f : jsonValueN.f();
    }

    public short q(int i) {
        JsonValue jsonValueM = m(i);
        if (jsonValueM != null) {
            return jsonValueM.j();
        }
        throw new IllegalArgumentException("Indexed value not found: " + this.m);
    }

    public String r(String str) {
        JsonValue jsonValueN = n(str);
        if (jsonValueN != null) {
            return jsonValueN.l();
        }
        throw new IllegalArgumentException("Named value not found: " + str);
    }

    public String s(String str, String str2) {
        JsonValue jsonValueN = n(str);
        return (jsonValueN == null || !jsonValueN.F() || jsonValueN.A()) ? str2 : jsonValueN.l();
    }

    public boolean t(String str) {
        return n(str) != null;
    }

    public String toString() {
        String str;
        if (F()) {
            if (this.m == null) {
                return l();
            }
            return this.m + ": " + l();
        }
        StringBuilder sb = new StringBuilder();
        if (this.m == null) {
            str = "";
        } else {
            str = this.m + ": ";
        }
        sb.append(str);
        sb.append(J(JsonWriter$OutputType.minimal, 0));
        return sb.toString();
    }

    public boolean v() {
        return this.i == ValueType.array;
    }

    public boolean w() {
        return this.i == ValueType.booleanValue;
    }

    public boolean x() {
        return this.i == ValueType.doubleValue;
    }

    public boolean z() {
        return this.i == ValueType.longValue;
    }

    public JsonValue(String str) {
        P(str);
    }

    public JsonValue(double d) {
        N(d, null);
    }

    public JsonValue(long j) {
        O(j, null);
    }

    public JsonValue(double d, String str) {
        N(d, str);
    }

    public JsonValue(long j, String str) {
        O(j, str);
    }

    public JsonValue(boolean z) {
        Q(z);
    }
}
