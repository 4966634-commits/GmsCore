package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class m2h {
    public final String a;
    public final byte[] b;
    public final int c;
    public v2h[] d;
    public final BarcodeFormat e;
    public Map<ResultMetadataType, Object> f;
    public final long g;

    public m2h(String str, byte[] bArr, v2h[] v2hVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, v2hVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public void a(v2h[] v2hVarArr) {
        v2h[] v2hVarArr2 = this.d;
        if (v2hVarArr2 == null) {
            this.d = v2hVarArr;
            return;
        }
        if (v2hVarArr == null || v2hVarArr.length <= 0) {
            return;
        }
        v2h[] v2hVarArr3 = new v2h[v2hVarArr2.length + v2hVarArr.length];
        System.arraycopy(v2hVarArr2, 0, v2hVarArr3, 0, v2hVarArr2.length);
        System.arraycopy(v2hVarArr, 0, v2hVarArr3, v2hVarArr2.length, v2hVarArr.length);
        this.d = v2hVarArr3;
    }

    public BarcodeFormat b() {
        return this.e;
    }

    public byte[] c() {
        return this.b;
    }

    public Map<ResultMetadataType, Object> d() {
        return this.f;
    }

    public v2h[] e() {
        return this.d;
    }

    public String f() {
        return this.a;
    }

    public void g(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void h(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(ResultMetadataType.class);
        }
        this.f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.a;
    }

    public m2h(String str, byte[] bArr, v2h[] v2hVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, v2hVarArr, barcodeFormat, j);
    }

    public m2h(String str, byte[] bArr, int i, v2h[] v2hVarArr, BarcodeFormat barcodeFormat, long j) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = v2hVarArr;
        this.e = barcodeFormat;
        this.f = null;
        this.g = j;
    }
}
