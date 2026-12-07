package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.os.SystemClock;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0000\u0018\u0000 K2\u00020\u0001:\u0002-.B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010$\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010,J1\u0010.\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u0014\u00103\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00104\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100R\u0014\u00105\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0014\u00106\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00100R\u0014\u00107\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00100R$\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u00109\u001a\u0004\b2\u0010\u0014R$\u0010>\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010=R$\u0010@\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b?\u0010=R$\u0010B\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010;\u001a\u0004\bA\u0010=R$\u0010D\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\bC\u0010=R$\u0010G\u001a\u00020\n2\u0006\u00108\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R$\u0010J\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bH\u00109\u001a\u0004\bI\u0010\u0014¨\u0006L"}, d2 = {"Lcom/oplus/aiunit/vision/pq8;", "", "Ljava/util/concurrent/atomic/AtomicLong;", "durationUs", "currentPtsUs", "Lkotlin/Function0;", "", "onWakeDecoder", "<init>", "(Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/functions/Function0;)V", "", "positionMs", "mode", "j", "(JJ)V", "", "active", "k", "(Z)V", "e", "()Z", "f", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/media/MediaCodec;", "localCodec", "Landroid/media/MediaExtractor;", "localExtractor", "inputEos", "Lcom/oplus/aiunit/vision/pq8$b;", "c", "(Landroid/media/MediaCodec;Landroid/media/MediaExtractor;Z)Lcom/oplus/aiunit/vision/pq8$b;", "seekUs", "seekToken", "seekRequestNs", "seekMode", "decoderSessionId", "g", "(JJJJJ)V", "ptsUs", CmcdData.STREAM_TYPE_LIVE, "(JJ)Z", CmcdData.STREAMING_FORMAT_HLS, "(J)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/media/MediaCodec;Landroid/media/MediaExtractor;JJ)Ljava/lang/Long;", "Ljava/util/concurrent/atomic/AtomicLong;", "Lkotlin/jvm/functions/Function0;", "d", "pendingSeekUs", "pendingSeekToken", "pendingSeekRequestNs", "pendingSeekMode", "seekTokenGenerator", "value", "Z", "seekInFlight", "J", "getSeekInFlightTargetUs", "()J", "seekInFlightTargetUs", "getSeekInFlightToken", "seekInFlightToken", "getSeekInFlightRequestNs", "seekInFlightRequestNs", "getSeekInFlightMode", "seekInFlightMode", "n", "getSeekInFlightSessionId", "seekInFlightSessionId", "o", "getScrubActive", "scrubActive", TtmlNode.TAG_P, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class pq8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong durationUs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong currentPtsUs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onWakeDecoder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong pendingSeekUs;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong pendingSeekToken;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong pendingSeekRequestNs;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong pendingSeekMode;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong seekTokenGenerator;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile boolean seekInFlight;

    /* renamed from: j, reason: from kotlin metadata */
    public volatile long seekInFlightTargetUs;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile long seekInFlightToken;

    /* renamed from: l, reason: from kotlin metadata */
    public volatile long seekInFlightRequestNs;

    /* renamed from: m, reason: from kotlin metadata */
    public volatile long seekInFlightMode;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile long seekInFlightSessionId;

    /* renamed from: o, reason: from kotlin metadata */
    public volatile boolean scrubActive;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/pq8$a;", "", "<init>", "()V", "", "durationNs", "", "b", "(J)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "SEEK_MODE_PRECISE", "J", "SEEK_MODE_PREVIEW", "SEEK_FRAME_TOLERANCE_US", "SEEK_PREVIEW_SKIP_TOLERANCE_US", "SEEK_PREVIEW_COMPLETE_TOLERANCE_US", "SEEK_PREVIEW_CONTINUOUS_FOLLOW_US", "SEEK_PREVIEW_PREEMPT_TIMEOUT_NS", "SEEK_IN_FLIGHT_PREEMPT_TIMEOUT_NS", "NO_PENDING_SEEK_TOKEN", "NO_PENDING_SEEK_US", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pq8$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String b(long durationNs) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(durationNs / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/pq8$b;", "", "<init>", "()V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/pq8$b$a;", "Lcom/oplus/aiunit/vision/pq8$b$b;", "Lcom/oplus/aiunit/vision/pq8$b$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/pq8$b$a;", "Lcom/oplus/aiunit/vision/pq8$b;", "", "seekUs", "seekToken", "seekRequestNs", "seekMode", "", "noFlushFollow", "<init>", "(JJJJZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "e", "()J", "b", "d", "c", "Z", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.pq8$b$a, reason: from toString */
        public static final /* data */ class Applied extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final long seekUs;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final long seekToken;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final long seekRequestNs;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            public final long seekMode;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            public final boolean noFlushFollow;

            public Applied(long j, long j2, long j3, long j4, boolean z) {
                super(null);
                this.seekUs = j;
                this.seekToken = j2;
                this.seekRequestNs = j3;
                this.seekMode = j4;
                this.noFlushFollow = z;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getNoFlushFollow() {
                return this.noFlushFollow;
            }

            /* renamed from: b, reason: from getter */
            public final long getSeekMode() {
                return this.seekMode;
            }

            /* renamed from: c, reason: from getter */
            public final long getSeekRequestNs() {
                return this.seekRequestNs;
            }

            /* renamed from: d, reason: from getter */
            public final long getSeekToken() {
                return this.seekToken;
            }

            /* renamed from: e, reason: from getter */
            public final long getSeekUs() {
                return this.seekUs;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Applied)) {
                    return false;
                }
                Applied applied = (Applied) other;
                return this.seekUs == applied.seekUs && this.seekToken == applied.seekToken && this.seekRequestNs == applied.seekRequestNs && this.seekMode == applied.seekMode && this.noFlushFollow == applied.noFlushFollow;
            }

            public int hashCode() {
                return (((((((Long.hashCode(this.seekUs) * 31) + Long.hashCode(this.seekToken)) * 31) + Long.hashCode(this.seekRequestNs)) * 31) + Long.hashCode(this.seekMode)) * 31) + Boolean.hashCode(this.noFlushFollow);
            }

            @NotNull
            public String toString() {
                return "Applied(seekUs=" + this.seekUs + ", seekToken=" + this.seekToken + ", seekRequestNs=" + this.seekRequestNs + ", seekMode=" + this.seekMode + ", noFlushFollow=" + this.noFlushFollow + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/pq8$b$b;", "Lcom/oplus/aiunit/vision/pq8$b;", "", "seekUs", "seekToken", "seekRequestNs", "seekMode", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "d", "()J", "b", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.pq8$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class Rebuild extends b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final long seekUs;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final long seekToken;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final long seekRequestNs;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            public final long seekMode;

            public Rebuild(long j, long j2, long j3, long j4) {
                super(null);
                this.seekUs = j;
                this.seekToken = j2;
                this.seekRequestNs = j3;
                this.seekMode = j4;
            }

            /* renamed from: a, reason: from getter */
            public final long getSeekMode() {
                return this.seekMode;
            }

            /* renamed from: b, reason: from getter */
            public final long getSeekRequestNs() {
                return this.seekRequestNs;
            }

            /* renamed from: c, reason: from getter */
            public final long getSeekToken() {
                return this.seekToken;
            }

            /* renamed from: d, reason: from getter */
            public final long getSeekUs() {
                return this.seekUs;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Rebuild)) {
                    return false;
                }
                Rebuild rebuild = (Rebuild) other;
                return this.seekUs == rebuild.seekUs && this.seekToken == rebuild.seekToken && this.seekRequestNs == rebuild.seekRequestNs && this.seekMode == rebuild.seekMode;
            }

            public int hashCode() {
                return (((((Long.hashCode(this.seekUs) * 31) + Long.hashCode(this.seekToken)) * 31) + Long.hashCode(this.seekRequestNs)) * 31) + Long.hashCode(this.seekMode);
            }

            @NotNull
            public String toString() {
                return "Rebuild(seekUs=" + this.seekUs + ", seekToken=" + this.seekToken + ", seekRequestNs=" + this.seekRequestNs + ", seekMode=" + this.seekMode + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/pq8$b$c;", "Lcom/oplus/aiunit/vision/pq8$b;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public pq8(@NotNull AtomicLong durationUs, @NotNull AtomicLong currentPtsUs, @NotNull Function0<Unit> onWakeDecoder) {
        Intrinsics.checkNotNullParameter(durationUs, "durationUs");
        Intrinsics.checkNotNullParameter(currentPtsUs, "currentPtsUs");
        Intrinsics.checkNotNullParameter(onWakeDecoder, "onWakeDecoder");
        this.durationUs = durationUs;
        this.currentPtsUs = currentPtsUs;
        this.onWakeDecoder = onWakeDecoder;
        this.pendingSeekUs = new AtomicLong(Long.MIN_VALUE);
        this.pendingSeekToken = new AtomicLong(-1L);
        this.pendingSeekRequestNs = new AtomicLong(0L);
        this.pendingSeekMode = new AtomicLong(0L);
        this.seekTokenGenerator = new AtomicLong(0L);
        this.seekInFlightTargetUs = Long.MIN_VALUE;
        this.seekInFlightToken = -1L;
    }

    public final Long a(MediaCodec localCodec, MediaExtractor localExtractor, long seekUs, long seekMode) {
        try {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            localCodec.flush();
            localExtractor.seekTo(seekUs, seekMode == 1 ? 2 : 0);
            return Long.valueOf(RangesKt.coerceAtLeast(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos, 0L));
        } catch (MediaCodec.CodecException e) {
            tho.b("HdrSdrCodecPreviewPlayer", "decoder seek flush failed, will rebuild codec: " + e.getMessage());
            return null;
        }
    }

    public final void b() {
        this.seekInFlight = false;
        this.seekInFlightTargetUs = Long.MIN_VALUE;
        this.seekInFlightToken = -1L;
        this.seekInFlightRequestNs = 0L;
        this.seekInFlightMode = 0L;
        this.seekInFlightSessionId = 0L;
    }

    @Nullable
    public final b c(@NotNull MediaCodec localCodec, @NotNull MediaExtractor localExtractor, boolean inputEos) {
        long j;
        Long lA;
        Intrinsics.checkNotNullParameter(localCodec, "localCodec");
        Intrinsics.checkNotNullParameter(localExtractor, "localExtractor");
        if (this.seekInFlight) {
            return null;
        }
        long andSet = this.pendingSeekUs.getAndSet(Long.MIN_VALUE);
        long andSet2 = this.pendingSeekToken.getAndSet(-1L);
        long andSet3 = this.pendingSeekRequestNs.getAndSet(0L);
        long j2 = this.pendingSeekMode.get();
        if (andSet == Long.MIN_VALUE) {
            return null;
        }
        long j3 = this.currentPtsUs.get();
        long j4 = andSet - j3;
        if (Math.abs(j4) <= (j2 == 1 ? 33000L : 1000L)) {
            tho.d("HdrSdrCodecPreviewPlayer", "decoder seek skip token=" + andSet2 + " targetUs=" + andSet + " currentUs=" + j3 + " reason=within_tolerance mode=" + j2);
            return b.c.a;
        }
        boolean z = j2 == 1 && this.scrubActive && andSet >= j3 && j4 <= 120000 && !inputEos;
        if (z) {
            lA = 0L;
            j = j2;
        } else {
            j = j2;
            lA = a(localCodec, localExtractor, andSet, j);
        }
        if (lA == null) {
            return new b.Rebuild(andSet, andSet2, andSet3, j);
        }
        long j5 = j;
        long jCoerceAtLeast = andSet3 > 0 ? RangesKt.coerceAtLeast(SystemClock.elapsedRealtimeNanos() - andSet3, 0L) : 0L;
        Companion companion = INSTANCE;
        tho.d("HdrSdrCodecPreviewPlayer", "decoder seek applied token=" + andSet2 + " seekUs=" + andSet + " queueDelayMs=" + companion.b(jCoerceAtLeast) + " applyCostMs=" + companion.b(lA.longValue()) + " mode=" + j5 + " noFlushFollow=" + z);
        return new b.Applied(andSet, andSet2, andSet3, j5, z);
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSeekInFlight() {
        return this.seekInFlight;
    }

    public final boolean e() {
        return this.pendingSeekUs.get() != Long.MIN_VALUE;
    }

    public final boolean f() {
        return this.seekInFlight;
    }

    public final void g(long seekUs, long seekToken, long seekRequestNs, long seekMode, long decoderSessionId) {
        this.seekInFlight = true;
        this.seekInFlightTargetUs = seekUs;
        this.seekInFlightToken = seekToken;
        this.seekInFlightRequestNs = seekRequestNs;
        this.seekInFlightMode = seekMode;
        this.seekInFlightSessionId = decoderSessionId;
    }

    public final boolean h(long ptsUs) {
        if (!this.seekInFlight) {
            return true;
        }
        if (this.seekInFlightMode == 1 && DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT + ptsUs < this.seekInFlightTargetUs) {
            return false;
        }
        long jCoerceAtLeast = this.seekInFlightRequestNs > 0 ? RangesKt.coerceAtLeast(SystemClock.elapsedRealtimeNanos() - this.seekInFlightRequestNs, 0L) : 0L;
        tho.d("HdrSdrCodecPreviewPlayer", "decoder seek render frame token=" + this.seekInFlightToken + " ptsUs=" + ptsUs + " targetUs=" + this.seekInFlightTargetUs + " diffUs=" + (ptsUs - this.seekInFlightTargetUs) + " totalMs=" + INSTANCE.b(jCoerceAtLeast) + " mode=" + this.seekInFlightMode);
        b();
        return true;
    }

    public final void i() {
        this.pendingSeekUs.set(Long.MIN_VALUE);
        this.pendingSeekToken.set(-1L);
        this.pendingSeekRequestNs.set(0L);
        this.pendingSeekMode.set(0L);
        b();
    }

    public final void j(long positionMs, long mode) {
        long j = this.durationUs.get();
        long jCoerceAtLeast = RangesKt.coerceAtLeast(positionMs, 0L) * 1000;
        if (j > 0) {
            jCoerceAtLeast = RangesKt.coerceAtMost(jCoerceAtLeast, j);
        }
        long jIncrementAndGet = this.seekTokenGenerator.incrementAndGet();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.pendingSeekToken.set(jIncrementAndGet);
        this.pendingSeekRequestNs.set(jElapsedRealtimeNanos);
        this.pendingSeekMode.set(mode);
        this.pendingSeekUs.set(jCoerceAtLeast);
        tho.d("HdrSdrCodecPreviewPlayer", "decoder seek enqueue token=" + jIncrementAndGet + " targetUs=" + jCoerceAtLeast + " durationUs=" + j + " mode=" + mode);
        this.onWakeDecoder.invoke();
    }

    public final void k(boolean active) {
        this.scrubActive = active;
        this.onWakeDecoder.invoke();
    }

    public final boolean l(long ptsUs, long decoderSessionId) {
        return (this.seekInFlight && this.seekInFlightSessionId == decoderSessionId) ? this.seekInFlightMode == 0 && ptsUs + 1000 < this.seekInFlightTargetUs : this.seekInFlight && this.seekInFlightSessionId != decoderSessionId;
    }

    public final boolean m() {
        if (!this.seekInFlight) {
            return false;
        }
        long j = this.pendingSeekUs.get();
        long j2 = this.pendingSeekToken.get();
        if (j == Long.MIN_VALUE || j2 == -1 || j2 == this.seekInFlightToken || this.seekInFlightRequestNs <= 0) {
            return false;
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(SystemClock.elapsedRealtimeNanos() - this.seekInFlightRequestNs, 0L);
        boolean z = this.scrubActive && this.seekInFlightMode == 1;
        long j3 = this.seekInFlightMode == 1 ? 40000000L : 150000000L;
        if (!z && jCoerceAtLeast < j3) {
            return false;
        }
        tho.d("HdrSdrCodecPreviewPlayer", "decoder seek preempt token=" + this.seekInFlightToken + " -> latestToken=" + j2 + " elapsedMs=" + INSTANCE.b(jCoerceAtLeast) + " mode=" + this.seekInFlightMode + " scrub=" + this.scrubActive);
        b();
        return true;
    }
}
