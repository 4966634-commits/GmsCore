package com.google.common.cache;

import com.google.common.util.concurrent.f;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kwa;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public abstract class CacheLoader<K, V> {

    public static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final f98<K, V> computingFunction;

        public FunctionToCacheLoader(f98<K, V> f98Var) {
            this.computingFunction = (f98) jse.s(f98Var);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k) {
            return (V) this.computingFunction.apply(jse.s(k));
        }
    }

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    public static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final hxl<V> computingSupplier;

        public SupplierToCacheLoader(hxl<V> hxlVar) {
            this.computingSupplier = (hxl) jse.s(hxlVar);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(Object obj) {
            jse.s(obj);
            return this.computingSupplier.get();
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
    }

    public class a extends CacheLoader<K, V> {
        public final /* synthetic */ Executor j;

        public a(Executor executor) {
            this.j = executor;
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k) throws Exception {
            return (V) CacheLoader.this.load(k);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
            return CacheLoader.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.CacheLoader
        public dwa<V> reload(final K k, final V v) {
            final CacheLoader cacheLoader = CacheLoader.this;
            kwa kwaVarA = kwa.a(new Callable() { // from class: com.oplus.aiunit.vision.ok2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return cacheLoader.reload(k, v).get();
                }
            });
            this.j.execute(kwaVarA);
            return kwaVarA;
        }
    }

    public static <K, V> CacheLoader<K, V> asyncReloading(CacheLoader<K, V> cacheLoader, Executor executor) {
        jse.s(cacheLoader);
        jse.s(executor);
        return cacheLoader.new a(executor);
    }

    public static <K, V> CacheLoader<K, V> from(f98<K, V> f98Var) {
        return new FunctionToCacheLoader(f98Var);
    }

    public abstract V load(K k) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> iterable) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    public dwa<V> reload(K k, V v) throws Exception {
        jse.s(k);
        jse.s(v);
        return f.d(load(k));
    }

    public static <V> CacheLoader<Object, V> from(hxl<V> hxlVar) {
        return new SupplierToCacheLoader(hxlVar);
    }
}
