package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.os.Handler;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Data;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.internal.export.CodecSurfacePboEncoderSink;
import com.heytap.health.video.internal.export.ExportGl;
import com.heytap.health.video.internal.export.gl.ExportCascadedBoxDownsample;
import com.heytap.health.video.render.VideoOrientation;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ExportSplitPrograms;
import com.oplus.aiunit.vision.gp8;
import com.oplus.aiunit.vision.xl6;
import com.oplus.aiunit.vision.za7;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0002Û\u0002B\u0097\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000f\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u000f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010,J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b6\u00105J\u0017\u00108\u001a\u00020/2\u0006\u00107\u001a\u00020\u0015H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\b;\u00105J\u000f\u0010<\u001a\u00020/H\u0002¢\u0006\u0004\b<\u00101J\u000f\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b=\u0010,J\u000f\u0010>\u001a\u00020/H\u0002¢\u0006\u0004\b>\u00101J'\u0010B\u001a\u00020/2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010CJ=\u0010M\u001a\u00020/2\u0006\u0010E\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00182\u0006\u0010L\u001a\u00020\u0018H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bQ\u0010PJ\u0017\u0010R\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bR\u0010PJ\u0017\u0010S\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bS\u0010PJ\u0017\u0010T\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u00020\u0004H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u000fH\u0000¢\u0006\u0004\bW\u0010,J\u000f\u0010X\u001a\u00020\u0004H\u0000¢\u0006\u0004\bX\u0010VJ\u001b\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040YH\u0000¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020/2\b\b\u0002\u0010\\\u001a\u00020\u000fH\u0000¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020/2\u0006\u0010_\u001a\u00020\u000fH\u0000¢\u0006\u0004\b`\u0010^J\u0019\u0010c\u001a\u00020/2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\be\u00105J!\u0010h\u001a\u00020\u00112\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0004\bj\u0010kJ!\u0010m\u001a\u00020\u00112\b\u0010l\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0004\bm\u0010nJ+\u0010o\u001a\u00020\u00112\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0004\bo\u0010pJ+\u0010q\u001a\u00020\u00112\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0004\bq\u0010pJ!\u0010r\u001a\u00020\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0004\br\u0010nJ\r\u0010s\u001a\u00020\u0011¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020\u0011¢\u0006\u0004\bu\u0010tJ\r\u0010v\u001a\u00020\u0011¢\u0006\u0004\bv\u0010tJ3\u0010z\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010y\u001a\u0002022\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bz\u0010{J\u001d\u0010|\u001a\u00020/2\u0006\u0010x\u001a\u00020w2\u0006\u0010y\u001a\u000202¢\u0006\u0004\b|\u0010}J\u0018\u0010\u0080\u0001\u001a\u00020w2\u0006\u0010\u007f\u001a\u00020~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020/2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010w¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J6\u0010\u0085\u0001\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010y\u001a\u0002022\b\u0010l\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J@\u0010\u0087\u0001\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010y\u001a\u0002022\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J@\u0010\u0089\u0001\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010y\u001a\u0002022\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J6\u0010\u008a\u0001\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010y\u001a\u0002022\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f¢\u0006\u0006\b\u008a\u0001\u0010\u0086\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u008b\u0001\u0010tJ\u0011\u0010\u008c\u0001\u001a\u00020/H\u0000¢\u0006\u0005\b\u008c\u0001\u00101J\u0011\u0010\u008d\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008d\u0001\u0010,J\u0019\u0010\u008f\u0001\u001a\u00020/2\u0007\u0010\u008e\u0001\u001a\u00020\u0004¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J/\u0010\u0094\u0001\u001a\u00020/2\u0007\u0010\u0091\u0001\u001a\u00020\u00042\u0007\u0010\u0092\u0001\u001a\u00020\u00042\u000b\b\u0002\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0018¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0098\u0001\u001a\u00020/2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020/¢\u0006\u0005\b\u009a\u0001\u00101J\u000f\u0010\u009b\u0001\u001a\u00020/¢\u0006\u0005\b\u009b\u0001\u00101J\u0011\u0010\u009c\u0001\u001a\u00020/H\u0000¢\u0006\u0005\b\u009c\u0001\u00101J#\u0010\u009e\u0001\u001a\u00020/2\u0006\u0010E\u001a\u00020D2\u0007\u0010\u009d\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J(\u0010¢\u0001\u001a\u00020D2\t\b\u0002\u0010 \u0001\u001a\u00020\u000f2\t\b\u0002\u0010¡\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0006\b¢\u0001\u0010£\u0001J(\u0010¤\u0001\u001a\u00020D2\t\b\u0002\u0010 \u0001\u001a\u00020\u000f2\t\b\u0002\u0010¡\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0006\b¤\u0001\u0010£\u0001J\u0011\u0010¥\u0001\u001a\u00020/H\u0000¢\u0006\u0005\b¥\u0001\u00101J\u0011\u0010¦\u0001\u001a\u00020/H\u0000¢\u0006\u0005\b¦\u0001\u00101J\u0011\u0010§\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0005\b§\u0001\u0010VJ\u0011\u0010¨\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0005\b¨\u0001\u0010VJ\u0011\u0010©\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b©\u0001\u0010,J0\u0010ª\u0001\u001a\u00020\u00042\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000fH\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J<\u0010¬\u0001\u001a\u00020\u00042\b\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010g\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010_\u001a\u00020\u000f2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001JO\u0010³\u0001\u001a\u00020/2\b\u0010¯\u0001\u001a\u00030®\u00012\n\u0010±\u0001\u001a\u0005\u0018\u00010°\u00012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0007\u0010²\u0001\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000fH\u0000¢\u0006\u0006\b³\u0001\u0010´\u0001J_\u0010µ\u0001\u001a\u00020/2\u0006\u0010x\u001a\u00020w2\u0006\u0010y\u001a\u0002022\b\u0010¯\u0001\u001a\u00030®\u00012\n\u0010±\u0001\u001a\u0005\u0018\u00010°\u00012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0007\u0010²\u0001\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000fH\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001JO\u0010·\u0001\u001a\u00020\u00112\b\u0010¯\u0001\u001a\u00030®\u00012\n\u0010±\u0001\u001a\u0005\u0018\u00010°\u00012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0007\u0010²\u0001\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000fH\u0000¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001c\u0010¹\u0001\u001a\u00020/2\b\u0010g\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0019\u0010»\u0001\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0000¢\u0006\u0005\b»\u0001\u0010PJ\u0019\u0010¼\u0001\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0000¢\u0006\u0005\b¼\u0001\u0010PJ\u0019\u0010½\u0001\u001a\u00020/2\u0006\u0010E\u001a\u00020DH\u0000¢\u0006\u0005\b½\u0001\u0010PR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0016\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Á\u0001R\u001d\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÃ\u0001\u0010Á\u0001\u001a\u0005\bÄ\u0001\u0010VR\u001d\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÅ\u0001\u0010Á\u0001\u001a\u0005\bÆ\u0001\u0010VR\u001d\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÇ\u0001\u0010Á\u0001\u001a\u0005\bÈ\u0001\u0010VR\u001d\u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÉ\u0001\u0010Á\u0001\u001a\u0005\bÊ\u0001\u0010VR\u001d\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bË\u0001\u0010½\u0001\u001a\u0005\bÌ\u0001\u0010,R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010½\u0001R\u0015\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010½\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0015\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010Ï\u0001R\u0016\u0010\u001b\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010½\u0001R\u0016\u0010\u001c\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010½\u0001R\u0015\u0010\u001d\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010½\u0001R\u0016\u0010\u001e\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010½\u0001R\u0015\u0010\u001f\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010½\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010Ò\u0001R\u001d\u0010#\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b=\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u0017\u0010Ø\u0001\u001a\u00020\u00158\u0002X\u0082D¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Á\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Á\u0001R\u0018\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Á\u0001R\u0019\u0010Ý\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ï\u0001R\u0019\u0010ß\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ï\u0001R\u0019\u0010à\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010Ï\u0001R\u0019\u0010á\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Á\u0001R\u0019\u0010ã\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010Ï\u0001R!\u0010é\u0001\u001a\u00030ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u0018\u0010ì\u0001\u001a\u00030ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010ë\u0001R\u0017\u0010ï\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010î\u0001R,\u0010ö\u0001\u001a\u0005\u0018\u00010ð\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u001f\u0010û\u0001\u001a\u00030÷\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bQ\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R\u001f\u0010\u0080\u0002\u001a\u00030ü\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bR\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001c\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u0082\u0002R\u0017\u0010\u0084\u0002\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010Á\u0001R\u0016\u0010\u0086\u0002\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010\u0085\u0002R\u001c\u0010\u008a\u0002\u001a\u00020~8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001e\u0010\u008c\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b¢\u0001\u0010Á\u0001\u001a\u0005\b\u008b\u0002\u0010VR\u001e\u0010\u008f\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u008d\u0002\u0010Á\u0001\u001a\u0005\b\u008e\u0002\u0010VR\u001d\u0010\u0091\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bS\u0010Á\u0001\u001a\u0005\b\u0090\u0002\u0010VR\u001d\u0010\u0093\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bT\u0010Á\u0001\u001a\u0005\b\u0092\u0002\u0010VR\u0019\u0010\u0094\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010Á\u0001R\u0018\u0010\u0095\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010Á\u0001R\u0019\u0010\u0097\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010Á\u0001R\u0019\u0010\u0098\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010Á\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010Á\u0001R\u0019\u0010\u009a\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Á\u0001R\u0019\u0010\u009b\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Á\u0001R\u0019\u0010\u009d\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010Á\u0001R\u0017\u0010\u009e\u0002\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010Á\u0001R\u0017\u0010 \u0002\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010Á\u0001R\u001e\u0010¢\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bÔ\u0001\u0010Á\u0001\u001a\u0005\b¡\u0002\u0010VR\u001e\u0010¤\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\bþ\u0001\u0010Á\u0001\u001a\u0005\b£\u0002\u0010VR(\u0010¦\u0002\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÌ\u0001\u0010Á\u0001\u001a\u0005\b\u009c\u0002\u0010V\"\u0006\b¥\u0002\u0010\u0090\u0001R(\u0010ª\u0002\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b§\u0002\u0010Á\u0001\u001a\u0005\b¨\u0002\u0010V\"\u0006\b©\u0002\u0010\u0090\u0001R(\u0010®\u0002\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b«\u0002\u0010Á\u0001\u001a\u0005\b¬\u0002\u0010V\"\u0006\b\u00ad\u0002\u0010\u0090\u0001R\u0019\u0010°\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010Á\u0001R!\u0010³\u0002\u001a\u0004\u0018\u00010$8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bç\u0001\u0010±\u0002\u001a\u0006\b¯\u0002\u0010²\u0002R\u0019\u0010¶\u0002\u001a\u0004\u0018\u00010&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R\u001e\u0010¹\u0002\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b·\u0002\u0010½\u0001\u001a\u0005\b¸\u0002\u0010,R!\u0010½\u0002\u001a\u0005\u0018\u00010º\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b8\u0010»\u0002\u001a\u0006\b«\u0002\u0010¼\u0002R\u001e\u0010¾\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010Á\u0001\u001a\u0005\b§\u0002\u0010VR\u001e\u0010À\u0002\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b§\u0001\u0010Á\u0001\u001a\u0005\b¿\u0002\u0010VR\u001b\u0010Á\u0002\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0006\b¤\u0001\u0010½\u0001\u001a\u0005\b·\u0002\u0010,R\u001b\u0010Ã\u0002\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0006\bÂ\u0002\u0010½\u0001\u001a\u0005\b´\u0002\u0010,R\u0018\u0010Æ\u0002\u001a\u00030Ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010Å\u0002R\u0019\u0010Ç\u0002\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010Á\u0001R\u0018\u0010Ê\u0002\u001a\u00030È\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010É\u0002R\u0017\u0010Ì\u0002\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010Ë\u0002R\u0017\u0010Í\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010Ï\u0001R\u0016\u0010Î\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010Ï\u0001R\u0016\u0010Ï\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010Ï\u0001R\u0016\u0010Ð\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010Ï\u0001R\u0018\u0010Ò\u0002\u001a\u00030È\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0002\u0010É\u0002R\u0017\u0010Õ\u0002\u001a\u00030Ó\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bm\u0010Ô\u0002R\u0018\u0010×\u0002\u001a\u00030Ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0002\u0010Ô\u0002R\u0018\u0010Ø\u0002\u001a\u00030Ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010Ô\u0002R\u0016\u0010Ù\u0002\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0002\u0010,R\u0013\u0010Ú\u0002\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u0096\u0002\u0010V¨\u0006Ü\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/qc3;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Landroid/content/Context;", "context", "", "sourceWidth", "sourceHeight", "outWidth", "outHeight", "renderWidth", "renderHeight", "initialRotationDegrees", "colorTransfer", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "", "slotMaskExportEnabled", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "cutoutEnabled", "", "cutoutColorHex", "userMaskEffectEnabled", "", "maskThreshold", "maskSoftness", "useSplitVideoSampling", "fusedStageHalfBgMode", "isFusedStage", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "Lcom/oplus/aiunit/vision/cb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sn5;", "staticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "backgroundPlateExportSource", "useWindowSurface", "<init>", "(Landroid/content/Context;IIIIIIIILcom/oplus/aiunit/vision/i9n;ZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZLjava/lang/String;ZFFZZZZZLcom/oplus/aiunit/vision/dxd;Lcom/oplus/aiunit/vision/cb7;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;Z)V", "r1", "()Z", "t1", "s1", "", "r", "()V", "", "maxWaitMs", "y", "(J)Z", "z", "stage", "D0", "(Ljava/lang/String;)V", "budgetMs", "w1", "x1", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "j1", "useA", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "l0", "(ZII)V", "Lcom/oplus/aiunit/vision/qa7;", "state", "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "Lcom/oplus/aiunit/vision/mzd;", "textures", "scaleX", "scaleY", "e0", "(Lcom/oplus/aiunit/vision/qa7;Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;FF)V", "a0", "(Lcom/oplus/aiunit/vision/qa7;)V", "X", "Y", "i0", "j0", "R", "()I", "u1", "k1", "Lkotlin/Pair;", "l1", "()Lkotlin/Pair;", "asDepthOutlineBase", "b0", "(Z)V", "applyOutline", "t", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", "w", "belowOverlayBitmap", "aboveOverlayBitmap", "e1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "P0", "(Z)Landroid/graphics/Bitmap;", "backgroundOverlayBitmap", "R0", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "b1", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "V0", "Z0", "N0", "()Landroid/graphics/Bitmap;", "O0", "g1", "Landroid/opengl/EGLSurface;", "encoderSurface", "ptsUs", "f1", "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "d1", "(Landroid/opengl/EGLSurface;J)V", "Landroid/view/Surface;", "inputSurface", "S", "(Landroid/view/Surface;)Landroid/opengl/EGLSurface;", "eglSurface", "M0", "(Landroid/opengl/EGLSurface;)V", "T0", "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Z)V", "c1", "(Landroid/opengl/EGLSurface;JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V", "X0", "a1", "i1", "d0", "E0", "degrees", "q1", "(I)V", "colorStandard", "rawColorTransfer", "hdrPeakLuminanceNits", "m1", "(IILjava/lang/Float;)V", "Landroid/media/MediaFormat;", "format", "n1", "(Landroid/media/MediaFormat;)V", "L0", ExifInterface.GPS_DIRECTION_TRUE, "k0", "program", "f0", "(Lcom/oplus/aiunit/vision/qa7;I)V", "skipSlotOutsidePreview", "outlineSlotBaseBeforeDepth", "g0", "(ZZ)Lcom/oplus/aiunit/vision/qa7;", "G0", "U", "v", "F0", "I0", "J0", UserInfo.SEX_OTHER, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)I", "H", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZLandroid/graphics/Bitmap;)I", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "portraitIncludesDepthBase", "P", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;ZZ)V", "K0", "(Landroid/opengl/EGLSurface;JLcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;ZZ)V", "h1", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;ZZ)Landroid/graphics/Bitmap;", "Q", "(Landroid/graphics/Bitmap;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "I", "k", CmcdData.STREAM_TYPE_LIVE, "q0", CmcdData.OBJECT_TYPE_MANIFEST, "p0", "n", "getRenderWidth$lib_video_release", "o", "getRenderHeight$lib_video_release", TtmlNode.TAG_P, "w0", "q", CmcdData.STREAMING_FORMAT_SS, UserInfo.SEX_FEMALE, "u", "x", "Lcom/oplus/aiunit/vision/dxd;", "Lcom/oplus/aiunit/vision/cb7;", "u0", "()Lcom/oplus/aiunit/vision/cb7;", "B", "Ljava/lang/String;", "TAG", "C", "rotationDegrees", "D", ExifInterface.LONGITUDE_EAST, "minDisplayLuminance", "G", "maxDisplayLuminance", "hdrPeakLuminance", "shaderColorTransfer", "L", "toneMapExposureGainValue", "Lcom/oplus/aiunit/vision/ged;", "M", "Lkotlin/Lazy;", "A0", "()Lcom/oplus/aiunit/vision/ged;", "thumbnailRenderer", "Lcom/oplus/aiunit/vision/xb3;", "Lcom/oplus/aiunit/vision/xb3;", "bitmapRenderer", "Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink;", "Lcom/heytap/health/video/internal/export/CodecSurfacePboEncoderSink;", "encoderSink", "Lcom/oplus/aiunit/vision/va7;", "Lcom/oplus/aiunit/vision/va7;", "s0", "()Lcom/oplus/aiunit/vision/va7;", "p1", "(Lcom/oplus/aiunit/vision/va7;)V", "phaseTiming", "Lcom/oplus/aiunit/vision/wa7;", "Lcom/oplus/aiunit/vision/wa7;", "o0", "()Lcom/oplus/aiunit/vision/wa7;", "egl", "Lcom/oplus/aiunit/vision/nb7;", "Lcom/oplus/aiunit/vision/nb7;", "v0", "()Lcom/oplus/aiunit/vision/nb7;", "programs", "Lcom/oplus/aiunit/vision/xl6$a;", "Lcom/oplus/aiunit/vision/xl6$a;", "outlineHandles", "sourceTexId", "Landroid/graphics/SurfaceTexture;", "sourceSurfaceTexture", "Landroid/view/Surface;", "n0", "()Landroid/view/Surface;", "decoderSurface", "getFboId$lib_video_release", "fboId", "h0", "getFboTexId$lib_video_release", "fboTexId", "getFinalFboId$lib_video_release", "finalFboId", "getFinalFboTexId$lib_video_release", "finalFboTexId", "downstageTexA", "downstageFboA", "m0", "downstageTexB", "downstageFboB", "downstageWA", "downstageHA", "downstageWB", "r0", "downstageHB", "hdrStagingFboId", "t0", "hdrStagingTexId", "getShapeFboId$lib_video_release", "shapeFboId", "getShapeFboTexId$lib_video_release", "shapeFboTexId", "o1", "overlayTexId", "x0", "getFgSlotMaskTexId$lib_video_release", "setFgSlotMaskTexId$lib_video_release", "fgSlotMaskTexId", "y0", "getBgSlotMaskTexId$lib_video_release", "setBgSlotMaskTexId$lib_video_release", "bgSlotMaskTexId", "z0", "placeholderMaskTexId", "Lcom/oplus/aiunit/vision/sn5;", "()Lcom/oplus/aiunit/vision/sn5;", "staticLayerExport", "B0", "Lcom/oplus/aiunit/vision/qj5;", "backgroundPlateExport", "C0", "getNeedsSourceSupersample$lib_video_release", "needsSourceSupersample", "Lcom/oplus/aiunit/vision/za7$a;", "Lcom/oplus/aiunit/vision/za7$a;", "()Lcom/oplus/aiunit/vision/za7$a;", "staticExportPrograms", "staticExportBgTexId", "getStaticExportFgTexId$lib_video_release", "staticExportFgTexId", "useStaticLayerExport", "H0", "useStaticBgPlateExport", "Ljava/lang/Object;", "Ljava/lang/Object;", "frameLock", "pendingFrames", "", "[F", "texMatrix", "Lcom/oplus/aiunit/vision/i9n;", "samplingWindow", "visibleWidth", "visibleHeight", "panX", "panY", "Q0", "cutoutColorRgb", "Ljava/nio/FloatBuffer;", "Ljava/nio/FloatBuffer;", "vertexBuffer", "S0", "uvBuffer", "encoderBlitUvBuffer", "portraitIncludesDepthBaseExport", "backgroundSdrProgramId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecSurfacePboPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecSurfacePboPipeline.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ExportPhaseTiming.kt\ncom/heytap/health/video/internal/export/ExportPhaseTiming\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportDepthTrackComposer\n*L\n1#1,1689:1\n1#2:1690\n20#3,6:1691\n20#3,6:1697\n774#4:1703\n865#4,2:1704\n774#4:1730\n865#4,2:1731\n92#5,8:1706\n92#5,8:1714\n92#5,8:1722\n*S KotlinDebug\n*F\n+ 1 CodecSurfacePboPipeline.kt\ncom/heytap/health/video/internal/export/CodecSurfacePboPipeline\n*L\n1126#1:1691,6\n1259#1:1697,6\n1405#1:1703\n1405#1:1704,2\n1458#1:1730\n1458#1:1731,2\n1436#1:1706,8\n1443#1:1714,8\n1448#1:1722,8\n*E\n"})
/* loaded from: classes10.dex */
public final class qc3 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final ExportPresentationShapeOptions presentationShape;

    /* renamed from: A0, reason: from kotlin metadata */
    @Nullable
    public final DepthStaticLayerExportSource staticLayerExport;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: B0, reason: from kotlin metadata */
    @Nullable
    public final DepthBackgroundExportSource backgroundPlateExport;

    /* renamed from: C, reason: from kotlin metadata */
    public int rotationDegrees;

    /* renamed from: C0, reason: from kotlin metadata */
    public final boolean needsSourceSupersample;

    /* renamed from: D, reason: from kotlin metadata */
    public volatile int colorStandard;

    /* renamed from: D0, reason: from kotlin metadata */
    @Nullable
    public final za7.Programs staticExportPrograms;

    /* renamed from: E, reason: from kotlin metadata */
    public volatile int colorTransfer;

    /* renamed from: E0, reason: from kotlin metadata */
    public final int staticExportBgTexId;

    /* renamed from: F, reason: from kotlin metadata */
    public float minDisplayLuminance;

    /* renamed from: F0, reason: from kotlin metadata */
    public final int staticExportFgTexId;

    /* renamed from: G, reason: from kotlin metadata */
    public float maxDisplayLuminance;

    /* renamed from: G0, reason: from kotlin metadata */
    public final boolean useStaticLayerExport;

    /* renamed from: H, reason: from kotlin metadata */
    public float hdrPeakLuminance;

    /* renamed from: H0, reason: from kotlin metadata */
    public final boolean useStaticBgPlateExport;

    /* renamed from: I, reason: from kotlin metadata */
    public int shaderColorTransfer;

    /* renamed from: I0, reason: from kotlin metadata */
    @NotNull
    public final Object frameLock;

    /* renamed from: J0, reason: from kotlin metadata */
    public int pendingFrames;

    /* renamed from: K0, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    /* renamed from: L, reason: from kotlin metadata */
    public float toneMapExposureGainValue;

    /* renamed from: L0, reason: from kotlin metadata */
    @NotNull
    public final TextureWindowState samplingWindow;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Lazy thumbnailRenderer;

    /* renamed from: M0, reason: from kotlin metadata */
    public final float visibleWidth;

    /* renamed from: N0, reason: from kotlin metadata */
    public final float visibleHeight;

    /* renamed from: O0, reason: from kotlin metadata */
    public final float panX;

    /* renamed from: P0, reason: from kotlin metadata */
    public final float panY;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final xb3 bitmapRenderer;

    /* renamed from: Q0, reason: from kotlin metadata */
    @NotNull
    public final float[] cutoutColorRgb;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final CodecSurfacePboEncoderSink encoderSink;

    /* renamed from: R0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: S0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: T0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer encoderBlitUvBuffer;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public va7 phaseTiming;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final wa7 egl;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final ExportSplitPrograms programs;

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public xl6.Handles outlineHandles;

    /* renamed from: d0, reason: from kotlin metadata */
    public final int sourceTexId;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final SurfaceTexture sourceSurfaceTexture;

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final Surface decoderSurface;

    /* renamed from: g0, reason: from kotlin metadata */
    public final int fboId;

    /* renamed from: h0, reason: from kotlin metadata */
    public final int fboTexId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: i0, reason: from kotlin metadata */
    public final int finalFboId;

    /* renamed from: j, reason: from kotlin metadata */
    public final int sourceWidth;

    /* renamed from: j0, reason: from kotlin metadata */
    public final int finalFboTexId;

    /* renamed from: k, reason: from kotlin metadata */
    public final int sourceHeight;

    /* renamed from: k0, reason: from kotlin metadata */
    public int downstageTexA;

    /* renamed from: l, reason: from kotlin metadata */
    public final int outWidth;

    /* renamed from: l0, reason: from kotlin metadata */
    public int downstageFboA;

    /* renamed from: m, reason: from kotlin metadata */
    public final int outHeight;

    /* renamed from: m0, reason: from kotlin metadata */
    public int downstageTexB;

    /* renamed from: n, reason: from kotlin metadata */
    public final int renderWidth;

    /* renamed from: n0, reason: from kotlin metadata */
    public int downstageFboB;

    /* renamed from: o, reason: from kotlin metadata */
    public final int renderHeight;

    /* renamed from: o0, reason: from kotlin metadata */
    public int downstageWA;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean slotMaskExportEnabled;

    /* renamed from: p0, reason: from kotlin metadata */
    public int downstageHA;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean cutoutEnabled;

    /* renamed from: q0, reason: from kotlin metadata */
    public int downstageWB;

    /* renamed from: r, reason: from kotlin metadata */
    public final boolean userMaskEffectEnabled;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public int downstageHB;

    /* renamed from: s, reason: from kotlin metadata */
    public final float maskThreshold;

    /* renamed from: s0, reason: from kotlin metadata */
    public final int hdrStagingFboId;

    /* renamed from: t, reason: from kotlin metadata */
    public final float maskSoftness;

    /* renamed from: t0, reason: from kotlin metadata */
    public final int hdrStagingTexId;

    /* renamed from: u, reason: from kotlin metadata */
    public final boolean useSplitVideoSampling;

    /* renamed from: u0, reason: from kotlin metadata */
    public final int shapeFboId;

    /* renamed from: v, reason: from kotlin metadata */
    public final boolean fusedStageHalfBgMode;

    /* renamed from: v0, reason: from kotlin metadata */
    public final int shapeFboTexId;

    /* renamed from: w, reason: from kotlin metadata */
    public final boolean isFusedStage;

    /* renamed from: w0, reason: from kotlin metadata */
    public int overlayTexId;

    /* renamed from: x, reason: from kotlin metadata */
    public final boolean depthEffectEnabled;

    /* renamed from: x0, reason: from kotlin metadata */
    public int fgSlotMaskTexId;

    /* renamed from: y, reason: from kotlin metadata */
    public final boolean outlineEffectEnabled;

    /* renamed from: y0, reason: from kotlin metadata */
    public int bgSlotMaskTexId;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final OutlineMaskParams outlineParams;

    /* renamed from: z0, reason: from kotlin metadata */
    public int placeholderMaskTexId;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/qc3$a;", "", "", "slotMaskTexId", "", "slotMaskModeOn", "slotBgMaskTexId", "slotBgMaskModeOn", "<init>", "(IZIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "Z", "c", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.qc3$a, reason: from toString */
    public static final /* data */ class OutlineExportMaskSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int slotMaskTexId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean slotMaskModeOn;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int slotBgMaskTexId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean slotBgMaskModeOn;

        public OutlineExportMaskSelection(int i, boolean z, int i2, boolean z2) {
            this.slotMaskTexId = i;
            this.slotMaskModeOn = z;
            this.slotBgMaskTexId = i2;
            this.slotBgMaskModeOn = z2;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSlotBgMaskModeOn() {
            return this.slotBgMaskModeOn;
        }

        /* renamed from: b, reason: from getter */
        public final int getSlotBgMaskTexId() {
            return this.slotBgMaskTexId;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getSlotMaskModeOn() {
            return this.slotMaskModeOn;
        }

        /* renamed from: d, reason: from getter */
        public final int getSlotMaskTexId() {
            return this.slotMaskTexId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OutlineExportMaskSelection)) {
                return false;
            }
            OutlineExportMaskSelection outlineExportMaskSelection = (OutlineExportMaskSelection) other;
            return this.slotMaskTexId == outlineExportMaskSelection.slotMaskTexId && this.slotMaskModeOn == outlineExportMaskSelection.slotMaskModeOn && this.slotBgMaskTexId == outlineExportMaskSelection.slotBgMaskTexId && this.slotBgMaskModeOn == outlineExportMaskSelection.slotBgMaskModeOn;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.slotMaskTexId) * 31) + Boolean.hashCode(this.slotMaskModeOn)) * 31) + Integer.hashCode(this.slotBgMaskTexId)) * 31) + Boolean.hashCode(this.slotBgMaskModeOn);
        }

        @NotNull
        public String toString() {
            return "OutlineExportMaskSelection(slotMaskTexId=" + this.slotMaskTexId + ", slotMaskModeOn=" + this.slotMaskModeOn + ", slotBgMaskTexId=" + this.slotBgMaskTexId + ", slotBgMaskModeOn=" + this.slotBgMaskModeOn + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ExportCascadedBoxDownsample.Kind.values().length];
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BOX_HALF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BICUBIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BILINEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DepthSegment.values().length];
            try {
                iArr2[DepthSegment.BACKGROUND_PLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DepthSegment.PORTRAIT_SUBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public qc3(@NotNull Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull TextureWindowState textureWindowState, boolean z, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z2, @NotNull String cutoutColorHex, boolean z3, float f, float f2, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, @NotNull OutlineMaskParams outlineParams, @NotNull ExportPresentationShapeOptions presentationShape, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z9) {
        rj5 rj5Var;
        RectF rectFD;
        wm5 wm5Var;
        float[] fArr;
        int i9;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textureWindowState, "textureWindowState");
        Intrinsics.checkNotNullParameter(cutoutColorHex, "cutoutColorHex");
        Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
        Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
        this.context = context;
        this.sourceWidth = i;
        this.sourceHeight = i2;
        this.outWidth = i3;
        this.outHeight = i4;
        this.renderWidth = i5;
        this.renderHeight = i6;
        this.slotMaskExportEnabled = z;
        this.cutoutEnabled = z2;
        this.userMaskEffectEnabled = z3;
        this.maskThreshold = f;
        this.maskSoftness = f2;
        this.useSplitVideoSampling = z4;
        this.fusedStageHalfBgMode = z5;
        this.isFusedStage = z6;
        this.depthEffectEnabled = z7;
        this.outlineEffectEnabled = z8;
        this.outlineParams = outlineParams;
        this.presentationShape = presentationShape;
        this.TAG = "CodecSurfacePboPipeline";
        this.rotationDegrees = VideoOrientation.a.f(i7);
        this.colorStandard = 1;
        this.colorTransfer = i8;
        this.minDisplayLuminance = 0.05f;
        this.maxDisplayLuminance = 1000.0f;
        this.hdrPeakLuminance = 1000.0f;
        this.shaderColorTransfer = i8;
        this.toneMapExposureGainValue = 1.0f;
        this.thumbnailRenderer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ic3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qc3.v1(this.i);
            }
        });
        this.bitmapRenderer = new xb3(this);
        this.encoderSink = new CodecSurfacePboEncoderSink(this);
        this.egl = new wa7(i3, i4, z9, null, 8, null);
        this.staticLayerExport = depthStaticLayerExportSource;
        this.backgroundPlateExport = depthBackgroundExportSource;
        boolean z10 = i5 > i3 || i6 > i4;
        this.needsSourceSupersample = z10;
        this.useStaticLayerExport = depthStaticLayerExportSource != null;
        this.useStaticBgPlateExport = depthBackgroundExportSource != null && depthStaticLayerExportSource == null;
        this.frameLock = new Object();
        float[] fArr2 = new float[16];
        this.texMatrix = fArr2;
        rj5 rj5Var2 = rj5.a;
        boolean z11 = z10;
        if (bitmap2 != null) {
            rectFD = rj5.d(rj5Var2, bitmap2, 0, 0, 6, null);
            rj5Var = rj5Var2;
        } else {
            rj5Var = rj5Var2;
            rectFD = null;
        }
        TextureWindowState textureWindowStateB = rj5.b(rj5Var, textureWindowState, rectFD, false, 4, null);
        this.samplingWindow = textureWindowStateB;
        this.visibleWidth = textureWindowStateB.getVisibleWidth();
        this.visibleHeight = textureWindowStateB.getVisibleHeight();
        this.panX = textureWindowStateB.getPanX();
        this.panY = textureWindowStateB.getPanY();
        wm5 wm5Var2 = wm5.a;
        this.cutoutColorRgb = wm5Var2.j(cutoutColorHex);
        if (textureWindowStateB.getVisibleWidth() == textureWindowState.getVisibleWidth() && textureWindowStateB.getVisibleHeight() == textureWindowState.getVisibleHeight() && textureWindowStateB.getPanX() == textureWindowState.getPanX() && textureWindowStateB.getPanY() == textureWindowState.getPanY()) {
            fArr = fArr2;
            wm5Var = wm5Var2;
        } else {
            wm5Var = wm5Var2;
            float visibleWidth = textureWindowState.getVisibleWidth();
            float visibleHeight = textureWindowState.getVisibleHeight();
            float panX = textureWindowState.getPanX();
            float panY = textureWindowState.getPanY();
            float visibleWidth2 = textureWindowStateB.getVisibleWidth();
            float visibleHeight2 = textureWindowStateB.getVisibleHeight();
            float panX2 = textureWindowStateB.getPanX();
            float panY2 = textureWindowStateB.getPanY();
            boolean z12 = bitmap2 != null;
            StringBuilder sb = new StringBuilder();
            fArr = fArr2;
            sb.append("textureWindow clamped in=");
            sb.append(visibleWidth);
            sb.append("x");
            sb.append(visibleHeight);
            sb.append(" pan=");
            sb.append(panX);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(panY);
            sb.append(" → out=");
            sb.append(visibleWidth2);
            sb.append("x");
            sb.append(visibleHeight2);
            sb.append(" pan=");
            sb.append(panX2);
            sb.append(Consistents.CONTACT_DOS);
            sb.append(panY2);
            sb.append(" hasBgMaskLimit=");
            sb.append(z12);
            tho.d("CodecSurfacePboPipeline", sb.toString());
        }
        na7 na7Var = na7.a;
        this.vertexBuffer = na7Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.uvBuffer = na7Var.c(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.encoderBlitUvBuffer = na7Var.c(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        int iB = na7Var.b();
        this.sourceTexId = iB;
        SurfaceTexture surfaceTexture = new SurfaceTexture(iB);
        surfaceTexture.setDefaultBufferSize(i, i2);
        Handler handlerF = ExportGl.a.f();
        if (handlerF != null) {
            surfaceTexture.setOnFrameAvailableListener(this, handlerF);
        } else {
            surfaceTexture.setOnFrameAvailableListener(this);
        }
        surfaceTexture.getTransformMatrix(fArr);
        this.sourceSurfaceTexture = surfaceTexture;
        this.decoderSurface = new Surface(surfaceTexture);
        int iG = na7Var.g(i5, i6);
        this.fboTexId = iG;
        this.fboId = na7Var.d(iG);
        if (z11) {
            i9 = i3;
            i10 = i4;
            int iG2 = na7Var.g(i9, i10);
            this.finalFboTexId = iG2;
            this.finalFboId = na7Var.d(iG2);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i5 / 2, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i6 / 2, 1);
            int iG3 = na7Var.g(iCoerceAtLeast, iCoerceAtLeast2);
            this.downstageTexA = iG3;
            this.downstageFboA = na7Var.d(iG3);
            this.downstageWA = iCoerceAtLeast;
            this.downstageHA = iCoerceAtLeast2;
            int iG4 = na7Var.g(iCoerceAtLeast, iCoerceAtLeast2);
            this.downstageTexB = iG4;
            this.downstageFboB = na7Var.d(iG4);
            this.downstageWB = iCoerceAtLeast;
            this.downstageHB = iCoerceAtLeast2;
            tho.d("CodecSurfacePboPipeline", "sourceSupersample compose=" + i5 + "x" + i6 + " final=" + i9 + "x" + i10 + " downsample=cascadedBox2x");
            i11 = 0;
        } else {
            i9 = i3;
            i10 = i4;
            i11 = 0;
            this.finalFboTexId = 0;
            this.finalFboId = 0;
        }
        if (presentationShape.c()) {
            int iG5 = na7Var.g(i9, i10);
            this.shapeFboTexId = iG5;
            this.shapeFboId = na7Var.d(iG5);
        } else {
            this.shapeFboTexId = i11;
            this.shapeFboId = i11;
        }
        ExportSplitPrograms.Bundle bundleA = ExportSplitPrograms.INSTANCE.a(context, z, s1(), bitmap, bitmap2, z3, new Function1() { // from class: com.oplus.aiunit.vision.jc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(qc3.p((Bitmap) obj));
            }
        });
        ExportSplitPrograms programs = bundleA.getPrograms();
        this.programs = programs;
        this.fgSlotMaskTexId = bundleA.getFgSlotMaskTexId();
        this.bgSlotMaskTexId = bundleA.getBgSlotMaskTexId();
        this.placeholderMaskTexId = wm5Var.e();
        this.maxDisplayLuminance = bundleA.getMaxDisplayLuminance();
        if (programs.getToneMap2d() != null) {
            int iG6 = na7Var.g(i5, i6);
            this.hdrStagingTexId = iG6;
            this.hdrStagingFboId = na7Var.d(iG6);
        } else {
            this.hdrStagingTexId = 0;
            this.hdrStagingFboId = 0;
        }
        if (depthStaticLayerExportSource != null) {
            this.staticExportPrograms = za7.a.d();
            int iR = R();
            this.staticExportBgTexId = iR;
            int iR2 = R();
            this.staticExportFgTexId = iR2;
            GLES20.glBindTexture(3553, iR);
            GLUtils.texImage2D(3553, 0, depthStaticLayerExportSource.getBackground(), 0);
            GLES20.glBindTexture(3553, iR2);
            GLUtils.texImage2D(3553, 0, depthStaticLayerExportSource.getForeground(), 0);
            GLES20.glBindTexture(3553, 0);
            return;
        }
        if (depthBackgroundExportSource == null) {
            this.staticExportPrograms = null;
            this.staticExportBgTexId = 0;
            this.staticExportFgTexId = 0;
            return;
        }
        this.staticExportPrograms = za7.a.d();
        int iR3 = R();
        this.staticExportBgTexId = iR3;
        this.staticExportFgTexId = 0;
        GLES20.glBindTexture(3553, iR3);
        GLUtils.texImage2D(3553, 0, depthBackgroundExportSource.getBackground(), 0);
        GLES20.glBindTexture(3553, 0);
    }

    public static final Unit B(qc3 qc3Var, qa7 s) {
        Intrinsics.checkNotNullParameter(s, "s");
        s.M(true);
        try {
            qc3Var.X(s);
            s.M(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            s.M(false);
            throw th;
        }
    }

    public static final Unit C(qc3 qc3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qc3Var.X(it);
        return Unit.INSTANCE;
    }

    public static final Unit D(qc3 qc3Var, qa7 s) {
        Intrinsics.checkNotNullParameter(s, "s");
        float maskSoftness = s.getMaskSoftness();
        s.N(0.0f);
        try {
            qc3Var.Y(s);
            s.N(maskSoftness);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            s.N(maskSoftness);
            throw th;
        }
    }

    public static final Unit E(qc3 qc3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qc3Var.Y(it);
        return Unit.INSTANCE;
    }

    public static final Unit F(qc3 qc3Var, qa7 qa7Var) {
        Intrinsics.checkNotNullParameter(qa7Var, "<unused var>");
        c0(qc3Var, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit G(qc3 qc3Var) {
        qc3Var.t(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ qa7 H0(qc3 qc3Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return qc3Var.G0(z, z2);
    }

    public static /* synthetic */ int I(qc3 qc3Var, Bitmap bitmap, Bitmap bitmap2, boolean z, Bitmap bitmap3, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            bitmap3 = null;
        }
        return qc3Var.H(bitmap, bitmap2, z, bitmap3);
    }

    public static final Unit J(qc3 qc3Var, qa7 qa7Var) {
        Intrinsics.checkNotNullParameter(qa7Var, "<unused var>");
        c0(qc3Var, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit K(qc3 qc3Var) {
        qc3Var.t(true);
        return Unit.INSTANCE;
    }

    public static final Unit L(qc3 qc3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qc3Var.X(it);
        return Unit.INSTANCE;
    }

    public static final Unit M(qc3 qc3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qc3Var.Y(it);
        return Unit.INSTANCE;
    }

    public static final Unit N(qc3 qc3Var, qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        qc3Var.a0(it);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Bitmap Q0(qc3 qc3Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return qc3Var.P0(z);
    }

    public static /* synthetic */ Bitmap S0(qc3 qc3Var, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return qc3Var.R0(bitmap, z);
    }

    public static /* synthetic */ void U0(qc3 qc3Var, EGLSurface eGLSurface, long j, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        qc3Var.T0(eGLSurface, j, bitmap, z);
    }

    public static /* synthetic */ Bitmap W0(qc3 qc3Var, Bitmap bitmap, Bitmap bitmap2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return qc3Var.V0(bitmap, bitmap2, z);
    }

    public static /* synthetic */ void Y0(qc3 qc3Var, EGLSurface eGLSurface, long j, Bitmap bitmap, Bitmap bitmap2, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        qc3Var.X0(eGLSurface, j, bitmap, bitmap2, z);
    }

    public static /* synthetic */ void c0(qc3 qc3Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = qc3Var.t1();
        }
        qc3Var.b0(z);
    }

    public static /* synthetic */ qa7 h0(qc3 qc3Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return qc3Var.g0(z, z2);
    }

    public static final int p(Bitmap bitmap) {
        return ugj.a.c(bitmap);
    }

    public static final Unit s(qc3 qc3Var, int i, int i2, int i3) {
        int iA = ya7.a(i3, qc3Var.placeholderMaskTexId);
        if (i2 >= 0 && iA != 0) {
            GLES20.glActiveTexture(i);
            GLES20.glBindTexture(3553, iA);
            GLES20.glUniform1i(i2, i - 33984);
            GLES20.glActiveTexture(33984);
        }
        return Unit.INSTANCE;
    }

    public static final Unit u(qc3 qc3Var) {
        xa7.a.a(H0(qc3Var, false, false, 3, null), qc3Var.needsSourceSupersample ? qc3Var.finalFboTexId : qc3Var.fboTexId, qc3Var.shapeFboId, cwe.a.a(qc3Var.presentationShape.getSpec().getShape()), qc3Var.presentationShape.a(qc3Var.outWidth, qc3Var.outHeight));
        return Unit.INSTANCE;
    }

    public static final ged v1(qc3 qc3Var) {
        return new ged(qc3Var);
    }

    public static /* synthetic */ boolean x(qc3 qc3Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 200;
        }
        return qc3Var.w(j);
    }

    public final boolean A() {
        return (this.programs.getToneMap2d() == null || this.hdrStagingFboId == 0 || !E0()) ? false : true;
    }

    public final ged A0() {
        return (ged) this.thumbnailRenderer.getValue();
    }

    /* renamed from: B0, reason: from getter */
    public final boolean getUseStaticBgPlateExport() {
        return this.useStaticBgPlateExport;
    }

    /* renamed from: C0, reason: from getter */
    public final boolean getUseStaticLayerExport() {
        return this.useStaticLayerExport;
    }

    public final void D0(String stage) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            tho.e(this.TAG, "awaitAndUpdateFrame " + stage + " glError=0x" + Integer.toHexString(iGlGetError) + " windowSurface=" + this.egl.getUsesWindowSurface());
        }
    }

    public final boolean E0() {
        if (this.colorStandard != 6) {
            return false;
        }
        int i = this.shaderColorTransfer;
        return i == 6 || i == 7;
    }

    public final int F0() {
        return this.presentationShape.c() ? this.shapeFboTexId : this.needsSourceSupersample ? this.finalFboTexId : this.fboTexId;
    }

    @NotNull
    public final qa7 G0(boolean skipSlotOutsidePreview, boolean outlineSlotBaseBeforeDepth) {
        return new qa7(this.sourceTexId, this.needsSourceSupersample ? this.finalFboId : this.fboId, this.outWidth, this.outHeight, this.texMatrix, this.vertexBuffer, this.uvBuffer, this.encoderBlitUvBuffer, this.visibleWidth, this.visibleHeight, this.panX, this.panY, this.rotationDegrees, this.colorTransfer, this.shaderColorTransfer, this.maskThreshold, this.maskSoftness, this.userMaskEffectEnabled, this.cutoutEnabled, this.cutoutColorRgb, this.depthEffectEnabled, this.outlineEffectEnabled, this.isFusedStage, this.outlineParams, this.useSplitVideoSampling || this.fusedStageHalfBgMode, skipSlotOutsidePreview, outlineSlotBaseBeforeDepth, this.fgSlotMaskTexId, this.bgSlotMaskTexId, this.placeholderMaskTexId, this.useStaticBgPlateExport, false, this.toneMapExposureGainValue, this.minDisplayLuminance, this.maxDisplayLuminance, this.hdrPeakLuminance, this.programs, this.sourceWidth, this.sourceHeight, Integer.MIN_VALUE, 0, null);
    }

    public final int H(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline, @Nullable Bitmap backgroundOverlayBitmap) {
        boolean zT1 = t1();
        qa7 qa7VarH0 = h0(this, zT1, false, 2, null);
        boolean zT0 = t0();
        return v97.a.g(qa7VarH0, belowOverlayBitmap, aboveOverlayBitmap, this.overlayTexId, zT0 ? new Function1() { // from class: com.oplus.aiunit.vision.pc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.B(this.i, (qa7) obj);
            }
        } : new Function1() { // from class: com.oplus.aiunit.vision.cc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.C(this.i, (qa7) obj);
            }
        }, zT0 ? new Function1() { // from class: com.oplus.aiunit.vision.dc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.D(this.i, (qa7) obj);
            }
        } : new Function1() { // from class: com.oplus.aiunit.vision.ec3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.E(this.i, (qa7) obj);
            }
        }, zT1 ? new Function1() { // from class: com.oplus.aiunit.vision.fc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.F(this.i, (qa7) obj);
            }
        } : null, applyOutline ? new Function0() { // from class: com.oplus.aiunit.vision.gc3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qc3.G(this.i);
            }
        } : null, backgroundOverlayBitmap);
    }

    public final int I0() {
        return this.presentationShape.c() ? this.shapeFboId : this.needsSourceSupersample ? this.finalFboId : this.fboId;
    }

    public final boolean J0() {
        return !this.presentationShape.c();
    }

    public final void K0(@NotNull EGLSurface encoderSurface, long ptsUs, @NotNull ExportFrameTrack track, @Nullable DepthSegment base, @NotNull List<OverlayBlit> blits, @NotNull mzd textures, boolean portraitIncludesDepthBase, boolean applyOutline) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Intrinsics.checkNotNullParameter(textures, "textures");
        P(track, base, blits, textures, portraitIncludesDepthBase, applyOutline);
        this.encoderSink.i(encoderSurface, ptsUs);
    }

    public final void L0() {
        k0();
        this.sourceSurfaceTexture.setOnFrameAvailableListener(null);
        this.decoderSurface.release();
        this.sourceSurfaceTexture.release();
        GLES20.glDeleteProgram(this.programs.getBgProgram());
        GLES20.glDeleteProgram(this.programs.getPortraitProgram());
        GLES20.glDeleteProgram(this.programs.getNormalProgram());
        GLES20.glDeleteProgram(this.programs.getOesRawCopyProgram());
        GLES20.glDeleteProgram(this.programs.getBgSdrProgram());
        GLES20.glDeleteProgram(this.programs.getPortraitSdrProgram());
        if (this.programs.getBgMaskedSdrProgram() != 0) {
            GLES20.glDeleteProgram(this.programs.getBgMaskedSdrProgram());
        }
        if (this.programs.getPortraitMaskedSdrProgram() != 0) {
            GLES20.glDeleteProgram(this.programs.getPortraitMaskedSdrProgram());
        }
        int i = this.fgSlotMaskTexId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.fgSlotMaskTexId = 0;
        }
        int i2 = this.bgSlotMaskTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.bgSlotMaskTexId = 0;
        }
        int i3 = this.placeholderMaskTexId;
        if (i3 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.placeholderMaskTexId = 0;
        }
        GLES20.glDeleteProgram(this.programs.getLegacyNormalSdrProgram());
        if (this.programs.getNormalSdrProgram() != this.programs.getLegacyNormalSdrProgram()) {
            GLES20.glDeleteProgram(this.programs.getNormalSdrProgram());
        }
        ExportSplitPrograms.ToneMap2dProgramHandles toneMap2d = this.programs.getToneMap2d();
        if (toneMap2d != null) {
            GLES20.glDeleteProgram(toneMap2d.getProgram());
        }
        GLES20.glDeleteProgram(this.programs.getOverlayBlitProgram());
        if (this.programs.getBox2xDownsampleProgram() != 0) {
            GLES20.glDeleteProgram(this.programs.getBox2xDownsampleProgram());
        }
        if (this.programs.getBicubicDownsampleProgram() != 0) {
            GLES20.glDeleteProgram(this.programs.getBicubicDownsampleProgram());
        }
        if (this.programs.getPresentationShapeBlitProgram() != 0) {
            GLES20.glDeleteProgram(this.programs.getPresentationShapeBlitProgram());
        }
        int i4 = this.shapeFboTexId;
        if (i4 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i4}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.shapeFboId}, 0);
        }
        int i5 = this.finalFboTexId;
        if (i5 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i5}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.finalFboId}, 0);
        }
        int i6 = this.downstageTexA;
        if (i6 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i6}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.downstageFboA}, 0);
            this.downstageTexA = 0;
            this.downstageFboA = 0;
        }
        int i7 = this.downstageTexB;
        if (i7 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i7}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.downstageFboB}, 0);
            this.downstageTexB = 0;
            this.downstageFboB = 0;
        }
        int i8 = this.hdrStagingTexId;
        if (i8 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i8}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.hdrStagingFboId}, 0);
        }
        int i9 = this.overlayTexId;
        if (i9 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i9}, 0);
            this.overlayTexId = 0;
        }
        xl6.a.c(this.outlineHandles);
        this.outlineHandles = null;
        za7.Programs programs = this.staticExportPrograms;
        if (programs != null) {
            GLES20.glDeleteProgram(programs.getBgProgram());
            GLES20.glDeleteProgram(programs.getFgProgram());
        }
        int i10 = this.staticExportBgTexId;
        if (i10 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        }
        int i11 = this.staticExportFgTexId;
        if (i11 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i11}, 0);
        }
        GLES20.glDeleteTextures(1, new int[]{this.sourceTexId}, 0);
        GLES20.glDeleteTextures(1, new int[]{this.fboTexId}, 0);
        GLES20.glDeleteFramebuffers(1, new int[]{this.fboId}, 0);
        this.egl.i();
    }

    public final void M0(@Nullable EGLSurface eglSurface) {
        this.encoderSink.j(eglSurface);
    }

    @NotNull
    public final Bitmap N0() {
        return this.bitmapRenderer.g();
    }

    public final int O(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        boolean zT1 = t1();
        qa7 qa7VarH0 = h0(this, zT1, false, 2, null);
        Function1<? super qa7, Unit> function1 = zT1 ? new Function1() { // from class: com.oplus.aiunit.vision.kc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.J(this.i, (qa7) obj);
            }
        } : null;
        Function0<Unit> function0 = applyOutline ? new Function0() { // from class: com.oplus.aiunit.vision.lc3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qc3.K(this.i);
            }
        } : null;
        return this.useStaticBgPlateExport ? v97.h(v97.a, qa7VarH0, belowOverlayBitmap, aboveOverlayBitmap, this.overlayTexId, new Function1() { // from class: com.oplus.aiunit.vision.mc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.L(this.i, (qa7) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.M(this.i, (qa7) obj);
            }
        }, function1, function0, null, 256, null) : v97.a.l(qa7VarH0, belowOverlayBitmap, aboveOverlayBitmap, this.overlayTexId, new Function1() { // from class: com.oplus.aiunit.vision.oc3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qc3.N(this.i, (qa7) obj);
            }
        }, function1, function0);
    }

    @NotNull
    public final Bitmap O0() {
        return A0().a();
    }

    public final void P(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, @NotNull List<OverlayBlit> blits, @NotNull mzd textures, boolean portraitIncludesDepthBase, boolean applyOutline) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Intrinsics.checkNotNullParameter(textures, "textures");
        boolean z = base != null && t1();
        qa7 qa7VarH0 = h0(this, z, false, 2, null);
        xa7.a.b(qa7VarH0);
        float fCoerceAtLeast = this.renderWidth / RangesKt.coerceAtLeast(this.outWidth, 1);
        float fCoerceAtLeast2 = this.renderHeight / RangesKt.coerceAtLeast(this.outHeight, 1);
        List<OverlayBlit> list = blits;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((OverlayBlit) obj).getBelowBase()) {
                arrayList.add(obj);
            }
        }
        e0(qa7VarH0, arrayList, textures, fCoerceAtLeast, fCoerceAtLeast2);
        if (z) {
            c0(this, false, 1, null);
        }
        int i = base == null ? -1 : b.$EnumSwitchMapping$1[base.ordinal()];
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!this.slotMaskExportEnabled) {
                    v97 v97Var = v97.a;
                    GLES20.glEnable(3042);
                    GLES20.glBlendFunc(1, 771);
                    try {
                        a0(qa7VarH0);
                        GLES20.glDisable(3042);
                    } finally {
                    }
                } else if (portraitIncludesDepthBase) {
                    qa7VarH0.M(true);
                    try {
                        X(qa7VarH0);
                        qa7VarH0.M(false);
                        float maskSoftness = qa7VarH0.getMaskSoftness();
                        qa7VarH0.N(0.0f);
                        try {
                            v97 v97Var2 = v97.a;
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(1, 771);
                            try {
                                Y(qa7VarH0);
                                GLES20.glDisable(3042);
                                qa7VarH0.N(maskSoftness);
                            } finally {
                            }
                        } catch (Throwable th) {
                            qa7VarH0.N(maskSoftness);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        qa7VarH0.M(false);
                        throw th2;
                    }
                } else {
                    v97 v97Var3 = v97.a;
                    GLES20.glEnable(3042);
                    GLES20.glBlendFunc(1, 771);
                    try {
                        Y(qa7VarH0);
                    } finally {
                    }
                }
            } else if (this.depthEffectEnabled || !this.slotMaskExportEnabled) {
                V(qa7VarH0);
            } else {
                Z(qa7VarH0);
            }
        }
        t(applyOutline);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!((OverlayBlit) obj2).getBelowBase()) {
                arrayList2.add(obj2);
            }
        }
        e0(qa7VarH0, arrayList2, textures, fCoerceAtLeast, fCoerceAtLeast2);
        xa7.a.H();
    }

    @NotNull
    public final Bitmap P0(boolean applyOutline) {
        return this.bitmapRenderer.h(applyOutline);
    }

    public final void Q(@Nullable Bitmap aboveOverlayBitmap) {
        if (this.cutoutEnabled) {
            this.overlayTexId = I(this, null, aboveOverlayBitmap, false, null, 12, null);
            return;
        }
        qa7 qa7VarH0 = h0(this, false, false, 3, null);
        xa7 xa7Var = xa7.a;
        xa7Var.b(qa7VarH0);
        i0(qa7VarH0);
        int[] iArr = {this.overlayTexId};
        v97.a.q(qa7VarH0, aboveOverlayBitmap, iArr);
        this.overlayTexId = iArr[0];
        xa7Var.H();
    }

    public final int R() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    @NotNull
    public final Bitmap R0(@Nullable Bitmap backgroundOverlayBitmap, boolean applyOutline) {
        return this.bitmapRenderer.i(backgroundOverlayBitmap, applyOutline);
    }

    @NotNull
    public final EGLSurface S(@NotNull Surface inputSurface) {
        Intrinsics.checkNotNullParameter(inputSurface, "inputSurface");
        return this.encoderSink.h(inputSurface);
    }

    public final void T() {
        this.egl.a();
    }

    public final void T0(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap backgroundOverlayBitmap, boolean applyOutline) {
        this.encoderSink.l(encoderSurface, ptsUs, backgroundOverlayBitmap, applyOutline);
    }

    public final void U() {
        if (this.needsSourceSupersample) {
            va7 va7Var = this.phaseTiming;
            if (va7Var == null) {
                j1();
                return;
            }
            long jNanoTime = System.nanoTime();
            try {
                j1();
                Unit unit = Unit.INSTANCE;
            } finally {
                va7Var.a("downsample", System.nanoTime() - jNanoTime);
            }
        }
    }

    public final void V(@NotNull qa7 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.useStaticLayerExport) {
            za7 za7Var = za7.a;
            za7.Programs programs = this.staticExportPrograms;
            Intrinsics.checkNotNull(programs);
            int bgProgram = programs.getBgProgram();
            int i = this.staticExportBgTexId;
            DepthStaticLayerExportSource depthStaticLayerExportSource = this.staticLayerExport;
            za7.g(za7Var, state, bgProgram, i, depthStaticLayerExportSource != null ? depthStaticLayerExportSource.getBackgroundAlpha() : 1.0f, false, false, 48, null);
            return;
        }
        if (this.useStaticBgPlateExport) {
            W(state);
        } else if (u1()) {
            b0(false);
        } else {
            xa7.z(xa7.a, state, this.programs.getBgSdrProgram(), 0, 4, null);
        }
    }

    @NotNull
    public final Bitmap V0(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        return this.bitmapRenderer.k(belowOverlayBitmap, aboveOverlayBitmap, applyOutline);
    }

    public final void W(@NotNull qa7 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        za7.Programs programs = this.staticExportPrograms;
        if (programs == null) {
            return;
        }
        za7 za7Var = za7.a;
        int bgProgram = programs.getBgProgram();
        int i = this.staticExportBgTexId;
        DepthBackgroundExportSource depthBackgroundExportSource = this.backgroundPlateExport;
        za7Var.f(state, bgProgram, i, depthBackgroundExportSource != null ? depthBackgroundExportSource.getBackgroundAlpha() : 1.0f, false, true);
    }

    public final void X(qa7 state) {
        if (this.useStaticLayerExport) {
            i0(state);
        } else {
            xa7.a.y(state, this.programs.getBgMaskedSdrProgram(), this.bgSlotMaskTexId);
        }
    }

    public final void X0(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.encoderSink.m(encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap, applyOutline);
    }

    public final void Y(qa7 state) {
        if (this.useStaticLayerExport) {
            j0(state);
        } else {
            xa7.a.y(state, this.programs.getPortraitMaskedSdrProgram(), this.fgSlotMaskTexId);
        }
    }

    public final void Z(@NotNull qa7 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.useStaticBgPlateExport) {
            W(state);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
        }
        xa7 xa7Var = xa7.a;
        xa7Var.G();
        xa7Var.y(state, k1(), this.bgSlotMaskTexId);
        GLES20.glDisable(3042);
    }

    @NotNull
    public final Bitmap Z0(@Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        return this.bitmapRenderer.l(aboveOverlayBitmap, applyOutline);
    }

    public final void a0(qa7 state) {
        if (this.useStaticLayerExport) {
            j0(state);
        } else if (this.programs.getPortraitMaskedSdrProgram() == 0 || this.fgSlotMaskTexId == 0 || !state.getUserMaskEffectEnabled()) {
            xa7.z(xa7.a, state, this.programs.getPortraitSdrProgram(), 0, 4, null);
        } else {
            xa7.a.y(state, this.programs.getPortraitMaskedSdrProgram(), this.fgSlotMaskTexId);
        }
    }

    public final void a1(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.encoderSink.n(encoderSurface, ptsUs, aboveOverlayBitmap, applyOutline);
    }

    public final void b0(boolean asDepthOutlineBase) {
        qa7 qa7VarG0 = g0(asDepthOutlineBase, asDepthOutlineBase);
        Pair<Integer, Integer> pairL1 = l1();
        int iIntValue = pairL1.component1().intValue();
        int iIntValue2 = pairL1.component2().intValue();
        if (iIntValue == 0) {
            return;
        }
        xa7.a.y(qa7VarG0, iIntValue, iIntValue2);
    }

    @NotNull
    public final Bitmap b1(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        return this.bitmapRenderer.m(belowOverlayBitmap, aboveOverlayBitmap, applyOutline);
    }

    public final void c1(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, boolean applyOutline) {
        this.encoderSink.o(encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap, applyOutline);
    }

    public final void d0() {
        this.toneMapExposureGainValue = 1.0f;
        qa7 qa7VarH0 = h0(this, false, false, 3, null);
        ExportSplitPrograms.ToneMap2dProgramHandles toneMap2d = this.programs.getToneMap2d();
        if (!A()) {
            if (E0()) {
                xa7.a.E(qa7VarH0, this.programs.getLegacyNormalSdrProgram());
                return;
            } else {
                xa7.a.E(qa7VarH0, this.programs.getNormalProgram());
                return;
            }
        }
        xa7 xa7Var = xa7.a;
        xa7Var.t(qa7VarH0, this.programs.getNormalProgram(), this.hdrStagingFboId, this.renderWidth, this.renderHeight);
        int i = this.hdrStagingTexId;
        int i2 = this.fboId;
        Intrinsics.checkNotNull(toneMap2d);
        xa7Var.x(qa7VarH0, i, i2, toneMap2d);
    }

    public final void d1(@NotNull EGLSurface encoderSurface, long ptsUs) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        this.encoderSink.s(encoderSurface, ptsUs);
    }

    public final void e0(qa7 state, List<OverlayBlit> blits, mzd textures, float scaleX, float scaleY) {
        Matrix transform;
        mzd mzdVar = textures;
        for (OverlayBlit overlayBlit : blits) {
            int iX = mzdVar.x(overlayBlit.getSource());
            if (iX != 0) {
                Pair<Integer, Integer> pairW = mzdVar.w(overlayBlit.getSource());
                if (pairW != null) {
                    if (this.needsSourceSupersample) {
                        transform = new Matrix(overlayBlit.getTransform());
                        transform.postScale(scaleX, scaleY);
                    } else {
                        transform = overlayBlit.getTransform();
                    }
                    xa7.a.w(state, iX, mzdVar.t(transform, pairW.getFirst().intValue(), pairW.getSecond().intValue(), this.renderWidth, this.renderHeight), overlayBlit.getAlpha(), kyd.c(overlayBlit.getSource()) && !overlayBlit.getPremulOver(), kyd.b(overlayBlit.getSource()));
                }
            }
            mzdVar = textures;
        }
    }

    @NotNull
    public final Bitmap e1(@Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap) {
        return this.bitmapRenderer.n(belowOverlayBitmap, aboveOverlayBitmap);
    }

    public final void f0(@NotNull qa7 state, int program) {
        Intrinsics.checkNotNullParameter(state, "state");
        ExportSplitPrograms.ToneMapProgramHandles toneMap = state.getPrograms().getToneMap();
        Integer numValueOf = toneMap != null ? Integer.valueOf(toneMap.getProgram()) : null;
        if (numValueOf == null || program != numValueOf.intValue()) {
            xa7.a.E(state, program);
        } else {
            xa7.a.F(state);
        }
    }

    public final void f1(@Nullable EGLSurface encoderSurface, long ptsUs, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap) {
        this.encoderSink.t(encoderSurface, ptsUs, belowOverlayBitmap, aboveOverlayBitmap);
    }

    @NotNull
    public final qa7 g0(boolean skipSlotOutsidePreview, boolean outlineSlotBaseBeforeDepth) {
        return new qa7(this.sourceTexId, this.fboId, this.renderWidth, this.renderHeight, this.texMatrix, this.vertexBuffer, this.uvBuffer, this.encoderBlitUvBuffer, this.visibleWidth, this.visibleHeight, this.panX, this.panY, this.rotationDegrees, this.colorTransfer, this.shaderColorTransfer, this.maskThreshold, this.maskSoftness, this.userMaskEffectEnabled, this.cutoutEnabled, this.cutoutColorRgb, this.depthEffectEnabled, this.outlineEffectEnabled, this.isFusedStage, this.outlineParams, this.useSplitVideoSampling || this.fusedStageHalfBgMode, skipSlotOutsidePreview, outlineSlotBaseBeforeDepth, this.fgSlotMaskTexId, this.bgSlotMaskTexId, this.placeholderMaskTexId, this.useStaticBgPlateExport, false, this.toneMapExposureGainValue, this.minDisplayLuminance, this.maxDisplayLuminance, this.hdrPeakLuminance, this.programs, this.sourceWidth, this.sourceHeight, Integer.MIN_VALUE, 0, null);
    }

    @NotNull
    public final Bitmap g1() {
        return this.bitmapRenderer.o();
    }

    @NotNull
    public final Bitmap h1(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, @NotNull List<OverlayBlit> blits, @NotNull mzd textures, boolean portraitIncludesDepthBase, boolean applyOutline) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Intrinsics.checkNotNullParameter(textures, "textures");
        return this.bitmapRenderer.p(track, base, blits, textures, portraitIncludesDepthBase, applyOutline);
    }

    public final void i0(qa7 state) {
        za7.Programs programs = this.staticExportPrograms;
        if (programs == null) {
            return;
        }
        za7 za7Var = za7.a;
        int bgProgram = programs.getBgProgram();
        int i = this.staticExportBgTexId;
        DepthStaticLayerExportSource depthStaticLayerExportSource = this.staticLayerExport;
        za7.g(za7Var, state, bgProgram, i, depthStaticLayerExportSource != null ? depthStaticLayerExportSource.getBackgroundAlpha() : 1.0f, false, false, 48, null);
    }

    @NotNull
    public final Bitmap i1() {
        k0();
        d0();
        v();
        return this.bitmapRenderer.d();
    }

    public final void j0(qa7 state) {
        za7.Programs programs;
        if (bn5.g(state.getDepthEffectEnabled(), state.getCutoutEnabled(), state.getUserMaskEffectEnabled(), this.staticExportFgTexId) && (programs = this.staticExportPrograms) != null) {
            za7 za7Var = za7.a;
            int fgProgram = programs.getFgProgram();
            int i = this.staticExportFgTexId;
            DepthStaticLayerExportSource depthStaticLayerExportSource = this.staticLayerExport;
            za7Var.h(state, fgProgram, i, depthStaticLayerExportSource != null ? depthStaticLayerExportSource.getForegroundAlpha() : 1.0f);
        }
    }

    public final void j1() {
        int i;
        int i2;
        int i3;
        int i4;
        List<ExportCascadedBoxDownsample.Pass> listC = ExportCascadedBoxDownsample.a.c(this.renderWidth, this.renderHeight, this.outWidth, this.outHeight);
        if (listC.isEmpty()) {
            return;
        }
        qa7 qa7VarH0 = h0(this, false, false, 3, null);
        int i5 = this.fboTexId;
        int i6 = this.renderWidth;
        int i7 = this.renderHeight;
        int iA = i7;
        boolean z = true;
        int i8 = i5;
        int iB = i6;
        int i9 = 0;
        for (ExportCascadedBoxDownsample.Pass aVar : listC) {
            int i10 = i9 + 1;
            boolean z2 = i9 == CollectionsKt.getLastIndex(listC);
            if (z2) {
                i = this.finalFboId;
                i2 = this.finalFboTexId;
            } else {
                l0(z, aVar.getDestWidth(), aVar.getDestHeight());
                if (z) {
                    i = this.downstageFboA;
                    i2 = this.downstageTexA;
                } else {
                    i = this.downstageFboB;
                    i2 = this.downstageTexB;
                }
            }
            int i11 = i;
            int i12 = i2;
            int i13 = b.$EnumSwitchMapping$0[aVar.getKind().ordinal()];
            if (i13 == 1) {
                i3 = iB;
                i4 = iA;
                xa7.a.r(qa7VarH0, i8, i3, i4, i11, aVar.getDestWidth(), aVar.getDestHeight());
            } else if (i13 == 2) {
                i4 = iA;
                i3 = iB;
                xa7.a.c(qa7VarH0, i8, i3, i4, i11, aVar.getDestWidth(), aVar.getDestHeight());
            } else {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                xa7.a.s(qa7VarH0, i8, i11, aVar.getDestWidth(), aVar.getDestHeight());
                i3 = iB;
                i4 = iA;
            }
            if (z2) {
                iB = i3;
                iA = i4;
                i9 = i10;
            } else {
                iB = aVar.getDestWidth();
                iA = aVar.getDestHeight();
                z = !z;
                i9 = i10;
                i8 = i12;
            }
        }
    }

    public final void k0() {
        this.egl.b();
    }

    public final int k1() {
        return (!u1() || this.programs.getBgOutlineThenSlotMaskedSdrProgram() == 0) ? this.programs.getBgMaskedSdrProgram() : this.programs.getBgOutlineThenSlotMaskedSdrProgram();
    }

    public final void l0(boolean useA, int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (useA) {
            if (this.downstageWA == iCoerceAtLeast && this.downstageHA == iCoerceAtLeast2) {
                return;
            }
            na7.a.i(this.downstageTexA, iCoerceAtLeast, iCoerceAtLeast2);
            GLES20.glBindFramebuffer(36160, this.downstageFboA);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.downstageTexA, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.downstageWA = iCoerceAtLeast;
            this.downstageHA = iCoerceAtLeast2;
            return;
        }
        if (this.downstageWB == iCoerceAtLeast && this.downstageHB == iCoerceAtLeast2) {
            return;
        }
        na7.a.i(this.downstageTexB, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glBindFramebuffer(36160, this.downstageFboB);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.downstageTexB, 0);
        GLES20.glBindFramebuffer(36160, 0);
        this.downstageWB = iCoerceAtLeast;
        this.downstageHB = iCoerceAtLeast2;
    }

    @NotNull
    public final Pair<Integer, Integer> l1() {
        return (!this.slotMaskExportEnabled || this.programs.getBgOutlineThenSlotMaskedSdrProgram() == 0) ? this.programs.getBgOutlineSdrProgram() != 0 ? TuplesKt.to(Integer.valueOf(this.programs.getBgOutlineSdrProgram()), 0) : TuplesKt.to(0, 0) : TuplesKt.to(Integer.valueOf(this.programs.getBgOutlineThenSlotMaskedSdrProgram()), Integer.valueOf(this.bgSlotMaskTexId));
    }

    public final int m0() {
        return this.programs.getBgSdrProgram();
    }

    public final void m1(int colorStandard, int rawColorTransfer, @Nullable Float hdrPeakLuminanceNits) {
        this.colorStandard = colorStandard;
        this.shaderColorTransfer = rawColorTransfer;
        this.colorTransfer = j97.a.i(colorStandard, rawColorTransfer);
        if (hdrPeakLuminanceNits != null) {
            this.hdrPeakLuminance = RangesKt.coerceAtLeast(hdrPeakLuminanceNits.floatValue(), 100.0f);
        }
    }

    @NotNull
    /* renamed from: n0, reason: from getter */
    public final Surface getDecoderSurface() {
        return this.decoderSurface;
    }

    public final void n1(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        gp8.VideoColorInfo videoColorInfoC = gp8.a.c(format);
        m1(videoColorInfoC.getColorStandard(), videoColorInfoC.getColorTransfer(), Float.valueOf(videoColorInfoC.getHdrPeakNits()));
        tho.a(this.TAG, "tone-map uniforms shaderTransfer=" + this.shaderColorTransfer + " effective=" + videoColorInfoC.getEffectiveTransfer() + " hdrPeak=" + this.hdrPeakLuminance + " displayPeak=" + this.maxDisplayLuminance + " exposure=" + this.toneMapExposureGainValue);
    }

    @NotNull
    /* renamed from: o0, reason: from getter */
    public final wa7 getEgl() {
        return this.egl;
    }

    public final void o1(int i) {
        this.overlayTexId = i;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        synchronized (this.frameLock) {
            this.pendingFrames++;
            this.frameLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: p0, reason: from getter */
    public final int getOutHeight() {
        return this.outHeight;
    }

    public final void p1(@Nullable va7 va7Var) {
        this.phaseTiming = va7Var;
    }

    /* renamed from: q0, reason: from getter */
    public final int getOutWidth() {
        return this.outWidth;
    }

    public final void q1(int degrees) {
        this.rotationDegrees = VideoOrientation.a.f(degrees);
    }

    public final void r() {
        OutlineExportMaskSelection outlineExportMaskSelection;
        if (r1()) {
            if (this.outlineHandles == null) {
                this.outlineHandles = xl6.a.b();
            }
            xl6.Handles handles = this.outlineHandles;
            if (handles == null) {
                return;
            }
            if (handles.getProgram() == 0) {
                tho.b(this.TAG, "outline pass program link failed");
                return;
            }
            boolean z = this.depthEffectEnabled;
            if (z && this.useSplitVideoSampling) {
                outlineExportMaskSelection = new OutlineExportMaskSelection(this.fgSlotMaskTexId, this.userMaskEffectEnabled && this.fgSlotMaskTexId != 0, this.bgSlotMaskTexId, false);
            } else {
                boolean z2 = this.userMaskEffectEnabled && this.bgSlotMaskTexId != 0;
                outlineExportMaskSelection = new OutlineExportMaskSelection(this.bgSlotMaskTexId, z2, this.fgSlotMaskTexId, bn5.a(z2, this.fgSlotMaskTexId, this.cutoutEnabled, z, this.useStaticBgPlateExport));
            }
            qa7 qa7VarH0 = h0(this, false, false, 3, null);
            GLES20.glBindFramebuffer(36160, qa7VarH0.getFboId());
            GLES20.glViewport(0, 0, qa7VarH0.getOutWidth(), qa7VarH0.getOutHeight());
            xl6 xl6Var = xl6.a;
            int i = this.sourceTexId;
            float[] fArr = this.texMatrix;
            OutlineMaskParams outlineMaskParams = this.outlineParams;
            float f = this.visibleWidth;
            float f2 = this.visibleHeight;
            float f3 = this.panX;
            float f4 = this.panY;
            int i2 = this.rotationDegrees;
            int slotMaskTexId = outlineExportMaskSelection.getSlotMaskTexId();
            int slotBgMaskTexId = outlineExportMaskSelection.getSlotBgMaskTexId();
            boolean slotMaskModeOn = outlineExportMaskSelection.getSlotMaskModeOn();
            boolean slotBgMaskModeOn = outlineExportMaskSelection.getSlotBgMaskModeOn();
            int i3 = this.renderWidth;
            int i4 = this.renderHeight;
            xl6Var.d(handles, i, fArr, outlineMaskParams, f, f2, f3, f4, i2, 0.0f, 0.0f, 1.0f, 1.0f, slotMaskTexId, slotBgMaskTexId, slotMaskModeOn, slotBgMaskModeOn, i3, i4, this.vertexBuffer, this.uvBuffer, new Function3() { // from class: com.oplus.aiunit.vision.bc3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return qc3.s(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            }, (62914560 & 4194304) != 0 ? false : false, (62914560 & 8388608) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : null, (62914560 & 16777216) != 0 ? i3 : 0, (62914560 & 33554432) != 0 ? i4 : 0);
            GLES20.glBindFramebuffer(36160, 0);
        }
    }

    /* renamed from: r0, reason: from getter */
    public final int getOverlayTexId() {
        return this.overlayTexId;
    }

    public final boolean r1() {
        return this.outlineEffectEnabled && this.depthEffectEnabled && this.useSplitVideoSampling && !this.useStaticLayerExport;
    }

    @Nullable
    /* renamed from: s0, reason: from getter */
    public final va7 getPhaseTiming() {
        return this.phaseTiming;
    }

    public final boolean s1() {
        return u1() || t1();
    }

    public final void t(boolean applyOutline) {
        if (applyOutline) {
            r();
        }
    }

    public final boolean t0() {
        return this.depthEffectEnabled && this.slotMaskExportEnabled;
    }

    public final boolean t1() {
        return do9.a.a(this.outlineEffectEnabled, this.depthEffectEnabled, this.isFusedStage, this.useStaticLayerExport, this.useSplitVideoSampling);
    }

    @NotNull
    /* renamed from: u0, reason: from getter */
    public final ExportPresentationShapeOptions getPresentationShape() {
        return this.presentationShape;
    }

    public final boolean u1() {
        return this.outlineEffectEnabled && !this.depthEffectEnabled && this.isFusedStage && !this.useStaticLayerExport;
    }

    public final void v() {
        U();
        if (this.presentationShape.c()) {
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.hc3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return qc3.u(this.i);
                }
            };
            va7 va7Var = this.phaseTiming;
            if (va7Var == null) {
                function0.invoke();
                return;
            }
            long jNanoTime = System.nanoTime();
            try {
                function0.invoke();
            } finally {
                va7Var.a("shape", System.nanoTime() - jNanoTime);
            }
        }
    }

    @NotNull
    /* renamed from: v0, reason: from getter */
    public final ExportSplitPrograms getPrograms() {
        return this.programs;
    }

    public final boolean w(long maxWaitMs) {
        k0();
        return !iho.a.h() ? y(maxWaitMs) : z(maxWaitMs);
    }

    /* renamed from: w0, reason: from getter */
    public final boolean getSlotMaskExportEnabled() {
        return this.slotMaskExportEnabled;
    }

    public final boolean w1(long budgetMs) throws InterruptedException {
        int iGlGetError;
        long jNanoTime = System.nanoTime() + (RangesKt.coerceAtLeast(budgetMs, 1L) * 1000000);
        while (System.nanoTime() < jNanoTime) {
            try {
                this.sourceSurfaceTexture.updateTexImage();
                iGlGetError = GLES20.glGetError();
            } catch (Exception unused) {
                Thread.sleep(5L);
            }
            if (iGlGetError != 1282) {
                if (iGlGetError != 0) {
                    tho.e(this.TAG, "blindUpdateTexImage glError=0x" + Integer.toHexString(iGlGetError) + " windowSurface=" + this.egl.getUsesWindowSurface());
                }
                x1();
                this.egl.c();
                this.sourceSurfaceTexture.getTransformMatrix(this.texMatrix);
                return true;
            }
            Thread.sleep(5L);
        }
        return false;
    }

    /* renamed from: x0, reason: from getter */
    public final int getStaticExportBgTexId() {
        return this.staticExportBgTexId;
    }

    public final void x1() {
        GLES20.glFinish();
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        if (jGlFenceSync == 0) {
            return;
        }
        int iGlClientWaitSync = GLES30.glClientWaitSync(jGlFenceSync, 1, 3000000000L);
        GLES30.glDeleteSync(jGlFenceSync);
        if (iGlClientWaitSync == 37148 || iGlClientWaitSync == 37146) {
            return;
        }
        tho.e(this.TAG, "waitGpuCompletion glClientWaitSync status=" + iGlClientWaitSync);
    }

    public final boolean y(long maxWaitMs) {
        boolean z;
        synchronized (this.frameLock) {
            try {
                if (this.pendingFrames <= 0) {
                    this.frameLock.wait(RangesKt.coerceAtLeast(maxWaitMs, 1L));
                }
                z = this.pendingFrames > 0;
                if (z) {
                    this.pendingFrames = 0;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.sourceSurfaceTexture.updateTexImage();
            D0("updateTexImage#1");
            this.sourceSurfaceTexture.getTransformMatrix(this.texMatrix);
            return true;
        }
        if (w1(maxWaitMs)) {
            tho.a(this.TAG, "awaitAndUpdateFrame demo blindUpdate ok maxWaitMs=" + maxWaitMs + " windowSurface=" + this.egl.getUsesWindowSurface());
            return true;
        }
        tho.a(this.TAG, "awaitAndUpdateFrame timeout maxWaitMs=" + maxWaitMs + " pending=0 awaitMode=demo windowSurface=" + this.egl.getUsesWindowSurface());
        return false;
    }

    @Nullable
    /* renamed from: y0, reason: from getter */
    public final za7.Programs getStaticExportPrograms() {
        return this.staticExportPrograms;
    }

    public final boolean z(long maxWaitMs) {
        long jNanoTime = System.nanoTime() + (RangesKt.coerceAtLeast(maxWaitMs, 1L) * 1000000);
        synchronized (this.frameLock) {
            while (this.pendingFrames <= 0 && System.nanoTime() < jNanoTime) {
                try {
                    this.frameLock.wait(RangesKt.coerceIn((jNanoTime - System.nanoTime()) / 1000000, 1L, maxWaitMs));
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i = this.pendingFrames;
            if (i <= 0) {
                if (w1(maxWaitMs)) {
                    return true;
                }
                tho.a(this.TAG, "awaitAndUpdateFrame timeout maxWaitMs=" + maxWaitMs + " pending=" + i + " awaitMode=patched windowSurface=" + this.egl.getUsesWindowSurface());
                return false;
            }
            this.pendingFrames = 0;
            Unit unit = Unit.INSTANCE;
            this.sourceSurfaceTexture.updateTexImage();
            D0("updateTexImage#1");
            x1();
            this.egl.c();
            synchronized (this.frameLock) {
                if (this.pendingFrames > 0) {
                    this.pendingFrames = 0;
                    this.sourceSurfaceTexture.updateTexImage();
                    D0("updateTexImage#2");
                    x1();
                    this.egl.c();
                }
            }
            this.sourceSurfaceTexture.getTransformMatrix(this.texMatrix);
            return true;
        }
    }

    @Nullable
    /* renamed from: z0, reason: from getter */
    public final DepthStaticLayerExportSource getStaticLayerExport() {
        return this.staticLayerExport;
    }

    public /* synthetic */ qc3(Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, TextureWindowState textureWindowState, boolean z, Bitmap bitmap, Bitmap bitmap2, boolean z2, String str, boolean z3, float f, float f2, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, OutlineMaskParams outlineMaskParams, ExportPresentationShapeOptions exportPresentationShapeOptions, DepthStaticLayerExportSource depthStaticLayerExportSource, DepthBackgroundExportSource depthBackgroundExportSource, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i, i2, i3, i4, (i9 & 32) != 0 ? i3 : i5, (i9 & 64) != 0 ? i4 : i6, i7, i8, textureWindowState, (i9 & 1024) != 0 ? false : z, (i9 & 2048) != 0 ? null : bitmap, (i9 & 4096) != 0 ? null : bitmap2, (i9 & 8192) != 0 ? false : z2, (i9 & 16384) != 0 ? "#00FF00" : str, (32768 & i9) != 0 ? true : z3, (65536 & i9) != 0 ? 0.5f : f, (131072 & i9) != 0 ? 0.08f : f2, (262144 & i9) != 0 ? true : z4, (524288 & i9) != 0 ? false : z5, (1048576 & i9) != 0 ? false : z6, (2097152 & i9) != 0 ? false : z7, (4194304 & i9) != 0 ? false : z8, (8388608 & i9) != 0 ? new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null) : outlineMaskParams, (16777216 & i9) != 0 ? new ExportPresentationShapeOptions(null, 0, 0, 7, null) : exportPresentationShapeOptions, (33554432 & i9) != 0 ? null : depthStaticLayerExportSource, (67108864 & i9) != 0 ? null : depthBackgroundExportSource, (i9 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? iho.a.j() : z9);
    }
}
