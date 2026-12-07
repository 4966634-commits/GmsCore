package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.core.util.Predicate;
import java.util.Objects;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes5.dex */
public interface Predicate<T> {
    static /* synthetic */ boolean a(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    static /* synthetic */ boolean b(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) && predicate2.test(obj);
    }

    static /* synthetic */ boolean d(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) || predicate2.test(obj);
    }

    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> isEqual(@SuppressLint({"MissingNullability"}) final Object obj) {
        return obj == null ? new Predicate() { // from class: com.oplus.aiunit.vision.rse
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return Objects.isNull(obj2);
            }
        } : new Predicate() { // from class: com.oplus.aiunit.vision.sse
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> not(@SuppressLint({"MissingNullability"}) Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> and(@SuppressLint({"MissingNullability"}) final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: com.oplus.aiunit.vision.tse
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.b(this.a, predicate, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> negate() {
        return new Predicate() { // from class: com.oplus.aiunit.vision.use
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.a(this.a, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> or(@SuppressLint({"MissingNullability"}) final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: com.oplus.aiunit.vision.qse
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.d(this.a, predicate, obj);
            }
        };
    }

    boolean test(T t);
}
