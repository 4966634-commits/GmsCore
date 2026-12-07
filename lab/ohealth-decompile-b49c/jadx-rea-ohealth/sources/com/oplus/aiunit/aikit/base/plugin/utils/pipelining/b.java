package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public final class b implements AutoCloseable {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final AtomicBoolean i;

    @NotNull
    public final Channel<Unit> j;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Object S(com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a aVar, Continuation<? super Unit> continuation) {
        throw null;
    }

    public final Object T(Continuation<? super com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a> continuation) {
        throw null;
    }
}
