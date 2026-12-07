package com.oplus.aiunit.vision;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/km2;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "monthParentView", "Ljava/time/LocalDate;", "firstDayOfMonth", "", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "actualDay", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface km2 {
    int a();

    @Nullable
    default Integer b() {
        return null;
    }

    @NotNull
    com.heytap.health.base.view.calendar.a c(@NotNull View dayParentView);

    void d(@NotNull com.heytap.health.base.view.calendar.a dayView, @NotNull LocalDate actualDay);

    void e(@NotNull View monthParentView, @NotNull LocalDate firstDayOfMonth);
}
