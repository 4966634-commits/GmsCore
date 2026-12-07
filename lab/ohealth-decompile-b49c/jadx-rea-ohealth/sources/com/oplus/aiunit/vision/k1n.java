package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/k1n;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "hostWidth", "hostHeight", "Landroid/content/Context;", "context", "", "forPack", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "overlayScene", "selectedSlotDof", "", "Lkotlin/Pair;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/dzd;", "d", "(Lcom/oplus/aiunit/vision/azm;IILandroid/content/Context;ZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Ljava/util/List;", "item", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;IILandroid/content/Context;ZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Z)Lcom/oplus/aiunit/vision/dzd;", "", "maskOutsideVideoAlpha", "Lcom/oplus/aiunit/vision/dzd$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILandroid/content/Context;F)Lcom/oplus/aiunit/vision/dzd$c;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotMediaOverlayFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotMediaOverlayFactory.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateSlotMediaOverlayFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1056#2:127\n1617#2,9:128\n1869#2:137\n1870#2:139\n1626#2:140\n1#3:138\n*S KotlinDebug\n*F\n+ 1 TemplateSlotMediaOverlayFactory.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateSlotMediaOverlayFactory\n*L\n34#1:127\n37#1:128,9\n37#1:137\n37#1:139\n37#1:140\n37#1:138\n*E\n"})
/* loaded from: classes2.dex */
public final class k1n {

    @NotNull
    public static final k1n a = new k1n();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateSlotMediaOverlayFactory.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateSlotMediaOverlayFactory\n*L\n1#1,328:1\n35#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            TemplateImageItem templateImageItem = (TemplateImageItem) t;
            int i = 0;
            Integer numValueOf = Integer.valueOf((templateImageItem.getBehindTime() && templateImageItem.getDofEnabled()) ? 1 : 0);
            TemplateImageItem templateImageItem2 = (TemplateImageItem) t2;
            if (templateImageItem2.getBehindTime() && templateImageItem2.getDofEnabled()) {
                i = 1;
            }
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i));
        }
    }

    public static /* synthetic */ dzd c(k1n k1nVar, TemplateImageItem templateImageItem, TemplatePreviewFrame templatePreviewFrame, int i, int i2, Context context, boolean z, OverlayScene overlayScene, boolean z2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        if ((i3 & 64) != 0) {
            overlayScene = OverlayScene.VP;
        }
        if ((i3 & 128) != 0) {
            z2 = false;
        }
        return k1nVar.b(templateImageItem, templatePreviewFrame, i, i2, context, z, overlayScene, z2);
    }

    public static /* synthetic */ List e(k1n k1nVar, TemplatePreviewFrame templatePreviewFrame, int i, int i2, Context context, boolean z, OverlayScene overlayScene, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = false;
        }
        if ((i3 & 32) != 0) {
            overlayScene = OverlayScene.VP;
        }
        if ((i3 & 64) != 0) {
            z2 = false;
        }
        return k1nVar.d(templatePreviewFrame, i, i2, context, z, overlayScene, z2);
    }

    @Nullable
    public final dzd.MaskedSlotVideo a(@NotNull TemplateImageItem item, int hostWidth, int hostHeight, @Nullable Context context, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(item, "item");
        return d4n.a.a(item, hostWidth, hostHeight, context, maskOutsideVideoAlpha);
    }

    @Nullable
    public final dzd b(@NotNull TemplateImageItem item, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @Nullable Context context, boolean forPack, @NotNull OverlayScene overlayScene, boolean selectedSlotDof) {
        String sourceUri;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(overlayScene, "overlayScene");
        return (!item.isVideoSlot() || (sourceUri = item.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) ? forPack ? d4n.a.d(item, frame, hostWidth, hostHeight) : d4n.a.c(item, frame, hostWidth, hostHeight, overlayScene, selectedSlotDof) : forPack ? d4n.a.h(item, frame, hostWidth, hostHeight, overlayScene, selectedSlotDof) : d4n.a.g(item, frame, hostWidth, hostHeight, context, overlayScene, selectedSlotDof);
    }

    @NotNull
    public final List<Pair<TemplateImageItem, dzd>> d(@NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @Nullable Context context, boolean forPack, @NotNull OverlayScene overlayScene, boolean selectedSlotDof) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        OverlayScene overlayScene2 = overlayScene;
        Intrinsics.checkNotNullParameter(overlayScene2, "overlayScene");
        List<TemplateImageItem> listSortedWith = CollectionsKt.sortedWith(frame.e(), new a());
        ArrayList arrayList = new ArrayList();
        for (TemplateImageItem templateImageItem : listSortedWith) {
            dzd dzdVarB = a.b(templateImageItem, frame, hostWidth, hostHeight, context, forPack, overlayScene2, selectedSlotDof);
            Pair pair = dzdVarB == null ? null : TuplesKt.to(templateImageItem, dzdVarB);
            if (pair != null) {
                arrayList.add(pair);
            }
            overlayScene2 = overlayScene;
        }
        return arrayList;
    }
}
