package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.e3n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/c;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "maskPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "strokeMaskPath", "coverPath", "blackSourcePath", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoArtifactInstaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoArtifactInstaller.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/TemplateVideoArtifactInstaller\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
/* loaded from: classes2.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    @NotNull
    public final TemplateImageItem a(@NotNull TemplateImageItem item, @NotNull String maskPath) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        return e3n.p(item, maskPath);
    }

    @NotNull
    public final TemplateImageItem b(@NotNull TemplateImageItem item, @NotNull String strokeMaskPath, @Nullable String coverPath, @Nullable String blackSourcePath) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(strokeMaskPath, "strokeMaskPath");
        return e3n.q(item, strokeMaskPath, coverPath, blackSourcePath);
    }
}
