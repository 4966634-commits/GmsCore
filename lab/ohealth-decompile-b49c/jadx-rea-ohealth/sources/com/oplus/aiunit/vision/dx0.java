package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;

/* loaded from: classes9.dex */
public final class dx0<T> extends b07<T> {
    public final Integer a;
    public final T b;
    public final Priority c;
    public final l0f d;

    public dx0(@Nullable Integer num, T t, Priority priority, @Nullable l0f l0fVar) {
        this.a = num;
        if (t == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = t;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = priority;
        this.d = l0fVar;
    }

    @Override // com.oplus.aiunit.vision.b07
    @Nullable
    public Integer a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.b07
    public T b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.b07
    public Priority c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.b07
    @Nullable
    public l0f d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        l0f l0fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b07) {
            b07 b07Var = (b07) obj;
            Integer num = this.a;
            if (num != null ? num.equals(b07Var.a()) : b07Var.a() == null) {
                if (this.b.equals(b07Var.b()) && this.c.equals(b07Var.c()) && ((l0fVar = this.d) != null ? l0fVar.equals(b07Var.d()) : b07Var.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        l0f l0fVar = this.d;
        return iHashCode ^ (l0fVar != null ? l0fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}
