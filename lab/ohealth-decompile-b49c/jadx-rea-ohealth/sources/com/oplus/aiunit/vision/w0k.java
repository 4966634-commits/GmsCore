package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/w0k;", "", "<init>", "()V", "Ljava/time/LocalDate;", "today", "lastSuccessDate", "", "d", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "querySucceeded", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/time/LocalDate;)Ljava/time/LocalDate;", "", ResourcesUtil.ResourceType.RAW, "b", "(Ljava/lang/String;)Ljava/time/LocalDate;", "taskBuild", "c", "(Z)Z", "resourceExists", "localMd5", "remoteMd5", "e", "(ZLjava/lang/String;Ljava/lang/String;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class w0k {

    @NotNull
    public static final w0k a = new w0k();

    @Nullable
    public final LocalDate a(boolean querySucceeded, @NotNull LocalDate today) {
        Intrinsics.checkNotNullParameter(today, "today");
        if (querySucceeded) {
            return today;
        }
        return null;
    }

    @Nullable
    public final LocalDate b(@Nullable String raw) {
        if (raw == null || StringsKt.isBlank(raw)) {
            return null;
        }
        try {
            return LocalDate.parse(raw);
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    public final boolean c(boolean taskBuild) {
        return !taskBuild;
    }

    public final boolean d(@NotNull LocalDate today, @Nullable LocalDate lastSuccessDate) {
        Intrinsics.checkNotNullParameter(today, "today");
        return !Intrinsics.areEqual(lastSuccessDate, today);
    }

    public final boolean e(boolean resourceExists, @Nullable String localMd5, @Nullable String remoteMd5) {
        if (!resourceExists || localMd5 == null || localMd5.length() == 0 || remoteMd5 == null || remoteMd5.length() == 0) {
            return true;
        }
        return true ^ Intrinsics.areEqual(localMd5, remoteMd5);
    }
}
