package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.qi3;
import com.oplus.aiunit.vision.wse;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class Predicates {

    public static class AndPredicate<T> implements wse<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends wse<? super T>> components;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (!this.components.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.j("and", this.components);
        }

        private AndPredicate(List<? extends wse<? super T>> list) {
            this.components = list;
        }
    }

    public static class CompositionPredicate<A, B> implements wse<A>, Serializable {
        private static final long serialVersionUID = 0;
        final f98<A, ? extends B> f;
        final wse<B> p;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(A a) {
            return this.p.apply(this.f.apply(a));
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof CompositionPredicate) {
                CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
                if (this.f.equals(compositionPredicate.f) && this.p.equals(compositionPredicate.p)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.p.hashCode() ^ this.f.hashCode();
        }

        public String toString() {
            return this.p + "(" + this.f + ")";
        }

        private CompositionPredicate(wse<B> wseVar, f98<A, ? extends B> f98Var) {
            this.p = (wse) jse.s(wseVar);
            this.f = (f98) jse.s(f98Var);
        }
    }

    public static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        public ContainsPatternFromStringPredicate(String str) {
            super(b.a(str));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            return "Predicates.containsPattern(" + this.pattern.pattern() + ")";
        }
    }

    public static class ContainsPatternPredicate implements wse<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;
        final qi3 pattern;

        public ContainsPatternPredicate(qi3 qi3Var) {
            this.pattern = (qi3) jse.s(qi3Var);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof ContainsPatternPredicate) {
                ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
                if (jcd.a(this.pattern.pattern(), containsPatternPredicate.pattern.pattern()) && this.pattern.flags() == containsPatternPredicate.pattern.flags()) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return jcd.b(this.pattern.pattern(), Integer.valueOf(this.pattern.flags()));
        }

        public String toString() {
            return "Predicates.contains(" + com.google.common.base.a.c(this.pattern).d("pattern", this.pattern.pattern()).b("pattern.flags", this.pattern.flags()).toString() + ")";
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(CharSequence charSequence) {
            return this.pattern.matcher(charSequence).a();
        }
    }

    public static class InPredicate<T> implements wse<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(T t) {
            try {
                return this.target.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.target + ")";
        }

        private InPredicate(Collection<?> collection) {
            this.target = (Collection) jse.s(collection);
        }
    }

    public static class InstanceOfPredicate<T> implements wse<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(T t) {
            return this.clazz.isInstance(t);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.clazz == ((InstanceOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.clazz.getName() + ")";
        }

        private InstanceOfPredicate(Class<?> cls) {
            this.clazz = (Class) jse.s(cls);
        }
    }

    public static class IsEqualToPredicate implements wse<Object>, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(Object obj) {
            return this.target.equals(obj);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.target + ")";
        }

        public <T> wse<T> withNarrowedType() {
            return this;
        }

        private IsEqualToPredicate(Object obj) {
            this.target = obj;
        }
    }

    public static class NotPredicate<T> implements wse<T>, Serializable {
        private static final long serialVersionUID = 0;
        final wse<T> predicate;

        public NotPredicate(wse<T> wseVar) {
            this.predicate = (wse) jse.s(wseVar);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(T t) {
            return !this.predicate.apply(t);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.predicate + ")";
        }
    }

    public enum ObjectPredicate implements wse<Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.oplus.aiunit.vision.wse
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.oplus.aiunit.vision.wse
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.oplus.aiunit.vision.wse
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.oplus.aiunit.vision.wse
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        @Override // com.oplus.aiunit.vision.wse
        public abstract /* synthetic */ boolean apply(Object obj);

        public <T> wse<T> withNarrowedType() {
            return this;
        }
    }

    public static class OrPredicate<T> implements wse<T>, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends wse<? super T>> components;

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (this.components.get(i).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            if (obj instanceof OrPredicate) {
                return this.components.equals(((OrPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.j("or", this.components);
        }

        private OrPredicate(List<? extends wse<? super T>> list) {
            this.components = list;
        }
    }

    public static class SubtypeOfPredicate implements wse<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.oplus.aiunit.vision.wse
        public boolean equals(Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.clazz == ((SubtypeOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.clazz.getName() + ")";
        }

        private SubtypeOfPredicate(Class<?> cls) {
            this.clazz = (Class) jse.s(cls);
        }

        @Override // com.oplus.aiunit.vision.wse
        public boolean apply(Class<?> cls) {
            return this.clazz.isAssignableFrom(cls);
        }
    }

    public static <T> wse<T> b() {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static <T> wse<T> c(wse<? super T> wseVar, wse<? super T> wseVar2) {
        return new AndPredicate(d((wse) jse.s(wseVar), (wse) jse.s(wseVar2)));
    }

    public static <T> List<wse<? super T>> d(wse<? super T> wseVar, wse<? super T> wseVar2) {
        return Arrays.asList(wseVar, wseVar2);
    }

    public static <A, B> wse<A> e(wse<B> wseVar, f98<A, ? extends B> f98Var) {
        return new CompositionPredicate(wseVar, f98Var);
    }

    public static <T> wse<T> f(T t) {
        return t == null ? h() : new IsEqualToPredicate(t).withNarrowedType();
    }

    public static <T> wse<T> g(Collection<? extends T> collection) {
        return new InPredicate(collection);
    }

    public static <T> wse<T> h() {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static <T> wse<T> i(wse<T> wseVar) {
        return new NotPredicate(wseVar);
    }

    public static String j(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
