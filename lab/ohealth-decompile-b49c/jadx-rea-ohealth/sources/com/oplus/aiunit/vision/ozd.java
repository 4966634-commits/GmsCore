package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.overlay.OverlayGroupEndAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ozd;", "", "<init>", "()V", "", "overlayVideoCount", "", "e", "(I)Z", "", "endedDurationMs", "", "memberDurationsMs", "otherMembersStillPlaying", "Lcom/heytap/health/video/depth/overlay/OverlayGroupEndAction;", "d", "(JLjava/util/List;Z)Lcom/heytap/health/video/depth/overlay/OverlayGroupEndAction;", "", "durationsMs", "c", "(Ljava/lang/Iterable;)J", "exportMs", "overlayDurationMs", "groupDurationMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)J", "exportUs", "overlayDurationUs", "groupDurationUs", "b", "f", "(J)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayVideoGroupTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayVideoGroupTimeline.kt\ncom/heytap/health/video/depth/overlay/OverlayVideoGroupTimeline\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n774#2:86\n865#2,2:87\n*S KotlinDebug\n*F\n+ 1 OverlayVideoGroupTimeline.kt\ncom/heytap/health/video/depth/overlay/OverlayVideoGroupTimeline\n*L\n41#1:86\n41#1:87,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ozd {

    @NotNull
    public static final ozd a = new ozd();

    public final long a(long exportMs, long overlayDurationMs, long groupDurationMs) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(exportMs, 0L);
        return overlayDurationMs <= 0 ? jCoerceAtLeast : !f(groupDurationMs) ? jCoerceAtLeast % overlayDurationMs : RangesKt.coerceAtLeast(RangesKt.coerceAtMost(jCoerceAtLeast % groupDurationMs, overlayDurationMs - 1), 0L);
    }

    public final long b(long exportUs, long overlayDurationUs, long groupDurationUs) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(exportUs, 0L);
        return overlayDurationUs <= 0 ? jCoerceAtLeast : !f(groupDurationUs) ? jCoerceAtLeast % overlayDurationUs : RangesKt.coerceAtLeast(RangesKt.coerceAtMost(jCoerceAtLeast % groupDurationUs, overlayDurationUs - 1), 0L);
    }

    public final long c(@NotNull Iterable<Long> durationsMs) {
        Intrinsics.checkNotNullParameter(durationsMs, "durationsMs");
        ArrayList arrayList = new ArrayList();
        for (Long l : durationsMs) {
            if (l.longValue() > 0) {
                arrayList.add(l);
            }
        }
        Long l2 = (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    @NotNull
    public final OverlayGroupEndAction d(long endedDurationMs, @NotNull List<Long> memberDurationsMs, boolean otherMembersStillPlaying) {
        Intrinsics.checkNotNullParameter(memberDurationsMs, "memberDurationsMs");
        long jC = c(memberDurationsMs);
        return ((endedDurationMs <= 0 || jC <= 0 || endedDurationMs < jC - 80) && otherMembersStillPlaying) ? OverlayGroupEndAction.HOLD_ENDED : OverlayGroupEndAction.RESTART_GROUP;
    }

    public final boolean e(int overlayVideoCount) {
        return overlayVideoCount >= 2;
    }

    public final boolean f(long groupDurationMs) {
        return groupDurationMs > 0;
    }
}
