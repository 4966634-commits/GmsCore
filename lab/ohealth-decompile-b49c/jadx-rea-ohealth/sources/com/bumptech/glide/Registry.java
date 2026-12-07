package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.i;
import com.oplus.aiunit.vision.be7;
import com.oplus.aiunit.vision.cdc;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.g1a;
import com.oplus.aiunit.vision.gx6;
import com.oplus.aiunit.vision.l0h;
import com.oplus.aiunit.vision.m0h;
import com.oplus.aiunit.vision.mw6;
import com.oplus.aiunit.vision.o0h;
import com.oplus.aiunit.vision.p0h;
import com.oplus.aiunit.vision.rcc;
import com.oplus.aiunit.vision.scc;
import com.oplus.aiunit.vision.t0h;
import com.oplus.aiunit.vision.tcc;
import com.oplus.aiunit.vision.txa;
import com.oplus.aiunit.vision.xsn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class Registry {
    public final tcc a;
    public final gx6 b;
    public final m0h c;
    public final p0h d;
    public final com.bumptech.glide.load.data.b e;
    public final xsn f;
    public final g1a g;
    public final cdc h = new cdc();
    public final txa i = new txa();
    public final Pools.Pool<List<Throwable>> j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<rcc<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        Pools.Pool<List<Throwable>> poolE = be7.e();
        this.j = poolE;
        this.a = new tcc(poolE);
        this.b = new gx6();
        this.c = new m0h();
        this.d = new p0h();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new xsn();
        this.g = new g1a();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    public <Data> Registry a(@NonNull Class<Data> cls, @NonNull mw6<Data> mw6Var) {
        this.b.a(cls, mw6Var);
        return this;
    }

    @NonNull
    public <TResource> Registry b(@NonNull Class<TResource> cls, @NonNull o0h<TResource> o0hVar) {
        this.d.a(cls, o0hVar);
        return this;
    }

    @NonNull
    public <Model, Data> Registry c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull scc<Model, Data> sccVar) {
        this.a.a(cls, cls2, sccVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry d(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull l0h<Data, TResource> l0hVar) {
        e("legacy_append", cls, cls2, l0hVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull l0h<Data, TResource> l0hVar) {
        this.c.a(str, l0hVar, cls, cls2);
        return this;
    }

    @NonNull
    public final <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.e<Data, TResource, Transcode>> f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.e(cls, cls4, cls5, this.c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    @Nullable
    public <Data, TResource, Transcode> i<Data, TResource, Transcode> h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        i<Data, TResource, Transcode> iVarA = this.i.a(cls, cls2, cls3);
        i<Data, TResource, Transcode> iVar = null;
        if (this.i.c(iVarA)) {
            return null;
        }
        if (iVarA != null) {
            return iVarA;
        }
        List<com.bumptech.glide.load.engine.e<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            iVar = new i<>(cls4, cls5, cls6, listF, this.j);
        }
        this.i.d(cls4, cls5, cls6, iVar);
        return iVar;
    }

    @NonNull
    public <Model> List<rcc<Model, ?>> i(@NonNull Model model) {
        return this.a.d(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.c.d(it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    @NonNull
    public <X> o0h<X> k(@NonNull d0h<X> d0hVar) throws NoResultEncoderAvailableException {
        o0h<X> o0hVarB = this.d.b(d0hVar.a());
        if (o0hVarB != null) {
            return o0hVarB;
        }
        throw new NoResultEncoderAvailableException(d0hVar.a());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.a<X> l(@NonNull X x) {
        return this.e.a(x);
    }

    @NonNull
    public <X> mw6<X> m(@NonNull X x) throws NoSourceEncoderAvailableException {
        mw6<X> mw6VarB = this.b.b(x.getClass());
        if (mw6VarB != null) {
            return mw6VarB;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    public boolean n(@NonNull d0h<?> d0hVar) {
        return this.d.b(d0hVar.a()) != null;
    }

    @NonNull
    public Registry o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    @NonNull
    public Registry p(@NonNull a.InterfaceC0155a<?> interfaceC0155a) {
        this.e.b(interfaceC0155a);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry q(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull t0h<TResource, Transcode> t0hVar) {
        this.f.c(cls, cls2, t0hVar);
        return this;
    }

    @NonNull
    public final Registry r(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.c.e(arrayList);
        return this;
    }
}
