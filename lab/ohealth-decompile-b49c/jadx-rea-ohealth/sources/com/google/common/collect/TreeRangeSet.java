package com.google.common.collect;

import com.oplus.aiunit.vision.elf;
import com.oplus.aiunit.vision.gbe;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.m8;
import com.oplus.aiunit.vision.w48;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes4.dex */
public class TreeRangeSet<C extends Comparable<?>> extends m8<C> implements Serializable {
    private transient Set<Range<C>> asDescendingSetOfRanges;
    private transient Set<Range<C>> asRanges;
    private transient elf<C> complement;
    final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;

    public final class Complement extends TreeRangeSet<C> {
        public Complement() {
            super(new c(TreeRangeSet.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public void add(Range<C> range) {
            TreeRangeSet.this.remove(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.elf
        public elf<C> complement() {
            return TreeRangeSet.this;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public boolean contains(C c) {
            return !TreeRangeSet.this.contains(c);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public void remove(Range<C> range) {
            TreeRangeSet.this.add(range);
        }
    }

    public final class SubRangeSet extends TreeRangeSet<C> {
        private final Range<C> restriction;

        /* JADX WARN: Illegal instructions before constructor call */
        public SubRangeSet(Range<C> range) {
            super(new e(Range.all(), range, TreeRangeSet.this.rangesByLowerBound));
            this.restriction = range;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public void add(Range<C> range) {
            jse.n(this.restriction.encloses(range), "Cannot add range %s to subRangeSet(%s)", range, this.restriction);
            TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public void clear() {
            TreeRangeSet.this.remove(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public boolean contains(C c) {
            return this.restriction.contains(c) && TreeRangeSet.this.contains(c);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8, com.oplus.aiunit.vision.elf
        public boolean encloses(Range<C> range) {
            Range rangeRangeEnclosing;
            return (this.restriction.isEmpty() || !this.restriction.encloses(range) || (rangeRangeEnclosing = TreeRangeSet.this.rangeEnclosing(range)) == null || rangeRangeEnclosing.intersection(this.restriction).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public Range<C> rangeContaining(C c) {
            Range<C> rangeRangeContaining;
            if (this.restriction.contains(c) && (rangeRangeContaining = TreeRangeSet.this.rangeContaining(c)) != null) {
                return rangeRangeContaining.intersection(this.restriction);
            }
            return null;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.m8
        public void remove(Range<C> range) {
            if (range.isConnected(this.restriction)) {
                TreeRangeSet.this.remove(range.intersection(this.restriction));
            }
        }

        @Override // com.google.common.collect.TreeRangeSet, com.oplus.aiunit.vision.elf
        public elf<C> subRangeSet(Range<C> range) {
            return range.encloses(this.restriction) ? this : range.isConnected(this.restriction) ? new SubRangeSet(this.restriction.intersection(range)) : ImmutableRangeSet.of();
        }
    }

    public final class b extends w48<Range<C>> implements Set<Range<C>> {
        public final Collection<Range<C>> i;

        public b(Collection<Range<C>> collection) {
            this.i = collection;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.d(this);
        }

        @Override // com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public Collection<Range<C>> delegate() {
            return this.i;
        }
    }

    public static final class c<C extends Comparable<?>> extends com.google.common.collect.c<Cut<C>, Range<C>> {
        public final NavigableMap<Cut<C>, Range<C>> i;
        public final NavigableMap<Cut<C>, Range<C>> j;
        public final Range<Cut<C>> k;

        public class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public Cut<C> k;
            public final /* synthetic */ Cut l;
            public final /* synthetic */ gbe m;
            public final /* synthetic */ c n;

            public a(c cVar, Cut cut, gbe gbeVar) {
                this.l = cut;
                this.m = gbeVar;
                this.n = cVar;
                this.k = cut;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                Range rangeCreate;
                if (this.n.k.upperBound.isLessThan(this.k) || this.k == Cut.aboveAll()) {
                    return (Map.Entry) b();
                }
                if (this.m.hasNext()) {
                    Range range = (Range) this.m.next();
                    rangeCreate = Range.create(this.k, range.lowerBound);
                    this.k = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.k, Cut.aboveAll());
                    this.k = Cut.aboveAll();
                }
                return Maps.j(rangeCreate.lowerBound, rangeCreate);
            }
        }

        public class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public Cut<C> k;
            public final /* synthetic */ Cut l;
            public final /* synthetic */ gbe m;
            public final /* synthetic */ c n;

            public b(c cVar, Cut cut, gbe gbeVar) {
                this.l = cut;
                this.m = gbeVar;
                this.n = cVar;
                this.k = cut;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                if (this.k == Cut.belowAll()) {
                    return (Map.Entry) b();
                }
                if (this.m.hasNext()) {
                    Range range = (Range) this.m.next();
                    Range rangeCreate = Range.create(range.upperBound, this.k);
                    this.k = range.lowerBound;
                    if (this.n.k.lowerBound.isLessThan(rangeCreate.lowerBound)) {
                        return Maps.j(rangeCreate.lowerBound, rangeCreate);
                    }
                } else if (this.n.k.lowerBound.isLessThan(Cut.belowAll())) {
                    Range rangeCreate2 = Range.create(Cut.belowAll(), this.k);
                    this.k = Cut.belowAll();
                    return Maps.j(Cut.belowAll(), rangeCreate2);
                }
                return (Map.Entry) b();
            }
        }

        public c(NavigableMap<Cut<C>, Range<C>> navigableMap) {
            this(navigableMap, Range.all());
        }

        @Override // com.google.common.collect.Maps.l
        public Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            Collection<Range<C>> collectionValues;
            Cut cutBelowAll;
            if (this.k.hasLowerBound()) {
                collectionValues = this.j.tailMap((Cut) this.k.lowerEndpoint(), this.k.lowerBoundType() == BoundType.CLOSED).values();
            } else {
                collectionValues = this.j.values();
            }
            gbe gbeVarS = Iterators.s(collectionValues.iterator());
            if (this.k.contains(Cut.belowAll()) && (!gbeVarS.hasNext() || ((Range) gbeVarS.peek()).lowerBound != Cut.belowAll())) {
                cutBelowAll = Cut.belowAll();
            } else {
                if (!gbeVarS.hasNext()) {
                    return Iterators.h();
                }
                cutBelowAll = ((Range) gbeVarS.next()).upperBound;
            }
            return new a(this, cutBelowAll, gbeVarS);
        }

        @Override // com.google.common.collect.c
        public Iterator<Map.Entry<Cut<C>, Range<C>>> b() {
            Cut<C> cutHigherKey;
            gbe gbeVarS = Iterators.s(this.j.headMap(this.k.hasUpperBound() ? (Cut) this.k.upperEndpoint() : Cut.aboveAll(), this.k.hasUpperBound() && this.k.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
            if (gbeVarS.hasNext()) {
                cutHigherKey = ((Range) gbeVarS.peek()).upperBound == Cut.aboveAll() ? ((Range) gbeVarS.next()).lowerBound : this.i.higherKey(((Range) gbeVarS.peek()).upperBound);
            } else {
                if (!this.k.contains(Cut.belowAll()) || this.i.containsKey(Cut.belowAll())) {
                    return Iterators.h();
                }
                cutHigherKey = this.i.higherKey(Cut.belowAll());
            }
            return new b(this, (Cut) com.google.common.base.a.a(cutHigherKey, Cut.aboveAll()), gbeVarS);
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range<C> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    Map.Entry<Cut<C>, Range<C>> entryFirstEntry = tailMap(cut, true).firstEntry();
                    if (entryFirstEntry != null && entryFirstEntry.getKey().equals(cut)) {
                        return entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return g(Range.upTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return g(Range.range(cut, BoundType.forBoolean(z), cut2, BoundType.forBoolean(z2)));
        }

        public final NavigableMap<Cut<C>, Range<C>> g(Range<Cut<C>> range) {
            if (!this.k.isConnected(range)) {
                return ImmutableSortedMap.of();
            }
            return new c(this.i, range.intersection(this.k));
        }

        @Override // java.util.NavigableMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return g(Range.downTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.y(a());
        }

        public c(NavigableMap<Cut<C>, Range<C>> navigableMap, Range<Cut<C>> range) {
            this.i = navigableMap;
            this.j = new d(navigableMap);
            this.k = range;
        }
    }

    public static final class e<C extends Comparable<?>> extends com.google.common.collect.c<Cut<C>, Range<C>> {
        public final Range<Cut<C>> i;
        public final Range<C> j;
        public final NavigableMap<Cut<C>, Range<C>> k;
        public final NavigableMap<Cut<C>, Range<C>> l;

        public class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public final /* synthetic */ Iterator k;
            public final /* synthetic */ Cut l;
            public final /* synthetic */ e m;

            public a(e eVar, Iterator it, Cut cut) {
                this.k = it;
                this.l = cut;
                this.m = eVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                if (!this.k.hasNext()) {
                    return (Map.Entry) b();
                }
                Range range = (Range) this.k.next();
                if (this.l.isLessThan(range.lowerBound)) {
                    return (Map.Entry) b();
                }
                Range rangeIntersection = range.intersection(this.m.j);
                return Maps.j(rangeIntersection.lowerBound, rangeIntersection);
            }
        }

        public class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public final /* synthetic */ Iterator k;
            public final /* synthetic */ e l;

            public b(e eVar, Iterator it) {
                this.k = it;
                this.l = eVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                if (!this.k.hasNext()) {
                    return (Map.Entry) b();
                }
                Range range = (Range) this.k.next();
                if (this.l.j.lowerBound.compareTo((Cut) range.upperBound) >= 0) {
                    return (Map.Entry) b();
                }
                Range rangeIntersection = range.intersection(this.l.j);
                return this.l.i.contains(rangeIntersection.lowerBound) ? Maps.j(rangeIntersection.lowerBound, rangeIntersection) : (Map.Entry) b();
            }
        }

        private NavigableMap<Cut<C>, Range<C>> h(Range<Cut<C>> range) {
            return !range.isConnected(this.i) ? ImmutableSortedMap.of() : new e(this.i.intersection(range), this.j, this.k);
        }

        @Override // com.google.common.collect.Maps.l
        public Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            Iterator<Range<C>> it;
            if (!this.j.isEmpty() && !this.i.upperBound.isLessThan(this.j.lowerBound)) {
                if (this.i.lowerBound.isLessThan(this.j.lowerBound)) {
                    it = this.l.tailMap(this.j.lowerBound, false).values().iterator();
                } else {
                    it = this.k.tailMap((Cut) this.i.lowerBound.endpoint(), this.i.lowerBoundType() == BoundType.CLOSED).values().iterator();
                }
                return new a(this, it, (Cut) Ordering.natural().min(this.i.upperBound, Cut.belowValue(this.j.upperBound)));
            }
            return Iterators.h();
        }

        @Override // com.google.common.collect.c
        public Iterator<Map.Entry<Cut<C>, Range<C>>> b() {
            if (this.j.isEmpty()) {
                return Iterators.h();
            }
            Cut cut = (Cut) Ordering.natural().min(this.i.upperBound, Cut.belowValue(this.j.upperBound));
            return new b(this, this.k.headMap((Cut) cut.endpoint(), cut.typeAsUpperBound() == BoundType.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Range<C> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    if (this.i.contains(cut) && cut.compareTo((Cut) this.j.lowerBound) >= 0 && cut.compareTo((Cut) this.j.upperBound) < 0) {
                        if (cut.equals(this.j.lowerBound)) {
                            Range range = (Range) Maps.M(this.k.floorEntry(cut));
                            if (range != null && range.upperBound.compareTo((Cut) this.j.lowerBound) > 0) {
                                return range.intersection(this.j);
                            }
                        } else {
                            Range<C> range2 = this.k.get(cut);
                            if (range2 != null) {
                                return range2.intersection(this.j);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return h(Range.upTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return h(Range.range(cut, BoundType.forBoolean(z), cut2, BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return h(Range.downTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.y(a());
        }

        public e(Range<Cut<C>> range, Range<C> range2, NavigableMap<Cut<C>, Range<C>> navigableMap) {
            this.i = (Range) jse.s(range);
            this.j = (Range) jse.s(range2);
            this.k = (NavigableMap) jse.s(navigableMap);
            this.l = new d(navigableMap);
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create() {
        return new TreeRangeSet<>(new TreeMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Range<C> rangeEnclosing(Range<C> range) {
        jse.s(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void replaceRangeWithSameLowerBound(Range<C> range) {
        if (range.isEmpty()) {
            this.rangesByLowerBound.remove(range.lowerBound);
        } else {
            this.rangesByLowerBound.put(range.lowerBound, range);
        }
    }

    @Override // com.oplus.aiunit.vision.m8
    public void add(Range<C> range) {
        jse.s(range);
        if (range.isEmpty()) {
            return;
        }
        Cut<C> cut = range.lowerBound;
        Cut<C> cut2 = range.upperBound;
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(cut);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) cut) >= 0) {
                if (value.upperBound.compareTo((Cut) cut2) >= 0) {
                    cut2 = value.upperBound;
                }
                cut = value.lowerBound;
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(cut2);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo((Cut) cut2) >= 0) {
                cut2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(cut, cut2).clear();
        replaceRangeWithSameLowerBound(Range.create(cut, cut2));
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ void addAll(elf elfVar) {
        super.addAll(elfVar);
    }

    public Set<Range<C>> asDescendingSetOfRanges() {
        Set<Range<C>> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = bVar;
        return bVar;
    }

    @Override // com.oplus.aiunit.vision.elf
    public Set<Range<C>> asRanges() {
        Set<Range<C>> set = this.asRanges;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.rangesByLowerBound.values());
        this.asRanges = bVar;
        return bVar;
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.oplus.aiunit.vision.elf
    public elf<C> complement() {
        elf<C> elfVar = this.complement;
        if (elfVar != null) {
            return elfVar;
        }
        Complement complement = new Complement();
        this.complement = complement;
        return complement;
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.oplus.aiunit.vision.m8, com.oplus.aiunit.vision.elf
    public boolean encloses(Range<C> range) {
        jse.s(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(range);
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ boolean enclosesAll(elf elfVar) {
        return super.enclosesAll(elfVar);
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.oplus.aiunit.vision.m8
    public boolean intersects(Range<C> range) {
        jse.s(range);
        Map.Entry<Cut<C>, Range<C>> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(range.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(range) || entryLowerEntry.getValue().intersection(range).isEmpty()) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.m8, com.oplus.aiunit.vision.elf
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.m8
    public Range<C> rangeContaining(C c2) {
        jse.s(c2);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(Cut.belowValue(c2));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(c2)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.oplus.aiunit.vision.m8
    public void remove(Range<C> range) {
        jse.s(range);
        if (range.isEmpty()) {
            return;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) range.lowerBound) >= 0) {
                if (range.hasUpperBound() && value.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(Range.create(range.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(Range.create(value.lowerBound, range.lowerBound));
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.upperBound);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (range.hasUpperBound() && value2.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(Range.create(range.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    @Override // com.oplus.aiunit.vision.m8, com.oplus.aiunit.vision.elf
    public /* bridge */ /* synthetic */ void removeAll(elf elfVar) {
        super.removeAll(elfVar);
    }

    public Range<C> span() {
        Map.Entry<Cut<C>, Range<C>> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<Cut<C>, Range<C>> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return Range.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    @Override // com.oplus.aiunit.vision.elf
    public elf<C> subRangeSet(Range<C> range) {
        return range.equals(Range.all()) ? this : new SubRangeSet(range);
    }

    private TreeRangeSet(NavigableMap<Cut<C>, Range<C>> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(elf<C> elfVar) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(elfVar);
        return treeRangeSetCreate;
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll(iterable);
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.oplus.aiunit.vision.m8
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll(iterable);
    }

    public static final class d<C extends Comparable<?>> extends com.google.common.collect.c<Cut<C>, Range<C>> {
        public final NavigableMap<Cut<C>, Range<C>> i;
        public final Range<Cut<C>> j;

        public class a extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public final /* synthetic */ Iterator k;
            public final /* synthetic */ d l;

            public a(d dVar, Iterator it) {
                this.k = it;
                this.l = dVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                if (!this.k.hasNext()) {
                    return (Map.Entry) b();
                }
                Range range = (Range) this.k.next();
                return this.l.j.upperBound.isLessThan(range.upperBound) ? (Map.Entry) b() : Maps.j(range.upperBound, range);
            }
        }

        public class b extends AbstractIterator<Map.Entry<Cut<C>, Range<C>>> {
            public final /* synthetic */ gbe k;
            public final /* synthetic */ d l;

            public b(d dVar, gbe gbeVar) {
                this.k = gbeVar;
                this.l = dVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Cut<C>, Range<C>> a() {
                if (!this.k.hasNext()) {
                    return (Map.Entry) b();
                }
                Range range = (Range) this.k.next();
                return this.l.j.lowerBound.isLessThan(range.upperBound) ? Maps.j(range.upperBound, range) : (Map.Entry) b();
            }
        }

        public d(NavigableMap<Cut<C>, Range<C>> navigableMap) {
            this.i = navigableMap;
            this.j = Range.all();
        }

        private NavigableMap<Cut<C>, Range<C>> g(Range<Cut<C>> range) {
            return range.isConnected(this.j) ? new d(this.i, range.intersection(this.j)) : ImmutableSortedMap.of();
        }

        @Override // com.google.common.collect.Maps.l
        public Iterator<Map.Entry<Cut<C>, Range<C>>> a() {
            Map.Entry<Cut<C>, Range<C>> entryLowerEntry;
            Iterator<Range<C>> it = (this.j.hasLowerBound() && (entryLowerEntry = this.i.lowerEntry((Cut) this.j.lowerEndpoint())) != null) ? this.j.lowerBound.isLessThan(entryLowerEntry.getValue().upperBound) ? this.i.tailMap(entryLowerEntry.getKey(), true).values().iterator() : this.i.tailMap((Cut) this.j.lowerEndpoint(), true).values().iterator() : this.i.values().iterator();
            return new a(this, it);
        }

        @Override // com.google.common.collect.c
        public Iterator<Map.Entry<Cut<C>, Range<C>>> b() {
            gbe gbeVarS = Iterators.s((this.j.hasUpperBound() ? this.i.headMap((Cut) this.j.upperEndpoint(), false).descendingMap().values() : this.i.descendingMap().values()).iterator());
            if (gbeVarS.hasNext() && this.j.upperBound.isLessThan(((Range) gbeVarS.peek()).upperBound)) {
                gbeVarS.next();
            }
            return new b(this, gbeVarS);
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<C>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range<C> get(Object obj) {
            Map.Entry<Cut<C>, Range<C>> entryLowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut<C> cut = (Cut) obj;
                    if (this.j.contains(cut) && (entryLowerEntry = this.i.lowerEntry(cut)) != null && entryLowerEntry.getValue().upperBound.equals(cut)) {
                        return entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> cut, boolean z) {
            return g(Range.upTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> cut, boolean z, Cut<C> cut2, boolean z2) {
            return g(Range.range(cut, BoundType.forBoolean(z), cut2, BoundType.forBoolean(z2)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> cut, boolean z) {
            return g(Range.downTo(cut, BoundType.forBoolean(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.j.equals(Range.all()) ? this.i.isEmpty() : !a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.j.equals(Range.all()) ? this.i.size() : Iterators.y(a());
        }

        public d(NavigableMap<Cut<C>, Range<C>> navigableMap, Range<Cut<C>> range) {
            this.i = navigableMap;
            this.j = range;
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> iterable) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(iterable);
        return treeRangeSetCreate;
    }
}
