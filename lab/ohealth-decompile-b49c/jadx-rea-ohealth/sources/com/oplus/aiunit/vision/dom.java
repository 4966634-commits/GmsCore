package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/dom;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "targetName", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)V", "Ljava/io/File;", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateAssetTypeGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateAssetTypeGuard.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateAssetTypeGuard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
/* loaded from: classes2.dex */
public final class dom {

    @NotNull
    public static final dom a = new dom();

    public final void a(@NotNull File source, @NotNull String targetName) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targetName, "targetName");
        if (source.isFile() && source.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(source.getAbsolutePath()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            if (objM4889constructorimpl != null) {
                return;
            }
        }
        if (StringsKt.startsWith(targetName, "fg_kit_", true)) {
            hnp.b("TemplateAssetTypeGuard", "FG_KIT_INVALID_SOURCE_NOT_IMAGE source=" + source.getAbsolutePath() + " target=" + targetName);
        }
        throw new IllegalStateException("source is not a decodable image source=" + source.getAbsolutePath() + " target=" + targetName);
    }

    public final void b(@NotNull TemplateImageItem item, @NotNull String targetName) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(targetName, "targetName");
        if (item.isVideoSlot()) {
            throw new IllegalStateException("video item cannot be persisted as image target=" + targetName + " widgetId=" + item.getWidgetId() + " mediaType=" + item.getMediaType());
        }
    }
}
