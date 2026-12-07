package org.threeten.bp.zone;

import com.oplus.aiunit.vision.a2q;
import com.oplus.aiunit.vision.oha;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StreamCorruptedException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes6.dex */
public final class a extends a2q {
    public List<String> c;
    public final ConcurrentNavigableMap<String, C0649a> d = new ConcurrentSkipListMap();
    public Set<String> e = new CopyOnWriteArraySet();

    /* renamed from: org.threeten.bp.zone.a$a, reason: collision with other inner class name */
    public static class C0649a {
        public final String a;
        public final String[] b;
        public final short[] c;
        public final AtomicReferenceArray<Object> d;

        public C0649a(String str, String[] strArr, short[] sArr, AtomicReferenceArray<Object> atomicReferenceArray) {
            this.d = atomicReferenceArray;
            this.a = str;
            this.b = strArr;
            this.c = sArr;
        }

        public ZoneRules b(short s) throws Exception {
            Object obj = this.d.get(s);
            if (obj instanceof byte[]) {
                obj = Ser.read(new DataInputStream(new ByteArrayInputStream((byte[]) obj)));
                this.d.set(s, obj);
            }
            return (ZoneRules) obj;
        }

        public ZoneRules c(String str) {
            int iBinarySearch = Arrays.binarySearch(this.b, str);
            if (iBinarySearch < 0) {
                return null;
            }
            try {
                return b(this.c[iBinarySearch]);
            } catch (Exception e) {
                throw new ZoneRulesException("Invalid binary time-zone data: TZDB:" + str + ", version: " + this.a, e);
            }
        }

        public String toString() {
            return this.a;
        }
    }

    public a(InputStream inputStream) {
        try {
            h(inputStream);
        } catch (Exception e) {
            throw new ZoneRulesException("Unable to load TZDB time-zone rules", e);
        }
    }

    @Override // com.oplus.aiunit.vision.a2q
    public ZoneRules d(String str, boolean z) {
        oha.i(str, "zoneId");
        ZoneRules zoneRulesC = this.d.lastEntry().getValue().c(str);
        if (zoneRulesC != null) {
            return zoneRulesC;
        }
        throw new ZoneRulesException("Unknown time-zone ID: " + str);
    }

    @Override // com.oplus.aiunit.vision.a2q
    public Set<String> e() {
        return new HashSet(this.c);
    }

    public final boolean h(InputStream inputStream) throws IOException {
        boolean z = false;
        for (C0649a c0649a : i(inputStream)) {
            C0649a c0649aPutIfAbsent = this.d.putIfAbsent(c0649a.a, c0649a);
            if (c0649aPutIfAbsent != null && !c0649aPutIfAbsent.a.equals(c0649a.a)) {
                throw new ZoneRulesException("Data already loaded for TZDB time-zone rules version: " + c0649a.a);
            }
            z = true;
        }
        return z;
    }

    public final Iterable<C0649a> i(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        if (dataInputStream.readByte() != 1) {
            throw new StreamCorruptedException("File format not recognised");
        }
        if (!"TZDB".equals(dataInputStream.readUTF())) {
            throw new StreamCorruptedException("File format not recognised");
        }
        int i = dataInputStream.readShort();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = dataInputStream.readUTF();
        }
        int i3 = dataInputStream.readShort();
        String[] strArr2 = new String[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            strArr2[i4] = dataInputStream.readUTF();
        }
        this.c = Arrays.asList(strArr2);
        int i5 = dataInputStream.readShort();
        Object[] objArr = new Object[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            byte[] bArr = new byte[dataInputStream.readShort()];
            dataInputStream.readFully(bArr);
            objArr[i6] = bArr;
        }
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(objArr);
        HashSet hashSet = new HashSet(i);
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = dataInputStream.readShort();
            String[] strArr3 = new String[i8];
            short[] sArr = new short[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                strArr3[i9] = strArr2[dataInputStream.readShort()];
                sArr[i9] = dataInputStream.readShort();
            }
            hashSet.add(new C0649a(strArr[i7], strArr3, sArr, atomicReferenceArray));
        }
        return hashSet;
    }

    public String toString() {
        return "TZDB";
    }
}
