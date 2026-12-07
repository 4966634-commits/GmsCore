package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/f3n;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "packRoot", "", "items", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoConfigPersistPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoConfigPersistPolicy.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateVideoConfigPersistPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1878#2,3:47\n*S KotlinDebug\n*F\n+ 1 TemplateVideoConfigPersistPolicy.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateVideoConfigPersistPolicy\n*L\n24#1:47,3\n*E\n"})
/* loaded from: classes2.dex */
public final class f3n {

    @NotNull
    public static final f3n a = new f3n();

    public final void a(@NotNull String packRoot, @NotNull List<TemplateImageItem> items) {
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(items, "items");
        if (StringsKt.isBlank(packRoot) || items.isEmpty()) {
            return;
        }
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (!templateImageItem.getLocked() && templateImageItem.isVideoSlot()) {
                File fileI = q1n.a.i(packRoot, i, "fg");
                if (fileI.isFile()) {
                    boolean zDelete = fileI.delete();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        hnp.d("TemplateVideoConfigPersist", "cleanup delete fg_" + i + ".png ok=" + zDelete);
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (!a.b(templateImageItem)) {
                    File fileI2 = q1n.a.i(packRoot, i, "bg");
                    if (fileI2.isFile()) {
                        boolean zDelete2 = fileI2.delete();
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            hnp.d("TemplateVideoConfigPersist", "cleanup delete bg_" + i + ".png ok=" + zDelete2);
                            Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                }
            }
            i = i2;
        }
    }

    public final boolean b(@NotNull TemplateImageItem item) {
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(item, "item");
        return (!item.isVideoSlot() || item.getBehindTime() || (bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask)) ? false : true;
    }
}
