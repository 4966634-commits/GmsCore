package com.oplus.aiunit.vision;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.daily.ui.DailyView;
import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/pt4;", "", "<init>", "()V", "", "b", "()I", "Landroid/view/View;", "monthParentView", "Ljava/time/LocalDate;", "firstDayOfMonth", "", "d", "(Landroid/view/View;Ljava/time/LocalDate;)V", "dayParentView", "Lcom/heytap/health/daily/ui/DailyView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)Lcom/heytap/health/daily/ui/DailyView;", "dailyView", "actualDay", "c", "(Lcom/heytap/health/daily/ui/DailyView;Ljava/time/LocalDate;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class pt4 {
    @NotNull
    public abstract DailyView a(@NotNull View dayParentView);

    public abstract int b();

    public abstract void c(@NotNull DailyView dailyView, @NotNull LocalDate actualDay);

    public abstract void d(@NotNull View monthParentView, @NotNull LocalDate firstDayOfMonth);
}
