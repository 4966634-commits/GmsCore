package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R4\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019j\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/rb7;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/wyh;", "request", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/wyh;)Z", "", "b", "(Lcom/oplus/aiunit/vision/wyh;)V", "Ljava/io/File;", "bgDir", "portraitDir", "", "Lcom/oplus/aiunit/vision/sb7;", "c", "(Ljava/io/File;Ljava/io/File;)Ljava/util/List;", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/video/api/ExportFrameTrack;", "", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "counts", "Ljava/util/HashMap;", "Lcom/heytap/health/video/api/DepthSegment;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "bases", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplitDepthPngExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/ExportTrackFrameTally\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,937:1\n136#2,9:938\n216#2:947\n217#2:949\n145#2:950\n1#3:948\n*S KotlinDebug\n*F\n+ 1 SplitDepthPngExporter.kt\ncom/heytap/health/video/internal/export/ExportTrackFrameTally\n*L\n927#1:938,9\n927#1:947\n927#1:949\n927#1:950\n927#1:948\n*E\n"})
/* loaded from: classes10.dex */
public final class rb7 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<ExportFrameTrack, Integer> counts = new LinkedHashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HashMap<ExportFrameTrack, DepthSegment> bases = new HashMap<>();

    public final boolean a(@NotNull SegmentRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Integer maxFrames = request.getMaxFrames();
        if (maxFrames != null) {
            int iIntValue = maxFrames.intValue();
            Integer num = this.counts.get(request.getTrack());
            if ((num != null ? num.intValue() : 0) >= iIntValue) {
                return true;
            }
        }
        return false;
    }

    public final void b(@NotNull SegmentRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LinkedHashMap<ExportFrameTrack, Integer> linkedHashMap = this.counts;
        ExportFrameTrack track = request.getTrack();
        Integer num = this.counts.get(request.getTrack());
        linkedHashMap.put(track, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        this.bases.put(request.getTrack(), request.getBase());
    }

    @NotNull
    public final List<ExportTrackOutput> c(@NotNull File bgDir, @NotNull File portraitDir) {
        Intrinsics.checkNotNullParameter(bgDir, "bgDir");
        Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
        LinkedHashMap<ExportFrameTrack, Integer> linkedHashMap = this.counts;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<ExportFrameTrack, Integer> entry : linkedHashMap.entrySet()) {
            ExportFrameTrack key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            ExportTrackOutput exportTrackOutput = iIntValue <= 0 ? null : new ExportTrackOutput(key, this.bases.get(key), key == ExportFrameTrack.BACKGROUND ? bgDir : portraitDir, iIntValue);
            if (exportTrackOutput != null) {
                arrayList.add(exportTrackOutput);
            }
        }
        return arrayList;
    }
}
