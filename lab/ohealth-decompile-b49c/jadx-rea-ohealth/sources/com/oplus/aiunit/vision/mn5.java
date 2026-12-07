package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.model.DepthCompositionMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 (2\u00020\u0001:\u0003jfdB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ1\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J?\u0010%\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\nJ\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\nJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b,\u0010+J\u001f\u0010/\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00182\b\b\u0002\u0010.\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\b¢\u0006\u0004\b1\u0010\nJ\u0010\u00102\u001a\u00020\bH\u0086@¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\nJ\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\nJ\u0010\u0010:\u001a\u00020\bH\u0086@¢\u0006\u0004\b:\u00103J\r\u0010;\u001a\u00020\u000b¢\u0006\u0004\b;\u0010\rJ\r\u0010<\u001a\u00020\u000b¢\u0006\u0004\b<\u0010\rJ\r\u0010=\u001a\u00020\u001d¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001d¢\u0006\u0004\b?\u0010>J\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020\b¢\u0006\u0004\bA\u0010\nJ\u0015\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u001d¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\b¢\u0006\u0004\bE\u0010\nJ\r\u0010F\u001a\u00020\b¢\u0006\u0004\bF\u0010\nJ\r\u0010G\u001a\u00020\b¢\u0006\u0004\bG\u0010\nJ\u0015\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bL\u0010KJ\u001d\u0010O\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\u000b¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u000b¢\u0006\u0004\bQ\u0010\rJ\u000f\u0010R\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u000b¢\u0006\u0004\bT\u0010\rJ\r\u0010U\u001a\u00020\b¢\u0006\u0004\bU\u0010\nJ\r\u0010V\u001a\u00020\b¢\u0006\u0004\bV\u0010\nJ\r\u0010W\u001a\u00020\b¢\u0006\u0004\bW\u0010\nJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ%\u0010Z\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bZ\u0010[JE\u0010^\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010\\\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\u000b¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020\u000b¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010b\u001a\u00020\u000b¢\u0006\u0004\bc\u0010aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR(\u0010n\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010h8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR(\u0010r\u001a\u0004\u0018\u00010\u00182\b\u0010i\u001a\u0004\u0018\u00010\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010SR(\u0010u\u001a\u0004\u0018\u00010\u00182\b\u0010i\u001a\u0004\u0018\u00010\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bs\u0010p\u001a\u0004\bt\u0010SR(\u0010x\u001a\u0004\u0018\u00010\u00182\b\u0010i\u001a\u0004\u0018\u00010\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bv\u0010p\u001a\u0004\bw\u0010SR\u0018\u0010z\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010pR\u0016\u0010|\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010\u001fR\u0018\u0010~\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010kR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0083\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010<R\u0017\u0010\u0084\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010\u001fR&\u0010\u0086\u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b^\u0010\u001f\u001a\u0005\b\u0085\u0001\u0010\rR\u0017\u0010\u0087\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010;R\u0017\u0010\u0088\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010<R&\u0010\u008a\u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b2\u0010\u001f\u001a\u0005\b\u0089\u0001\u0010\rR$\u0010\u008e\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008c\u00010\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010\u008d\u0001R$\u0010\u008f\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0\u008c\u00010\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010\u008d\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b`\u0010\u0090\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010\u0090\u0001R'\u0010\u0095\u0001\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0004\bW\u0010<\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010i\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b'\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/mn5;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/nn5;", "host", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/nn5;)V", "", ExifInterface.LONGITUDE_WEST, "()V", "", "H", "()Z", "Lcom/oplus/aiunit/vision/mn5$c;", "y", "()Lcom/oplus/aiunit/vision/mn5$c;", "Lcom/oplus/aiunit/vision/mn5$b;", "pending", "X", "(Lcom/oplus/aiunit/vision/mn5$b;)Lcom/oplus/aiunit/vision/mn5$c;", "n", "z", "K", "Landroid/net/Uri;", "uri", "splitSampling", "", "generation", "", "startPositionMs", "Z", "(Landroid/net/Uri;ZIJ)V", "g0", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "N", "(Landroid/net/Uri;ZIIII)V", "v", "w", "l0", "d0", "(Landroid/net/Uri;)V", "R", "fusedUri", "forceReload", "k0", "(Landroid/net/Uri;Z)V", "t", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetMs", "frameIntervalMs", "Q", "(JJ)Z", "r", "x", "q", "J", "I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", "B", UserInfo.SEX_OTHER, "b0", "positionMs", "c0", "(J)V", "S", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/j4l;", TypedValues.AttributesType.S_TARGET, "j0", "(Lcom/oplus/aiunit/vision/j4l;)Z", UserInfo.SEX_FEMALE, "depthEffectEnabled", "outlineEffectEnabled", "G", "(ZZ)Z", "e0", CmcdData.STREAM_TYPE_LIVE, "()Landroid/net/Uri;", "o", "M", "U", "u", "P", "split", "Y", "(Landroid/net/Uri;ZI)V", "resetPanZoom", "blocking", CmcdData.OBJECT_TYPE_MANIFEST, "(ZZIIIZZ)V", CmcdData.STREAMING_FORMAT_SS, "(Z)Lcom/oplus/aiunit/vision/mn5$c;", "isFusedStage", "f0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/oplus/aiunit/vision/nn5;", "Lcom/oplus/aiunit/vision/dn5;", "value", "c", "Lcom/oplus/aiunit/vision/dn5;", "getDecoderPlayer", "()Lcom/oplus/aiunit/vision/dn5;", "decoderPlayer", "d", "Landroid/net/Uri;", "getVideoUri", "videoUri", "e", "D", "originalVideoUri", "f", ExifInterface.LONGITUDE_EAST, "portraitVideoUri", "g", "decoderActiveUri", CmcdData.STREAMING_FORMAT_HLS, "decoderSplitSampling", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "standbyDecoder", "j", "Lcom/oplus/aiunit/vision/j4l;", "standbyDecoderTarget", "k", "standbyDecoderGeneration", "standbyDecoderReady", "getMainTrackExportSequenceActive", "mainTrackExportSequenceActive", "mainTrackExportLastTargetMs", "mainTrackHoldExpectedGeneration", "getMainTrackHoldAcceptDecoderFrames", "mainTrackHoldAcceptDecoderFrames", "", "Lkotlin/coroutines/Continuation;", "Ljava/util/List;", "mainTrackIdleWaiters", "mainTrackVideoLayoutWaiters", "Lcom/oplus/aiunit/vision/mn5$c;", "portraitFrameLayout", "originalFrameLayout", "C", "()I", "mainTrackDecoderGeneration", "Lcom/oplus/aiunit/vision/mn5$b;", "getPendingStageGlState", "()Lcom/oplus/aiunit/vision/mn5$b;", "pendingStageGlState", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthStageSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthStageSession.kt\ncom/heytap/health/video/depth/session/DepthStageSession\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,795:1\n351#2,11:796\n351#2,11:807\n1#3:818\n1869#4,2:819\n1869#4,2:821\n*S KotlinDebug\n*F\n+ 1 DepthStageSession.kt\ncom/heytap/health/video/depth/session/DepthStageSession\n*L\n184#1:796,11\n236#1:807,11\n781#1:819,2\n788#1:821,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mn5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final nn5 host;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public dn5 decoderPlayer;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Uri videoUri;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Uri originalVideoUri;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Uri portraitVideoUri;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Uri decoderActiveUri;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean decoderSplitSampling;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public dn5 standbyDecoder;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public StagePrewarmTarget standbyDecoderTarget;

    /* renamed from: k, reason: from kotlin metadata */
    public int standbyDecoderGeneration;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean standbyDecoderReady;

    /* renamed from: m, reason: from kotlin metadata */
    public volatile boolean mainTrackExportSequenceActive;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile long mainTrackExportLastTargetMs;

    /* renamed from: o, reason: from kotlin metadata */
    public int mainTrackHoldExpectedGeneration;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mainTrackHoldAcceptDecoderFrames;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final List<Continuation<Unit>> mainTrackIdleWaiters;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<Continuation<Unit>> mainTrackVideoLayoutWaiters;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public VideoFrameLayout portraitFrameLayout;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public VideoFrameLayout originalFrameLayout;

    /* renamed from: u, reason: from kotlin metadata */
    public int mainTrackDecoderGeneration;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public PendingStageGlState pendingStageGlState;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/mn5$b;", "", "", "generation", "", "depthEffectEnabled", "splitSampling", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "resetPanZoom", "<init>", "(IZZIIIZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZZIIIZ)Lcom/oplus/aiunit/vision/mn5$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "Z", "c", "()Z", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "f", "g", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.mn5$b, reason: from toString */
    public static final /* data */ class PendingStageGlState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int generation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean depthEffectEnabled;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean splitSampling;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int rotationDegrees;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean resetPanZoom;

        public PendingStageGlState(int i, boolean z, boolean z2, int i2, int i3, int i4, boolean z3) {
            this.generation = i;
            this.depthEffectEnabled = z;
            this.splitSampling = z2;
            this.width = i2;
            this.height = i3;
            this.rotationDegrees = i4;
            this.resetPanZoom = z3;
        }

        public static /* synthetic */ PendingStageGlState b(PendingStageGlState pendingStageGlState, int i, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = pendingStageGlState.generation;
            }
            if ((i5 & 2) != 0) {
                z = pendingStageGlState.depthEffectEnabled;
            }
            if ((i5 & 4) != 0) {
                z2 = pendingStageGlState.splitSampling;
            }
            if ((i5 & 8) != 0) {
                i2 = pendingStageGlState.width;
            }
            if ((i5 & 16) != 0) {
                i3 = pendingStageGlState.height;
            }
            if ((i5 & 32) != 0) {
                i4 = pendingStageGlState.rotationDegrees;
            }
            if ((i5 & 64) != 0) {
                z3 = pendingStageGlState.resetPanZoom;
            }
            int i6 = i4;
            boolean z4 = z3;
            int i7 = i3;
            boolean z5 = z2;
            return pendingStageGlState.a(i, z, z5, i2, i7, i6, z4);
        }

        @NotNull
        public final PendingStageGlState a(int generation, boolean depthEffectEnabled, boolean splitSampling, int width, int height, int rotationDegrees, boolean resetPanZoom) {
            return new PendingStageGlState(generation, depthEffectEnabled, splitSampling, width, height, rotationDegrees, resetPanZoom);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getDepthEffectEnabled() {
            return this.depthEffectEnabled;
        }

        /* renamed from: d, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        /* renamed from: e, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingStageGlState)) {
                return false;
            }
            PendingStageGlState pendingStageGlState = (PendingStageGlState) other;
            return this.generation == pendingStageGlState.generation && this.depthEffectEnabled == pendingStageGlState.depthEffectEnabled && this.splitSampling == pendingStageGlState.splitSampling && this.width == pendingStageGlState.width && this.height == pendingStageGlState.height && this.rotationDegrees == pendingStageGlState.rotationDegrees && this.resetPanZoom == pendingStageGlState.resetPanZoom;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getResetPanZoom() {
            return this.resetPanZoom;
        }

        /* renamed from: g, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getSplitSampling() {
            return this.splitSampling;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.generation) * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.splitSampling)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.rotationDegrees)) * 31) + Boolean.hashCode(this.resetPanZoom);
        }

        /* renamed from: i, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        @NotNull
        public String toString() {
            return "PendingStageGlState(generation=" + this.generation + ", depthEffectEnabled=" + this.depthEffectEnabled + ", splitSampling=" + this.splitSampling + ", width=" + this.width + ", height=" + this.height + ", rotationDegrees=" + this.rotationDegrees + ", resetPanZoom=" + this.resetPanZoom + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/mn5$c;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.mn5$c, reason: from toString */
    public static final /* data */ class VideoFrameLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int rotationDegrees;

        public VideoFrameLayout(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.rotationDegrees = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* renamed from: b, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        /* renamed from: c, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoFrameLayout)) {
                return false;
            }
            VideoFrameLayout videoFrameLayout = (VideoFrameLayout) other;
            return this.width == videoFrameLayout.width && this.height == videoFrameLayout.height && this.rotationDegrees == videoFrameLayout.rotationDegrees;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.rotationDegrees);
        }

        @NotNull
        public String toString() {
            return "VideoFrameLayout(width=" + this.width + ", height=" + this.height + ", rotationDegrees=" + this.rotationDegrees + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDepthStageSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthStageSession.kt\ncom/heytap/health/video/depth/session/DepthStageSession$awaitStageTransitionIdle$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,795:1\n1#2:796\n*E\n"})
    public static final class d implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        public final void a(Throwable th) {
            List list = mn5.this.mainTrackIdleWaiters;
            mn5 mn5Var = mn5.this;
            CancellableContinuation<Unit> cancellableContinuation = this.j;
            synchronized (list) {
                mn5Var.mainTrackIdleWaiters.remove(cancellableContinuation);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDepthStageSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthStageSession.kt\ncom/heytap/health/video/depth/session/DepthStageSession$awaitStageVideoLayoutReady$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,795:1\n1#2:796\n*E\n"})
    public static final class e implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        public final void a(Throwable th) {
            List list = mn5.this.mainTrackVideoLayoutWaiters;
            mn5 mn5Var = mn5.this;
            CancellableContinuation<Unit> cancellableContinuation = this.j;
            synchronized (list) {
                mn5Var.mainTrackVideoLayoutWaiters.remove(cancellableContinuation);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    public mn5(@NotNull Context context, @NotNull nn5 host) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        this.context = context;
        this.host = host;
        this.mainTrackExportLastTargetMs = Long.MIN_VALUE;
        this.mainTrackIdleWaiters = new ArrayList();
        this.mainTrackVideoLayoutWaiters = new ArrayList();
    }

    public static final Unit L(mn5 mn5Var, dn5 dn5Var, int i) {
        if (mn5Var.decoderPlayer != dn5Var || i != mn5Var.mainTrackDecoderGeneration) {
            return Unit.INSTANCE;
        }
        dn5Var.E(RangesKt.coerceAtLeast(dn5Var.y(), 0L));
        mn5Var.host.b().a();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void a0(mn5 mn5Var, Uri uri, boolean z, int i, long j, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 0;
        }
        mn5Var.Z(uri, z, i, j);
    }

    public static /* synthetic */ void h0(mn5 mn5Var, Uri uri, boolean z, int i, long j, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            j = 0;
        }
        mn5Var.g0(uri, z, i, j);
    }

    public static final Unit i0(mn5 mn5Var, Uri uri, boolean z, int i, int i2, int i3, int i4) {
        mn5Var.N(uri, z, i, i2, i3, i4);
        return Unit.INSTANCE;
    }

    public static final boolean m0(mn5 mn5Var) {
        PendingStageGlState pendingStageGlState = mn5Var.pendingStageGlState;
        return (pendingStageGlState == null || pendingStageGlState.getGeneration() != mn5Var.mainTrackDecoderGeneration || mn5Var.X(pendingStageGlState) == null) ? false : true;
    }

    public static final boolean n0(mn5 mn5Var) {
        return mn5Var.n();
    }

    public static final boolean o0(mn5 mn5Var) {
        return mn5Var.z();
    }

    public static final Unit p0(mn5 mn5Var) {
        mn5Var.K();
        return Unit.INSTANCE;
    }

    public static final boolean q0(mn5 mn5Var) {
        return mn5Var.mainTrackHoldAcceptDecoderFrames && mn5Var.mainTrackHoldExpectedGeneration == mn5Var.mainTrackDecoderGeneration;
    }

    public static final Unit r0(mn5 mn5Var, boolean z) {
        mn5Var.mainTrackHoldExpectedGeneration = 0;
        mn5Var.mainTrackHoldAcceptDecoderFrames = false;
        mn5Var.v();
        mn5Var.host.x(z);
        return Unit.INSTANCE;
    }

    public final long A() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            return dn5Var.y();
        }
        return 0L;
    }

    public final long B() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            return dn5Var.z();
        }
        return 0L;
    }

    /* renamed from: C, reason: from getter */
    public final int getMainTrackDecoderGeneration() {
        return this.mainTrackDecoderGeneration;
    }

    @Nullable
    /* renamed from: D, reason: from getter */
    public final Uri getOriginalVideoUri() {
        return this.originalVideoUri;
    }

    @Nullable
    /* renamed from: E, reason: from getter */
    public final Uri getPortraitVideoUri() {
        return this.portraitVideoUri;
    }

    public final boolean F(@NotNull StagePrewarmTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return Intrinsics.areEqual(this.standbyDecoderTarget, target) && this.standbyDecoderReady;
    }

    public final boolean G(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        Uri uri = (depthEffectEnabled || outlineEffectEnabled) ? this.portraitVideoUri : this.originalVideoUri;
        if (uri == null) {
            return false;
        }
        return F(new StagePrewarmTarget(uri, depthEffectEnabled, outlineEffectEnabled));
    }

    public final boolean H() {
        return this.host.h() && this.host.u() && !this.host.w();
    }

    public final boolean I() {
        dn5 dn5Var = this.decoderPlayer;
        return dn5Var != null && dn5Var.h();
    }

    public final boolean J() {
        if (this.host.f() == DepthCompositionMode.STATIC_BG_FG_IMAGES) {
            return true;
        }
        if (l() == null) {
            return false;
        }
        VideoFrameLayout videoFrameLayout = (e0() || H()) ? this.portraitFrameLayout : this.originalFrameLayout;
        return videoFrameLayout != null && videoFrameLayout.getWidth() > 0 && videoFrameLayout.getHeight() > 0;
    }

    public final void K() {
        final dn5 dn5Var = this.decoderPlayer;
        if (dn5Var == null) {
            return;
        }
        final int i = this.mainTrackDecoderGeneration;
        this.host.i(new Function0() { // from class: com.oplus.aiunit.vision.ln5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return mn5.L(this.i, dn5Var, i);
            }
        });
    }

    public final void M() {
        if (this.decoderPlayer != null) {
            return;
        }
        Uri uriL = l();
        if (uriL == null && (uriL = this.videoUri) == null) {
            return;
        }
        Uri uri = uriL;
        if (this.host.c() == null) {
            return;
        }
        this.mainTrackDecoderGeneration++;
        a0(this, uri, e0(), this.mainTrackDecoderGeneration, 0L, 8, null);
    }

    public final void N(Uri uri, boolean splitSampling, int generation, int width, int height, int rotationDegrees) {
        SingleVideoDepthCompositeView singleVideoDepthCompositeView;
        if (generation == this.mainTrackDecoderGeneration && width > 0 && height > 0) {
            int iH = il5.a.h(rotationDegrees);
            VideoFrameLayout videoFrameLayout = new VideoFrameLayout(width, height, iH);
            if (splitSampling || H()) {
                this.portraitFrameLayout = videoFrameLayout;
            } else {
                this.originalFrameLayout = videoFrameLayout;
            }
            SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.host.b();
            if (generation == this.mainTrackHoldExpectedGeneration) {
                singleVideoDepthCompositeViewB.h1(this.host.w(), splitSampling, width, height, iH, false, true);
                singleVideoDepthCompositeView = singleVideoDepthCompositeViewB;
                this.mainTrackHoldAcceptDecoderFrames = true;
            } else {
                singleVideoDepthCompositeView = singleVideoDepthCompositeViewB;
            }
            if (splitSampling == e0() && Intrinsics.areEqual(uri, l())) {
                PendingStageGlState pendingStageGlState = this.pendingStageGlState;
                if (pendingStageGlState != null && pendingStageGlState.getGeneration() == generation) {
                    this.pendingStageGlState = PendingStageGlState.b(pendingStageGlState, 0, false, false, width, height, iH, false, 71, null);
                    singleVideoDepthCompositeView.a();
                    w();
                    return;
                }
                singleVideoDepthCompositeView.h1(this.host.w(), splitSampling, width, height, iH, false, (64 & 64) != 0 ? false : false);
                tho.d("DepthCompositePlayer", "depth preview meta width=" + width + " height=" + height + " rotation=" + iH + " split=" + splitSampling + " gen=" + generation + " uri=" + uri);
                w();
            }
        }
    }

    public final void O() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.j();
        }
    }

    public final void P() {
        this.pendingStageGlState = null;
        this.mainTrackHoldExpectedGeneration = 0;
        this.mainTrackHoldAcceptDecoderFrames = false;
        this.decoderActiveUri = null;
        this.host.b().C1();
        this.host.b().U2();
    }

    public final boolean Q(long targetMs, long frameIntervalMs) {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var == null) {
            return false;
        }
        boolean z = this.mainTrackExportSequenceActive;
        if (z) {
            dn5Var.v();
            dn5Var.D(this.mainTrackExportLastTargetMs);
        }
        boolean zW = dn5Var.w(targetMs, RangesKt.coerceAtLeast(targetMs - 50, 0L) * 1000, 1000 * (RangesKt.coerceAtLeast(frameIntervalMs, 1L) + targetMs + 50), z);
        if (zW && z) {
            this.mainTrackExportLastTargetMs = targetMs;
        }
        return zW;
    }

    public final void R(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(this.originalVideoUri, uri)) {
            this.originalFrameLayout = null;
            if (this.portraitVideoUri == null) {
                this.portraitFrameLayout = null;
            }
        }
        this.originalVideoUri = uri;
    }

    public final void S() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.k();
        }
        this.decoderPlayer = null;
    }

    public final void T() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var == null) {
            return;
        }
        this.decoderPlayer = null;
        dn5Var.k();
        this.host.b().X1();
    }

    public final void U() {
        this.pendingStageGlState = null;
        this.host.b().U2();
        this.host.b().C1();
        this.decoderActiveUri = null;
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.k();
        }
        this.decoderPlayer = null;
    }

    public final void V() {
        dn5 dn5Var = this.decoderPlayer;
        boolean z = this.standbyDecoder != null;
        if (dn5Var != null || z) {
            tho.d("DepthCompositePlayer", "release playback decoders standby=" + z);
        }
        S();
        W();
    }

    public final void W() throws InterruptedException {
        this.standbyDecoderGeneration++;
        dn5 dn5Var = this.standbyDecoder;
        if (dn5Var != null) {
            dn5Var.k();
        }
        this.standbyDecoder = null;
        this.standbyDecoderTarget = null;
        this.standbyDecoderReady = false;
        this.host.b().N2();
    }

    public final VideoFrameLayout X(PendingStageGlState pending) {
        if (pending.getWidth() > 0 && pending.getHeight() > 0) {
            return new VideoFrameLayout(pending.getWidth(), pending.getHeight(), pending.getRotationDegrees());
        }
        VideoFrameLayout videoFrameLayout = pending.getSplitSampling() ? this.portraitFrameLayout : this.originalFrameLayout;
        if (videoFrameLayout == null || videoFrameLayout.getWidth() <= 0 || videoFrameLayout.getHeight() <= 0) {
            return null;
        }
        return videoFrameLayout;
    }

    public final void Y(@NotNull Uri uri, boolean split, int generation) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.host.c() != null) {
            int i = this.mainTrackDecoderGeneration + 1;
            this.mainTrackDecoderGeneration = i;
            a0(this, uri, split, i, 0L, 8, null);
        }
    }

    public final void Z(Uri uri, boolean splitSampling, int generation, long startPositionMs) {
        T();
        g0(uri, splitSampling, generation, startPositionMs);
    }

    public final void b0() {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.m();
        }
    }

    public final void c0(long positionMs) {
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.E(positionMs);
        }
    }

    public final void d0(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        W();
        this.originalVideoUri = uri;
        this.videoUri = uri;
        o();
    }

    public final boolean e0() {
        return this.host.h() && !this.host.v() && this.host.w();
    }

    @Nullable
    public final VideoFrameLayout f0(boolean isFusedStage) {
        VideoFrameLayout videoFrameLayout = isFusedStage ? this.portraitFrameLayout : this.originalFrameLayout;
        if (videoFrameLayout == null || videoFrameLayout.getWidth() <= 0 || videoFrameLayout.getHeight() <= 0) {
            return null;
        }
        return videoFrameLayout;
    }

    public final void g0(final Uri uri, final boolean splitSampling, final int generation, long startPositionMs) {
        this.decoderActiveUri = uri;
        this.decoderSplitSampling = splitSampling;
        this.videoUri = uri;
        Surface surfaceC = this.host.c();
        if (surfaceC == null) {
            return;
        }
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        dn5 dn5Var = new dn5(applicationContext, uri, surfaceC, new Function3() { // from class: com.oplus.aiunit.vision.en5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return mn5.i0(this.i, uri, splitSampling, generation, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        dn5Var.u(startPositionMs);
        dn5Var.r();
        if (this.mainTrackExportSequenceActive) {
            dn5Var.v();
            dn5Var.D(this.mainTrackExportLastTargetMs);
        }
        this.decoderPlayer = dn5Var;
    }

    public final boolean j0(@NotNull StagePrewarmTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        dn5 dn5Var = this.standbyDecoder;
        if (dn5Var == null || !Intrinsics.areEqual(this.standbyDecoderTarget, target) || !this.standbyDecoderReady) {
            tho.d("DepthCompositePlayer", "prewarm promote miss uri=" + target.getUri() + " depth=" + target.getDepthEffectEnabled() + " outline=" + target.getOutlineEffectEnabled() + " ready=" + this.standbyDecoderReady);
            W();
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        T();
        Surface surfaceE2 = this.host.b().E2();
        if (surfaceE2 == null) {
            return false;
        }
        this.host.y(surfaceE2);
        this.decoderPlayer = dn5Var;
        this.standbyDecoder = null;
        this.standbyDecoderTarget = null;
        this.standbyDecoderReady = false;
        this.decoderActiveUri = target.getUri();
        this.decoderSplitSampling = target.getDepthEffectEnabled();
        this.videoUri = target.getUri();
        this.mainTrackDecoderGeneration++;
        this.mainTrackHoldExpectedGeneration = 0;
        this.mainTrackHoldAcceptDecoderFrames = false;
        SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.host.b();
        boolean depthEffectEnabled = target.getDepthEffectEnabled();
        boolean depthEffectEnabled2 = target.getDepthEffectEnabled();
        VideoFrameLayout videoFrameLayout = (target.getDepthEffectEnabled() || target.getOutlineEffectEnabled()) ? this.portraitFrameLayout : this.originalFrameLayout;
        int width = videoFrameLayout != null ? videoFrameLayout.getWidth() : 0;
        VideoFrameLayout videoFrameLayout2 = (target.getDepthEffectEnabled() || target.getOutlineEffectEnabled()) ? this.portraitFrameLayout : this.originalFrameLayout;
        int height = videoFrameLayout2 != null ? videoFrameLayout2.getHeight() : 0;
        VideoFrameLayout videoFrameLayout3 = (target.getDepthEffectEnabled() || target.getOutlineEffectEnabled()) ? this.portraitFrameLayout : this.originalFrameLayout;
        singleVideoDepthCompositeViewB.h1(depthEffectEnabled, depthEffectEnabled2, width, height, videoFrameLayout3 != null ? videoFrameLayout3.getRotationDegrees() : 0, false, (64 & 64) != 0 ? false : false);
        dn5Var.E(0L);
        dn5Var.m();
        tho.d("DepthCompositePlayer", "prewarm promote hit elapsed=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        return true;
    }

    public final void k0(@NotNull Uri fusedUri, boolean forceReload) {
        Intrinsics.checkNotNullParameter(fusedUri, "fusedUri");
        W();
        if (this.originalVideoUri == null) {
            this.originalVideoUri = this.videoUri;
        }
        if (forceReload) {
            this.pendingStageGlState = null;
            dn5 dn5Var = this.decoderPlayer;
            if (dn5Var != null) {
                dn5Var.k();
            }
            this.decoderPlayer = null;
            this.decoderActiveUri = null;
            this.decoderSplitSampling = false;
            this.host.b().U2();
            this.host.b().C1();
        }
        this.portraitVideoUri = fusedUri;
        this.videoUri = fusedUri;
        o();
    }

    @Nullable
    public final Uri l() {
        Uri uri;
        if (this.host.v() || (uri = this.originalVideoUri) == null) {
            return null;
        }
        Uri uri2 = this.portraitVideoUri;
        return (!this.host.w() || uri2 == null) ? (this.host.h() && this.host.u() && uri2 != null) ? uri2 : uri : uri2;
    }

    public final void l0() {
        SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.host.b();
        singleVideoDepthCompositeViewB.setOnPendingStageReadyForApply(new Function0() { // from class: com.oplus.aiunit.vision.fn5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(mn5.m0(this.i));
            }
        });
        singleVideoDepthCompositeViewB.setOnApplyPendingStageGlStateOnGlThread(new Function0() { // from class: com.oplus.aiunit.vision.gn5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(mn5.n0(this.i));
            }
        });
        singleVideoDepthCompositeViewB.setOnForceFinishStageTransitionHoldOnGlThread(new Function0() { // from class: com.oplus.aiunit.vision.hn5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(mn5.o0(this.i));
            }
        });
        singleVideoDepthCompositeViewB.setOnKickStageDecoderAfterTransition(new Function0() { // from class: com.oplus.aiunit.vision.in5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return mn5.p0(this.i);
            }
        });
        singleVideoDepthCompositeViewB.setOnIsStageHoldFrameValidForSignal(new Function0() { // from class: com.oplus.aiunit.vision.jn5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(mn5.q0(this.i));
            }
        });
        singleVideoDepthCompositeViewB.setOnStageTransitionHoldFinished(new Function1() { // from class: com.oplus.aiunit.vision.kn5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mn5.r0(this.i, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void m(boolean depthEffectEnabled, boolean splitSampling, int width, int height, int rotationDegrees, boolean resetPanZoom, boolean blocking) {
        this.host.b().h1(depthEffectEnabled, splitSampling, width, height, rotationDegrees, resetPanZoom, blocking);
    }

    public final boolean n() {
        PendingStageGlState pendingStageGlState = this.pendingStageGlState;
        if (pendingStageGlState == null) {
            return false;
        }
        if (pendingStageGlState.getGeneration() != this.mainTrackDecoderGeneration) {
            this.pendingStageGlState = null;
            return false;
        }
        VideoFrameLayout videoFrameLayoutX = X(pendingStageGlState);
        if (videoFrameLayoutX == null) {
            return false;
        }
        this.host.b().m1(pendingStageGlState.getDepthEffectEnabled(), pendingStageGlState.getSplitSampling(), videoFrameLayoutX.getWidth(), videoFrameLayoutX.getHeight(), videoFrameLayoutX.getRotationDegrees(), pendingStageGlState.getResetPanZoom());
        this.pendingStageGlState = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o() {
        boolean z;
        SingleVideoDepthCompositeView singleVideoDepthCompositeView;
        boolean z2;
        boolean z3;
        int rotationDegrees;
        if (this.mainTrackExportSequenceActive) {
            tho.a("DepthCompositePlayer", "applyStageVideoSource skipped during export sequence");
            return false;
        }
        boolean zE0 = e0();
        Uri uriL = l();
        if (uriL == null) {
            return false;
        }
        this.videoUri = uriL;
        boolean z4 = (Intrinsics.areEqual(this.decoderActiveUri, uriL) && this.decoderSplitSampling == zE0) ? false : true;
        VideoFrameLayout videoFrameLayoutY = y();
        boolean z5 = this.decoderPlayer == null || z4;
        Surface surfaceC = this.host.c();
        SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.host.b();
        if (!z5 || surfaceC == null || !z4 || this.decoderPlayer == null) {
            z = true;
            singleVideoDepthCompositeView = singleVideoDepthCompositeViewB;
        } else {
            int i = this.mainTrackDecoderGeneration + 1;
            this.mainTrackDecoderGeneration = i;
            boolean zW = this.host.w();
            int width = videoFrameLayoutY != null ? videoFrameLayoutY.getWidth() : 0;
            int height = videoFrameLayoutY != null ? videoFrameLayoutY.getHeight() : 0;
            if (videoFrameLayoutY != null) {
                z3 = z4;
                rotationDegrees = videoFrameLayoutY.getRotationDegrees();
            } else {
                z3 = z4;
                rotationDegrees = 0;
            }
            PendingStageGlState pendingStageGlState = new PendingStageGlState(i, zW, zE0, width, height, rotationDegrees, z3);
            VideoFrameLayout videoFrameLayout = videoFrameLayoutY;
            zE0 = zE0;
            z4 = z3;
            this.pendingStageGlState = pendingStageGlState;
            T();
            this.mainTrackHoldExpectedGeneration = i;
            this.mainTrackHoldAcceptDecoderFrames = false;
            if (singleVideoDepthCompositeViewB.y1(true)) {
                if (videoFrameLayout != null) {
                    if (videoFrameLayout.getWidth() <= 0 || videoFrameLayout.getHeight() <= 0) {
                        videoFrameLayout = null;
                    }
                    if (videoFrameLayout != null) {
                        singleVideoDepthCompositeViewB.h1(this.host.w(), zE0, videoFrameLayout.getWidth(), videoFrameLayout.getHeight(), videoFrameLayout.getRotationDegrees(), z4, true);
                    }
                }
                h0(this, uriL, zE0, i, 0L, 8, null);
                return true;
            }
            z = true;
            videoFrameLayoutY = videoFrameLayout;
            singleVideoDepthCompositeView = singleVideoDepthCompositeViewB;
            this.pendingStageGlState = null;
            this.mainTrackHoldExpectedGeneration = 0;
            this.mainTrackHoldAcceptDecoderFrames = false;
            singleVideoDepthCompositeView.C1();
        }
        if (!z5 || surfaceC == null) {
            z2 = false;
        } else {
            if ((videoFrameLayoutY != null ? videoFrameLayoutY.getWidth() : 0) > 0) {
                z2 = z;
            }
        }
        boolean z6 = zE0;
        singleVideoDepthCompositeView.h1(this.host.w(), z6, videoFrameLayoutY != null ? videoFrameLayoutY.getWidth() : 0, videoFrameLayoutY != null ? videoFrameLayoutY.getHeight() : 0, videoFrameLayoutY != null ? videoFrameLayoutY.getRotationDegrees() : 0, z4, z2);
        if (z5 && surfaceC != null) {
            int i2 = this.mainTrackDecoderGeneration + 1;
            this.mainTrackDecoderGeneration = i2;
            a0(this, uriL, z6, i2, 0L, 8, null);
        }
        return false;
    }

    @Nullable
    public final Object p(@NotNull Continuation<? super Unit> continuation) {
        if (!this.host.b().k2()) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new d(cancellableContinuationImpl));
        synchronized (this.mainTrackIdleWaiters) {
            try {
                if (this.host.b().k2()) {
                    Boxing.boxBoolean(this.mainTrackIdleWaiters.add(cancellableContinuationImpl));
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Nullable
    public final Object q(@NotNull Continuation<? super Unit> continuation) {
        if (J()) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new e(cancellableContinuationImpl));
        synchronized (this.mainTrackVideoLayoutWaiters) {
            try {
                if (J()) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                } else {
                    Boxing.boxBoolean(this.mainTrackVideoLayoutWaiters.add(cancellableContinuationImpl));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void r() {
        this.mainTrackExportSequenceActive = true;
        this.mainTrackExportLastTargetMs = Long.MIN_VALUE;
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.v();
        }
        tho.d("DepthCompositePlayer", "mainTrackExportSequence begin decoder=" + (this.decoderPlayer != null));
    }

    @Nullable
    public final VideoFrameLayout s(boolean split) {
        VideoFrameLayout videoFrameLayout = split ? this.portraitFrameLayout : this.originalFrameLayout;
        if (videoFrameLayout == null || videoFrameLayout.getWidth() <= 0 || videoFrameLayout.getHeight() <= 0) {
            return null;
        }
        return videoFrameLayout;
    }

    public final void t() {
        W();
        this.originalVideoUri = null;
        this.portraitVideoUri = null;
        this.videoUri = null;
        this.decoderActiveUri = null;
        this.decoderSplitSampling = false;
        this.pendingStageGlState = null;
        this.mainTrackDecoderGeneration++;
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.k();
        }
        this.decoderPlayer = null;
        this.host.b().U2();
        this.host.b().C1();
        v();
    }

    public final void u() {
        this.pendingStageGlState = null;
    }

    public final void v() {
        List<Continuation> list;
        synchronized (this.mainTrackIdleWaiters) {
            list = CollectionsKt.toList(this.mainTrackIdleWaiters);
            this.mainTrackIdleWaiters.clear();
        }
        for (Continuation continuation : list) {
            if (JobKt.isActive(continuation.getContext())) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public final void w() {
        List<Continuation> list;
        synchronized (this.mainTrackVideoLayoutWaiters) {
            list = CollectionsKt.toList(this.mainTrackVideoLayoutWaiters);
            this.mainTrackVideoLayoutWaiters.clear();
        }
        for (Continuation continuation : list) {
            if (JobKt.isActive(continuation.getContext())) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public final void x() {
        this.mainTrackExportSequenceActive = false;
        this.mainTrackExportLastTargetMs = Long.MIN_VALUE;
        dn5 dn5Var = this.decoderPlayer;
        if (dn5Var != null) {
            dn5Var.x();
        }
        tho.d("DepthCompositePlayer", "mainTrackExportSequence end");
    }

    public final VideoFrameLayout y() {
        VideoFrameLayout videoFrameLayout = (e0() || H()) ? this.portraitFrameLayout : this.originalFrameLayout;
        if (videoFrameLayout == null || videoFrameLayout.getWidth() <= 0 || videoFrameLayout.getHeight() <= 0) {
            return null;
        }
        return videoFrameLayout;
    }

    public final boolean z() {
        VideoFrameLayout videoFrameLayoutX;
        PendingStageGlState pendingStageGlState = this.pendingStageGlState;
        SingleVideoDepthCompositeView singleVideoDepthCompositeViewB = this.host.b();
        if (pendingStageGlState != null && pendingStageGlState.getGeneration() == this.mainTrackDecoderGeneration && (videoFrameLayoutX = X(pendingStageGlState)) != null) {
            singleVideoDepthCompositeViewB.m1(pendingStageGlState.getDepthEffectEnabled(), pendingStageGlState.getSplitSampling(), videoFrameLayoutX.getWidth(), videoFrameLayoutX.getHeight(), videoFrameLayoutX.getRotationDegrees(), pendingStageGlState.getResetPanZoom());
            this.pendingStageGlState = null;
            return true;
        }
        this.pendingStageGlState = null;
        boolean zE0 = e0();
        VideoFrameLayout videoFrameLayout = zE0 ? this.portraitFrameLayout : this.originalFrameLayout;
        singleVideoDepthCompositeViewB.m1(this.host.w(), zE0, videoFrameLayout != null ? videoFrameLayout.getWidth() : 0, videoFrameLayout != null ? videoFrameLayout.getHeight() : 0, videoFrameLayout != null ? videoFrameLayout.getRotationDegrees() : 0, false);
        return true;
    }
}
