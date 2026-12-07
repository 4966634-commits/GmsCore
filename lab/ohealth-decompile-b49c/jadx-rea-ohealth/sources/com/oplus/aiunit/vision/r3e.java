package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\fJ#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/r3e;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "hasSticker", "isMulti", "isLinkage", "Lcom/oplus/aiunit/vision/q3e;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Lcom/oplus/aiunit/vision/q3e;", "Lcom/heytap/health/video/api/DepthSegment;", "segment", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "(Lcom/heytap/health/video/api/DepthSegment;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "assignment", "", "Lcom/heytap/health/video/api/ExportFrameTrack;", "g", "(Lcom/oplus/aiunit/vision/q3e;)Ljava/util/List;", "track", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/q3e;Lcom/heytap/health/video/api/ExportFrameTrack;)Lcom/heytap/health/video/api/DepthSegment;", "id", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "c", "(Lcom/oplus/aiunit/vision/q3e;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "e", "(Lcom/oplus/aiunit/vision/q3e;)Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/heytap/health/video/api/MainContentExportTrack;", "d", "(Lcom/oplus/aiunit/vision/q3e;)Lcom/heytap/health/video/api/MainContentExportTrack;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "chromeBg", "f", "(Ljava/util/List;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackLayerAssignmentResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackLayerAssignmentResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerAssignmentResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,156:1\n774#2:157\n865#2,2:158\n774#2:160\n865#2,2:161\n774#2:163\n865#2,2:164\n1310#3,2:166\n*S KotlinDebug\n*F\n+ 1 PackLayerAssignmentResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerAssignmentResolver\n*L\n50#1:157\n50#1:158,2\n80#1:160\n80#1:161,2\n81#1:163\n81#1:164,2\n104#1:166,2\n*E\n"})
/* loaded from: classes2.dex */
public final class r3e {

    @NotNull
    public static final r3e a = new r3e();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[DepthSegment.values().length];
            try {
                iArr[DepthSegment.BACKGROUND_PLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DepthSegment.PORTRAIT_SUBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ExportFrameTrack.values().length];
            try {
                iArr2[ExportFrameTrack.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ExportFrameTrack.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MainContentExportTrack.values().length];
            try {
                iArr3[MainContentExportTrack.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[MainContentExportTrack.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static /* synthetic */ PackLayerAssignment j(r3e r3eVar, TemplateImageItem templateImageItem, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        return r3eVar.i(templateImageItem, z, z2, z3);
    }

    @Nullable
    public final DepthSegment a(@NotNull PackLayerAssignment assignment, @NotNull ExportFrameTrack track) {
        boolean zD;
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(track, "track");
        for (DepthSegment depthSegment : DepthSegment.values()) {
            PackLayerComponentId packLayerComponentIdB = a.b(depthSegment);
            int i = a.$EnumSwitchMapping$1[track.ordinal()];
            if (i == 1) {
                zD = assignment.d(packLayerComponentIdB);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                zD = assignment.f(packLayerComponentIdB);
            }
            if (zD) {
                return depthSegment;
            }
        }
        return null;
    }

    @NotNull
    public final PackLayerComponentId b(@NotNull DepthSegment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        int i = a.$EnumSwitchMapping$0[segment.ordinal()];
        if (i == 1) {
            return PackLayerComponentId.MAIN_VIDEO_BASE;
        }
        if (i == 2) {
            return PackLayerComponentId.MAIN_VIDEO_PORTRAIT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final DepthOverlayExportTrack c(@NotNull PackLayerAssignment assignment, @NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(id, "id");
        if (assignment.d(id)) {
            return DepthOverlayExportTrack.BACKGROUND;
        }
        if (assignment.f(id)) {
            return DepthOverlayExportTrack.FOREGROUND;
        }
        return null;
    }

    @Nullable
    public final MainContentExportTrack d(@NotNull PackLayerAssignment assignment) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        PackLayerComponentId packLayerComponentId = PackLayerComponentId.MULTI_SLOT;
        if (assignment.d(packLayerComponentId)) {
            return MainContentExportTrack.BACKGROUND;
        }
        if (assignment.f(packLayerComponentId)) {
            return MainContentExportTrack.FOREGROUND;
        }
        return null;
    }

    @NotNull
    public final DepthOverlayExportTrack e(@NotNull PackLayerAssignment assignment) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        MainContentExportTrack mainContentExportTrackD = d(assignment);
        int i = mainContentExportTrackD == null ? -1 : a.$EnumSwitchMapping$2[mainContentExportTrackD.ordinal()];
        if (i != -1 && i != 1) {
            if (i == 2) {
                return DepthOverlayExportTrack.FOREGROUND;
            }
            throw new NoWhenBranchMatchedException();
        }
        return DepthOverlayExportTrack.BACKGROUND;
    }

    public final List<PackLayerComponentId> f(List<? extends PackLayerComponentId> chromeBg) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<? extends PackLayerComponentId> list = chromeBg;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PackLayerComponentId) obj) == PackLayerComponentId.BIZ_SHADE_BG) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            PackLayerComponentId packLayerComponentId = (PackLayerComponentId) obj2;
            if (packLayerComponentId != PackLayerComponentId.BIZ_SHADE_BG && packLayerComponentId != PackLayerComponentId.MULTI_SLOT && packLayerComponentId != PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP) {
                arrayList2.add(obj2);
            }
        }
        listCreateListBuilder.addAll(arrayList);
        listCreateListBuilder.add(PackLayerComponentId.MULTI_SLOT);
        listCreateListBuilder.addAll(arrayList2);
        return CollectionsKt.distinct(CollectionsKt.build(listCreateListBuilder));
    }

