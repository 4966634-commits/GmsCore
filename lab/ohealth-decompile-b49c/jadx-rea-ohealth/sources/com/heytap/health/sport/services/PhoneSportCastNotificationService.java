package com.heytap.health.sport.services;

import android.app.Notification;
import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.sport.model.MovingGoal;
import com.oplus.aiunit.vision.uyk;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/services/PhoneSportCastNotificationService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/uyk;", "display", "", "paceSeconds", "sportMode", "", "isPaused", "Lcom/heytap/health/sport/model/MovingGoal;", "movingGoal", "Landroid/app/Notification;", "C1", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/uyk;IIZLcom/heytap/health/sport/model/MovingGoal;)Landroid/app/Notification;", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface PhoneSportCastNotificationService extends IProvider {
    @Nullable
    Notification C1(@NotNull Context context, @NotNull uyk display, int paceSeconds, int sportMode, boolean isPaused, @Nullable MovingGoal movingGoal);
}
