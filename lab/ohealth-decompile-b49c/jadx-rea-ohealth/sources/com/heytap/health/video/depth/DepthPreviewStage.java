package com.heytap.health.video.depth;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.DepthCompositionMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/video/depth/DepthPreviewStage;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "VIDEO_SPLIT", "STATIC_BG_FG", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DepthPreviewStage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DepthPreviewStage[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final DepthPreviewStage VIDEO_SPLIT = new DepthPreviewStage("VIDEO_SPLIT", 0);
    public static final DepthPreviewStage STATIC_BG_FG = new DepthPreviewStage("STATIC_BG_FG", 1);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/depth/DepthPreviewStage$a;", "", "<init>", "()V", "Lcom/heytap/health/video/model/DepthCompositionMode;", "compositionMode", "Lcom/heytap/health/video/depth/DepthPreviewStage;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/model/DepthCompositionMode;)Lcom/heytap/health/video/depth/DepthPreviewStage;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.DepthPreviewStage$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.video.depth.DepthPreviewStage$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0400a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DepthCompositionMode.values().length];
                try {
                    iArr[DepthCompositionMode.STATIC_BG_FG_IMAGES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DepthCompositionMode.SPLIT_VIDEO_PORTRAIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DepthPreviewStage a(@NotNull DepthCompositionMode compositionMode) {
            Intrinsics.checkNotNullParameter(compositionMode, "compositionMode");
            int i = C0400a.$EnumSwitchMapping$0[compositionMode.ordinal()];
            if (i == 1) {
                return DepthPreviewStage.STATIC_BG_FG;
            }
            if (i == 2) {
                return DepthPreviewStage.VIDEO_SPLIT;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ DepthPreviewStage[] $values() {
        return new DepthPreviewStage[]{VIDEO_SPLIT, STATIC_BG_FG};
    }

    static {
        DepthPreviewStage[] depthPreviewStageArr$values = $values();
        $VALUES = depthPreviewStageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(depthPreviewStageArr$values);
        INSTANCE = new Companion(null);
    }

    private DepthPreviewStage(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DepthPreviewStage> getEntries() {
        return $ENTRIES;
    }

    public static DepthPreviewStage valueOf(String str) {
        return (DepthPreviewStage) Enum.valueOf(DepthPreviewStage.class, str);
    }

    public static DepthPreviewStage[] values() {
        return (DepthPreviewStage[]) $VALUES.clone();
    }
}
