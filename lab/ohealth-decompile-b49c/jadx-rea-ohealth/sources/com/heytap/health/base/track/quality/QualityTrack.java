package com.heytap.health.base.track.quality;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.dxg;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/base/track/quality/QualityTrack;", "", "<init>", "()V", "Lcom/heytap/health/base/track/quality/Scenes;", "qs", "", "b", "(Lcom/heytap/health/base/track/quality/Scenes;)V", "", "stageReason", "c", "(Lcom/heytap/health/base/track/quality/Scenes;Ljava/lang/String;)V", "e", "f", "d", "Lcom/heytap/health/base/track/quality/QualityTrack$Stage;", "stage", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/track/quality/Scenes;Lcom/heytap/health/base/track/quality/QualityTrack$Stage;Ljava/lang/String;)V", "Stage", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class QualityTrack {

    @NotNull
    public static final QualityTrack a = new QualityTrack();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/base/track/quality/QualityTrack$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "Enter", "Success", "Fail", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Stage {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Stage[] $VALUES;
        public static final Stage Enter = new Stage("Enter", 0);
        public static final Stage Success = new Stage("Success", 1);
        public static final Stage Fail = new Stage("Fail", 2);

        private static final /* synthetic */ Stage[] $values() {
            return new Stage[]{Enter, Success, Fail};
        }

        static {
            Stage[] stageArr$values = $values();
            $VALUES = stageArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr$values);
        }

        private Stage(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }
    }

    public final void a(Scenes qs, Stage stage, String stageReason) {
        HashMap map = new HashMap();
        map.put("scenes", qs.name());
        map.put("stage", stage.name());
        if (stageReason.length() > 0) {
            map.put("stage_reason", stageReason);
        }
        dxg.g("4008", map);
    }

    public final void b(@NotNull Scenes qs) {
        Intrinsics.checkNotNullParameter(qs, "qs");
        c(qs, "");
    }

    public final void c(@NotNull Scenes qs, @NotNull String stageReason) {
        Intrinsics.checkNotNullParameter(qs, "qs");
        Intrinsics.checkNotNullParameter(stageReason, "stageReason");
        a(qs, Stage.Enter, stageReason);
    }

    public final void d(@NotNull Scenes qs, @NotNull String stageReason) {
        Intrinsics.checkNotNullParameter(qs, "qs");
        Intrinsics.checkNotNullParameter(stageReason, "stageReason");
        a(qs, Stage.Fail, stageReason);
    }

    public final void e(@NotNull Scenes qs) {
        Intrinsics.checkNotNullParameter(qs, "qs");
        f(qs, "");
    }

    public final void f(@NotNull Scenes qs, @NotNull String stageReason) {
        Intrinsics.checkNotNullParameter(qs, "qs");
        Intrinsics.checkNotNullParameter(stageReason, "stageReason");
        a(qs, Stage.Success, stageReason);
    }
}
