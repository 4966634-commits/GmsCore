package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.oplus.aiunit.vision.nzd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014JY\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ovm;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Lcom/oplus/aiunit/vision/zin;", "snapshot", "", "outWidth", "outHeight", "portraitCropHeightPx", "Landroid/graphics/Bitmap;", "shadeBackground", "staticTrackFrameCount", "", "Lcom/oplus/aiunit/vision/wjm;", "taggedLayers", "Lcom/oplus/aiunit/vision/wyh;", "b", "(Lcom/oplus/aiunit/vision/q3e;Lcom/oplus/aiunit/vision/zin;IILjava/lang/Integer;Landroid/graphics/Bitmap;ILjava/util/List;)Ljava/util/List;", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/oplus/aiunit/vision/hyd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/oplus/aiunit/vision/q3e;Lcom/oplus/aiunit/vision/zin;IILandroid/graphics/Bitmap;Ljava/util/List;)Ljava/util/List;", "blit", "", "d", "(Lcom/oplus/aiunit/vision/hyd;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateOverlayBlitBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateOverlayBlitBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateOverlayBlitBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1617#2,9:120\n1869#2:129\n1740#2,3:130\n1870#2:134\n1626#2:135\n1563#2:136\n1634#2,3:137\n1563#2:140\n1634#2,3:141\n1563#2:144\n1634#2,3:145\n1761#2,3:148\n1#3:133\n*S KotlinDebug\n*F\n+ 1 TemplateOverlayBlitBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateOverlayBlitBuilder\n*L\n42#1:120,9\n42#1:129\n61#1:130,3\n42#1:134\n42#1:135\n76#1:136\n76#1:137,3\n77#1:140\n77#1:141,3\n77#1:144\n77#1:145,3\n82#1:148,3\n42#1:133\n*E\n"})
/* loaded from: classes2.dex */
public final class ovm {

    @NotNull
    public static final ovm a = new ovm();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List c(ovm ovmVar, PackLayerAssignment packLayerAssignment, TopOverlayExportSnapshot topOverlayExportSnapshot, int i, int i2, Integer num, Bitmap bitmap, int i3, List list, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            num = null;
        }
        if ((i4 & 32) != 0) {
            bitmap = null;
        }
        if ((i4 & 64) != 0) {
            i3 = 1;
        }
        if ((i4 & 128) != 0) {
            list = CollectionsKt.emptyList();
        }
        return ovmVar.b(packLayerAssignment, topOverlayExportSnapshot, i, i2, num, bitmap, i3, list);
    }

    @NotNull
    public final List<OverlayBlit> a(@NotNull ExportFrameTrack track, @NotNull PackLayerAssignment assignment, @Nullable TopOverlayExportSnapshot snapshot, int outWidth, int outHeight, @Nullable Bitmap shadeBackground, @NotNull List<TaggedOverlayExportLayer> taggedLayers) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(taggedLayers, "taggedLayers");
        return pyd.a.g(new OverlayBlitExpandContext(track, assignment, taggedLayers, outWidth, outHeight, shadeBackground, snapshot != null ? snapshot.getPreviewHostWidth() : 0, snapshot != null ? snapshot.getPreviewHostHeight() : 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<SegmentRequest> b(@NotNull PackLayerAssignment assignment, @Nullable TopOverlayExportSnapshot snapshot, int outWidth, int outHeight, @Nullable Integer portraitCropHeightPx, @Nullable Bitmap shadeBackground, int staticTrackFrameCount, @NotNull List<TaggedOverlayExportLayer> taggedLayers) {
        String str;
        Integer numValueOf;
        PackLayerAssignment assignment2 = assignment;
        Intrinsics.checkNotNullParameter(assignment2, "assignment");
        List<TaggedOverlayExportLayer> taggedLayers2 = taggedLayers;
        Intrinsics.checkNotNullParameter(taggedLayers2, "taggedLayers");
        List<ExportFrameTrack> listG = r3e.a.g(assignment2);
        ArrayList<SegmentRequest> arrayList = new ArrayList();
        for (ExportFrameTrack exportFrameTrack : listG) {
            DepthSegment depthSegmentA = r3e.a.a(assignment2, exportFrameTrack);
            SegmentRequest segmentRequest = null;
            Bitmap bitmap = depthSegmentA == DepthSegment.BACKGROUND_PLATE ? null : shadeBackground;
            ovm ovmVar = a;
            List<OverlayBlit> listA = ovmVar.a(exportFrameTrack, assignment2, snapshot, outWidth, outHeight, bitmap, taggedLayers2);
            if (depthSegmentA != null || !listA.isEmpty()) {
                if (depthSegmentA == null) {
                    List<OverlayBlit> list = listA;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (!ovmVar.d((OverlayBlit) it.next())) {
                                numValueOf = null;
                                break;
                            }
                        }
                    }
                    numValueOf = Integer.valueOf(staticTrackFrameCount);
                    segmentRequest = new SegmentRequest(exportFrameTrack, depthSegmentA, listA, numValueOf, false, (portraitCropHeightPx == null && portraitCropHeightPx.intValue() > 0 && exportFrameTrack == ExportFrameTrack.PORTRAIT) ? portraitCropHeightPx : null, 16, null);
                } else {
                    numValueOf = null;
                    if (portraitCropHeightPx == null) {
                        segmentRequest = new SegmentRequest(exportFrameTrack, depthSegmentA, listA, numValueOf, false, (portraitCropHeightPx == null && portraitCropHeightPx.intValue() > 0 && exportFrameTrack == ExportFrameTrack.PORTRAIT) ? portraitCropHeightPx : null, 16, null);
                    }
                }
            }
            if (segmentRequest != null) {
                arrayList.add(segmentRequest);
            }
            assignment2 = assignment;
            taggedLayers2 = taggedLayers;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (SegmentRequest segmentRequest2 : arrayList) {
            arrayList2.add(segmentRequest2.getTrack() + ":" + segmentRequest2.getBase());
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((SegmentRequest) it2.next()).d().size()));
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((SegmentRequest) it3.next()).getMaxFrames());
        }
        boolean z = shadeBackground != null;
        if (shadeBackground == null) {
            str = "none";
        } else if (arrayList.isEmpty()) {
            str = "blit";
        } else {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                if (((SegmentRequest) it4.next()).getBase() == DepthSegment.BACKGROUND_PLATE) {
                    str = "plate";
                    break;
                }
            }
            str = "blit";
        }
        hnp.d("TemplateOverlayBlitBuilder", "buildSegmentRequests tracks=" + arrayList2 + " blits=" + arrayList3 + " maxFrames=" + arrayList4 + " out=" + outWidth + "x" + outHeight + " portraitCropH=" + portraitCropHeightPx + " shade=" + z + " shadeMode=" + str + " tagged=" + taggedLayers.size());
        return arrayList;
    }

    public final boolean d(OverlayBlit blit) {
        nzd source = blit.getSource();
        if ((source instanceof nzd.Static) || (source instanceof nzd.StaticFile)) {
            return true;
        }
        if (source instanceof nzd.MaskedSlotVideo) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
