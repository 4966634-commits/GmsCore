package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.internal.export.ExportMode;
import com.heytap.health.video.render.VideoOrientation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jq\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\tH\u0000¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0000¢\u0006\u0004\b&\u0010'J-\u0010*\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0(H\u0000¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0000¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0000¢\u0006\u0004\b/\u00100J1\u00102\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u00101\u001a\u00020\t¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\tH\u0000¢\u0006\u0004\b8\u00109J3\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bH\u0010GJ\u0015\u0010I\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bI\u0010GJ\u001f\u0010L\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u00112\b\b\u0002\u0010K\u001a\u00020\u0011¢\u0006\u0004\bL\u0010MJ;\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010N\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\bQ\u0010RJ5\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010T\u001a\u00020S2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bU\u0010VJ;\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u0006H\u0000¢\u0006\u0004\b[\u0010\\JC\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u00062\b\b\u0002\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u001f\u0010c\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bc\u0010dJ?\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060?2\u0006\u0010e\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00062\b\u0010g\u001a\u0004\u0018\u00010\u00062\b\u0010h\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lcom/oplus/aiunit/vision/mb7;", "", "<init>", "()V", "Landroid/media/MediaExtractor;", "extractor", "", "trackIndex", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/heytap/health/video/internal/export/ExportMode;", "exportMode", "fallbackRotationDegrees", "", "preferContainerSamples", "probeLastSample", "Lcom/oplus/aiunit/vision/kb7;", "b", "(Landroid/media/MediaExtractor;IIJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/heytap/health/video/internal/export/ExportMode;IZZ)Lcom/oplus/aiunit/vision/kb7;", "", "containerSamplePtsUs", "startUs", "decodeEndUs", "j", "([JJJ)I", "", "o", "([JJJ)V", "timelineSpanUs", "frameIntervalUs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JIJ)I", "requestedEndUs", "durationUs", "C", "(ZJJ)Z", "Lkotlin/Function0;", "probe", "v", "([JZLkotlin/jvm/functions/Function0;)J", "lastSampleUs", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JJJ)J", "n", "(JJJ)Z", "untilUs", CmcdData.STREAMING_FORMAT_SS, "(Landroid/media/MediaExtractor;IJJ)[J", "r", "(Landroid/media/MediaExtractor;I)I", "q", "(Landroid/media/MediaExtractor;I)J", "u", "(Landroid/media/MediaExtractor;J)J", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "videoUri", "previous", "Lkotlin/Pair;", TtmlNode.TAG_P, "(Landroid/content/Context;Landroid/net/Uri;Landroid/media/MediaExtractor;)Lkotlin/Pair;", "B", "(Landroid/media/MediaExtractor;)I", "Landroid/media/MediaFormat;", "format", "z", "(Landroid/media/MediaFormat;)I", "g", "f", "useSplitVideoSampling", "fusedStageHalfBgMode", "k", "(ZZ)Lcom/heytap/health/video/internal/export/ExportMode;", "srcWidth", "srcHeight", "rotationDegrees", CmcdData.STREAMING_FORMAT_HLS, "(IIILcom/heytap/health/video/internal/export/ExportMode;)Lkotlin/Pair;", "Landroid/graphics/Bitmap;", DownloadService.KEY_FOREGROUND, "y", "(Landroid/graphics/Bitmap;Ljava/lang/Integer;Ljava/lang/Integer;)Lkotlin/Pair;", "contentWidth", "contentHeight", "outWidth", "outHeight", "x", "(IIII)Lkotlin/Pair;", "", "maxScale", "w", "(IIIIF)Lkotlin/Pair;", "minValue", "value", CmcdData.OBJECT_TYPE_MANIFEST, "(II)I", "sourceWidth", "sourceHeight", "targetWidth", "targetHeight", "e", "(IILjava/lang/Integer;Ljava/lang/Integer;)Lkotlin/Pair;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportSessionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportSessionBuilder.kt\ncom/heytap/health/video/internal/export/ExportSessionBuilder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,570:1\n12833#2,3:571\n3865#2:574\n4384#2,2:575\n1#3:577\n*S KotlinDebug\n*F\n+ 1 ExportSessionBuilder.kt\ncom/heytap/health/video/internal/export/ExportSessionBuilder\n*L\n174#1:571,3\n184#1:574\n184#1:575,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mb7 {

    @NotNull
    public static final mb7 a = new mb7();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportMode.values().length];
            try {
                iArr[ExportMode.SPLIT_DEPTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportMode.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ ExportSession c(mb7 mb7Var, MediaExtractor mediaExtractor, int i, int i2, long j, Long l, Integer num, Integer num2, ExportMode exportMode, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 256) != 0) {
            i3 = 0;
        }
        if ((i4 & 512) != 0) {
            z = false;
        }
        if ((i4 & 1024) != 0) {
            z2 = true;
        }
        return mb7Var.b(mediaExtractor, i, i2, j, l, num, num2, exportMode, i3, z, z2);
    }

    public static final long d(MediaExtractor mediaExtractor, int i) {
        return a.q(mediaExtractor, i);
    }

    public static /* synthetic */ ExportMode l(mb7 mb7Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return mb7Var.k(z, z2);
    }

    public static /* synthetic */ long[] t(mb7 mb7Var, MediaExtractor mediaExtractor, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i2 & 8) != 0) {
            j2 = Long.MAX_VALUE;
        }
        return mb7Var.s(mediaExtractor, i, j3, j2);
    }

    public final long A(long lastSampleUs, long durationUs, long requestedEndUs) {
        if (lastSampleUs <= 0) {
            return 0L;
        }
        if (n(lastSampleUs, durationUs, requestedEndUs)) {
            return lastSampleUs;
        }
        tho.d("ExportSessionBuilder", "last-sample probe rejected lastUs=" + lastSampleUs + " durationUs=" + durationUs + " requestedEndUs=" + requestedEndUs);
        return 0L;
    }

    public final int B(@NotNull MediaExtractor extractor) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        int trackCount = extractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = extractor.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            if (string != null && StringsKt.startsWith$default(string, "video/", false, 2, (Object) null)) {
                return i;
            }
        }
        return -1;
    }

    public final boolean C(boolean probeLastSample, long requestedEndUs, long durationUs) {
        if (probeLastSample) {
            return requestedEndUs == Long.MAX_VALUE || durationUs <= 0 || durationUs - requestedEndUs < 1000000;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01c7  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ExportSession b(@NotNull MediaExtractor extractor, final int trackIndex, int targetFps, long startMs, @Nullable Long endMs, @Nullable Integer exportWidth, @Nullable Integer exportHeight, @NotNull ExportMode exportMode, int fallbackRotationDegrees, boolean preferContainerSamples, boolean probeLastSample) {
        final MediaExtractor mediaExtractor;
        boolean z;
        long j;
        int i;
        mb7 mb7Var;
        long[] jArrS;
        long[] jArr;
        long j2;
        long j3;
        long j4;
        long j5;
        int iJ;
        long j6;
        int i2;
        Pair<Integer, Integer> pair;
        long j7;
        long j8;
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        MediaFormat trackFormat = extractor.getTrackFormat(trackIndex);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        String string = trackFormat.getString("mime");
        if (string == null) {
            throw new IllegalStateException("视频 MIME 为空");
        }
        j97 j97Var = j97.a;
        String strC = j97Var.c(string);
        if (!Intrinsics.areEqual(strC, string)) {
            tho.d("ExportSessionBuilder", "decoder mime fallback: " + string + " -> " + strC);
            trackFormat.setString("mime", strC);
        }
        long j9 = trackFormat.containsKey("durationUs") ? trackFormat.getLong("durationUs") : 0L;
        int integer = trackFormat.getInteger("width");
        int integer2 = trackFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
        int iZ = trackFormat.containsKey("rotation-degrees") ? z(trackFormat) : VideoOrientation.a.f(fallbackRotationDegrees);
        int iF = f(trackFormat);
        int iG = g(trackFormat);
        int i3 = j97Var.i(iF, iG);
        Pair<Integer, Integer> pairH = h(integer, integer2, iZ, exportMode);
        long j10 = j9;
        Pair<Integer, Integer> pairE = e(pairH.getFirst().intValue(), pairH.getSecond().intValue(), exportWidth, exportHeight);
        Pair<Integer, Integer> pairX = x(pairH.getFirst().intValue(), pairH.getSecond().intValue(), pairE.getFirst().intValue(), pairE.getSecond().intValue());
        long jMax = Math.max(0L, startMs * 1000);
        long jLongValue = endMs == null ? Long.MAX_VALUE : endMs.longValue() * 1000;
        long j11 = j10 > 0 ? j10 : Long.MAX_VALUE;
        long jCoerceAtLeast = 1000000 / RangesKt.coerceAtLeast(targetFps, 1);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(targetFps, 1);
        long j12 = j11;
        long j13 = jLongValue;
        boolean zC = C(probeLastSample, j13, j10);
        long jMin = Math.min(j13, j12);
        if (preferContainerSamples) {
            z = zC;
            j = j10;
            i = integer;
            mb7Var = this;
            jArrS = mb7Var.s(extractor, trackIndex, jMax, jMin);
            mediaExtractor = extractor;
        } else {
            mediaExtractor = extractor;
            z = zC;
            j = j10;
            i = integer;
            mb7Var = this;
            jArrS = new long[0];
        }
        long[] jArr2 = jArrS;
        boolean z2 = z;
        long jV = mb7Var.v(jArr2, z2, new Function0() { // from class: com.oplus.aiunit.vision.lb7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(mb7.d(mediaExtractor, trackIndex));
            }
        });
        if (z2 || preferContainerSamples) {
            jArr = jArr2;
            j2 = jV;
            j3 = j13;
            j4 = j;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("skip last-sample probe requestedEndUs=");
            sb.append(j13);
            sb.append(" durationUs=");
            long j14 = j;
            sb.append(j14);
            tho.d("ExportSessionBuilder", sb.toString());
            jArr = jArr2;
            j2 = jV;
            j4 = j14;
            j3 = j13;
        }
        long jA = mb7Var.A(j2, j4, j3);
        long jMin2 = Math.min(j3, Math.min(j12, jA > 0 ? jA + 1 : Long.MAX_VALUE));
        long j15 = jMin2 - jMax;
        if (preferContainerSamples) {
            if (!(jArr.length == 0)) {
                long[] jArr3 = jArr;
                o(jArr3, jMax, jMin2);
                j5 = jMin2;
                iJ = j(jArr3, jMax, jMin2);
            }
        } else {
            j5 = jMin2;
            iJ = 0;
        }
        if (j15 <= 0) {
            j6 = jCoerceAtLeast;
            i2 = 0;
        } else {
            j6 = jCoerceAtLeast;
            i2 = i(j15, iCoerceAtLeast, j6);
        }
        if (preferContainerSamples && iJ > 0) {
            i2 = Math.max(iJ, i2);
        }
        if (i2 <= 0 || (!preferContainerSamples && endMs == null)) {
            pair = pairX;
            j7 = jMax;
            j8 = j5;
        } else {
            pair = pairX;
            j7 = jMax;
            j8 = jMax + (i2 * j6);
        }
        return new ExportSession(trackFormat, strC, i, integer2, iZ, iF, i3, iG, pairE.getFirst().intValue(), pairE.getSecond().intValue(), pair.getFirst().intValue(), pair.getSecond().intValue(), j7, j5, j8, j6, i2, null);
    }

    public final Pair<Integer, Integer> e(int sourceWidth, int sourceHeight, Integer targetWidth, Integer targetHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(sourceWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(sourceHeight, 1);
        Integer numValueOf = targetWidth != null ? Integer.valueOf(RangesKt.coerceAtLeast(targetWidth.intValue(), 1)) : null;
        Integer numValueOf2 = targetHeight != null ? Integer.valueOf(RangesKt.coerceAtLeast(targetHeight.intValue(), 1)) : null;
        if (numValueOf == null && numValueOf2 == null) {
            return TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2));
        }
        if (numValueOf != null && numValueOf2 == null) {
            return TuplesKt.to(numValueOf, Integer.valueOf(RangesKt.coerceAtLeast((int) ((numValueOf.intValue() * iCoerceAtLeast2) / iCoerceAtLeast), 1)));
        }
        if (numValueOf == null && numValueOf2 != null) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast((int) ((numValueOf2.intValue() * iCoerceAtLeast) / iCoerceAtLeast2), 1)), numValueOf2);
        }
        Intrinsics.checkNotNull(numValueOf);
        Intrinsics.checkNotNull(numValueOf2);
        return TuplesKt.to(numValueOf, numValueOf2);
    }

    public final int f(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format.containsKey("color-standard")) {
            return format.getInteger("color-standard");
        }
        return 1;
    }

    public final int g(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format.containsKey("color-transfer")) {
            return format.getInteger("color-transfer");
        }
        return 3;
    }

    @NotNull
    public final Pair<Integer, Integer> h(int srcWidth, int srcHeight, int rotationDegrees, @NotNull ExportMode exportMode) {
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        boolean z = rotationDegrees == 90 || rotationDegrees == 270;
        int i = a.$EnumSwitchMapping$0[exportMode.ordinal()];
        if (i == 1) {
            return z ? TuplesKt.to(Integer.valueOf(srcHeight), Integer.valueOf(srcWidth / 2)) : TuplesKt.to(Integer.valueOf(srcWidth / 2), Integer.valueOf(srcHeight));
        }
        if (i == 2) {
            return z ? TuplesKt.to(Integer.valueOf(srcHeight), Integer.valueOf(srcWidth)) : TuplesKt.to(Integer.valueOf(srcWidth), Integer.valueOf(srcHeight));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int i(long timelineSpanUs, int targetFps, long frameIntervalUs) {
        if (timelineSpanUs <= 0) {
            return 0;
        }
        return RangesKt.coerceAtLeast(Math.max((int) (((RangesKt.coerceAtLeast(targetFps, 1) * timelineSpanUs) + 999999) / 1000000), ((int) ((timelineSpanUs - 1) / RangesKt.coerceAtLeast(frameIntervalUs, 1L))) + 1), 1);
    }

    public final int j(@NotNull long[] containerSamplePtsUs, long startUs, long decodeEndUs) {
        Intrinsics.checkNotNullParameter(containerSamplePtsUs, "containerSamplePtsUs");
        int i = 0;
        for (long j : containerSamplePtsUs) {
            if (j >= startUs && j < decodeEndUs) {
                i++;
            }
        }
        return i;
    }

    @NotNull
    public final ExportMode k(boolean useSplitVideoSampling, boolean fusedStageHalfBgMode) {
        return (useSplitVideoSampling || fusedStageHalfBgMode) ? ExportMode.SPLIT_DEPTH : ExportMode.NORMAL;
    }

    public final int m(int minValue, int value) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(value, minValue);
        return iCoerceAtLeast % 2 == 0 ? iCoerceAtLeast : RangesKt.coerceAtLeast(iCoerceAtLeast + 1, minValue);
    }

    public final boolean n(long lastSampleUs, long durationUs, long requestedEndUs) {
        if (lastSampleUs <= 0) {
            return false;
        }
        long jMin = Math.min(requestedEndUs, durationUs > 0 ? durationUs : Long.MAX_VALUE);
        if (jMin == Long.MAX_VALUE) {
            return true;
        }
        return (durationUs <= 0 || jMin < durationUs - 1000000 || lastSampleUs >= durationUs / 2) && lastSampleUs >= jMin / 2;
    }

    public final void o(@NotNull long[] containerSamplePtsUs, long startUs, long decodeEndUs) {
        Intrinsics.checkNotNullParameter(containerSamplePtsUs, "containerSamplePtsUs");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (long j : containerSamplePtsUs) {
            if (j >= startUs && j < decodeEndUs) {
                arrayList.add(Long.valueOf(j));
            }
        }
        if (arrayList.size() <= 1) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            if (((Number) arrayList.get(i2)).longValue() < ((Number) arrayList.get(i2 - 1)).longValue()) {
                i++;
            }
        }
        if (i > 0) {
            tho.d("ExportSessionBuilder", "containerSamplePts demux pts regression count=" + i + " clipped=" + arrayList.size() + " raw=" + containerSamplePtsUs.length + " pumpUsesCfr=true");
        }
    }

    @NotNull
    public final Pair<MediaExtractor, Integer> p(@NotNull Context context, @NotNull Uri videoUri, @Nullable MediaExtractor previous) throws IOException {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (previous != null) {
                previous.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m4889constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(context, videoUri, (Map<String, String>) null);
        int iB = B(mediaExtractor);
        if (iB < 0) {
            throw new IllegalArgumentException("未找到视频轨道");
        }
        mediaExtractor.selectTrack(iB);
        return TuplesKt.to(mediaExtractor, Integer.valueOf(iB));
    }

    public final long q(@NotNull MediaExtractor extractor, int trackIndex) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        extractor.selectTrack(trackIndex);
        MediaFormat trackFormat = extractor.getTrackFormat(trackIndex);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        long jU = u(extractor, trackFormat.containsKey("durationUs") ? RangesKt.coerceAtLeast(trackFormat.getLong("durationUs"), 0L) : 0L);
        try {
            Result.Companion companion = Result.INSTANCE;
            extractor.seekTo(0L, 2);
            Result.m4889constructorimpl(Unit.INSTANCE);
            return jU;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
            return jU;
        }
    }

    public final int r(@NotNull MediaExtractor extractor, int trackIndex) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        return t(this, extractor, trackIndex, 0L, 0L, 12, null).length;
    }

    @NotNull
    public final long[] s(@NotNull MediaExtractor extractor, int trackIndex, long startUs, long untilUs) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        extractor.selectTrack(trackIndex);
        long jCoerceAtLeast = RangesKt.coerceAtLeast(startUs, 0L);
        if (jCoerceAtLeast > 0) {
            extractor.seekTo(jCoerceAtLeast, 0);
        }
        ArrayList arrayList = new ArrayList();
        try {
            do {
                long sampleTime = extractor.getSampleTime();
                if (sampleTime >= 0 && sampleTime < untilUs) {
                    if (sampleTime >= jCoerceAtLeast) {
                        arrayList.add(Long.valueOf(sampleTime));
                    }
                }
                break;
            } while (extractor.advance());
            break;
            Result.Companion companion = Result.INSTANCE;
            extractor.seekTo(0L, 2);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return CollectionsKt.toLongArray(arrayList);
    }

    public final long u(@NotNull MediaExtractor extractor, long durationUs) {
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        if (durationUs > 0) {
            extractor.seekTo(durationUs, 0);
        } else {
            extractor.seekTo(0L, 2);
        }
        long sampleTime = extractor.getSampleTime();
        if (sampleTime < 0 && durationUs > 0) {
            extractor.seekTo(0L, 2);
            sampleTime = extractor.getSampleTime();
        }
        while (extractor.advance()) {
            long sampleTime2 = extractor.getSampleTime();
            if (sampleTime2 < 0) {
                break;
            }
            sampleTime = sampleTime2;
        }
        return RangesKt.coerceAtLeast(sampleTime, 0L);
    }

    public final long v(@NotNull long[] containerSamplePtsUs, boolean probeLastSample, @NotNull Function0<Long> probe) {
        Intrinsics.checkNotNullParameter(containerSamplePtsUs, "containerSamplePtsUs");
        Intrinsics.checkNotNullParameter(probe, "probe");
        if (!(containerSamplePtsUs.length == 0)) {
            return ArraysKt.last(containerSamplePtsUs);
        }
        if (probeLastSample) {
            return probe.invoke().longValue();
        }
        return 0L;
    }

    @NotNull
    public final Pair<Integer, Integer> w(int contentWidth, int contentHeight, int outWidth, int outHeight, float maxScale) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(outWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(outHeight, 1);
        float f = iCoerceAtLeast;
        float f2 = iCoerceAtLeast2;
        float fCoerceAtMost = RangesKt.coerceAtMost(Math.max(1.0f, Math.min(RangesKt.coerceAtLeast(contentWidth, 1) / f, RangesKt.coerceAtLeast(contentHeight, 1) / f2)), RangesKt.coerceAtLeast(maxScale, 1.0f));
        return fCoerceAtMost <= 1.001f ? TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2)) : TuplesKt.to(Integer.valueOf(m(iCoerceAtLeast, MathKt.roundToInt(f * fCoerceAtMost))), Integer.valueOf(m(iCoerceAtLeast2, MathKt.roundToInt(f2 * fCoerceAtMost))));
    }

    @NotNull
    public final Pair<Integer, Integer> x(int contentWidth, int contentHeight, int outWidth, int outHeight) {
        return w(contentWidth, contentHeight, outWidth, outHeight, 4.0f);
    }

    @NotNull
    public final Pair<Integer, Integer> y(@NotNull Bitmap foreground, @Nullable Integer exportWidth, @Nullable Integer exportHeight) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        return e(RangesKt.coerceAtLeast(foreground.getWidth(), 1), RangesKt.coerceAtLeast(foreground.getHeight(), 1), exportWidth, exportHeight);
    }

    public final int z(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return (((format.containsKey("rotation-degrees") ? format.getInteger("rotation-degrees") : 0) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
    }
}
