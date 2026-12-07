package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.l0h;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.t0h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class e<DataType, ResourceType, Transcode> {
    public final Class<DataType> a;
    public final List<? extends l0h<DataType, ResourceType>> b;
    public final t0h<ResourceType, Transcode> c;
    public final Pools.Pool<List<Throwable>> d;
    public final String e;

    public interface a<ResourceType> {
        @NonNull
        d0h<ResourceType> a(@NonNull d0h<ResourceType> d0hVar);
    }

    public e(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends l0h<DataType, ResourceType>> list, t0h<ResourceType, Transcode> t0hVar, Pools.Pool<List<Throwable>> pool) {
        this.a = cls;
        this.b = list;
        this.c = t0hVar;
        this.d = pool;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public d0h<Transcode> a(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull npd npdVar, a<ResourceType> aVar2) throws GlideException {
        return this.c.a(aVar2.a(b(aVar, i, i2, npdVar)), npdVar);
    }

    @NonNull
    public final d0h<ResourceType> b(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull npd npdVar) throws GlideException {
        List<Throwable> list = (List) pse.d(this.d.acquire());
        try {
            return c(aVar, i, i2, npdVar, list);
        } finally {
            this.d.release(list);
        }
    }

    @NonNull
    public final d0h<ResourceType> c(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull npd npdVar, List<Throwable> list) throws GlideException {
        int size = this.b.size();
        d0h<ResourceType> d0hVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            l0h<DataType, ResourceType> l0hVar = this.b.get(i3);
            try {
                if (l0hVar.b(aVar.a(), npdVar)) {
                    d0hVarA = l0hVar.a(aVar.a(), i, i2, npdVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + l0hVar, e);
                }
                list.add(e);
            }
            if (d0hVarA != null) {
                break;
            }
        }
        if (d0hVarA != null) {
            return d0hVarA;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
