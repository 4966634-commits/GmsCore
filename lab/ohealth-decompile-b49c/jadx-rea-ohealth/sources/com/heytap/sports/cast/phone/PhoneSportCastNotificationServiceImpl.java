package com.heytap.sports.cast.phone;

import android.app.Notification;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.health.sport.services.PhoneSportCastNotificationService;
import com.oplus.aiunit.vision.dge;
import com.oplus.aiunit.vision.dhe;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hge;
import com.oplus.aiunit.vision.uyk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sport_cast/PhoneSportCastNotificationService")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneSportCastNotificationServiceImpl;", "Lcom/heytap/health/sport/services/PhoneSportCastNotificationService;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/uyk;", "display", "", "paceSeconds", "sportMode", "", "isPaused", "Lcom/heytap/health/sport/model/MovingGoal;", "movingGoal", "Landroid/app/Notification;", "C1", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/uyk;IIZLcom/heytap/health/sport/model/MovingGoal;)Landroid/app/Notification;", "R", "(Landroid/content/Context;Lcom/heytap/health/sport/model/MovingGoal;)Landroid/app/Notification;", "", "init", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportCastNotificationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastNotificationServiceImpl.kt\ncom/heytap/sports/cast/phone/PhoneSportCastNotificationServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneSportCastNotificationServiceImpl implements PhoneSportCastNotificationService {
    @Override // com.heytap.health.sport.services.PhoneSportCastNotificationService
    @Nullable
    public Notification C1(@NotNull Context context, @NotNull uyk display, int paceSeconds, int sportMode, boolean isPaused, @Nullable MovingGoal movingGoal) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(display, "display");
        Notification notificationR = R(context, movingGoal);
        if (notificationR != null) {
            return notificationR;
        }
        if (dge.a.a(sportMode)) {
            return dhe.a.b(context, hge.b(hge.a, display, paceSeconds, sportMode, isPaused, null, 16, null), movingGoal);
        }
        f2b.o("PhoneSportCastNotifSvc", "buildLiveUpdateNotification: unsupported sportMode=" + sportMode + ", fallback");
        return null;
    }

    @Nullable
    public Notification R(@NotNull Context context, @Nullable MovingGoal movingGoal) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PhoneSportCastManager.a.r0()) {
            return dhe.a.c(context, movingGoal);
        }
        return null;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }
}
