package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/zum;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zum;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "", "b", "(Ljava/util/List;)Ljava/util/List;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateGuideLineMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateGuideLineMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLineMapperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,12:1\n1617#2,9:13\n1869#2:22\n1870#2:24\n1626#2:25\n1#3:23\n*S KotlinDebug\n*F\n+ 1 TemplateGuideLineMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLineMapperKt\n*L\n11#1:13,9\n11#1:22\n11#1:24\n11#1:25\n11#1:23\n*E\n"})
/* loaded from: classes2.dex */
public final class ntm {
    @Nullable
    public static final TemplateGuideLine a(@NotNull TemplateLine templateLine) {
        Intrinsics.checkNotNullParameter(templateLine, "<this>");
        if (templateLine.getStart().getX() == templateLine.getEnd().getX() && templateLine.getStart().getY() == templateLine.getEnd().getY()) {
            return null;
        }
        return new TemplateGuideLine(templateLine.getStart().getX(), templateLine.getStart().getY(), templateLine.getEnd().getX(), templateLine.getEnd().getY());
    }

    @NotNull
    public static final List<TemplateGuideLine> b(@NotNull List<TemplateLine> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List listTake = CollectionsKt.take(list, 2);
        ArrayList arrayList = new ArrayList();
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            TemplateGuideLine templateGuideLineA = a((TemplateLine) it.next());
            if (templateGuideLineA != null) {
                arrayList.add(templateGuideLineA);
            }
        }
        return arrayList;
    }
}
