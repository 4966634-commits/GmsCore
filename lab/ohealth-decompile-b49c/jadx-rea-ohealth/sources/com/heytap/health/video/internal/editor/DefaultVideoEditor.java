package com.heytap.health.video.internal.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor;
import com.heytap.health.video.model.DepthCompositionMode;
import com.heytap.health.video.model.SeekMode;
import com.heytap.health.video.model.VideoEditorMode;
import com.oplus.aiunit.vision.DepthBackgroundExportSource;
import com.oplus.aiunit.vision.DepthSlotMasks;
import com.oplus.aiunit.vision.DepthStaticLayerExportSource;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.PlaybackSpec;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.VideoEditorConfig;
import com.oplus.aiunit.vision.VideoEditorSpec;
import com.oplus.aiunit.vision.aio;
import com.oplus.aiunit.vision.cpe;
import com.oplus.aiunit.vision.dm5;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.mq8;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.sre;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.zho;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\"\u001a\u00020\u000b2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\rJ\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\rJ\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\rJ\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\rJ\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\rJ\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\rJ\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00107\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\rJ\u000f\u0010:\u001a\u000203H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010?\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020<H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u000bH\u0016¢\u0006\u0004\bD\u0010\rJ\u001f\u0010H\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020EH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020EH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u000bH\u0016¢\u0006\u0004\bT\u0010\rJ\u001f\u0010W\u001a\u00020\u000b2\u0006\u0010U\u001a\u0002002\u0006\u0010V\u001a\u000200H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u000bH\u0016¢\u0006\u0004\bY\u0010\rJ\u0018\u0010[\u001a\u0002002\u0006\u0010Z\u001a\u000203H\u0096@¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u0002002\u0006\u0010]\u001a\u0002002\u0006\u0010^\u001a\u000200H\u0016¢\u0006\u0004\b_\u0010`J\u0018\u0010a\u001a\u0002002\u0006\u0010Z\u001a\u000203H\u0096@¢\u0006\u0004\ba\u0010\\J\u0010\u0010b\u001a\u00020\u000bH\u0096@¢\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001a\u00020\u000bH\u0096@¢\u0006\u0004\bd\u0010cJ\u000f\u0010e\u001a\u000200H\u0016¢\u0006\u0004\be\u00102J\u000f\u0010f\u001a\u000200H\u0016¢\u0006\u0004\bf\u00102J\u0011\u0010h\u001a\u0004\u0018\u00010gH\u0000¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020\u000bH\u0096@¢\u0006\u0004\bj\u0010cJ\u000f\u0010k\u001a\u00020\u000bH\u0016¢\u0006\u0004\bk\u0010\rJ\u000f\u0010l\u001a\u00020\u000bH\u0016¢\u0006\u0004\bl\u0010\rJ\u000f\u0010m\u001a\u00020\u000bH\u0016¢\u0006\u0004\bm\u0010\rJ\u000f\u0010n\u001a\u00020\u000bH\u0016¢\u0006\u0004\bn\u0010\rJ\u0010\u0010o\u001a\u00020\u000bH\u0096@¢\u0006\u0004\bo\u0010cJ\u0018\u0010p\u001a\u0002002\u0006\u0010Z\u001a\u000203H\u0096@¢\u0006\u0004\bp\u0010\\J\u001f\u0010s\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020Q2\u0006\u0010r\u001a\u000200H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bu\u0010\rJ\u000f\u0010v\u001a\u00020\u000bH\u0016¢\u0006\u0004\bv\u0010\rJ\u000f\u0010x\u001a\u00020wH\u0016¢\u0006\u0004\bx\u0010yJ4\u0010\u007f\u001a\u00020\u000b2\b\u0010{\u001a\u0004\u0018\u00010z2\b\u0010|\u001a\u0004\u0018\u00010z2\u0006\u0010}\u001a\u00020E2\u0006\u0010~\u001a\u00020EH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\rJ&\u0010\u0084\u0001\u001a\u00020\u000b2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010z2\u0007\u0010\u0083\u0001\u001a\u00020EH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0015\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u000200H\u0016¢\u0006\u0005\b\u008c\u0001\u00102J\u0011\u0010\u008d\u0001\u001a\u000200H\u0016¢\u0006\u0005\b\u008d\u0001\u00102J\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J=\u0010\u0096\u0001\u001a\u00020\u000b2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010z2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010z2\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00012\u0007\u0010\u0095\u0001\u001a\u00020EH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0015\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001f\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020E0\u009b\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0015\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u0090\u0001J\u0015\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010\u0090\u0001J\u001d\u0010¢\u0001\u001a\u00030¡\u00012\u0007\u0010\u0013\u001a\u00030 \u0001H\u0096@¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0015\u0010¤\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010\u0090\u0001J\u0011\u0010¥\u0001\u001a\u000200H\u0016¢\u0006\u0005\b¥\u0001\u00102J\u0015\u0010¦\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b¦\u0001\u0010\u0090\u0001J\u0011\u0010§\u0001\u001a\u000200H\u0016¢\u0006\u0005\b§\u0001\u00102J\u0011\u0010¨\u0001\u001a\u000200H\u0016¢\u0006\u0005\b¨\u0001\u00102J\u0011\u0010©\u0001\u001a\u000200H\u0016¢\u0006\u0005\b©\u0001\u00102J\u0013\u0010«\u0001\u001a\u00030ª\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001b\u0010®\u0001\u001a\u00020\u000b2\u0007\u0010\u00ad\u0001\u001a\u000200H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u000200H\u0016¢\u0006\u0005\b°\u0001\u00102J\u001b\u0010±\u0001\u001a\u00020\u000b2\u0007\u0010\u00ad\u0001\u001a\u000200H\u0016¢\u0006\u0006\b±\u0001\u0010¯\u0001J\u0011\u0010²\u0001\u001a\u000200H\u0016¢\u0006\u0005\b²\u0001\u00102J\u001c\u0010µ\u0001\u001a\u00020\u000b2\b\u0010´\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0013\u0010·\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001b\u0010¹\u0001\u001a\u00020\u000b2\u0007\u0010\u00ad\u0001\u001a\u000200H\u0016¢\u0006\u0006\b¹\u0001\u0010¯\u0001JC\u0010À\u0001\u001a\u00020\u000b2\b\u0010»\u0001\u001a\u00030º\u00012\u0007\u0010¼\u0001\u001a\u00020<2\u0007\u0010\u0083\u0001\u001a\u00020E2\u0007\u0010½\u0001\u001a\u0002002\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001JC\u0010Â\u0001\u001a\u0002032\b\u0010»\u0001\u001a\u00030º\u00012\u0007\u0010¼\u0001\u001a\u00020<2\u0007\u0010\u0083\u0001\u001a\u00020E2\u0007\u0010½\u0001\u001a\u0002002\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001b\u0010Å\u0001\u001a\u0002002\u0007\u0010Ä\u0001\u001a\u000203H\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001JH\u0010Ç\u0001\u001a\u0002002\u0007\u0010Ä\u0001\u001a\u0002032\t\u0010¼\u0001\u001a\u0004\u0018\u00010<2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010E2\t\u0010½\u0001\u001a\u0004\u0018\u0001002\n\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0011\u0010É\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\bÉ\u0001\u0010\rJ\u001e\u0010Ê\u0001\u001a\u0005\u0018\u00010º\u00012\u0007\u0010Ä\u0001\u001a\u000203H\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J+\u0010Î\u0001\u001a\u00020\u000b2\b\u0010Ì\u0001\u001a\u00030º\u00012\r\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fH\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001c\u0010Ð\u0001\u001a\u0002002\b\u0010»\u0001\u001a\u00030º\u0001H\u0016¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u001b\u0010Ò\u0001\u001a\u00020\u000b2\u0007\u0010\u00ad\u0001\u001a\u000200H\u0016¢\u0006\u0006\bÒ\u0001\u0010¯\u0001J,\u0010Õ\u0001\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u00022\u0007\u0010\u0013\u001a\u00030Ó\u00012\u0007\u0010Ô\u0001\u001a\u00020<H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010×\u0001R\u001f\u0010Ú\u0001\u001a\u000b Ø\u0001*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010Ù\u0001R\u0019\u0010Ý\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Ü\u0001R\u0018\u0010ß\u0001\u001a\u0004\u0018\u00010g8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Þ\u0001R\u0019\u0010á\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010à\u0001R\u0018\u0010â\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010À\u0001R\u0018\u0010ã\u0001\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010À\u0001R\u001c\u0010å\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010ä\u0001R\u001b\u0010æ\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bf\u0010ä\u0001R\u001b\u0010ç\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010ä\u0001R\u001e\u00106\u001a\u00030è\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\"\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/heytap/health/video/internal/editor/DefaultVideoEditor;", "Lcom/oplus/aiunit/vision/xgo;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/ygo;", DBTableConstants.BreathRateTable.CONFIG, "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/ygo;)V", "Lcom/oplus/aiunit/vision/zho;", "N0", "()Lcom/oplus/aiunit/vision/zho;", "", "Q0", "()V", "j0", "Lcom/oplus/aiunit/vision/sre;", "B0", "()Lcom/oplus/aiunit/vision/sre;", "Lcom/oplus/aiunit/vision/cho;", "spec", "L0", "(Lcom/oplus/aiunit/vision/cho;)V", "Lcom/oplus/aiunit/vision/dpe;", "Lcom/oplus/aiunit/vision/cpe;", "listener", "F0", "(Lcom/oplus/aiunit/vision/dpe;Lcom/oplus/aiunit/vision/cpe;)V", "Landroid/view/ViewGroup;", "parent", ExifInterface.LONGITUDE_EAST, "(Landroid/view/ViewGroup;)V", "Lkotlin/Function0;", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/hpe;", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "U", "()Lcom/oplus/aiunit/vision/hpe;", "d", "b", "c", "play", "pause", "t", CmcdData.STREAMING_FORMAT_SS, "", "isPlaying", "()Z", "", "positionMs", "Lcom/heytap/health/video/model/SeekMode;", "mode", "q", "(JLcom/heytap/health/video/model/SeekMode;)V", "g", "getCurrentPositionMs", "()J", "", "widthPx", "heightPx", "j", "(II)V", "o0", "()I", "q0", "X", "", "dxNormalized", "dyNormalized", "n", "(FF)V", "scaleFactor", "o", "(F)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "Q", "(Lcom/oplus/aiunit/vision/rxe;)V", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "g0", "requireRingBeforePresent", "requireOverlayBeforePresent", "r0", "(ZZ)V", "P", "timeoutMs", "y", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "depthEffectEnabled", "outlineEffectEnabled", "B", "(ZZ)Z", "D", "S", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "O0", "()Lcom/heytap/health/video/depth/DepthCompositePlayerView;", UserInfo.SEX_FEMALE, TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "m0", ExifInterface.GPS_DIRECTION_TRUE, "e0", "Y", TypedValues.AttributesType.S_TARGET, "resetFirst", "R", "(Lcom/oplus/aiunit/vision/i9n;Z)V", UserInfo.SEX_OTHER, "release", "Lcom/heytap/health/video/model/DepthCompositionMode;", "f", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "backgroundAlpha", "foregroundAlpha", "c0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "v", "bitmap", "alpha", "K", "(Landroid/graphics/Bitmap;F)V", "Lcom/oplus/aiunit/vision/sn5;", "x0", "()Lcom/oplus/aiunit/vision/sn5;", "Lcom/oplus/aiunit/vision/qj5;", "M", "()Lcom/oplus/aiunit/vision/qj5;", "D0", "C", "Landroid/net/Uri;", "P0", "()Landroid/net/Uri;", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "E0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "Lcom/oplus/aiunit/vision/cn5;", "I0", "()Lcom/oplus/aiunit/vision/cn5;", "Lkotlin/Pair;", "l0", "()Lkotlin/Pair;", "h0", "L", "Lcom/oplus/aiunit/vision/r98;", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A0", CmcdData.STREAMING_FORMAT_HLS, "w", "N", "H0", "u", "Lcom/oplus/aiunit/vision/dxd;", "J0", "()Lcom/oplus/aiunit/vision/dxd;", "enabled", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "x", "i0", "C0", "", "colorHex", "H", "(Ljava/lang/String;)V", "G0", "()Ljava/lang/String;", "v0", "Landroid/view/View;", "view", "layerZ", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "I", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "k0", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "overlayId", "z", "(J)Z", "z0", "(JLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Boolean;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "(J)Landroid/view/View;", "overlayRoot", "rebind", "s0", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "K0", "(Landroid/view/View;)Z", "r", "Lcom/oplus/aiunit/vision/dzd;", "previewHostWidthPx", "f0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd;I)J", "Lcom/oplus/aiunit/vision/ygo;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/aio;", "Lcom/oplus/aiunit/vision/aio;", "videoPlayer", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "depthPlayer", "Lcom/oplus/aiunit/vision/hpe;", "presentationShapeSpec", "previewLayoutWidthPx", "previewLayoutHeightPx", "Landroid/net/Uri;", "stageVideoUri", "depthOriginalVideoUri", "depthPortraitVideoUri", "Lcom/heytap/health/video/model/VideoEditorMode;", "Lcom/heytap/health/video/model/VideoEditorMode;", "getMode", "()Lcom/heytap/health/video/model/VideoEditorMode;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultVideoEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultVideoEditor.kt\ncom/heytap/health/video/internal/editor/DefaultVideoEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n1#2:642\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultVideoEditor implements xgo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final VideoEditorConfig config;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final aio videoPlayer;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final DepthCompositePlayerView depthPlayer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public PlayerPresentationShapeSpec presentationShapeSpec;

    /* renamed from: f, reason: from kotlin metadata */
    public int previewLayoutWidthPx;

    /* renamed from: g, reason: from kotlin metadata */
    public int previewLayoutHeightPx;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Uri stageVideoUri;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Uri depthOriginalVideoUri;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Uri depthPortraitVideoUri;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final VideoEditorMode mode;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VideoEditorMode.values().length];
            try {
                iArr[VideoEditorMode.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoEditorMode.DEPTH_SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultVideoEditor(@NotNull Context context, @NotNull VideoEditorConfig config) {
        mq8 mq8Var;
        DepthCompositePlayerView depthCompositePlayerView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        if (config.getMode() == VideoEditorMode.STANDARD) {
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            mq8Var = new mq8(appContext);
        } else {
            mq8Var = null;
        }
        this.videoPlayer = mq8Var;
        if (config.getMode() == VideoEditorMode.DEPTH_SPLIT) {
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            depthCompositePlayerView = new DepthCompositePlayerView(appContext, attributeSet, 2, objArr == true ? 1 : 0);
        } else {
            depthCompositePlayerView = null;
        }
        this.depthPlayer = depthCompositePlayerView;
        this.presentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
        this.mode = config.getMode();
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void A() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.R1();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public Uri A0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.getFusedStageUri();
        }
        return null;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public boolean B(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.F2(depthEffectEnabled, outlineEffectEnabled);
    }

    @Override // com.oplus.aiunit.vision.bho
    @Nullable
    public sre B0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView == null) {
            return null;
        }
        return new DepthCompositeTopOverlayExportCompositor(depthCompositePlayerView);
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean C() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || depthCompositePlayerView.getDepthStaticLayerExportSource() == null || depthCompositePlayerView.n2()) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean C0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.s2();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D(long j, @NotNull Continuation<? super Boolean> continuation) {
        DefaultVideoEditor$awaitRingPreviewReady$1 defaultVideoEditor$awaitRingPreviewReady$1;
        if (continuation instanceof DefaultVideoEditor$awaitRingPreviewReady$1) {
            defaultVideoEditor$awaitRingPreviewReady$1 = (DefaultVideoEditor$awaitRingPreviewReady$1) continuation;
            int i = defaultVideoEditor$awaitRingPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$awaitRingPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$awaitRingPreviewReady$1 = new DefaultVideoEditor$awaitRingPreviewReady$1(this, continuation);
            }
        }
        Object objB1 = defaultVideoEditor$awaitRingPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$awaitRingPreviewReady$1.label;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB1);
            DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
            if (depthCompositePlayerView != null) {
                defaultVideoEditor$awaitRingPreviewReady$1.J$0 = j;
                defaultVideoEditor$awaitRingPreviewReady$1.label = 1;
                objB1 = depthCompositePlayerView.B1(j, defaultVideoEditor$awaitRingPreviewReady$1);
                if (objB1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objB1);
        zBooleanValue = ((Boolean) objB1).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean D0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.G2();
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void E(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = a.$EnumSwitchMapping$0[getMode().ordinal()];
        if (i == 1) {
            aio aioVar = this.videoPlayer;
            if (aioVar != null) {
                aioVar.E(parent);
                return;
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.E(parent);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void E0(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.f3(foregroundMask, backgroundMask, ringPreviewParams, maskOutsideVideoAlpha);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    public Object F(@NotNull Continuation<? super Unit> continuation) {
        Object objV1;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (objV1 = depthCompositePlayerView.v1(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objV1;
    }

    @Override // com.oplus.aiunit.vision.bho
    public void F0(@NotNull PlaybackSpec spec, @NotNull cpe listener) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.stageVideoUri = spec.getUri();
        int i = a.$EnumSwitchMapping$0[getMode().ordinal()];
        if (i == 1) {
            aio aioVar = this.videoPlayer;
            if (aioVar != null) {
                aioVar.i(spec, listener);
                return;
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setVideoUri(spec.getUri());
        }
        DepthCompositePlayerView depthCompositePlayerView2 = this.depthPlayer;
        long durationMs = depthCompositePlayerView2 != null ? depthCompositePlayerView2.getDurationMs() : 0L;
        DepthCompositePlayerView depthCompositePlayerView3 = this.depthPlayer;
        int iCoerceAtLeast = depthCompositePlayerView3 != null ? RangesKt.coerceAtLeast(depthCompositePlayerView3.getWidth(), 1) : 1;
        DepthCompositePlayerView depthCompositePlayerView4 = this.depthPlayer;
        listener.a(durationMs, iCoerceAtLeast, depthCompositePlayerView4 != null ? RangesKt.coerceAtLeast(depthCompositePlayerView4.getHeight(), 1) : 1);
    }

    @Override // com.oplus.aiunit.vision.zgo
    @NotNull
    public String G0() {
        String cutoutColor;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (cutoutColor = depthCompositePlayerView.getCutoutColor()) == null) ? "#00FF00" : cutoutColor;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void H(@NotNull String colorHex) {
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setCutoutColor(colorHex);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean H0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.u2();
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void I(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.h3(view, layerZ, alpha, includeInExport, exportTrack);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public DepthSlotMasks I0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.getDepthSlotMasksForExport();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public View J(long overlayId) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.f2(overlayId);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.zgo
    @NotNull
    public OutlineMaskParams J0() {
        OutlineMaskParams outlineParamsSync;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (outlineParamsSync = depthCompositePlayerView.getOutlineParamsSync()) == null) ? new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null) : outlineParamsSync;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void K(@Nullable Bitmap bitmap, float alpha) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.e3(bitmap, alpha);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean K0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.p2(view);
    }

    @Override // com.oplus.aiunit.vision.bho
    @Nullable
    public Uri L() {
        Uri stageVideoUri;
        if (getMode() == VideoEditorMode.DEPTH_SPLIT && f() != DepthCompositionMode.STATIC_BG_FG_IMAGES && (stageVideoUri = getStageVideoUri()) != null) {
            return stageVideoUri;
        }
        Uri stageVideoUri2 = getStageVideoUri();
        return stageVideoUri2 == null ? P0() : stageVideoUri2;
    }

    @Override // com.oplus.aiunit.vision.bho
    public void L0(@NotNull VideoEditorSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.stageVideoUri = spec.getVideoUri();
        this.depthOriginalVideoUri = spec.getVideoUri();
        this.depthPortraitVideoUri = null;
        int i = a.$EnumSwitchMapping$0[getMode().ordinal()];
        if (i == 1) {
            Uri videoUri = spec.getVideoUri();
            if (videoUri == null) {
                throw new IllegalStateException("VideoEditorSpec.videoUri is required for STANDARD mode");
            }
            aio aioVar = this.videoPlayer;
            if (aioVar != null) {
                aioVar.setVideoUri(videoUri);
                return;
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Uri videoUri2 = spec.getVideoUri();
        if (videoUri2 != null) {
            DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
            if (depthCompositePlayerView != null) {
                depthCompositePlayerView.J2(videoUri2);
                return;
            }
            return;
        }
        DepthCompositePlayerView depthCompositePlayerView2 = this.depthPlayer;
        if (depthCompositePlayerView2 != null) {
            depthCompositePlayerView2.Q1();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public DepthBackgroundExportSource M() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.getDepthBackgroundExportSource();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean N() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        boolean z = false;
        if (depthCompositePlayerView != null && !depthCompositePlayerView.t2()) {
            z = true;
        }
        return !z;
    }

    public final zho N0() {
        aio aioVar = this.videoPlayer;
        return aioVar != null ? aioVar : this.depthPlayer;
    }

    @Override // com.oplus.aiunit.vision.bho
    public void O() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.F1();
        }
    }

    @Nullable
    /* renamed from: O0, reason: from getter */
    public final DepthCompositePlayerView getDepthPlayer() {
        return this.depthPlayer;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void P() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.V1();
        }
    }

    @Nullable
    public Uri P0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.g2();
        }
        return null;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void Q(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setPreviewWindowPolicy(policy);
        }
    }

    public final void Q0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView == null) {
            return;
        }
        if (depthCompositePlayerView.getIsFusedStage()) {
            Uri fusedStageUri = depthCompositePlayerView.getFusedStageUri();
            if (fusedStageUri != null) {
                this.stageVideoUri = fusedStageUri;
                return;
            }
            return;
        }
        Uri depthOriginalVideoUri = depthCompositePlayerView.getDepthOriginalVideoUri();
        if (depthOriginalVideoUri != null) {
            this.stageVideoUri = depthOriginalVideoUri;
        }
        this.depthPortraitVideoUri = null;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void R(@NotNull TextureWindowState target, boolean resetFirst) {
        Intrinsics.checkNotNullParameter(target, "target");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.t1(target, resetFirst);
        } else {
            super.R(target, resetFirst);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    public Object S(@NotNull Continuation<? super Unit> continuation) {
        Object objD1;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (objD1 = depthCompositePlayerView.D1(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objD1;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void T() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.u3();
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    @NotNull
    /* renamed from: U, reason: from getter */
    public PlayerPresentationShapeSpec getPresentationShapeSpec() {
        return this.presentationShapeSpec;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public boolean V() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.D2();
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void X() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.i3();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Y(long j, @NotNull Continuation<? super Boolean> continuation) {
        DefaultVideoEditor$awaitExportReadiness$1 defaultVideoEditor$awaitExportReadiness$1;
        if (continuation instanceof DefaultVideoEditor$awaitExportReadiness$1) {
            defaultVideoEditor$awaitExportReadiness$1 = (DefaultVideoEditor$awaitExportReadiness$1) continuation;
            int i = defaultVideoEditor$awaitExportReadiness$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$awaitExportReadiness$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$awaitExportReadiness$1 = new DefaultVideoEditor$awaitExportReadiness$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = defaultVideoEditor$awaitExportReadiness$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$awaitExportReadiness$1.label;
        boolean zBooleanValue = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            int i3 = a.$EnumSwitchMapping$0[getMode().ordinal()];
            if (i3 == 1) {
                DefaultVideoEditor$awaitExportReadiness$2 defaultVideoEditor$awaitExportReadiness$2 = new DefaultVideoEditor$awaitExportReadiness$2(this, null);
                defaultVideoEditor$awaitExportReadiness$1.J$0 = j;
                defaultVideoEditor$awaitExportReadiness$1.J$1 = jCoerceAtLeast;
                defaultVideoEditor$awaitExportReadiness$1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, defaultVideoEditor$awaitExportReadiness$2, defaultVideoEditor$awaitExportReadiness$1);
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
                if (depthCompositePlayerView != null) {
                    defaultVideoEditor$awaitExportReadiness$1.J$0 = j;
                    defaultVideoEditor$awaitExportReadiness$1.J$1 = jCoerceAtLeast;
                    defaultVideoEditor$awaitExportReadiness$1.label = 2;
                    objWithTimeoutOrNull = depthCompositePlayerView.u1(jCoerceAtLeast, defaultVideoEditor$awaitExportReadiness$1);
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            Boolean bool = (Boolean) objWithTimeoutOrNull;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            zBooleanValue = ((Boolean) objWithTimeoutOrNull).booleanValue();
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void a() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r5.A1(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a0(@NotNull Continuation<? super Unit> continuation) {
        DefaultVideoEditor$awaitPreviewSurfaceReady$1 defaultVideoEditor$awaitPreviewSurfaceReady$1;
        if (continuation instanceof DefaultVideoEditor$awaitPreviewSurfaceReady$1) {
            defaultVideoEditor$awaitPreviewSurfaceReady$1 = (DefaultVideoEditor$awaitPreviewSurfaceReady$1) continuation;
            int i = defaultVideoEditor$awaitPreviewSurfaceReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$awaitPreviewSurfaceReady$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$awaitPreviewSurfaceReady$1 = new DefaultVideoEditor$awaitPreviewSurfaceReady$1(this, continuation);
            }
        }
        Object obj = defaultVideoEditor$awaitPreviewSurfaceReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$awaitPreviewSurfaceReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aio aioVar = this.videoPlayer;
            mq8 mq8Var = aioVar instanceof mq8 ? (mq8) aioVar : null;
            if (mq8Var != null) {
                defaultVideoEditor$awaitPreviewSurfaceReady$1.label = 1;
                if (mq8Var.y(defaultVideoEditor$awaitPreviewSurfaceReady$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView == null) {
            return Unit.INSTANCE;
        }
        defaultVideoEditor$awaitPreviewSurfaceReady$1.label = 2;
    }

    @Override // com.oplus.aiunit.vision.aho
    public void b() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.b();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.b();
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void c() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.c();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.c();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void c0(@Nullable Bitmap background, @Nullable Bitmap foreground, float backgroundAlpha, float foregroundAlpha) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.g3(background, foreground, backgroundAlpha, foregroundAlpha);
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void d() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.d();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation) {
        DefaultVideoEditor$applyFusedStage$1 defaultVideoEditor$applyFusedStage$1;
        Object obj;
        Uri fusedUri;
        if (continuation instanceof DefaultVideoEditor$applyFusedStage$1) {
            defaultVideoEditor$applyFusedStage$1 = (DefaultVideoEditor$applyFusedStage$1) continuation;
            int i = defaultVideoEditor$applyFusedStage$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$applyFusedStage$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$applyFusedStage$1 = new DefaultVideoEditor$applyFusedStage$1(this, continuation);
            }
        }
        Object objQ1 = defaultVideoEditor$applyFusedStage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$applyFusedStage$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ1);
            Uri originalUri = fusedStageApplySpec.getOriginalUri();
            if (originalUri != null) {
                this.depthOriginalVideoUri = originalUri;
            }
            DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
            if (depthCompositePlayerView != null) {
                defaultVideoEditor$applyFusedStage$1.L$0 = fusedStageApplySpec;
                defaultVideoEditor$applyFusedStage$1.label = 1;
                objQ1 = depthCompositePlayerView.q1(fusedStageApplySpec, defaultVideoEditor$applyFusedStage$1);
                if (objQ1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            obj = q98.a.C0553a.a;
            Q0();
            fusedUri = fusedStageApplySpec.getFusedUri();
            if (fusedUri != null) {
                this.depthPortraitVideoUri = fusedUri;
            }
            return obj;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fusedStageApplySpec = (FusedStageApplySpec) defaultVideoEditor$applyFusedStage$1.L$0;
        ResultKt.throwOnFailure(objQ1);
        obj = (q98) objQ1;
        if (obj == null) {
            obj = q98.a.C0553a.a;
        }
        Q0();
        fusedUri = fusedStageApplySpec.getFusedUri();
        if (fusedUri != null) {
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r5.E1(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e0(@NotNull Continuation<? super Unit> continuation) {
        DefaultVideoEditor$awaitStageVideoLayoutReady$1 defaultVideoEditor$awaitStageVideoLayoutReady$1;
        if (continuation instanceof DefaultVideoEditor$awaitStageVideoLayoutReady$1) {
            defaultVideoEditor$awaitStageVideoLayoutReady$1 = (DefaultVideoEditor$awaitStageVideoLayoutReady$1) continuation;
            int i = defaultVideoEditor$awaitStageVideoLayoutReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$awaitStageVideoLayoutReady$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$awaitStageVideoLayoutReady$1 = new DefaultVideoEditor$awaitStageVideoLayoutReady$1(this, continuation);
            }
        }
        Object obj = defaultVideoEditor$awaitStageVideoLayoutReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$awaitStageVideoLayoutReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aio aioVar = this.videoPlayer;
            mq8 mq8Var = aioVar instanceof mq8 ? (mq8) aioVar : null;
            if (mq8Var != null) {
                defaultVideoEditor$awaitStageVideoLayoutReady$1.label = 1;
                if (mq8Var.z(defaultVideoEditor$awaitStageVideoLayoutReady$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView == null) {
            return Unit.INSTANCE;
        }
        defaultVideoEditor$awaitStageVideoLayoutReady$1.label = 2;
    }

    @Override // com.oplus.aiunit.vision.zgo
    @NotNull
    public DepthCompositionMode f() {
        DepthCompositionMode depthCompositionMode;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (depthCompositionMode = depthCompositePlayerView.getDepthCompositionMode()) == null) ? DepthCompositionMode.SPLIT_VIDEO_PORTRAIT : depthCompositionMode;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public long f0(@NotNull Context context, @NotNull dzd spec, int previewHostWidthPx) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (getMode() != VideoEditorMode.DEPTH_SPLIT) {
            return -1L;
        }
        dm5 dm5Var = dm5.a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return dm5Var.a(this, applicationContext, spec, previewHostWidthPx);
    }

    @Override // com.oplus.aiunit.vision.aho
    public void g() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.g();
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void g0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.b3();
        }
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            TextureWindowState textureWindowStateM = aioVar.m();
            if (textureWindowStateM.getVisibleWidth() > 0.0f) {
                aioVar.o(1.0f / RangesKt.coerceAtLeast(textureWindowStateM.getVisibleWidth(), 0.01f));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public long getCurrentPositionMs() {
        zho zhoVarN0 = N0();
        if (zhoVarN0 != null) {
            return zhoVarN0.getCurrentPositionMs();
        }
        return 0L;
    }

    @Override // com.oplus.aiunit.vision.bho
    @NotNull
    public VideoEditorMode getMode() {
        return this.mode;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean h() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.getIsFusedStage();
    }

    @Override // com.oplus.aiunit.vision.bho
    @Nullable
    /* renamed from: h0, reason: from getter */
    public Uri getStageVideoUri() {
        return this.stageVideoUri;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public boolean i() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        boolean z = false;
        if (depthCompositePlayerView != null && !depthCompositePlayerView.E2()) {
            z = true;
        }
        return !z;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void i0(boolean enabled) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setCutoutEnabled(enabled);
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public boolean isPlaying() {
        int i = a.$EnumSwitchMapping$0[getMode().ordinal()];
        if (i == 1) {
            aio aioVar = this.videoPlayer;
            return aioVar != null && aioVar.isPlaying();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.isPlaying();
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void j(int widthPx, int heightPx) {
        this.previewLayoutWidthPx = widthPx;
        this.previewLayoutHeightPx = heightPx;
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.j(widthPx, heightPx);
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.j(widthPx, heightPx);
        }
    }

    @Override // com.oplus.aiunit.vision.bho
    @Nullable
    public zho j0() {
        return N0();
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.j3(onReady, onDestroyed);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public long k0(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.p1(view, layerZ, alpha, includeInExport, exportTrack);
        }
        return -1L;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void l(boolean enabled) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setUserMaskEffectEnabled(enabled);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    @NotNull
    public Pair<Float, Float> l0() {
        Pair<Float, Float> maskEdge;
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return (depthCompositePlayerView == null || (maskEdge = depthCompositePlayerView.getMaskEdge()) == null) ? TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.08f)) : maskEdge;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    @NotNull
    public TextureWindowState m() {
        TextureWindowState textureWindowStateM;
        aio aioVar = this.videoPlayer;
        if (aioVar != null && (textureWindowStateM = aioVar.m()) != null) {
            return textureWindowStateM;
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null ? depthCompositePlayerView.m() : new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void m0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.s3();
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void n(float dxNormalized, float dyNormalized) {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.n(dxNormalized, dyNormalized);
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.n(dxNormalized, dyNormalized);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void o(float scaleFactor) {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.o(scaleFactor);
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.o(scaleFactor);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    /* renamed from: o0, reason: from getter */
    public int getPreviewLayoutWidthPx() {
        return this.previewLayoutWidthPx;
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void p() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.Z2();
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void pause() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.pause();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.pause();
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void play() {
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.play();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.play();
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void q(long positionMs, @NotNull SeekMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        zho zhoVarN0 = N0();
        if (zhoVarN0 != null) {
            zhoVarN0.q(positionMs, mode);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    /* renamed from: q0, reason: from getter */
    public int getPreviewLayoutHeightPx() {
        return this.previewLayoutHeightPx;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void r(boolean enabled) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setOverlayInteractionEnabled(enabled);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void r0(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.P2(requireRingBeforePresent, requireOverlayBeforePresent);
        }
    }

    @Override // com.oplus.aiunit.vision.bho
    public void release() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.release();
        }
        aio aioVar = this.videoPlayer;
        if (aioVar != null) {
            aioVar.release();
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void s() {
        aio aioVar = this.videoPlayer;
        if (aioVar == null) {
            aioVar = null;
        }
        if (aioVar != null) {
            aioVar.s();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void s0(@NotNull View overlayRoot, @NotNull Function0<Unit> rebind) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        Intrinsics.checkNotNullParameter(rebind, "rebind");
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.T2(overlayRoot, rebind);
        }
    }

    @Override // com.heytap.health.video.api.VideoEditorPreview
    public void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.presentationShapeSpec = spec;
        int i = a.$EnumSwitchMapping$0[getMode().ordinal()];
        if (i == 1) {
            aio aioVar = this.videoPlayer;
            if (aioVar != null) {
                aioVar.setPresentationShape(spec);
                return;
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setPresentationShape(spec);
        }
    }

    @Override // com.oplus.aiunit.vision.aho
    public void t() {
        aio aioVar = this.videoPlayer;
        if (aioVar == null) {
            aioVar = null;
        }
        if (aioVar != null) {
            aioVar.t();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean u() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.getOutlineEffectEnabledSync();
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void v() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.O1();
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    public void v0(boolean enabled) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            depthCompositePlayerView.setMaskOutsidePreviewEnabled(enabled);
        }
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public Uri w() {
        Uri uri = this.depthOriginalVideoUri;
        if (uri != null) {
            return uri;
        }
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.getDepthOriginalVideoUri();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean x() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.H2();
    }

    @Override // com.oplus.aiunit.vision.zgo
    @Nullable
    public DepthStaticLayerExportSource x0() {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        if (depthCompositePlayerView != null) {
            return depthCompositePlayerView.getDepthStaticLayerExportSource();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.video.api.VideoEditorPreview
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(long j, @NotNull Continuation<? super Boolean> continuation) {
        DefaultVideoEditor$awaitOverlayPreviewReady$1 defaultVideoEditor$awaitOverlayPreviewReady$1;
        if (continuation instanceof DefaultVideoEditor$awaitOverlayPreviewReady$1) {
            defaultVideoEditor$awaitOverlayPreviewReady$1 = (DefaultVideoEditor$awaitOverlayPreviewReady$1) continuation;
            int i = defaultVideoEditor$awaitOverlayPreviewReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultVideoEditor$awaitOverlayPreviewReady$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultVideoEditor$awaitOverlayPreviewReady$1 = new DefaultVideoEditor$awaitOverlayPreviewReady$1(this, continuation);
            }
        }
        Object objY1 = defaultVideoEditor$awaitOverlayPreviewReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultVideoEditor$awaitOverlayPreviewReady$1.label;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objY1);
            DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
            if (depthCompositePlayerView != null) {
                defaultVideoEditor$awaitOverlayPreviewReady$1.J$0 = j;
                defaultVideoEditor$awaitOverlayPreviewReady$1.label = 1;
                objY1 = depthCompositePlayerView.y1(j, defaultVideoEditor$awaitOverlayPreviewReady$1);
                if (objY1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objY1);
        zBooleanValue = ((Boolean) objY1).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean z(long overlayId) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.Y2(overlayId);
    }

    @Override // com.oplus.aiunit.vision.zgo
    public boolean z0(long overlayId, @Nullable Integer layerZ, @Nullable Float alpha, @Nullable Boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        DepthCompositePlayerView depthCompositePlayerView = this.depthPlayer;
        return depthCompositePlayerView != null && depthCompositePlayerView.y3(overlayId, layerZ, alpha, includeInExport, exportTrack);
    }
}
