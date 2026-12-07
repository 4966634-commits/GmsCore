package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/k2k;", "", "Landroid/app/PendingIntent;", "intent", "", "d", "(Landroid/app/PendingIntent;)V", "", "isCourseFatBurn", "g", "(Z)V", "e", "()V", "Lcom/oplus/aiunit/vision/wok;", "snapshot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/wok;)V", "Lcom/oplus/aiunit/vision/c94;", "b", "()Lcom/oplus/aiunit/vision/c94;", "Lkotlinx/coroutines/CoroutineScope;", "c", "()Lkotlinx/coroutines/CoroutineScope;", "runtimeScope", "Lcom/oplus/aiunit/vision/x3h;", "f", "()Lcom/oplus/aiunit/vision/x3h;", "reverseStartGateway", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface k2k {
    void a(@NotNull SportSessionStartSnapshot snapshot);

    @NotNull
    CourseProjectionResumeSnapshot b();

    @NotNull
    CoroutineScope c();

    void d(@NotNull PendingIntent intent);

    void e();

    @NotNull
    x3h f();

    void g(boolean isCourseFatBurn);
}
