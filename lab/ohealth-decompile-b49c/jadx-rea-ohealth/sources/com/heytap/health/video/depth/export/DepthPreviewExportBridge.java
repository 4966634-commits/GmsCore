package com.heytap.health.video.depth.export;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import com.heytap.health.video.internal.export.b;
import com.oplus.aiunit.vision.DepthOverlaySlot;
import com.oplus.aiunit.vision.OverlayBlit;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.ozd;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.ua7;
import com.oplus.aiunit.vision.vm5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 `2\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ*\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0018Jb\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\bH\u0086@¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nJ\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000b¢\u0006\u0004\b(\u0010'J[\u0010-\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\u001b\u00102\u001a\u00020\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/¢\u0006\u0004\b2\u00103J-\u00106\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000b¢\u0006\u0004\b8\u0010'JO\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\b¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u000b¢\u0006\u0004\bB\u0010'J\u001f\u0010C\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020E0/H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u000bH\u0002¢\u0006\u0004\bH\u0010'J\"\u0010I\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\bH\u0082@¢\u0006\u0004\bI\u0010JJ!\u0010L\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010K\u001a\u00020\u000fH\u0002¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\b\u0012\u0004\u0012\u00020N0/H\u0002¢\u0006\u0004\bO\u0010GJ0\u0010Q\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\bH\u0082@¢\u0006\u0004\bQ\u0010RR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010_\u001a\u00020\b2\u0006\u0010[\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010\n¨\u0006a"}, d2 = {"Lcom/heytap/health/video/depth/export/DepthPreviewExportBridge;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/vm5;", "host", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/vm5;)V", "", UserInfo.SEX_FEMALE, "()Z", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "", "targetMs", "frameIntervalMs", "", "frameIndex", "j", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutMs", CmcdData.STREAMING_FORMAT_HLS, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outWidth", "outHeight", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/rre;", "overlays", "markSeekStale", "performSeek", "flatCompositeExport", "Lcom/heytap/health/video/internal/export/b$a;", "v", "(JIIILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "u", "()V", "x", "staticMainWithGlVideoOverlays", "compositeMaskedThumbnail", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", CmcdData.STREAM_TYPE_LIVE, "(IILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLcom/heytap/health/video/api/MainContentExportTrack;)Lcom/heytap/health/video/internal/export/b$a;", "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "B", "(Ljava/util/List;)V", "renderWidth", "renderHeight", "r", "(IIII)V", "n", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "portraitIncludesDepthBase", "backgroundIsFullComposite", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;IILjava/util/List;ZZ)Landroid/graphics/Bitmap;", "C", "w", "(JZ)Z", "Lcom/oplus/aiunit/vision/ua7$b;", "o", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_SS, "D", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "slackMs", "f", "(JJ)Z", "Lcom/heytap/health/video/depth/ExoOverlayVideoView;", TtmlNode.TAG_P, "validateStagePosition", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JJIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/oplus/aiunit/vision/vm5;", "Lcom/oplus/aiunit/vision/ua7;", "c", "Lcom/oplus/aiunit/vision/ua7;", "overlayCodecFeeder", "value", "d", "Z", "y", "overlayCodecExportFeedActive", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewExportBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewExportBridge.kt\ncom/heytap/health/video/depth/export/DepthPreviewExportBridge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1617#2,9:457\n1869#2:466\n1870#2:469\n1626#2:470\n1617#2,9:471\n1869#2:480\n1870#2:482\n1626#2:483\n1617#2,9:484\n1869#2:493\n1870#2:495\n1626#2:496\n1#3:467\n1#3:468\n1#3:481\n1#3:494\n*S KotlinDebug\n*F\n+ 1 DepthPreviewExportBridge.kt\ncom/heytap/health/video/depth/export/DepthPreviewExportBridge\n*L\n279#1:457,9\n279#1:466\n279#1:469\n279#1:470\n321#1:471,9\n321#1:480\n321#1:482\n321#1:483\n350#1:484,9\n350#1:493\n350#1:495\n350#1:496\n279#1:468\n321#1:481\n350#1:494\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final vm5 host;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ua7 overlayCodecFeeder;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean overlayCodecExportFeedActive;

    public DepthPreviewExportBridge(@NotNull Context context, @NotNull vm5 host) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        this.context = context;
        this.host = host;
    }

    public static /* synthetic */ Object E(DepthPreviewExportBridge depthPreviewExportBridge, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return depthPreviewExportBridge.D(j, z, continuation);
    }

    public static /* synthetic */ boolean g(DepthPreviewExportBridge depthPreviewExportBridge, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 80;
        }
        return depthPreviewExportBridge.f(j, j2);
    }

    public static final void q(ArrayList<ExoOverlayVideoView> arrayList, FrameLayout frameLayout) {
        int childCount = frameLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = frameLayout.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null) {
                arrayList.add(exoOverlayVideoView);
            }
        }
    }

    public static final void t(FrameLayout frameLayout) {
        ExoPlayer previewPlayer;
        int childCount = frameLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = frameLayout.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null && (previewPlayer = exoOverlayVideoView.getPreviewPlayer()) != null) {
                previewPlayer.clearVideoSurface();
            }
        }
    }

    @Nullable
    public final Object A(@NotNull Continuation<? super Unit> continuation) {
        this.host.b().S2();
        Object objF = this.host.F(continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    public final void B(@NotNull List<OverlayBlit> blits) {
        Intrinsics.checkNotNullParameter(blits, "blits");
        this.host.b().D2(blits);
    }

    public final void C() {
        this.host.b().M2();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0142 -> B:55:0x0146). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(long j, boolean z, Continuation<? super Boolean> continuation) {
        DepthPreviewExportBridge$seekOverlayVideosForExport$1 depthPreviewExportBridge$seekOverlayVideosForExport$1;
        Collection arrayList;
        int i;
        long j2;
        long j3;
        List<ExoOverlayVideoView> list;
        Iterator<ExoOverlayVideoView> it;
        boolean z2;
        Collection collection;
        long j4;
        long j5;
        long j6;
        long jCoerceAtLeast;
        if (continuation instanceof DepthPreviewExportBridge$seekOverlayVideosForExport$1) {
            depthPreviewExportBridge$seekOverlayVideosForExport$1 = (DepthPreviewExportBridge$seekOverlayVideosForExport$1) continuation;
            int i2 = depthPreviewExportBridge$seekOverlayVideosForExport$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                depthPreviewExportBridge$seekOverlayVideosForExport$1.label = i2 - Integer.MIN_VALUE;
            } else {
                depthPreviewExportBridge$seekOverlayVideosForExport$1 = new DepthPreviewExportBridge$seekOverlayVideosForExport$1(this, continuation);
            }
        }
        Object obj = depthPreviewExportBridge$seekOverlayVideosForExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = depthPreviewExportBridge$seekOverlayVideosForExport$1.label;
        boolean z3 = false;
        long j7 = 0;
        boolean z4 = true;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            List<ExoOverlayVideoView> listP = p();
            if (listP.isEmpty()) {
                return Boxing.boxBoolean(false);
            }
            arrayList = new ArrayList();
            Iterator<T> it2 = listP.iterator();
            while (it2.hasNext()) {
                ExoPlayer previewPlayer = ((ExoOverlayVideoView) it2.next()).getPreviewPlayer();
                Long l = null;
                if (previewPlayer != null) {
                    Long lBoxLong = Boxing.boxLong(previewPlayer.getDuration());
                    if (lBoxLong.longValue() > 0) {
                        l = lBoxLong;
                    }
                }
                if (l != null) {
                    arrayList.add(l);
                }
            }
            ozd ozdVar = ozd.a;
            long jC = ozdVar.c(arrayList);
            i = (!ozdVar.e(listP.size()) || jC <= 0) ? 0 : 1;
            if (z) {
                this.host.b().r2();
            }
            j2 = j;
            j3 = jC;
            list = listP;
            it = listP.iterator();
            z2 = z;
            if (!it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = depthPreviewExportBridge$seekOverlayVideosForExport$1.I$0;
            long j8 = depthPreviewExportBridge$seekOverlayVideosForExport$1.J$1;
            boolean z5 = depthPreviewExportBridge$seekOverlayVideosForExport$1.Z$0;
            long j9 = depthPreviewExportBridge$seekOverlayVideosForExport$1.J$0;
            Iterator<ExoOverlayVideoView> it3 = (Iterator) depthPreviewExportBridge$seekOverlayVideosForExport$1.L$2;
            Collection collection2 = (List) depthPreviewExportBridge$seekOverlayVideosForExport$1.L$1;
            List<ExoOverlayVideoView> list2 = (List) depthPreviewExportBridge$seekOverlayVideosForExport$1.L$0;
            ResultKt.throwOnFailure(obj);
            i = i4;
            z2 = z5;
            boolean z6 = true;
            long j10 = j8;
            it = it3;
            arrayList = collection2;
            list = list2;
            j2 = j9;
            j3 = j10;
            z4 = z6;
            z3 = false;
            j7 = 0;
            if (!it.hasNext()) {
                return Boxing.boxBoolean(z4);
            }
            ExoOverlayVideoView next = it.next();
            ExoPlayer previewPlayer2 = next.getPreviewPlayer();
            if (previewPlayer2 == null) {
                return Boxing.boxBoolean(z3);
            }
            long duration = previewPlayer2.getDuration();
            if (i != 0) {
                jCoerceAtLeast = ozd.a.a(j2, duration, j3);
                collection = arrayList;
                j4 = duration;
                j5 = j2;
                j6 = j3;
            } else {
                collection = arrayList;
                j4 = duration;
                j5 = j2;
                j6 = j3;
                jCoerceAtLeast = j4 > j7 ? j5 % j4 : RangesKt.coerceAtLeast(j5, j7);
            }
            long j11 = jCoerceAtLeast;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            depthPreviewExportBridge$seekOverlayVideosForExport$1.L$1 = SpillingKt.nullOutSpilledVariable(collection);
            depthPreviewExportBridge$seekOverlayVideosForExport$1.L$2 = it;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.L$3 = SpillingKt.nullOutSpilledVariable(next);
            depthPreviewExportBridge$seekOverlayVideosForExport$1.L$4 = SpillingKt.nullOutSpilledVariable(previewPlayer2);
            depthPreviewExportBridge$seekOverlayVideosForExport$1.J$0 = j5;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.Z$0 = z2;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.J$1 = j6;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.I$0 = i;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.J$2 = j4;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.J$3 = j11;
            z6 = true;
            depthPreviewExportBridge$seekOverlayVideosForExport$1.label = 1;
            if (next.z(j11, depthPreviewExportBridge$seekOverlayVideosForExport$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList = collection;
            j10 = j6;
            j2 = j5;
            j3 = j10;
            z4 = z6;
            z3 = false;
            j7 = 0;
            if (!it.hasNext()) {
            }
        }
    }

    public final boolean F() {
        return this.host.e().l() && this.host.l();
    }

    public final boolean f(long targetMs, long slackMs) {
        List<ExoOverlayVideoView> listP = p();
        if (listP.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listP.iterator();
        while (it.hasNext()) {
            ExoPlayer previewPlayer = ((ExoOverlayVideoView) it.next()).getPreviewPlayer();
            Long l = null;
            if (previewPlayer != null) {
                Long lValueOf = Long.valueOf(previewPlayer.getDuration());
                if (lValueOf.longValue() > 0) {
                    l = lValueOf;
                }
            }
            if (l != null) {
                arrayList.add(l);
            }
        }
        ozd ozdVar = ozd.a;
        long jC = ozdVar.c(arrayList);
        boolean z = ozdVar.e(listP.size()) && jC > 0;
        Iterator<ExoOverlayVideoView> it2 = listP.iterator();
        while (it2.hasNext()) {
            ExoPlayer previewPlayer2 = it2.next().getPreviewPlayer();
            if (previewPlayer2 != null) {
                long duration = previewPlayer2.getDuration();
                if (Math.abs(previewPlayer2.getCurrentPosition() - (z ? ozd.a.a(targetMs, duration, jC) : duration > 0 ? targetMs % duration : RangesKt.coerceAtLeast(targetMs, 0L))) > slackMs) {
                    return false;
                }
            }
        }
        return true;
    }

    @Nullable
    public final Object h(long j, long j2, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new DepthPreviewExportBridge$awaitOverlayExportPipelineReady$2(this, j2, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x017a -> B:33:0x0180). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x02d7 -> B:70:0x02e0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(long j, long j2, int i, boolean z, Continuation<? super Boolean> continuation) throws InterruptedException {
        DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1;
        String str;
        boolean z2;
        boolean z3;
        String str2;
        String str3;
        DepthPreviewExportBridge depthPreviewExportBridge;
        int i2;
        long j3;
        String str4;
        String str5;
        String str6;
        long j4;
        long j5;
        long j6;
        boolean z4;
        DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12;
        long j7;
        long j8;
        long j9;
        String str7;
        long j10;
        DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13;
        long j11;
        long jCurrentTimeMillis;
        long j12;
        int i3;
        boolean z5;
        long j13;
        DepthPreviewExportBridge depthPreviewExportBridge2 = this;
        if (continuation instanceof DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1) {
            depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 = (DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1) continuation;
            int i4 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.label = i4 - Integer.MIN_VALUE;
            } else {
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 = new DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1(depthPreviewExportBridge2, continuation);
            }
        }
        Object obj = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.label;
        String str8 = " seekMs=";
        String str9 = "previewGl seek timeout frameIndex=";
        String str10 = "DepthCompositePlayer";
        String str11 = "unknown";
        String str12 = "glNotConsumed";
        if (i5 == 0) {
            str = " reason=";
            z2 = true;
            z3 = false;
            ResultKt.throwOnFailure(obj);
            depthPreviewExportBridge2.host.p();
            if (z) {
                str2 = "unknown";
                str3 = "glNotConsumed";
                depthPreviewExportBridge = depthPreviewExportBridge2;
                long jCoerceAtLeast = RangesKt.coerceAtLeast(j - 50, 0L);
                DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 depthPreviewExportBridge$awaitPreviewGlExportFramePresented$14 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1;
                long jCoerceAtLeast2 = j + RangesKt.coerceAtLeast(j2, 1L) + 130;
                long jCoerceAtLeast3 = RangesKt.coerceAtLeast(iho.a.d(), 50L) * 4;
                long jCurrentTimeMillis2 = System.currentTimeMillis() + jCoerceAtLeast3;
                i2 = i;
                j3 = jCoerceAtLeast3;
                str4 = str;
                str5 = "DepthCompositePlayer";
                str6 = " seekMs=";
                j4 = 50;
                j5 = j;
                j6 = jCoerceAtLeast2;
                z4 = z;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$14;
                j7 = jCurrentTimeMillis2;
                j8 = j2;
                j9 = jCoerceAtLeast;
                str7 = "previewGl seek timeout frameIndex=";
                j10 = 80;
                if (System.currentTimeMillis() < j7) {
                }
            } else {
                long jCoerceAtLeast4 = RangesKt.coerceAtLeast(iho.a.d(), 50L) * 4;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1;
                j11 = jCoerceAtLeast4;
                jCurrentTimeMillis = System.currentTimeMillis() + jCoerceAtLeast4;
                j12 = j2;
                i3 = i;
                z5 = z;
                j13 = j;
                if (System.currentTimeMillis() < jCurrentTimeMillis) {
                }
            }
        } else if (i5 == 1) {
            str = " reason=";
            z3 = false;
            long j14 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$3;
            long j15 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$2;
            boolean z6 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.Z$0;
            int i6 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.I$0;
            long j16 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$1;
            long j17 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$0;
            ResultKt.throwOnFailure(obj);
            String str13 = " seekMs=";
            String str14 = "previewGl seek timeout frameIndex=";
            String str15 = "unknown";
            long j18 = j14;
            String str16 = "DepthCompositePlayer";
            String str17 = "glNotConsumed";
            DepthPreviewExportBridge depthPreviewExportBridge3 = depthPreviewExportBridge2;
            z5 = z6;
            i3 = i6;
            depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1;
            j11 = j15;
            j13 = j17;
            depthPreviewExportBridge2 = depthPreviewExportBridge3;
            j12 = j16;
            str11 = str15;
            str12 = str17;
            str10 = str16;
            z2 = true;
            jCurrentTimeMillis = j18;
            str8 = str13;
            str9 = str14;
            if (System.currentTimeMillis() < jCurrentTimeMillis) {
                str15 = str11;
                depthPreviewExportBridge2.host.b().V1();
                depthPreviewExportBridge2.host.p();
                boolean zC2 = depthPreviewExportBridge2.host.b().c2();
                boolean z7 = z();
                str17 = str12;
                boolean zG = g(this, j13, 0L, 2, null);
                Object obj2 = coroutine_suspended;
                str13 = str8;
                str14 = str9;
                str16 = str10;
                depthPreviewExportBridge3 = this;
                long j19 = j13;
                boolean zP1 = depthPreviewExportBridge3.host.b().p1();
                boolean zT1 = depthPreviewExportBridge3.host.b().t1();
                if (!zC2 && z7 && zG && zP1 && zT1) {
                    return Boxing.boxBoolean(z2);
                }
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.J$0 = j19;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.J$1 = j12;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.I$0 = i3;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$0 = z5;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.J$2 = j11;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.J$3 = jCurrentTimeMillis;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$1 = zC2;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$2 = z7;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$3 = zG;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$4 = zP1;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.Z$5 = zT1;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13.label = z2 ? 1 : 0;
                coroutine_suspended = obj2;
                if (DelayKt.delay(16L, depthPreviewExportBridge$awaitPreviewGlExportFramePresented$13) != coroutine_suspended) {
                    long j20 = jCurrentTimeMillis;
                    j16 = j12;
                    j17 = j19;
                    j18 = j20;
                    j13 = j17;
                    depthPreviewExportBridge2 = depthPreviewExportBridge3;
                    j12 = j16;
                    str11 = str15;
                    str12 = str17;
                    str10 = str16;
                    z2 = true;
                    jCurrentTimeMillis = j18;
                    str8 = str13;
                    str9 = str14;
                    if (System.currentTimeMillis() < jCurrentTimeMillis) {
                        String str18 = str8;
                        String str19 = str10;
                        long j21 = j13;
                        DepthPreviewExportBridge depthPreviewExportBridge4 = depthPreviewExportBridge2;
                        tho.e(str19, str9 + i3 + str18 + j21 + str + (depthPreviewExportBridge4.host.b().c2() ? "overlayPending" : !g(depthPreviewExportBridge4, j21, 0L, 2, null) ? "overlayPosMismatch" : !depthPreviewExportBridge4.host.b().p1() ? "overlayStaleOes" : !depthPreviewExportBridge4.host.b().t1() ? "overlayMaskNotReady" : !depthPreviewExportBridge4.z() ? str12 : str11));
                        return Boxing.boxBoolean(z3);
                    }
                }
                return coroutine_suspended;
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j22 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$7;
            long j23 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$6;
            z3 = false;
            str4 = " reason=";
            long j24 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$5;
            long j25 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$4;
            long j26 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$3;
            long j27 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$2;
            boolean z8 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.Z$0;
            int i7 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.I$0;
            long j28 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$1;
            long j29 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1.J$0;
            ResultKt.throwOnFailure(obj);
            long j30 = j22;
            str2 = "unknown";
            long j31 = j23;
            z4 = z8;
            long j32 = j28;
            depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12 = depthPreviewExportBridge$awaitPreviewGlExportFramePresented$1;
            str6 = " seekMs=";
            str7 = "previewGl seek timeout frameIndex=";
            j4 = j27;
            i2 = i7;
            str5 = "DepthCompositePlayer";
            str3 = "glNotConsumed";
            j10 = j26;
            depthPreviewExportBridge = depthPreviewExportBridge2;
            long j33 = j24;
            j6 = j33;
            j5 = j29;
            j9 = j25;
            j7 = j30;
            j8 = j32;
            j3 = j31;
            if (System.currentTimeMillis() < j7) {
                depthPreviewExportBridge.host.b().V1();
                depthPreviewExportBridge.host.p();
                long currentPositionMs = depthPreviewExportBridge.host.getCurrentPositionMs();
                ?? r15 = (j9 > currentPositionMs || currentPositionMs > j6) ? z3 : 1;
                if (depthPreviewExportBridge.z() && r15 != 0) {
                    return Boxing.boxBoolean(true);
                }
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$0 = j5;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$1 = j8;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.I$0 = i2;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.Z$0 = z4;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$2 = j4;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$3 = j10;
                j32 = j8;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$4 = j9;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$5 = j6;
                long j34 = j3;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$6 = j34;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.J$7 = j7;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.I$1 = r15;
                depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12.label = 2;
                if (DelayKt.delay(8L, depthPreviewExportBridge$awaitPreviewGlExportFramePresented$12) != coroutine_suspended) {
                    j29 = j5;
                    j31 = j34;
                    j33 = j6;
                    j30 = j7;
                    j25 = j9;
                    j6 = j33;
                    j5 = j29;
                    j9 = j25;
                    j7 = j30;
                    j8 = j32;
                    j3 = j31;
                    if (System.currentTimeMillis() < j7) {
                        long currentPositionMs2 = depthPreviewExportBridge.host.getCurrentPositionMs();
                        tho.e(str5, str7 + i2 + str6 + j5 + " pos=" + currentPositionMs2 + str4 + ((j9 > currentPositionMs2 || currentPositionMs2 > j6) ? "posMismatch" : !depthPreviewExportBridge.z() ? str3 : str2));
                        return Boxing.boxBoolean(z3);
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    @Nullable
    public final Object j(long j, long j2, int i, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new DepthPreviewExportBridge$awaitStageFrameForExport$2(this, j, i, j2, null), continuation);
    }

    public final boolean k() {
        if (!F()) {
            return false;
        }
        u();
        this.host.k();
        List<ua7.Target> listO = o();
        if (listO.isEmpty()) {
            return false;
        }
        s();
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ua7 ua7Var = new ua7(applicationContext);
        try {
            ua7Var.d(listO);
            if (!ua7Var.c()) {
                ua7Var.e();
                this.host.q().u();
                return false;
            }
            this.overlayCodecFeeder = ua7Var;
            this.overlayCodecExportFeedActive = true;
            tho.d("DepthCompositePlayer", "beginOverlayCodecExportFeed overlays=" + listO.size());
            return true;
        } catch (Exception e) {
            ua7Var.e();
            this.host.q().u();
            tho.e("DepthCompositePlayer", "beginOverlayCodecExportFeed prepare failed: " + e.getMessage());
            return false;
        }
    }

    @Nullable
    public final b.FrameBitmaps l(int outWidth, int outHeight, @NotNull ExportDepthSplitLayout layout, @Nullable PortraitOverlayFrames overlays, boolean staticMainWithGlVideoOverlays, boolean compositeMaskedThumbnail, boolean flatCompositeExport, @Nullable MainContentExportTrack mainContentExportTrack) throws InterruptedException {
        Intrinsics.checkNotNullParameter(layout, "layout");
        b.FrameBitmaps frameBitmapsF1 = this.host.b().F1(outWidth, outHeight, layout, overlays, staticMainWithGlVideoOverlays, compositeMaskedThumbnail, flatCompositeExport, mainContentExportTrack);
        x();
        return frameBitmapsF1;
    }

    @Nullable
    public final Bitmap m(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, int outWidth, int outHeight, @NotNull List<OverlayBlit> blits, boolean portraitIncludesDepthBase, boolean backgroundIsFullComposite) throws InterruptedException {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Bitmap bitmapH1 = this.host.b().H1(track, base, outWidth, outHeight, blits, portraitIncludesDepthBase, backgroundIsFullComposite);
        x();
        return bitmapH1;
    }

    public final void n() {
        this.host.b().N1();
    }

    public final List<ua7.Target> o() {
        DepthOverlaySlot depthOverlaySlotN;
        Surface surfaceF1;
        long j;
        long j2;
        long j3;
        List<ExoOverlayVideoView> listP = p();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listP.iterator();
        while (it.hasNext()) {
            ExoPlayer previewPlayer = ((ExoOverlayVideoView) it.next()).getPreviewPlayer();
            Long l = null;
            if (previewPlayer != null) {
                Long lValueOf = Long.valueOf(previewPlayer.getDuration());
                if (lValueOf.longValue() > 0) {
                    l = lValueOf;
                }
            }
            if (l != null) {
                arrayList.add(l);
            }
        }
        ozd ozdVar = ozd.a;
        long jC = ozdVar.c(arrayList);
        boolean z = ozdVar.e(listP.size()) && jC > 0;
        ArrayList arrayList2 = new ArrayList();
        for (ExoOverlayVideoView exoOverlayVideoView : listP) {
            Uri exportVideoUri = exoOverlayVideoView.getExportVideoUri();
            if (exportVideoUri != null && (depthOverlaySlotN = this.host.j().n(exoOverlayVideoView)) != null) {
                GlOverlayVideoKind renderKind = exoOverlayVideoView.getRenderKind();
                if (ua7.INSTANCE.a(renderKind) && (surfaceF1 = this.host.b().f1(depthOverlaySlotN.getId(), renderKind)) != null) {
                    ExoPlayer previewPlayer2 = exoOverlayVideoView.getPreviewPlayer();
                    long jCoerceAtLeast = previewPlayer2 != null ? RangesKt.coerceAtLeast(previewPlayer2.getDuration(), 0L) : 0L;
                    long id = depthOverlaySlotN.getId();
                    long j4 = jCoerceAtLeast * 1000;
                    if (z) {
                        j3 = 1000 * jC;
                        j = j4;
                        j2 = id;
                    } else {
                        j = j4;
                        j2 = id;
                        j3 = 0;
                    }
                    arrayList2.add(new ua7.Target(j2, exportVideoUri, renderKind, surfaceF1, j, j3));
                }
            }
        }
        return arrayList2;
    }

    public final List<ExoOverlayVideoView> p() {
        ArrayList arrayList = new ArrayList();
        q(arrayList, this.host.t());
        q(arrayList, this.host.o());
        return arrayList;
    }

    public final void r(int renderWidth, int renderHeight, int outWidth, int outHeight) {
        this.host.b().S1(renderWidth, renderHeight, outWidth, outHeight);
    }

    public final void s() {
        t(this.host.t());
        t(this.host.o());
    }

    public final void u() {
        this.overlayCodecExportFeedActive = false;
        ua7 ua7Var = this.overlayCodecFeeder;
        if (ua7Var != null) {
            ua7Var.e();
        }
        this.overlayCodecFeeder = null;
        this.host.q().u();
    }

    @Nullable
    public final Object v(long j, int i, int i2, int i3, @NotNull ExportDepthSplitLayout exportDepthSplitLayout, @Nullable PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2, boolean z3, @NotNull Continuation<? super b.FrameBitmaps> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new DepthPreviewExportBridge$exportOverlayFrameAtomic$2(this, z2, j, z, i, i2, i3, exportDepthSplitLayout, portraitOverlayFrames, z3, null), continuation);
    }

    public final boolean w(long targetMs, boolean markSeekStale) {
        ua7 ua7Var = this.overlayCodecFeeder;
        if (ua7Var == null) {
            return false;
        }
        if (markSeekStale) {
            this.host.b().r2();
        }
        if (!ua7Var.b(targetMs)) {
            return false;
        }
        Iterator<Long> it = ua7Var.a().iterator();
        while (it.hasNext()) {
            this.host.b().v2(it.next().longValue());
        }
        return true;
    }

    public final void x() {
        if (F()) {
            this.host.b().O1();
        }
    }

    /* renamed from: y, reason: from getter */
    public final boolean getOverlayCodecExportFeedActive() {
        return this.overlayCodecExportFeedActive;
    }

    public final boolean z() {
        return this.host.b().e2();
    }
}
