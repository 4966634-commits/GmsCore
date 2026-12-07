package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.e;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.pse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class i<Data, ResourceType, Transcode> {
    public final Class<Data> a;
    public final Pools.Pool<List<Throwable>> b;
    public final List<? extends e<Data, ResourceType, Transcode>> c;
    public final String d;

    public i(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<e<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.a = cls;
        this.b = pool;
        this.c = (List) pse.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public d0h<Transcode> a(com.bumptech.glide.load.data.a<Data> aVar, @NonNull npd npdVar, int i, int i2, e.a<ResourceType> aVar2) throws GlideException {
        List<Throwable> list = (List) pse.d(this.b.acquire());
        try {
            return b(aVar, npdVar, i, i2, aVar2, list);
        } finally {
            this.b.release(list);
        }
    }

    public final d0h<Transcode> b(com.bumptech.glide.load.data.a<Data> aVar, @NonNull npd npdVar, int i, int i2, e.a<ResourceType> aVar2, List<Throwable> list) throws GlideException {
        int size = this.c.size();
        d0h<Transcode> d0hVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                d0hVarA = this.c.get(i3).a(aVar, i, i2, npdVar, aVar2);
            } catch (GlideException e) {
                list.add(e);
            }
            if (d0hVarA != null) {
                break;
            }
        }
        if (d0hVarA != null) {
            return d0hVarA;
        }
        throw new GlideException(this.d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
