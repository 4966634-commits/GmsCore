package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.depth.h;
import com.heytap.health.video.internal.export.ExportDepthSplitLayout;
import com.heytap.health.video.internal.export.b;
import com.heytap.health.video.render.GlTexturePreviewView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.OverlayBlit;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PortraitOverlayFrames;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.un5;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.ye8;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 \u009b\u00022\u00020\u0001:\u0001\rB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b-\u0010,J!\u0010.\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b.\u0010,J!\u0010/\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b/\u0010,J\u001b\u00103\u001a\u00020\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020100¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108J!\u0010:\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b:\u0010,J!\u0010;\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b;\u0010,J!\u0010<\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010*\u001a\u00020 ¢\u0006\u0004\b<\u0010,J\u001f\u0010@\u001a\u00020\f2\u0010\u0010?\u001a\f\u0012\b\u0012\u00060=j\u0002`>00¢\u0006\u0004\b@\u00104J3\u0010F\u001a\u00020\f2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C2\u0014\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u00020\f2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u000205¢\u0006\u0004\bK\u00108J\u0015\u0010L\u001a\u00020\f2\u0006\u0010J\u001a\u000205¢\u0006\u0004\bL\u00108J\u0015\u0010M\u001a\u00020\f2\u0006\u0010J\u001a\u000205¢\u0006\u0004\bM\u00108J\u0015\u0010O\u001a\u00020\f2\u0006\u0010N\u001a\u000205¢\u0006\u0004\bO\u00108J\r\u0010P\u001a\u00020\f¢\u0006\u0004\bP\u0010\u000eJ\r\u0010Q\u001a\u00020\f¢\u0006\u0004\bQ\u0010\u000eJ\r\u0010R\u001a\u00020\f¢\u0006\u0004\bR\u0010\u000eJ\r\u0010S\u001a\u000205¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u000205¢\u0006\u0004\bU\u0010TJ7\u0010[\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010\b2\b\u0010W\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010X2\b\b\u0002\u0010Z\u001a\u00020 ¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020\f¢\u0006\u0004\b]\u0010\u000eJ\u0015\u0010^\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\b^\u00108J\r\u0010_\u001a\u000205¢\u0006\u0004\b_\u0010TJ\u0015\u0010`\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\b`\u00108J\r\u0010a\u001a\u000205¢\u0006\u0004\ba\u0010TJ\u0015\u0010d\u001a\u00020\f2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020b¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\bh\u00108J\u001f\u0010j\u001a\u00020\f2\u0006\u00106\u001a\u0002052\b\b\u0002\u0010i\u001a\u000205¢\u0006\u0004\bj\u0010kJ\u0015\u0010n\u001a\u00020\f2\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020l¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\f2\u0006\u00106\u001a\u0002052\b\b\u0002\u0010i\u001a\u000205¢\u0006\u0004\br\u0010kJ\u0015\u0010s\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0004\bs\u00108JG\u0010y\u001a\u00020\f2\u0006\u0010t\u001a\u0002052\u0006\u0010u\u001a\u0002052\u0006\u0010v\u001a\u00020&2\u0006\u0010w\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010x\u001a\u0002052\b\b\u0002\u0010i\u001a\u000205¢\u0006\u0004\by\u0010zJ?\u0010{\u001a\u00020\f2\u0006\u0010t\u001a\u0002052\u0006\u0010u\u001a\u0002052\u0006\u0010v\u001a\u00020&2\u0006\u0010w\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010x\u001a\u000205H\u0000¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u0002052\b\b\u0002\u0010i\u001a\u000205¢\u0006\u0004\b}\u0010~J\r\u0010\u007f\u001a\u00020\f¢\u0006\u0004\b\u007f\u0010\u000eJ\u000f\u0010\u0080\u0001\u001a\u000205¢\u0006\u0005\b\u0080\u0001\u0010TJ\u000f\u0010\u0081\u0001\u001a\u000205¢\u0006\u0005\b\u0081\u0001\u0010TJ\u000f\u0010\u0082\u0001\u001a\u000205¢\u0006\u0005\b\u0082\u0001\u0010TJ\u000f\u0010\u0083\u0001\u001a\u00020\f¢\u0006\u0005\b\u0083\u0001\u0010\u000eJ\u000f\u0010\u0084\u0001\u001a\u000205¢\u0006\u0005\b\u0084\u0001\u0010TJ\u0010\u0010\u0085\u0001\u001a\u00020&¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020\f¢\u0006\u0005\b\u0087\u0001\u0010\u000eJ\u000f\u0010\u0088\u0001\u001a\u00020\f¢\u0006\u0005\b\u0088\u0001\u0010\u000eJ\u000f\u0010\u0089\u0001\u001a\u00020\f¢\u0006\u0005\b\u0089\u0001\u0010\u000eJ\u000f\u0010\u008a\u0001\u001a\u00020\f¢\u0006\u0005\b\u008a\u0001\u0010\u000eJ\u000f\u0010\u008b\u0001\u001a\u000205¢\u0006\u0005\b\u008b\u0001\u0010TJ\u000f\u0010\u008c\u0001\u001a\u00020\f¢\u0006\u0005\b\u008c\u0001\u0010\u000eJ\u000f\u0010\u008d\u0001\u001a\u00020\f¢\u0006\u0005\b\u008d\u0001\u0010\u000eJ\u000f\u0010\u008e\u0001\u001a\u000205¢\u0006\u0005\b\u008e\u0001\u0010TJ\u000f\u0010\u008f\u0001\u001a\u000205¢\u0006\u0005\b\u008f\u0001\u0010TJ\u000f\u0010\u0090\u0001\u001a\u00020\f¢\u0006\u0005\b\u0090\u0001\u0010\u000eJ\"\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00102\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020C¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0017\u0010\u0093\u0001\u001a\u00020\f2\u0006\u0010B\u001a\u00020A¢\u0006\u0005\b\u0093\u0001\u0010IJ\u001c\u0010\u0095\u0001\u001a\u0002052\u0007\u0010\u0094\u0001\u001a\u00020AH\u0086@¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001JQ\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010\u0097\u0001\u001a\u00020&2\u0007\u0010\u0098\u0001\u001a\u00020&2\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\u0007\u0010\u009d\u0001\u001a\u0002052\t\b\u0002\u0010\u009e\u0001\u001a\u000205H\u0000¢\u0006\u0006\b \u0001\u0010¡\u0001J\u000f\u0010¢\u0001\u001a\u00020\f¢\u0006\u0005\b¢\u0001\u0010\u000eJ\u0011\u0010£\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b£\u0001\u0010\u000eJ\u0011\u0010¤\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b¤\u0001\u0010\u000eJ\"\u0010§\u0001\u001a\u00020\f2\u0007\u0010¥\u0001\u001a\u00020 2\u0007\u0010¦\u0001\u001a\u00020 ¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0018\u0010ª\u0001\u001a\u00020\f2\u0007\u0010©\u0001\u001a\u00020 ¢\u0006\u0005\bª\u0001\u0010%J\u001a\u0010\u00ad\u0001\u001a\u00020\f2\b\u0010¬\u0001\u001a\u00030«\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0018\u0010°\u0001\u001a\u00020\f2\u0007\u0010¯\u0001\u001a\u00020b¢\u0006\u0005\b°\u0001\u0010eJ\u0017\u0010±\u0001\u001a\u00020\f2\u0006\u00106\u001a\u000205¢\u0006\u0005\b±\u0001\u00108J\u000f\u0010²\u0001\u001a\u00020b¢\u0006\u0005\b²\u0001\u0010gJ\u0011\u0010´\u0001\u001a\u00030³\u0001¢\u0006\u0006\b´\u0001\u0010µ\u0001J#\u0010¸\u0001\u001a\u00020\f2\b\u0010¶\u0001\u001a\u00030³\u00012\u0007\u0010·\u0001\u001a\u000205¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u000f\u0010º\u0001\u001a\u00020\f¢\u0006\u0005\bº\u0001\u0010\u000eJl\u0010¾\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010\u0097\u0001\u001a\u00020&2\u0007\u0010\u0098\u0001\u001a\u00020&2\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00012\t\b\u0002\u0010\u009d\u0001\u001a\u0002052\t\b\u0002\u0010»\u0001\u001a\u0002052\t\b\u0002\u0010\u009e\u0001\u001a\u0002052\f\b\u0002\u0010½\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001J!\u0010Â\u0001\u001a\u00020\f2\u000e\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u000100H\u0000¢\u0006\u0005\bÂ\u0001\u00104J6\u0010Å\u0001\u001a\u00020\f2\u0007\u0010Ã\u0001\u001a\u00020&2\u0007\u0010Ä\u0001\u001a\u00020&2\u0007\u0010\u0097\u0001\u001a\u00020&2\u0007\u0010\u0098\u0001\u001a\u00020&H\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0011\u0010Ç\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\bÇ\u0001\u0010\u000eJ^\u0010Î\u0001\u001a\u0004\u0018\u00010\b2\b\u0010É\u0001\u001a\u00030È\u00012\n\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00012\u0007\u0010\u0097\u0001\u001a\u00020&2\u0007\u0010\u0098\u0001\u001a\u00020&2\u000e\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u0001002\u0007\u0010Ì\u0001\u001a\u0002052\u0007\u0010Í\u0001\u001a\u000205H\u0000¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u0011\u0010Ð\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\bÐ\u0001\u0010\u000eR\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R0\u0010Ú\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0005\bÙ\u0001\u0010\u0016R0\u0010Þ\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÛ\u0001\u0010Ö\u0001\u001a\u0006\bÜ\u0001\u0010Ø\u0001\"\u0005\bÝ\u0001\u0010\u0016R0\u0010â\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bß\u0001\u0010Ö\u0001\u001a\u0006\bà\u0001\u0010Ø\u0001\"\u0005\bá\u0001\u0010\u0016R0\u0010æ\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bã\u0001\u0010Ö\u0001\u001a\u0006\bä\u0001\u0010Ø\u0001\"\u0005\bå\u0001\u0010\u0016R0\u0010ê\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010Ö\u0001\u001a\u0006\bè\u0001\u0010Ø\u0001\"\u0005\bé\u0001\u0010\u0016RH\u0010ó\u0001\u001a\"\u0012\u0016\u0012\u001405¢\u0006\u000f\bë\u0001\u0012\n\bì\u0001\u0012\u0005\b\b(í\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0005\bò\u0001\u0010\u0013R0\u0010÷\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010Ö\u0001\u001a\u0006\bõ\u0001\u0010Ø\u0001\"\u0005\bö\u0001\u0010\u0016R0\u0010û\u0001\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bø\u0001\u0010Ö\u0001\u001a\u0006\bù\u0001\u0010Ø\u0001\"\u0005\bú\u0001\u0010\u0016R0\u0010ÿ\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bü\u0001\u0010Ö\u0001\u001a\u0006\bý\u0001\u0010Ø\u0001\"\u0005\bþ\u0001\u0010\u0016R0\u0010\u0083\u0002\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0080\u0002\u0010Ö\u0001\u001a\u0006\b\u0081\u0002\u0010Ø\u0001\"\u0005\b\u0082\u0002\u0010\u0016R\u0019\u0010\u0086\u0002\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0019\u0010\u0088\u0002\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0085\u0002R\u0018\u0010\u008c\u0002\u001a\u00030\u0089\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0014\u0010\u008e\u0002\u001a\u00020&8F¢\u0006\b\u001a\u0006\b\u008d\u0002\u0010\u0086\u0001R\u0014\u0010\u0090\u0002\u001a\u00020&8F¢\u0006\b\u001a\u0006\b\u008f\u0002\u0010\u0086\u0001R\u0014\u0010\u0093\u0002\u001a\u00020 8F¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0014\u0010\u0095\u0002\u001a\u00020 8F¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010\u0092\u0002R\u0013\u0010\u0097\u0002\u001a\u0002058F¢\u0006\u0007\u001a\u0005\b\u0096\u0002\u0010TR(\u0010\u0099\u0002\u001a\u0002052\u0007\u0010\u0098\u0002\u001a\u0002058F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0002\u0010T\"\u0005\b\u009a\u0002\u00108¨\u0006\u009c\u0002"}, d2 = {"Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "Lcom/heytap/health/video/render/GlTexturePreviewView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Bitmap;", "bitmap", "Q1", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/Function1;", "Landroid/view/Surface;", "listener", "setOnSurfaceReadyListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setOnGlContextRecreatedListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnSurfaceDestroyedListener", "E2", "()Landroid/view/Surface;", "N2", "Lcom/oplus/aiunit/vision/hpe;", "spec", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "Lkotlin/Pair;", "", "getMaskEdge", "()Lkotlin/Pair;", "contentAspect", "setPortraitContentAspect", "(F)V", "", "rotationDegrees", "setVideoRotationDegrees", "(I)V", "alpha", "k3", "(Landroid/graphics/Bitmap;F)V", "L3", "w3", "I3", "", "Lcom/oplus/aiunit/vision/un5;", "sprites", "setTopStaticSprites", "(Ljava/util/List;)V", "", "enabled", "setUseStaticBgFgImages", "(Z)V", "setStaticBgPortraitVideoMode", "B3", "D3", "G3", "Lcom/oplus/aiunit/vision/ye8$a;", "Lcom/heytap/health/video/depth/GlVideoOverlaySlotState;", "states", "setGlVideoOverlayStates", "", "overlayId", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "onSurface", "c1", "(JLcom/heytap/health/video/depth/GlOverlayVideoKind;Lkotlin/jvm/functions/Function1;)V", "I2", "(J)V", "required", "setRequireRingBeforePresent", "setRequireOverlayBeforePresent", "setRequireColdStartCompositeBeforePresent", "deferStaticOverlays", "setColdStartDeferStaticOverlays", "n2", "K1", "t2", "h2", "()Z", "j2", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "y3", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "G2", "setUserMaskEffectEnabled", "m2", "setCutoutEnabled", "g2", "", "colorHex", "setCutoutColor", "(Ljava/lang/String;)V", "getCutoutColor", "()Ljava/lang/String;", "setDepthEffectEnabled", "blocking", "m3", "(ZZ)V", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "setOutlineParams", "(Lcom/oplus/aiunit/vision/dxd;)V", "getOutlineParams", "()Lcom/oplus/aiunit/vision/dxd;", "e3", "setUseSplitVideoSampling", "depthEffectEnabled", "splitSampling", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "resetPanZoom", "h1", "(ZZIIIZZ)V", "m1", "(ZZIIIZ)V", "y1", "(Z)Z", "C1", "k2", "e2", "c2", "T1", "r1", "x2", "()I", "X1", "U2", "W2", "S2", "V1", "p2", "r2", "p1", "t1", "O1", "f1", "(JLcom/heytap/health/video/depth/GlOverlayVideoKind;)Landroid/view/Surface;", "v2", "timeoutMs", "v1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outWidth", "outHeight", "Lcom/heytap/health/video/internal/export/ExportDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/rre;", "overlays", "staticMainWithGlVideoOverlays", "flatCompositeExport", "Lcom/heytap/health/video/internal/export/b$a;", "a2", "(IILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZ)Lcom/heytap/health/video/internal/export/b$a;", "Q2", "B2", CmcdData.STREAM_TYPE_LIVE, "dxNormalized", "dyNormalized", "z2", "(FF)V", "scaleFactor", "Y2", "Lcom/oplus/aiunit/vision/rxe;", "policy", "setPreviewWindowPolicy", "(Lcom/oplus/aiunit/vision/rxe;)V", "color", "setMaskOutsideColor", "setMaskOutsidePreviewEnabled", "getMaskOutsideColor", "Lcom/oplus/aiunit/vision/i9n;", "I1", "()Lcom/oplus/aiunit/vision/i9n;", TypedValues.AttributesType.S_TARGET, "resetFirst", "n1", "(Lcom/oplus/aiunit/vision/i9n;Z)V", "w1", "compositeMaskedThumbnail", "Lcom/heytap/health/video/api/MainContentExportTrack;", "mainContentExportTrack", "F1", "(IILcom/heytap/health/video/internal/export/ExportDepthSplitLayout;Lcom/oplus/aiunit/vision/rre;ZZZLcom/heytap/health/video/api/MainContentExportTrack;)Lcom/heytap/health/video/internal/export/b$a;", "Lcom/oplus/aiunit/vision/hyd;", "blits", "D2", "renderWidth", "renderHeight", "S1", "(IIII)V", "N1", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "portraitIncludesDepthBase", "backgroundIsFullComposite", "H1", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;IILjava/util/List;ZZ)Landroid/graphics/Bitmap;", "M2", "Lcom/heytap/health/video/depth/h;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/video/depth/h;", "glRenderer", "n", "Lkotlin/jvm/functions/Function0;", "getOnPendingStageReadyForApply", "()Lkotlin/jvm/functions/Function0;", "setOnPendingStageReadyForApply", "onPendingStageReadyForApply", "o", "getOnApplyPendingStageGlStateOnGlThread", "setOnApplyPendingStageGlStateOnGlThread", "onApplyPendingStageGlStateOnGlThread", TtmlNode.TAG_P, "getOnForceFinishStageTransitionHoldOnGlThread", "setOnForceFinishStageTransitionHoldOnGlThread", "onForceFinishStageTransitionHoldOnGlThread", "q", "getOnKickStageDecoderAfterTransition", "setOnKickStageDecoderAfterTransition", "onKickStageDecoderAfterTransition", "r", "getOnIsStageHoldFrameValidForSignal", "setOnIsStageHoldFrameValidForSignal", "onIsStageHoldFrameValidForSignal", "Lkotlin/ParameterName;", "name", "holdFailed", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/jvm/functions/Function1;", "getOnStageTransitionHoldFinished", "()Lkotlin/jvm/functions/Function1;", "setOnStageTransitionHoldFinished", "onStageTransitionHoldFinished", "t", "getOnShouldUseFusedLeftHalfBgMode", "setOnShouldUseFusedLeftHalfBgMode", "onShouldUseFusedLeftHalfBgMode", "u", "getOnIsFusedStage", "setOnIsFusedStage", "onIsFusedStage", "v", "getOnRingPreviewGeometryReady", "setOnRingPreviewGeometryReady", "onRingPreviewGeometryReady", "w", "getOnOverlayPreviewReady", "setOnOverlayPreviewReady", "onOverlayPreviewReady", "x", "Ljava/lang/String;", "maskOutsideColor", "y", "cutoutColor", "Ljava/util/concurrent/atomic/AtomicBoolean;", "z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "gpuTeardownDone", "getRingContentWidthPx", "ringContentWidthPx", "getRingContentHeightPx", "ringContentHeightPx", "getRingOffsetLeftPx", "()F", "ringOffsetLeftPx", "getRingOffsetTopPx", "ringOffsetTopPx", "i2", "isRingPreviewActive", "value", "isFusedStage", "setFusedStage", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleVideoDepthCompositeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleVideoDepthCompositeView.kt\ncom/heytap/health/video/depth/SingleVideoDepthCompositeView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,893:1\n1#2:894\n*E\n"})
/* loaded from: classes10.dex */
public final class SingleVideoDepthCompositeView extends GlTexturePreviewView {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final h glRenderer;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onPendingStageReadyForApply;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onApplyPendingStageGlStateOnGlThread;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onForceFinishStageTransitionHoldOnGlThread;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onKickStageDecoderAfterTransition;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onIsStageHoldFrameValidForSignal;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Boolean, Unit> onStageTransitionHoldFinished;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onShouldUseFusedLeftHalfBgMode;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> onIsFusedStage;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onRingPreviewGeometryReady;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onOverlayPreviewReady;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public String maskOutsideColor;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public String cutoutColor;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean gpuTeardownDone;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"com/heytap/health/video/depth/SingleVideoDepthCompositeView$b", "Lcom/heytap/health/video/depth/h$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/Function0;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "j", "k", "n", TtmlNode.TAG_P, "holdFailed", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "o", CmcdData.STREAMING_FORMAT_HLS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements h.b {
        public b() {
        }

        public static final void c(Function0 function0) {
            function0.invoke();
        }

        @Override // com.heytap.health.video.depth.h.b
        public void a() {
            SingleVideoDepthCompositeView.this.a();
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean h() {
            Function0<Boolean> onIsFusedStage = SingleVideoDepthCompositeView.this.getOnIsFusedStage();
            return onIsFusedStage != null && onIsFusedStage.invoke().booleanValue();
        }

        @Override // com.heytap.health.video.depth.h.b
        public void i(final Function0<Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            SingleVideoDepthCompositeView.this.post(new Runnable() { // from class: com.oplus.aiunit.vision.yoi
                @Override // java.lang.Runnable
                public final void run() {
                    SingleVideoDepthCompositeView.b.c(block);
                }
            });
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean j() {
            Function0<Boolean> onApplyPendingStageGlStateOnGlThread = SingleVideoDepthCompositeView.this.getOnApplyPendingStageGlStateOnGlThread();
            return onApplyPendingStageGlStateOnGlThread != null && onApplyPendingStageGlStateOnGlThread.invoke().booleanValue();
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean k() {
            Function0<Boolean> onForceFinishStageTransitionHoldOnGlThread = SingleVideoDepthCompositeView.this.getOnForceFinishStageTransitionHoldOnGlThread();
            return onForceFinishStageTransitionHoldOnGlThread != null && onForceFinishStageTransitionHoldOnGlThread.invoke().booleanValue();
        }

        @Override // com.heytap.health.video.depth.h.b
        public void l(boolean holdFailed) {
            Function1<Boolean, Unit> onStageTransitionHoldFinished = SingleVideoDepthCompositeView.this.getOnStageTransitionHoldFinished();
            if (onStageTransitionHoldFinished != null) {
                onStageTransitionHoldFinished.invoke(Boolean.valueOf(holdFailed));
            }
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean m() {
            Function0<Boolean> onPendingStageReadyForApply = SingleVideoDepthCompositeView.this.getOnPendingStageReadyForApply();
            return onPendingStageReadyForApply != null && onPendingStageReadyForApply.invoke().booleanValue();
        }

        @Override // com.heytap.health.video.depth.h.b
        public void n() {
            Function0<Unit> onKickStageDecoderAfterTransition = SingleVideoDepthCompositeView.this.getOnKickStageDecoderAfterTransition();
            if (onKickStageDecoderAfterTransition != null) {
                onKickStageDecoderAfterTransition.invoke();
            }
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean o() {
            Function0<Boolean> onShouldUseFusedLeftHalfBgMode = SingleVideoDepthCompositeView.this.getOnShouldUseFusedLeftHalfBgMode();
            return onShouldUseFusedLeftHalfBgMode != null && onShouldUseFusedLeftHalfBgMode.invoke().booleanValue();
        }

        @Override // com.heytap.health.video.depth.h.b
        public boolean p() {
            Function0<Boolean> onIsStageHoldFrameValidForSignal = SingleVideoDepthCompositeView.this.getOnIsStageHoldFrameValidForSignal();
            return onIsStageHoldFrameValidForSignal != null && onIsStageHoldFrameValidForSignal.invoke().booleanValue();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SingleVideoDepthCompositeView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit A1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit A2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, float f, float f2) {
        singleVideoDepthCompositeView.glRenderer.T0(f, f2);
        return Unit.INSTANCE;
    }

    public static final Unit A3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, Bitmap bitmap2, RingPreviewParams ringPreviewParams, float f) {
        singleVideoDepthCompositeView.glRenderer.H1(bitmap, bitmap2, ringPreviewParams, f);
        return Unit.INSTANCE;
    }

    public static final Unit B1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit C2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, List list) {
        h hVar = singleVideoDepthCompositeView.glRenderer;
        Context context = singleVideoDepthCompositeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        hVar.V0(context, list);
        return Unit.INSTANCE;
    }

    public static final Unit C3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.I1(bitmap, f);
        return Unit.INSTANCE;
    }

    public static final Unit D1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.O();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.heytap.health.video.internal.export.b$a] */
    public static final Unit E1(Ref.ObjectRef objectRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView, int i, int i2, ExportDepthSplitLayout exportDepthSplitLayout, PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2, boolean z3, MainContentExportTrack mainContentExportTrack) {
        objectRef.element = com.heytap.health.video.internal.export.f.a.d(singleVideoDepthCompositeView.glRenderer, i, i2, exportDepthSplitLayout, portraitOverlayFrames, z, z2, z3, mainContentExportTrack);
        return Unit.INSTANCE;
    }

    public static final Unit E3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.J1(bitmap, f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.Surface] */
    public static final Unit F2(Ref.ObjectRef objectRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        objectRef.element = singleVideoDepthCompositeView.glRenderer.W0();
        return Unit.INSTANCE;
    }

    public static final Unit F3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.K1(z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap] */
    public static final Unit G1(Ref.ObjectRef objectRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView, ExportFrameTrack exportFrameTrack, DepthSegment depthSegment, int i, int i2, List list, boolean z, boolean z2) {
        objectRef.element = singleVideoDepthCompositeView.glRenderer.V(exportFrameTrack, depthSegment, i, i2, list, z, z2);
        return Unit.INSTANCE;
    }

    public static final Unit H2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.Z0();
        return Unit.INSTANCE;
    }

    public static final Unit H3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.L1(bitmap, f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.oplus.aiunit.vision.i9n] */
    public static final Unit J1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Ref.ObjectRef objectRef) {
        TextureWindowState textureWindowStateQ0 = singleVideoDepthCompositeView.glRenderer.q0();
        objectRef.element = new TextureWindowState(textureWindowStateQ0.getVisibleWidth(), textureWindowStateQ0.getVisibleHeight(), textureWindowStateQ0.getPanX(), textureWindowStateQ0.getPanY());
        return Unit.INSTANCE;
    }

    public static final Unit J2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, long j) {
        singleVideoDepthCompositeView.glRenderer.b1(j);
        return Unit.INSTANCE;
    }

    public static final Unit J3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.M1(bitmap, RangesKt.coerceIn(f, 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    public static final Unit K2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.a1();
        return Unit.INSTANCE;
    }

    public static final Unit K3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, List list) {
        singleVideoDepthCompositeView.glRenderer.U1(list);
        return Unit.INSTANCE;
    }

    public static final Unit L1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.W();
        return Unit.INSTANCE;
    }

    public static final Unit L2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.c1();
        return Unit.INSTANCE;
    }

    public static final Unit M1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.Y();
        return Unit.INSTANCE;
    }

    public static final Unit M3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.N1(bitmap, RangesKt.coerceIn(f, 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    public static final Unit N3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.O1(z);
        singleVideoDepthCompositeView.glRenderer.Y0();
        return Unit.INSTANCE;
    }

    public static final Unit O2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.d1();
        return Unit.INSTANCE;
    }

    public static final Unit O3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.P1(z);
        if (z) {
            singleVideoDepthCompositeView.glRenderer.I();
        }
        return Unit.INSTANCE;
    }

    public static final Unit P1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.Z();
        return Unit.INSTANCE;
    }

    public static final Unit P2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit P3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.Q1(z);
        return Unit.INSTANCE;
    }

    public static final Unit Q3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, int i) {
        singleVideoDepthCompositeView.glRenderer.S1(i);
        return Unit.INSTANCE;
    }

    public static final Unit R1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, int i, int i2, int i3, int i4) {
        singleVideoDepthCompositeView.glRenderer.a0(i, i2, i3, i4);
        return Unit.INSTANCE;
    }

    public static final Unit R2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.f1();
        return Unit.INSTANCE;
    }

    public static final Unit T2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.g1();
        return Unit.INSTANCE;
    }

    public static final Unit U1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.b0();
        return Unit.INSTANCE;
    }

    public static final Unit V2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.h1();
        return Unit.INSTANCE;
    }

    public static final Unit W1(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.c0();
        return Unit.INSTANCE;
    }

    public static final Unit X2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.i1();
        return Unit.INSTANCE;
    }

    public static final Unit Y0(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        Function0<Unit> function0 = singleVideoDepthCompositeView.onRingPreviewGeometryReady;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Y1(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.g0();
        return Unit.INSTANCE;
    }

    public static final Unit Z0(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        Function0<Unit> function0 = singleVideoDepthCompositeView.onOverlayPreviewReady;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.heytap.health.video.internal.export.b$a] */
    public static final Unit Z1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Ref.ObjectRef objectRef, int i, int i2, ExportDepthSplitLayout exportDepthSplitLayout, PortraitOverlayFrames portraitOverlayFrames, boolean z, boolean z2) {
        singleVideoDepthCompositeView.glRenderer.U0();
        if (singleVideoDepthCompositeView.glRenderer.K() && singleVideoDepthCompositeView.glRenderer.M()) {
            singleVideoDepthCompositeView.glRenderer.L0();
            objectRef.element = com.heytap.health.video.internal.export.f.e(com.heytap.health.video.internal.export.f.a, singleVideoDepthCompositeView.glRenderer, i, i2, exportDepthSplitLayout, portraitOverlayFrames, z, false, z2, null, y6a.PRIORITY_HIGH_20, null);
            singleVideoDepthCompositeView.glRenderer.Z();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, float f) {
        singleVideoDepthCompositeView.glRenderer.j1(f);
        return Unit.INSTANCE;
    }

    public static final Unit a1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.q1(z);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit a3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.k1(z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, kotlin.Pair] */
    public static final Unit b2(Ref.ObjectRef objectRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        objectRef.element = TuplesKt.to(Float.valueOf(singleVideoDepthCompositeView.glRenderer.k0()), Float.valueOf(singleVideoDepthCompositeView.glRenderer.j0()));
        return Unit.INSTANCE;
    }

    public static final Unit b3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, String str) {
        singleVideoDepthCompositeView.glRenderer.l1(str);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit c3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.m1(z);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit d1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, long j, GlOverlayVideoKind glOverlayVideoKind, final Function1 function1) {
        final Surface surfaceE = singleVideoDepthCompositeView.glRenderer.E(j, glOverlayVideoKind);
        singleVideoDepthCompositeView.post(new Runnable() { // from class: com.oplus.aiunit.vision.uoi
            @Override // java.lang.Runnable
            public final void run() {
                SingleVideoDepthCompositeView.e1(function1, surfaceE);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit d2(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.t0();
        return Unit.INSTANCE;
    }

    public static final Unit d3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.n1(z);
        singleVideoDepthCompositeView.glRenderer.V1();
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final void e1(Function1 function1, Surface surface) {
        function1.invoke(surface);
    }

    public static final Unit f2(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.i0();
        return Unit.INSTANCE;
    }

    public static final Unit f3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.p1(z);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.Surface] */
    public static final Unit g1(Ref.ObjectRef objectRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView, long j, GlOverlayVideoKind glOverlayVideoKind) {
        objectRef.element = singleVideoDepthCompositeView.glRenderer.E(j, glOverlayVideoKind);
        return Unit.INSTANCE;
    }

    public static final Unit g3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit h3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, List list) {
        singleVideoDepthCompositeView.glRenderer.r1(list);
        return Unit.INSTANCE;
    }

    public static final Unit i3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, String str) {
        singleVideoDepthCompositeView.glRenderer.s1(str);
        return Unit.INSTANCE;
    }

    public static final Unit j1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z, boolean z2, int i, int i2, int i3, boolean z3) {
        singleVideoDepthCompositeView.glRenderer.G(z, z2, i, i2, i3, z3);
        return Unit.INSTANCE;
    }

    public static final Unit j3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.t1(z);
        return Unit.INSTANCE;
    }

    public static final Unit k1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit l1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit l2(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.z0();
        return Unit.INSTANCE;
    }

    public static final Unit l3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.u1(bitmap, RangesKt.coerceIn(f, 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    public static final Unit n3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.z1(z);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit o1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, TextureWindowState textureWindowState, boolean z) {
        singleVideoDepthCompositeView.glRenderer.J(textureWindowState, z);
        return Unit.INSTANCE;
    }

    public static final Unit o2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.G0();
        return Unit.INSTANCE;
    }

    public static final Unit o3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit p3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, OutlineMaskParams outlineMaskParams) {
        singleVideoDepthCompositeView.glRenderer.A1(outlineMaskParams);
        singleVideoDepthCompositeView.glRenderer.H0();
        return Unit.INSTANCE;
    }

    public static final Unit q1(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.K();
        return Unit.INSTANCE;
    }

    public static final Unit q2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.I0();
        return Unit.INSTANCE;
    }

    public static final Unit q3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, float f) {
        singleVideoDepthCompositeView.glRenderer.W1(f);
        return Unit.INSTANCE;
    }

    public static final Unit r3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, PlayerPresentationShapeSpec playerPresentationShapeSpec) {
        singleVideoDepthCompositeView.glRenderer.B1(playerPresentationShapeSpec);
        return Unit.INSTANCE;
    }

    public static final Unit s1(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.L();
        return Unit.INSTANCE;
    }

    public static final Unit s2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.J0();
        return Unit.INSTANCE;
    }

    public static final Unit s3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, PreviewWindowPolicy previewWindowPolicy) {
        singleVideoDepthCompositeView.glRenderer.C1(previewWindowPolicy);
        return Unit.INSTANCE;
    }

    public static final Unit t3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.D1(z);
        return Unit.INSTANCE;
    }

    public static final Unit u1(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.M();
        return Unit.INSTANCE;
    }

    public static final Unit u2(SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        singleVideoDepthCompositeView.glRenderer.K0();
        return Unit.INSTANCE;
    }

    public static final Unit u3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.E1(z);
        return Unit.INSTANCE;
    }

    public static final Unit v3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, boolean z) {
        singleVideoDepthCompositeView.glRenderer.F1(z);
        return Unit.INSTANCE;
    }

    public static final Unit w2(SingleVideoDepthCompositeView singleVideoDepthCompositeView, long j) {
        singleVideoDepthCompositeView.glRenderer.M0(j);
        return Unit.INSTANCE;
    }

    public static final Unit x1() {
        return Unit.INSTANCE;
    }

    public static final Unit x3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, float f) {
        singleVideoDepthCompositeView.glRenderer.G1(bitmap, RangesKt.coerceIn(f, 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    public static final Unit y2(Ref.IntRef intRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        intRef.element = singleVideoDepthCompositeView.glRenderer.S0();
        return Unit.INSTANCE;
    }

    public static final Unit z1(Ref.BooleanRef booleanRef, SingleVideoDepthCompositeView singleVideoDepthCompositeView) {
        booleanRef.element = singleVideoDepthCompositeView.glRenderer.N();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void z3(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Bitmap bitmap, Bitmap bitmap2, RingPreviewParams ringPreviewParams, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            ringPreviewParams = null;
        }
        if ((i & 8) != 0) {
            f = 0.25f;
        }
        singleVideoDepthCompositeView.y3(bitmap, bitmap2, ringPreviewParams, f);
    }

    public void B2() {
        f();
    }

    public final void B3(@Nullable Bitmap bitmap, float alpha) {
        final Bitmap bitmapQ1 = Q1(bitmap);
        final float fCoerceIn = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        j(new Function0() { // from class: com.oplus.aiunit.vision.eoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.C3(this.i, bitmapQ1, fCoerceIn);
            }
        });
        a();
    }

    public final void C1() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.kni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.D1(this.i);
            }
        });
        a();
    }

    public final void D2(@NotNull final List<OverlayBlit> blits) throws InterruptedException {
        Intrinsics.checkNotNullParameter(blits, "blits");
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.tni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.C2(this.i, blits);
            }
        });
    }

    public final void D3(@Nullable Bitmap bitmap, float alpha) {
        final Bitmap bitmapQ1 = Q1(bitmap);
        final float fCoerceIn = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        j(new Function0() { // from class: com.oplus.aiunit.vision.ini
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.E3(this.i, bitmapQ1, fCoerceIn);
            }
        });
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Surface E2() throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.noi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.F2(objectRef, this);
            }
        }, 1, null);
        return (Surface) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final b.FrameBitmaps F1(final int outWidth, final int outHeight, @NotNull final ExportDepthSplitLayout layout, @Nullable final PortraitOverlayFrames overlays, final boolean staticMainWithGlVideoOverlays, final boolean compositeMaskedThumbnail, final boolean flatCompositeExport, @Nullable final MainContentExportTrack mainContentExportTrack) throws InterruptedException {
        Intrinsics.checkNotNullParameter(layout, "layout");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.nni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.E1(objectRef, this, outWidth, outHeight, layout, overlays, staticMainWithGlVideoOverlays, compositeMaskedThumbnail, flatCompositeExport, mainContentExportTrack);
            }
        });
        return (b.FrameBitmaps) objectRef.element;
    }

    public final void G2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.voi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.H2(this.i);
            }
        });
        a();
    }

    public final void G3(@Nullable Bitmap bitmap, float alpha) {
        final Bitmap bitmapQ1 = Q1(bitmap);
        final float fCoerceIn = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        j(new Function0() { // from class: com.oplus.aiunit.vision.qni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.H3(this.i, bitmapQ1, fCoerceIn);
            }
        });
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Bitmap H1(@NotNull final ExportFrameTrack track, @Nullable final DepthSegment base, final int outWidth, final int outHeight, @NotNull final List<OverlayBlit> blits, final boolean portraitIncludesDepthBase, final boolean backgroundIsFullComposite) throws InterruptedException {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.poi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.G1(objectRef, this, track, base, outWidth, outHeight, blits, portraitIncludesDepthBase, backgroundIsFullComposite);
            }
        });
        return (Bitmap) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.oplus.aiunit.vision.i9n] */
    @NotNull
    public final TextureWindowState I1() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new TextureWindowState(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.pni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.J1(this.i, objectRef);
            }
        }, 1, null);
        return (TextureWindowState) objectRef.element;
    }

    public final void I2(final long overlayId) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.mni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.J2(this.i, overlayId);
            }
        });
        a();
    }

    public final void I3(@Nullable final Bitmap bitmap, final float alpha) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.zni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.J3(this.i, bitmap, alpha);
            }
        });
        a();
    }

    public final void K1() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.koi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.L1(this.i);
            }
        });
        a();
    }

    public final void L3(@Nullable final Bitmap bitmap, final float alpha) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.hni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.M3(this.i, bitmap, alpha);
            }
        });
        a();
    }

    public final void M2() throws InterruptedException {
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.goi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.L2(this.i);
            }
        });
    }

    public final void N1() throws InterruptedException {
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.gni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.M1(this.i);
            }
        });
    }

    public final void N2() throws InterruptedException {
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.fni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.O2(this.i);
            }
        }, 1, null);
    }

    public final void O1() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.ani
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.P1(this.i);
            }
        });
    }

    public final Bitmap Q1(Bitmap bitmap) {
        Bitmap.Config config;
        Object objM4889constructorimpl;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE || (config = bitmap.getConfig()) == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(bitmap.copy(config, false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final void Q2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.roi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.R2(this.i);
            }
        });
        a();
    }

    public final void S1(final int renderWidth, final int renderHeight, final int outWidth, final int outHeight) throws InterruptedException {
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.dni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.R1(this.i, renderWidth, renderHeight, outWidth, outHeight);
            }
        });
    }

    public final void S2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.lni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.T2(this.i);
            }
        });
    }

    public final void T1() {
        m(500L, new Function0() { // from class: com.oplus.aiunit.vision.hoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.U1(this.i);
            }
        });
    }

    public final void U2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.sni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.V2(this.i);
            }
        });
    }

    public final boolean V1() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m(500L, new Function0() { // from class: com.oplus.aiunit.vision.doi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.W1(booleanRef, this);
            }
        });
        return booleanRef.element;
    }

    public final void W2() {
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.hmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.X2(this.i);
            }
        }, 1, null);
    }

    public final void X1() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.umi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Y1(this.i);
            }
        });
    }

    public final void Y2(final float scaleFactor) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.ooi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Z2(this.i, scaleFactor);
            }
        });
        a();
    }

    @Override // com.heytap.health.video.render.GlTexturePreviewView, com.oplus.aiunit.vision.pe8
    public void a() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.rmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.P2(this.i);
            }
        });
        super.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final b.FrameBitmaps a2(final int outWidth, final int outHeight, @NotNull final ExportDepthSplitLayout layout, @Nullable final PortraitOverlayFrames overlays, final boolean staticMainWithGlVideoOverlays, final boolean flatCompositeExport) throws InterruptedException {
        Intrinsics.checkNotNullParameter(layout, "layout");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m(5000L, new Function0() { // from class: com.oplus.aiunit.vision.rni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Z1(this.i, objectRef, outWidth, outHeight, layout, overlays, staticMainWithGlVideoOverlays, flatCompositeExport);
            }
        });
        return (b.FrameBitmaps) objectRef.element;
    }

    public final void c1(final long overlayId, @NotNull final GlOverlayVideoKind kind, @NotNull final Function1<? super Surface, Unit> onSurface) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(onSurface, "onSurface");
        j(new Function0() { // from class: com.oplus.aiunit.vision.joi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.d1(this.i, overlayId, kind, onSurface);
            }
        });
    }

    public final boolean c2() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m(100L, new Function0() { // from class: com.oplus.aiunit.vision.oni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.d2(booleanRef, this);
            }
        });
        return booleanRef.element;
    }

    public final boolean e2() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.coi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.f2(booleanRef, this);
            }
        }, 1, null);
        return booleanRef.element;
    }

    public final void e3(final boolean enabled, boolean blocking) {
        SingleVideoDepthCompositeView singleVideoDepthCompositeView;
        final Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.fmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.f3(this.i, enabled);
            }
        };
        if (blocking) {
            singleVideoDepthCompositeView = this;
            GlTexturePreviewView.n(singleVideoDepthCompositeView, 0L, new Function0() { // from class: com.oplus.aiunit.vision.gmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.g3(function0);
                }
            }, 1, null);
        } else {
            singleVideoDepthCompositeView = this;
            singleVideoDepthCompositeView.j(function0);
        }
        singleVideoDepthCompositeView.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Surface f1(final long overlayId, @NotNull final GlOverlayVideoKind kind) throws InterruptedException {
        Intrinsics.checkNotNullParameter(kind, "kind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Function0() { // from class: com.oplus.aiunit.vision.soi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.g1(objectRef, this, overlayId, kind);
            }
        });
        return (Surface) objectRef.element;
    }

    public final boolean g2() {
        return this.glRenderer.h0();
    }

    @NotNull
    public final String getCutoutColor() {
        return this.cutoutColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Pair] */
    @NotNull
    public final Pair<Float, Float> getMaskEdge() throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.08f));
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.qoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.b2(objectRef, this);
            }
        }, 1, null);
        return (Pair) objectRef.element;
    }

    @NotNull
    public final String getMaskOutsideColor() {
        return this.maskOutsideColor;
    }

    @Nullable
    public final Function0<Boolean> getOnApplyPendingStageGlStateOnGlThread() {
        return this.onApplyPendingStageGlStateOnGlThread;
    }

    @Nullable
    public final Function0<Boolean> getOnForceFinishStageTransitionHoldOnGlThread() {
        return this.onForceFinishStageTransitionHoldOnGlThread;
    }

    @Nullable
    public final Function0<Boolean> getOnIsFusedStage() {
        return this.onIsFusedStage;
    }

    @Nullable
    public final Function0<Boolean> getOnIsStageHoldFrameValidForSignal() {
        return this.onIsStageHoldFrameValidForSignal;
    }

    @Nullable
    public final Function0<Unit> getOnKickStageDecoderAfterTransition() {
        return this.onKickStageDecoderAfterTransition;
    }

    @Nullable
    public final Function0<Unit> getOnOverlayPreviewReady() {
        return this.onOverlayPreviewReady;
    }

    @Nullable
    public final Function0<Boolean> getOnPendingStageReadyForApply() {
        return this.onPendingStageReadyForApply;
    }

    @Nullable
    public final Function0<Unit> getOnRingPreviewGeometryReady() {
        return this.onRingPreviewGeometryReady;
    }

    @Nullable
    public final Function0<Boolean> getOnShouldUseFusedLeftHalfBgMode() {
        return this.onShouldUseFusedLeftHalfBgMode;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnStageTransitionHoldFinished() {
        return this.onStageTransitionHoldFinished;
    }

    @NotNull
    public final OutlineMaskParams getOutlineParams() {
        return this.glRenderer.l0();
    }

    public final int getRingContentHeightPx() {
        return this.glRenderer.m0();
    }

    public final int getRingContentWidthPx() {
        return this.glRenderer.n0();
    }

    public final float getRingOffsetLeftPx() {
        return this.glRenderer.o0();
    }

    public final float getRingOffsetTopPx() {
        return this.glRenderer.p0();
    }

    public final void h1(final boolean depthEffectEnabled, final boolean splitSampling, final int width, final int height, final int rotationDegrees, final boolean resetPanZoom, boolean blocking) {
        final Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.rli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.j1(this.i, depthEffectEnabled, splitSampling, width, height, rotationDegrees, resetPanZoom);
            }
        };
        if (blocking) {
            GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.cmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.k1(function0);
                }
            }, 1, null);
        } else {
            j(new Function0() { // from class: com.oplus.aiunit.vision.nmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.l1(function0);
                }
            });
        }
        a();
    }

    public final boolean h2() {
        return this.glRenderer.w0();
    }

    public final boolean i2() {
        return this.glRenderer.x0();
    }

    public final boolean j2() {
        return this.glRenderer.y0();
    }

    public final boolean k2() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        GlTexturePreviewView.n(this, 0L, new Function0() { // from class: com.oplus.aiunit.vision.boi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.l2(booleanRef, this);
            }
        }, 1, null);
        return booleanRef.element;
    }

    public final void k3(@Nullable final Bitmap bitmap, final float alpha) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.bni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.l3(this.i, bitmap, alpha);
            }
        });
        a();
    }

    @Override // com.heytap.health.video.render.GlTexturePreviewView
    public void l() {
        if (this.gpuTeardownDone.compareAndSet(false, true)) {
            m(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Function0() { // from class: com.oplus.aiunit.vision.wni
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.K2(this.i);
                }
            });
            super.l();
        }
    }

    public final void m1(boolean depthEffectEnabled, boolean splitSampling, int width, int height, int rotationDegrees, boolean resetPanZoom) {
        this.glRenderer.G(depthEffectEnabled, splitSampling, width, height, rotationDegrees, resetPanZoom);
    }

    public final boolean m2() {
        return this.glRenderer.r0();
    }

    public final void m3(final boolean enabled, boolean blocking) {
        SingleVideoDepthCompositeView singleVideoDepthCompositeView;
        final Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.jmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.n3(this.i, enabled);
            }
        };
        if (blocking) {
            singleVideoDepthCompositeView = this;
            GlTexturePreviewView.n(singleVideoDepthCompositeView, 0L, new Function0() { // from class: com.oplus.aiunit.vision.kmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.o3(function0);
                }
            }, 1, null);
        } else {
            singleVideoDepthCompositeView = this;
            singleVideoDepthCompositeView.j(function0);
        }
        singleVideoDepthCompositeView.a();
    }

    public final void n1(@NotNull final TextureWindowState target, final boolean resetFirst) {
        Intrinsics.checkNotNullParameter(target, "target");
        m(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new Function0() { // from class: com.oplus.aiunit.vision.moi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.o1(this.i, target, resetFirst);
            }
        });
        a();
    }

    public final void n2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.toi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.o2(this.i);
            }
        });
        a();
    }

    public final boolean p1() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        m(100L, new Function0() { // from class: com.oplus.aiunit.vision.vni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.q1(booleanRef, this);
            }
        });
        return booleanRef.element;
    }

    public final void p2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.vmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.q2(this.i);
            }
        });
        a();
    }

    public final boolean r1() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m(500L, new Function0() { // from class: com.oplus.aiunit.vision.aoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.s1(booleanRef, this);
            }
        });
        return booleanRef.element;
    }

    public final void r2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.sli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.s2(this.i);
            }
        });
        a();
    }

    public final void setColdStartDeferStaticOverlays(final boolean deferStaticOverlays) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.xoi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.a3(this.i, deferStaticOverlays);
            }
        });
    }

    public final void setCutoutColor(@NotNull final String colorHex) {
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        this.cutoutColor = colorHex;
        j(new Function0() { // from class: com.oplus.aiunit.vision.omi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.b3(this.i, colorHex);
            }
        });
        a();
    }

    public final void setCutoutEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.zli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.c3(this.i, enabled);
            }
        });
        a();
    }

    public final void setDepthEffectEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.vli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.d3(this.i, enabled);
            }
        });
        a();
    }

    public final void setFusedStage(final boolean z) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.qmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.a1(this.i, z);
            }
        });
        a();
    }

    public final void setGlVideoOverlayStates(@NotNull final List<ye8.SlotState> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        j(new Function0() { // from class: com.oplus.aiunit.vision.bmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.h3(this.i, states);
            }
        });
        a();
    }

    public final void setMaskOutsideColor(@NotNull final String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.maskOutsideColor = color;
        j(new Function0() { // from class: com.oplus.aiunit.vision.imi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.i3(this.i, color);
            }
        });
        a();
    }

    public final void setMaskOutsidePreviewEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.lmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.j3(this.i, enabled);
            }
        });
        a();
    }

    public final void setOnApplyPendingStageGlStateOnGlThread(@Nullable Function0<Boolean> function0) {
        this.onApplyPendingStageGlStateOnGlThread = function0;
    }

    public final void setOnForceFinishStageTransitionHoldOnGlThread(@Nullable Function0<Boolean> function0) {
        this.onForceFinishStageTransitionHoldOnGlThread = function0;
    }

    public final void setOnGlContextRecreatedListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.glRenderer.v1(listener);
    }

    public final void setOnIsFusedStage(@Nullable Function0<Boolean> function0) {
        this.onIsFusedStage = function0;
    }

    public final void setOnIsStageHoldFrameValidForSignal(@Nullable Function0<Boolean> function0) {
        this.onIsStageHoldFrameValidForSignal = function0;
    }

    public final void setOnKickStageDecoderAfterTransition(@Nullable Function0<Unit> function0) {
        this.onKickStageDecoderAfterTransition = function0;
    }

    public final void setOnOverlayPreviewReady(@Nullable Function0<Unit> function0) {
        this.onOverlayPreviewReady = function0;
    }

    public final void setOnPendingStageReadyForApply(@Nullable Function0<Boolean> function0) {
        this.onPendingStageReadyForApply = function0;
    }

    public final void setOnRingPreviewGeometryReady(@Nullable Function0<Unit> function0) {
        this.onRingPreviewGeometryReady = function0;
    }

    public final void setOnShouldUseFusedLeftHalfBgMode(@Nullable Function0<Boolean> function0) {
        this.onShouldUseFusedLeftHalfBgMode = function0;
    }

    public final void setOnStageTransitionHoldFinished(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onStageTransitionHoldFinished = function1;
    }

    public final void setOnSurfaceDestroyedListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setOnSurfaceTextureReleased(listener);
    }

    public final void setOnSurfaceReadyListener(@NotNull Function1<? super Surface, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.glRenderer.y1(listener);
    }

    public final void setOutlineParams(@NotNull final OutlineMaskParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        j(new Function0() { // from class: com.oplus.aiunit.vision.tli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.p3(this.i, params);
            }
        });
        a();
    }

    public final void setPortraitContentAspect(final float contentAspect) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.uli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.q3(this.i, contentAspect);
            }
        });
        a();
    }

    public final void setPresentationShape(@NotNull final PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        j(new Function0() { // from class: com.oplus.aiunit.vision.woi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.r3(this.i, spec);
            }
        });
        a();
    }

    public final void setPreviewWindowPolicy(@NotNull final PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        j(new Function0() { // from class: com.oplus.aiunit.vision.wli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.s3(this.i, policy);
            }
        });
        a();
    }

    public final void setRequireColdStartCompositeBeforePresent(final boolean required) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.foi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.t3(this.i, required);
            }
        });
    }

    public final void setRequireOverlayBeforePresent(final boolean required) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.tmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.u3(this.i, required);
            }
        });
    }

    public final void setRequireRingBeforePresent(final boolean required) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.emi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.v3(this.i, required);
            }
        });
    }

    public final void setStaticBgPortraitVideoMode(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.mmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.F3(this.i, enabled);
            }
        });
        a();
    }

    public final void setTopStaticSprites(@NotNull final List<un5> sprites) {
        Intrinsics.checkNotNullParameter(sprites, "sprites");
        j(new Function0() { // from class: com.oplus.aiunit.vision.pmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.K3(this.i, sprites);
            }
        });
        a();
    }

    public final void setUseSplitVideoSampling(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.xli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.N3(this.i, enabled);
            }
        });
        a();
    }

    public final void setUseStaticBgFgImages(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.uni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.O3(this.i, enabled);
            }
        });
        a();
    }

    public final void setUserMaskEffectEnabled(final boolean enabled) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.dmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.P3(this.i, enabled);
            }
        });
        a();
    }

    public final void setVideoRotationDegrees(final int rotationDegrees) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.ami
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Q3(this.i, rotationDegrees);
            }
        });
        a();
    }

    public final boolean t1() throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m(500L, new Function0() { // from class: com.oplus.aiunit.vision.smi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.u1(booleanRef, this);
            }
        });
        return booleanRef.element;
    }

    public final void t2() {
        j(new Function0() { // from class: com.oplus.aiunit.vision.ioi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.u2(this.i);
            }
        });
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v1(long j, @NotNull Continuation<? super Boolean> continuation) {
        SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1 singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1;
        if (continuation instanceof SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1) {
            singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1 = (SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1) continuation;
            int i = singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.label = i - Integer.MIN_VALUE;
            } else {
                singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1 = new SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2 singleVideoDepthCompositeView$awaitExportOverlayFramesReady$2 = new SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$2(this, null);
            singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.J$0 = j;
            singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, singleVideoDepthCompositeView$awaitExportOverlayFramesReady$2, singleVideoDepthCompositeView$awaitExportOverlayFramesReady$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(objWithTimeoutOrNull != null);
    }

    public final void v2(final long overlayId) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.xni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.w2(this.i, overlayId);
            }
        });
        a();
    }

    public final void w1() throws InterruptedException {
        m(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new Function0() { // from class: com.oplus.aiunit.vision.yli
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.x1();
            }
        });
    }

    public final void w3(@Nullable final Bitmap bitmap, final float alpha) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.yni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.x3(this.i, bitmap, alpha);
            }
        });
        a();
    }

    public final int x2() {
        final Ref.IntRef intRef = new Ref.IntRef();
        m(500L, new Function0() { // from class: com.oplus.aiunit.vision.cni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.y2(intRef, this);
            }
        });
        return intRef.element;
    }

    public final boolean y1(boolean blocking) throws InterruptedException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.wmi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.z1(booleanRef, this);
            }
        };
        if (blocking) {
            m(300L, new Function0() { // from class: com.oplus.aiunit.vision.xmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.A1(function0);
                }
            });
        } else {
            j(new Function0() { // from class: com.oplus.aiunit.vision.zmi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleVideoDepthCompositeView.B1(function0);
                }
            });
        }
        if (booleanRef.element) {
            a();
        }
        return booleanRef.element;
    }

    public final void y3(@Nullable final Bitmap foregroundMask, @Nullable final Bitmap backgroundMask, @Nullable final RingPreviewParams ringPreviewParams, final float maskOutsideVideoAlpha) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.eni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.A3(this.i, foregroundMask, backgroundMask, ringPreviewParams, maskOutsideVideoAlpha);
            }
        });
        a();
    }

    public final void z2(final float dxNormalized, final float dyNormalized) {
        j(new Function0() { // from class: com.oplus.aiunit.vision.loi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.A2(this.i, dxNormalized, dyNormalized);
            }
        });
        a();
    }

    public /* synthetic */ SingleVideoDepthCompositeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SingleVideoDepthCompositeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 2, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        h hVar = new h(new b());
        this.glRenderer = hVar;
        this.maskOutsideColor = TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG;
        this.cutoutColor = "#00FF00";
        this.gpuTeardownDone = new AtomicBoolean(false);
        hVar.x1(new Function0() { // from class: com.oplus.aiunit.vision.ymi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Y0(this.i);
            }
        });
        hVar.w1(new Function0() { // from class: com.oplus.aiunit.vision.jni
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleVideoDepthCompositeView.Z0(this.i);
            }
        });
        setRenderer(hVar);
    }
}
