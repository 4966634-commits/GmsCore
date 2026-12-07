package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001b\u0010\u0004¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/w58;", "Lcom/oplus/aiunit/vision/yhn;", "delegate", "<init>", "(Lcom/oplus/aiunit/vision/yhn;)V", "b", "(Lcom/oplus/aiunit/vision/yhn;)Lcom/oplus/aiunit/vision/w58;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", DBHealthIndicatorDetail.UNIT, "(JLjava/util/concurrent/TimeUnit;)Lcom/oplus/aiunit/vision/yhn;", "timeoutNanos", "()J", "", "hasDeadline", "()Z", "deadlineNanoTime", "(J)Lcom/oplus/aiunit/vision/yhn;", "clearTimeout", "()Lcom/oplus/aiunit/vision/yhn;", "clearDeadline", "", "throwIfReached", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/yhn;", "setDelegate", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public class w58 extends yhn {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public yhn delegate;

    public w58(@NotNull yhn delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @JvmName(name = "delegate")
    @NotNull
    /* renamed from: a, reason: from getter */
    public final yhn getDelegate() {
        return this.delegate;
    }

    @NotNull
    public final w58 b(@NotNull yhn delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        return this;
    }

    @Override // com.oplus.aiunit.vision.yhn
    @NotNull
    public yhn clearDeadline() {
        return this.delegate.clearDeadline();
    }

    @Override // com.oplus.aiunit.vision.yhn
    @NotNull
    public yhn clearTimeout() {
        return this.delegate.clearTimeout();
    }

    @Override // com.oplus.aiunit.vision.yhn
    public long deadlineNanoTime() {
        return this.delegate.deadlineNanoTime();
    }

    @Override // com.oplus.aiunit.vision.yhn
    /* renamed from: hasDeadline */
    public boolean getHasDeadline() {
        return this.delegate.getHasDeadline();
    }

    @Override // com.oplus.aiunit.vision.yhn
    public void throwIfReached() throws IOException {
        this.delegate.throwIfReached();
    }

    @Override // com.oplus.aiunit.vision.yhn
    @NotNull
    public yhn timeout(long timeout, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.delegate.timeout(timeout, unit);
    }

    @Override // com.oplus.aiunit.vision.yhn
    /* renamed from: timeoutNanos */
    public long getTimeoutNanos() {
        return this.delegate.getTimeoutNanos();
    }

    @Override // com.oplus.aiunit.vision.yhn
    @NotNull
    public yhn deadlineNanoTime(long deadlineNanoTime) {
        return this.delegate.deadlineNanoTime(deadlineNanoTime);
    }
}
