package com.heytap.sports.track.worker;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.view.Display;
import android.view.Surface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sports.R$raw;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lho;
import com.oplus.aiunit.vision.oth;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u001f\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0011\u0010'\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b'\u0010\u0010J\u000f\u0010(\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010\u0003J+\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0+2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00103R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010=R\u0016\u0010@\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010?R\u0016\u0010A\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010?R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010ER\u0016\u0010G\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010?R\u0016\u0010H\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010?R\u0016\u0010J\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010IR\u0016\u0010K\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010IR\u0016\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\u0018\u0010P\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010OR\u0016\u0010R\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010?R\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010BR\u001c\u0010_\u001a\n \\*\u0004\u0018\u00010[0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010B¨\u0006c"}, d2 = {"Lcom/heytap/sports/track/worker/b;", "", "<init>", "()V", "Landroid/media/projection/MediaProjection;", "projection", "Landroid/os/Handler;", "handler", "Landroid/hardware/display/VirtualDisplay;", "e", "(Landroid/media/projection/MediaProjection;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;", "Landroid/view/Display;", "d", "()Landroid/view/Display;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "", "keep", "", "n", "(Z)V", "saveName", "audioFilePath", "c", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "", "g", "()I", "j", "index", "Landroid/media/MediaCodec$BufferInfo;", "bufferInfo", "f", "(ILandroid/media/MediaCodec$BufferInfo;)V", TtmlNode.TAG_P, CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_HLS, "k", "srcW", "srcH", "Lkotlin/Pair;", "b", "(II)Lkotlin/Pair;", "Landroid/content/Context;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "context", "Landroid/media/MediaCodec;", "Landroid/media/MediaCodec;", "encoder", "Landroid/view/Surface;", "Landroid/view/Surface;", "surface", "Landroid/media/MediaMuxer;", "Landroid/media/MediaMuxer;", "muxer", "Landroid/hardware/display/VirtualDisplay;", "virtualDisplay", "Landroid/media/projection/MediaProjection;", "mediaProjection", "I", "videoTrackIndex", "audioTrackIndex", "Z", "muxerStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "recording", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Ljava/lang/String;", "tempFilePath", "saveFilePath", "o", "keepVideo", "Landroid/media/MediaExtractor;", "Landroid/media/MediaExtractor;", "audioExtractor", "q", "audioSelectedTrack", "", "r", "J", "videoTimeUs", CmcdData.STREAMING_FORMAT_SS, "videoStartTimeUs", "t", "hasAudio", "Ljava/nio/ByteBuffer;", "kotlin.jvm.PlatformType", "u", "Ljava/nio/ByteBuffer;", "audioBuffer", "v", "deferSurfaceAttach", "w", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int x = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public MediaCodec encoder;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Surface surface;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MediaMuxer muxer;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public VirtualDisplay virtualDisplay;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public MediaProjection mediaProjection;

    /* renamed from: g, reason: from kotlin metadata */
    public int videoTrackIndex;

    /* renamed from: h, reason: from kotlin metadata */
    public int audioTrackIndex;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean muxerStarted;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean recording;

    /* renamed from: k, reason: from kotlin metadata */
    public int width;

    /* renamed from: l, reason: from kotlin metadata */
    public int height;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String tempFilePath;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String saveFilePath;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean keepVideo;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public MediaExtractor audioExtractor;

    /* renamed from: q, reason: from kotlin metadata */
    public int audioSelectedTrack;

    /* renamed from: r, reason: from kotlin metadata */
    public long videoTimeUs;

    /* renamed from: s, reason: from kotlin metadata */
    public long videoStartTimeUs;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean hasAudio;

    /* renamed from: u, reason: from kotlin metadata */
    public final ByteBuffer audioBuffer;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean deferSurfaceAttach;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/heytap/sports/track/worker/b$a;", "", "<init>", "()V", "", "saveName", "audioFilePath", "Lcom/heytap/sports/track/worker/b;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/sports/track/worker/b;", "", "srcW", "srcH", "", "c", "(II)Z", "value", "b", "(I)I", "TAG", "Ljava/lang/String;", "MIME_TYPE", "FRAME_RATE", "I", "IFRAME_INTERVAL", "", "TIMEOUT_US", "J", "DISPLAY_NAME", "MAX_AVC_MACROBLOCKS", "MAX_ENCODE_LONG_SIDE", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.track.worker.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int b(int value) {
            return ((value + 15) / 16) * 16;
        }

        public final boolean c(int srcW, int srcH) {
            return (b(RangesKt.coerceAtLeast(srcW, 16)) / 16) * (b(RangesKt.coerceAtLeast(srcH, 16)) / 16) > 8192;
        }

        @NotNull
        public final b d(@NotNull String saveName, @Nullable String audioFilePath) throws IOException {
            Intrinsics.checkNotNullParameter(saveName, "saveName");
            b bVar = new b();
            bVar.c(saveName, audioFilePath);
            return bVar;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/heytap/sports/track/worker/b$b", "Landroid/media/projection/MediaProjection$Callback;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.track.worker.b$b, reason: collision with other inner class name */
    public static final class C0498b extends MediaProjection.Callback {
    }

    public b() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        this.context = contextA;
        this.recording = new AtomicBoolean(false);
        this.tempFilePath = "";
        this.saveFilePath = "";
        this.videoStartTimeUs = -1L;
        this.audioBuffer = ByteBuffer.allocate(2097152);
    }

    public static /* synthetic */ void o(b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        bVar.n(z);
    }

    public final Pair<Integer, Integer> b(int srcW, int srcH) {
        Companion companion = INSTANCE;
        int iB = companion.b(RangesKt.coerceAtLeast(srcW, 16));
        int iB2 = companion.b(RangesKt.coerceAtLeast(srcH, 16));
        if ((iB / 16) * (iB2 / 16) <= 8192) {
            return TuplesKt.to(Integer.valueOf(iB), Integer.valueOf(iB2));
        }
        float fCoerceAtMost = RangesKt.coerceAtMost(r1, 1920) / RangesKt.coerceAtLeast(Math.max(srcW, srcH), 1);
        int iB3 = companion.b(RangesKt.coerceAtLeast((int) (srcW * fCoerceAtMost), 16));
        int iB4 = companion.b(RangesKt.coerceAtLeast((int) (srcH * fCoerceAtMost), 16));
        while ((iB3 / 16) * (iB4 / 16) > 8192 && iB3 > 16 && iB4 > 16) {
            Companion companion2 = INSTANCE;
            iB3 = companion2.b(RangesKt.coerceAtLeast((int) (iB3 * 0.95f), 16));
            iB4 = companion2.b(RangesKt.coerceAtLeast((int) (iB4 * 0.95f), 16));
        }
        return TuplesKt.to(Integer.valueOf(iB3), Integer.valueOf(iB4));
    }

    public final void c(String saveName, String audioFilePath) throws IOException {
        int iE = oth.e(this.context);
        int iD = oth.d(this.context);
        Pair<Integer, Integer> pairB = b(iE, iD);
        this.width = pairB.getFirst().intValue();
        int iIntValue = pairB.getSecond().intValue();
        this.height = iIntValue;
        f2b.o("MediaEncoder", "configure screen=" + iE + "x" + iD + " encode=" + this.width + "x" + iIntValue);
        lho lhoVar = lho.a;
        this.tempFilePath = lhoVar.e();
        this.saveFilePath = lhoVar.d(saveName);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, this.width, this.height);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.width * 3 * this.height);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
        Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "apply(...)");
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
        this.encoder = mediaCodecCreateEncoderByType;
        boolean z = true;
        if (mediaCodecCreateEncoderByType != null) {
            try {
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            } catch (Exception e) {
                f2b.g("MediaEncoder", "configure error " + e.getMessage());
                MediaCodec mediaCodec = this.encoder;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    return;
                }
                return;
            }
        }
        MediaCodec mediaCodec2 = this.encoder;
        this.surface = mediaCodec2 != null ? mediaCodec2.createInputSurface() : null;
        this.muxer = new MediaMuxer(this.tempFilePath, 0);
        if (audioFilePath == null) {
            z = false;
        }
        this.hasAudio = z;
        if (z) {
            Intrinsics.checkNotNull(audioFilePath);
            i(audioFilePath);
        }
    }

    @NotNull
    public final Display d() {
        Object systemService = this.context.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        this.deferSurfaceAttach = true;
        VirtualDisplay virtualDisplayCreateVirtualDisplay = ((DisplayManager) systemService).createVirtualDisplay("MediaEncoderDisplay", this.width, this.height, this.context.getResources().getDisplayMetrics().densityDpi, null, 8);
        if (virtualDisplayCreateVirtualDisplay == null) {
            throw new IllegalStateException("创建 VirtualDisplay 失败");
        }
        this.virtualDisplay = virtualDisplayCreateVirtualDisplay;
        Intrinsics.checkNotNull(virtualDisplayCreateVirtualDisplay);
        Display display = virtualDisplayCreateVirtualDisplay.getDisplay();
        Intrinsics.checkNotNullExpressionValue(display, "getDisplay(...)");
        return display;
    }

    @Nullable
    public final VirtualDisplay e(@NotNull MediaProjection projection, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mediaProjection = projection;
        if (Build.VERSION.SDK_INT >= 34) {
            projection.registerCallback(new C0498b(), handler);
        }
        VirtualDisplay virtualDisplayCreateVirtualDisplay = projection.createVirtualDisplay("MediaEncoderDisplay", this.width, this.height, this.context.getResources().getDisplayMetrics().densityDpi, 1, this.surface, null, null);
        this.virtualDisplay = virtualDisplayCreateVirtualDisplay;
        return virtualDisplayCreateVirtualDisplay;
    }

    public final void f(int index, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer outputBuffer;
        MediaCodec mediaCodec = this.encoder;
        if (mediaCodec == null || (outputBuffer = mediaCodec.getOutputBuffer(index)) == null) {
            return;
        }
        if ((bufferInfo.flags & 2) != 0) {
            bufferInfo.size = 0;
        }
        if (bufferInfo.size == 0) {
            return;
        }
        if (this.videoStartTimeUs < 0) {
            this.videoStartTimeUs = bufferInfo.presentationTimeUs;
        }
        this.videoTimeUs = bufferInfo.presentationTimeUs;
        int i = bufferInfo.offset;
        outputBuffer.position(i);
        outputBuffer.limit(i + bufferInfo.size);
        MediaMuxer mediaMuxer = this.muxer;
        if (mediaMuxer != null) {
            mediaMuxer.writeSampleData(this.videoTrackIndex, outputBuffer, bufferInfo);
        }
        if (this.hasAudio) {
            p();
        }
    }

    public final int g() {
        MediaExtractor mediaExtractor = this.audioExtractor;
        if (mediaExtractor == null) {
            return 0;
        }
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            if (string != null && StringsKt.startsWith$default(string, "audio/", false, 2, (Object) null)) {
                return i;
            }
        }
        return 0;
    }

    public final String h() {
        if (!this.keepVideo) {
            new File(this.tempFilePath).delete();
            return null;
        }
        lho lhoVar = lho.a;
        f2b.o("MediaEncoder", "isMoveSuccess= " + lhoVar.c(this.context, this.tempFilePath, this.saveFilePath));
        lhoVar.f(this.context, this.saveFilePath);
        return this.saveFilePath;
    }

    public final void i(String audioFilePath) throws Resources.NotFoundException, IOException {
        this.audioExtractor = new MediaExtractor();
        if (audioFilePath.length() == 0) {
            f2b.o("MediaEncoder", "prepareAudioTrack: using default background music");
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.context.getResources().openRawResourceFd(R$raw.sport_track_video_back_music);
            try {
                MediaExtractor mediaExtractor = this.audioExtractor;
                Intrinsics.checkNotNull(mediaExtractor);
                mediaExtractor.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(assetFileDescriptorOpenRawResourceFd, null);
            } finally {
            }
        } else {
            f2b.o("MediaEncoder", "prepareAudioTrack: filePath = " + audioFilePath);
            MediaExtractor mediaExtractor2 = this.audioExtractor;
            Intrinsics.checkNotNull(mediaExtractor2);
            mediaExtractor2.setDataSource(audioFilePath);
        }
        this.audioSelectedTrack = g();
        MediaExtractor mediaExtractor3 = this.audioExtractor;
        Intrinsics.checkNotNull(mediaExtractor3);
        mediaExtractor3.selectTrack(this.audioSelectedTrack);
    }

    public final void j() throws InterruptedException {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        MediaCodec mediaCodec = this.encoder;
        if (mediaCodec != null) {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer == -2) {
                f2b.o("MediaEncoder", "INFO_OUTPUT_FORMAT_CHANGED");
                l();
                return;
            }
            if (iDequeueOutputBuffer == -1) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            } else if (iDequeueOutputBuffer >= 0) {
                if (!this.muxerStarted) {
                    f2b.o("MediaEncoder", "MediaMuxer not started, dropping buffer");
                } else {
                    f(iDequeueOutputBuffer, bufferInfo);
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
            }
        }
    }

    public final void k() {
        f2b.o("MediaEncoder", "release");
        try {
            MediaExtractor mediaExtractor = this.audioExtractor;
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            MediaCodec mediaCodec = this.encoder;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.encoder;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            MediaProjection mediaProjection = this.mediaProjection;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
            VirtualDisplay virtualDisplay = this.virtualDisplay;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
            MediaMuxer mediaMuxer = this.muxer;
            if (mediaMuxer != null) {
                mediaMuxer.release();
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "release error";
            }
            f2b.g("MediaEncoder", message);
        }
        this.encoder = null;
        this.surface = null;
        this.muxer = null;
        this.virtualDisplay = null;
        this.mediaProjection = null;
        this.audioExtractor = null;
    }

    public final void l() {
        MediaMuxer mediaMuxer;
        MediaExtractor mediaExtractor;
        if (this.muxerStarted) {
            f2b.o("MediaEncoder", "output format already changed!");
            return;
        }
        MediaCodec mediaCodec = this.encoder;
        if (mediaCodec == null || (mediaMuxer = this.muxer) == null) {
            return;
        }
        this.videoTrackIndex = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
        if (this.hasAudio && (mediaExtractor = this.audioExtractor) != null) {
            Intrinsics.checkNotNull(mediaExtractor);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(this.audioSelectedTrack);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            this.audioTrackIndex = mediaMuxer.addTrack(trackFormat);
        }
        mediaMuxer.start();
        this.muxerStarted = true;
        f2b.o("MediaEncoder", "started media muxer, videoIndex=" + this.videoTrackIndex + ", audioIndex=" + this.audioTrackIndex);
    }

    @Nullable
    public final String m() {
        VirtualDisplay virtualDisplay;
        MediaCodec mediaCodec = this.encoder;
        if (mediaCodec != null) {
            mediaCodec.start();
        }
        if (this.deferSurfaceAttach && (virtualDisplay = this.virtualDisplay) != null) {
            virtualDisplay.setSurface(this.surface);
        }
        this.recording.set(true);
        while (this.recording.get()) {
            try {
                j();
            } catch (Exception e) {
                f2b.o("MediaEncoder", "recordFrame error: " + e.getMessage());
            }
        }
        k();
        return h();
    }

    public final void n(boolean keep) {
        this.keepVideo = keep;
        this.recording.set(false);
    }

    public final void p() {
        MediaMuxer mediaMuxer;
        MediaExtractor mediaExtractor = this.audioExtractor;
        if (mediaExtractor == null || (mediaMuxer = this.muxer) == null) {
            return;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long j = this.videoTimeUs - this.videoStartTimeUs;
        while (true) {
            int sampleData = mediaExtractor.readSampleData(this.audioBuffer, 0);
            if (sampleData < 0 || mediaExtractor.getSampleTime() > j) {
                return;
            }
            bufferInfo.offset = 0;
            bufferInfo.size = sampleData;
            bufferInfo.flags = 1;
            bufferInfo.presentationTimeUs = this.videoStartTimeUs + mediaExtractor.getSampleTime();
            mediaMuxer.writeSampleData(this.audioTrackIndex, this.audioBuffer, bufferInfo);
            mediaExtractor.advance();
        }
    }
}
