package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.m;
import com.google.common.primitives.Ints;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.gha;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.y2d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes4.dex */
public final class TreeMultiset<E> extends com.google.common.collect.d<E> implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient e<E> header;
    private final transient GeneralRange<E> range;
    private final transient f<e<E>> rootReference;

    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(e<?> eVar) {
                return eVar.b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(e<?> eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return eVar.d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(e<?> eVar) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(e<?> eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return eVar.c;
            }
        };

        public abstract int nodeAggregate(e<?> eVar);

        public abstract long treeAggregate(e<?> eVar);

        /* synthetic */ Aggregate(a aVar) {
            this();
        }
    }

    public class a extends Multisets.b<E> {
        public final /* synthetic */ e i;
        public final /* synthetic */ TreeMultiset j;

        public a(TreeMultiset treeMultiset, e eVar) {
            this.i = eVar;
            this.j = treeMultiset;
        }

        @Override // com.google.common.collect.m.a
        public int getCount() {
            int iW = this.i.w();
            return iW == 0 ? this.j.count(getElement()) : iW;
        }

        @Override // com.google.common.collect.m.a
        public E getElement() {
            return (E) this.i.x();
        }
    }

    public class b implements Iterator<m.a<E>> {
        public e<E> i;
        public m.a<E> j;

        public b() {
            this.i = TreeMultiset.this.firstNode();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            TreeMultiset treeMultiset = TreeMultiset.this;
            e<E> eVar = this.i;
            Objects.requireNonNull(eVar);
            m.a<E> aVarWrapEntry = treeMultiset.wrapEntry(eVar);
            this.j = aVarWrapEntry;
            if (this.i.L() == TreeMultiset.this.header) {
                this.i = null;
                return aVarWrapEntry;
            }
            this.i = this.i.L();
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.i == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooHigh(this.i.x())) {
                return true;
            }
            this.i = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            jse.z(this.j != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.j.getElement(), 0);
            this.j = null;
        }
    }

    public class c implements Iterator<m.a<E>> {
        public e<E> i;
        public m.a<E> j = null;

        public c() {
            this.i = TreeMultiset.this.lastNode();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.i);
            m.a<E> aVarWrapEntry = TreeMultiset.this.wrapEntry(this.i);
            this.j = aVarWrapEntry;
            if (this.i.z() == TreeMultiset.this.header) {
                this.i = null;
                return aVarWrapEntry;
            }
            this.i = this.i.z();
            return aVarWrapEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.i == null) {
                return false;
            }
            if (!TreeMultiset.this.range.tooLow(this.i.x())) {
                return true;
            }
            this.i = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            jse.z(this.j != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.j.getElement(), 0);
            this.j = null;
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class f<T> {
        public T a;

        public f() {
        }

        public void a(T t, T t2) {
            if (this.a != t) {
                throw new ConcurrentModificationException();
            }
            this.a = t2;
        }

        public void b() {
            this.a = null;
        }

        public T c() {
            return this.a;
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public TreeMultiset(f<e<E>> fVar, GeneralRange<E> generalRange, e<E> eVar) {
        super(generalRange.comparator());
        this.rootReference = fVar;
        this.range = generalRange;
        this.header = eVar;
    }

    private long aggregateAboveRange(Aggregate aggregate, e<E> eVar) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(y2d.a(this.range.getUpperEndpoint()), eVar.x());
        if (iCompare > 0) {
            return aggregateAboveRange(aggregate, eVar.g);
        }
        if (iCompare == 0) {
            int i = d.a[this.range.getUpperBoundType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.treeAggregate(eVar.g);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(eVar);
            jAggregateAboveRange = aggregate.treeAggregate(eVar.g);
        } else {
            jTreeAggregate = aggregate.treeAggregate(eVar.g) + aggregate.nodeAggregate(eVar);
            jAggregateAboveRange = aggregateAboveRange(aggregate, eVar.f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, e<E> eVar) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(y2d.a(this.range.getLowerEndpoint()), eVar.x());
        if (iCompare < 0) {
            return aggregateBelowRange(aggregate, eVar.f);
        }
        if (iCompare == 0) {
            int i = d.a[this.range.getLowerBoundType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggregate.treeAggregate(eVar.f);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(eVar);
            jAggregateBelowRange = aggregate.treeAggregate(eVar.f);
        } else {
            jTreeAggregate = aggregate.treeAggregate(eVar.f) + aggregate.nodeAggregate(eVar);
            jAggregateBelowRange = aggregateBelowRange(aggregate, eVar.g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        e<E> eVarC = this.rootReference.c();
        long jTreeAggregate = aggregate.treeAggregate(eVarC);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggregate, eVarC);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggregate, eVarC) : jTreeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(Ordering.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e<E> firstNode() {
        e<E> eVarL;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            Object objA = y2d.a(this.range.getLowerEndpoint());
            eVarL = eVarC.s(comparator(), objA);
            if (eVarL == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(objA, eVarL.x()) == 0) {
                eVarL = eVarL.L();
            }
        } else {
            eVarL = this.header.L();
        }
        if (eVarL == this.header || !this.range.contains(eVarL.x())) {
            return null;
        }
        return eVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e<E> lastNode() {
        e<E> eVarZ;
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            Object objA = y2d.a(this.range.getUpperEndpoint());
            eVarZ = eVarC.v(comparator(), objA);
            if (eVarZ == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(objA, eVarZ.x()) == 0) {
                eVarZ = eVarZ.z();
            }
        } else {
            eVarZ = this.header.z();
        }
        if (eVarZ == this.header || !this.range.contains(eVarZ.x())) {
            return null;
        }
        return eVarZ;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        q.a(com.google.common.collect.d.class, "comparator").b(this, comparator);
        q.a(TreeMultiset.class, "range").b(this, GeneralRange.all(comparator));
        q.a(TreeMultiset.class, "rootReference").b(this, new f(null));
        e eVar = new e();
        q.a(TreeMultiset.class, "header").b(this, eVar);
        successor(eVar, eVar);
        q.f(this, objectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> eVar, e<T> eVar2) {
        eVar.i = eVar2;
        eVar2.h = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m.a<E> wrapEntry(e<E> eVar) {
        return new a(this, eVar);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        q.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public int add(E e2, int i) {
        cf3.b(i, "occurrences");
        if (i == 0) {
            return count(e2);
        }
        jse.d(this.range.contains(e2));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.o(comparator(), e2, i, iArr));
            return iArr[0];
        }
        comparator().compare(e2, e2);
        e<E> eVar = new e<>(e2, i);
        e<E> eVar2 = this.header;
        successor(eVar2, eVar, eVar2);
        this.rootReference.a(eVarC, eVar);
        return 0;
    }

    @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            Iterators.d(entryIterator());
            return;
        }
        e<E> eVarL = this.header.L();
        while (true) {
            e<E> eVar = this.header;
            if (eVarL == eVar) {
                successor(eVar, eVar);
                this.rootReference.b();
                return;
            }
            e<E> eVarL2 = eVarL.L();
            eVarL.b = 0;
            eVarL.f = null;
            eVarL.g = null;
            eVarL.h = null;
            eVarL.i = null;
            eVarL = eVarL2;
        }
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s, com.oplus.aiunit.vision.rtj
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.m
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.m
    public int count(Object obj) {
        try {
            e<E> eVarC = this.rootReference.c();
            if (this.range.contains(obj) && eVarC != null) {
                return eVarC.t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.d
    public Iterator<m.a<E>> descendingEntryIterator() {
        return new c();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ s descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.b
    public int distinctElements() {
        return Ints.m(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.b
    public Iterator<E> elementIterator() {
        return Multisets.e(entryIterator());
    }

    @Override // com.google.common.collect.d, com.google.common.collect.b, com.google.common.collect.m
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.b
    public Iterator<m.a<E>> entryIterator() {
        return new b();
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ m.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.s
    public s<E> headMultiset(E e2, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e2, boundType)), this.header);
    }

    @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.m
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ m.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ m.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ m.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public int remove(Object obj, int i) {
        cf3.b(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        e<E> eVarC = this.rootReference.c();
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj) && eVarC != null) {
                this.rootReference.a(eVarC, eVarC.E(comparator(), obj, i, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public int setCount(E e2, int i) {
        cf3.b(i, DataCollection.COUNT);
        if (!this.range.contains(e2)) {
            jse.d(i == 0);
            return 0;
        }
        e<E> eVarC = this.rootReference.c();
        if (eVarC == null) {
            if (i > 0) {
                add(e2, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.a(eVarC, eVarC.K(comparator(), e2, i, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.m
    public int size() {
        return Ints.m(aggregateForEntries(Aggregate.SIZE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.s
    public /* bridge */ /* synthetic */ s subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.s
    public s<E> tailMultiset(E e2, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e2, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(Ordering.natural()) : new TreeMultiset<>(comparator);
    }

    public static int distinctElements(e<?> eVar) {
        if (eVar == null) {
            return 0;
        }
        return eVar.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(e<T> eVar, e<T> eVar2, e<T> eVar3) {
        successor(eVar, eVar2);
        successor(eVar2, eVar3);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        gha.a(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        e<E> eVar = new e<>();
        this.header = eVar;
        successor(eVar, eVar);
        this.rootReference = new f<>(null);
    }

    public static final class e<E> {
        public final E a;
        public int b;
        public int c;
        public long d;
        public int e;
        public e<E> f;
        public e<E> g;
        public e<E> h;
        public e<E> i;

        public e(E e, int i) {
            jse.d(i > 0);
            this.a = e;
            this.b = i;
            this.d = i;
            this.c = 1;
            this.e = 1;
            this.f = null;
            this.g = null;
        }

        public static long M(e<?> eVar) {
            if (eVar == null) {
                return 0L;
            }
            return eVar.d;
        }

        public static int y(e<?> eVar) {
            if (eVar == null) {
                return 0;
            }
            return eVar.e;
        }

        public final e<E> A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.g);
                if (this.g.r() > 0) {
                    this.g = this.g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f);
            if (this.f.r() < 0) {
                this.f = this.f.H();
            }
            return I();
        }

        public final void B() {
            D();
            C();
        }

        public final void C() {
            this.e = Math.max(y(this.f), y(this.g)) + 1;
        }

        public final void D() {
            this.c = TreeMultiset.distinctElements(this.f) + 1 + TreeMultiset.distinctElements(this.g);
            this.d = this.b + M(this.f) + M(this.g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e<E> E(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f = eVar.E(comparator, e, i, iArr);
                int i2 = iArr[0];
                if (i2 > 0) {
                    if (i >= i2) {
                        this.c--;
                        this.d -= i2;
                    } else {
                        this.d -= i;
                    }
                }
                return i2 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i3 = this.b;
                iArr[0] = i3;
                if (i >= i3) {
                    return u();
                }
                this.b = i3 - i;
                this.d -= i;
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.g = eVar2.E(comparator, e, i, iArr);
            int i4 = iArr[0];
            if (i4 > 0) {
                if (i >= i4) {
                    this.c--;
                    this.d -= i4;
                } else {
                    this.d -= i;
                }
            }
            return A();
        }

        public final e<E> F(e<E> eVar) {
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return this.f;
            }
            this.g = eVar2.F(eVar);
            this.c--;
            this.d -= eVar.b;
            return A();
        }

        public final e<E> G(e<E> eVar) {
            e<E> eVar2 = this.f;
            if (eVar2 == null) {
                return this.g;
            }
            this.f = eVar2.G(eVar);
            this.c--;
            this.d -= eVar.b;
            return A();
        }

        public final e<E> H() {
            jse.y(this.g != null);
            e<E> eVar = this.g;
            this.g = eVar.f;
            eVar.f = this;
            eVar.d = this.d;
            eVar.c = this.c;
            B();
            eVar.C();
            return eVar;
        }

        public final e<E> I() {
            jse.y(this.f != null);
            e<E> eVar = this.f;
            this.f = eVar.g;
            eVar.g = this;
            eVar.d = this.d;
            eVar.c = this.c;
            B();
            eVar.C();
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e<E> J(Comparator<? super E> comparator, E e, int i, int i2, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar != null) {
                    this.f = eVar.J(comparator, e, i, i2, iArr);
                    int i3 = iArr[0];
                    if (i3 == i) {
                        if (i2 == 0 && i3 != 0) {
                            this.c--;
                        } else if (i2 > 0 && i3 == 0) {
                            this.c++;
                        }
                        this.d += i2 - i3;
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    return p(e, i2);
                }
            } else if (iCompare > 0) {
                e<E> eVar2 = this.g;
                if (eVar2 != null) {
                    this.g = eVar2.J(comparator, e, i, i2, iArr);
                    int i4 = iArr[0];
                    if (i4 == i) {
                        if (i2 == 0 && i4 != 0) {
                            this.c--;
                        } else if (i2 > 0 && i4 == 0) {
                            this.c++;
                        }
                        this.d += i2 - i4;
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    return q(e, i2);
                }
            } else {
                int i5 = this.b;
                iArr[0] = i5;
                if (i == i5) {
                    if (i2 == 0) {
                        return u();
                    }
                    this.d += i2 - i5;
                    this.b = i2;
                }
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e<E> K(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return i > 0 ? p(e, i) : this;
                }
                this.f = eVar.K(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.d += i - iArr[0];
                return A();
            }
            if (iCompare <= 0) {
                iArr[0] = this.b;
                if (i == 0) {
                    return u();
                }
                this.d += i - r3;
                this.b = i;
                return this;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return i > 0 ? q(e, i) : this;
            }
            this.g = eVar2.K(comparator, e, i, iArr);
            if (i == 0 && iArr[0] != 0) {
                this.c--;
            } else if (i > 0 && iArr[0] == 0) {
                this.c++;
            }
            this.d += i - iArr[0];
            return A();
        }

        public final e<E> L() {
            e<E> eVar = this.i;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e<E> o(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return p(e, i);
                }
                int i2 = eVar.e;
                e<E> eVarO = eVar.o(comparator, e, i, iArr);
                this.f = eVarO;
                if (iArr[0] == 0) {
                    this.c++;
                }
                this.d += i;
                if (eVarO.e != i2) {
                    return A();
                }
            } else {
                if (iCompare <= 0) {
                    int i3 = this.b;
                    iArr[0] = i3;
                    long j = i;
                    jse.d(((long) i3) + j <= 2147483647L);
                    this.b += i;
                    this.d += j;
                    return this;
                }
                e<E> eVar2 = this.g;
                if (eVar2 == null) {
                    iArr[0] = 0;
                    return q(e, i);
                }
                int i4 = eVar2.e;
                e<E> eVarO2 = eVar2.o(comparator, e, i, iArr);
                this.g = eVarO2;
                if (iArr[0] == 0) {
                    this.c++;
                }
                this.d += i;
                if (eVarO2.e != i4) {
                    return A();
                }
            }
            return this;
        }

        public final e<E> p(E e, int i) {
            this.f = new e<>(e, i);
            TreeMultiset.successor(z(), this.f, this);
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += i;
            return this;
        }

        public final e<E> q(E e, int i) {
            e<E> eVar = new e<>(e, i);
            this.g = eVar;
            TreeMultiset.successor(this, eVar, L());
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += i;
            return this;
        }

        public final int r() {
            return y(this.f) - y(this.g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final e<E> s(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar != null) {
                    return (e) com.google.common.base.a.a(eVar.s(comparator, e), this);
                }
            } else if (iCompare != 0) {
                e<E> eVar2 = this.g;
                if (eVar2 == null) {
                    return null;
                }
                return eVar2.s(comparator, e);
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int t(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare < 0) {
                e<E> eVar = this.f;
                if (eVar == null) {
                    return 0;
                }
                return eVar.t(comparator, e);
            }
            if (iCompare <= 0) {
                return this.b;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return 0;
            }
            return eVar2.t(comparator, e);
        }

        public String toString() {
            return Multisets.g(x(), w()).toString();
        }

        public final e<E> u() {
            int i = this.b;
            this.b = 0;
            TreeMultiset.successor(z(), L());
            e<E> eVar = this.f;
            if (eVar == null) {
                return this.g;
            }
            e<E> eVar2 = this.g;
            if (eVar2 == null) {
                return eVar;
            }
            if (eVar.e >= eVar2.e) {
                e<E> eVarZ = z();
                eVarZ.f = this.f.F(eVarZ);
                eVarZ.g = this.g;
                eVarZ.c = this.c - 1;
                eVarZ.d = this.d - i;
                return eVarZ.A();
            }
            e<E> eVarL = L();
            eVarL.g = this.g.G(eVarL);
            eVarL.f = this.f;
            eVarL.c = this.c - 1;
            eVarL.d = this.d - i;
            return eVarL.A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final e<E> v(Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, x());
            if (iCompare > 0) {
                e<E> eVar = this.g;
                if (eVar != null) {
                    return (e) com.google.common.base.a.a(eVar.v(comparator, e), this);
                }
            } else if (iCompare != 0) {
                e<E> eVar2 = this.f;
                if (eVar2 == null) {
                    return null;
                }
                return eVar2.v(comparator, e);
            }
            return this;
        }

        public int w() {
            return this.b;
        }

        public E x() {
            return (E) y2d.a(this.a);
        }

        public final e<E> z() {
            e<E> eVar = this.h;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        public e() {
            this.a = null;
            this.b = 1;
        }
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public boolean setCount(E e2, int i, int i2) {
        cf3.b(i2, "newCount");
        cf3.b(i, "oldCount");
        jse.d(this.range.contains(e2));
        e<E> eVarC = this.rootReference.c();
        if (eVarC != null) {
            int[] iArr = new int[1];
            this.rootReference.a(eVarC, eVarC.J(comparator(), e2, i, i2, iArr));
            return iArr[0] == i;
        }
        if (i != 0) {
            return false;
        }
        if (i2 > 0) {
            add(e2, i2);
        }
        return true;
    }
}
