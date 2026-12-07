package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.facekit.api.logging.FaceKitLogLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ)\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/g4f;", "Lcom/oplus/aiunit/vision/n1b;", "Lcom/oplus/aiunit/vision/vd7;", "logger", "<init>", "(Lcom/oplus/aiunit/vision/vd7;)V", "", "tag", "message", "", "d", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "throwable", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/heytap/facekit/api/logging/FaceKitLogLevel;", DBPhysicalMentalAchievement.LEVEL, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/facekit/api/logging/FaceKitLogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/oplus/aiunit/vision/vd7;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class g4f implements n1b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final vd7 logger;

    public g4f(@NotNull vd7 logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    public final void a(FaceKitLogLevel level, String tag, String message, Throwable throwable) {
        try {
            this.logger.a(level, tag, message, throwable != null ? ExceptionsKt.stackTraceToString(throwable) : null);
        } catch (Throwable th) {
            xoe xoeVar = xoe.a;
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName();
            }
            xoeVar.c(tag, "FaceKitLogger.log 调用失败: " + message2);
        }
    }

    @Override // com.oplus.aiunit.vision.n1b
    public void d(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        a(FaceKitLogLevel.DEBUG, tag, message, null);
    }

    @Override // com.oplus.aiunit.vision.n1b
    public void i(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        a(FaceKitLogLevel.INFO, tag, message, null);
    }

    @Override // com.oplus.aiunit.vision.n1b
    public void w(@NotNull String tag, @NotNull String message, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        a(FaceKitLogLevel.WARN, tag, message, throwable);
    }
}
