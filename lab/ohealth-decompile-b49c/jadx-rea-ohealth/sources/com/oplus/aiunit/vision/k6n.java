package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.oplus.aiunit.vision.zyd;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "previous", "current", "Lkotlin/Function1;", "", "predicate", "Lcom/oplus/aiunit/vision/zyd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/zyd;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextChromeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TextChromeOverlayKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n774#2:139\n865#2,2:140\n*S KotlinDebug\n*F\n+ 1 TextChromeOverlay.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/TextChromeOverlayKt\n*L\n133#1:139\n133#1:140,2\n*E\n"})
/* loaded from: classes2.dex */
public final class k6n {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final zyd a(@NotNull List<TemplateTopOverlayData> previous, @NotNull List<TemplateTopOverlayData> current, @NotNull Function1<? super TemplateTopOverlayData, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : previous) {
            if (predicate.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : current) {
            if (predicate.invoke(obj2).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        Set<String> setA = n2n.a(arrayList, arrayList2);
        return setA == null ? new zyd.Incremental(null) : setA.isEmpty() ? zyd.c.a : new zyd.Incremental(setA);
    }
}
