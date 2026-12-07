package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.depth.gl.DepthPreviewDrawPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.OverlayBlit;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.ak1;
import com.oplus.aiunit.vision.an5;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mzd;
import com.oplus.aiunit.vision.q4h;
import com.oplus.aiunit.vision.qe8;
import com.oplus.aiunit.vision.sm5;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.um5;
import com.oplus.aiunit.vision.un5;
import com.oplus.aiunit.vision.wm5;
import com.oplus.aiunit.vision.ye8;
import com.oplus.aiunit.vision.ym5;
import com.oplus.aiunit.vision.yn5;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0000\u0018\u0000 ¹\u00022\u00020\u00012\u00020\u0002:\u0002\u0014\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0010J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0010J\u0019\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0010J\u0015\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\f¢\u0006\u0004\b)\u0010*J-\u0010-\u001a\u00020\t2\u0006\u0010+\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.J-\u00101\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\f¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\t¢\u0006\u0004\b3\u0010\u0010J\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010\u0010J\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u0010\u0010J\u0015\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020\f¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\t2\u0006\u00106\u001a\u00020\f¢\u0006\u0004\b9\u00108J\u0015\u0010:\u001a\u00020\t2\u0006\u00106\u001a\u00020\f¢\u0006\u0004\b:\u00108J\u0015\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\f¢\u0006\u0004\b<\u00108J\r\u0010=\u001a\u00020\t¢\u0006\u0004\b=\u0010\u0010J\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010\u0010J\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010\u0010J\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u000eJ\r\u0010A\u001a\u00020\f¢\u0006\u0004\bA\u0010\u000eJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00020\t¢\u0006\u0004\bC\u0010\u0010J\r\u0010D\u001a\u00020\f¢\u0006\u0004\bD\u0010\u000eJ\r\u0010E\u001a\u00020\t¢\u0006\u0004\bE\u0010\u0010J\r\u0010F\u001a\u00020\f¢\u0006\u0004\bF\u0010\u000eJ=\u0010J\u001a\u00020\t2\u0006\u0010G\u001a\u00020\f2\u0006\u0010H\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\f¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\t¢\u0006\u0004\bL\u0010\u0010J\u001f\u0010P\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\u001f\u0010R\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bR\u0010QJ\u001f\u0010S\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bS\u0010QJ\u001f\u0010T\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bT\u0010QJ\u001b\u0010X\u001a\u00020\t2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\bZ\u0010QJ\u001f\u0010[\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\b[\u0010QJ\u001f\u0010\\\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020$¢\u0006\u0004\b\\\u0010QJ\r\u0010]\u001a\u00020\t¢\u0006\u0004\b]\u0010\u0010J\u001f\u0010a\u001a\u00020\t2\u0010\u0010`\u001a\f\u0012\b\u0012\u00060^j\u0002`_0U¢\u0006\u0004\ba\u0010YJ\u001f\u0010f\u001a\u0004\u0018\u00010\u00152\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\t2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bh\u0010iJ7\u0010o\u001a\u00020\t2\b\u0010j\u001a\u0004\u0018\u00010M2\b\u0010k\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l2\b\b\u0002\u0010n\u001a\u00020$¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\t¢\u0006\u0004\bq\u0010\u0010J\u001d\u0010t\u001a\u00020\t2\u0006\u0010r\u001a\u00020$2\u0006\u0010s\u001a\u00020$¢\u0006\u0004\bt\u0010uJ\u0015\u0010w\u001a\u00020\t2\u0006\u0010v\u001a\u00020$¢\u0006\u0004\bw\u0010'J\u0015\u0010z\u001a\u00020\t2\u0006\u0010y\u001a\u00020x¢\u0006\u0004\bz\u0010{J\r\u0010}\u001a\u00020|¢\u0006\u0004\b}\u0010~J!\u0010\u0081\u0001\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020|2\u0007\u0010\u0080\u0001\u001a\u00020\f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0018\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\f¢\u0006\u0005\b\u0088\u0001\u00108J\u001a\u0010\u0089\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u0086\u0001J\u0017\u0010\u008a\u0001\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0007¢\u0006\u0005\b\u008a\u0001\u0010\u000bJ\u001a\u0010\u008d\u0001\u001a\u00020\t2\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u000f\u0010\u008f\u0001\u001a\u00020\t¢\u0006\u0005\b\u008f\u0001\u0010\u0010J\u000f\u0010\u0090\u0001\u001a\u00020\f¢\u0006\u0005\b\u0090\u0001\u0010\u000eJ\u000f\u0010\u0091\u0001\u001a\u00020\f¢\u0006\u0005\b\u0091\u0001\u0010\u000eJ\u000f\u0010\u0092\u0001\u001a\u00020\f¢\u0006\u0005\b\u0092\u0001\u0010\u000eJ\u0010\u0010\u0093\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020\t¢\u0006\u0005\b\u0095\u0001\u0010\u0010J\u000f\u0010\u0096\u0001\u001a\u00020\f¢\u0006\u0005\b\u0096\u0001\u0010\u000eJ\u000f\u0010\u0097\u0001\u001a\u00020\f¢\u0006\u0005\b\u0097\u0001\u0010\u000eJ\u000f\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0005\b\u0098\u0001\u0010\u0010J\u0017\u0010\u0099\u0001\u001a\u00020\t2\u0006\u0010c\u001a\u00020b¢\u0006\u0005\b\u0099\u0001\u0010iJ\u000f\u0010\u009a\u0001\u001a\u00020\f¢\u0006\u0005\b\u009a\u0001\u0010\u000eJ \u0010\u009d\u0001\u001a\u00020\t2\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u009b\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u000f\u0010\u009f\u0001\u001a\u00020\t¢\u0006\u0005\b\u009f\u0001\u0010\u0010J\u000f\u0010 \u0001\u001a\u00020\t¢\u0006\u0005\b \u0001\u0010\u0010J\u000f\u0010¡\u0001\u001a\u00020\t¢\u0006\u0005\b¡\u0001\u0010\u0010J4\u0010¦\u0001\u001a\u00020\t2\u0007\u0010¢\u0001\u001a\u00020\u00072\u0007\u0010£\u0001\u001a\u00020\u00072\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u000f\u0010¨\u0001\u001a\u00020\t¢\u0006\u0005\b¨\u0001\u0010\u0010J\u000f\u0010©\u0001\u001a\u00020\f¢\u0006\u0005\b©\u0001\u0010\u000eJ&\u0010ª\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J&\u0010¬\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b¬\u0001\u0010«\u0001J&\u0010\u00ad\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b\u00ad\u0001\u0010«\u0001J&\u0010®\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b®\u0001\u0010«\u0001J&\u0010¯\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b¯\u0001\u0010«\u0001J&\u0010°\u0001\u001a\u0004\u0018\u00010M2\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0006\b°\u0001\u0010«\u0001J,\u0010µ\u0001\u001a\u00020\t2\b\u0010²\u0001\u001a\u00030±\u00012\u000e\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030³\u00010UH\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001J^\u0010½\u0001\u001a\u0004\u0018\u00010M2\b\u0010¸\u0001\u001a\u00030·\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00012\u0007\u0010¤\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020\u00072\u000e\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030³\u00010U2\u0007\u0010»\u0001\u001a\u00020\f2\u0007\u0010¼\u0001\u001a\u00020\fH\u0000¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b¿\u0001\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0018\u0010É\u0001\u001a\u00030Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010Î\u0001\u001a\b0Ê\u0001j\u0003`Ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R \u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R \u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ð\u0001R \u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ð\u0001R \u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ð\u0001R\u0018\u0010ß\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010ã\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0018\u0010ç\u0001\u001a\u00030ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u001c\u0010ï\u0001\u001a\u0005\u0018\u00010ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R8\u0010÷\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0018\u00010ð\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R2\u0010ü\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bø\u0001\u0010Ð\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010\u009e\u0001R2\u0010\u0080\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bý\u0001\u0010Ð\u0001\u001a\u0006\bþ\u0001\u0010ú\u0001\"\u0006\bÿ\u0001\u0010\u009e\u0001R2\u0010\u0084\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0002\u0010Ð\u0001\u001a\u0006\b\u0082\u0002\u0010ú\u0001\"\u0006\b\u0083\u0002\u0010\u009e\u0001R)\u0010\u0089\u0002\u001a\u00020$2\u0007\u0010\u0085\u0002\u001a\u00020$8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0005\b\u0088\u0002\u0010'R)\u0010\u008c\u0002\u001a\u00020$2\u0007\u0010\u0085\u0002\u001a\u00020$8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b\u008a\u0002\u0010\u0087\u0002\"\u0005\b\u008b\u0002\u0010'R(\u0010\u008f\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@BX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0002\u0010\u000e\"\u0005\b\u008e\u0002\u00108R(\u0010\u0092\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0002\u0010\u000e\"\u0005\b\u0091\u0002\u00108R(\u0010\u0095\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0002\u0010\u000e\"\u0005\b\u0094\u0002\u00108R'\u0010G\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0002\u0010\u000e\"\u0005\b\u0097\u0002\u00108R(\u0010\u009a\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0002\u0010\u000e\"\u0005\b\u0099\u0002\u00108R,\u0010 \u0002\u001a\u00030\u009b\u00022\b\u0010\u0085\u0002\u001a\u00030\u009b\u00028F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R(\u0010¡\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¡\u0002\u0010\u000e\"\u0005\b¢\u0002\u00108R(\u0010¥\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b£\u0002\u0010\u000e\"\u0005\b¤\u0002\u00108R(\u0010¨\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¦\u0002\u0010\u000e\"\u0005\b§\u0002\u00108R(\u0010«\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b©\u0002\u0010\u000e\"\u0005\bª\u0002\u00108R(\u0010®\u0002\u001a\u00020\f2\u0007\u0010\u0085\u0002\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¬\u0002\u0010\u000e\"\u0005\b\u00ad\u0002\u00108R\u0014\u0010°\u0002\u001a\u00020\u00078F¢\u0006\b\u001a\u0006\b¯\u0002\u0010\u0094\u0001R\u0014\u0010²\u0002\u001a\u00020\u00078F¢\u0006\b\u001a\u0006\b±\u0002\u0010\u0094\u0001R\u0014\u0010´\u0002\u001a\u00020$8F¢\u0006\b\u001a\u0006\b³\u0002\u0010\u0087\u0002R\u0014\u0010¶\u0002\u001a\u00020$8F¢\u0006\b\u001a\u0006\bµ\u0002\u0010\u0087\u0002R\u0013\u0010¸\u0002\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b·\u0002\u0010\u000e¨\u0006º\u0002"}, d2 = {"Lcom/heytap/health/video/depth/h;", "Lcom/oplus/aiunit/vision/qe8;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Lcom/heytap/health/video/depth/h$b;", "host", "<init>", "(Lcom/heytap/health/video/depth/h$b;)V", "", "texId", "", "d0", "(I)V", "", "u0", "()Z", "N0", "()V", "id", "e0", "V1", "b", "Landroid/view/Surface;", "W0", "()Landroid/view/Surface;", "d1", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "c", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", "H0", "I0", "", "contentAspect", "W1", "(F)V", StravaActivity.FORCE, "T1", "(IIZ)V", "portraitSource", "rotationDegrees", Node.I_TAG, "(ZIII)V", "bufferWidth", "bufferHeight", UserInfo.SEX_FEMALE, "(IIIZ)V", "f1", "g0", "h1", "required", "F1", "(Z)V", "E1", "D1", "deferStaticOverlays", "k1", "G0", ExifInterface.LONGITUDE_WEST, "K0", "w0", "y0", "i1", "g1", "N", UserInfo.SEX_OTHER, "z0", "depthEffectEnabled", "splitSampling", "resetPanZoom", "G", "(ZZIIIZ)V", "Y0", "Landroid/graphics/Bitmap;", "bitmap", "alpha", "u1", "(Landroid/graphics/Bitmap;F)V", "N1", "G1", "M1", "", "Lcom/oplus/aiunit/vision/un5;", "sprites", "U1", "(Ljava/util/List;)V", "I1", "J1", "L1", "I", "Lcom/oplus/aiunit/vision/ye8$a;", "Lcom/heytap/health/video/depth/GlVideoOverlaySlotState;", "states", "r1", "", "overlayId", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", ExifInterface.LONGITUDE_EAST, "(JLcom/heytap/health/video/depth/GlOverlayVideoKind;)Landroid/view/Surface;", "b1", "(J)V", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "H1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "Z0", "dxNormalized", "dyNormalized", "T0", "(FF)V", "scaleFactor", "j1", "Lcom/oplus/aiunit/vision/rxe;", "policy", "C1", "(Lcom/oplus/aiunit/vision/rxe;)V", "Lcom/oplus/aiunit/vision/i9n;", "q0", "()Lcom/oplus/aiunit/vision/i9n;", TypedValues.AttributesType.S_TARGET, "resetFirst", "J", "(Lcom/oplus/aiunit/vision/i9n;Z)V", "", "color", "s1", "(Ljava/lang/String;)V", "enabled", "t1", "l1", "S1", "Lcom/oplus/aiunit/vision/hpe;", "spec", "B1", "(Lcom/oplus/aiunit/vision/hpe;)V", "a1", "t0", "b0", "L", "S0", "()I", "J0", "K", "M", "Z", "M0", "v0", "Lkotlin/Function0;", "onReady", "o1", "(Lkotlin/jvm/functions/Function0;)V", "X", "U0", "L0", "renderWidth", "renderHeight", "outWidth", "outHeight", "a0", "(IIII)V", "Y", "c0", "P", "(II)Landroid/graphics/Bitmap;", "R", "S", "U", ExifInterface.GPS_DIRECTION_TRUE, "Q", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/hyd;", "blits", "V0", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "portraitIncludesDepthBase", "backgroundIsFullComposite", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;IILjava/util/List;ZZ)Landroid/graphics/Bitmap;", "c1", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/video/depth/h$b;", "Lcom/oplus/aiunit/vision/sm5;", "j", "Lcom/oplus/aiunit/vision/sm5;", "state", "Lcom/heytap/health/video/depth/gl/a;", "k", "Lcom/heytap/health/video/depth/gl/a;", "programs", "Lcom/oplus/aiunit/vision/ye8;", "Lcom/heytap/health/video/depth/GlVideoOverlayManager;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ye8;", "glVideoOverlays", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/jvm/functions/Function0;", "applyStaticAspectFn", "Lcom/oplus/aiunit/vision/ym5;", "n", "Lcom/oplus/aiunit/vision/ym5;", "overlayTextures", "o", "recomputeAspectFn", TtmlNode.TAG_P, "resetPanZoomFn", "q", "discardPendingFrameFn", "Lcom/oplus/aiunit/vision/an5;", "r", "Lcom/oplus/aiunit/vision/an5;", "mainTrackHold", "Lcom/oplus/aiunit/vision/yn5;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/yn5;", "topStaticSprites", "Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;", "t", "Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;", "pipeline", "Lcom/oplus/aiunit/vision/um5;", "u", "Lcom/oplus/aiunit/vision/um5;", "exportCapture", "Lcom/oplus/aiunit/vision/mzd;", "v", "Lcom/oplus/aiunit/vision/mzd;", "overlayBlitTextures", "Lkotlin/Function1;", "w", "Lkotlin/jvm/functions/Function1;", "getOnSurfaceReady", "()Lkotlin/jvm/functions/Function1;", "y1", "(Lkotlin/jvm/functions/Function1;)V", "onSurfaceReady", "x", "getOnGlContextRecreated", "()Lkotlin/jvm/functions/Function0;", "v1", "onGlContextRecreated", "y", "getOnRingPreviewGeometryReady", "x1", "onRingPreviewGeometryReady", "z", "getOnOverlayPreviewReady", "w1", "onOverlayPreviewReady", "value", "k0", "()F", "setMaskThreshold", "maskThreshold", "j0", "setMaskSoftness", "maskSoftness", "i0", "setHasPresentedStageFrame", "hasPresentedStageFrame", "r0", "Q1", "userMaskEffectEnabled", "h0", "m1", "cutoutEnabled", "getDepthEffectEnabled", "n1", "getOutlineEffectEnabled", "z1", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "l0", "()Lcom/oplus/aiunit/vision/dxd;", "A1", "(Lcom/oplus/aiunit/vision/dxd;)V", "outlineParams", "isFusedStage", "q1", "getFusedLeftHalfBgMode", "p1", "fusedLeftHalfBgMode", "getUseSplitVideoSampling", "O1", "useSplitVideoSampling", "getUseStaticBgFgImages", "P1", "useStaticBgFgImages", "getStaticBgPortraitVideoMode", "K1", "staticBgPortraitVideoMode", "n0", "ringContentWidthPx", "m0", "ringContentHeightPx", "o0", "ringOffsetLeftPx", "p0", "ringOffsetTopPx", "x0", "isRingPreviewActive", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleVideoDepthGlRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleVideoDepthGlRenderer.kt\ncom/heytap/health/video/depth/SingleVideoDepthGlRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,882:1\n1#2:883\n*E\n"})
/* loaded from: classes10.dex */
public final class h implements qe8, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b host;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final sm5 state;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.video.depth.gl.a programs;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ye8 glVideoOverlays;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> applyStaticAspectFn;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ym5 overlayTextures;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> recomputeAspectFn;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> resetPanZoomFn;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> discardPendingFrameFn;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final an5 mainTrackHold;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final yn5 topStaticSprites;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final DepthPreviewDrawPipeline pipeline;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final um5 exportCapture;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public mzd overlayBlitTextures;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Surface, Unit> onSurfaceReady;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onGlContextRecreated;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onRingPreviewGeometryReady;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onOverlayPreviewReady;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0019\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000b¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/heytap/health/video/depth/h$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/Function0;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "j", "k", "n", TtmlNode.TAG_P, "holdFailed", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "o", CmcdData.STREAMING_FORMAT_HLS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        default boolean h() {
            return false;
        }

        void i(@NotNull Function0<Unit> block);

        default boolean j() {
            return false;
        }

        default boolean k() {
            return false;
        }

        default void l(boolean holdFailed) {
        }

        default boolean m() {
            return false;
        }

        default void n() {
        }

        default boolean o() {
            return false;
        }

        default boolean p() {
            return false;
        }
    }

    public h(@NotNull b host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        sm5 sm5Var = new sm5();
        this.state = sm5Var;
        com.heytap.health.video.depth.gl.a aVar = new com.heytap.health.video.depth.gl.a();
        this.programs = aVar;
        ye8 ye8Var = new ye8(new Function0() { // from class: com.oplus.aiunit.vision.zoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.s0(this.i);
            }
        });
        this.glVideoOverlays = ye8Var;
        this.applyStaticAspectFn = new Function0() { // from class: com.oplus.aiunit.vision.bpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.H();
            }
        };
        ym5 ym5Var = new ym5(sm5Var, aVar, new Function0() { // from class: com.oplus.aiunit.vision.cpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.P0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.dpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.Q0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.epi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.R0(this.i);
            }
        });
        this.overlayTextures = ym5Var;
        this.recomputeAspectFn = new Function0() { // from class: com.oplus.aiunit.vision.fpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.X0();
            }
        };
        this.resetPanZoomFn = new Function0() { // from class: com.oplus.aiunit.vision.gpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.e1();
            }
        };
        this.discardPendingFrameFn = new Function0() { // from class: com.oplus.aiunit.vision.hpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.f0();
            }
        };
        an5 an5Var = new an5(sm5Var, host, new Function0() { // from class: com.oplus.aiunit.vision.ipi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.E0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.jpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.F0(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.kpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.A0(this.i);
            }
        }, new Function3() { // from class: com.oplus.aiunit.vision.mpi
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return com.heytap.health.video.depth.h.B0(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }, new Function4() { // from class: com.oplus.aiunit.vision.npi
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return com.heytap.health.video.depth.h.C0(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.opi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.D0(this.i);
            }
        });
        this.mainTrackHold = an5Var;
        yn5 yn5Var = new yn5();
        this.topStaticSprites = yn5Var;
        DepthPreviewDrawPipeline depthPreviewDrawPipeline = new DepthPreviewDrawPipeline(sm5Var, aVar, ym5Var, an5Var, ye8Var, yn5Var, host);
        this.pipeline = depthPreviewDrawPipeline;
        this.exportCapture = new um5(sm5Var, depthPreviewDrawPipeline, ye8Var);
        this.applyStaticAspectFn = new Function0() { // from class: com.oplus.aiunit.vision.ppi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.y(this.i);
            }
        };
        this.recomputeAspectFn = new Function0() { // from class: com.oplus.aiunit.vision.qpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.z(this.i);
            }
        };
        this.resetPanZoomFn = new Function0() { // from class: com.oplus.aiunit.vision.rpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.A(this.i);
            }
        };
        this.discardPendingFrameFn = new Function0() { // from class: com.oplus.aiunit.vision.spi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.B(this.i);
            }
        };
        an5Var.x(new Function0() { // from class: com.oplus.aiunit.vision.tpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.C(this.i);
            }
        });
        an5Var.y(new Function4() { // from class: com.oplus.aiunit.vision.api
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return com.heytap.health.video.depth.h.D(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            }
        });
    }

    public static final Unit A(h hVar) {
        hVar.pipeline.f0();
        return Unit.INSTANCE;
    }

    public static final Unit A0(h hVar) {
        hVar.resetPanZoomFn.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit B(h hVar) {
        hVar.mainTrackHold.l();
        return Unit.INSTANCE;
    }

    public static final Unit B0(h hVar, int i, int i2, boolean z) {
        hVar.T1(i, i2, z);
        return Unit.INSTANCE;
    }

    public static final Unit C(h hVar) {
        hVar.pipeline.j();
        return Unit.INSTANCE;
    }

    public static final Unit C0(h hVar, int i, int i2, int i3, boolean z) {
        hVar.F(i, i2, i3, z);
        return Unit.INSTANCE;
    }

    public static final Unit D(h hVar, int i, int i2, int i3, int i4) {
        hVar.pipeline.r(i, i2, i3, i4);
        return Unit.INSTANCE;
    }

    public static final Unit D0(h hVar) {
        hVar.discardPendingFrameFn.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit E0(h hVar) {
        hVar.V1();
        return Unit.INSTANCE;
    }

    public static final Unit F0(h hVar) {
        hVar.recomputeAspectFn.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit H() {
        return Unit.INSTANCE;
    }

    public static final Unit O0(h hVar) {
        Function1<? super Surface, Unit> function1;
        Function0<Unit> function0 = hVar.onGlContextRecreated;
        if (function0 != null) {
            function0.invoke();
        }
        Surface surface = hVar.state.getSurface();
        if (surface != null && (function1 = hVar.onSurfaceReady) != null) {
            function1.invoke(surface);
        }
        return Unit.INSTANCE;
    }

    public static final Unit P0(h hVar) {
        hVar.host.a();
        return Unit.INSTANCE;
    }

    public static final Unit Q0(h hVar) {
        hVar.state.n1(true);
        return Unit.INSTANCE;
    }

    public static final Unit R0(h hVar) {
        hVar.applyStaticAspectFn.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit X0() {
        return Unit.INSTANCE;
    }

    public static final Unit e1() {
        return Unit.INSTANCE;
    }

    public static final Unit f0() {
        return Unit.INSTANCE;
    }

    public static final Unit s0(h hVar) {
        hVar.host.a();
        return Unit.INSTANCE;
    }

    public static final Unit y(h hVar) {
        hVar.pipeline.d();
        return Unit.INSTANCE;
    }

    public static final Unit z(h hVar) {
        hVar.pipeline.Z();
        return Unit.INSTANCE;
    }

    public final void A1(@NotNull OutlineMaskParams value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.state.getOutlineParams(), value)) {
            return;
        }
        this.state.M1(value);
        tho.d("SingleVideoDepthGlRenderer", "fact outlineParams thicknessPx=" + value.getThicknessPx() + " threshold=" + value.getThreshold() + " softness=" + value.getSoftness());
    }

    public final void B1(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.state.f2(spec);
        N0();
    }

    public final void C1(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.state.S2(policy);
        if (this.state.getUserTextureWindowLocked()) {
            this.pipeline.g0();
        }
        this.state.n1(true);
    }

    public final void D1(boolean required) {
        this.state.g2(required);
        this.state.i1(!required);
    }

    @Nullable
    public final Surface E(long overlayId, @NotNull GlOverlayVideoKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return this.glVideoOverlays.p(overlayId, kind);
    }

    public final void E1(boolean required) {
        this.state.h2(required);
        this.state.N1(!required);
    }

    public final void F(int bufferWidth, int bufferHeight, int rotationDegrees, boolean portraitSource) {
        if (bufferWidth <= 0 || bufferHeight <= 0) {
            return;
        }
        int i = ((rotationDegrees % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        if (portraitSource && u0()) {
            this.state.d2(bufferWidth);
            this.state.c2(bufferHeight);
            this.state.e2(i);
            this.state.J1(bufferWidth / 2);
            this.state.I1(bufferHeight);
            this.state.K1(i);
            return;
        }
        if (portraitSource) {
            R1(true, bufferWidth, bufferHeight, i);
            return;
        }
        if (!u0()) {
            R1(false, bufferWidth, bufferHeight, i);
            return;
        }
        this.state.d2(bufferWidth);
        this.state.c2(bufferHeight);
        this.state.e2(i);
        this.state.J1(bufferWidth / 2);
        this.state.I1(bufferHeight);
        this.state.K1(i);
    }

    public final void F1(boolean required) {
        this.state.i2(required);
    }

    public final void G(boolean depthEffectEnabled, boolean splitSampling, int width, int height, int rotationDegrees, boolean resetPanZoom) {
        this.mainTrackHold.b(depthEffectEnabled, splitSampling, width, height, rotationDegrees, resetPanZoom);
    }

    public final void G0() {
        this.state.i1(true);
        this.state.g2(false);
    }

    public final void G1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.h(bitmap, alpha);
    }

    public final void H0() {
        this.state.n1(true);
    }

    public final void H1(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        this.state.j2(ringPreviewParams);
        this.state.G1(maskOutsideVideoAlpha);
        this.pipeline.a0();
        this.overlayTextures.i(foregroundMask, backgroundMask);
        this.pipeline.m0(backgroundMask);
        this.pipeline.b0();
        this.state.n1(true);
        N0();
    }

    public final void I() {
        this.pipeline.d();
    }

    public final void I0() {
        this.state.n1(true);
    }

    public final void I1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.j(bitmap, alpha);
    }

    public final void J(@NotNull TextureWindowState target, boolean resetFirst) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (resetFirst) {
            this.state.C1(1.0f);
            this.state.P1(0.0f);
            this.state.Q1(0.0f);
            this.state.I2(false);
            DepthPreviewDrawPipeline.o0(this.pipeline, false, 1, null);
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(target.getVisibleWidth(), 0.05f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(target.getVisibleHeight(), 0.05f);
        if (this.state.getViewAspect() > 0.0f && this.state.getContentAspect() > 0.0f) {
            ak1 ak1Var = ak1.a;
            RectF maskLimitRectNorm = ak1Var.k(this.state) ? this.state.getMaskLimitRectNorm() : null;
            sm5 sm5Var = this.state;
            sm5Var.C1(ak1Var.i(sm5Var.getViewAspect(), this.state.getContentAspect(), fCoerceAtLeast, fCoerceAtLeast2, maskLimitRectNorm, this.state.getWindowPolicy().f(), this.state.getWindowPolicy().e()));
        }
        this.state.R2(fCoerceAtLeast);
        this.state.Q2(fCoerceAtLeast2);
        this.state.P1(target.getPanX());
        this.state.Q1(target.getPanY());
        this.state.I2(true);
        this.state.R1(false);
        this.pipeline.n();
    }

    public final void J0() {
        this.glVideoOverlays.w();
        this.state.D1(false);
    }

    public final void J1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.k(bitmap, alpha);
    }

    public final boolean K() {
        return this.glVideoOverlays.e();
    }

    public final void K0() {
        this.state.N1(true);
        Function0<Unit> function0 = this.onOverlayPreviewReady;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void K1(boolean z) {
        this.state.s2(z);
    }

    public final boolean L() {
        return this.glVideoOverlays.f();
    }

    public final void L0() {
        this.exportCapture.p();
    }

    public final void L1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.l(bitmap, alpha);
    }

    public final boolean M() {
        return this.glVideoOverlays.g();
    }

    public final void M0(long overlayId) {
        this.glVideoOverlays.y(overlayId);
    }

    public final void M1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.m(bitmap, alpha);
    }

    public final boolean N() {
        return this.mainTrackHold.d();
    }

    public final void N0() {
        Function0<Unit> function0;
        if (!q4h.a.b(this.state) || (function0 = this.onRingPreviewGeometryReady) == null) {
            return;
        }
        function0.invoke();
    }

    public final void N1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.n(bitmap, alpha);
    }

    public final void O() {
        this.mainTrackHold.e();
    }

    public final void O1(boolean z) {
        this.state.F2(z);
    }

    @Nullable
    public final Bitmap P(int outWidth, int outHeight) {
        return this.exportCapture.b(outWidth, outHeight);
    }

    public final void P1(boolean z) {
        this.state.G2(z);
    }

    @Nullable
    public final Bitmap Q(int outWidth, int outHeight) {
        return this.exportCapture.c(outWidth, outHeight);
    }

    public final void Q1(boolean z) {
        if (this.state.getUserMaskEffectEnabled() == z) {
            return;
        }
        this.state.H2(z);
        this.pipeline.b0();
        this.state.n1(true);
    }

    @Nullable
    public final Bitmap R(int outWidth, int outHeight) {
        return this.exportCapture.d(outWidth, outHeight);
    }

    public final void R1(boolean portraitSource, int width, int height, int rotationDegrees) {
        if (width <= 0 || height <= 0) {
            return;
        }
        int i = ((rotationDegrees % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        if (portraitSource) {
            this.state.d2(width);
            this.state.c2(height);
            this.state.e2(i);
        } else {
            this.state.J1(width);
            this.state.I1(height);
            this.state.K1(i);
        }
    }

    @Nullable
    public final Bitmap S(int outWidth, int outHeight) {
        return this.exportCapture.e(outWidth, outHeight);
    }

    public final int S0() {
        return this.glVideoOverlays.getPresentDrawGeneration();
    }

    public final void S1(int rotationDegrees) {
        this.state.L2(((rotationDegrees % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE);
    }

    @Nullable
    public final Bitmap T(int outWidth, int outHeight) {
        return this.exportCapture.f(outWidth, outHeight);
    }

    public final void T0(float dxNormalized, float dyNormalized) {
        sm5 sm5Var = this.state;
        sm5Var.P1(sm5Var.getPanX() - (dxNormalized * this.state.getVisibleWidth()));
        sm5 sm5Var2 = this.state;
        sm5Var2.Q1(sm5Var2.getPanY() - (dyNormalized * this.state.getVisibleHeight()));
        this.pipeline.n();
        this.state.n1(true);
    }

    public final void T1(int width, int height, boolean force) {
        boolean z = true;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (iCoerceAtLeast == this.state.getVideoBufferWidth() && iCoerceAtLeast2 == this.state.getVideoBufferHeight()) {
            z = false;
        }
        if (force || z) {
            this.state.K2(iCoerceAtLeast);
            this.state.J2(iCoerceAtLeast2);
            SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(iCoerceAtLeast, iCoerceAtLeast2);
            }
            if (z || force) {
                this.mainTrackHold.m();
            }
        }
    }

    @Nullable
    public final Bitmap U(int outWidth, int outHeight) {
        return this.exportCapture.g(outWidth, outHeight);
    }

    public final void U0() {
        this.glVideoOverlays.z();
    }

    public final void U1(@NotNull List<un5> sprites) {
        Intrinsics.checkNotNullParameter(sprites, "sprites");
        this.topStaticSprites.m(sprites);
    }

    @Nullable
    public final Bitmap V(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, int outWidth, int outHeight, @NotNull List<OverlayBlit> blits, boolean portraitIncludesDepthBase, boolean backgroundIsFullComposite) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        mzd mzdVar = this.overlayBlitTextures;
        if (mzdVar == null) {
            return null;
        }
        return this.exportCapture.h(track, base, outWidth, outHeight, blits, mzdVar, portraitIncludesDepthBase, backgroundIsFullComposite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(@NotNull Context context, @NotNull List<OverlayBlit> blits) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blits, "blits");
        mzd mzdVar = this.overlayBlitTextures;
        if (mzdVar == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            mzdVar = new mzd(applicationContext, null, 2, 0 == true ? 1 : 0);
            this.overlayBlitTextures = mzdVar;
        }
        mzdVar.s(blits);
    }

    public final void V1() {
        this.glVideoOverlays.D(false);
    }

    public final void W() {
        this.state.g2(false);
        this.state.i1(true);
    }

    @Nullable
    public final Surface W0() {
        Surface standbySurface;
        SurfaceTexture standbySurfaceTexture = this.state.getStandbySurfaceTexture();
        if (standbySurfaceTexture == null || (standbySurface = this.state.getStandbySurface()) == null) {
            return null;
        }
        SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
        Surface surface = this.state.getSurface();
        int videoTextureId = this.state.getVideoTextureId();
        boolean standbyFrameAvailable = this.state.getStandbyFrameAvailable();
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
        if (videoTextureId != 0) {
            GLES20.glDeleteTextures(1, new int[]{videoTextureId}, 0);
        }
        standbySurfaceTexture.setOnFrameAvailableListener(this);
        this.state.A2(standbySurfaceTexture);
        this.state.z2(standbySurface);
        sm5 sm5Var = this.state;
        sm5Var.M2(sm5Var.getStandbyVideoTextureId());
        this.state.o2(null);
        this.state.n2(null);
        this.state.p2(0);
        this.state.m2(false);
        this.state.getFrameAvailable().set(standbyFrameAvailable);
        this.state.D1(false);
        return standbySurface;
    }

    public final void W1(float contentAspect) {
        if (contentAspect <= 0.0f) {
            return;
        }
        this.state.m1(contentAspect);
        DepthPreviewDrawPipeline.o0(this.pipeline, false, 1, null);
    }

    public final void X() {
        this.glVideoOverlays.i();
    }

    public final void Y() {
        this.exportCapture.i();
    }

    public final void Y0() {
        this.pipeline.Z();
    }

    public final void Z() {
        this.glVideoOverlays.j();
    }

    public final void Z0() {
        this.pipeline.b0();
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void a() {
        this.pipeline.U();
    }

    public final void a0(int renderWidth, int renderHeight, int outWidth, int outHeight) {
        this.exportCapture.k(renderWidth, renderHeight, outWidth, outHeight);
    }

    public final void a1() {
        this.overlayTextures.f();
        this.topStaticSprites.l();
        d1();
        SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        Surface surface = this.state.getSurface();
        if (surface != null) {
            surface.release();
        }
        this.state.z2(null);
        SurfaceTexture surfaceTexture2 = this.state.getSurfaceTexture();
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.state.A2(null);
        e0(this.state.getVideoTextureId());
        this.state.M2(0);
        e0(this.state.getUnderVideoOverlayTextureId());
        this.state.E2(0);
        e0(this.state.getSlotBackOverlayTextureId());
        this.state.l2(0);
        e0(this.state.getOverlayTextureId());
        this.state.O1(0);
        e0(this.state.getTopOverlayTextureId());
        this.state.C2(0);
        e0(this.state.getStaticBgTextureId());
        this.state.t2(0);
        e0(this.state.getStaticFgTextureId());
        this.state.w2(0);
        e0(this.state.getStaticPlateTextureId());
        this.state.y2(0);
        e0(this.state.getFgMaskTextureId());
        this.state.z1(0);
        e0(this.state.getBgMaskTextureId());
        this.state.g1(0);
        this.state.E1(null);
        Bitmap bgMaskBitmapForLimitRect = this.state.getBgMaskBitmapForLimitRect();
        if (bgMaskBitmapForLimitRect != null) {
            bgMaskBitmapForLimitRect.recycle();
        }
        this.state.f1(null);
        e0(this.state.getPlaceholderMaskTextureId());
        this.state.b2(0);
        this.glVideoOverlays.G(0);
        this.programs.T0();
        c1();
        this.exportCapture.t();
        this.mainTrackHold.w();
        this.pipeline.e0();
        this.glVideoOverlays.A();
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void b() {
        this.exportCapture.a();
        this.glVideoOverlays.d();
        this.topStaticSprites.e();
        Bitmap pendingTopBitmap = this.state.getPendingTopBitmap();
        if (pendingTopBitmap != null && !pendingTopBitmap.isRecycled()) {
            pendingTopBitmap.recycle();
        }
        this.state.Z1(null);
        this.state.C2(0);
        this.state.E2(0);
        this.state.l2(0);
        this.state.O1(0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        this.programs.S0();
        Matrix.setIdentityM(this.state.getIdentityTexMatrix(), 0);
        sm5 sm5Var = this.state;
        wm5 wm5Var = wm5.a;
        sm5Var.M2(wm5Var.b());
        this.state.b2(wm5Var.e());
        this.glVideoOverlays.G(this.state.getPlaceholderMaskTextureId());
        s1(TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG);
        l1("#00FF00");
        d0(this.state.getVideoTextureId());
        this.glVideoOverlays.t();
        V1();
        this.overlayTextures.a();
        this.pipeline.b0();
        this.host.i(new Function0() { // from class: com.oplus.aiunit.vision.lpi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.video.depth.h.O0(this.i);
            }
        });
    }

    public final boolean b0() {
        return this.glVideoOverlays.k();
    }

    public final void b1(long overlayId) {
        this.glVideoOverlays.B(overlayId);
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void c(int width, int height) {
        tho.d("SingleVideoDepthGlRenderer", "onSurfaceChanged");
        this.pipeline.V(width, height);
    }

    public final boolean c0() {
        return this.exportCapture.l();
    }

    public final void c1() {
        mzd mzdVar = this.overlayBlitTextures;
        if (mzdVar != null) {
            mzdVar.u();
        }
        this.overlayBlitTextures = null;
    }

    public final void d0(int texId) {
        SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture surfaceTexture2 = this.state.getSurfaceTexture();
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        sm5 sm5Var = this.state;
        SurfaceTexture surfaceTexture3 = new SurfaceTexture(texId);
        surfaceTexture3.setOnFrameAvailableListener(this);
        surfaceTexture3.getTransformMatrix(this.state.getTexMatrix());
        sm5Var.A2(surfaceTexture3);
        Surface surface = this.state.getSurface();
        if (surface != null) {
            surface.release();
        }
        this.state.z2(new Surface(this.state.getSurfaceTexture()));
    }

    public final void d1() {
        SurfaceTexture standbySurfaceTexture = this.state.getStandbySurfaceTexture();
        if (standbySurfaceTexture != null) {
            standbySurfaceTexture.setOnFrameAvailableListener(null);
        }
        SurfaceTexture standbySurfaceTexture2 = this.state.getStandbySurfaceTexture();
        if (standbySurfaceTexture2 != null) {
            standbySurfaceTexture2.release();
        }
        Surface standbySurface = this.state.getStandbySurface();
        if (standbySurface != null) {
            standbySurface.release();
        }
        this.state.o2(null);
        this.state.n2(null);
        this.state.p2(0);
        this.state.m2(false);
    }

    public final void e0(int id) {
        if (id != 0) {
            GLES20.glDeleteTextures(1, new int[]{id}, 0);
        }
    }

    public final void f1() {
        this.pipeline.f0();
    }

    public final void g0() {
        this.mainTrackHold.l();
    }

    public final void g1() {
        this.state.D1(false);
    }

    public final boolean h0() {
        return this.state.getCutoutEnabled();
    }

    public final void h1() {
        this.state.D1(false);
        this.state.w1(0);
        this.state.u1(0);
        g0();
    }

    public final boolean i0() {
        return this.state.getHasPresentedStageFrame();
    }

    public final void i1() {
        boolean zF = this.mainTrackHold.f();
        boolean z = this.state.getVideoBufferWidth() > 0 && this.state.getVideoBufferHeight() > 0;
        boolean z2 = this.state.getVideoTextureId() != 0;
        if (!this.state.getUseStaticBgFgImages() && z && z2 && !q4h.a.c(this.state)) {
            this.state.D1(true);
        }
        if (ml0.n()) {
            tho.d("SingleVideoDepthGlRenderer", "fact resumeStagePresentationAfterOverlaySync clearedDefer=" + zF + " presented=" + this.state.getHasPresentedStageFrame() + " buf=" + this.state.getVideoBufferWidth() + "x" + this.state.getVideoBufferHeight() + " tex=" + z2 + " hybrid=" + this.state.getStaticBgPortraitVideoMode() + " depth=" + this.state.getDepthEffectEnabled() + " outline=" + this.state.getOutlineEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " (gate≠pixels)");
        }
    }

    public final float j0() {
        return this.state.getMaskSoftness();
    }

    public final void j1(float scaleFactor) {
        if (scaleFactor <= 0.0f) {
            return;
        }
        PreviewWindowPolicy windowPolicy = this.state.getWindowPolicy();
        if (windowPolicy.getApplyMaskLimit()) {
            sm5 sm5Var = this.state;
            sm5Var.C1(RangesKt.coerceIn(sm5Var.getGlobalZoom() * scaleFactor, windowPolicy.f(), windowPolicy.e()));
            this.pipeline.n0(true);
            this.state.n1(true);
            return;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getVisibleWidth(), 0.05f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.state.getVisibleHeight(), 0.05f);
        float scalePivotU = (((this.state.getScalePivotU() - 0.5f) - this.state.getPanX()) / fCoerceAtLeast) + 0.5f;
        float scalePivotV = (((this.state.getScalePivotV() - 0.5f) - this.state.getPanY()) / fCoerceAtLeast2) + 0.5f;
        this.state.C1(RangesKt.coerceIn(RangesKt.coerceAtLeast(this.state.getGlobalZoom(), 0.001f) * scaleFactor, windowPolicy.f(), windowPolicy.e()));
        Pair<Float, Float> pairG = ak1.a.g(this.state.getViewAspect(), this.state.getContentAspect(), this.state.getGlobalZoom(), windowPolicy.f());
        float fFloatValue = pairG.component1().floatValue();
        float fFloatValue2 = pairG.component2().floatValue();
        this.state.R2(fFloatValue);
        this.state.Q2(fFloatValue2);
        sm5 sm5Var2 = this.state;
        sm5Var2.P1((sm5Var2.getScalePivotU() - 0.5f) - ((scalePivotU - 0.5f) * fFloatValue));
        sm5 sm5Var3 = this.state;
        sm5Var3.Q1((sm5Var3.getScalePivotV() - 0.5f) - ((scalePivotV - 0.5f) * fFloatValue2));
        this.state.I2(true);
        this.state.R1(false);
        this.pipeline.n();
        this.state.n1(true);
    }

    public final float k0() {
        return this.state.getMaskThreshold();
    }

    public final void k1(boolean deferStaticOverlays) {
        this.state.j1(deferStaticOverlays);
    }

    @NotNull
    public final OutlineMaskParams l0() {
        return this.state.getOutlineParams();
    }

    public final void l1(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        float[] fArrJ = wm5.a.j(color);
        this.state.getCutoutColorRgb()[0] = fArrJ[0];
        this.state.getCutoutColorRgb()[1] = fArrJ[1];
        this.state.getCutoutColorRgb()[2] = fArrJ[2];
        this.state.n1(true);
    }

    public final int m0() {
        return this.state.getContentHeightPx();
    }

    public final void m1(boolean z) {
        this.state.q1(z);
    }

    public final int n0() {
        return this.state.getContentWidthPx();
    }

    public final void n1(boolean z) {
        this.state.x1(z);
    }

    public final float o0() {
        return this.state.getBRingOffsetLeftPx();
    }

    public final void o1(@NotNull Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        this.glVideoOverlays.F(onReady);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        this.state.getFrameAvailable().set(true);
        this.state.n1(true);
        this.host.a();
    }

    public final float p0() {
        return this.state.getBRingOffsetTopPx();
    }

    public final void p1(boolean z) {
        this.state.A1(z);
    }

    @NotNull
    public final TextureWindowState q0() {
        return new TextureWindowState(this.state.getVisibleWidth(), this.state.getVisibleHeight(), this.state.getPanX(), this.state.getPanY());
    }

    public final void q1(boolean z) {
        this.state.B1(z);
    }

    public final boolean r0() {
        return this.state.getUserMaskEffectEnabled();
    }

    public final void r1(@NotNull List<ye8.SlotState> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.glVideoOverlays.H(states);
    }

    public final void s1(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        float[] fArrJ = wm5.a.j(color);
        this.state.getMaskOutsideColorRgb()[0] = fArrJ[0];
        this.state.getMaskOutsideColorRgb()[1] = fArrJ[1];
        this.state.getMaskOutsideColorRgb()[2] = fArrJ[2];
    }

    public final boolean t0() {
        return this.glVideoOverlays.s();
    }

    public final void t1(boolean enabled) {
        this.state.F1(enabled);
        this.state.n1(true);
    }

    public final boolean u0() {
        if (!this.state.getOutlineEffectEnabled() || this.state.getDepthEffectEnabled()) {
            return false;
        }
        return (this.host.h() || this.state.getIsFusedStage()) && !this.state.getUseStaticBgFgImages();
    }

    public final void u1(@Nullable Bitmap bitmap, float alpha) {
        this.overlayTextures.g(bitmap, alpha);
    }

    public final boolean v0() {
        return this.glVideoOverlays.getExportSeekGateActive();
    }

    public final void v1(@Nullable Function0<Unit> function0) {
        this.onGlContextRecreated = function0;
    }

    public final boolean w0() {
        return q4h.a.a(this.state);
    }

    public final void w1(@Nullable Function0<Unit> function0) {
        this.onOverlayPreviewReady = function0;
    }

    public final boolean x0() {
        return this.pipeline.S();
    }

    public final void x1(@Nullable Function0<Unit> function0) {
        this.onRingPreviewGeometryReady = function0;
    }

    public final boolean y0() {
        return q4h.a.b(this.state);
    }

    public final void y1(@Nullable Function1<? super Surface, Unit> function1) {
        this.onSurfaceReady = function1;
    }

    public final boolean z0() {
        return this.mainTrackHold.u();
    }

    public final void z1(boolean z) {
        this.state.L1(z);
    }
}
