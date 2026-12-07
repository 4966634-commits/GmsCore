package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class bvc {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final CoroutineScope a;

    @NotNull
    public final Job b;

    @NotNull
    public final CancellableContinuation<Boolean> c;

    @NotNull
    public final AtomicBoolean d;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bvc(@NotNull CoroutineScope scope, @NotNull Job job, @NotNull CancellableContinuation<? super Boolean> continuation) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.a = scope;
        this.b = job;
        this.c = continuation;
        this.d = new AtomicBoolean(false);
    }
}
