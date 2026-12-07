package com.heytap.health.video.api;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.bm6;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/bm6;", "previewGlHost", "Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/bm6;)Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;", "mode", "", "b", "(Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;)Z", "Mode", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DualMaskCreateProgramPolicy {

    @NotNull
    public static final DualMaskCreateProgramPolicy a = new DualMaskCreateProgramPolicy();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "ViaPreviewShare", "IndependentExport", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode ViaPreviewShare = new Mode("ViaPreviewShare", 0);
        public static final Mode IndependentExport = new Mode("IndependentExport", 1);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{ViaPreviewShare, IndependentExport};
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        private Mode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    @NotNull
    public final Mode a(@Nullable bm6 previewGlHost) {
        return previewGlHost != null ? Mode.ViaPreviewShare : Mode.IndependentExport;
    }

    public final boolean b(@NotNull Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return mode == Mode.ViaPreviewShare;
    }
}
