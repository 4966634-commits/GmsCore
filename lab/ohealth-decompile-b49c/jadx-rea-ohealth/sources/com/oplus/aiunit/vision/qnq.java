package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes3.dex */
public final class qnq {
    public final Map a;
    public final Map b;
    public final dcd c;

    public qnq(Map map, Map map2, dcd dcdVar) {
        this.a = map;
        this.b = map2;
        this.c = dcdVar;
    }

    @NonNull
    public final byte[] a(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new anq(byteArrayOutputStream, this.a, this.b, this.c).k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
