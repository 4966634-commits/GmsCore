package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import com.oplus.aiunit.vision.buc;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class a implements Comparable<a> {

    @NotNull
    public static final C0508a Companion = new C0508a(null);

    @NotNull
    public final buc i;
    public final int j;

    /* renamed from: com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a$a, reason: collision with other inner class name */
    public static final class C0508a {
        public C0508a() {
        }

        public /* synthetic */ C0508a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompare = Intrinsics.compare(this.j, other.j);
        if (iCompare != 0) {
            return iCompare;
        }
        throw null;
    }

    @NotNull
    public final buc c() {
        return this.i;
    }

    @Nullable
    public final a f() {
        throw null;
    }
}
