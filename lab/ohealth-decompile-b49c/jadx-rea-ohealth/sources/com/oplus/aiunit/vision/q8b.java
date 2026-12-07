package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportNotifyManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/q8b;", "Lcom/oplus/aiunit/vision/k2k;", "Lcom/heytap/sports/cast/manager/SportNotifyManager;", "manager", "<init>", "(Lcom/heytap/sports/cast/manager/SportNotifyManager;)V", "Landroid/app/PendingIntent;", "intent", "", "d", "(Landroid/app/PendingIntent;)V", "", "isCourseFatBurn", "g", "(Z)V", "e", "()V", "Lcom/oplus/aiunit/vision/wok;", "snapshot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/wok;)V", "Lcom/oplus/aiunit/vision/c94;", "b", "()Lcom/oplus/aiunit/vision/c94;", "Lcom/heytap/sports/cast/manager/SportNotifyManager;", "Lcom/oplus/aiunit/vision/x3h;", "Lcom/oplus/aiunit/vision/x3h;", "f", "()Lcom/oplus/aiunit/vision/x3h;", "reverseStartGateway", "Lkotlinx/coroutines/CoroutineScope;", "c", "()Lkotlinx/coroutines/CoroutineScope;", "runtimeScope", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class q8b implements k2k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportNotifyManager manager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final x3h reverseStartGateway;

    public q8b(@NotNull SportNotifyManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
        this.reverseStartGateway = manager.S3();
    }

    @Override // com.oplus.aiunit.vision.k2k
    public void a(@NotNull SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.manager.P0(snapshot);
    }

    @Override // com.oplus.aiunit.vision.k2k
    @NotNull
    public CourseProjectionResumeSnapshot b() {
        return this.manager.A1();
    }

    @Override // com.oplus.aiunit.vision.k2k
    @NotNull
    public CoroutineScope c() {
        return this.manager.k2();
    }

    @Override // com.oplus.aiunit.vision.k2k
    public void d(@NotNull PendingIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.manager.p4(intent);
    }

    @Override // com.oplus.aiunit.vision.k2k
    public void e() {
        this.manager.r1();
    }

    @Override // com.oplus.aiunit.vision.k2k
    @NotNull
    /* renamed from: f, reason: from getter */
    public x3h getReverseStartGateway() {
        return this.reverseStartGateway;
    }

    @Override // com.oplus.aiunit.vision.k2k
    public void g(boolean isCourseFatBurn) {
        this.manager.n4(isCourseFatBurn);
    }
}