    @NotNull
    public final List<ExportFrameTrack> g(@NotNull PackLayerAssignment assignment) {
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!assignment.b().isEmpty()) {
            listCreateListBuilder.add(ExportFrameTrack.BACKGROUND);
        }
        if (!assignment.c().isEmpty()) {
            listCreateListBuilder.add(ExportFrameTrack.PORTRAIT);
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @NotNull
    public final PackLayerAssignment h(@NotNull TemplateImageItem item, boolean hasSticker, boolean isMulti, boolean isLinkage) {
        PackLayerAssignment packLayerAssignment;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean dofEnabled = item.getDofEnabled();
        boolean zR = com.heytap.health.watchface.business.creation.category.template.engine.apply.b.r(com.heytap.health.watchface.business.creation.category.template.engine.apply.b.a, item, false, 2, null);
        boolean z = item.getFrameSplit() && !dofEnabled && item.isVideoSlot();
        boolean z2 = isMulti || jym.a.Q0(item);
        Pair<List<PackLayerComponentId>, List<PackLayerComponentId>> pairG0 = jym.a.G0(item, hasSticker, isMulti, zR && dofEnabled, z, z2);
        List<PackLayerComponentId> listComponent1 = pairG0.component1();
        List<PackLayerComponentId> listComponent2 = pairG0.component2();
        if (isMulti) {
            packLayerAssignment = new PackLayerAssignment(listComponent1, listComponent2);
        } else if (zR && dofEnabled) {
            packLayerAssignment = new PackLayerAssignment(listComponent1, CollectionsKt.plus((Collection) CollectionsKt.listOf(PackLayerComponentId.MULTI_SLOT), (Iterable) listComponent2));
        } else if (z) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(PackLayerComponentId.MULTI_SLOT);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listComponent1) {
                PackLayerComponentId packLayerComponentId = (PackLayerComponentId) obj;
                if (packLayerComponentId != PackLayerComponentId.MULTI_SLOT && packLayerComponentId != PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP) {
                    arrayList.add(obj);
                }
            }
            listCreateListBuilder.addAll(arrayList);
            packLayerAssignment = new PackLayerAssignment(CollectionsKt.build(listCreateListBuilder), CollectionsKt.listOf(PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP));
        } else {
            List<PackLayerComponentId> listF = f(listComponent1);
            List listCreateListBuilder2 = CollectionsKt.createListBuilder();
            if (dofEnabled) {
                listCreateListBuilder2.add(PackLayerComponentId.MULTI_SLOT);
            }
            listCreateListBuilder2.addAll(listComponent2);
            packLayerAssignment = new PackLayerAssignment(listF, CollectionsKt.distinct(CollectionsKt.build(listCreateListBuilder2)));
        }
        hnp.d("PackLayerAssignmentResolver", "intent resolve widgetId=" + item.getWidgetId() + " multi=" + isMulti + " linkage=" + isLinkage + " dof=" + dofEnabled + " hasSticker=" + hasSticker + " shadeSplit=" + zR + " frameSplit=" + z + " hasShade=" + z2 + " bg=" + packLayerAssignment.b() + " fg=" + packLayerAssignment.c() + " mainContent=" + d(packLayerAssignment));
        return packLayerAssignment;
    }

    @NotNull
    public final PackLayerAssignment i(@NotNull TemplateImageItem item, boolean hasSticker, boolean isMulti, boolean isLinkage) {
        Intrinsics.checkNotNullParameter(item, "item");
        return h(item, hasSticker, isMulti, isLinkage);
    }
}
