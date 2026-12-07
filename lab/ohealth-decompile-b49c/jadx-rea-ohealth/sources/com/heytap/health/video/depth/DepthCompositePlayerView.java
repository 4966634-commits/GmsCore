package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.depth.DepthPreviewStage;
import com.heytap.health.video.depth.export.DepthPreviewExportBridge;
import com.heytap.health.video.depth.overlay.DepthOverlayExoPlaybackCoordinator;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.model.DepthCompositionMode;
import com.heytap.health.video.model.SeekMode;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthOverlayEditSnapshot;
import com.oplus.aiunit.vision.DepthOverlaySlot;
import com.oplus.aiunit.vision.DepthSlotMasks;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.OverlayBlit;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.StagePrewarmTarget;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.awe;
import com.oplus.aiunit.vision.em5;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.jm5;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.ml5;
import com.oplus.aiunit.vision.mn5;
import com.oplus.aiunit.vision.nh9;
import com.oplus.aiunit.vision.nl5;
import com.oplus.aiunit.vision.nm5;
import com.oplus.aiunit.vision.nn5;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.r4h;
import com.oplus.aiunit.vision.rn5;
import com.oplus.aiunit.vision.sc3;
import com.oplus.aiunit.vision.syd;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.tn5;
import com.oplus.aiunit.vision.vm5;
import com.oplus.aiunit.vision.yl5;
import com.oplus.aiunit.vision.zho;
import com.oplus.aiunit.vision.zl5;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t*\u0004Æ\u0003Ø\u0003\b\u0000\u0018\u0000 ÿ\u00032\u00020\u00012\u00020\u00022\u00020\u0003:\u0006¡\u0002¢\u0002«\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JQ\u0010!\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u001a2\b\b\u0002\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b3\u00102J#\u00106\u001a\u00020\f2\b\b\u0002\u00104\u001a\u00020\u00112\b\b\u0002\u00105\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b9\u0010,J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0:H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\fH\u0002¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010>J\u000f\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010>J\u000f\u0010C\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010>J\u000f\u0010D\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010>J\u000f\u0010E\u001a\u00020\u0011H\u0002¢\u0006\u0004\bE\u00102J\u000f\u0010F\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u00102J\u0019\u0010I\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010M\u001a\u00020\f2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010>J\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010>J\u001f\u0010U\u001a\u00020\f2\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020QH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020QH\u0016¢\u0006\u0004\bY\u0010XJ\u0015\u0010Z\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bZ\u0010\u000eJ-\u0010^\u001a\u00020\f2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020\u00112\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bb\u0010cJ\u0015\u0010e\u001a\u00020\f2\u0006\u0010d\u001a\u00020\u001a¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\u0011¢\u0006\u0004\bg\u00102J\r\u0010h\u001a\u00020\f¢\u0006\u0004\bh\u0010>J\u0015\u0010j\u001a\u00020\f2\u0006\u0010i\u001a\u00020\u001a¢\u0006\u0004\bj\u0010fJ\u001d\u0010m\u001a\u00020\u00112\u0006\u0010k\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u0011¢\u0006\u0004\bm\u0010nJ\u0018\u0010p\u001a\u00020o2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020\u0011¢\u0006\u0004\br\u00102J\u000f\u0010s\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020\f2\b\b\u0002\u00105\u001a\u00020\u0011¢\u0006\u0004\bu\u0010,J\r\u0010v\u001a\u00020\u0011¢\u0006\u0004\bv\u00102J\r\u0010w\u001a\u00020&¢\u0006\u0004\bw\u0010xJ!\u0010{\u001a\u00020\f2\b\b\u0002\u0010y\u001a\u00020\u00112\b\b\u0002\u0010z\u001a\u00020\u0011¢\u0006\u0004\b{\u00107J\r\u0010|\u001a\u00020\f¢\u0006\u0004\b|\u0010>J\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020\f0:H\u0086@¢\u0006\u0004\b}\u0010~J\r\u0010\u007f\u001a\u00020\f¢\u0006\u0004\b\u007f\u0010>J\u000f\u0010\u0080\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0080\u0001\u00102J\u001a\u0010\u0082\u0001\u001a\u00020\f2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0082\u0001\u0010,J\u000f\u0010\u0083\u0001\u001a\u00020\f¢\u0006\u0005\b\u0083\u0001\u0010>J\u0012\u0010\u0084\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\b\u0084\u0001\u0010~J\u000f\u0010\u0085\u0001\u001a\u00020\f¢\u0006\u0005\b\u0085\u0001\u0010>J\u0012\u0010\u0086\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\b\u0086\u0001\u0010~J\u000f\u0010\u0087\u0001\u001a\u00020\f¢\u0006\u0005\b\u0087\u0001\u0010>J\u000f\u0010\u0088\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0088\u0001\u00102J\u000f\u0010\u0089\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0089\u0001\u00102J\u000f\u0010\u008a\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u008a\u0001\u00102J\u000f\u0010\u008b\u0001\u001a\u00020\f¢\u0006\u0005\b\u008b\u0001\u0010>J\u001e\u0010\u008d\u0001\u001a\u00020\u00112\t\b\u0002\u0010\u008c\u0001\u001a\u00020QH\u0086@¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001e\u0010\u008f\u0001\u001a\u00020\u00112\t\b\u0002\u0010\u008c\u0001\u001a\u00020QH\u0086@¢\u0006\u0006\b\u008f\u0001\u0010\u008e\u0001J\u000f\u0010\u0090\u0001\u001a\u00020\f¢\u0006\u0005\b\u0090\u0001\u0010>J\u0012\u0010\u0091\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\b\u0091\u0001\u0010~J\u000f\u0010\u0092\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0092\u0001\u00102J\u000f\u0010\u0093\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0093\u0001\u00102J\u0012\u0010\u0094\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\b\u0094\u0001\u0010~J\u0012\u0010\u0095\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\b\u0095\u0001\u0010~J\u000f\u0010\u0096\u0001\u001a\u00020\f¢\u0006\u0005\b\u0096\u0001\u0010>J\u000f\u0010\u0097\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0097\u0001\u00102J\u000f\u0010\u0098\u0001\u001a\u00020\f¢\u0006\u0005\b\u0098\u0001\u0010>J\u000f\u0010\u0099\u0001\u001a\u00020\f¢\u0006\u0005\b\u0099\u0001\u0010>J1\u0010\u009e\u0001\u001a\u00020\u00112\u0007\u0010\u009a\u0001\u001a\u00020Q2\u0007\u0010\u009b\u0001\u001a\u00020Q2\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0086@¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u000f\u0010 \u0001\u001a\u00020\u0011¢\u0006\u0005\b \u0001\u00102J'\u0010¡\u0001\u001a\u00020\u00112\u0007\u0010\u009b\u0001\u001a\u00020Q2\t\b\u0002\u0010\u008c\u0001\u001a\u00020QH\u0086@¢\u0006\u0006\b¡\u0001\u0010¢\u0001Jt\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\u0007\u0010\u009a\u0001\u001a\u00020Q2\b\u0010\u009d\u0001\u001a\u00030\u009c\u00012\b\u0010£\u0001\u001a\u00030\u009c\u00012\b\u0010¤\u0001\u001a\u00030\u009c\u00012\b\u0010¦\u0001\u001a\u00030¥\u00012\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00012\t\b\u0002\u0010©\u0001\u001a\u00020\u00112\t\b\u0002\u0010ª\u0001\u001a\u00020\u00112\t\b\u0002\u0010«\u0001\u001a\u00020\u0011H\u0086@¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u000f\u0010¯\u0001\u001a\u00020\u0011¢\u0006\u0005\b¯\u0001\u00102J\u000f\u0010°\u0001\u001a\u00020\f¢\u0006\u0005\b°\u0001\u0010>Jl\u0010µ\u0001\u001a\u0005\u0018\u00010¬\u00012\b\u0010£\u0001\u001a\u00030\u009c\u00012\b\u0010¤\u0001\u001a\u00030\u009c\u00012\b\u0010¦\u0001\u001a\u00030¥\u00012\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00012\t\b\u0002\u0010±\u0001\u001a\u00020\u00112\t\b\u0002\u0010²\u0001\u001a\u00020\u00112\t\b\u0002\u0010«\u0001\u001a\u00020\u00112\f\b\u0002\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J!\u0010º\u0001\u001a\u00020\f2\u000f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u0001¢\u0006\u0006\bº\u0001\u0010»\u0001J8\u0010¾\u0001\u001a\u00020\f2\b\u0010¼\u0001\u001a\u00030\u009c\u00012\b\u0010½\u0001\u001a\u00030\u009c\u00012\b\u0010£\u0001\u001a\u00030\u009c\u00012\b\u0010¤\u0001\u001a\u00030\u009c\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u000f\u0010À\u0001\u001a\u00020\f¢\u0006\u0005\bÀ\u0001\u0010>J`\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00012\b\u0010Â\u0001\u001a\u00030Á\u00012\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00012\b\u0010£\u0001\u001a\u00030\u009c\u00012\b\u0010¤\u0001\u001a\u00030\u009c\u00012\u000f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u00012\u0007\u0010Å\u0001\u001a\u00020\u00112\u0007\u0010Æ\u0001\u001a\u00020\u0011¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u000f\u0010Ê\u0001\u001a\u00020\f¢\u0006\u0005\bÊ\u0001\u0010>J\u0012\u0010Ë\u0001\u001a\u00020\fH\u0086@¢\u0006\u0005\bË\u0001\u0010~J\u001e\u0010Ì\u0001\u001a\u00020\u00112\t\b\u0002\u0010\u008c\u0001\u001a\u00020QH\u0086@¢\u0006\u0006\bÌ\u0001\u0010\u008e\u0001J\u0011\u0010Í\u0001\u001a\u0004\u0018\u00010\u001a¢\u0006\u0005\bÍ\u0001\u0010tJ\u0011\u0010Î\u0001\u001a\u0004\u0018\u00010\u001a¢\u0006\u0005\bÎ\u0001\u0010tJ\"\u0010Ñ\u0001\u001a\u00020\f2\u0007\u0010H\u001a\u00030Ï\u00012\u0007\u0010Ð\u0001\u001a\u00020\u0011¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u0019\u0010Ô\u0001\u001a\u00020\f2\u0007\u0010\u0010\u001a\u00030Ó\u0001¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0011\u0010Ö\u0001\u001a\u00030Ó\u0001¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0011\u0010Ù\u0001\u001a\u00030Ø\u0001¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J@\u0010à\u0001\u001a\u00020\f2\n\u0010Û\u0001\u001a\u0005\u0018\u00010Ç\u00012\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Ç\u00012\n\b\u0002\u0010Þ\u0001\u001a\u00030Ý\u00012\n\b\u0002\u0010ß\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\bà\u0001\u0010á\u0001J(\u0010ä\u0001\u001a\u00020\f2\n\u0010â\u0001\u001a\u0005\u0018\u00010Ç\u00012\n\b\u0002\u0010ã\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\bä\u0001\u0010å\u0001J\u000f\u0010æ\u0001\u001a\u00020\f¢\u0006\u0005\bæ\u0001\u0010>J\u0013\u0010è\u0001\u001a\u0005\u0018\u00010ç\u0001¢\u0006\u0006\bè\u0001\u0010é\u0001J\u0013\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u0001¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u000f\u0010í\u0001\u001a\u00020\u0011¢\u0006\u0005\bí\u0001\u00102J\u0011\u0010î\u0001\u001a\u0004\u0018\u00010\u001a¢\u0006\u0005\bî\u0001\u0010tJB\u0010ô\u0001\u001a\u00020\f2\n\u0010ï\u0001\u001a\u0005\u0018\u00010Ç\u00012\n\u0010ð\u0001\u001a\u0005\u0018\u00010Ç\u00012\f\b\u0002\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u00012\n\b\u0002\u0010ó\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0013\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u0001¢\u0006\u0006\b÷\u0001\u0010ø\u0001J\u001f\u0010ú\u0001\u001a\u0011\u0012\u0005\u0012\u00030Ý\u0001\u0012\u0005\u0012\u00030Ý\u00010ù\u0001¢\u0006\u0006\bú\u0001\u0010û\u0001J\u0018\u0010ý\u0001\u001a\u00020\f2\u0007\u0010ü\u0001\u001a\u00020\u0011¢\u0006\u0005\bý\u0001\u0010,J\u000f\u0010þ\u0001\u001a\u00020\u0011¢\u0006\u0005\bþ\u0001\u00102J\u0018\u0010ÿ\u0001\u001a\u00020\f2\u0007\u0010ü\u0001\u001a\u00020\u0011¢\u0006\u0005\bÿ\u0001\u0010,J\u000f\u0010\u0080\u0002\u001a\u00020\u0011¢\u0006\u0005\b\u0080\u0002\u00102J\u001a\u0010\u0083\u0002\u001a\u00020\f2\b\u0010\u0082\u0002\u001a\u00030\u0081\u0002¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0002J\u0011\u0010\u0085\u0002\u001a\u00030\u0081\u0002¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u000f\u0010\u0087\u0002\u001a\u00020\u0011¢\u0006\u0005\b\u0087\u0002\u00102J\u000f\u0010\u0088\u0002\u001a\u00020\u0011¢\u0006\u0005\b\u0088\u0002\u00102J$\u0010\u008b\u0002\u001a\u00020\f2\b\u0010\u0089\u0002\u001a\u00030Ý\u00012\b\u0010\u008a\u0002\u001a\u00030Ý\u0001¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u001a\u0010\u008e\u0002\u001a\u00020\f2\b\u0010\u008d\u0002\u001a\u00030Ý\u0001¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u001a\u0010\u0092\u0002\u001a\u00020\f2\b\u0010\u0091\u0002\u001a\u00030\u0090\u0002¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J\u000f\u0010\u0094\u0002\u001a\u00020\f¢\u0006\u0005\b\u0094\u0002\u0010>J\u001a\u0010\u0096\u0002\u001a\u00020\f2\b\u0010\u0095\u0002\u001a\u00030\u0081\u0002¢\u0006\u0006\b\u0096\u0002\u0010\u0084\u0002J\u0011\u0010\u0097\u0002\u001a\u00030\u0081\u0002¢\u0006\u0006\b\u0097\u0002\u0010\u0086\u0002J\u0018\u0010\u0098\u0002\u001a\u00020\f2\u0007\u0010ü\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0098\u0002\u0010,J\u0011\u0010\u0099\u0002\u001a\u00030Ï\u0001¢\u0006\u0006\b\u0099\u0002\u0010\u009a\u0002J$\u0010\u009d\u0002\u001a\u00020\f2\b\u0010\u009b\u0002\u001a\u00030\u009c\u00012\b\u0010\u009c\u0002\u001a\u00030\u009c\u0001¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u000f\u0010\u009f\u0002\u001a\u00020\f¢\u0006\u0005\b\u009f\u0002\u0010>J\u000f\u0010 \u0002\u001a\u00020\u0011¢\u0006\u0005\b \u0002\u00102J\u000f\u0010¡\u0002\u001a\u00020\f¢\u0006\u0005\b¡\u0002\u0010>J\u000f\u0010¢\u0002\u001a\u00020\f¢\u0006\u0005\b¢\u0002\u0010>J\u0010\u0010£\u0002\u001a\u00020\u0001¢\u0006\u0006\b£\u0002\u0010¤\u0002J\u001a\u0010¥\u0002\u001a\u00020\f2\b\u0010ã\u0001\u001a\u00030Ý\u0001¢\u0006\u0006\b¥\u0002\u0010\u008f\u0002J\u0018\u0010¦\u0002\u001a\u00020\f2\u0007\u0010ü\u0001\u001a\u00020\u0011¢\u0006\u0005\b¦\u0002\u0010,J\u000f\u0010§\u0002\u001a\u00020\f¢\u0006\u0005\b§\u0002\u0010>J\u000f\u0010¨\u0002\u001a\u00020\f¢\u0006\u0005\b¨\u0002\u0010>J\u000f\u0010©\u0002\u001a\u00020\f¢\u0006\u0005\b©\u0002\u0010>J\u000f\u0010ª\u0002\u001a\u00020\f¢\u0006\u0005\bª\u0002\u0010>J\u0011\u0010«\u0002\u001a\u00020\fH\u0016¢\u0006\u0005\b«\u0002\u0010>J\u001f\u0010¯\u0002\u001a\u0005\u0018\u00010®\u00022\b\u0010\u00ad\u0002\u001a\u00030¬\u0002H\u0000¢\u0006\u0006\b¯\u0002\u0010°\u0002J\u0018\u0010²\u0002\u001a\u00020\f2\u0007\u0010±\u0002\u001a\u00020\u0011¢\u0006\u0005\b²\u0002\u0010,J\u000f\u0010³\u0002\u001a\u00020\u0011¢\u0006\u0005\b³\u0002\u00102J\u000f\u0010´\u0002\u001a\u00020\f¢\u0006\u0005\b´\u0002\u0010>J\u000f\u0010µ\u0002\u001a\u00020\f¢\u0006\u0005\bµ\u0002\u0010>JK\u0010º\u0002\u001a\u00020Q2\b\u0010\u00ad\u0002\u001a\u00030¬\u00022\n\b\u0002\u0010¶\u0002\u001a\u00030\u009c\u00012\n\b\u0002\u0010ã\u0001\u001a\u00030Ý\u00012\t\b\u0002\u0010·\u0002\u001a\u00020\u00112\f\b\u0002\u0010¹\u0002\u001a\u0005\u0018\u00010¸\u0002¢\u0006\u0006\bº\u0002\u0010»\u0002J\u0019\u0010½\u0002\u001a\u00020\u00112\u0007\u0010¼\u0002\u001a\u00020Q¢\u0006\u0006\b½\u0002\u0010¾\u0002J\u001c\u0010¿\u0002\u001a\u0005\u0018\u00010¬\u00022\u0007\u0010¼\u0002\u001a\u00020Q¢\u0006\u0006\b¿\u0002\u0010À\u0002JP\u0010Á\u0002\u001a\u00020\u00112\u0007\u0010¼\u0002\u001a\u00020Q2\f\b\u0002\u0010¶\u0002\u001a\u0005\u0018\u00010\u009c\u00012\f\b\u0002\u0010ã\u0001\u001a\u0005\u0018\u00010Ý\u00012\u000b\b\u0002\u0010·\u0002\u001a\u0004\u0018\u00010\u00112\f\b\u0002\u0010¹\u0002\u001a\u0005\u0018\u00010¸\u0002¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J\u001b\u0010Ã\u0002\u001a\u00020\u00112\u0007\u0010¼\u0002\u001a\u00020QH\u0016¢\u0006\u0006\bÃ\u0002\u0010¾\u0002J)\u0010Æ\u0002\u001a\u00020\f2\b\u0010Ä\u0002\u001a\u00030¬\u00022\r\u0010Å\u0002\u001a\b\u0012\u0004\u0012\u00020\f0[¢\u0006\u0006\bÆ\u0002\u0010Ç\u0002J$\u0010Ê\u0002\u001a\u00020\f2\b\u0010Ä\u0002\u001a\u00030¬\u00022\b\u0010É\u0002\u001a\u00030È\u0002¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J\u001a\u0010Ì\u0002\u001a\u00020\f2\b\u0010Ä\u0002\u001a\u00030¬\u0002¢\u0006\u0006\bÌ\u0002\u0010Í\u0002J\u001a\u0010Î\u0002\u001a\u00020\f2\b\u0010Ä\u0002\u001a\u00030¬\u0002¢\u0006\u0006\bÎ\u0002\u0010Í\u0002J\u0018\u0010Ï\u0002\u001a\u00020\f2\u0007\u0010ü\u0001\u001a\u00020\u0011¢\u0006\u0005\bÏ\u0002\u0010,J!\u0010Ñ\u0002\u001a\u00020\f2\u000f\u0010Ð\u0002\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[¢\u0006\u0006\bÑ\u0002\u0010Ò\u0002J\u001c\u0010Õ\u0002\u001a\u00020\f2\b\u0010Ô\u0002\u001a\u00030Ó\u0002H\u0016¢\u0006\u0006\bÕ\u0002\u0010Ö\u0002J\u0013\u0010×\u0002\u001a\u00030Ó\u0002H\u0016¢\u0006\u0006\b×\u0002\u0010Ø\u0002JK\u0010Ù\u0002\u001a\u00020\f2\b\u0010\u00ad\u0002\u001a\u00030¬\u00022\n\b\u0002\u0010¶\u0002\u001a\u00030\u009c\u00012\n\b\u0002\u0010ã\u0001\u001a\u00030Ý\u00012\t\b\u0002\u0010·\u0002\u001a\u00020\u00112\f\b\u0002\u0010¹\u0002\u001a\u0005\u0018\u00010¸\u0002¢\u0006\u0006\bÙ\u0002\u0010Ú\u0002J\u001a\u0010Û\u0002\u001a\u00020\u00112\b\u0010\u00ad\u0002\u001a\u00030¬\u0002¢\u0006\u0006\bÛ\u0002\u0010Ü\u0002J)\u0010à\u0002\u001a\u0005\u0018\u00010ß\u00022\b\u0010Ý\u0002\u001a\u00030Ý\u00012\b\u0010Þ\u0002\u001a\u00030Ý\u0001H\u0016¢\u0006\u0006\bà\u0002\u0010á\u0002J\u000f\u0010â\u0002\u001a\u00020\f¢\u0006\u0005\bâ\u0002\u0010>J\u000f\u0010ã\u0002\u001a\u00020\f¢\u0006\u0005\bã\u0002\u0010>J\u000f\u0010ä\u0002\u001a\u00020\f¢\u0006\u0005\bä\u0002\u0010>J\u0011\u0010å\u0002\u001a\u00020\fH\u0016¢\u0006\u0005\bå\u0002\u0010>J:\u0010ê\u0002\u001a\u00020\f2\b\u0010æ\u0002\u001a\u00030\u009c\u00012\b\u0010ç\u0002\u001a\u00030\u009c\u00012\b\u0010è\u0002\u001a\u00030\u009c\u00012\b\u0010é\u0002\u001a\u00030\u009c\u0001H\u0014¢\u0006\u0006\bê\u0002\u0010¿\u0001J\u0011\u0010ë\u0002\u001a\u00020\fH\u0016¢\u0006\u0005\bë\u0002\u0010>R\u001a\u0010ï\u0002\u001a\u00030ì\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0002\u0010î\u0002R\u001a\u0010ò\u0002\u001a\u00030ð\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0002\u0010ñ\u0002R\u001a\u0010õ\u0002\u001a\u00030ó\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b×\u0002\u0010ô\u0002R\u001a\u0010ø\u0002\u001a\u00030ö\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0002\u0010÷\u0002R\u001c\u0010û\u0002\u001a\u00070ù\u0002R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010ú\u0002R!\u0010ý\u0002\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010ü\u0002R!\u0010þ\u0002\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010ü\u0002R\u001d\u0010\u0083\u0003\u001a\u00030ÿ\u00028\u0006¢\u0006\u0010\n\u0006\bÕ\u0002\u0010\u0080\u0003\u001a\u0006\b\u0081\u0003\u0010\u0082\u0003R\u0017\u0010\u0086\u0003\u001a\u00030\u0084\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010\u0085\u0003R\u0018\u0010\u0088\u0003\u001a\u00030\u0084\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0003\u0010\u0085\u0003R\u0018\u0010\u008c\u0003\u001a\u00030\u0089\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0003\u0010\u008b\u0003R\u0018\u0010\u0090\u0003\u001a\u00030\u008d\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0003\u0010\u008f\u0003R\u0019\u0010\u0093\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0003\u0010\u0092\u0003R\u0019\u0010\u0095\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0003\u0010\u0092\u0003R\u0017\u0010\u0097\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010\u0096\u0003R\u0017\u0010\u0098\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0002\u0010\u0096\u0003R\u001a\u0010\u009b\u0003\u001a\u00030\u0099\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0002\u0010\u009a\u0003R\u001a\u0010\u009f\u0003\u001a\u00030\u009c\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0003\u0010\u009e\u0003R\u001a\u0010£\u0003\u001a\u00030 \u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¡\u0003\u0010¢\u0003R\u001a\u0010§\u0003\u001a\u00030¤\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0003\u0010¦\u0003R!\u0010©\u0003\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0003\u0010ü\u0002R,\u0010®\u0003\u001a\u0005\u0018\u00010Ó\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bª\u0003\u0010«\u0003\u001a\u0006\b¬\u0003\u0010Ø\u0002\"\u0006\b\u00ad\u0003\u0010Ö\u0002R\u001a\u0010°\u0003\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010¯\u0003R%\u0010µ\u0003\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\f0²\u00030±\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0003\u0010´\u0003R+\u0010¼\u0003\u001a\u0004\u0018\u00010Q8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¶\u0003\u0010·\u0003\u001a\u0006\b¸\u0003\u0010¹\u0003\"\u0006\bº\u0003\u0010»\u0003R\u0019\u0010¾\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0003\u0010\u0092\u0003R\u0019\u0010À\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0003\u0010\u0092\u0003R\u0019\u0010Â\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0003\u0010\u0092\u0003R\u0019\u0010Å\u0003\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0003\u0010Ä\u0003R\u0018\u0010É\u0003\u001a\u00030Æ\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0003\u0010È\u0003R\u0018\u0010Í\u0003\u001a\u00030Ê\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0003\u0010Ì\u0003R\u0018\u0010Ñ\u0003\u001a\u00030Î\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0003\u0010Ð\u0003R\u001a\u0010Õ\u0003\u001a\u00030Ò\u00038\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0003\u0010Ô\u0003R\u0019\u0010×\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0003\u0010\u0092\u0003R\u0018\u0010Û\u0003\u001a\u00030Ø\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0003\u0010Ú\u0003R\u001a\u0010Þ\u0003\u001a\u00030Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0003\u0010Ý\u0003R\u0019\u0010à\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0003\u0010\u0092\u0003R\u0019\u0010â\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0003\u0010\u0092\u0003R\u0019\u0010ä\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0003\u0010\u0092\u0003R\u0019\u0010æ\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0003\u0010\u0092\u0003R\u0018\u0010ê\u0003\u001a\u00030ç\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0003\u0010é\u0003R\"\u0010ï\u0003\u001a\r ì\u0003*\u0005\u0018\u00010ë\u00030ë\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0003\u0010î\u0003R \u0010ó\u0003\u001a\t\u0012\u0002\b\u0003\u0018\u00010ð\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0003\u0010ò\u0003R\u0017\u0010ö\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bô\u0003\u0010õ\u0003R\u001a\u0010ú\u0003\u001a\u0005\u0018\u00010÷\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bø\u0003\u0010ù\u0003R\u0017\u0010ü\u0003\u001a\u00020\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bû\u0003\u0010¤\u0002R\u0017\u0010þ\u0003\u001a\u00020\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bý\u0003\u0010¤\u0002¨\u0006\u0080\u0004"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/zho;", "Lcom/oplus/aiunit/vision/jm5;", "Landroid/content/Context;", HttpHeaders.CTX, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/ViewGroup;", "parent", "", "I2", "(Landroid/view/ViewGroup;)V", "Lcom/oplus/aiunit/vision/r98;", "spec", "", "z2", "(Lcom/oplus/aiunit/vision/r98;)Z", "currentDepth", "currentOutline", "fusedUriChanged", "needFusedTrack", "x2", "(Lcom/oplus/aiunit/vision/r98;ZZZZ)Z", "Landroid/net/Uri;", "prevActiveUri", "prevSplit", "targetDepth", "targetOutline", "fusedContentRefresh", "wasFusedStage", "w2", "(Landroid/net/Uri;ZLcom/oplus/aiunit/vision/r98;ZZZZZ)Z", "Lcom/oplus/aiunit/vision/q98$b;", "Z1", "()Lcom/oplus/aiunit/vision/q98$b;", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "r1", "(Lcom/oplus/aiunit/vision/dxd;)V", "outlineEnabled", "Q2", "(Z)V", "fusedUri", "forceReload", "W2", "(Landroid/net/Uri;Z)V", "d3", "()Z", "l3", "blocking", "skipLayoutApply", "p3", "(ZZ)V", "required", "s1", "Lkotlin/Result;", "U0", "()Ljava/lang/Object;", "i2", "()V", "n3", "T1", "X1", "K2", "o3", "c3", "k3", "k2", "Lcom/oplus/aiunit/vision/nh9;", TypedValues.AttributesType.S_TARGET, "setHostPresentation", "(Lcom/oplus/aiunit/vision/nh9;)V", "Landroid/view/Surface;", "surface", "setVideoSurface", "(Landroid/view/Surface;)V", "play", "pause", "", "positionMs", "Lcom/heytap/health/video/model/SeekMode;", "mode", "q", "(JLcom/heytap/health/video/model/SeekMode;)V", "getCurrentPositionMs", "()J", "getDurationMs", ExifInterface.LONGITUDE_EAST, "Lkotlin/Function0;", "onReady", "onDestroyed", "j3", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "uri", "setVideoUri", "(Landroid/net/Uri;)V", "G2", "Q1", "sourceUri", "J2", "depthEffectEnabled", "outlineEffectEnabled", "F2", "(ZZ)Z", "Lcom/oplus/aiunit/vision/q98;", "q1", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v2", "getFusedStageUri", "()Landroid/net/Uri;", "v3", "y2", "getOutlineParams", "()Lcom/oplus/aiunit/vision/dxd;", "requireRingBeforePresent", "requireOverlayBeforePresent", "P2", "K1", "W1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T0", "C2", "deferStaticOverlays", "H1", "m3", "N2", "U1", "z1", "S0", "q2", "r2", "B2", "a3", "timeoutMs", "B1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y1", "V1", "D1", "E2", "D2", "A1", "v1", "Z2", "m2", "L1", "c2", "targetMs", "frameIntervalMs", "", "frameIndex", "C1", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z3", "w1", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outWidth", "outHeight", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/rre;", "overlays", "markSeekStale", "performSeek", "flatCompositeExport", "Lcom/heytap/health/video/internal/export/b$a;", "d2", "(JIIILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I1", "a2", "staticMainWithGlVideoOverlays", "compositeMaskedThumbnail", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "M1", "(IILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLcom/heytap/health/video/api/MainContentExportTrack;)Lcom/heytap/health/video/internal/export/b$a;", "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "R2", "(Ljava/util/List;)V", "renderWidth", "renderHeight", "Y1", "(IIII)V", "P1", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "portraitIncludesDepthBase", "backgroundIsFullComposite", "Landroid/graphics/Bitmap;", "N1", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;IILjava/util/List;ZZ)Landroid/graphics/Bitmap;", "V2", "E1", "u1", "getDepthOriginalVideoUri", "getDepthPortraitVideoUri", "Lcom/oplus/aiunit/vision/i9n;", "resetFirst", "t1", "(Lcom/oplus/aiunit/vision/i9n;Z)V", "Lcom/oplus/aiunit/vision/hpe;", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "getPresentationShape", "()Lcom/oplus/aiunit/vision/hpe;", "Lcom/heytap/health/video/model/DepthCompositionMode;", "getDepthCompositionMode", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "background", DownloadService.KEY_FOREGROUND, "", "backgroundAlpha", "foregroundAlpha", "g3", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "bitmap", "alpha", "e3", "(Landroid/graphics/Bitmap;F)V", "O1", "Lcom/oplus/aiunit/vision/qj5;", "getDepthBackgroundExportSource", "()Lcom/oplus/aiunit/vision/qj5;", "Lcom/oplus/aiunit/vision/sn5;", "getDepthStaticLayerExportSource", "()Lcom/oplus/aiunit/vision/sn5;", "n2", "g2", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "f3", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "Lcom/oplus/aiunit/vision/cn5;", "getDepthSlotMasksForExport", "()Lcom/oplus/aiunit/vision/cn5;", "Lkotlin/Pair;", "getMaskEdge", "()Lkotlin/Pair;", "enabled", "setUserMaskEffectEnabled", "H2", "setCutoutEnabled", "s2", "", "colorHex", "setCutoutColor", "(Ljava/lang/String;)V", "getCutoutColor", "()Ljava/lang/String;", "t2", "u2", "dxNormalized", "dyNormalized", "n", "(FF)V", "scaleFactor", "o", "(F)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "setPreviewWindowPolicy", "(Lcom/oplus/aiunit/vision/rxe;)V", "b3", "color", "setMaskOutsideColor", "getMaskOutsideColor", "setMaskOutsidePreviewEnabled", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "widthPx", "heightPx", "j", "(II)V", "i3", "isPlaying", "b", "c", "getMiddleLayerContainer", "()Landroid/widget/FrameLayout;", "setMiddleLayerAlpha", "setAutoSyncMiddleLayer", "t3", "s3", "r3", "u3", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "view", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$c;", "M2", "(Landroid/view/View;)Lcom/heytap/health/video/depth/DepthCompositePlayerView$c;", "wasMainPlaying", "J1", "A2", "b2", Node.I_TAG, "layerZ", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "p1", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "overlayId", "Y2", "(J)Z", "f2", "(J)Landroid/view/View;", "y3", "(JLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Boolean;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Z", "f", "overlayRoot", "rebind", "T2", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "Landroidx/media3/common/VideoSize;", "videoSize", "x3", "(Landroid/view/View;Landroidx/media3/common/VideoSize;)V", "S2", "(Landroid/view/View;)V", "j2", "setOverlayInteractionEnabled", "listener", "setOnOverlayEditHistoryChangedListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/fm5;", TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fm5;)V", "k", "()Lcom/oplus/aiunit/vision/fm5;", "h3", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "p2", "(Landroid/view/View;)Z", "x", "y", "Lcom/oplus/aiunit/vision/mm5;", CmcdData.STREAM_TYPE_LIVE, "(FF)Lcom/oplus/aiunit/vision/mm5;", "d", "O2", "F1", "release", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "e", "Lcom/oplus/aiunit/vision/mn5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/mn5;", "stageSession", "Lcom/oplus/aiunit/vision/rn5;", "Lcom/oplus/aiunit/vision/rn5;", "staticLayerController", "Lcom/oplus/aiunit/vision/ml5;", "Lcom/oplus/aiunit/vision/ml5;", "effectToggleController", "Lcom/heytap/health/video/depth/export/DepthPreviewExportBridge;", "Lcom/heytap/health/video/depth/export/DepthPreviewExportBridge;", "previewExportBridge", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$b;", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$b;", "controllerHost", "Lkotlin/jvm/functions/Function0;", "externalSurfaceReadyListener", "externalSurfaceDestroyedListener", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "getGlView", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "Lcom/oplus/aiunit/vision/r4h;", "Lcom/oplus/aiunit/vision/r4h;", "ringPreviewReadyNotifier", "r", "overlayPreviewReadyNotifier", "Lcom/oplus/aiunit/vision/awe;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/awe;", "presentationMutationGate", "Lcom/oplus/aiunit/vision/sc3;", "t", "Lcom/oplus/aiunit/vision/sc3;", "coldStartCompositeHoldGate", "u", "Z", "coldStartHoldPlayAuthorized", "v", "mirroredRequireOverlayBeforePresent", "Landroid/widget/FrameLayout;", "betweenOverlaysHost", "topOverlaysHost", "Lcom/oplus/aiunit/vision/nm5;", "Lcom/oplus/aiunit/vision/nm5;", "overlaySlots", "Lcom/oplus/aiunit/vision/yl5;", "z", "Lcom/oplus/aiunit/vision/yl5;", "glOverlayPublisher", "Lcom/oplus/aiunit/vision/zl5;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/zl5;", "middleLayerSync", "Lcom/oplus/aiunit/vision/em5;", "B", "Lcom/oplus/aiunit/vision/em5;", "overlayEditHistory", "C", "onOverlayEditHistoryChanged", "D", "Lcom/oplus/aiunit/vision/fm5;", "getPendingGestureEditSnapshot", "setPendingGestureEditSnapshot", "pendingGestureEditSnapshot", "Landroid/view/Surface;", "previewSurface", "", "Lkotlin/coroutines/Continuation;", UserInfo.SEX_FEMALE, "Ljava/util/List;", "previewSurfaceReadyWaiters", "G", "Ljava/lang/Long;", "getSelectedOverlayId", "()Ljava/lang/Long;", "setSelectedOverlayId", "(Ljava/lang/Long;)V", "selectedOverlayId", "H", "overlayInteractionEnabled", "I", "isFusedStage", "L", "outlineEffectEnabledSync", "M", "Lcom/oplus/aiunit/vision/dxd;", "outlineParamsSync", "com/heytap/health/video/depth/DepthCompositePlayerView$selectionChrome$1", "Q", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$selectionChrome$1;", "selectionChrome", "Lcom/oplus/aiunit/vision/im5;", "R", "Lcom/oplus/aiunit/vision/im5;", "overlayInteractionController", "Lcom/heytap/health/video/depth/overlay/DepthOverlayExoPlaybackCoordinator;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/video/depth/overlay/DepthOverlayExoPlaybackCoordinator;", "overlayExoPlayback", "Lcom/oplus/aiunit/vision/gm5;", "d0", "Lcom/oplus/aiunit/vision/gm5;", "overlayExportSession", "e0", "autoSyncMiddleLayer", "com/heytap/health/video/depth/DepthCompositePlayerView$e", "f0", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$e;", "middleLayerSyncTask", "g0", "Lcom/oplus/aiunit/vision/hpe;", "presentationShapeSpec", "h0", "hostSuppressesPlayback", "i0", "resumeMainWhenHostResumes", "j0", "released", "k0", "prepareDone", "Ljava/util/concurrent/atomic/AtomicBoolean;", "l0", "Ljava/util/concurrent/atomic/AtomicBoolean;", "gpuReleaseStarted", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "m0", "Ljava/util/concurrent/ExecutorService;", "releaseExecutor", "Ljava/util/concurrent/Future;", "n0", "Ljava/util/concurrent/Future;", "gpuReleaseFuture", "getHostContext", "()Landroid/content/Context;", "hostContext", "Landroid/view/ViewParent;", "getHostParent", "()Landroid/view/ViewParent;", "hostParent", "getTopOverlaysHostForExport$lib_video_release", "topOverlaysHostForExport", "getBetweenOverlaysHostForExport$lib_video_release", "betweenOverlaysHostForExport", "o0", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthCompositePlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthCompositePlayerView.kt\ncom/heytap/health/video/depth/DepthCompositePlayerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,2169:1\n1#2:2170\n1#2:2183\n1#2:2205\n1869#3,2:2171\n1617#3,9:2173\n1869#3:2182\n1870#3:2184\n1626#3:2185\n1788#3,4:2186\n1740#3,3:2191\n1617#3,9:2195\n1869#3:2204\n1870#3:2206\n1626#3:2207\n1740#3,3:2209\n1869#3,2:2223\n1761#3,3:2225\n326#4:2190\n326#4:2194\n326#4:2208\n351#5,11:2212\n*S KotlinDebug\n*F\n+ 1 DepthCompositePlayerView.kt\ncom/heytap/health/video/depth/DepthCompositePlayerView\n*L\n1010#1:2183\n1081#1:2205\n743#1:2171,2\n1010#1:2173,9\n1010#1:2182\n1010#1:2184\n1010#1:2185\n1011#1:2186,4\n1023#1:2191,3\n1081#1:2195,9\n1081#1:2204\n1081#1:2206\n1081#1:2207\n1092#1:2209,3\n1422#1:2223,2\n1473#1:2225,3\n1022#1:2190\n1035#1:2194\n1091#1:2208\n1234#1:2212,11\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView extends FrameLayout implements zho, jm5 {

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int p0 = 1056061631;
    public static final int q0 = -852335421;

    /* renamed from: r0, reason: collision with root package name */
    public static final int f113r0 = 126031816;
    public static final int s0 = 38805527;
    public static final int t0 = 769976566;
    public static final int u0 = 616256740;

    /* renamed from: A, reason: from kotlin metadata */
    public zl5 middleLayerSync;

    /* renamed from: B, reason: from kotlin metadata */
    public em5 overlayEditHistory;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onOverlayEditHistoryChanged;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public DepthOverlayEditSnapshot pendingGestureEditSnapshot;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public Surface previewSurface;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final List<Continuation<Unit>> previewSurfaceReadyWaiters;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public Long selectedOverlayId;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean overlayInteractionEnabled;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isFusedStage;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean outlineEffectEnabledSync;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public OutlineMaskParams outlineParamsSync;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final DepthCompositePlayerView$selectionChrome$1 selectionChrome;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final im5 overlayInteractionController;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final DepthOverlayExoPlaybackCoordinator overlayExoPlayback;

    /* renamed from: d0, reason: from kotlin metadata */
    public gm5 overlayExportSession;

    /* renamed from: e0, reason: from kotlin metadata */
    public boolean autoSyncMiddleLayer;

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final e middleLayerSyncTask;

    /* renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public PlayerPresentationShapeSpec presentationShapeSpec;

    /* renamed from: h0, reason: from kotlin metadata */
    public boolean hostSuppressesPlayback;

    /* renamed from: i, reason: from kotlin metadata */
    public mn5 stageSession;

    /* renamed from: i0, reason: from kotlin metadata */
    public boolean resumeMainWhenHostResumes;

    /* renamed from: j, reason: from kotlin metadata */
    public rn5 staticLayerController;

    /* renamed from: j0, reason: from kotlin metadata */
    public volatile boolean released;

    /* renamed from: k, reason: from kotlin metadata */
    public ml5 effectToggleController;

    /* renamed from: k0, reason: from kotlin metadata */
    public volatile boolean prepareDone;

    /* renamed from: l, reason: from kotlin metadata */
    public DepthPreviewExportBridge previewExportBridge;

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean gpuReleaseStarted;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final b controllerHost;

    /* renamed from: m0, reason: from kotlin metadata */
    public final ExecutorService releaseExecutor;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> externalSurfaceReadyListener;

    /* renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public volatile Future<?> gpuReleaseFuture;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> externalSurfaceDestroyedListener;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final SingleVideoDepthCompositeView glView;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final r4h ringPreviewReadyNotifier;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final r4h overlayPreviewReadyNotifier;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final awe presentationMutationGate;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final sc3 coldStartCompositeHoldGate;

    /* renamed from: u, reason: from kotlin metadata */
    public volatile boolean coldStartHoldPlayAuthorized;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean mirroredRequireOverlayBeforePresent;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout betweenOverlaysHost;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout topOverlaysHost;

    /* renamed from: y, reason: from kotlin metadata */
    public nm5 overlaySlots;

    /* renamed from: z, reason: from kotlin metadata */
    public yl5 glOverlayPublisher;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositePlayerView$a;", "", "<init>", "()V", "", "TAG_OVERLAY_VIDEO_REBIND", "I", "d", "()I", "TAG_OVERLAY_EXPORT_IMAGE_URI", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "TAG_OVERLAY_VIDEO_WIDTH", "e", "TAG_OVERLAY_VIDEO_HEIGHT", "c", "TAG_OVERLAY_UNAPPLIED_ROTATION", "b", "", "GPU_RELEASE_AWAIT_MS", "J", "", "TAG", "Ljava/lang/String;", "COVER_UNCOVER_MIN_PRESENT_FRAMES", "TAG_OVERLAY_VIDEO_LISTENER_INSTALLED", "Z_LAYER_VIDEO_BOTTOM", "Z_LAYER_PORTRAIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.DepthCompositePlayerView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return DepthCompositePlayerView.f113r0;
        }

        public final int b() {
            return DepthCompositePlayerView.u0;
        }

        public final int c() {
            return DepthCompositePlayerView.t0;
        }

        public final int d() {
            return DepthCompositePlayerView.p0;
        }

        public final int e() {
            return DepthCompositePlayerView.s0;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\tH\u0096@¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u000eJ\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u001cR\u0014\u0010/\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u000eR\u0016\u00106\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010)R\u0016\u00108\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010)R\u0014\u0010<\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010CR\u0014\u0010J\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositePlayerView$b;", "Lcom/oplus/aiunit/vision/nn5;", "Lcom/oplus/aiunit/vision/tn5;", "Lcom/oplus/aiunit/vision/nl5;", "Lcom/oplus/aiunit/vision/vm5;", "<init>", "(Lcom/heytap/health/video/depth/DepthCompositePlayerView;)V", "Landroid/view/Surface;", "surface", "", "y", "(Landroid/view/Surface;)V", "", "v", "()Z", CmcdData.STREAMING_FORMAT_HLS, "u", "Lcom/heytap/health/video/model/DepthCompositionMode;", "f", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "Lkotlin/Function0;", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "holdFailed", "x", "(Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "", "getCurrentPositionMs", "()J", CmcdData.STREAM_TYPE_LIVE, "Landroid/net/Uri;", "r", "()Landroid/net/Uri;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "b", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "c", "()Landroid/view/Surface;", "previewSurface", "w", "depthEffectEnabled", "n", "originalVideoUri", "d", "portraitVideoUri", "Lcom/oplus/aiunit/vision/mn5;", "g", "()Lcom/oplus/aiunit/vision/mn5;", "stageSession", "Lcom/oplus/aiunit/vision/rn5;", "e", "()Lcom/oplus/aiunit/vision/rn5;", "staticLayer", "Landroid/widget/FrameLayout;", "t", "()Landroid/widget/FrameLayout;", "betweenOverlaysHost", "o", "topOverlaysHost", "Lcom/oplus/aiunit/vision/nm5;", "j", "()Lcom/oplus/aiunit/vision/nm5;", "overlaySlots", "Lcom/oplus/aiunit/vision/yl5;", "q", "()Lcom/oplus/aiunit/vision/yl5;", "glOverlayPublisher", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b implements nn5, tn5, nl5, vm5 {
        public b() {
        }

        public static final void C(Function0 function0) {
            function0.invoke();
        }

        @Override // com.oplus.aiunit.vision.nl5
        public boolean A() {
            return g().e0();
        }

        @Override // com.oplus.aiunit.vision.vm5
        @Nullable
        public Object F(@NotNull Continuation<? super Unit> continuation) {
            Object objV1 = DepthCompositePlayerView.this.v1(continuation);
            return objV1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV1 : Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.tn5, com.oplus.aiunit.vision.nl5
        public void a() {
            DepthCompositePlayerView.this.a();
        }

        @Override // com.oplus.aiunit.vision.nn5, com.oplus.aiunit.vision.tn5, com.oplus.aiunit.vision.nl5, com.oplus.aiunit.vision.vm5
        @NotNull
        public SingleVideoDepthCompositeView b() {
            return DepthCompositePlayerView.this.getGlView();
        }

        @Override // com.oplus.aiunit.vision.nn5, com.oplus.aiunit.vision.tn5
        @Nullable
        public Surface c() {
            return DepthCompositePlayerView.this.previewSurface;
        }

        @Override // com.oplus.aiunit.vision.tn5
        @Nullable
        public Uri d() {
            return g().getPortraitVideoUri();
        }

        @Override // com.oplus.aiunit.vision.vm5
        @NotNull
        public rn5 e() {
            rn5 rn5Var = DepthCompositePlayerView.this.staticLayerController;
            if (rn5Var != null) {
                return rn5Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            return null;
        }

        @Override // com.oplus.aiunit.vision.nn5, com.oplus.aiunit.vision.nl5
        @NotNull
        public DepthCompositionMode f() {
            rn5 rn5Var = DepthCompositePlayerView.this.staticLayerController;
            if (rn5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                rn5Var = null;
            }
            return rn5Var.h();
        }

        @Override // com.oplus.aiunit.vision.nl5, com.oplus.aiunit.vision.vm5
        @NotNull
        public mn5 g() {
            mn5 mn5Var = DepthCompositePlayerView.this.stageSession;
            if (mn5Var != null) {
                return mn5Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            return null;
        }

        @Override // com.oplus.aiunit.vision.vm5
        public long getCurrentPositionMs() {
            return g().A();
        }

        @Override // com.oplus.aiunit.vision.nn5
        public boolean h() {
            return DepthCompositePlayerView.this.getIsFusedStage();
        }

        @Override // com.oplus.aiunit.vision.nn5, com.oplus.aiunit.vision.nl5
        public void i(@NotNull final Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            DepthCompositePlayerView.this.post(new Runnable() { // from class: com.oplus.aiunit.vision.hl5
                @Override // java.lang.Runnable
                public final void run() {
                    DepthCompositePlayerView.b.C(action);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.vm5
        @NotNull
        public nm5 j() {
            nm5 nm5Var = DepthCompositePlayerView.this.overlaySlots;
            if (nm5Var != null) {
                return nm5Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            return null;
        }

        @Override // com.oplus.aiunit.vision.vm5
        public void k() {
            DepthCompositePlayerView.this.t3();
        }

        @Override // com.oplus.aiunit.vision.vm5
        public boolean l() {
            return DepthCompositePlayerView.this.n2();
        }

        @Override // com.oplus.aiunit.vision.tn5
        public void m() {
            g().M();
        }

        @Override // com.oplus.aiunit.vision.tn5
        @Nullable
        public Uri n() {
            return g().getOriginalVideoUri();
        }

        @Override // com.oplus.aiunit.vision.vm5
        @NotNull
        public FrameLayout o() {
            return DepthCompositePlayerView.this.topOverlaysHost;
        }

        @Override // com.oplus.aiunit.vision.vm5
        public void p() {
            DepthCompositePlayerView.this.Z2();
        }

        @Override // com.oplus.aiunit.vision.vm5
        @NotNull
        public yl5 q() {
            yl5 yl5Var = DepthCompositePlayerView.this.glOverlayPublisher;
            if (yl5Var != null) {
                return yl5Var;
            }
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            return null;
        }

        @Override // com.oplus.aiunit.vision.nl5
        @Nullable
        public Uri r() {
            return g().l();
        }

        @Override // com.oplus.aiunit.vision.tn5
        public void s() {
            g().U();
        }

        @Override // com.oplus.aiunit.vision.vm5
        @NotNull
        public FrameLayout t() {
            return DepthCompositePlayerView.this.betweenOverlaysHost;
        }

        @Override // com.oplus.aiunit.vision.nn5
        public boolean u() {
            return DepthCompositePlayerView.this.outlineEffectEnabledSync;
        }

        @Override // com.oplus.aiunit.vision.nn5
        public boolean v() {
            rn5 rn5Var = DepthCompositePlayerView.this.staticLayerController;
            if (rn5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                rn5Var = null;
            }
            return rn5Var.l();
        }

        @Override // com.oplus.aiunit.vision.nn5
        public boolean w() {
            ml5 ml5Var = DepthCompositePlayerView.this.effectToggleController;
            if (ml5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
                ml5Var = null;
            }
            return ml5Var.getDepthEffectEnabledSync();
        }

        @Override // com.oplus.aiunit.vision.nn5
        public void x(boolean holdFailed) {
            ml5 ml5Var = DepthCompositePlayerView.this.effectToggleController;
            if (ml5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
                ml5Var = null;
            }
            ml5Var.m(holdFailed);
        }

        @Override // com.oplus.aiunit.vision.nn5
        public void y(@NotNull Surface surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            DepthCompositePlayerView.this.previewSurface = surface;
        }

        @Override // com.oplus.aiunit.vision.nl5
        public void z() {
            DepthCompositePlayerView.w3(DepthCompositePlayerView.this, false, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"¨\u0006#"}, d2 = {"Lcom/heytap/health/video/depth/DepthCompositePlayerView$c;", "", "", "layerZ", "", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(IFFFFFLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", UserInfo.SEX_FEMALE, "()F", "d", "e", "g", "f", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.DepthCompositePlayerView$c, reason: from toString */
    public static final /* data */ class DepthOverlaySlotExportInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float offsetXPx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float offsetYPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        public DepthOverlaySlotExportInfo(int i, float f, float f2, float f3, float f4, float f5, @NotNull DepthOverlayExportTrack exportTrack) {
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.layerZ = i;
            this.alpha = f;
            this.offsetXPx = f2;
            this.offsetYPx = f3;
            this.scale = f4;
            this.rotationDeg = f5;
            this.exportTrack = exportTrack;
        }

        /* renamed from: a, reason: from getter */
        public final float getAlpha() {
            return this.alpha;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        /* renamed from: c, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: d, reason: from getter */
        public final float getOffsetXPx() {
            return this.offsetXPx;
        }

        /* renamed from: e, reason: from getter */
        public final float getOffsetYPx() {
            return this.offsetYPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DepthOverlaySlotExportInfo)) {
                return false;
            }
            DepthOverlaySlotExportInfo depthOverlaySlotExportInfo = (DepthOverlaySlotExportInfo) other;
            return this.layerZ == depthOverlaySlotExportInfo.layerZ && Float.compare(this.alpha, depthOverlaySlotExportInfo.alpha) == 0 && Float.compare(this.offsetXPx, depthOverlaySlotExportInfo.offsetXPx) == 0 && Float.compare(this.offsetYPx, depthOverlaySlotExportInfo.offsetYPx) == 0 && Float.compare(this.scale, depthOverlaySlotExportInfo.scale) == 0 && Float.compare(this.rotationDeg, depthOverlaySlotExportInfo.rotationDeg) == 0 && this.exportTrack == depthOverlaySlotExportInfo.exportTrack;
        }

        /* renamed from: f, reason: from getter */
        public final float getRotationDeg() {
            return this.rotationDeg;
        }

        /* renamed from: g, reason: from getter */
        public final float getScale() {
            return this.scale;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.layerZ) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + this.exportTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepthOverlaySlotExportInfo(layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDepthCompositePlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthCompositePlayerView.kt\ncom/heytap/health/video/depth/DepthCompositePlayerView$awaitPreviewSurfaceReady$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2169:1\n1#2:2170\n*E\n"})
    public static final class d implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        public final void a(Throwable th) {
            List list = DepthCompositePlayerView.this.previewSurfaceReadyWaiters;
            DepthCompositePlayerView depthCompositePlayerView = DepthCompositePlayerView.this;
            CancellableContinuation<Unit> cancellableContinuation = this.j;
            synchronized (list) {
                depthCompositePlayerView.previewSurfaceReadyWaiters.remove(cancellableContinuation);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/video/depth/DepthCompositePlayerView$e", "Ljava/lang/Runnable;", "", "run", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DepthCompositePlayerView.this.k3()) {
                if (DepthCompositePlayerView.this.presentationMutationGate.getActive()) {
                    DepthCompositePlayerView.this.presentationMutationGate.d();
                    DepthCompositePlayerView.this.postOnAnimation(this);
                    return;
                }
                yl5 yl5Var = DepthCompositePlayerView.this.glOverlayPublisher;
                if (yl5Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
                    yl5Var = null;
                }
                yl5Var.A();
                DepthCompositePlayerView.this.postOnAnimation(this);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DepthCompositePlayerView(@NotNull Context ctx) {
        this(ctx, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public static final Unit A0(DepthCompositePlayerView depthCompositePlayerView) {
        Function0<Unit> function0 = depthCompositePlayerView.onOverlayEditHistoryChanged;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit B0(DepthCompositePlayerView depthCompositePlayerView) {
        mn5 mn5Var = depthCompositePlayerView.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.O();
        return Unit.INSTANCE;
    }

    public static final Unit C0(DepthCompositePlayerView depthCompositePlayerView) {
        mn5 mn5Var = depthCompositePlayerView.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.b0();
        return Unit.INSTANCE;
    }

    public static final Unit D0(DepthCompositePlayerView depthCompositePlayerView, boolean z) {
        depthCompositePlayerView.setAutoSyncMiddleLayer(z);
        return Unit.INSTANCE;
    }

    public static final boolean E0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.autoSyncMiddleLayer;
    }

    public static final Unit F0(DepthCompositePlayerView depthCompositePlayerView) {
        zl5 zl5Var = depthCompositePlayerView.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.l();
        return Unit.INSTANCE;
    }

    public static final boolean G0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.l3();
    }

    public static final void G1(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.glView.l();
        depthCompositePlayerView.released = true;
    }

    public static final boolean H0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.isFusedStage;
    }

    public static final Unit I0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.ringPreviewReadyNotifier.c();
        return Unit.INSTANCE;
    }

    public static final Unit J0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.overlayPreviewReadyNotifier.c();
        return Unit.INSTANCE;
    }

    public static final Unit K0(DepthCompositePlayerView depthCompositePlayerView) {
        zl5 zl5Var = depthCompositePlayerView.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.g();
        depthCompositePlayerView.a();
        return Unit.INSTANCE;
    }

    public static final Unit L0(DepthCompositePlayerView depthCompositePlayerView, Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        depthCompositePlayerView.previewSurface = surface;
        mn5 mn5Var = depthCompositePlayerView.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.M();
        depthCompositePlayerView.X1();
        Function0<Unit> function0 = depthCompositePlayerView.externalSurfaceReadyListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void L2(DepthCompositePlayerView depthCompositePlayerView) {
        if (depthCompositePlayerView.presentationMutationGate.getActive()) {
            depthCompositePlayerView.presentationMutationGate.d();
            return;
        }
        yl5 yl5Var = depthCompositePlayerView.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.u();
        depthCompositePlayerView.a();
    }

    public static final Unit M0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.T1();
        depthCompositePlayerView.X1();
        Function0<Unit> function0 = depthCompositePlayerView.externalSurfaceDestroyedListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit N0(DepthCompositePlayerView depthCompositePlayerView, long j) {
        depthCompositePlayerView.glView.I2(j);
        return Unit.INSTANCE;
    }

    public static final Unit O0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.a();
        return Unit.INSTANCE;
    }

    public static final Unit P0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.K2();
        return Unit.INSTANCE;
    }

    public static final Unit Q0(DepthCompositePlayerView depthCompositePlayerView) {
        em5 em5Var = depthCompositePlayerView.overlayEditHistory;
        if (em5Var != null) {
            if (em5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlayEditHistory");
                em5Var = null;
            }
            em5Var.a();
        }
        return Unit.INSTANCE;
    }

    public static final Unit R0(final DepthCompositePlayerView depthCompositePlayerView, final View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        depthCompositePlayerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.xk5
            @Override // java.lang.Runnable
            public final void run() {
                DepthCompositePlayerView.r(this.i, it);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit S1(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.setSelectedOverlayId(null);
        depthCompositePlayerView.selectionChrome.invalidate();
        return Unit.INSTANCE;
    }

    public static final Thread U2(Runnable runnable) {
        return new Thread(runnable, "depth-preview-release");
    }

    public static /* synthetic */ void X2(DepthCompositePlayerView depthCompositePlayerView, Uri uri, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        depthCompositePlayerView.W2(uri, z);
    }

    public static /* synthetic */ Object e2(DepthCompositePlayerView depthCompositePlayerView, long j, int i, int i2, int i3, ExportDepthSplitLayout exportDepthSplitLayout, PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2, boolean z3, Continuation continuation, int i4, Object obj) {
        if ((i4 & 64) != 0) {
            z = true;
        }
        if ((i4 & 128) != 0) {
            z2 = true;
        }
        if ((i4 & 256) != 0) {
            z3 = false;
        }
        return depthCompositePlayerView.d2(j, i, i2, i3, exportDepthSplitLayout, portraitOverlayFrames, z, z2, z3, continuation);
    }

    public static final Uri h2(DepthOverlaySlot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = it.getView();
        ExoOverlayVideoView exoOverlayVideoView = view instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) view : null;
        if (exoOverlayVideoView != null) {
            return exoOverlayVideoView.getExportVideoUri();
        }
        return null;
    }

    public static final Unit j0(DepthCompositePlayerView depthCompositePlayerView) {
        zl5 zl5Var = depthCompositePlayerView.middleLayerSync;
        if (zl5Var != null) {
            if (zl5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
                zl5Var = null;
            }
            zl5Var.n();
        }
        return Unit.INSTANCE;
    }

    public static final Unit k0(DepthCompositePlayerView depthCompositePlayerView, long j) {
        Long selectedOverlayId = depthCompositePlayerView.getSelectedOverlayId();
        if (selectedOverlayId != null && selectedOverlayId.longValue() == j) {
            depthCompositePlayerView.setSelectedOverlayId(null);
            depthCompositePlayerView.selectionChrome.invalidate();
        }
        return Unit.INSTANCE;
    }

    public static final int l0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.getWidth();
    }

    public static final boolean l2(FrameLayout frameLayout) {
        int childCount = frameLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (frameLayout.getChildAt(i) instanceof ExoOverlayVideoView) {
                return true;
            }
        }
        return false;
    }

    public static final int m0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.getHeight();
    }

    public static final boolean n0(DepthCompositePlayerView depthCompositePlayerView) {
        ml5 ml5Var = depthCompositePlayerView.effectToggleController;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        return ml5Var.getDepthEffectEnabledSync();
    }

    public static final boolean o0(DepthCompositePlayerView depthCompositePlayerView) {
        gm5 gm5Var = depthCompositePlayerView.overlayExportSession;
        if (gm5Var == null) {
            return false;
        }
        if (gm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayExportSession");
            gm5Var = null;
        }
        return gm5Var.getIsExportSessionActive();
    }

    public static final DepthOverlaySlot o2(DepthCompositePlayerView depthCompositePlayerView, float f, float f2, FrameLayout frameLayout) {
        int childCount = frameLayout.getChildCount();
        while (true) {
            childCount--;
            nm5 nm5Var = null;
            if (-1 >= childCount) {
                return null;
            }
            View childAt = frameLayout.getChildAt(childCount);
            nm5 nm5Var2 = depthCompositePlayerView.overlaySlots;
            if (nm5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            } else {
                nm5Var = nm5Var2;
            }
            DepthOverlaySlot depthOverlaySlot = nm5Var.h().get(childAt);
            if (depthOverlaySlot != null) {
                lm5 lm5Var = lm5.a;
                Intrinsics.checkNotNull(childAt);
                if (lm5Var.l(childAt, depthOverlaySlot).contains(f, f2)) {
                    return depthOverlaySlot;
                }
            }
        }
    }

    public static final boolean p0(DepthCompositePlayerView depthCompositePlayerView) {
        DepthPreviewExportBridge depthPreviewExportBridge = depthCompositePlayerView.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.getOverlayCodecExportFeedActive();
    }

    public static final int q0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.getWidth();
    }

    public static /* synthetic */ void q3(DepthCompositePlayerView depthCompositePlayerView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        depthCompositePlayerView.p3(z, z2);
    }

    public static void r(DepthCompositePlayerView depthCompositePlayerView, View view) {
        yl5 yl5Var = depthCompositePlayerView.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.s(view);
    }

    public static final int r0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.getHeight();
    }

    public static final boolean s0(DepthCompositePlayerView depthCompositePlayerView) {
        ml5 ml5Var = depthCompositePlayerView.effectToggleController;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        return ml5Var.getDepthEffectEnabledSync();
    }

    public static final Unit t0(DepthCompositePlayerView depthCompositePlayerView) {
        depthCompositePlayerView.selectionChrome.invalidate();
        return Unit.INSTANCE;
    }

    public static final boolean u0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.glView.i2();
    }

    public static final int v0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.glView.getRingContentWidthPx();
    }

    public static final int w0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.glView.getRingContentHeightPx();
    }

    public static /* synthetic */ void w3(DepthCompositePlayerView depthCompositePlayerView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        depthCompositePlayerView.v3(z);
    }

    public static final float x0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.glView.getRingOffsetLeftPx();
    }

    public static /* synthetic */ Object x1(DepthCompositePlayerView depthCompositePlayerView, long j, long j2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = RangesKt.coerceAtLeast(iho.a.d(), 50L) * 12;
        }
        return depthCompositePlayerView.w1(j, j2, continuation);
    }

    public static final float y0(DepthCompositePlayerView depthCompositePlayerView) {
        return depthCompositePlayerView.glView.getRingOffsetTopPx();
    }

    public static final Unit z0(DepthCompositePlayerView depthCompositePlayerView, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        yl5 yl5Var = depthCompositePlayerView.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.y(it);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object A1(@NotNull Continuation<? super Unit> continuation) {
        if (D2()) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new d(cancellableContinuationImpl));
        synchronized (this.previewSurfaceReadyWaiters) {
            try {
                if (D2()) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                } else {
                    Boxing.boxBoolean(this.previewSurfaceReadyWaiters.add(cancellableContinuationImpl));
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

    public final boolean A2() {
        gm5 gm5Var = this.overlayExportSession;
        if (gm5Var == null) {
            return false;
        }
        if (gm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayExportSession");
            gm5Var = null;
        }
        return gm5Var.getIsExportSessionActive();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        if (r12 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B1(long j, @NotNull Continuation<? super Boolean> continuation) {
        DepthCompositePlayerView$awaitRingPreviewReady$1 depthCompositePlayerView$awaitRingPreviewReady$1;
        long j2;
        boolean z;
        CompletableDeferred<Unit> completableDeferred;
        if (continuation instanceof DepthCompositePlayerView$awaitRingPreviewReady$1) {
            depthCompositePlayerView$awaitRingPreviewReady$1 = (DepthCompositePlayerView$awaitRingPreviewReady$1) continuation;
            int i = depthCompositePlayerView$awaitRingPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$awaitRingPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$awaitRingPreviewReady$1 = new DepthCompositePlayerView$awaitRingPreviewReady$1(this, continuation);
            }
        }
        Object objWithContext = depthCompositePlayerView$awaitRingPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositePlayerView$awaitRingPreviewReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            DepthCompositePlayerView$awaitRingPreviewReady$readyNow$1 depthCompositePlayerView$awaitRingPreviewReady$readyNow$1 = new DepthCompositePlayerView$awaitRingPreviewReady$readyNow$1(this, null);
            depthCompositePlayerView$awaitRingPreviewReady$1.J$0 = j;
            depthCompositePlayerView$awaitRingPreviewReady$1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, depthCompositePlayerView$awaitRingPreviewReady$readyNow$1, depthCompositePlayerView$awaitRingPreviewReady$1);
            if (objWithContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            j = depthCompositePlayerView$awaitRingPreviewReady$1.J$0;
            ResultKt.throwOnFailure(objWithContext);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Boxing.boxBoolean(Intrinsics.areEqual(objWithContext, Boxing.boxBoolean(true)));
            }
            z = depthCompositePlayerView$awaitRingPreviewReady$1.Z$0;
            j2 = depthCompositePlayerView$awaitRingPreviewReady$1.J$0;
            completableDeferred = (CompletableDeferred) depthCompositePlayerView$awaitRingPreviewReady$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            if (!completableDeferred.isCompleted()) {
                return Boxing.boxBoolean(true);
            }
            DepthCompositePlayerView$awaitRingPreviewReady$3 depthCompositePlayerView$awaitRingPreviewReady$3 = new DepthCompositePlayerView$awaitRingPreviewReady$3(completableDeferred, this, null);
            depthCompositePlayerView$awaitRingPreviewReady$1.L$0 = SpillingKt.nullOutSpilledVariable(completableDeferred);
            depthCompositePlayerView$awaitRingPreviewReady$1.J$0 = j2;
            depthCompositePlayerView$awaitRingPreviewReady$1.Z$0 = z;
            depthCompositePlayerView$awaitRingPreviewReady$1.label = 3;
            objWithContext = TimeoutKt.withTimeoutOrNull(j2, depthCompositePlayerView$awaitRingPreviewReady$3, depthCompositePlayerView$awaitRingPreviewReady$1);
        }
        boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
        if (zBooleanValue) {
            return Boxing.boxBoolean(true);
        }
        CompletableDeferred<Unit> completableDeferredB = this.ringPreviewReadyNotifier.b();
        CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
        DepthCompositePlayerView$awaitRingPreviewReady$2 depthCompositePlayerView$awaitRingPreviewReady$2 = new DepthCompositePlayerView$awaitRingPreviewReady$2(this, null);
        depthCompositePlayerView$awaitRingPreviewReady$1.L$0 = completableDeferredB;
        depthCompositePlayerView$awaitRingPreviewReady$1.J$0 = j;
        depthCompositePlayerView$awaitRingPreviewReady$1.Z$0 = zBooleanValue;
        depthCompositePlayerView$awaitRingPreviewReady$1.label = 2;
        if (BuildersKt.withContext(coroutineDispatcher2, depthCompositePlayerView$awaitRingPreviewReady$2, depthCompositePlayerView$awaitRingPreviewReady$1) != coroutine_suspended) {
            j2 = j;
            z = zBooleanValue;
            completableDeferred = completableDeferredB;
            if (!completableDeferred.isCompleted()) {
            }
        }
        return coroutine_suspended;
    }

    public final boolean B2() {
        return this.overlayExoPlayback.getGroupSyncActive();
    }

    @Nullable
    public final Object C1(long j, long j2, int i, @NotNull Continuation<? super Boolean> continuation) {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.j(j, j2, i, continuation);
    }

    public final boolean C2() {
        return this.presentationMutationGate.getActive();
    }

    @Nullable
    public final Object D1(@NotNull Continuation<? super Unit> continuation) {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        Object objP = mn5Var.p(continuation);
        return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
    }

    public final boolean D2() {
        return E2() && this.previewSurface != null && this.glView.e();
    }

    public final void E(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent == getParent()) {
            I2(parent);
            return;
        }
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            parent.addView(this);
        }
        I2(parent);
    }

    @Nullable
    public final Object E1(@NotNull Continuation<? super Unit> continuation) {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        Object objQ = mn5Var.q(continuation);
        return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
    }

    public final boolean E2() {
        return !this.released;
    }

    public final void F1() {
        O2();
        if (this.gpuReleaseStarted.compareAndSet(false, true)) {
            this.gpuReleaseFuture = this.releaseExecutor.submit(new Runnable() { // from class: com.oplus.aiunit.vision.vk5
                @Override // java.lang.Runnable
                public final void run() {
                    DepthCompositePlayerView.G1(this.i);
                }
            });
        }
    }

    public final boolean F2(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.G(depthEffectEnabled, outlineEffectEnabled);
    }

    public final boolean G2() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        return rn5Var.k();
    }

    public final void H1(boolean deferStaticOverlays) {
        if (this.presentationMutationGate.getActive()) {
            throw new IllegalStateException("cannot begin coldStartCompositeHold while presentationMutation active");
        }
        this.coldStartCompositeHoldGate.a();
        this.coldStartHoldPlayAuthorized = false;
        this.glView.setRequireColdStartCompositeBeforePresent(true);
        this.glView.setColdStartDeferStaticOverlays(deferStaticOverlays);
        tho.d("DepthCompositePlayer", "coldStartHold begin deferStaticOverlays=" + deferStaticOverlays);
    }

    public final boolean H2() {
        return this.glView.m2();
    }

    public final boolean I1() {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.k();
    }

    public final void I2(ViewGroup parent) {
        int width = parent.getWidth();
        int height = parent.getHeight();
        if (width > 0 && height > 0 && isAttachedToWindow()) {
            measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
            layout(0, 0, width, height);
        }
        requestLayout();
    }

    public final void J1(boolean wasMainPlaying) {
        gm5 gm5Var = this.overlayExportSession;
        if (gm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayExportSession");
            gm5Var = null;
        }
        gm5Var.a(wasMainPlaying);
    }

    public final void J2(@NotNull Uri sourceUri) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        this.isFusedStage = false;
        this.glView.setFusedStage(false);
        mn5 mn5Var = this.stageSession;
        rn5 rn5Var = null;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.d0(sourceUri);
        rn5 rn5Var2 = this.staticLayerController;
        if (rn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
        } else {
            rn5Var = rn5Var2;
        }
        rn5Var.m();
    }

    public final void K1() {
        this.presentationMutationGate.a(this.mirroredRequireOverlayBeforePresent, this.glView.h2());
        this.betweenOverlaysHost.setVisibility(4);
        this.topOverlaysHost.setVisibility(4);
        tho.d("DepthCompositePlayer", "presentationMutation begin");
    }

    public final void K2() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            invalidate();
        } else {
            a();
            invalidate();
            post(new Runnable() { // from class: com.oplus.aiunit.vision.yk5
                @Override // java.lang.Runnable
                public final void run() {
                    DepthCompositePlayerView.L2(this.i);
                }
            });
        }
    }

    public final void L1() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.r();
    }

    @Nullable
    public final b.FrameBitmaps M1(int outWidth, int outHeight, @NotNull ExportDepthSplitLayout layout, @Nullable PortraitOverlayFrames overlays, boolean staticMainWithGlVideoOverlays, boolean compositeMaskedThumbnail, boolean flatCompositeExport, @Nullable MainContentExportTrack mainContentExportTrack) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.l(outWidth, outHeight, layout, overlays, staticMainWithGlVideoOverlays, compositeMaskedThumbnail, flatCompositeExport, mainContentExportTrack);
    }

    @Nullable
    public final DepthOverlaySlotExportInfo M2(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        DepthOverlaySlot depthOverlaySlot = nm5Var.h().get(view);
        if (depthOverlaySlot == null) {
            return null;
        }
        return new DepthOverlaySlotExportInfo(depthOverlaySlot.getLayerZ(), depthOverlaySlot.getAlpha(), depthOverlaySlot.getOffsetXPx(), depthOverlaySlot.getOffsetYPx(), depthOverlaySlot.getScale(), depthOverlaySlot.getRotationDeg(), depthOverlaySlot.getExportTrack());
    }

    @Nullable
    public final Bitmap N1(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, int outWidth, int outHeight, @NotNull List<OverlayBlit> blits, boolean portraitIncludesDepthBase, boolean backgroundIsFullComposite) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.m(track, base, outWidth, outHeight, blits, portraitIncludesDepthBase, backgroundIsFullComposite);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x018c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(16, r2) == r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f3, code lost:
    
        if (v1(r2) == r3) goto L76;
     */
    /* JADX WARN: Path cross not found for [B:53:0x013c, B:52:0x013a], limit reached: 100 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x018c -> B:64:0x018f). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N2(@NotNull Continuation<? super Unit> continuation) {
        DepthCompositePlayerView$playAndAwaitColdStartComposite$1 depthCompositePlayerView$playAndAwaitColdStartComposite$1;
        int i;
        List list;
        long j;
        int i2;
        boolean z;
        long j2;
        List list2;
        if (continuation instanceof DepthCompositePlayerView$playAndAwaitColdStartComposite$1) {
            depthCompositePlayerView$playAndAwaitColdStartComposite$1 = (DepthCompositePlayerView$playAndAwaitColdStartComposite$1) continuation;
            int i3 = depthCompositePlayerView$playAndAwaitColdStartComposite$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$playAndAwaitColdStartComposite$1.label = i3 - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$playAndAwaitColdStartComposite$1 = new DepthCompositePlayerView$playAndAwaitColdStartComposite$1(this, continuation);
            }
        }
        Object obj = depthCompositePlayerView$playAndAwaitColdStartComposite$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = depthCompositePlayerView$playAndAwaitColdStartComposite$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.coldStartCompositeHoldGate.getActive()) {
                throw new IllegalStateException("coldStartCompositeHold not active");
            }
            nm5 nm5Var = this.overlaySlots;
            if (nm5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
                nm5Var = null;
            }
            Collection<DepthOverlaySlot> collectionValues = nm5Var.g().values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                View view = ((DepthOverlaySlot) it.next()).getView();
                ExoOverlayVideoView exoOverlayVideoView = view instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) view : null;
                if (exoOverlayVideoView != null) {
                    arrayList.add(exoOverlayVideoView);
                }
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = arrayList.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((ExoOverlayVideoView) it2.next()).getPreviewFirstFrameRendered() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            boolean zR1 = this.glView.r1();
            tho.d("DepthCompositePlayer", "coldStartHold playAndAwait exoCount=" + arrayList.size() + " firstReady=" + i + "/" + arrayList.size() + " oesLatched=" + zR1);
            if (!arrayList.isEmpty()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.coldStartHoldPlayAuthorized = true;
                list = arrayList;
                j = jElapsedRealtime;
                i2 = i;
                z = zR1;
                if (JobKt.isActive(depthCompositePlayerView$playAndAwaitColdStartComposite$1.getContext())) {
                }
                j2 = j;
                list2 = list;
                do {
                    if (JobKt.isActive(depthCompositePlayerView$playAndAwaitColdStartComposite$1.getContext())) {
                    }
                    return Unit.INSTANCE;
                } while (DelayKt.delay(16L, depthCompositePlayerView$playAndAwaitColdStartComposite$1) != coroutine_suspended);
                return coroutine_suspended;
            }
            depthCompositePlayerView$playAndAwaitColdStartComposite$1.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$0 = i;
            depthCompositePlayerView$playAndAwaitColdStartComposite$1.Z$0 = zR1;
            depthCompositePlayerView$playAndAwaitColdStartComposite$1.label = 3;
        } else {
            if (i4 == 1) {
                j = depthCompositePlayerView$playAndAwaitColdStartComposite$1.J$0;
                z = depthCompositePlayerView$playAndAwaitColdStartComposite$1.Z$0;
                i2 = depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$0;
                list = (List) depthCompositePlayerView$playAndAwaitColdStartComposite$1.L$0;
                ResultKt.throwOnFailure(obj);
                if (JobKt.isActive(depthCompositePlayerView$playAndAwaitColdStartComposite$1.getContext())) {
                    List list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (!((ExoOverlayVideoView) it3.next()).getPreviewFirstFrameRendered()) {
                                break;
                            }
                        }
                    }
                    int i5 = 1;
                    if (i5 != 0) {
                        tho.d("DepthCompositePlayer", "coldStartHold playAndAwait firstFrame done exoCount=" + list.size() + " elapsedMs=" + (SystemClock.elapsedRealtime() - j));
                    } else {
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.L$0 = list;
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$0 = i2;
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.Z$0 = z;
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.J$0 = j;
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$1 = i5;
                        depthCompositePlayerView$playAndAwaitColdStartComposite$1.label = 1;
                    }
                }
                j2 = j;
                list2 = list;
                do {
                    if (JobKt.isActive(depthCompositePlayerView$playAndAwaitColdStartComposite$1.getContext())) {
                    }
                    return Unit.INSTANCE;
                } while (DelayKt.delay(16L, depthCompositePlayerView$playAndAwaitColdStartComposite$1) != coroutine_suspended);
                return coroutine_suspended;
            }
            if (i4 == 2) {
                j2 = depthCompositePlayerView$playAndAwaitColdStartComposite$1.J$0;
                z = depthCompositePlayerView$playAndAwaitColdStartComposite$1.Z$0;
                i2 = depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$0;
                list2 = (List) depthCompositePlayerView$playAndAwaitColdStartComposite$1.L$0;
                ResultKt.throwOnFailure(obj);
                do {
                    if (JobKt.isActive(depthCompositePlayerView$playAndAwaitColdStartComposite$1.getContext())) {
                        this.glView.T1();
                        if (this.glView.r1()) {
                            tho.d("DepthCompositePlayer", "coldStartHold playAndAwait oesLatched exoCount=" + list2.size() + " elapsedMs=" + (SystemClock.elapsedRealtime() - j2));
                        } else {
                            depthCompositePlayerView$playAndAwaitColdStartComposite$1.L$0 = list2;
                            depthCompositePlayerView$playAndAwaitColdStartComposite$1.I$0 = i2;
                            depthCompositePlayerView$playAndAwaitColdStartComposite$1.Z$0 = z;
                            depthCompositePlayerView$playAndAwaitColdStartComposite$1.J$0 = j2;
                            depthCompositePlayerView$playAndAwaitColdStartComposite$1.label = 2;
                        }
                    }
                    return Unit.INSTANCE;
                } while (DelayKt.delay(16L, depthCompositePlayerView$playAndAwaitColdStartComposite$1) != coroutine_suspended);
                return coroutine_suspended;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        tho.d("DepthCompositePlayer", "coldStartHold playAndAwait noExo middleDrain");
        return Unit.INSTANCE;
    }

    public final void O1() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.e();
    }

    public final void O2() {
        if (this.prepareDone) {
            return;
        }
        this.prepareDone = true;
        if (this.presentationMutationGate.getActive()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                T0();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        T1();
        this.hostSuppressesPlayback = false;
        this.resumeMainWhenHostResumes = false;
        rn5 rn5Var = this.staticLayerController;
        mn5 mn5Var = null;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.d();
        this.overlayExoPlayback.d();
        mn5 mn5Var2 = this.stageSession;
        if (mn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
        } else {
            mn5Var = mn5Var2;
        }
        mn5Var.S();
        R1();
        this.glView.B2();
    }

    public final void P1() {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        depthPreviewExportBridge.n();
    }

    public final void P2(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent) {
        if (requireRingBeforePresent) {
            this.ringPreviewReadyNotifier.a();
        }
        if (requireOverlayBeforePresent) {
            this.overlayPreviewReadyNotifier.a();
        }
        this.glView.setRequireRingBeforePresent(requireRingBeforePresent);
        s1(requireOverlayBeforePresent);
        a3();
    }

    public final void Q1() {
        this.isFusedStage = false;
        this.glView.setFusedStage(false);
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.t();
    }

    public final void Q2(boolean outlineEnabled) {
        if (outlineEnabled) {
            this.outlineEffectEnabledSync = true;
            this.glView.m3(true, true);
        }
        this.isFusedStage = true;
        this.glView.setFusedStage(true);
        q3(this, true, false, 2, null);
    }

    public final void R1() {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        nm5Var.e(new Function0() { // from class: com.oplus.aiunit.vision.wk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.S1(this.i);
            }
        });
    }

    public final void R2(@NotNull List<OverlayBlit> blits) {
        Intrinsics.checkNotNullParameter(blits, "blits");
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        depthPreviewExportBridge.B(blits);
    }

    public final void S0() {
        if (this.coldStartCompositeHoldGate.getActive()) {
            this.coldStartHoldPlayAuthorized = false;
            this.glView.K1();
            this.coldStartCompositeHoldGate.b();
            tho.d("DepthCompositePlayer", "coldStartHold abort");
        }
    }

    public final void S2(@NotNull View overlayRoot) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.s(overlayRoot);
    }

    public final void T0() {
        this.presentationMutationGate.b();
        this.betweenOverlaysHost.setVisibility(0);
        this.topOverlaysHost.setVisibility(0);
        tho.d("DepthCompositePlayer", "presentationMutation abort");
    }

    public final void T1() {
        this.previewSurface = null;
        removeCallbacks(this.middleLayerSyncTask);
    }

    public final void T2(@NotNull View overlayRoot, @NotNull Function0<Unit> rebind) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        Intrinsics.checkNotNullParameter(rebind, "rebind");
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.v(overlayRoot, new DepthCompositePlayerView$registerOverlayVideoSurface$1(this));
    }

    public final Object U0() {
        tho.b("DepthCompositePlayer", "presentationMutation commit aborted");
        Result.Companion companion = Result.INSTANCE;
        return Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("presentationMutation not active")));
    }

    public final void U1() {
        if (!this.coldStartCompositeHoldGate.getActive()) {
            throw new IllegalStateException("coldStartCompositeHold not active");
        }
        this.coldStartHoldPlayAuthorized = false;
        this.glView.n2();
        this.glView.W2();
        this.glView.a();
        this.coldStartCompositeHoldGate.b();
        tho.d("DepthCompositePlayer", "coldStartHold commit");
    }

    public final void V1() {
        this.glView.t2();
        this.glView.W2();
        this.glView.a();
    }

    public final void V2() {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        depthPreviewExportBridge.C();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (v1(r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W1(@NotNull Continuation<? super Result<Unit>> continuation) {
        DepthCompositePlayerView$commitPresentationMutation$1 depthCompositePlayerView$commitPresentationMutation$1;
        if (continuation instanceof DepthCompositePlayerView$commitPresentationMutation$1) {
            depthCompositePlayerView$commitPresentationMutation$1 = (DepthCompositePlayerView$commitPresentationMutation$1) continuation;
            int i = depthCompositePlayerView$commitPresentationMutation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$commitPresentationMutation$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$commitPresentationMutation$1 = new DepthCompositePlayerView$commitPresentationMutation$1(this, continuation);
            }
        }
        Object obj = depthCompositePlayerView$commitPresentationMutation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositePlayerView$commitPresentationMutation$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.presentationMutationGate.getActive()) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("presentationMutation not active")));
                }
                this.presentationMutationGate.e();
                depthCompositePlayerView$commitPresentationMutation$1.label = 1;
                if (v1(depthCompositePlayerView$commitPresentationMutation$1) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.presentationMutationGate.getActive()) {
                    return U0();
                }
                this.presentationMutationGate.b();
                this.betweenOverlaysHost.setVisibility(0);
                this.topOverlaysHost.setVisibility(0);
                n3();
                tho.d("DepthCompositePlayer", "presentationMutation commit ok");
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m4889constructorimpl(Unit.INSTANCE);
            }
            ResultKt.throwOnFailure(obj);
            if (!this.presentationMutationGate.getActive()) {
                return U0();
            }
            i2();
            depthCompositePlayerView$commitPresentationMutation$1.label = 2;
        } catch (Throwable th) {
            this.betweenOverlaysHost.setVisibility(0);
            this.topOverlaysHost.setVisibility(0);
            tho.b("DepthCompositePlayer", "presentationMutation commit failed: " + th.getMessage());
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void W2(Uri fusedUri, boolean forceReload) {
        this.isFusedStage = true;
        this.glView.setFusedStage(true);
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.k0(fusedUri, forceReload);
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.m();
        q3(this, true, false, 2, null);
    }

    public final void X1() {
        List<Continuation> list;
        synchronized (this.previewSurfaceReadyWaiters) {
            list = CollectionsKt.toList(this.previewSurfaceReadyWaiters);
            this.previewSurfaceReadyWaiters.clear();
        }
        for (Continuation continuation : list) {
            if (JobKt.isActive(continuation.getContext())) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public final void Y1(int renderWidth, int renderHeight, int outWidth, int outHeight) {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        depthPreviewExportBridge.r(renderWidth, renderHeight, outWidth, outHeight);
    }

    public final boolean Y2(long overlayId) {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return nm5Var.l(overlayId);
    }

    public final q98.Success Z1() {
        ml5 ml5Var = this.effectToggleController;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        return new q98.Success(ml5Var.getDepthEffectEnabledSync(), this.outlineEffectEnabledSync, this.isFusedStage);
    }

    public final void Z2() {
        this.glView.a();
    }

    @Override // com.oplus.aiunit.vision.jm5
    public void a() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            tho.a("DepthCompositePlayer", "requestMiddleLayerSync deferred presentationMutation");
            return;
        }
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.l();
    }

    public final void a2() {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        depthPreviewExportBridge.u();
    }

    public final void a3() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.P();
    }

    public final void b() {
        o3();
        this.glView.f();
        mn5 mn5Var = null;
        if (!this.hostSuppressesPlayback) {
            this.hostSuppressesPlayback = true;
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var2 = null;
            }
            this.resumeMainWhenHostResumes = mn5Var2.I();
        }
        mn5 mn5Var3 = this.stageSession;
        if (mn5Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
        } else {
            mn5Var = mn5Var3;
        }
        mn5Var.V();
        this.overlayExoPlayback.o(this.betweenOverlaysHost, this.topOverlaysHost);
    }

    public final void b2() {
        gm5 gm5Var = this.overlayExportSession;
        if (gm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayExportSession");
            gm5Var = null;
        }
        gm5Var.b();
    }

    public final void b3() {
        this.glView.Q2();
    }

    public final void c() {
        if (this.hostSuppressesPlayback) {
            this.hostSuppressesPlayback = false;
            this.glView.g();
            mn5 mn5Var = this.stageSession;
            mn5 mn5Var2 = null;
            if (mn5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var = null;
            }
            mn5Var.M();
            if (this.resumeMainWhenHostResumes) {
                mn5 mn5Var3 = this.stageSession;
                if (mn5Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                } else {
                    mn5Var2 = mn5Var3;
                }
                mn5Var2.b0();
            } else {
                mn5 mn5Var4 = this.stageSession;
                if (mn5Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                } else {
                    mn5Var2 = mn5Var4;
                }
                mn5Var2.O();
            }
            this.overlayExoPlayback.q(this.betweenOverlaysHost, this.topOverlaysHost);
            this.overlayExoPlayback.t();
            this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
            c3();
        }
    }

    public final void c2() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.x();
    }

    public final void c3() {
        o3();
        if (k3()) {
            postOnAnimation(this.middleLayerSyncTask);
        }
    }

    public final void d() {
        mn5 mn5Var = this.stageSession;
        mn5 mn5Var2 = null;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.M();
        if (this.hostSuppressesPlayback) {
            mn5 mn5Var3 = this.stageSession;
            if (mn5Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            } else {
                mn5Var2 = mn5Var3;
            }
            mn5Var2.O();
            this.glView.f();
        } else {
            this.glView.g();
        }
        a();
        c3();
    }

    @Nullable
    public final Object d2(long j, int i, int i2, int i3, @NotNull ExportDepthSplitLayout exportDepthSplitLayout, @Nullable PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2, boolean z3, @NotNull Continuation<? super b.FrameBitmaps> continuation) {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.v(j, i, i2, i3, exportDepthSplitLayout, portraitOverlayFrames, z, z2, z3, continuation);
    }

    public final boolean d3() {
        DepthCompositePlayerView depthCompositePlayerView;
        ml5 ml5Var = this.effectToggleController;
        rn5 rn5Var = null;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        if (ml5Var.getDepthEffectEnabledSync() || this.outlineEffectEnabledSync || !this.isFusedStage) {
            return false;
        }
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        if (mn5Var.getOriginalVideoUri() == null) {
            return false;
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(getCurrentPositionMs(), 0L);
        boolean zIsPlaying = isPlaying();
        this.isFusedStage = false;
        mn5 mn5Var2 = this.stageSession;
        if (mn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var2 = null;
        }
        mn5Var2.o();
        rn5 rn5Var2 = this.staticLayerController;
        if (rn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
        } else {
            rn5Var = rn5Var2;
        }
        rn5Var.m();
        this.glView.setFusedStage(false);
        if (jCoerceAtLeast > 0) {
            depthCompositePlayerView = this;
            zho.h(depthCompositePlayerView, jCoerceAtLeast, null, 2, null);
        } else {
            depthCompositePlayerView = this;
        }
        if (!zIsPlaying) {
            return true;
        }
        depthCompositePlayerView.play();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.overlayInteractionEnabled || !this.overlayInteractionController.c(ev)) {
            return super.dispatchTouchEvent(ev);
        }
        invalidate();
        return true;
    }

    @Override // com.oplus.aiunit.vision.jm5
    public void e() {
        invalidate();
    }

    public final void e3(@Nullable Bitmap bitmap, float alpha) {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.q(bitmap, alpha);
    }

    @Override // com.oplus.aiunit.vision.jm5
    public boolean f(long overlayId) {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return nm5Var.b(overlayId);
    }

    @Nullable
    public final View f2(long overlayId) {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        DepthOverlaySlot depthOverlaySlot = nm5Var.g().get(Long.valueOf(overlayId));
        if (depthOverlaySlot != null) {
            return depthOverlaySlot.getView();
        }
        return null;
    }

    public final void f3(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.s(foregroundMask, backgroundMask, ringPreviewParams, maskOutsideVideoAlpha);
    }

    @Override // com.oplus.aiunit.vision.zho
    public void g() {
        super.g();
    }

    @Nullable
    public final Uri g2() {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return (Uri) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(nm5Var.g().values()), new Function1() { // from class: com.oplus.aiunit.vision.al5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.h2((DepthOverlaySlot) obj);
            }
        }));
    }

    public final void g3(@Nullable Bitmap background, @Nullable Bitmap foreground, float backgroundAlpha, float foregroundAlpha) {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        rn5Var.v(background, foreground, backgroundAlpha, foregroundAlpha);
    }

    @NotNull
    /* renamed from: getBetweenOverlaysHostForExport$lib_video_release, reason: from getter */
    public final FrameLayout getBetweenOverlaysHost() {
        return this.betweenOverlaysHost;
    }

    @Override // com.oplus.aiunit.vision.zho
    public long getCurrentPositionMs() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.A();
    }

    @NotNull
    public final String getCutoutColor() {
        return this.glView.getCutoutColor();
    }

    @Nullable
    public final DepthBackgroundExportSource getDepthBackgroundExportSource() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        return rn5Var.g();
    }

    @NotNull
    public final DepthCompositionMode getDepthCompositionMode() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        return rn5Var.h();
    }

    @Nullable
    public final Uri getDepthOriginalVideoUri() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.getOriginalVideoUri();
    }

    @Nullable
    public final Uri getDepthPortraitVideoUri() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.getPortraitVideoUri();
    }

    @Nullable
    public final DepthSlotMasks getDepthSlotMasksForExport() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        return rn5Var.i();
    }

    @Nullable
    public final DepthStaticLayerExportSource getDepthStaticLayerExportSource() {
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        return rn5Var.j();
    }

    public long getDurationMs() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.B();
    }

    @Nullable
    public final Uri getFusedStageUri() {
        mn5 mn5Var = null;
        if (!this.isFusedStage) {
            return null;
        }
        mn5 mn5Var2 = this.stageSession;
        if (mn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
        } else {
            mn5Var = mn5Var2;
        }
        return mn5Var.getPortraitVideoUri();
    }

    @NotNull
    public final SingleVideoDepthCompositeView getGlView() {
        return this.glView;
    }

    @Override // com.oplus.aiunit.vision.jm5
    @NotNull
    public Context getHostContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.oplus.aiunit.vision.jm5
    @Nullable
    public ViewParent getHostParent() {
        return getParent();
    }

    @NotNull
    public final Pair<Float, Float> getMaskEdge() {
        return this.glView.getMaskEdge();
    }

    @NotNull
    public final String getMaskOutsideColor() {
        return this.glView.getMaskOutsideColor();
    }

    @NotNull
    public final FrameLayout getMiddleLayerContainer() {
        return this.betweenOverlaysHost;
    }

    @NotNull
    /* renamed from: getOutlineParams, reason: from getter */
    public final OutlineMaskParams getOutlineParamsSync() {
        return this.outlineParamsSync;
    }

    @Override // com.oplus.aiunit.vision.jm5
    @Nullable
    public DepthOverlayEditSnapshot getPendingGestureEditSnapshot() {
        return this.pendingGestureEditSnapshot;
    }

    @NotNull
    /* renamed from: getPresentationShape, reason: from getter */
    public final PlayerPresentationShapeSpec getPresentationShapeSpec() {
        return this.presentationShapeSpec;
    }

    @Nullable
    public Long getSelectedOverlayId() {
        return this.selectedOverlayId;
    }

    @NotNull
    /* renamed from: getTopOverlaysHostForExport$lib_video_release, reason: from getter */
    public final FrameLayout getTopOverlaysHost() {
        return this.topOverlaysHost;
    }

    public final void h3(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.m(RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        R1();
        p1(view, layerZ, 1.0f, includeInExport, exportTrack);
    }

    public final void i2() {
        yl5 yl5Var = this.glOverlayPublisher;
        mn5 mn5Var = null;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.u();
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.l();
        if (!this.hostSuppressesPlayback) {
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            } else {
                mn5Var = mn5Var2;
            }
            mn5Var.b0();
            this.glView.g();
        }
        this.glView.a();
    }

    public final void i3() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        setLayoutParams(layoutParams2);
        requestLayout();
    }

    public final boolean isPlaying() {
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        return mn5Var.I();
    }

    public final void j(int widthPx, int heightPx) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(widthPx, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(heightPx, 1);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iCoerceAtLeast, iCoerceAtLeast2);
        }
        layoutParams2.width = iCoerceAtLeast;
        layoutParams2.height = iCoerceAtLeast2;
        setLayoutParams(layoutParams2);
        requestLayout();
    }

    public final void j2(@NotNull View overlayRoot) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.y(overlayRoot);
    }

    public final void j3(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
        this.externalSurfaceReadyListener = onReady;
        this.externalSurfaceDestroyedListener = onDestroyed;
    }

    @Override // com.oplus.aiunit.vision.jm5
    @NotNull
    public DepthOverlayEditSnapshot k() {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return nm5Var.c();
    }

    public final boolean k2() {
        return l2(this.betweenOverlaysHost) || l2(this.topOverlaysHost);
    }

    public final boolean k3() {
        if (!this.autoSyncMiddleLayer || !isAttachedToWindow() || this.hostSuppressesPlayback) {
            return false;
        }
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        if (mn5Var.I()) {
            return true;
        }
        return k2();
    }

    @Override // com.oplus.aiunit.vision.jm5
    @Nullable
    public DepthOverlaySlot l(float x, float y) {
        if (this.glView.i2()) {
            x -= this.glView.getRingOffsetLeftPx();
        }
        if (this.glView.i2()) {
            y -= this.glView.getRingOffsetTopPx();
        }
        DepthOverlaySlot depthOverlaySlotO2 = o2(this, x, y, this.topOverlaysHost);
        return depthOverlaySlotO2 != null ? depthOverlaySlotO2 : o2(this, x, y, this.betweenOverlaysHost);
    }

    public final boolean l3() {
        if (!this.isFusedStage) {
            return false;
        }
        rn5 rn5Var = this.staticLayerController;
        ml5 ml5Var = null;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        if (rn5Var.l()) {
            return false;
        }
        ml5 ml5Var2 = this.effectToggleController;
        if (ml5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
        } else {
            ml5Var = ml5Var2;
        }
        return ml5Var.getDepthEffectEnabledSync();
    }

    @NotNull
    public final TextureWindowState m() {
        TextureWindowState textureWindowStateI1 = this.glView.I1();
        return new TextureWindowState(textureWindowStateI1.getVisibleWidth(), textureWindowStateI1.getVisibleHeight(), textureWindowStateI1.getPanX(), textureWindowStateI1.getPanY());
    }

    public final boolean m2() {
        return this.glView.e2();
    }

    public final void m3() {
        if (!this.coldStartCompositeHoldGate.getActive()) {
            throw new IllegalStateException("coldStartCompositeHold not active");
        }
        if (this.presentationMutationGate.getActive()) {
            throw new IllegalStateException("cannot startColdStartExoWarmup while presentationMutation active");
        }
        if (this.hostSuppressesPlayback) {
            tho.e("DepthCompositePlayer", "coldStartHold exoWarmup skipped hostSuppressesPlayback");
            return;
        }
        this.coldStartHoldPlayAuthorized = true;
        tho.d("DepthCompositePlayer", "coldStartHold exoWarmup");
        yl5 yl5Var = this.glOverlayPublisher;
        mn5 mn5Var = null;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.u();
        mn5 mn5Var2 = this.stageSession;
        if (mn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
        } else {
            mn5Var = mn5Var2;
        }
        mn5Var.b0();
        this.glView.g();
        this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
        this.glView.a();
    }

    public final void n(float dxNormalized, float dyNormalized) {
        this.glView.z2(dxNormalized, dyNormalized);
    }

    public final boolean n2() {
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        Collection<DepthOverlaySlot> collectionValues = nm5Var.g().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((DepthOverlaySlot) it.next()).getView() instanceof ExoOverlayVideoView) {
                return true;
            }
        }
        return false;
    }

    public final void n3() {
        if (this.hostSuppressesPlayback) {
            return;
        }
        if (this.coldStartCompositeHoldGate.getActive()) {
            this.coldStartHoldPlayAuthorized = true;
            tho.d("DepthCompositePlayer", "coldStartHold exoWarmup afterMutationCommit");
        }
        this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
        this.glView.a();
    }

    public final void o(float scaleFactor) {
        this.glView.Y2(scaleFactor);
    }

    public final void o3() {
        removeCallbacks(this.middleLayerSyncTask);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w > 0 && h > 0) {
            zl5 zl5Var = this.middleLayerSync;
            if (zl5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
                zl5Var = null;
            }
            zl5Var.o();
        }
        a();
    }

    @Override // com.oplus.aiunit.vision.jm5
    public void p(@NotNull DepthOverlayEditSnapshot before) {
        Intrinsics.checkNotNullParameter(before, "before");
        em5 em5Var = this.overlayEditHistory;
        if (em5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayEditHistory");
            em5Var = null;
        }
        em5Var.b(before);
    }

    public final long p1(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return nm5Var.a(view, layerZ, alpha, includeInExport, exportTrack);
    }

    public final boolean p2(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        return nm5Var.i(view);
    }

    public final void p3(boolean blocking, boolean skipLayoutApply) {
        this.glView.e3(l3(), blocking);
        this.glView.m3(this.outlineEffectEnabledSync, blocking);
        this.glView.setOutlineParams(this.outlineParamsSync);
        DepthPreviewStage.Companion companion = DepthPreviewStage.INSTANCE;
        rn5 rn5Var = this.staticLayerController;
        ml5 ml5Var = null;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        if (companion.a(rn5Var.h()) == DepthPreviewStage.VIDEO_SPLIT && !skipLayoutApply) {
            mn5 mn5Var = this.stageSession;
            if (mn5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var = null;
            }
            mn5.VideoFrameLayout cVarF0 = mn5Var.f0(this.isFusedStage);
            if (cVarF0 == null) {
                return;
            }
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var2 = null;
            }
            boolean zE0 = mn5Var2.e0();
            SingleVideoDepthCompositeView singleVideoDepthCompositeView = this.glView;
            ml5 ml5Var2 = this.effectToggleController;
            if (ml5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            } else {
                ml5Var = ml5Var2;
            }
            singleVideoDepthCompositeView.h1(ml5Var.getDepthEffectEnabledSync(), zE0, cVarF0.getWidth(), cVarF0.getHeight(), cVarF0.getRotationDegrees(), false, blocking);
        }
    }

    @Override // com.oplus.aiunit.vision.zho
    public void pause() {
        o3();
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.O();
        this.overlayExoPlayback.m(this.betweenOverlaysHost, this.topOverlaysHost);
        this.glView.f();
    }

    @Override // com.oplus.aiunit.vision.zho
    public void play() {
        if (this.hostSuppressesPlayback) {
            return;
        }
        if (this.coldStartCompositeHoldGate.getActive() && !this.coldStartHoldPlayAuthorized) {
            tho.a("DepthCompositePlayer", "play deferred coldStartHold");
            return;
        }
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.b0();
        this.glView.g();
        this.overlayExoPlayback.t();
        this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
        c3();
    }

    @Override // com.oplus.aiunit.vision.zho
    public void q(long positionMs, @NotNull SeekMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.c0(positionMs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02d1 A[PHI: r16
  0x02d1: PHI (r16v9 boolean) = (r16v2 boolean), (r16v2 boolean), (r16v13 boolean) binds: [B:194:0x02ce, B:162:0x026f, B:147:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [int] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.heytap.health.video.depth.DepthCompositePlayerView, com.oplus.aiunit.vision.zho] */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q1(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation) {
        DepthCompositePlayerView$applyFusedStage$1 depthCompositePlayerView$applyFusedStage$1;
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zO;
        int i;
        boolean z6;
        boolean z7;
        Object obj;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i2;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        ?? r10;
        ?? r8;
        Long resumePositionMs;
        boolean z19;
        int i3;
        boolean z20;
        int i4;
        ?? r12;
        boolean z21;
        ?? r11;
        int i5;
        if (continuation instanceof DepthCompositePlayerView$applyFusedStage$1) {
            depthCompositePlayerView$applyFusedStage$1 = (DepthCompositePlayerView$applyFusedStage$1) continuation;
            int i6 = depthCompositePlayerView$applyFusedStage$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$applyFusedStage$1.label = i6 - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$applyFusedStage$1 = new DepthCompositePlayerView$applyFusedStage$1(this, continuation);
            }
        }
        DepthCompositePlayerView$applyFusedStage$1 depthCompositePlayerView$applyFusedStage$12 = depthCompositePlayerView$applyFusedStage$1;
        Object obj2 = depthCompositePlayerView$applyFusedStage$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = depthCompositePlayerView$applyFusedStage$12.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                DepthCompositePlayerView$applyFusedStage$2 depthCompositePlayerView$applyFusedStage$2 = new DepthCompositePlayerView$applyFusedStage$2(this, fusedStageApplySpec, null);
                depthCompositePlayerView$applyFusedStage$12.L$0 = SpillingKt.nullOutSpilledVariable(fusedStageApplySpec);
                depthCompositePlayerView$applyFusedStage$12.label = 1;
                Object objWithContext = BuildersKt.withContext(immediate, depthCompositePlayerView$applyFusedStage$2, depthCompositePlayerView$applyFusedStage$12);
                return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
            }
            if (this.presentationMutationGate.getActive()) {
                tho.b("DepthCompositePlayer", "applyFusedStage rejected: presentationMutation active");
                return q98.a.C0553a.a;
            }
            ml5 ml5Var = this.effectToggleController;
            if (ml5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
                ml5Var = null;
            }
            if (ml5Var.getDepthEffectToggleInProgress()) {
                return q98.a.b.a;
            }
            Uri originalUri = fusedStageApplySpec.getOriginalUri();
            if (originalUri != null) {
                mn5 mn5Var = this.stageSession;
                if (mn5Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                    mn5Var = null;
                }
                mn5Var.R(originalUri);
            }
            ml5 ml5Var2 = this.effectToggleController;
            if (ml5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
                ml5Var2 = null;
            }
            boolean zJ = ml5Var2.getDepthEffectEnabledSync();
            boolean z22 = this.outlineEffectEnabledSync;
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var2 = null;
            }
            Uri uriE = mn5Var2.getPortraitVideoUri();
            Boolean depthEffectEnabled = fusedStageApplySpec.getDepthEffectEnabled();
            boolean zBooleanValue = depthEffectEnabled != null ? depthEffectEnabled.booleanValue() : zJ;
            Boolean outlineEffectEnabled = fusedStageApplySpec.getOutlineEffectEnabled();
            boolean zBooleanValue2 = outlineEffectEnabled != null ? outlineEffectEnabled.booleanValue() : z22;
            boolean z23 = false;
            if (fusedStageApplySpec.getFusedUri() == null || Intrinsics.areEqual(fusedStageApplySpec.getFusedUri(), uriE)) {
                z = false;
            } else {
                z = false;
                z23 = true;
            }
            if (fusedStageApplySpec.getFusedUri() == null || !(fusedStageApplySpec.getForceReload() || Intrinsics.areEqual(fusedStageApplySpec.getFusedUri(), uriE))) {
                str = "effectToggleController";
                z2 = z;
            } else {
                str = "effectToggleController";
                z2 = true;
            }
            if (z2(fusedStageApplySpec) && !z2) {
                OutlineMaskParams outlineParams = fusedStageApplySpec.getOutlineParams();
                if (outlineParams != null && !Intrinsics.areEqual(outlineParams, this.outlineParamsSync)) {
                    r1(outlineParams);
                    return Z1();
                }
                return Z1();
            }
            if (zBooleanValue || zBooleanValue2) {
                z3 = z;
                z4 = true;
            } else {
                z4 = z;
                z3 = z4;
            }
            boolean zX2 = x2(fusedStageApplySpec, zJ, z22, z23, z4);
            boolean z24 = z4;
            if (zX2 && !z2) {
                mn5 mn5Var3 = this.stageSession;
                if (mn5Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                    mn5Var3 = null;
                }
                if (mn5Var3.J()) {
                    return Z1();
                }
            }
            if (zBooleanValue2 && fusedStageApplySpec.getFusedUri() == null && uriE == null && !this.isFusedStage) {
                return q98.a.c.a;
            }
            OutlineMaskParams outlineParams2 = fusedStageApplySpec.getOutlineParams();
            if (outlineParams2 != null) {
                this.outlineParamsSync = outlineParams2;
            }
            DepthPreviewStage.Companion companion = DepthPreviewStage.INSTANCE;
            rn5 rn5Var = this.staticLayerController;
            if (rn5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                rn5Var = null;
            }
            DepthPreviewStage depthPreviewStageA = companion.a(rn5Var.h());
            DepthPreviewStage depthPreviewStage = DepthPreviewStage.VIDEO_SPLIT;
            if (depthPreviewStageA != depthPreviewStage) {
                ml5 ml5Var3 = this.effectToggleController;
                if (ml5Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                    ml5Var3 = null;
                }
                ml5Var3.p(zBooleanValue);
                this.outlineEffectEnabledSync = zBooleanValue2;
                this.glView.setDepthEffectEnabled(zBooleanValue);
                this.glView.m3(zBooleanValue2, z3);
                this.glView.setOutlineParams(this.outlineParamsSync);
                this.glView.a();
                a();
                return Z1();
            }
            mn5 mn5Var4 = this.stageSession;
            if (mn5Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var4 = null;
            }
            Uri uriL = mn5Var4.l();
            mn5 mn5Var5 = this.stageSession;
            if (mn5Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                mn5Var5 = null;
            }
            boolean zE0 = mn5Var5.e0();
            int i8 = zBooleanValue != zJ ? 1 : 0;
            int i9 = zBooleanValue2 != z22 ? 1 : 0;
            boolean z25 = this.isFusedStage;
            ml5 ml5Var4 = this.effectToggleController;
            if (ml5Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                ml5Var4 = null;
            }
            ml5Var4.p(zBooleanValue);
            this.outlineEffectEnabledSync = zBooleanValue2;
            if (z24 || fusedStageApplySpec.getFusedUri() != null) {
                Q2(zBooleanValue2);
            } else {
                this.isFusedStage = false;
            }
            if (fusedStageApplySpec.getFusedUri() == null) {
                z5 = z22;
                rn5 rn5Var2 = null;
                if (z24) {
                    if (i8 != 0 || i9 != 0) {
                        mn5 mn5Var6 = this.stageSession;
                        if (mn5Var6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                            mn5Var6 = null;
                        }
                        zO = mn5Var6.o();
                        if (!zO) {
                            rn5 rn5Var3 = this.staticLayerController;
                            if (rn5Var3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                                rn5Var3 = null;
                            }
                            if (companion.a(rn5Var3.h()) == depthPreviewStage) {
                                this.glView.setDepthEffectEnabled(zBooleanValue);
                            }
                        }
                    }
                    i = 0;
                } else {
                    mn5 mn5Var7 = this.stageSession;
                    if (mn5Var7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                        mn5Var7 = null;
                    }
                    Uri uriD = mn5Var7.getOriginalVideoUri();
                    if (uriD != null) {
                        StagePrewarmTarget stagePrewarmTarget = new StagePrewarmTarget(uriD, false, false);
                        if (z25) {
                            mn5 mn5Var8 = this.stageSession;
                            if (mn5Var8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                                mn5Var8 = null;
                            }
                            if (mn5Var8.j0(stagePrewarmTarget)) {
                                rn5 rn5Var4 = this.staticLayerController;
                                if (rn5Var4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                                } else {
                                    rn5Var2 = rn5Var4;
                                }
                                rn5Var2.m();
                                zO = false;
                                i = 1;
                            }
                        }
                        if (z25) {
                            mn5 mn5Var9 = this.stageSession;
                            if (mn5Var9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                                mn5Var9 = null;
                            }
                            zO = mn5Var9.o();
                            rn5 rn5Var5 = this.staticLayerController;
                            if (rn5Var5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                            } else {
                                rn5Var2 = rn5Var5;
                            }
                            rn5Var2.m();
                        } else {
                            mn5 mn5Var10 = this.stageSession;
                            if (mn5Var10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                                mn5Var10 = null;
                            }
                            zO = mn5Var10.o();
                            rn5 rn5Var6 = this.staticLayerController;
                            if (rn5Var6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
                            } else {
                                rn5Var2 = rn5Var6;
                            }
                            rn5Var2.m();
                        }
                    } else {
                        zO = false;
                    }
                    i = 0;
                }
            } else if (z2) {
                W2(fusedStageApplySpec.getFusedUri(), true);
                z5 = z22;
                zO = false;
                i = 0;
            } else {
                StagePrewarmTarget stagePrewarmTarget2 = new StagePrewarmTarget(fusedStageApplySpec.getFusedUri(), zBooleanValue, zBooleanValue2);
                mn5 mn5Var11 = this.stageSession;
                if (mn5Var11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageSession");
                    mn5Var11 = null;
                }
                boolean zJ0 = mn5Var11.j0(stagePrewarmTarget2);
                if (zJ0) {
                    i5 = zJ0 ? 1 : 0;
                    z5 = z22;
                } else {
                    Uri fusedUri = fusedStageApplySpec.getFusedUri();
                    i5 = zJ0 ? 1 : 0;
                    z5 = z22;
                    X2(this, fusedUri, false, 2, null);
                }
                i = i5;
                zO = false;
            }
            if (z24) {
                z6 = true;
                this.isFusedStage = true;
                this.glView.setFusedStage(true);
            } else {
                this.isFusedStage = false;
                this.glView.setFusedStage(false);
                z6 = true;
            }
            if (i == 0) {
                boolean z26 = z6;
                obj = coroutine_suspended;
                boolean z27 = zBooleanValue2;
                z9 = z5;
                z10 = false;
                boolean z28 = z24;
                i2 = i;
                z13 = zO;
                z15 = zE0;
                boolean z29 = z23;
                boolean z30 = zBooleanValue;
                z17 = zJ;
                boolean zW2 = w2(uriL, z15, fusedStageApplySpec, z30, z27, z29, z2, z25);
                z7 = z2;
                z12 = z25;
                z8 = z27;
                boolean z31 = z29;
                z16 = z30;
                z14 = z31;
                z11 = z28;
                if (zW2) {
                    z18 = z26;
                    r8 = z31;
                    r10 = z28;
                }
                p3(z18, z13);
                v3(z13);
                a();
                resumePositionMs = fusedStageApplySpec.getResumePositionMs();
                if (resumePositionMs == null) {
                    long jLongValue = resumePositionMs.longValue();
                    if (jLongValue > 0) {
                        z20 = z13;
                        z19 = z12;
                        r12 = z7;
                        int i10 = i9;
                        z21 = z15;
                        i3 = i8;
                        i4 = i10;
                        r11 = z18;
                        zho.h(this, jLongValue, null, 2, null);
                    } else {
                        z19 = z12;
                        i3 = i8;
                        z20 = z13;
                        i4 = i9;
                        r12 = z7;
                        z21 = z15;
                        r11 = z18;
                    }
                    if (r11 != 0) {
                        depthCompositePlayerView$applyFusedStage$12.L$0 = SpillingKt.nullOutSpilledVariable(fusedStageApplySpec);
                        depthCompositePlayerView$applyFusedStage$12.L$1 = SpillingKt.nullOutSpilledVariable(uriE);
                        depthCompositePlayerView$applyFusedStage$12.L$2 = SpillingKt.nullOutSpilledVariable(uriL);
                        depthCompositePlayerView$applyFusedStage$12.Z$0 = z17;
                        depthCompositePlayerView$applyFusedStage$12.Z$1 = z9;
                        depthCompositePlayerView$applyFusedStage$12.Z$2 = z16;
                        depthCompositePlayerView$applyFusedStage$12.Z$3 = z8;
                        depthCompositePlayerView$applyFusedStage$12.I$0 = r8;
                        depthCompositePlayerView$applyFusedStage$12.I$1 = r12;
                        depthCompositePlayerView$applyFusedStage$12.I$2 = r10;
                        depthCompositePlayerView$applyFusedStage$12.Z$4 = z21;
                        depthCompositePlayerView$applyFusedStage$12.I$3 = i3;
                        depthCompositePlayerView$applyFusedStage$12.I$4 = i4;
                        depthCompositePlayerView$applyFusedStage$12.Z$5 = z19;
                        depthCompositePlayerView$applyFusedStage$12.I$5 = z20 ? 1 : 0;
                        depthCompositePlayerView$applyFusedStage$12.I$6 = i2;
                        depthCompositePlayerView$applyFusedStage$12.I$7 = r11;
                        depthCompositePlayerView$applyFusedStage$12.label = 2;
                        Object obj3 = obj;
                        if (D1(depthCompositePlayerView$applyFusedStage$12) == obj3) {
                            return obj3;
                        }
                    }
                }
            } else {
                z7 = z2;
                obj = coroutine_suspended;
                z8 = zBooleanValue2;
                z9 = z5;
                z10 = false;
                z11 = z24;
                z12 = z25;
                i2 = i;
                z13 = zO;
                z14 = z23;
                z15 = zE0;
                z16 = zBooleanValue;
                z17 = zJ;
            }
            z18 = z10;
            r8 = z14;
            r10 = z11;
            p3(z18, z13);
            v3(z13);
            a();
            resumePositionMs = fusedStageApplySpec.getResumePositionMs();
            if (resumePositionMs == null) {
            }
        } else {
            if (i7 == 1) {
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Z1();
    }

    public final boolean q2() {
        return this.coldStartCompositeHoldGate.getActive();
    }

    public final void r1(OutlineMaskParams params) {
        this.outlineParamsSync = params;
        this.glView.setOutlineParams(params);
        nm5 nm5Var = this.overlaySlots;
        yl5 yl5Var = null;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        Iterator<T> it = nm5Var.g().values().iterator();
        while (it.hasNext()) {
            View view = ((DepthOverlaySlot) it.next()).getView();
            MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = view instanceof MaskedSlotOverlayVideoView ? (MaskedSlotOverlayVideoView) view : null;
            if (maskedSlotOverlayVideoView != null) {
                maskedSlotOverlayVideoView.setOutlineParams(params);
            }
        }
        yl5 yl5Var2 = this.glOverlayPublisher;
        if (yl5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
        } else {
            yl5Var = yl5Var2;
        }
        yl5Var.A();
        this.glView.a();
    }

    /* renamed from: r2, reason: from getter */
    public final boolean getColdStartHoldPlayAuthorized() {
        return this.coldStartHoldPlayAuthorized;
    }

    public final void r3() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            tho.a("DepthCompositePlayer", "syncGlVideoOverlayLayout deferred presentationMutation");
            return;
        }
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.n();
    }

    @Override // com.oplus.aiunit.vision.zho
    public void release() {
        Future<?> future;
        if (this.released && (future = this.gpuReleaseFuture) != null && future.isDone()) {
            return;
        }
        O2();
        F1();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Future<?> future2 = this.gpuReleaseFuture;
            Result.m4889constructorimpl(future2 != null ? future2.get(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        this.released = true;
    }

    public final void s1(boolean required) {
        this.mirroredRequireOverlayBeforePresent = required;
        this.glView.setRequireOverlayBeforePresent(required);
    }

    public final boolean s2() {
        return this.glView.g2();
    }

    public final void s3() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            tho.a("DepthCompositePlayer", "syncGlVideoOverlaysAndPlay deferred presentationMutation");
            return;
        }
        if (this.coldStartCompositeHoldGate.getActive() && !this.coldStartHoldPlayAuthorized) {
            tho.a("DepthCompositePlayer", "syncGlVideoOverlaysAndPlay deferred coldStartHold");
            return;
        }
        yl5 yl5Var = this.glOverlayPublisher;
        mn5 mn5Var = null;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.u();
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.l();
        if (!this.hostSuppressesPlayback) {
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            } else {
                mn5Var = mn5Var2;
            }
            mn5Var.b0();
            this.glView.g();
        }
        this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
        if (this.glView.h2() && !this.coldStartCompositeHoldGate.getActive()) {
            this.glView.W2();
        }
        this.glView.a();
    }

    public final void setAutoSyncMiddleLayer(boolean enabled) {
        this.autoSyncMiddleLayer = enabled;
        if (enabled) {
            c3();
        } else {
            o3();
        }
    }

    public final void setCutoutColor(@NotNull String colorHex) {
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        this.glView.setCutoutColor(colorHex);
    }

    public final void setCutoutEnabled(boolean enabled) {
        this.glView.setCutoutEnabled(enabled);
    }

    public void setHostPresentation(@Nullable nh9 target) {
    }

    public final void setMaskOutsideColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.glView.setMaskOutsideColor(color);
    }

    public final void setMaskOutsidePreviewEnabled(boolean enabled) {
        this.glView.setMaskOutsidePreviewEnabled(enabled);
    }

    public final void setMiddleLayerAlpha(float alpha) {
        zl5 zl5Var = this.middleLayerSync;
        if (zl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var = null;
        }
        zl5Var.m(RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        a();
    }

    public final void setOnOverlayEditHistoryChangedListener(@Nullable Function0<Unit> listener) {
        this.onOverlayEditHistoryChanged = listener;
    }

    public final void setOverlayInteractionEnabled(boolean enabled) {
        this.overlayInteractionEnabled = enabled;
        if (enabled) {
            return;
        }
        setSelectedOverlayId(null);
        invalidate();
    }

    @Override // com.oplus.aiunit.vision.jm5
    public void setPendingGestureEditSnapshot(@Nullable DepthOverlayEditSnapshot depthOverlayEditSnapshot) {
        this.pendingGestureEditSnapshot = depthOverlayEditSnapshot;
    }

    public final void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.presentationShapeSpec = spec;
        this.glView.setPresentationShape(spec);
    }

    public final void setPreviewWindowPolicy(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.glView.setPreviewWindowPolicy(policy);
    }

    @Override // com.oplus.aiunit.vision.jm5
    public void setSelectedOverlayId(@Nullable Long l) {
        this.selectedOverlayId = l;
    }

    public final void setUserMaskEffectEnabled(boolean enabled) {
        this.glView.setUserMaskEffectEnabled(enabled);
    }

    public void setVideoSurface(@Nullable Surface surface) {
    }

    public final void setVideoUri(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.d0(uri);
    }

    public final void t1(@NotNull TextureWindowState target, boolean resetFirst) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.glView.n1(target, resetFirst);
    }

    public final boolean t2() {
        ml5 ml5Var = this.effectToggleController;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        return ml5Var.k();
    }

    public final void t3() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            tho.a("DepthCompositePlayer", "syncGlVideoOverlaysOnly deferred presentationMutation");
            return;
        }
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u1(long j, @NotNull Continuation<? super Boolean> continuation) {
        DepthCompositePlayerView$awaitExportReadiness$1 depthCompositePlayerView$awaitExportReadiness$1;
        if (continuation instanceof DepthCompositePlayerView$awaitExportReadiness$1) {
            depthCompositePlayerView$awaitExportReadiness$1 = (DepthCompositePlayerView$awaitExportReadiness$1) continuation;
            int i = depthCompositePlayerView$awaitExportReadiness$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$awaitExportReadiness$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$awaitExportReadiness$1 = new DepthCompositePlayerView$awaitExportReadiness$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = depthCompositePlayerView$awaitExportReadiness$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositePlayerView$awaitExportReadiness$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            DepthCompositePlayerView$awaitExportReadiness$2 depthCompositePlayerView$awaitExportReadiness$2 = new DepthCompositePlayerView$awaitExportReadiness$2(this, null);
            depthCompositePlayerView$awaitExportReadiness$1.J$0 = j;
            depthCompositePlayerView$awaitExportReadiness$1.J$1 = jCoerceAtLeast;
            depthCompositePlayerView$awaitExportReadiness$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, depthCompositePlayerView$awaitExportReadiness$2, depthCompositePlayerView$awaitExportReadiness$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    public final boolean u2() {
        ml5 ml5Var = this.effectToggleController;
        if (ml5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            ml5Var = null;
        }
        return ml5Var.getDepthEffectToggleInProgress();
    }

    public final void u3() {
        if (this.presentationMutationGate.getActive()) {
            this.presentationMutationGate.d();
            tho.a("DepthCompositePlayer", "syncGlVideoSlotPlayback deferred presentationMutation");
            return;
        }
        mn5 mn5Var = null;
        zl5 zl5Var = null;
        if (this.coldStartCompositeHoldGate.getActive() && !this.coldStartHoldPlayAuthorized) {
            tho.a("DepthCompositePlayer", "syncGlVideoSlotPlayback deferred coldStartHold");
            zl5 zl5Var2 = this.middleLayerSync;
            if (zl5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            } else {
                zl5Var = zl5Var2;
            }
            zl5Var.n();
            return;
        }
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.u();
        zl5 zl5Var3 = this.middleLayerSync;
        if (zl5Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("middleLayerSync");
            zl5Var3 = null;
        }
        zl5Var3.n();
        if (!this.hostSuppressesPlayback) {
            mn5 mn5Var2 = this.stageSession;
            if (mn5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            } else {
                mn5Var = mn5Var2;
            }
            mn5Var.b0();
            this.glView.g();
        }
        this.overlayExoPlayback.v(this.betweenOverlaysHost, this.topOverlaysHost);
        if (this.glView.h2() && !this.coldStartCompositeHoldGate.getActive()) {
            this.glView.W2();
        }
        this.glView.a();
    }

    @Nullable
    public final Object v1(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new DepthCompositePlayerView$awaitGlPreviewCommandQueueDrained$2(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* renamed from: v2, reason: from getter */
    public final boolean getIsFusedStage() {
        return this.isFusedStage;
    }

    public final void v3(boolean skipLayoutApply) {
        ml5 ml5Var = null;
        q3(this, false, skipLayoutApply, 1, null);
        if (d3()) {
            return;
        }
        DepthPreviewStage.Companion companion = DepthPreviewStage.INSTANCE;
        rn5 rn5Var = this.staticLayerController;
        if (rn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staticLayerController");
            rn5Var = null;
        }
        if (companion.a(rn5Var.h()) != DepthPreviewStage.VIDEO_SPLIT) {
            SingleVideoDepthCompositeView singleVideoDepthCompositeView = this.glView;
            ml5 ml5Var2 = this.effectToggleController;
            if (ml5Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
            } else {
                ml5Var = ml5Var2;
            }
            singleVideoDepthCompositeView.setDepthEffectEnabled(ml5Var.getDepthEffectEnabledSync());
            return;
        }
        if (skipLayoutApply) {
            return;
        }
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        boolean zE0 = mn5Var.e0();
        mn5 mn5Var2 = this.stageSession;
        if (mn5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var2 = null;
        }
        mn5.VideoFrameLayout cVarF0 = mn5Var2.f0(this.isFusedStage);
        SingleVideoDepthCompositeView singleVideoDepthCompositeView2 = this.glView;
        ml5 ml5Var3 = this.effectToggleController;
        if (ml5Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("effectToggleController");
        } else {
            ml5Var = ml5Var3;
        }
        singleVideoDepthCompositeView2.h1(ml5Var.getDepthEffectEnabledSync(), zE0, cVarF0 != null ? cVarF0.getWidth() : 0, cVarF0 != null ? cVarF0.getHeight() : 0, cVarF0 != null ? cVarF0.getRotationDegrees() : 0, false, false);
    }

    @Nullable
    public final Object w1(long j, long j2, @NotNull Continuation<? super Boolean> continuation) {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.h(j, j2, continuation);
    }

    public final boolean w2(Uri prevActiveUri, boolean prevSplit, FusedStageApplySpec spec, boolean targetDepth, boolean targetOutline, boolean fusedUriChanged, boolean fusedContentRefresh, boolean wasFusedStage) {
        if (fusedUriChanged || fusedContentRefresh) {
            return true;
        }
        if (!targetDepth && !targetOutline && wasFusedStage) {
            return true;
        }
        mn5 mn5Var = this.stageSession;
        mn5 mn5Var2 = null;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        if (!Intrinsics.areEqual(prevActiveUri, mn5Var.l())) {
            return true;
        }
        mn5 mn5Var3 = this.stageSession;
        if (mn5Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
        } else {
            mn5Var2 = mn5Var3;
        }
        if (prevSplit != mn5Var2.e0()) {
            return true;
        }
        if (spec.getResumePositionMs() == null || spec.getFusedUri() == null) {
            return (spec.getOriginalUri() == null || targetDepth || targetOutline) ? false : true;
        }
        return true;
    }

    public final boolean x2(FusedStageApplySpec spec, boolean currentDepth, boolean currentOutline, boolean fusedUriChanged, boolean needFusedTrack) {
        if (spec.getOriginalUri() != null || fusedUriChanged) {
            return false;
        }
        if (needFusedTrack && !this.isFusedStage) {
            return false;
        }
        if (spec.getDepthEffectEnabled() == null || Intrinsics.areEqual(spec.getDepthEffectEnabled(), Boolean.valueOf(currentDepth))) {
            return (spec.getOutlineEffectEnabled() == null || Intrinsics.areEqual(spec.getOutlineEffectEnabled(), Boolean.valueOf(currentOutline))) && spec.getOutlineParams() == null && spec.getResumePositionMs() == null;
        }
        return false;
    }

    public final void x3(@NotNull View overlayRoot, @NotNull VideoSize videoSize) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        yl5 yl5Var = this.glOverlayPublisher;
        if (yl5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        }
        yl5Var.G(overlayRoot, videoSize);
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        if (r12 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y1(long j, @NotNull Continuation<? super Boolean> continuation) {
        DepthCompositePlayerView$awaitOverlayPreviewReady$1 depthCompositePlayerView$awaitOverlayPreviewReady$1;
        long j2;
        boolean z;
        CompletableDeferred<Unit> completableDeferred;
        if (continuation instanceof DepthCompositePlayerView$awaitOverlayPreviewReady$1) {
            depthCompositePlayerView$awaitOverlayPreviewReady$1 = (DepthCompositePlayerView$awaitOverlayPreviewReady$1) continuation;
            int i = depthCompositePlayerView$awaitOverlayPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$awaitOverlayPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$awaitOverlayPreviewReady$1 = new DepthCompositePlayerView$awaitOverlayPreviewReady$1(this, continuation);
            }
        }
        Object objWithContext = depthCompositePlayerView$awaitOverlayPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = depthCompositePlayerView$awaitOverlayPreviewReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            DepthCompositePlayerView$awaitOverlayPreviewReady$readyNow$1 depthCompositePlayerView$awaitOverlayPreviewReady$readyNow$1 = new DepthCompositePlayerView$awaitOverlayPreviewReady$readyNow$1(this, null);
            depthCompositePlayerView$awaitOverlayPreviewReady$1.J$0 = j;
            depthCompositePlayerView$awaitOverlayPreviewReady$1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, depthCompositePlayerView$awaitOverlayPreviewReady$readyNow$1, depthCompositePlayerView$awaitOverlayPreviewReady$1);
            if (objWithContext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            j = depthCompositePlayerView$awaitOverlayPreviewReady$1.J$0;
            ResultKt.throwOnFailure(objWithContext);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                return Boxing.boxBoolean(Intrinsics.areEqual(objWithContext, Boxing.boxBoolean(true)));
            }
            z = depthCompositePlayerView$awaitOverlayPreviewReady$1.Z$0;
            j2 = depthCompositePlayerView$awaitOverlayPreviewReady$1.J$0;
            completableDeferred = (CompletableDeferred) depthCompositePlayerView$awaitOverlayPreviewReady$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            if (!completableDeferred.isCompleted()) {
                return Boxing.boxBoolean(true);
            }
            DepthCompositePlayerView$awaitOverlayPreviewReady$3 depthCompositePlayerView$awaitOverlayPreviewReady$3 = new DepthCompositePlayerView$awaitOverlayPreviewReady$3(completableDeferred, this, null);
            depthCompositePlayerView$awaitOverlayPreviewReady$1.L$0 = SpillingKt.nullOutSpilledVariable(completableDeferred);
            depthCompositePlayerView$awaitOverlayPreviewReady$1.J$0 = j2;
            depthCompositePlayerView$awaitOverlayPreviewReady$1.Z$0 = z;
            depthCompositePlayerView$awaitOverlayPreviewReady$1.label = 3;
            objWithContext = TimeoutKt.withTimeoutOrNull(j2, depthCompositePlayerView$awaitOverlayPreviewReady$3, depthCompositePlayerView$awaitOverlayPreviewReady$1);
        }
        boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
        if (zBooleanValue) {
            return Boxing.boxBoolean(true);
        }
        CompletableDeferred<Unit> completableDeferredB = this.overlayPreviewReadyNotifier.b();
        CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
        DepthCompositePlayerView$awaitOverlayPreviewReady$2 depthCompositePlayerView$awaitOverlayPreviewReady$2 = new DepthCompositePlayerView$awaitOverlayPreviewReady$2(this, null);
        depthCompositePlayerView$awaitOverlayPreviewReady$1.L$0 = completableDeferredB;
        depthCompositePlayerView$awaitOverlayPreviewReady$1.J$0 = j;
        depthCompositePlayerView$awaitOverlayPreviewReady$1.Z$0 = zBooleanValue;
        depthCompositePlayerView$awaitOverlayPreviewReady$1.label = 2;
        if (BuildersKt.withContext(coroutineDispatcher2, depthCompositePlayerView$awaitOverlayPreviewReady$2, depthCompositePlayerView$awaitOverlayPreviewReady$1) != coroutine_suspended) {
            j2 = j;
            z = zBooleanValue;
            completableDeferred = completableDeferredB;
            if (!completableDeferred.isCompleted()) {
            }
        }
        return coroutine_suspended;
    }

    /* renamed from: y2, reason: from getter */
    public final boolean getOutlineEffectEnabledSync() {
        return this.outlineEffectEnabledSync;
    }

    public final boolean y3(long overlayId, @Nullable Integer layerZ, @Nullable Float alpha, @Nullable Boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        DepthOverlayEditSnapshot depthOverlayEditSnapshotK = k();
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        boolean zO = nm5Var.o(overlayId, layerZ, alpha, includeInExport, exportTrack);
        if (zO) {
            p(depthOverlayEditSnapshotK);
        }
        return zO;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        if (v1(r0) == r1) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[LOOP:0: B:38:0x00c1->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z1(@NotNull Continuation<? super Unit> continuation) {
        DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1 depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1;
        long jElapsedRealtime;
        int i;
        List list;
        int i2;
        int i3;
        boolean zR1;
        int iX2;
        if (continuation instanceof DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1) {
            depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1 = (DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1) continuation;
            int i4 = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label = i4 - Integer.MIN_VALUE;
            } else {
                depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1 = new DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1(this, continuation);
            }
        }
        Object obj = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label;
        if (i5 != 0) {
            if (i5 == 1) {
                ResultKt.throwOnFailure(obj);
                tho.d("DepthCompositePlayer", "coldStartHold awaitPresentAfterCommit noExo");
                return Unit.INSTANCE;
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$1;
            i2 = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$0;
            jElapsedRealtime = depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.J$0;
            list = (List) depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.L$0;
            ResultKt.throwOnFailure(obj);
            while (JobKt.isActive(depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.getContext())) {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i3 = 1;
                    this.glView.T1();
                    zR1 = this.glView.r1();
                    iX2 = this.glView.x2();
                    if (i3 == 0) {
                    }
                    this.glView.a();
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.L$0 = list;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.J$0 = jElapsedRealtime;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$0 = i2;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$1 = i;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$2 = i3;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.Z$0 = zR1;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$3 = iX2;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label = 2;
                    if (DelayKt.delay(16L, depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1) != coroutine_suspended) {
                    }
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((ExoOverlayVideoView) it.next()).getPreviewFirstFrameRendered()) {
                            i3 = 0;
                            break;
                        }
                    }
                    i3 = 1;
                    this.glView.T1();
                    zR1 = this.glView.r1();
                    iX2 = this.glView.x2();
                    if (i3 == 0 && zR1 && iX2 >= i) {
                        tho.d("DepthCompositePlayer", "coldStartHold awaitPresentAfterCommit done exoCount=" + list.size() + " presentGen=" + iX2 + " baseline=" + i2 + " target=" + i + " minFrames=2 elapsedMs=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                        return Unit.INSTANCE;
                    }
                    this.glView.a();
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.L$0 = list;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.J$0 = jElapsedRealtime;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$0 = i2;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$1 = i;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$2 = i3;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.Z$0 = zR1;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.I$3 = iX2;
                    depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label = 2;
                    if (DelayKt.delay(16L, depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1) != coroutine_suspended) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (this.coldStartCompositeHoldGate.getActive()) {
            throw new IllegalStateException("awaitOverlayVideoPresentedAfterHoldCommit requires commitColdStartComposite first");
        }
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        Collection<DepthOverlaySlot> collectionValues = nm5Var.g().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            View view = ((DepthOverlaySlot) it2.next()).getView();
            ExoOverlayVideoView exoOverlayVideoView = view instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) view : null;
            if (exoOverlayVideoView != null) {
                arrayList.add(exoOverlayVideoView);
            }
        }
        if (!arrayList.isEmpty()) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            int iX22 = this.glView.x2();
            i = iX22 + 2;
            this.glView.a();
            list = arrayList;
            i2 = iX22;
            while (JobKt.isActive(depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.getContext())) {
            }
            return Unit.INSTANCE;
        }
        depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
        depthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1.label = 1;
        return coroutine_suspended;
    }

    public final boolean z2(FusedStageApplySpec spec) {
        return spec.getOutlineParams() != null && spec.getOriginalUri() == null && spec.getFusedUri() == null && spec.getDepthEffectEnabled() == null && spec.getOutlineEffectEnabled() == null && spec.getResumePositionMs() == null;
    }

    public final boolean z3() {
        DepthPreviewExportBridge depthPreviewExportBridge = this.previewExportBridge;
        if (depthPreviewExportBridge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewExportBridge");
            depthPreviewExportBridge = null;
        }
        return depthPreviewExportBridge.F();
    }

    public /* synthetic */ DepthCompositePlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, com.heytap.health.video.depth.DepthCompositePlayerView$selectionChrome$1] */
    @JvmOverloads
    public DepthCompositePlayerView(@NotNull Context ctx, @Nullable AttributeSet attributeSet) {
        yl5 yl5Var;
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        b bVar = new b();
        this.controllerHost = bVar;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SingleVideoDepthCompositeView singleVideoDepthCompositeView = new SingleVideoDepthCompositeView(context, null, 2, 0 == true ? 1 : 0);
        this.glView = singleVideoDepthCompositeView;
        this.ringPreviewReadyNotifier = new r4h();
        this.overlayPreviewReadyNotifier = new r4h();
        this.presentationMutationGate = new awe();
        this.coldStartCompositeHoldGate = new sc3();
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        this.betweenOverlaysHost = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        this.topOverlaysHost = frameLayout2;
        this.previewSurfaceReadyWaiters = new ArrayList();
        this.overlayInteractionEnabled = true;
        this.outlineParamsSync = new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null);
        final Context context2 = getContext();
        ?? r6 = new View(context2) { // from class: com.heytap.health.video.depth.DepthCompositePlayerView$selectionChrome$1

            /* renamed from: i, reason: from kotlin metadata */
            public final Paint dashPaint;

            {
                setWillNotDraw(false);
                Paint paint = new Paint(1);
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(getResources().getDisplayMetrics().density * 2.0f);
                paint.setPathEffect(new DashPathEffect(new float[]{getResources().getDisplayMetrics().density * 12.0f, getResources().getDisplayMetrics().density * 8.0f}, 0.0f));
                this.dashPaint = paint;
            }

            @Override // android.view.View
            public void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                Long selectedOverlayId = this.j.getSelectedOverlayId();
                if (selectedOverlayId != null) {
                    nm5 nm5Var = this.j.overlaySlots;
                    if (nm5Var == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
                        nm5Var = null;
                    }
                    DepthOverlaySlot depthOverlaySlot = nm5Var.g().get(selectedOverlayId);
                    if (depthOverlaySlot == null) {
                        return;
                    }
                    View view = depthOverlaySlot.getView();
                    if (!(view.getParent() instanceof FrameLayout) || view.getWidth() <= 0 || view.getHeight() <= 0) {
                        return;
                    }
                    RectF rectFL = lm5.a.l(view, depthOverlaySlot);
                    if (this.j.getGlView().i2()) {
                        rectFL.offset(this.j.getGlView().getRingOffsetLeftPx(), this.j.getGlView().getRingOffsetTopPx());
                    }
                    float strokeWidth = this.dashPaint.getStrokeWidth() / 2.0f;
                    canvas.drawRoundRect(rectFL.left - strokeWidth, rectFL.top - strokeWidth, rectFL.right + strokeWidth, rectFL.bottom + strokeWidth, getResources().getDisplayMetrics().density * 4.0f, getResources().getDisplayMetrics().density * 4.0f, this.dashPaint);
                }
            }
        };
        this.selectionChrome = r6;
        this.overlayInteractionController = new im5(this);
        this.overlayExoPlayback = new DepthOverlayExoPlaybackCoordinator();
        this.autoSyncMiddleLayer = true;
        this.middleLayerSyncTask = new e();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        syd sydVar = syd.a;
        sydVar.a(frameLayout);
        sydVar.a(frameLayout2);
        frameLayout.setClickable(false);
        frameLayout2.setClickable(false);
        addView(frameLayout, layoutParams);
        addView(frameLayout2, layoutParams);
        addView(singleVideoDepthCompositeView, new FrameLayout.LayoutParams(-1, -1));
        addView((View) r6, new FrameLayout.LayoutParams(-1, -1));
        this.overlaySlots = new nm5(frameLayout, frameLayout2, 0, new Function1() { // from class: com.oplus.aiunit.vision.sj5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.N0(this.i, ((Long) obj).longValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.uj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.O0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.gk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.P0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.nk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.Q0(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pk5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.R0(this.i, (View) obj);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.qk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.j0(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rk5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.k0(this.i, ((Long) obj).longValue());
            }
        }, 4, null);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.stageSession = new mn5(context3, bVar);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.staticLayerController = new rn5(context4, bVar);
        this.effectToggleController = new ml5(bVar);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.previewExportBridge = new DepthPreviewExportBridge(context5, bVar);
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.sk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.l0(this.i));
            }
        };
        Function0 function02 = new Function0() { // from class: com.oplus.aiunit.vision.tk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.m0(this.i));
            }
        };
        nm5 nm5Var = this.overlaySlots;
        if (nm5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var = null;
        }
        this.glOverlayPublisher = new yl5(function0, function02, frameLayout, frameLayout2, nm5Var.h(), singleVideoDepthCompositeView, new Function0() { // from class: com.oplus.aiunit.vision.uk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.n0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.dk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.o0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ok5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.p0(this.i));
            }
        });
        Function0 function03 = new Function0() { // from class: com.oplus.aiunit.vision.zk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.q0(this.i));
            }
        };
        Function0 function04 = new Function0() { // from class: com.oplus.aiunit.vision.bl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.r0(this.i));
            }
        };
        nm5 nm5Var2 = this.overlaySlots;
        if (nm5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var2 = null;
        }
        IdentityHashMap<View, DepthOverlaySlot> identityHashMapH = nm5Var2.h();
        yl5 yl5Var2 = this.glOverlayPublisher;
        if (yl5Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("glOverlayPublisher");
            yl5Var = null;
        } else {
            yl5Var = yl5Var2;
        }
        this.middleLayerSync = new zl5(function03, function04, frameLayout, frameLayout2, identityHashMapH, singleVideoDepthCompositeView, yl5Var, new Function0() { // from class: com.oplus.aiunit.vision.cl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.s0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.dl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.t0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.el5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.u0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.fl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.v0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.gl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DepthCompositePlayerView.w0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.tj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(DepthCompositePlayerView.x0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.vj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(DepthCompositePlayerView.y0(this.i));
            }
        });
        nm5 nm5Var3 = this.overlaySlots;
        if (nm5Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySlots");
            nm5Var3 = null;
        }
        this.overlayEditHistory = new em5(nm5Var3, new Function1() { // from class: com.oplus.aiunit.vision.wj5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.z0(this.i, (View) obj);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.xj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.A0(this.i);
            }
        });
        this.overlayExportSession = new gm5(frameLayout, frameLayout2, new Function0() { // from class: com.oplus.aiunit.vision.yj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.B0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.zj5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.C0(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ak5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.D0(this.i, ((Boolean) obj).booleanValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.bk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.E0(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ck5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.F0(this.i);
            }
        });
        mn5 mn5Var = this.stageSession;
        if (mn5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageSession");
            mn5Var = null;
        }
        mn5Var.l0();
        singleVideoDepthCompositeView.setOnShouldUseFusedLeftHalfBgMode(new Function0() { // from class: com.oplus.aiunit.vision.ek5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.G0(this.i));
            }
        });
        singleVideoDepthCompositeView.setOnIsFusedStage(new Function0() { // from class: com.oplus.aiunit.vision.fk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DepthCompositePlayerView.H0(this.i));
            }
        });
        singleVideoDepthCompositeView.setOnRingPreviewGeometryReady(new Function0() { // from class: com.oplus.aiunit.vision.hk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.I0(this.i);
            }
        });
        singleVideoDepthCompositeView.setOnOverlayPreviewReady(new Function0() { // from class: com.oplus.aiunit.vision.ik5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.J0(this.i);
            }
        });
        singleVideoDepthCompositeView.setOnGlContextRecreatedListener(new Function0() { // from class: com.oplus.aiunit.vision.jk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.K0(this.i);
            }
        });
        singleVideoDepthCompositeView.setOnSurfaceReadyListener(new Function1() { // from class: com.oplus.aiunit.vision.kk5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DepthCompositePlayerView.L0(this.i, (Surface) obj);
            }
        });
        singleVideoDepthCompositeView.setOnSurfaceDestroyedListener(new Function0() { // from class: com.oplus.aiunit.vision.lk5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthCompositePlayerView.M0(this.i);
            }
        });
        this.presentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
        this.gpuReleaseStarted = new AtomicBoolean(false);
        this.releaseExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.mk5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return DepthCompositePlayerView.U2(runnable);
            }
        });
    }
}
