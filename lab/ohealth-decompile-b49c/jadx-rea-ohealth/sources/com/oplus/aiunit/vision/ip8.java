package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.pq8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 92\u00020\u0001:\u0001hB\u0083\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b\u0012µ\u0001\u0010\u001b\u001a°\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010#J\u0015\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0014¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u00101J-\u00105\u001a\u00020\n2\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00103\u001a\u00020%2\b\b\u0002\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020%2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CRÃ\u0001\u0010\u001b\u001a°\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010L\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010HR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010UR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010HR\u0016\u0010c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010HR\u0018\u0010d\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010OR\u0018\u0010g\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010f¨\u0006i"}, d2 = {"Lcom/oplus/aiunit/vision/ip8;", "Lcom/oplus/aiunit/vision/rb3;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "videoUri", "Landroid/view/Surface;", "outputSurface", "Lkotlin/Function1;", "", "", "onPositionMs", "", "onError", "Lkotlin/Function8;", "", "Lkotlin/ParameterName;", "name", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "colorStandard", "colorTransfer", "colorRange", "bitDepth", "", "hdrPeakLuminance", "onVideoSizeKnown", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Landroid/view/Surface;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function8;)V", "positionMs", "mode", "C", "(JJ)V", "u", "()J", "v", "", "active", "D", "(Z)V", "b", "()V", CmcdData.STREAM_TYPE_LIVE, "x", "()Z", "playbackBaseUs", "lastPtsUs", ExifInterface.LONGITUDE_EAST, "(JJ)J", "startUs", "publishSourceMeta", "initialSeekMode", "y", "(JZJ)V", "Lcom/oplus/aiunit/vision/pq8$b$b;", "rebuild", "w", "(Lcom/oplus/aiunit/vision/pq8$b$b;)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "d", "Landroid/content/Context;", "e", "Landroid/net/Uri;", "f", "Landroid/view/Surface;", "g", "Lkotlin/jvm/functions/Function1;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function8;", "j", "I", "sourceWidth", "k", "sourceHeight", "sourceRotationDegrees", "Lcom/oplus/aiunit/vision/nq8;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/nq8;", "sourceColorInfo", "n", "effectiveColorInfo", "Ljava/util/concurrent/atomic/AtomicLong;", "o", "Ljava/util/concurrent/atomic/AtomicLong;", "durationUs", TtmlNode.TAG_P, "currentPtsUs", "Lcom/oplus/aiunit/vision/pq8;", "q", "Lcom/oplus/aiunit/vision/pq8;", "seekController", "r", "J", "decoderSessionId", CmcdData.STREAMING_FORMAT_SS, "lastReportedWidth", "t", "lastReportedHeight", "lastReportedColorInfo", "Landroid/media/MediaFormat;", "Landroid/media/MediaFormat;", "configuredInputFormat", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHdrSdrCodecPreviewPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrCodecPreviewPlayer.kt\ncom/heytap/health/video/internal/playback/HdrSdrCodecPreviewPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1#2:416\n*E\n"})
/* loaded from: classes10.dex */
public final class ip8 extends rb3 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Uri videoUri;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Surface outputSurface;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Unit> onPositionMs;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<Throwable, Unit> onError;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function8<Integer, Integer, Integer, Integer, Integer, Integer, Integer, Float, Unit> onVideoSizeKnown;

    /* renamed from: j, reason: from kotlin metadata */
    public int sourceWidth;

    /* renamed from: k, reason: from kotlin metadata */
    public int sourceHeight;

    /* renamed from: l, reason: from kotlin metadata */
    public int sourceRotationDegrees;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public HdrSdrPreviewColorInfo sourceColorInfo;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public HdrSdrPreviewColorInfo effectiveColorInfo;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong durationUs;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong currentPtsUs;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final pq8 seekController;

    /* renamed from: r, reason: from kotlin metadata */
    public volatile long decoderSessionId;

    /* renamed from: s, reason: from kotlin metadata */
    public int lastReportedWidth;

    /* renamed from: t, reason: from kotlin metadata */
    public int lastReportedHeight;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public HdrSdrPreviewColorInfo lastReportedColorInfo;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public MediaFormat configuredInputFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ip8(@NotNull Context context, @NotNull Uri videoUri, @NotNull Surface outputSurface, @NotNull Function1<? super Long, Unit> onPositionMs, @NotNull Function1<? super Throwable, Unit> onError, @NotNull Function8<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Float, Unit> onVideoSizeKnown) {
        super("hdr-sdr-preview-player");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(outputSurface, "outputSurface");
        Intrinsics.checkNotNullParameter(onPositionMs, "onPositionMs");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onVideoSizeKnown, "onVideoSizeKnown");
        this.context = context;
        this.videoUri = videoUri;
        this.outputSurface = outputSurface;
        this.onPositionMs = onPositionMs;
        this.onError = onError;
        this.onVideoSizeKnown = onVideoSizeKnown;
        HdrSdrPreviewColorInfo hdrSdrPreviewColorInfo = new HdrSdrPreviewColorInfo(1, 3, 2, 8, 1000.0f);
        this.sourceColorInfo = hdrSdrPreviewColorInfo;
        this.effectiveColorInfo = hdrSdrPreviewColorInfo;
        AtomicLong atomicLong = new AtomicLong(0L);
        this.durationUs = atomicLong;
        AtomicLong atomicLong2 = new AtomicLong(0L);
        this.currentPtsUs = atomicLong2;
        this.seekController = new pq8(atomicLong, atomicLong2, new Function0() { // from class: com.oplus.aiunit.vision.hp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ip8.B(this.i);
            }
        });
        this.lastReportedWidth = -1;
        this.lastReportedHeight = -1;
    }

    public static final Unit B(ip8 ip8Var) {
        ip8Var.i();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void z(ip8 ip8Var, long j, boolean z, long j2, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ip8Var.y(j, z, j2);
    }

    public final void A() throws MediaCodec.CryptoException {
        MediaExtractor mediaExtractorD;
        MediaCodec mediaCodecC = c();
        if (mediaCodecC == null || (mediaExtractorD = d()) == null) {
            return;
        }
        mediaCodecC.flush();
        MediaFormat mediaFormat = this.configuredInputFormat;
        if (mediaFormat != null) {
            j97.h(j97.a, mediaCodecC, mediaFormat, 0L, 4, null);
        }
        mediaExtractorD.seekTo(0L, 0);
        this.currentPtsUs.set(0L);
    }

    public final void C(long positionMs, long mode) {
        this.seekController.j(positionMs, mode);
    }

    public final void D(boolean active) {
        this.seekController.k(active);
    }

    public final long E(long playbackBaseUs, long lastPtsUs) {
        if (e()) {
            return playbackBaseUs;
        }
        while (!e() && !f() && !this.seekController.e() && !this.seekController.f()) {
            s(100L);
        }
        return (System.nanoTime() / 1000) - lastPtsUs;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0412, code lost:
    
        l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0415, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if (r1.w((com.oplus.aiunit.vision.pq8.b.Rebuild) r6) == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        r2 = (java.lang.System.nanoTime() / r23) - ((com.oplus.aiunit.vision.pq8.b.Rebuild) r6).getSeekUs();
        r13 = ((com.oplus.aiunit.vision.pq8.b.Rebuild) r6).getSeekUs();
     */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022b  */
    @Override // com.oplus.aiunit.vision.rb3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() throws Throwable {
        String str;
        long j;
        long jNanoTime;
        long seekUs;
        long j2;
        MediaExtractor mediaExtractorD;
        String str2;
        long j3;
        String str3;
        String str4;
        String str5;
        String str6;
        long j4;
        boolean z;
        int iDequeueInputBuffer;
        ByteBuffer inputBuffer;
        String str7 = "color-range";
        String str8 = "HdrSdrCodecPreviewPlayer";
        String str9 = DBTableConstants.DBFamilyMemberInfoTable.HEIGHT;
        String str10 = "width";
        String str11 = "color-standard";
        ip8 ip8Var = this;
        try {
            try {
                try {
                    z(ip8Var, 0L, false, 0L, 7, null);
                    try {
                        j = 1000;
                        jNanoTime = System.nanoTime() / 1000;
                        seekUs = 0;
                    } catch (InterruptedException unused) {
                        ip8Var = this;
                    }
                } catch (Throwable th) {
                    th = th;
                    ip8Var = this;
                    ip8Var.l();
                    throw th;
                }
            } catch (InterruptedException unused2) {
            }
        } catch (Exception e) {
            e = e;
            str = str8;
        }
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (ip8Var.f()) {
                    break loop0;
                }
                jNanoTime = ip8Var.E(jNanoTime, seekUs);
                j2 = j;
                MediaCodec mediaCodecC = ip8Var.c();
                if (mediaCodecC != null && (mediaExtractorD = ip8Var.d()) != null) {
                    if (!ip8Var.seekController.m()) {
                        pq8.b bVarC = ip8Var.seekController.c(mediaCodecC, mediaExtractorD, z2);
                        if (!(bVarC instanceof pq8.b.c)) {
                            if (bVarC instanceof pq8.b.Rebuild) {
                                try {
                                    break;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ip8Var.l();
                                    throw th;
                                }
                            }
                            if (!(bVarC instanceof pq8.b.Applied)) {
                                str2 = str8;
                                if (bVarC != null) {
                                    str = str2;
                                    throw new NoWhenBranchMatchedException();
                                }
                                e = e;
                                tho.b(str, "decoder loop exit: " + e.getMessage());
                                ip8Var = this;
                                ip8Var.onError.invoke(e);
                                ip8Var.l();
                                return;
                            }
                            try {
                                if (((pq8.b.Applied) bVarC).getNoFlushFollow()) {
                                    str2 = str8;
                                } else {
                                    jNanoTime = (System.nanoTime() / j2) - ((pq8.b.Applied) bVarC).getSeekUs();
                                    seekUs = ((pq8.b.Applied) bVarC).getSeekUs();
                                    str2 = str8;
                                    try {
                                        ip8Var.currentPtsUs.set(((pq8.b.Applied) bVarC).getSeekUs());
                                        MediaFormat mediaFormat = ip8Var.configuredInputFormat;
                                        if (mediaFormat != null) {
                                            j97.h(j97.a, mediaCodecC, mediaFormat, 0L, 4, null);
                                        }
                                        z2 = false;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str = str2;
                                        tho.b(str, "decoder loop exit: " + e.getMessage());
                                        ip8Var = this;
                                        ip8Var.onError.invoke(e);
                                        ip8Var.l();
                                        return;
                                    }
                                }
                                ip8Var.seekController.g(((pq8.b.Applied) bVarC).getSeekUs(), ((pq8.b.Applied) bVarC).getSeekToken(), ((pq8.b.Applied) bVarC).getSeekRequestNs(), ((pq8.b.Applied) bVarC).getSeekMode(), ip8Var.decoderSessionId);
                            } catch (Exception e3) {
                                e = e3;
                                str2 = str8;
                            }
                            if (z2 || ip8Var.x()) {
                                if (z2 || (iDequeueInputBuffer = mediaCodecC.dequeueInputBuffer(10000L)) < 0 || (inputBuffer = mediaCodecC.getInputBuffer(iDequeueInputBuffer)) == null) {
                                    j3 = jNanoTime;
                                } else {
                                    int sampleData = mediaExtractorD.readSampleData(inputBuffer, 0);
                                    long sampleTime = mediaExtractorD.getSampleTime();
                                    j97 j97Var = j97.a;
                                    boolean zE = j97.e(j97Var, sampleData, sampleTime, 0L, 4, null);
                                    j3 = jNanoTime;
                                    if (zE) {
                                        mediaCodecC.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                        mediaCodecC = mediaCodecC;
                                        z2 = true;
                                    } else {
                                        mediaCodecC.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, j97Var.f(sampleTime), 0);
                                        mediaCodecC = mediaCodecC;
                                        mediaExtractorD.advance();
                                    }
                                }
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                int iDequeueOutputBuffer = mediaCodecC.dequeueOutputBuffer(bufferInfo, 10000L);
                                if (iDequeueOutputBuffer >= 0) {
                                    long jCoerceAtLeast = RangesKt.coerceAtLeast(bufferInfo.presentationTimeUs, 0L);
                                    if ((bufferInfo.flags & 4) != 0) {
                                        mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        if (ip8Var.e()) {
                                            ip8Var.A();
                                            jNanoTime = System.nanoTime() / j2;
                                            seekUs = 0;
                                            z2 = false;
                                        } else {
                                            jNanoTime = j3;
                                        }
                                    } else if (bufferInfo.size >= 0) {
                                        if (ip8Var.seekController.l(jCoerceAtLeast, ip8Var.decoderSessionId)) {
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        } else if (ip8Var.e() || ip8Var.seekController.getSeekInFlight()) {
                                            if (ip8Var.e() && !ip8Var.seekController.getSeekInFlight()) {
                                                long jNanoTime2 = jCoerceAtLeast - ((System.nanoTime() / j2) - j3);
                                                if (jNanoTime2 > 0) {
                                                    ip8Var.q(jNanoTime2);
                                                }
                                            }
                                            ip8Var.currentPtsUs.set(jCoerceAtLeast);
                                            ip8Var.onPositionMs.invoke(Long.valueOf(jCoerceAtLeast / j2));
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, true);
                                            if (ip8Var.seekController.getSeekInFlight()) {
                                                ip8Var.seekController.h(jCoerceAtLeast);
                                            }
                                            seekUs = jCoerceAtLeast;
                                            j = j2;
                                            str8 = str2;
                                            jNanoTime = j3;
                                        } else {
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        }
                                        str3 = str7;
                                        str4 = str9;
                                        str5 = str10;
                                        str6 = str11;
                                        j4 = seekUs;
                                        z = z2;
                                        str = str2;
                                        str8 = str;
                                        str7 = str3;
                                        str9 = str4;
                                        str10 = str5;
                                        str11 = str6;
                                        z2 = z;
                                        seekUs = j4;
                                        j = j2;
                                        jNanoTime = j3;
                                        ip8Var = this;
                                    } else {
                                        mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        str3 = str7;
                                        str4 = str9;
                                        str5 = str10;
                                        str6 = str11;
                                        j4 = seekUs;
                                        z = z2;
                                        str = str2;
                                        str8 = str;
                                        str7 = str3;
                                        str9 = str4;
                                        str10 = str5;
                                        str11 = str6;
                                        z2 = z;
                                        seekUs = j4;
                                        j = j2;
                                        jNanoTime = j3;
                                        ip8Var = this;
                                    }
                                } else if (iDequeueOutputBuffer == -2) {
                                    MediaFormat outputFormat = mediaCodecC.getOutputFormat();
                                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                                    int integer = outputFormat.containsKey(str10) ? outputFormat.getInteger(str10) : ip8Var.sourceWidth;
                                    int integer2 = outputFormat.containsKey(str9) ? outputFormat.getInteger(str9) : ip8Var.sourceHeight;
                                    oq8 oq8Var = oq8.a;
                                    HdrSdrPreviewColorInfo hdrSdrPreviewColorInfoC = oq8Var.c(outputFormat);
                                    boolean z3 = outputFormat.containsKey(str11) || outputFormat.containsKey("color-transfer");
                                    HdrSdrPreviewColorInfo hdrSdrPreviewColorInfoB = z3 ? oq8Var.b(hdrSdrPreviewColorInfoC) : oq8Var.b(ip8Var.sourceColorInfo);
                                    ip8Var.effectiveColorInfo = hdrSdrPreviewColorInfoB;
                                    if (integer == ip8Var.lastReportedWidth && integer2 == ip8Var.lastReportedHeight && Intrinsics.areEqual(hdrSdrPreviewColorInfoB, ip8Var.lastReportedColorInfo)) {
                                        str3 = str7;
                                        str4 = str9;
                                        str5 = str10;
                                        str6 = str11;
                                        j4 = seekUs;
                                        z = z2;
                                        str = str2;
                                    } else {
                                        ip8Var.lastReportedWidth = integer;
                                        ip8Var.lastReportedHeight = integer2;
                                        ip8Var.lastReportedColorInfo = hdrSdrPreviewColorInfoB;
                                        ip8Var.onVideoSizeKnown.invoke(Integer.valueOf(integer), Integer.valueOf(integer2), Integer.valueOf(ip8Var.sourceRotationDegrees), Integer.valueOf(hdrSdrPreviewColorInfoB.getColorStandard()), Integer.valueOf(hdrSdrPreviewColorInfoB.getColorTransfer()), Integer.valueOf(hdrSdrPreviewColorInfoB.getColorRange()), Integer.valueOf(hdrSdrPreviewColorInfoB.getBitDepth()), Float.valueOf(hdrSdrPreviewColorInfoB.getHdrPeakLuminance()));
                                        long j5 = ip8Var.decoderSessionId;
                                        int integer3 = outputFormat.containsKey(str11) ? outputFormat.getInteger(str11) : -1;
                                        int integer4 = outputFormat.containsKey("color-transfer") ? outputFormat.getInteger("color-transfer") : -1;
                                        int integer5 = outputFormat.containsKey(str7) ? outputFormat.getInteger(str7) : -1;
                                        int colorStandard = ip8Var.sourceColorInfo.getColorStandard();
                                        str3 = str7;
                                        int colorTransfer = ip8Var.sourceColorInfo.getColorTransfer();
                                        str4 = str9;
                                        int colorRange = ip8Var.sourceColorInfo.getColorRange();
                                        str5 = str10;
                                        int bitDepth = ip8Var.sourceColorInfo.getBitDepth();
                                        str6 = str11;
                                        float hdrPeakLuminance = ip8Var.sourceColorInfo.getHdrPeakLuminance();
                                        j4 = seekUs;
                                        String str12 = z3 ? "decoder" : "source";
                                        z = z2;
                                        String str13 = "decoder output format changed: width=" + integer + " height=" + integer2 + " session=" + j5 + " decoderStandard=" + integer3 + " decoderTransfer=" + integer4 + " decoderRange=" + integer5 + " sourceStandard=" + colorStandard + " sourceTransfer=" + colorTransfer + " sourceRange=" + colorRange + " sourceBitDepth=" + bitDepth + " sourcePeak=" + hdrPeakLuminance + " effectiveFrom=" + str12 + " effectiveStandard=" + ip8Var.effectiveColorInfo.getColorStandard() + " effectiveTransfer=" + ip8Var.effectiveColorInfo.getColorTransfer() + " effectiveBitDepth=" + ip8Var.effectiveColorInfo.getBitDepth();
                                        str = str2;
                                        try {
                                            tho.d(str, str13);
                                        } catch (Exception e4) {
                                            e = e4;
                                        }
                                    }
                                    str8 = str;
                                    str7 = str3;
                                    str9 = str4;
                                    str10 = str5;
                                    str11 = str6;
                                    z2 = z;
                                    seekUs = j4;
                                    j = j2;
                                    jNanoTime = j3;
                                    ip8Var = this;
                                }
                            }
                            j = j2;
                            str8 = str2;
                        }
                    }
                    str8 = str8;
                    str7 = str7;
                    str9 = str9;
                    str10 = str10;
                    str11 = str11;
                    j = j2;
                    ip8Var = this;
                }
            }
            j = j2;
        }
    }

    @Override // com.oplus.aiunit.vision.rb3
    public void l() {
        super.l();
        this.seekController.i();
        this.effectiveColorInfo = oq8.a.b(this.sourceColorInfo);
        this.lastReportedWidth = -1;
        this.lastReportedHeight = -1;
        this.lastReportedColorInfo = null;
    }

    public final long u() {
        return RangesKt.coerceAtLeast(this.currentPtsUs.get(), 0L) / 1000;
    }

    public final long v() {
        return RangesKt.coerceAtLeast(this.durationUs.get(), 0L) / 1000;
    }

    public final boolean w(pq8.b.Rebuild rebuild) {
        try {
            l();
            y(rebuild.getSeekUs(), false, rebuild.getSeekMode());
            this.seekController.g(rebuild.getSeekUs(), rebuild.getSeekToken(), rebuild.getSeekRequestNs(), rebuild.getSeekMode(), this.decoderSessionId);
            return true;
        } catch (Throwable th) {
            tho.b("HdrSdrCodecPreviewPlayer", "decoder rebuild failed: " + th.getMessage());
            return false;
        }
    }

    public final boolean x() {
        return e() || this.seekController.e() || this.seekController.getSeekInFlight();
    }

    public final void y(long startUs, boolean publishSourceMeta, long initialSeekMode) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(this.context, this.videoUri, (Map<String, String>) null);
        int iN = n(mediaExtractor);
        if (iN < 0) {
            throw new IllegalArgumentException("No video track found");
        }
        mediaExtractor.selectTrack(iN);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iN);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        int integer = trackFormat.getInteger("width");
        int integer2 = trackFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
        if (trackFormat.containsKey("durationUs")) {
            this.durationUs.set(trackFormat.getLong("durationUs"));
        }
        int integer3 = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
        this.sourceWidth = integer;
        this.sourceHeight = integer2;
        this.sourceRotationDegrees = integer3;
        oq8 oq8Var = oq8.a;
        HdrSdrPreviewColorInfo hdrSdrPreviewColorInfoC = oq8Var.c(trackFormat);
        this.sourceColorInfo = hdrSdrPreviewColorInfoC;
        this.effectiveColorInfo = oq8Var.b(hdrSdrPreviewColorInfoC);
        if (publishSourceMeta) {
            this.onVideoSizeKnown.invoke(Integer.valueOf(integer), Integer.valueOf(integer2), Integer.valueOf(integer3), Integer.valueOf(hdrSdrPreviewColorInfoC.getColorStandard()), Integer.valueOf(hdrSdrPreviewColorInfoC.getColorTransfer()), Integer.valueOf(hdrSdrPreviewColorInfoC.getColorRange()), Integer.valueOf(hdrSdrPreviewColorInfoC.getBitDepth()), Float.valueOf(hdrSdrPreviewColorInfoC.getHdrPeakLuminance()));
        }
        String string = trackFormat.getString("mime");
        if (string == null) {
            throw new IllegalStateException("Missing mime");
        }
        String strC = j97.a.c(string);
        if (!Intrinsics.areEqual(strC, string)) {
            tho.d("HdrSdrCodecPreviewPlayer", "decoder mime fallback: " + string + " -> " + strC);
            trackFormat.setString("mime", strC);
        }
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(strC);
        Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
        p(mediaExtractor);
        o(mediaCodecCreateDecoderByType);
        mediaCodecCreateDecoderByType.configure(trackFormat, this.outputSurface, (MediaCrypto) null, 0);
        mediaCodecCreateDecoderByType.start();
        this.configuredInputFormat = trackFormat;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(startUs, 0L);
        mediaExtractor.seekTo(jCoerceAtLeast, initialSeekMode == 1 ? 2 : 0);
        this.currentPtsUs.set(jCoerceAtLeast);
        this.decoderSessionId++;
    }
}
