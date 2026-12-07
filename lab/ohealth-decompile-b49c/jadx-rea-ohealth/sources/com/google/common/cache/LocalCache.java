package com.google.common.cache;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.common.base.Equivalence;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LocalCache;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.oplus.aiunit.vision.a0o;
import com.oplus.aiunit.vision.chp;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.gk2;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.jwg;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.o8;
import com.oplus.aiunit.vision.ocn;
import com.oplus.aiunit.vision.pk2;
import com.oplus.aiunit.vision.q7;
import com.oplus.aiunit.vision.r48;
import com.oplus.aiunit.vision.r7;
import com.oplus.aiunit.vision.vxa;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public static final Logger E = Logger.getLogger(LocalCache.class.getName());
    public static final s<Object, Object> F = new a();
    public static final Queue<?> G = new b();
    public final CacheLoader<? super K, V> A;
    public Set<K> B;
    public Collection<V> C;
    public Set<Map.Entry<K, V>> D;
    public final int i;
    public final int j;
    public final Segment<K, V>[] k;
    public final int l;
    public final Equivalence<Object> m;
    public final Equivalence<Object> n;
    public final Strength o;
    public final Strength p;
    public final long q;
    public final chp<K, V> r;
    public final long s;
    public final long t;
    public final long u;
    public final Queue<RemovalNotification<K, V>> v;
    public final jwg<K, V> w;
    public final ocn x;
    public final EntryFactory y;
    public final r7 z;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x005a: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v1 com.google.common.cache.LocalCache$EntryFactory)
  (r3v1 com.google.common.cache.LocalCache$EntryFactory)
  (r5v1 com.google.common.cache.LocalCache$EntryFactory)
  (r7v1 com.google.common.cache.LocalCache$EntryFactory)
  (r9v1 com.google.common.cache.LocalCache$EntryFactory)
  (r11v1 com.google.common.cache.LocalCache$EntryFactory)
  (r13v1 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new o(k, i, bVar);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new m(k, i, bVar);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new q(k, i, bVar);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new n(k, i, bVar);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new w(segment.keyReferenceQueue, k, i, bVar);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new u(segment.keyReferenceQueue, k, i, bVar);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new y(segment.keyReferenceQueue, k, i, bVar);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new v(segment.keyReferenceQueue, k, i, bVar);
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new o(k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new m(k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new q(k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new n(k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new w(segment.keyReferenceQueue, k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new u(segment.keyReferenceQueue, k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new y(segment.keyReferenceQueue, k, i, bVar);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
                com.google.common.cache.b<K, V> bVarCopyEntry = super.copyEntry(segment, bVar, bVar2, k);
                copyAccessEntry(bVar, bVarCopyEntry);
                copyWriteEntry(bVar, bVarCopyEntry);
                return bVarCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar) {
                return new v(segment.keyReferenceQueue, k, i, bVar);
            }
        }};

        static {
        }

        private EntryFactory() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static EntryFactory getFactory(Strength strength, boolean z, boolean z2) {
            return factories[(strength == Strength.WEAK ? (char) 4 : (char) 0) | (z ? 1 : 0) | (z2 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        public <K, V> void copyAccessEntry(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
            bVar2.setAccessTime(bVar.getAccessTime());
            LocalCache.b(bVar.getPreviousInAccessQueue(), bVar2);
            LocalCache.b(bVar2, bVar.getNextInAccessQueue());
            LocalCache.w(bVar);
        }

        public <K, V> com.google.common.cache.b<K, V> copyEntry(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k) {
            return newEntry(segment, k, bVar.getHash(), bVar2);
        }

        public <K, V> void copyWriteEntry(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
            bVar2.setWriteTime(bVar.getWriteTime());
            LocalCache.c(bVar.getPreviousInWriteQueue(), bVar2);
            LocalCache.c(bVar2, bVar.getNextInWriteQueue());
            LocalCache.x(bVar);
        }

        public abstract <K, V> com.google.common.cache.b<K, V> newEntry(Segment<K, V> segment, K k, int i, com.google.common.cache.b<K, V> bVar);

        public /* synthetic */ EntryFactory(a aVar) {
            this(str, i);
        }
    }

    public static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements vxa<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        transient vxa<K, V> autoDelegate;

        public LoadingSerializationProxy(LocalCache<K, V> localCache) {
            super(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = (vxa<K, V>) recreateCacheBuilder().b(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // com.oplus.aiunit.vision.vxa, com.oplus.aiunit.vision.f98
        public V apply(K k) {
            return this.autoDelegate.apply(k);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public V get(K k) throws ExecutionException {
            return this.autoDelegate.get(k);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.autoDelegate.getAll(iterable);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public V getUnchecked(K k) {
            return this.autoDelegate.getUnchecked(k);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public void refresh(K k) {
            this.autoDelegate.refresh(k);
        }
    }

    public static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements vxa<K, V> {
        private static final long serialVersionUID = 1;

        public LocalLoadingCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
            super(new LocalCache(cacheBuilder, (CacheLoader) jse.s(cacheLoader)), null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use LoadingSerializationProxy");
        }

        @Override // com.oplus.aiunit.vision.vxa, com.oplus.aiunit.vision.f98
        public final V apply(K k) {
            return getUnchecked(k);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public V get(K k) throws ExecutionException {
            return this.localCache.o(k);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.localCache.k(iterable);
        }

        @Override // com.oplus.aiunit.vision.vxa
        public V getUnchecked(K k) {
            try {
                return get(k);
            } catch (ExecutionException e) {
                throw new UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.oplus.aiunit.vision.vxa
        public void refresh(K k) {
            this.localCache.E(k);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        public Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    public static class LocalManualCache<K, V> implements gk2<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache<K, V> localCache;

        public class a extends CacheLoader<Object, V> {
            public final /* synthetic */ Callable i;
            public final /* synthetic */ LocalManualCache j;

            public a(LocalManualCache localManualCache, Callable callable) {
                this.i = callable;
                this.j = localManualCache;
            }

            @Override // com.google.common.cache.CacheLoader
            public V load(Object obj) throws Exception {
                return (V) this.i.call();
            }
        }

        public /* synthetic */ LocalManualCache(LocalCache localCache, a aVar) {
            this(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use ManualSerializationProxy");
        }

        @Override // com.oplus.aiunit.vision.gk2
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void cleanUp() {
            this.localCache.a();
        }

        @Override // com.oplus.aiunit.vision.gk2
        public V get(K k, Callable<? extends V> callable) throws ExecutionException {
            jse.s(callable);
            return this.localCache.j(k, new a(this, callable));
        }

        @Override // com.oplus.aiunit.vision.gk2
        public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
            return this.localCache.l(iterable);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public V getIfPresent(Object obj) {
            return this.localCache.m(obj);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void invalidate(Object obj) {
            jse.s(obj);
            this.localCache.remove(obj);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void invalidateAll(Iterable<?> iterable) {
            this.localCache.q(iterable);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void put(K k, V v) {
            this.localCache.put(k, v);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        @Override // com.oplus.aiunit.vision.gk2
        public long size() {
            return this.localCache.t();
        }

        @Override // com.oplus.aiunit.vision.gk2
        public pk2 stats() {
            q7 q7Var = new q7();
            q7Var.g(this.localCache.z);
            for (Segment<K, V> segment : this.localCache.k) {
                q7Var.g(segment.statsCounter);
            }
            return q7Var.f();
        }

        public Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        public LocalManualCache(CacheBuilder<? super K, ? super V> cacheBuilder) {
            this(new LocalCache(cacheBuilder, null));
        }

        @Override // com.oplus.aiunit.vision.gk2
        public void invalidateAll() throws Throwable {
            this.localCache.clear();
        }

        private LocalManualCache(LocalCache<K, V> localCache) {
            this.localCache = localCache;
        }
    }

    public static class ManualSerializationProxy<K, V> extends r48<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;
        transient gk2<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final CacheLoader<? super K, V> loader;
        final long maxWeight;
        final jwg<? super K, ? super V> removalListener;
        final ocn ticker;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;
        final chp<K, V> weigher;

        public ManualSerializationProxy(LocalCache<K, V> localCache) {
            this(localCache.o, localCache.p, localCache.m, localCache.n, localCache.t, localCache.s, localCache.q, localCache.r, localCache.l, localCache.w, localCache.x, localCache.A);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = (gk2<K, V>) recreateCacheBuilder().a();
        }

        private Object readResolve() {
            return this.delegate;
        }

        public CacheBuilder<K, V> recreateCacheBuilder() {
            CacheBuilder<K, V> cacheBuilder = (CacheBuilder<K, V>) CacheBuilder.y().A(this.keyStrength).B(this.valueStrength).v(this.keyEquivalence).D(this.valueEquivalence).e(this.concurrencyLevel).z(this.removalListener);
            cacheBuilder.a = false;
            long j = this.expireAfterWriteNanos;
            if (j > 0) {
                cacheBuilder.g(j, TimeUnit.NANOSECONDS);
            }
            long j2 = this.expireAfterAccessNanos;
            if (j2 > 0) {
                cacheBuilder.f(j2, TimeUnit.NANOSECONDS);
            }
            chp chpVar = this.weigher;
            if (chpVar != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilder.E(chpVar);
                long j3 = this.maxWeight;
                if (j3 != -1) {
                    cacheBuilder.x(j3);
                }
            } else {
                long j4 = this.maxWeight;
                if (j4 != -1) {
                    cacheBuilder.w(j4);
                }
            }
            ocn ocnVar = this.ticker;
            if (ocnVar != null) {
                cacheBuilder.C(ocnVar);
            }
            return cacheBuilder;
        }

        private ManualSerializationProxy(Strength strength, Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, long j, long j2, long j3, chp<K, V> chpVar, int i, jwg<? super K, ? super V> jwgVar, ocn ocnVar, CacheLoader<? super K, V> cacheLoader) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j;
            this.expireAfterAccessNanos = j2;
            this.maxWeight = j3;
            this.weigher = chpVar;
            this.concurrencyLevel = i;
            this.removalListener = jwgVar;
            this.ticker = (ocnVar == ocn.b() || ocnVar == CacheBuilder.t) ? null : ocnVar;
            this.loader = cacheLoader;
        }

        @Override // com.oplus.aiunit.vision.r48, com.oplus.aiunit.vision.j58
        public gk2<K, V> delegate() {
            return this.delegate;
        }
    }

    public enum NullEntry implements com.google.common.cache.b<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.b
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.b
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.b
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.b
        public s<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.b
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.b
        public void setAccessTime(long j) {
        }

        @Override // com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<Object, Object> bVar) {
        }

        @Override // com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<Object, Object> bVar) {
        }

        @Override // com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<Object, Object> bVar) {
        }

        @Override // com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<Object, Object> bVar) {
        }

        @Override // com.google.common.cache.b
        public void setValueReference(s<Object, Object> sVar) {
        }

        @Override // com.google.common.cache.b
        public void setWriteTime(long j) {
        }
    }

    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, V v, int i) {
                return i == 1 ? new p(v) : new a0(v, i);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, V v, int i) {
                return i == 1 ? new l(segment.valueReferenceQueue, v, bVar) : new z(segment.valueReferenceQueue, v, bVar, i);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence<Object> defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, V v, int i) {
                return i == 1 ? new x(segment.valueReferenceQueue, v, bVar) : new b0(segment.valueReferenceQueue, v, bVar, i);
            }
        };

        public abstract Equivalence<Object> defaultEquivalence();

        public abstract <K, V> s<K, V> referenceValue(Segment<K, V> segment, com.google.common.cache.b<K, V> bVar, V v, int i);

        /* synthetic */ Strength(a aVar) {
            this();
        }
    }

    public class a implements s<Object, Object> {
        @Override // com.google.common.cache.LocalCache.s
        public void a(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object b() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<Object, Object> c(ReferenceQueue<Object> referenceQueue, Object obj, com.google.common.cache.b<Object, Object> bVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.b<Object, Object> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }
    }

    public static final class a0<K, V> extends p<K, V> {
        public final int j;

        public a0(V v, int i) {
            super(v);
            this.j = i;
        }

        @Override // com.google.common.cache.LocalCache.p, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.j;
        }
    }

    public class b extends AbstractQueue<Object> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    public static final class b0<K, V> extends x<K, V> {
        public final int j;

        public b0(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar, int i) {
            super(referenceQueue, v, bVar);
            this.j = i;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return new b0(referenceQueue, v, bVar, this.j);
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.j;
        }
    }

    public abstract class c<T> extends AbstractSet<T> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }
    }

    public static final class c0<K, V> extends AbstractQueue<com.google.common.cache.b<K, V>> {
        public final com.google.common.cache.b<K, V> i = new a();

        public class a extends d<K, V> {
            public com.google.common.cache.b<K, V> i = this;
            public com.google.common.cache.b<K, V> j = this;

            public a() {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public com.google.common.cache.b<K, V> getNextInWriteQueue() {
                return this.i;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
                return this.j;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
                this.i = bVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
                this.j = bVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setWriteTime(long j) {
            }
        }

        public class b extends o8<com.google.common.cache.b<K, V>> {
            public b(com.google.common.cache.b bVar) {
                super(bVar);
            }

            @Override // com.oplus.aiunit.vision.o8
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.b<K, V> a(com.google.common.cache.b<K, V> bVar) {
                com.google.common.cache.b<K, V> nextInWriteQueue = bVar.getNextInWriteQueue();
                if (nextInWriteQueue == c0.this.i) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        @Override // java.util.Queue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.b<K, V> bVar) {
            LocalCache.c(bVar.getPreviousInWriteQueue(), bVar.getNextInWriteQueue());
            LocalCache.c(this.i.getPreviousInWriteQueue(), bVar);
            LocalCache.c(bVar, this.i);
            return true;
        }

        @Override // java.util.Queue
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.b<K, V> peek() {
            com.google.common.cache.b<K, V> nextInWriteQueue = this.i.getNextInWriteQueue();
            if (nextInWriteQueue == this.i) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.b<K, V> poll() {
            com.google.common.cache.b<K, V> nextInWriteQueue = this.i.getNextInWriteQueue();
            if (nextInWriteQueue == this.i) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.b<K, V> nextInWriteQueue = this.i.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.b<K, V> bVar = this.i;
                if (nextInWriteQueue == bVar) {
                    bVar.setNextInWriteQueue(bVar);
                    com.google.common.cache.b<K, V> bVar2 = this.i;
                    bVar2.setPreviousInWriteQueue(bVar2);
                    return;
                } else {
                    com.google.common.cache.b<K, V> nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    LocalCache.x(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.b) obj).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.i.getNextInWriteQueue() == this.i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.b<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.b bVar = (com.google.common.cache.b) obj;
            com.google.common.cache.b<K, V> previousInWriteQueue = bVar.getPreviousInWriteQueue();
            com.google.common.cache.b<K, V> nextInWriteQueue = bVar.getNextInWriteQueue();
            LocalCache.c(previousInWriteQueue, nextInWriteQueue);
            LocalCache.x(bVar);
            return nextInWriteQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.b<K, V> nextInWriteQueue = this.i.getNextInWriteQueue(); nextInWriteQueue != this.i; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i++;
            }
            return i;
        }
    }

    public static abstract class d<K, V> implements com.google.common.cache.b<K, V> {
        @Override // com.google.common.cache.b
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public s<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setValueReference(s<K, V> sVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    public final class d0 implements Map.Entry<K, V> {
        public final K i;
        public V j;

        public d0(K k, V v) {
            this.i = k;
            this.j = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.i.equals(entry.getKey()) && this.j.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.i;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.j;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.j.hashCode() ^ this.i.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) LocalCache.this.put(this.i, v);
            this.j = v;
            return v2;
        }

        public String toString() {
            return getKey() + zzfjs.zzaO + getValue();
        }
    }

    public static final class e<K, V> extends AbstractQueue<com.google.common.cache.b<K, V>> {
        public final com.google.common.cache.b<K, V> i = new a();

        public class a extends d<K, V> {
            public com.google.common.cache.b<K, V> i = this;
            public com.google.common.cache.b<K, V> j = this;

            public a() {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public com.google.common.cache.b<K, V> getNextInAccessQueue() {
                return this.i;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
                return this.j;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setAccessTime(long j) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
                this.i = bVar;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
            public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
                this.j = bVar;
            }
        }

        public class b extends o8<com.google.common.cache.b<K, V>> {
            public b(com.google.common.cache.b bVar) {
                super(bVar);
            }

            @Override // com.oplus.aiunit.vision.o8
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.common.cache.b<K, V> a(com.google.common.cache.b<K, V> bVar) {
                com.google.common.cache.b<K, V> nextInAccessQueue = bVar.getNextInAccessQueue();
                if (nextInAccessQueue == e.this.i) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        @Override // java.util.Queue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean offer(com.google.common.cache.b<K, V> bVar) {
            LocalCache.b(bVar.getPreviousInAccessQueue(), bVar.getNextInAccessQueue());
            LocalCache.b(this.i.getPreviousInAccessQueue(), bVar);
            LocalCache.b(bVar, this.i);
            return true;
        }

        @Override // java.util.Queue
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.b<K, V> peek() {
            com.google.common.cache.b<K, V> nextInAccessQueue = this.i.getNextInAccessQueue();
            if (nextInAccessQueue == this.i) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.google.common.cache.b<K, V> poll() {
            com.google.common.cache.b<K, V> nextInAccessQueue = this.i.getNextInAccessQueue();
            if (nextInAccessQueue == this.i) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.b<K, V> nextInAccessQueue = this.i.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.b<K, V> bVar = this.i;
                if (nextInAccessQueue == bVar) {
                    bVar.setNextInAccessQueue(bVar);
                    com.google.common.cache.b<K, V> bVar2 = this.i;
                    bVar2.setPreviousInAccessQueue(bVar2);
                    return;
                } else {
                    com.google.common.cache.b<K, V> nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    LocalCache.w(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((com.google.common.cache.b) obj).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.i.getNextInAccessQueue() == this.i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.b<K, V>> iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            com.google.common.cache.b bVar = (com.google.common.cache.b) obj;
            com.google.common.cache.b<K, V> previousInAccessQueue = bVar.getPreviousInAccessQueue();
            com.google.common.cache.b<K, V> nextInAccessQueue = bVar.getNextInAccessQueue();
            LocalCache.b(previousInAccessQueue, nextInAccessQueue);
            LocalCache.w(bVar);
            return nextInAccessQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i = 0;
            for (com.google.common.cache.b<K, V> nextInAccessQueue = this.i.getNextInAccessQueue(); nextInAccessQueue != this.i; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i++;
            }
            return i;
        }
    }

    public final class f extends LocalCache<K, V>.h<Map.Entry<K, V>> {
        public f() {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    public final class g extends LocalCache<K, V>.c<Map.Entry<K, V>> {
        public g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.n.equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    public abstract class h<T> implements Iterator<T> {
        public int i;
        public int j = -1;
        public Segment<K, V> k;
        public AtomicReferenceArray<com.google.common.cache.b<K, V>> l;
        public com.google.common.cache.b<K, V> m;
        public LocalCache<K, V>.d0 n;
        public LocalCache<K, V>.d0 o;

        public h() {
            this.i = LocalCache.this.k.length - 1;
            a();
        }

        public final void a() {
            this.n = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.i;
                if (i < 0) {
                    return;
                }
                Segment<K, V>[] segmentArr = LocalCache.this.k;
                this.i = i - 1;
                Segment<K, V> segment = segmentArr[i];
                this.k = segment;
                if (segment.count != 0) {
                    this.l = this.k.table;
                    this.j = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        public boolean b(com.google.common.cache.b<K, V> bVar) {
            try {
                long jA = LocalCache.this.x.a();
                K key = bVar.getKey();
                Object objN = LocalCache.this.n(bVar, jA);
                if (objN == null) {
                    this.k.postReadCleanup();
                    return false;
                }
                this.n = new d0(key, objN);
                this.k.postReadCleanup();
                return true;
            } catch (Throwable th) {
                this.k.postReadCleanup();
                throw th;
            }
        }

        public LocalCache<K, V>.d0 c() {
            LocalCache<K, V>.d0 d0Var = this.n;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.o = d0Var;
            a();
            return this.o;
        }

        public boolean d() {
            com.google.common.cache.b<K, V> bVar = this.m;
            if (bVar == null) {
                return false;
            }
            while (true) {
                this.m = bVar.getNext();
                com.google.common.cache.b<K, V> bVar2 = this.m;
                if (bVar2 == null) {
                    return false;
                }
                if (b(bVar2)) {
                    return true;
                }
                bVar = this.m;
            }
        }

        public boolean e() {
            while (true) {
                int i = this.j;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.l;
                this.j = i - 1;
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(i);
                this.m = bVar;
                if (bVar != null && (b(bVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.n != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            jse.y(this.o != null);
            LocalCache.this.remove(this.o.getKey());
            this.o = null;
        }
    }

    public final class i extends LocalCache<K, V>.h<K> {
        public i() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    public final class j extends LocalCache<K, V>.c<K> {
        public j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    public static class k<K, V> implements s<K, V> {
        public volatile s<K, V> i;
        public final com.google.common.util.concurrent.i<V> j;
        public final mfl k;

        public k() {
            this(LocalCache.I());
        }

        public static /* synthetic */ Object d(k kVar, Object obj) {
            kVar.i(obj);
            return obj;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void a(V v) {
            if (v != null) {
                i(v);
            } else {
                this.i = LocalCache.I();
            }
        }

        @Override // com.google.common.cache.LocalCache.s
        public V b() throws ExecutionException {
            return (V) a0o.a(this.j);
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return this;
        }

        public long e() {
            return this.k.e(TimeUnit.NANOSECONDS);
        }

        public final dwa<V> f(Throwable th) {
            return com.google.common.util.concurrent.f.c(th);
        }

        public s<K, V> g() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.i.get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.b<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.i.getWeight();
        }

        public dwa<V> h(K k, CacheLoader<? super K, V> cacheLoader) {
            try {
                this.k.h();
                V v = this.i.get();
                if (v == null) {
                    V vLoad = cacheLoader.load(k);
                    return i(vLoad) ? this.j : com.google.common.util.concurrent.f.d(vLoad);
                }
                dwa<V> dwaVarReload = cacheLoader.reload(k, v);
                return dwaVarReload == null ? com.google.common.util.concurrent.f.d(null) : com.google.common.util.concurrent.f.g(dwaVarReload, new f98() { // from class: com.oplus.aiunit.vision.yxa
                    @Override // com.oplus.aiunit.vision.f98
                    public final Object apply(Object obj) {
                        return LocalCache.k.d(this.i, obj);
                    }
                }, com.google.common.util.concurrent.h.a());
            } catch (Throwable th) {
                dwa<V> dwaVarF = j(th) ? this.j : f(th);
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return dwaVarF;
            }
        }

        public boolean i(V v) {
            return this.j.set(v);
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return this.i.isActive();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return true;
        }

        public boolean j(Throwable th) {
            return this.j.setException(th);
        }

        public k(s<K, V> sVar) {
            this.j = com.google.common.util.concurrent.i.a();
            this.k = mfl.d();
            this.i = sVar;
        }
    }

    public static class l<K, V> extends SoftReference<V> implements s<K, V> {
        public final com.google.common.cache.b<K, V> i;

        public l(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            super(v, referenceQueue);
            this.i = bVar;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public V b() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return new l(referenceQueue, v, bVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.b<K, V> getEntry() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }
    }

    public static final class m<K, V> extends o<K, V> {
        public volatile long m;
        public com.google.common.cache.b<K, V> n;
        public com.google.common.cache.b<K, V> o;

        public m(K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(k, i, bVar);
            this.m = Long.MAX_VALUE;
            this.n = LocalCache.v();
            this.o = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public long getAccessTime() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            return this.o;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setAccessTime(long j) {
            this.m = j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.o = bVar;
        }
    }

    public static final class n<K, V> extends o<K, V> {
        public volatile long m;
        public com.google.common.cache.b<K, V> n;
        public com.google.common.cache.b<K, V> o;
        public volatile long p;
        public com.google.common.cache.b<K, V> q;
        public com.google.common.cache.b<K, V> r;

        public n(K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(k, i, bVar);
            this.m = Long.MAX_VALUE;
            this.n = LocalCache.v();
            this.o = LocalCache.v();
            this.p = Long.MAX_VALUE;
            this.q = LocalCache.v();
            this.r = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public long getAccessTime() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            return this.q;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            return this.o;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            return this.r;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public long getWriteTime() {
            return this.p;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setAccessTime(long j) {
            this.m = j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.q = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.o = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.r = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setWriteTime(long j) {
            this.p = j;
        }
    }

    public static class o<K, V> extends d<K, V> {
        public final K i;
        public final int j;
        public final com.google.common.cache.b<K, V> k;
        public volatile s<K, V> l = LocalCache.I();

        public o(K k, int i, com.google.common.cache.b<K, V> bVar) {
            this.i = k;
            this.j = i;
            this.k = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public int getHash() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public K getKey() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNext() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public s<K, V> getValueReference() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setValueReference(s<K, V> sVar) {
            this.l = sVar;
        }
    }

    public static class p<K, V> implements s<K, V> {
        public final V i;

        public p(V v) {
            this.i = v;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public V b() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.b<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }
    }

    public static final class q<K, V> extends o<K, V> {
        public volatile long m;
        public com.google.common.cache.b<K, V> n;
        public com.google.common.cache.b<K, V> o;

        public q(K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(k, i, bVar);
            this.m = Long.MAX_VALUE;
            this.n = LocalCache.v();
            this.o = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            return this.o;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public long getWriteTime() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.o = bVar;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.b
        public void setWriteTime(long j) {
            this.m = j;
        }
    }

    public final class r extends LocalCache<K, V>.h<V> {
        public r() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    public interface s<K, V> {
        void a(V v);

        V b() throws ExecutionException;

        s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar);

        V get();

        com.google.common.cache.b<K, V> getEntry();

        int getWeight();

        boolean isActive();

        boolean isLoading();
    }

    public final class t extends AbstractCollection<V> {
        public t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new r();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }
    }

    public static final class u<K, V> extends w<K, V> {
        public volatile long l;
        public com.google.common.cache.b<K, V> m;
        public com.google.common.cache.b<K, V> n;

        public u(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(referenceQueue, k, i, bVar);
            this.l = Long.MAX_VALUE;
            this.m = LocalCache.v();
            this.n = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public long getAccessTime() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setAccessTime(long j) {
            this.l = j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.m = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }
    }

    public static final class v<K, V> extends w<K, V> {
        public volatile long l;
        public com.google.common.cache.b<K, V> m;
        public com.google.common.cache.b<K, V> n;
        public volatile long o;
        public com.google.common.cache.b<K, V> p;
        public com.google.common.cache.b<K, V> q;

        public v(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(referenceQueue, k, i, bVar);
            this.l = Long.MAX_VALUE;
            this.m = LocalCache.v();
            this.n = LocalCache.v();
            this.o = Long.MAX_VALUE;
            this.p = LocalCache.v();
            this.q = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public long getAccessTime() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            return this.p;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            return this.q;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public long getWriteTime() {
            return this.o;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setAccessTime(long j) {
            this.l = j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.m = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.p = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.q = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setWriteTime(long j) {
            this.o = j;
        }
    }

    public static class w<K, V> extends WeakReference<K> implements com.google.common.cache.b<K, V> {
        public final int i;
        public final com.google.common.cache.b<K, V> j;
        public volatile s<K, V> k;

        public w(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(k, referenceQueue);
            this.k = LocalCache.I();
            this.i = i;
            this.j = bVar;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public int getHash() {
            return this.i;
        }

        @Override // com.google.common.cache.b
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNext() {
            return this.j;
        }

        public com.google.common.cache.b<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.b<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public s<K, V> getValueReference() {
            return this.k;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.b
        public void setValueReference(s<K, V> sVar) {
            this.k = sVar;
        }

        public void setWriteTime(long j) {
            throw new UnsupportedOperationException();
        }
    }

    public static class x<K, V> extends WeakReference<V> implements s<K, V> {
        public final com.google.common.cache.b<K, V> i;

        public x(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            super(v, referenceQueue);
            this.i = bVar;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void a(V v) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public V b() {
            return get();
        }

        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return new x(referenceQueue, v, bVar);
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.b<K, V> getEntry() {
            return this.i;
        }

        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean isLoading() {
            return false;
        }
    }

    public static final class y<K, V> extends w<K, V> {
        public volatile long l;
        public com.google.common.cache.b<K, V> m;
        public com.google.common.cache.b<K, V> n;

        public y(ReferenceQueue<K> referenceQueue, K k, int i, com.google.common.cache.b<K, V> bVar) {
            super(referenceQueue, k, i, bVar);
            this.l = Long.MAX_VALUE;
            this.m = LocalCache.v();
            this.n = LocalCache.v();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getNextInWriteQueue() {
            return this.m;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public com.google.common.cache.b<K, V> getPreviousInWriteQueue() {
            return this.n;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public long getWriteTime() {
            return this.l;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setNextInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.m = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setPreviousInWriteQueue(com.google.common.cache.b<K, V> bVar) {
            this.n = bVar;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.b
        public void setWriteTime(long j) {
            this.l = j;
        }
    }

    public static final class z<K, V> extends l<K, V> {
        public final int j;

        public z(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar, int i) {
            super(referenceQueue, v, bVar);
            this.j = i;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public s<K, V> c(ReferenceQueue<V> referenceQueue, V v, com.google.common.cache.b<K, V> bVar) {
            return new z(referenceQueue, v, bVar, this.j);
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public int getWeight() {
            return this.j;
        }
    }

    public LocalCache(CacheBuilder<? super K, ? super V> cacheBuilder, CacheLoader<? super K, V> cacheLoader) {
        this.l = Math.min(cacheBuilder.h(), 65536);
        Strength strengthM = cacheBuilder.m();
        this.o = strengthM;
        this.p = cacheBuilder.t();
        this.m = cacheBuilder.l();
        this.n = cacheBuilder.s();
        long jN = cacheBuilder.n();
        this.q = jN;
        this.r = (chp<K, V>) cacheBuilder.u();
        this.s = cacheBuilder.i();
        this.t = cacheBuilder.j();
        this.u = cacheBuilder.o();
        CacheBuilder.NullListener nullListener = (jwg<K, V>) cacheBuilder.p();
        this.w = nullListener;
        this.v = nullListener == CacheBuilder.NullListener.INSTANCE ? f() : new ConcurrentLinkedQueue<>();
        this.x = cacheBuilder.r(C());
        this.y = EntryFactory.getFactory(strengthM, J(), N());
        this.z = cacheBuilder.q().get();
        this.A = cacheLoader;
        int iMin = Math.min(cacheBuilder.k(), 1073741824);
        if (g() && !e()) {
            iMin = (int) Math.min(iMin, jN);
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.l && (!g() || i5 * 20 <= this.q)) {
            i4++;
            i5 <<= 1;
        }
        this.j = 32 - i4;
        this.i = i5 - 1;
        this.k = u(i5);
        int i6 = iMin / i5;
        while (i3 < (i6 * i5 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (g()) {
            long j2 = this.q;
            long j3 = i5;
            long j4 = (j2 / j3) + 1;
            long j5 = j2 % j3;
            while (true) {
                Segment<K, V>[] segmentArr = this.k;
                if (i2 >= segmentArr.length) {
                    return;
                }
                if (i2 == j5) {
                    j4--;
                }
                segmentArr[i2] = d(i3, j4, cacheBuilder.q().get());
                i2++;
            }
        } else {
            while (true) {
                Segment<K, V>[] segmentArr2 = this.k;
                if (i2 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i2] = d(i3, -1L, cacheBuilder.q().get());
                i2++;
            }
        }
    }

    public static int G(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = i6 + (i6 << 2) + (i6 << 14);
        return i7 ^ (i7 >>> 16);
    }

    public static <K, V> s<K, V> I() {
        return (s<K, V>) F;
    }

    public static <K, V> void b(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
        bVar.setNextInAccessQueue(bVar2);
        bVar2.setPreviousInAccessQueue(bVar);
    }

    public static <K, V> void c(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
        bVar.setNextInWriteQueue(bVar2);
        bVar2.setPreviousInWriteQueue(bVar);
    }

    public static <E> Queue<E> f() {
        return (Queue<E>) G;
    }

    public static <K, V> com.google.common.cache.b<K, V> v() {
        return NullEntry.INSTANCE;
    }

    public static <K, V> void w(com.google.common.cache.b<K, V> bVar) {
        com.google.common.cache.b<K, V> bVarV = v();
        bVar.setNextInAccessQueue(bVarV);
        bVar.setPreviousInAccessQueue(bVarV);
    }

    public static <K, V> void x(com.google.common.cache.b<K, V> bVar) {
        com.google.common.cache.b<K, V> bVarV = v();
        bVar.setNextInWriteQueue(bVarV);
        bVar.setPreviousInWriteQueue(bVarV);
    }

    public void A(s<K, V> sVar) throws Throwable {
        com.google.common.cache.b<K, V> entry = sVar.getEntry();
        int hash = entry.getHash();
        H(hash).reclaimValue(entry.getKey(), hash, sVar);
    }

    public boolean B() {
        return h();
    }

    public boolean C() {
        return D() || B();
    }

    public boolean D() {
        return i() || F();
    }

    public void E(K k2) {
        int iP = p(jse.s(k2));
        H(iP).refresh(k2, iP, this.A, false);
    }

    public boolean F() {
        return this.u > 0;
    }

    public Segment<K, V> H(int i2) {
        return this.k[this.i & (i2 >>> this.j)];
    }

    public boolean J() {
        return K() || B();
    }

    public boolean K() {
        return h() || g();
    }

    public boolean L() {
        return this.o != Strength.STRONG;
    }

    public boolean M() {
        return this.p != Strength.STRONG;
    }

    public boolean N() {
        return O() || D();
    }

    public boolean O() {
        return i();
    }

    public void a() {
        for (Segment<K, V> segment : this.k) {
            segment.cleanUp();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() throws Throwable {
        for (Segment<K, V> segment : this.k) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iP = p(obj);
        return H(iP).containsKey(obj, iP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        long jA = this.x.a();
        Segment<K, V>[] segmentArr = this.k;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            int length = segmentArr.length;
            long j3 = 0;
            for (?? r12 = z2; r12 < length; r12++) {
                Segment<K, V> segment = segmentArr[r12];
                int i3 = segment.count;
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = segment.table;
                boolean z3 = z2;
                for (?? r15 = z3; r15 < atomicReferenceArray.length(); r15++) {
                    com.google.common.cache.b<K, V> next = atomicReferenceArray.get(r15);
                    while (next != null) {
                        Segment<K, V>[] segmentArr2 = segmentArr;
                        V liveValue = segment.getLiveValue(next, jA);
                        com.google.common.cache.b<K, V> bVar = next;
                        if (liveValue != null && this.n.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = bVar.getNext();
                        segmentArr = segmentArr2;
                    }
                }
                j3 += segment.modCount;
                z2 = z3;
            }
            boolean z4 = z2;
            Segment<K, V>[] segmentArr3 = segmentArr;
            if (j3 == j2) {
                return z4;
            }
            i2++;
            j2 = j3;
            z2 = z4;
            segmentArr = segmentArr3;
        }
        return z2;
    }

    public Segment<K, V> d(int i2, long j2, r7 r7Var) {
        return new Segment<>(this, i2, j2, r7Var);
    }

    public boolean e() {
        return this.r != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.D;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.D = gVar;
        return gVar;
    }

    public boolean g() {
        return this.q >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iP = p(obj);
        return H(iP).get(obj, iP);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V getOrDefault(Object obj, V v2) {
        V v3 = get(obj);
        return v3 != null ? v3 : v2;
    }

    public boolean h() {
        return this.s > 0;
    }

    public boolean i() {
        return this.t > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.k;
        long j2 = 0;
        for (Segment<K, V> segment : segmentArr) {
            if (segment.count != 0) {
                return false;
            }
            j2 += r7.modCount;
        }
        if (j2 == 0) {
            return true;
        }
        for (Segment<K, V> segment2 : segmentArr) {
            if (segment2.count != 0) {
                return false;
            }
            j2 -= r8.modCount;
        }
        return j2 == 0;
    }

    public V j(K k2, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
        int iP = p(jse.s(k2));
        return H(iP).get(k2, iP, cacheLoader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableMap<K, V> k(Iterable<? extends K> iterable) throws ExecutionException {
        LinkedHashMap linkedHashMapS = Maps.s();
        LinkedHashSet linkedHashSetJ = Sets.j();
        int i2 = 0;
        int i3 = 0;
        for (K k2 : iterable) {
            Object obj = get(k2);
            if (!linkedHashMapS.containsKey(k2)) {
                linkedHashMapS.put(k2, obj);
                if (obj == null) {
                    i3++;
                    linkedHashSetJ.add(k2);
                } else {
                    i2++;
                }
            }
        }
        try {
            if (!linkedHashSetJ.isEmpty()) {
                try {
                    Map mapS = s(Collections.unmodifiableSet(linkedHashSetJ), this.A);
                    for (Object obj2 : linkedHashSetJ) {
                        Object obj3 = mapS.get(obj2);
                        if (obj3 == null) {
                            throw new CacheLoader.InvalidCacheLoadException("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMapS.put(obj2, obj3);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSetJ) {
                        i3--;
                        linkedHashMapS.put(obj4, j(obj4, this.A));
                    }
                }
            }
            ImmutableMap<K, V> immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapS);
            this.z.a(i2);
            this.z.d(i3);
            return immutableMapCopyOf;
        } catch (Throwable th) {
            this.z.a(i2);
            this.z.d(i3);
            throw th;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.B;
        if (set != null) {
            return set;
        }
        j jVar = new j();
        this.B = jVar;
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableMap<K, V> l(Iterable<?> iterable) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        int i2 = 0;
        int i3 = 0;
        for (Object obj : iterable) {
            V v2 = get(obj);
            if (v2 == null) {
                i3++;
            } else {
                bVarBuilder.h(obj, v2);
                i2++;
            }
        }
        this.z.a(i2);
        this.z.d(i3);
        return bVarBuilder.c();
    }

    public V m(Object obj) throws Throwable {
        int iP = p(jse.s(obj));
        V v2 = H(iP).get(obj, iP);
        if (v2 == null) {
            this.z.d(1);
            return v2;
        }
        this.z.a(1);
        return v2;
    }

    public V n(com.google.common.cache.b<K, V> bVar, long j2) {
        V v2;
        if (bVar.getKey() == null || (v2 = bVar.getValueReference().get()) == null || r(bVar, j2)) {
            return null;
        }
        return v2;
    }

    public V o(K k2) throws ExecutionException {
        return j(k2, this.A);
    }

    public int p(Object obj) {
        return G(this.m.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v2) {
        jse.s(k2);
        jse.s(v2);
        int iP = p(k2);
        return H(iP).put(k2, iP, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k2, V v2) {
        jse.s(k2);
        jse.s(v2);
        int iP = p(k2);
        return H(iP).put(k2, iP, v2, true);
    }

    public void q(Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public boolean r(com.google.common.cache.b<K, V> bVar, long j2) {
        jse.s(bVar);
        if (!h() || j2 - bVar.getAccessTime() < this.s) {
            return i() && j2 - bVar.getWriteTime() >= this.t;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iP = p(obj);
        return H(iP).remove(obj, iP);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k2, V v2, V v3) {
        jse.s(k2);
        jse.s(v3);
        if (v2 == null) {
            return false;
        }
        int iP = p(k2);
        return H(iP).replace(k2, iP, v2, v3);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<K, V> s(Set<? extends K> set, CacheLoader<? super K, V> cacheLoader) throws Throwable {
        jse.s(cacheLoader);
        jse.s(set);
        mfl mflVarC = mfl.c();
        boolean z2 = true;
        boolean z3 = false;
        try {
            try {
                try {
                    Map<? super K, V> mapLoadAll = cacheLoader.loadAll(set);
                    if (mapLoadAll == null) {
                        this.z.e(mflVarC.e(TimeUnit.NANOSECONDS));
                        throw new CacheLoader.InvalidCacheLoadException(cacheLoader + " returned null map from loadAll");
                    }
                    mflVarC.i();
                    for (Map.Entry<K, V> entry : mapLoadAll.entrySet()) {
                        K key = entry.getKey();
                        V value = entry.getValue();
                        if (key == null || value == null) {
                            z3 = true;
                        } else {
                            put(key, value);
                        }
                    }
                    if (!z3) {
                        this.z.c(mflVarC.e(TimeUnit.NANOSECONDS));
                        return mapLoadAll;
                    }
                    this.z.e(mflVarC.e(TimeUnit.NANOSECONDS));
                    throw new CacheLoader.InvalidCacheLoadException(cacheLoader + " returned null keys or values from loadAll");
                } catch (CacheLoader.UnsupportedLoadingOperationException e2) {
                    try {
                        throw e2;
                    } catch (Throwable th) {
                        th = th;
                        if (!z2) {
                            this.z.e(mflVarC.e(TimeUnit.NANOSECONDS));
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    throw new ExecutionException(e3);
                }
            } catch (Error e4) {
                throw new ExecutionError(e4);
            } catch (InterruptedException e5) {
                Thread.currentThread().interrupt();
                throw new ExecutionException(e5);
            } catch (RuntimeException e6) {
                throw new UncheckedExecutionException(e6);
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = false;
            if (!z2) {
            }
            throw th;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.m(t());
    }

    public long t() {
        long jMax = 0;
        for (int i2 = 0; i2 < this.k.length; i2++) {
            jMax += Math.max(0, r7[i2].count);
        }
        return jMax;
    }

    public final Segment<K, V>[] u(int i2) {
        return new Segment[i2];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.C;
        if (collection != null) {
            return collection;
        }
        t tVar = new t();
        this.C = tVar;
        return tVar;
    }

    public void y() {
        while (true) {
            RemovalNotification<K, V> removalNotificationPoll = this.v.poll();
            if (removalNotificationPoll == null) {
                return;
            }
            try {
                this.w.onRemoval(removalNotificationPoll);
            } catch (Throwable th) {
                E.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public void z(com.google.common.cache.b<K, V> bVar) throws Throwable {
        int hash = bVar.getHash();
        H(hash).reclaimKey(bVar, hash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iP = p(obj);
        return H(iP).remove(obj, iP, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k2, V v2) {
        jse.s(k2);
        jse.s(v2);
        int iP = p(k2);
        return H(iP).replace(k2, iP, v2);
    }

    public static class Segment<K, V> extends ReentrantLock {
        final Queue<com.google.common.cache.b<K, V>> accessQueue;
        volatile int count;
        final ReferenceQueue<K> keyReferenceQueue;
        final LocalCache<K, V> map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<com.google.common.cache.b<K, V>> recencyQueue;
        final r7 statsCounter;
        volatile AtomicReferenceArray<com.google.common.cache.b<K, V>> table;
        int threshold;
        long totalWeight;
        final ReferenceQueue<V> valueReferenceQueue;
        final Queue<com.google.common.cache.b<K, V>> writeQueue;

        public Segment(LocalCache<K, V> localCache, int i, long j, r7 r7Var) {
            this.map = localCache;
            this.maxSegmentWeight = j;
            this.statsCounter = (r7) jse.s(r7Var);
            initTable(newEntryArray(i));
            this.keyReferenceQueue = localCache.L() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = localCache.M() ? new ReferenceQueue<>() : null;
            this.recencyQueue = localCache.K() ? new ConcurrentLinkedQueue<>() : LocalCache.f();
            this.writeQueue = localCache.O() ? new c0<>() : LocalCache.f();
            this.accessQueue = localCache.K() ? new e<>() : LocalCache.f();
        }

        public static /* synthetic */ void a(Segment segment, Object obj, int i, k kVar, dwa dwaVar) {
            segment.getClass();
            try {
                segment.getAndRecordStats(obj, i, kVar, dwaVar);
            } catch (Throwable th) {
                LocalCache.E.log(Level.WARNING, "Exception thrown during refresh", th);
                kVar.j(th);
            }
        }

        public void cleanUp() {
            runLockedCleanup(this.map.x.a());
            runUnlockedCleanup();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [com.google.common.cache.LocalCache$Segment, java.util.concurrent.locks.ReentrantLock] */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v7, types: [com.google.common.cache.LocalCache$Segment] */
        public void clear() throws Throwable {
            Segment<K, V> segment;
            ?? r5;
            if (this.count == 0) {
                return;
            }
            lock();
            try {
                preWriteCleanup(this.map.x.a());
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    com.google.common.cache.b<K, V> next = atomicReferenceArray.get(i);
                    while (next != null) {
                        if (next.getValueReference().isActive()) {
                            K key = next.getKey();
                            V v = next.getValueReference().get();
                            r5 = this;
                            try {
                                r5.enqueueNotification(key, next.getHash(), v, next.getValueReference().getWeight(), (key == null || v == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            } catch (Throwable th) {
                                th = th;
                                segment = r5;
                                segment.unlock();
                                segment.postWriteCleanup();
                                throw th;
                            }
                        } else {
                            r5 = this;
                        }
                        next = next.getNext();
                        this = r5;
                    }
                }
                r5 = this;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    atomicReferenceArray.set(i2, null);
                }
                r5.clearReferenceQueues();
                r5.writeQueue.clear();
                r5.accessQueue.clear();
                r5.readCount.set(0);
                r5.modCount++;
                r5.count = 0;
                r5.unlock();
                r5.postWriteCleanup();
            } catch (Throwable th2) {
                th = th2;
                segment = this;
            }
        }

        public void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        public void clearReferenceQueues() {
            if (this.map.L()) {
                clearKeyReferenceQueue();
            }
            if (this.map.M()) {
                clearValueReferenceQueue();
            }
        }

        public void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        public boolean containsKey(Object obj, int i) {
            try {
                if (this.count == 0) {
                    return false;
                }
                com.google.common.cache.b<K, V> liveEntry = getLiveEntry(obj, i, this.map.x.a());
                if (liveEntry == null) {
                    return false;
                }
                return liveEntry.getValueReference().get() != null;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    long jA = this.map.x.a();
                    AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (com.google.common.cache.b<K, V> next = atomicReferenceArray.get(i); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, jA);
                            if (liveValue != null && this.map.n.equivalent(obj, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public com.google.common.cache.b<K, V> copyEntry(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
            K key = bVar.getKey();
            if (key == null) {
                return null;
            }
            s<K, V> valueReference = bVar.getValueReference();
            V v = valueReference.get();
            if (v == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.b<K, V> bVarCopyEntry = this.map.y.copyEntry(this, bVar, bVar2, key);
            bVarCopyEntry.setValueReference(valueReference.c(this.valueReferenceQueue, v, bVarCopyEntry));
            return bVarCopyEntry;
        }

        public void drainKeyReferenceQueue() throws Throwable {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.z((com.google.common.cache.b) referencePoll);
                i++;
            } while (i != 16);
        }

        public void drainRecencyQueue() {
            while (true) {
                com.google.common.cache.b<K, V> bVarPoll = this.recencyQueue.poll();
                if (bVarPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(bVarPoll)) {
                    this.accessQueue.add(bVarPoll);
                }
            }
        }

        public void drainReferenceQueues() throws Throwable {
            if (this.map.L()) {
                drainKeyReferenceQueue();
            }
            if (this.map.M()) {
                drainValueReferenceQueue();
            }
        }

        public void drainValueReferenceQueue() throws Throwable {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.A((s) referencePoll);
                i++;
            } while (i != 16);
        }

        public void enqueueNotification(K k, int i, V v, int i2, RemovalCause removalCause) {
            this.totalWeight -= i2;
            if (removalCause.wasEvicted()) {
                this.statsCounter.b();
            }
            if (this.map.v != LocalCache.G) {
                this.map.v.offer(RemovalNotification.create(k, v, removalCause));
            }
        }

        public void evictEntries(com.google.common.cache.b<K, V> bVar) {
            if (this.map.g()) {
                drainRecencyQueue();
                if (bVar.getValueReference().getWeight() > this.maxSegmentWeight && !removeEntry(bVar, bVar.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    com.google.common.cache.b<K, V> nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        public void expand() {
            AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                com.google.common.cache.b<K, V> next = atomicReferenceArray.get(i2);
                if (next != null) {
                    com.google.common.cache.b<K, V> next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        com.google.common.cache.b<K, V> bVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                bVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, bVar);
                        while (next != bVar) {
                            int hash3 = next.getHash() & length2;
                            com.google.common.cache.b<K, V> bVarCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (bVarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, bVarCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i;
        }

        public void expireEntries(long j) {
            com.google.common.cache.b<K, V> bVarPeek;
            com.google.common.cache.b<K, V> bVarPeek2;
            drainRecencyQueue();
            do {
                bVarPeek = this.writeQueue.peek();
                if (bVarPeek == null || !this.map.r(bVarPeek, j)) {
                    do {
                        bVarPeek2 = this.accessQueue.peek();
                        if (bVarPeek2 == null || !this.map.r(bVarPeek2, j)) {
                            return;
                        }
                    } while (removeEntry(bVarPeek2, bVarPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(bVarPeek, bVarPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        public V get(K k, int i, CacheLoader<? super K, V> cacheLoader) throws Throwable {
            Segment<K, V> segment;
            K k2;
            int i2;
            CacheLoader<? super K, V> cacheLoader2;
            com.google.common.cache.b<K, V> entry;
            jse.s(k);
            jse.s(cacheLoader);
            try {
                try {
                    try {
                        if (this.count == 0 || (entry = getEntry(k, i)) == null) {
                            segment = this;
                            k2 = k;
                            i2 = i;
                            cacheLoader2 = cacheLoader;
                        } else {
                            long jA = this.map.x.a();
                            V liveValue = getLiveValue(entry, jA);
                            if (liveValue != null) {
                                recordRead(entry, jA);
                                this.statsCounter.a(1);
                                V vScheduleRefresh = scheduleRefresh(entry, k, i, liveValue, jA, cacheLoader);
                                postReadCleanup();
                                return vScheduleRefresh;
                            }
                            segment = this;
                            k2 = k;
                            i2 = i;
                            cacheLoader2 = cacheLoader;
                            s<K, V> valueReference = entry.getValueReference();
                            if (valueReference.isLoading()) {
                                V vWaitForLoadingValue = segment.waitForLoadingValue(entry, k2, valueReference);
                                segment.postReadCleanup();
                                return vWaitForLoadingValue;
                            }
                        }
                        V vLockedGetOrLoad = segment.lockedGetOrLoad(k2, i2, cacheLoader2);
                        segment.postReadCleanup();
                        return vLockedGetOrLoad;
                    } catch (ExecutionException e) {
                        e = e;
                        ExecutionException executionException = e;
                        Throwable cause = executionException.getCause();
                        if (cause instanceof Error) {
                            throw new ExecutionError((Error) cause);
                        }
                        if (cause instanceof RuntimeException) {
                            throw new UncheckedExecutionException(cause);
                        }
                        throw executionException;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    postReadCleanup();
                    throw th2;
                }
            } catch (ExecutionException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
                Throwable th22 = th;
                postReadCleanup();
                throw th22;
            }
        }

        public V getAndRecordStats(K k, int i, k<K, V> kVar, dwa<V> dwaVar) throws Throwable {
            V v;
            try {
                v = (V) a0o.a(dwaVar);
            } catch (Throwable th) {
                th = th;
                v = null;
            }
            try {
                if (v != null) {
                    this.statsCounter.c(kVar.e());
                    storeLoadedValue(k, i, kVar, v);
                    return v;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
            } catch (Throwable th2) {
                th = th2;
                if (v == null) {
                    this.statsCounter.e(kVar.e());
                    removeLoadingValue(k, i, kVar);
                }
                throw th;
            }
        }

        public com.google.common.cache.b<K, V> getEntry(Object obj, int i) {
            for (com.google.common.cache.b<K, V> first = getFirst(i); first != null; first = first.getNext()) {
                if (first.getHash() == i) {
                    K key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.m.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        public com.google.common.cache.b<K, V> getFirst(int i) {
            return this.table.get(i & (r1.length() - 1));
        }

        public com.google.common.cache.b<K, V> getLiveEntry(Object obj, int i, long j) {
            com.google.common.cache.b<K, V> entry = getEntry(obj, i);
            if (entry == null) {
                return null;
            }
            if (!this.map.r(entry, j)) {
                return entry;
            }
            tryExpireEntries(j);
            return null;
        }

        public V getLiveValue(com.google.common.cache.b<K, V> bVar, long j) {
            if (bVar.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = bVar.getValueReference().get();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (!this.map.r(bVar, j)) {
                return v;
            }
            tryExpireEntries(j);
            return null;
        }

        public com.google.common.cache.b<K, V> getNextEvictable() {
            for (com.google.common.cache.b<K, V> bVar : this.accessQueue) {
                if (bVar.getValueReference().getWeight() > 0) {
                    return bVar;
                }
            }
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            if (!this.map.e()) {
                int i = this.threshold;
                if (i == this.maxSegmentWeight) {
                    this.threshold = i + 1;
                }
            }
            this.table = atomicReferenceArray;
        }

        /* JADX WARN: Finally extract failed */
        public k<K, V> insertLoadingValueReference(K k, int i, boolean z) {
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.b<K, V> bVar = (com.google.common.cache.b) atomicReferenceArray.get(length);
                for (com.google.common.cache.b next = bVar; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.m.equivalent(k, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        if (!valueReference.isLoading() && (!z || jA - next.getWriteTime() >= this.map.u)) {
                            this.modCount++;
                            k<K, V> kVar = new k<>(valueReference);
                            next.setValueReference(kVar);
                            unlock();
                            postWriteCleanup();
                            return kVar;
                        }
                        unlock();
                        postWriteCleanup();
                        return null;
                    }
                }
                this.modCount++;
                k<K, V> kVar2 = new k<>();
                com.google.common.cache.b<K, V> bVarNewEntry = newEntry(k, i, bVar);
                bVarNewEntry.setValueReference(kVar2);
                atomicReferenceArray.set(length, bVarNewEntry);
                unlock();
                postWriteCleanup();
                return kVar2;
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }

        public dwa<V> loadAsync(final K k, final int i, final k<K, V> kVar, CacheLoader<? super K, V> cacheLoader) {
            final dwa<V> dwaVarH = kVar.h(k, cacheLoader);
            dwaVarH.addListener(new Runnable() { // from class: com.google.common.cache.a
                @Override // java.lang.Runnable
                public final void run() {
                    LocalCache.Segment.a(this.i, k, i, kVar, dwaVarH);
                }
            }, com.google.common.util.concurrent.h.a());
            return dwaVarH;
        }

        public V loadSync(K k, int i, k<K, V> kVar, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            return getAndRecordStats(k, i, kVar, kVar.h(k, cacheLoader));
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
        
            if (r2 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
        
            r13 = new com.google.common.cache.LocalCache.k<>();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
        
            if (r12 != null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            r12 = newEntry(r16, r3, r11);
            r12.setValueReference(r13);
            r9.set(r10, r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
        
            r12.setValueReference(r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
        
            if (r2 == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
        
            monitor-enter(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
        
            r0 = loadSync(r16, r3, r13, r18);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
        
            monitor-exit(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
        
            r15.statsCounter.d(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d6, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
        
            return waitForLoadingValue(r12, r16, r14);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public V lockedGetOrLoad(K k, int i, CacheLoader<? super K, V> cacheLoader) throws ExecutionException {
            boolean z;
            s<K, V> valueReference;
            int i2 = i;
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                int i3 = this.count - 1;
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = i2 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> bVarNewEntry = bVar;
                while (true) {
                    k<K, V> kVar = null;
                    if (bVarNewEntry == null) {
                        z = true;
                        valueReference = null;
                        break;
                    }
                    long j = jA;
                    K key = bVarNewEntry.getKey();
                    if (bVarNewEntry.getHash() == i2 && key != null && this.map.m.equivalent(k, key)) {
                        valueReference = bVarNewEntry.getValueReference();
                        if (valueReference.isLoading()) {
                            z = false;
                        } else {
                            V v = valueReference.get();
                            if (v == null) {
                                enqueueNotification(key, i2, v, valueReference.getWeight(), RemovalCause.COLLECTED);
                                i2 = i;
                            } else {
                                if (!this.map.r(bVarNewEntry, j)) {
                                    recordLockedRead(bVarNewEntry, j);
                                    this.statsCounter.a(1);
                                    unlock();
                                    postWriteCleanup();
                                    return v;
                                }
                                i2 = i;
                                enqueueNotification(key, i2, v, valueReference.getWeight(), RemovalCause.EXPIRED);
                            }
                            this.writeQueue.remove(bVarNewEntry);
                            this.accessQueue.remove(bVarNewEntry);
                            this.count = i3;
                            z = true;
                        }
                    } else {
                        bVarNewEntry = bVarNewEntry.getNext();
                        jA = j;
                    }
                }
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public com.google.common.cache.b<K, V> newEntry(K k, int i, com.google.common.cache.b<K, V> bVar) {
            return this.map.y.newEntry(this, jse.s(k), i, bVar);
        }

        public AtomicReferenceArray<com.google.common.cache.b<K, V>> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        public void postWriteCleanup() {
            runUnlockedCleanup();
        }

        public void preWriteCleanup(long j) {
            runLockedCleanup(j);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public V put(K k, int i, V v, boolean z) {
            com.google.common.cache.b<K, V> bVar;
            int i2;
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                if (this.count + 1 > this.threshold) {
                    expand();
                }
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.b<K, V> bVar2 = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> next = bVar2;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        com.google.common.cache.b<K, V> bVarNewEntry = newEntry(k, i, bVar2);
                        setValue(bVarNewEntry, k, v, jA);
                        atomicReferenceArray.set(length, bVarNewEntry);
                        this.count++;
                        evictEntries(bVarNewEntry);
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.m.equivalent(k, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (v2 != null) {
                            long j = jA;
                            com.google.common.cache.b<K, V> bVar3 = next;
                            if (z) {
                                recordLockedRead(bVar3, j);
                                unlock();
                                postWriteCleanup();
                                return v2;
                            }
                            this.modCount++;
                            enqueueNotification(k, i, v2, valueReference.getWeight(), RemovalCause.REPLACED);
                            setValue(bVar3, k, v, j);
                            evictEntries(bVar3);
                            unlock();
                            postWriteCleanup();
                            return v2;
                        }
                        this.modCount++;
                        if (valueReference.isActive()) {
                            enqueueNotification(k, i, v2, valueReference.getWeight(), RemovalCause.COLLECTED);
                            com.google.common.cache.b<K, V> bVar4 = next;
                            setValue(bVar4, k, v, jA);
                            i2 = this.count;
                            bVar = bVar4;
                        } else {
                            com.google.common.cache.b<K, V> bVar5 = next;
                            setValue(bVar5, k, v, jA);
                            bVar = bVar5;
                            i2 = this.count + 1;
                        }
                        this.count = i2;
                        evictEntries(bVar);
                    } else {
                        long j2 = jA;
                        next = next.getNext();
                        jA = j2;
                    }
                }
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }

        public boolean reclaimKey(com.google.common.cache.b<K, V> bVar, int i) throws Throwable {
            Segment<K, V> segment;
            AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray;
            int length;
            com.google.common.cache.b<K, V> bVar2;
            com.google.common.cache.b<K, V> next;
            lock();
            try {
                atomicReferenceArray = this.table;
                length = (atomicReferenceArray.length() - 1) & i;
                bVar2 = atomicReferenceArray.get(length);
                next = bVar2;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (next != null) {
                if (next == bVar) {
                    this.modCount++;
                    segment = this;
                    com.google.common.cache.b<K, V> bVarRemoveValueFromChain = segment.removeValueFromChain(bVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                    int i2 = segment.count - 1;
                    atomicReferenceArray.set(length, bVarRemoveValueFromChain);
                    segment.count = i2;
                    segment.unlock();
                    segment.postWriteCleanup();
                    return true;
                }
                segment = this;
                int i3 = i;
                try {
                    next = next.getNext();
                    this = segment;
                    i = i3;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.postWriteCleanup();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.postWriteCleanup();
            return false;
        }

        public boolean reclaimValue(K k, int i, s<K, V> sVar) throws Throwable {
            Segment<K, V> segment;
            AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray;
            int length;
            com.google.common.cache.b<K, V> bVar;
            com.google.common.cache.b<K, V> next;
            lock();
            try {
                atomicReferenceArray = this.table;
                length = (atomicReferenceArray.length() - 1) & i;
                bVar = atomicReferenceArray.get(length);
                next = bVar;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (next != null) {
                K key = next.getKey();
                if (next.getHash() == i && key != null && this.map.m.equivalent(k, key)) {
                    if (next.getValueReference() != sVar) {
                        Segment<K, V> segment2 = this;
                        segment2.unlock();
                        if (!segment2.isHeldByCurrentThread()) {
                            segment2.postWriteCleanup();
                        }
                        return false;
                    }
                    this.modCount++;
                    segment = this;
                    com.google.common.cache.b<K, V> bVarRemoveValueFromChain = segment.removeValueFromChain(bVar, next, key, i, sVar.get(), sVar, RemovalCause.COLLECTED);
                    int i2 = segment.count - 1;
                    atomicReferenceArray.set(length, bVarRemoveValueFromChain);
                    segment.count = i2;
                    segment.unlock();
                    if (!segment.isHeldByCurrentThread()) {
                        segment.postWriteCleanup();
                    }
                    return true;
                }
                segment = this;
                int i3 = i;
                s<K, V> sVar2 = sVar;
                try {
                    next = next.getNext();
                    this = segment;
                    i = i3;
                    sVar = sVar2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                if (segment.isHeldByCurrentThread()) {
                    throw th3;
                }
                segment.postWriteCleanup();
                throw th3;
            }
            Segment<K, V> segment3 = this;
            segment3.unlock();
            if (!segment3.isHeldByCurrentThread()) {
                segment3.postWriteCleanup();
            }
            return false;
        }

        public void recordLockedRead(com.google.common.cache.b<K, V> bVar, long j) {
            if (this.map.B()) {
                bVar.setAccessTime(j);
            }
            this.accessQueue.add(bVar);
        }

        public void recordRead(com.google.common.cache.b<K, V> bVar, long j) {
            if (this.map.B()) {
                bVar.setAccessTime(j);
            }
            this.recencyQueue.add(bVar);
        }

        public void recordWrite(com.google.common.cache.b<K, V> bVar, int i, long j) {
            drainRecencyQueue();
            this.totalWeight += i;
            if (this.map.B()) {
                bVar.setAccessTime(j);
            }
            if (this.map.D()) {
                bVar.setWriteTime(j);
            }
            this.accessQueue.add(bVar);
            this.writeQueue.add(bVar);
        }

        public V refresh(K k, int i, CacheLoader<? super K, V> cacheLoader, boolean z) {
            k<K, V> kVarInsertLoadingValueReference = insertLoadingValueReference(k, i, z);
            if (kVarInsertLoadingValueReference == null) {
                return null;
            }
            dwa<V> dwaVarLoadAsync = loadAsync(k, i, kVarInsertLoadingValueReference, cacheLoader);
            if (dwaVarLoadAsync.isDone()) {
                try {
                    return (V) a0o.a(dwaVarLoadAsync);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.getValueReference();
            r8 = r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r8 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r12 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r12 = r0;
            r3 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r9.isActive() == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            r12 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            r11.modCount++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            r3 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            r11 = r3.removeValueFromChain(r4, r5, r6, r13, r8, r9, r10);
            r12 = r3.count - 1;
            r0.set(r1, r11);
            r3.count = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
        
            r3.unlock();
            r3.postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        
            return r8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public V remove(Object obj, int i) throws Throwable {
            Segment<K, V> segment;
            com.google.common.cache.b<K, V> next;
            lock();
            try {
                preWriteCleanup(this.map.x.a());
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                next = bVar;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (true) {
                if (next == null) {
                    break;
                }
                K key = next.getKey();
                if (next.getHash() == i && key != null && this.map.m.equivalent(obj, key)) {
                    break;
                }
                segment = this;
                int i2 = i;
                try {
                    next = next.getNext();
                    this = segment;
                    i = i2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.postWriteCleanup();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.postWriteCleanup();
            return null;
        }

        public void removeCollectedEntry(com.google.common.cache.b<K, V> bVar) {
            enqueueNotification(bVar.getKey(), bVar.getHash(), bVar.getValueReference().get(), bVar.getValueReference().getWeight(), RemovalCause.COLLECTED);
            this.writeQueue.remove(bVar);
            this.accessQueue.remove(bVar);
        }

        public boolean removeEntry(com.google.common.cache.b<K, V> bVar, int i, RemovalCause removalCause) {
            AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            com.google.common.cache.b<K, V> bVar2 = atomicReferenceArray.get(length);
            for (com.google.common.cache.b<K, V> next = bVar2; next != null; next = next.getNext()) {
                if (next == bVar) {
                    this.modCount++;
                    com.google.common.cache.b<K, V> bVarRemoveValueFromChain = removeValueFromChain(bVar2, next, next.getKey(), i, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, bVarRemoveValueFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        public com.google.common.cache.b<K, V> removeEntryFromChain(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2) {
            int i = this.count;
            com.google.common.cache.b<K, V> next = bVar2.getNext();
            while (bVar != bVar2) {
                com.google.common.cache.b<K, V> bVarCopyEntry = copyEntry(bVar, next);
                if (bVarCopyEntry != null) {
                    next = bVarCopyEntry;
                } else {
                    removeCollectedEntry(bVar);
                    i--;
                }
                bVar = bVar.getNext();
            }
            this.count = i;
            return next;
        }

        public boolean removeLoadingValue(K k, int i, k<K, V> kVar) {
            lock();
            try {
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> next = bVar;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() != i || key == null || !this.map.m.equivalent(k, key)) {
                        next = next.getNext();
                    } else if (next.getValueReference() == kVar) {
                        if (kVar.isActive()) {
                            next.setValueReference(kVar.g());
                        } else {
                            atomicReferenceArray.set(length, removeEntryFromChain(bVar, next));
                        }
                        unlock();
                        postWriteCleanup();
                        return true;
                    }
                }
                unlock();
                postWriteCleanup();
                return false;
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }

        public com.google.common.cache.b<K, V> removeValueFromChain(com.google.common.cache.b<K, V> bVar, com.google.common.cache.b<K, V> bVar2, K k, int i, V v, s<K, V> sVar, RemovalCause removalCause) {
            enqueueNotification(k, i, v, sVar.getWeight(), removalCause);
            this.writeQueue.remove(bVar2);
            this.accessQueue.remove(bVar2);
            if (!sVar.isLoading()) {
                return removeEntryFromChain(bVar, bVar2);
            }
            sVar.a(null);
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean replace(K k, int i, V v, V v2) {
            int i2 = i;
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = i2 & (atomicReferenceArray.length() - 1);
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> next = bVar;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    com.google.common.cache.b<K, V> bVar2 = next;
                    K key = bVar2.getKey();
                    if (bVar2.getHash() == i2 && key != null && this.map.m.equivalent(k, key)) {
                        long j = jA;
                        s<K, V> valueReference = bVar2.getValueReference();
                        V v3 = valueReference.get();
                        if (v3 == null) {
                            if (valueReference.isActive()) {
                                this.modCount++;
                                com.google.common.cache.b<K, V> bVarRemoveValueFromChain = removeValueFromChain(bVar, bVar2, key, i2, v3, valueReference, RemovalCause.COLLECTED);
                                int i3 = this.count - 1;
                                atomicReferenceArray.set(length, bVarRemoveValueFromChain);
                                this.count = i3;
                            }
                        } else {
                            if (this.map.n.equivalent(v, v3)) {
                                this.modCount++;
                                enqueueNotification(k, i, v3, valueReference.getWeight(), RemovalCause.REPLACED);
                                setValue(bVar2, k, v2, j);
                                evictEntries(bVar2);
                                return true;
                            }
                            recordLockedRead(bVar2, j);
                        }
                    } else {
                        com.google.common.cache.b<K, V> bVar3 = bVar;
                        long j2 = jA;
                        next = bVar2.getNext();
                        bVar = bVar3;
                        i2 = i;
                        jA = j2;
                    }
                }
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        public void runLockedCleanup(long j) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(j);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void runUnlockedCleanup() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.map.y();
        }

        public V scheduleRefresh(com.google.common.cache.b<K, V> bVar, K k, int i, V v, long j, CacheLoader<? super K, V> cacheLoader) {
            V vRefresh;
            return (!this.map.F() || j - bVar.getWriteTime() <= this.map.u || bVar.getValueReference().isLoading() || (vRefresh = refresh(k, i, cacheLoader, true)) == null) ? v : vRefresh;
        }

        public void setValue(com.google.common.cache.b<K, V> bVar, K k, V v, long j) {
            s<K, V> valueReference = bVar.getValueReference();
            int iWeigh = this.map.r.weigh(k, v);
            jse.z(iWeigh >= 0, "Weights must be non-negative");
            bVar.setValueReference(this.map.p.referenceValue(this, bVar, v, iWeigh));
            recordWrite(bVar, iWeigh, j);
            valueReference.a(v);
        }

        public boolean storeLoadedValue(K k, int i, k<K, V> kVar, V v) {
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> next = bVar;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        com.google.common.cache.b<K, V> bVarNewEntry = newEntry(k, i, bVar);
                        setValue(bVarNewEntry, k, v, jA);
                        atomicReferenceArray.set(length, bVarNewEntry);
                        this.count = i2;
                        evictEntries(bVarNewEntry);
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.m.equivalent(k, key)) {
                        s<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (kVar != valueReference && (v2 != null || valueReference == LocalCache.F)) {
                            enqueueNotification(k, i, v, 0, RemovalCause.REPLACED);
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        this.modCount++;
                        if (kVar.isActive()) {
                            enqueueNotification(k, i, v2, kVar.getWeight(), v2 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i2--;
                        }
                        com.google.common.cache.b<K, V> bVar2 = next;
                        setValue(bVar2, k, v, jA);
                        this.count = i2;
                        evictEntries(bVar2);
                    } else {
                        next = next.getNext();
                    }
                }
                unlock();
                postWriteCleanup();
                return true;
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void tryExpireEntries(long j) {
            if (tryLock()) {
                try {
                    expireEntries(j);
                } finally {
                    unlock();
                }
            }
        }

        public V waitForLoadingValue(com.google.common.cache.b<K, V> bVar, K k, s<K, V> sVar) throws ExecutionException {
            if (!sVar.isLoading()) {
                throw new AssertionError();
            }
            jse.C(!Thread.holdsLock(bVar), "Recursive load of: %s", k);
            try {
                V vB = sVar.b();
                if (vB != null) {
                    recordRead(bVar, this.map.x.a());
                    return vB;
                }
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
            } finally {
                this.statsCounter.d(1);
            }
        }

        public V get(Object obj, int i) throws Throwable {
            Segment<K, V> segment;
            try {
                if (this.count != 0) {
                    long jA = this.map.x.a();
                    com.google.common.cache.b<K, V> liveEntry = getLiveEntry(obj, i, jA);
                    if (liveEntry == null) {
                        postReadCleanup();
                        return null;
                    }
                    V v = liveEntry.getValueReference().get();
                    try {
                        if (v != null) {
                            recordRead(liveEntry, jA);
                            V vScheduleRefresh = scheduleRefresh(liveEntry, liveEntry.getKey(), i, v, jA, this.map.A);
                            postReadCleanup();
                            return vScheduleRefresh;
                        }
                        segment = this;
                        segment.tryDrainReferenceQueues();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        postReadCleanup();
                        throw th2;
                    }
                } else {
                    segment = this;
                }
                segment.postReadCleanup();
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.map.n.equivalent(r15, r9) == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            r11 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            r13 = r0;
            r4 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r9 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        
            if (r10.isActive() == false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            r12.modCount++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            r4 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        
            r12 = r4.removeValueFromChain(r5, r6, r7, r14, r9, r10, r11);
            r13 = r4.count - 1;
            r0.set(r1, r12);
            r4.count = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r11 != com.google.common.cache.RemovalCause.EXPLICIT) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        
            r4.unlock();
            r4.postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean remove(Object obj, int i, Object obj2) throws Throwable {
            Segment<K, V> segment;
            com.google.common.cache.b<K, V> next;
            lock();
            try {
                preWriteCleanup(this.map.x.a());
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                boolean z = true;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                next = bVar;
            } catch (Throwable th) {
                th = th;
                segment = this;
            }
            while (true) {
                if (next == null) {
                    break;
                }
                K key = next.getKey();
                if (next.getHash() == i && key != null && this.map.m.equivalent(obj, key)) {
                    break;
                }
                segment = this;
                int i2 = i;
                try {
                    next = next.getNext();
                    this = segment;
                    i = i2;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                Throwable th3 = th;
                segment.unlock();
                segment.postWriteCleanup();
                throw th3;
            }
            Segment<K, V> segment2 = this;
            segment2.unlock();
            segment2.postWriteCleanup();
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public V replace(K k, int i, V v) {
            lock();
            try {
                long jA = this.map.x.a();
                preWriteCleanup(jA);
                AtomicReferenceArray<com.google.common.cache.b<K, V>> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                com.google.common.cache.b<K, V> bVar = atomicReferenceArray.get(length);
                com.google.common.cache.b<K, V> next = bVar;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    K key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.m.equivalent(k, key)) {
                        long j = jA;
                        s<K, V> valueReference = next.getValueReference();
                        V v2 = valueReference.get();
                        if (v2 == null) {
                            if (valueReference.isActive()) {
                                this.modCount++;
                                com.google.common.cache.b<K, V> bVarRemoveValueFromChain = removeValueFromChain(bVar, next, key, i, v2, valueReference, RemovalCause.COLLECTED);
                                int i2 = this.count - 1;
                                atomicReferenceArray.set(length, bVarRemoveValueFromChain);
                                this.count = i2;
                            }
                        } else {
                            com.google.common.cache.b<K, V> bVar2 = next;
                            this.modCount++;
                            enqueueNotification(k, i, v2, valueReference.getWeight(), RemovalCause.REPLACED);
                            setValue(bVar2, k, v, j);
                            evictEntries(bVar2);
                            unlock();
                            postWriteCleanup();
                            return v2;
                        }
                    } else {
                        com.google.common.cache.b<K, V> bVar3 = bVar;
                        long j2 = jA;
                        next = next.getNext();
                        bVar = bVar3;
                        jA = j2;
                    }
                }
            } finally {
                unlock();
                postWriteCleanup();
            }
        }
    }
}
