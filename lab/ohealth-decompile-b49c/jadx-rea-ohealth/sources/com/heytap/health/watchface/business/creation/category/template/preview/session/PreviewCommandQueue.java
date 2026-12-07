package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ3\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00072\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "", "isSurfaceReady", "", "currentGeneration", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "g", "d", "generation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "e", "(ILkotlin/jvm/functions/Function1;)V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/collections/ArrayDeque;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue$a;", "Lkotlin/collections/ArrayDeque;", "pending", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "flushJob", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PreviewCommandQueue {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isSurfaceReady;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> currentGeneration;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<Command> pending;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Job flushJob;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR-\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue$a;", "", "", "generation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue$a, reason: from toString */
    public static final /* data */ class Command {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int generation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<Continuation<? super Unit>, Object> block;

        /* JADX WARN: Multi-variable type inference failed */
        public Command(int i, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.generation = i;
            this.block = block;
        }

        @NotNull
        public final Function1<Continuation<? super Unit>, Object> a() {
            return this.block;
        }

        /* renamed from: b, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Command)) {
                return false;
            }
            Command command = (Command) other;
            return this.generation == command.generation && Intrinsics.areEqual(this.block, command.block);
        }

        public int hashCode() {
            return (Integer.hashCode(this.generation) * 31) + this.block.hashCode();
        }

        @NotNull
        public String toString() {
            return "Command(generation=" + this.generation + ", block=" + this.block + ")";
        }
    }

    public PreviewCommandQueue(@NotNull CoroutineScope scope, @NotNull Function0<Boolean> isSurfaceReady, @NotNull Function0<Integer> currentGeneration) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(isSurfaceReady, "isSurfaceReady");
        Intrinsics.checkNotNullParameter(currentGeneration, "currentGeneration");
        this.scope = scope;
        this.isSurfaceReady = isSurfaceReady;
        this.currentGeneration = currentGeneration;
        this.pending = new ArrayDeque<>();
    }

    public final void d() {
        Job job = this.flushJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.flushJob = null;
        this.pending.clear();
    }

    public final void e(int generation, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.isSurfaceReady.invoke().booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new PreviewCommandQueue$enqueue$1(generation, this, block, null), 3, null);
        } else {
            this.pending.addLast(new Command(generation, block));
        }
    }

    public final void f() {
        if (this.isSurfaceReady.invoke().booleanValue()) {
            Job job = this.flushJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.flushJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new PreviewCommandQueue$flush$1(this, null), 3, null);
        }
    }

    public final void g() {
        Job job = this.flushJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.flushJob = null;
    }

    public final void h() {
        f();
    }
}
