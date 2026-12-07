package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditKind;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/gob;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)Ljava/lang/String;", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)Landroidx/fragment/app/Fragment;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class gob {

    @NotNull
    public static final gob a = new gob();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaEditKind.values().length];
            try {
                iArr[MediaEditKind.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaEditKind.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Fragment a(@NotNull MediaEditKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = a.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return ImageEditFragment.INSTANCE.a();
        }
        if (i == 2) {
            return VideoEditFragment.INSTANCE.a();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String b(@NotNull MediaEditKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = a.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return "ImageEditFragment";
        }
        if (i == 2) {
            return "VideoEditFragment";
        }
        throw new NoWhenBranchMatchedException();
    }
}
