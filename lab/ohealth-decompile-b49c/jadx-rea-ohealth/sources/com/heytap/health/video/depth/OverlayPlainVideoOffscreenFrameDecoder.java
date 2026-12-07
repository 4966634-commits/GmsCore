package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.Surface;
import androidx.constraintlayout.motion.widget.Key;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Data;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder;
import com.heytap.health.video.depth.g;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.exd;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.il5;
import com.oplus.aiunit.vision.pl5;
import com.oplus.aiunit.vision.qb3;
import com.oplus.aiunit.vision.ql5;
import com.oplus.aiunit.vision.tho;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u000bõ\u0001d¦\u0001WT\u008d\u0001¥\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0012J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0012J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!J=\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J;\u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010-J=\u00100\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J1\u00102\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b2\u00103J=\u00104\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b4\u00101J7\u00105\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b5\u00101JE\u00107\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0006\u00106\u001a\u00020\b2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b7\u00108JM\u0010<\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0006\u00109\u001a\u00020\b2\b\b\u0002\u0010:\u001a\u00020\b2\b\b\u0002\u0010;\u001a\u00020\b¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\"¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u001a¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020E2\u0006\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020K2\u0006\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020S2\u0006\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010W\u001a\u00020P2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010[J'\u0010\\\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010`\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010aJ\u001f\u0010b\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\bb\u0010aJ'\u0010d\u001a\u00020\u001a2\u0006\u0010c\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\bf\u0010aJ/\u0010i\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\bH\u0002¢\u0006\u0004\bi\u0010jJW\u0010s\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u00062\u0006\u0010m\u001a\u00020\u00062\u0006\u0010n\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\b2\u0006\u0010r\u001a\u00020\bH\u0002¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u001aH\u0002¢\u0006\u0004\bu\u0010DJ\u000f\u0010v\u001a\u00020\u001aH\u0002¢\u0006\u0004\bv\u0010DJ9\u0010w\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bw\u0010xJ1\u0010y\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\by\u0010zJM\u0010}\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010{\u001a\u00020.2\b\b\u0002\u0010|\u001a\u00020\b2\b\b\u0002\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b}\u0010~JQ\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010{\u001a\u00020.2\b\b\u0002\u0010\u007f\u001a\u00020\b2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JW\u0010\u0084\u0001\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\b2\t\b\u0002\u0010\u0083\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001JG\u0010\u008b\u0001\u001a\u00020\u001a2\u0006\u0010{\u001a\u00020.2\u0007\u0010\u0086\u0001\u001a\u00020\u00062\u0007\u0010\u0087\u0001\u001a\u00020\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u00062\u0007\u0010\u0089\u0001\u001a\u00020\u00062\u0007\u0010\u008a\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J$\u0010\u008d\u0001\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020P2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0019\u0010\u008f\u0001\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008f\u0001\u0010[J.\u0010\u0092\u0001\u001a\u00020\u001a2\u0007\u0010\u0090\u0001\u001a\u00020\u00062\u0007\u0010\u0091\u0001\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0094\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u0098\u0001\u001a\u00020\u001a2\u0007\u0010\u0097\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0098\u0001\u0010[J\u001c\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001a\u0010\u009b\u0001\u001a\u00020S2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J3\u0010\u009e\u0001\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0007\u0010)\u001a\u00030\u009d\u00012\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J.\u0010£\u0001\u001a\u00020\u001a2\b\u0010 \u0001\u001a\u00030\u009d\u00012\u0007\u0010¡\u0001\u001a\u00020\"2\u0007\u0010¢\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010\u009e\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010vR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010vR\u001f\u0010©\u0001\u001a\u000b §\u0001*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010¨\u0001R\u0018\u0010¬\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010«\u0001R\u0016\u0010\u00ad\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u009e\u0001R\u0016\u0010®\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bN\u0010\u009e\u0001R\u0016\u0010¯\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u009e\u0001R\u0017\u0010°\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u009e\u0001R\u0016\u0010±\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bf\u0010\u009e\u0001R\u0017\u0010²\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u009e\u0001R\u0017\u0010³\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u009e\u0001R\u0016\u0010´\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010\u009e\u0001R\u0016\u0010µ\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bw\u0010\u009e\u0001R\u0016\u0010¶\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\by\u0010\u009e\u0001R\u0016\u0010¸\u0001\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010·\u0001R\u0017\u0010º\u0001\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u0017\u0010¼\u0001\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010·\u0001R\u0017\u0010¾\u0001\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010½\u0001R\u0017\u0010À\u0001\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010¿\u0001R\u0017\u0010Ã\u0001\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0017\u0010Ä\u0001\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010½\u0001R\u0017\u0010Æ\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010\u009e\u0001R\u0018\u0010Ê\u0001\u001a\u00030Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0017\u0010Í\u0001\u001a\u00030Ë\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010Ì\u0001R\u0017\u0010Ð\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010Ò\u0001R\u0017\u0010Ö\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010Õ\u0001R\u0017\u0010×\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010Õ\u0001R\u0017\u0010Ø\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010Õ\u0001R\u0017\u0010Û\u0001\u001a\u00030Ù\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bv\u0010Ú\u0001R\u0018\u0010Ü\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010 R\u0018\u0010Ý\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b£\u0001\u0010vR\u0018\u0010Þ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010vR\u0016\u0010ß\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010\u009e\u0001R\u0018\u0010à\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\\\u0010\u009e\u0001R\u0019\u0010á\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009e\u0001R\u0017\u0010â\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010 R\u0017\u0010ã\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010 R\u0018\u0010ä\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u009e\u0001R\u0018\u0010å\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u009e\u0001R\u0018\u0010æ\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010\u009e\u0001R\u0019\u0010è\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010\u009e\u0001R\u0018\u0010é\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u009e\u0001R\u0018\u0010ê\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010\u009e\u0001R\u0018\u0010ë\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010\u009e\u0001R\u0018\u0010ì\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010\u009e\u0001R\u0018\u0010í\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u009e\u0001R\u0018\u0010î\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010\u009e\u0001R\u0017\u0010ñ\u0001\u001a\u00030ï\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010ð\u0001R\u0017\u0010ò\u0001\u001a\u00030ï\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010ð\u0001R\u0017\u0010ó\u0001\u001a\u00030ï\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010ð\u0001R\u0017\u0010ô\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 ¨\u0006ö\u0001"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;", "", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "videoRotationDegrees", "", "splitPortraitSampling", "", "maskThreshold", "maskSoftness", "Landroid/opengl/EGLContext;", "shareContext", "<init>", "(Landroid/content/Context;Landroid/net/Uri;IZFFLandroid/opengl/EGLContext;)V", "b0", "()I", "c0", "a0", "d0", "g0", "f0", "e0", "enabled", "", "Y", "(Z)V", "Landroid/graphics/Bitmap;", "backgroundSlotMask", "foregroundSlotMask", "Z", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "timeUs", "outWidth", "outHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;", "mode", "Q", "(JIILcom/oplus/aiunit/vision/i9n;Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;)Landroid/graphics/Bitmap;", "S", "(JIILcom/oplus/aiunit/vision/i9n;Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;)Z", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", UserInfo.SEX_OTHER, "(JIILcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/dxd;)Z", "N", "(JIILcom/oplus/aiunit/vision/i9n;)Z", "P", "U", "clipToBackgroundSlotMask", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(JIILcom/oplus/aiunit/vision/i9n;ZLcom/oplus/aiunit/vision/dxd;)Z", "splitPortrait", "applyBackgroundSlotMask", "applyForegroundSlotMask", ExifInterface.GPS_DIRECTION_TRUE, "(JIILcom/oplus/aiunit/vision/i9n;ZZZ)Z", "J", "()J", "durationUs", "X", "(J)V", "M", "()V", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$d;", "C", "()Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$d;", "program", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$d;", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$c;", "B", "()Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$c;", CmcdData.STREAMING_FORMAT_HLS, "(I)Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$c;", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$e;", "d", "(I)Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$e;", "withSplitPortraitMode", "c", "(IZ)Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;", "handle", "g", "(I)V", "K", "(JII)Z", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "D", "(II)V", ExifInterface.LONGITUDE_EAST, "fboId", "e", "(III)V", "k", "destFbo", "sourcePremul", ExifInterface.LONGITUDE_WEST, "(IIIZ)V", "sourceTexId", "srcWidth", "srcHeight", "destFboId", "destWidth", "destHeight", "straightSource", "setTexelSize", "z", "(IIIIIIIZZ)V", "n", UserInfo.SEX_FEMALE, "o", "(IILcom/oplus/aiunit/vision/i9n;Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;J)Z", TtmlNode.TAG_P, "(IILcom/oplus/aiunit/vision/i9n;J)Z", Constants.EXTRA_PARAMS, "straightOutline", "q", "(IILcom/oplus/aiunit/vision/i9n;JLcom/oplus/aiunit/vision/dxd;ZZ)V", "clipToSubjectAndStroke", "applyFgMask", "w", "(IILcom/oplus/aiunit/vision/i9n;JLcom/oplus/aiunit/vision/dxd;ZZ)Z", "outputPremul", "u", "(IILcom/oplus/aiunit/vision/i9n;JZZZZ)Z", "widthPx", "heightPx", "morphRadiusHandle", "morphSignHandle", "colorHandle", "j", "(Lcom/oplus/aiunit/vision/dxd;IIIII)V", "f", "(Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;Lcom/oplus/aiunit/vision/i9n;)V", "t", "visibleLoc", "panLoc", CmcdData.STREAM_TYPE_LIVE, "(IILcom/oplus/aiunit/vision/i9n;)V", "bitmap", "h0", "(Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "texId", CmcdData.OBJECT_TYPE_MANIFEST, "L", "(Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;)Ljava/lang/Integer;", "G", "(Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;)Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$e;", "", "I", "(JLjava/lang/String;II)V", "reason", "exportUs", "mappedUs", "H", "(Ljava/lang/String;JJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Lcom/heytap/health/video/depth/g$a;", "Lcom/heytap/health/video/depth/g$a;", "egl", "plainProgram", "portraitProgram", "baseHalfProgram", "dualComposedProgram", "outlineLayerProgram", "outlineOnlyMaskedProgram", "maskedProgram", "boxDownsampleProgram", "straightPremulProgram", "straightUnpremulProgram", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$e;", "plainHandles", "r", "portraitHandles", CmcdData.STREAMING_FORMAT_SS, "baseHalfHandles", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;", "dualHandles", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$c;", "outlineLayerHandles", "v", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$d;", "outlineOnlyMaskedHandles", "maskedHandles", "x", "oesTexId", "Landroid/graphics/SurfaceTexture;", "y", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Lcom/heytap/health/video/depth/g$b;", "Lcom/heytap/health/video/depth/g$b;", "frameGate", "Landroid/view/Surface;", "Landroid/view/Surface;", "decoderSurface", "Lcom/oplus/aiunit/vision/qb3;", "Lcom/oplus/aiunit/vision/qb3;", "frameSource", "Ljava/nio/FloatBuffer;", "Ljava/nio/FloatBuffer;", "vertexBuffer", "texCoordBuffer", "sharedTexCoordBuffer", "", "[F", "texMatrix", "drawingSharedOutput", "contentTexelX", "contentTexelY", "verticalSplit", "bgMaskTexId", "fgMaskTexId", "bgMaskEnabled", "fgMaskEnabled", "outputTexId", "outputFboId", "outputWidth", "R", "outputHeight", "splitBaseTexId", "splitBaseFboId", "splitPortraitTexId", "splitPortraitFboId", "splitPassWidth", "splitPassHeight", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$f;", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$f;", "supersample", "premulScratch", "boxedScratch", "opaqueInsideSlotMask", "SampleMode", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayPlainVideoOffscreenFrameDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayPlainVideoOffscreenFrameDecoder.kt\ncom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1402:1\n1263#1,7:1404\n1263#1,7:1411\n1#2:1403\n*S KotlinDebug\n*F\n+ 1 OverlayPlainVideoOffscreenFrameDecoder.kt\ncom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder\n*L\n553#1:1404,7\n625#1:1411,7\n*E\n"})
/* loaded from: classes10.dex */
public final class OverlayPlainVideoOffscreenFrameDecoder {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Surface decoderSurface;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final qb3 frameSource;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer texCoordBuffer;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer sharedTexCoordBuffer;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean drawingSharedOutput;

    /* renamed from: H, reason: from kotlin metadata */
    public float contentTexelX;

    /* renamed from: I, reason: from kotlin metadata */
    public float contentTexelY;

    /* renamed from: J, reason: from kotlin metadata */
    public final int verticalSplit;

    /* renamed from: K, reason: from kotlin metadata */
    public int bgMaskTexId;

    /* renamed from: L, reason: from kotlin metadata */
    public int fgMaskTexId;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean bgMaskEnabled;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean fgMaskEnabled;

    /* renamed from: O, reason: from kotlin metadata */
    public int outputTexId;

    /* renamed from: P, reason: from kotlin metadata */
    public int outputFboId;

    /* renamed from: Q, reason: from kotlin metadata */
    public int outputWidth;

    /* renamed from: R, reason: from kotlin metadata */
    public int outputHeight;

    /* renamed from: S, reason: from kotlin metadata */
    public int splitBaseTexId;

    /* renamed from: T, reason: from kotlin metadata */
    public int splitBaseFboId;

    /* renamed from: U, reason: from kotlin metadata */
    public int splitPortraitTexId;

    /* renamed from: V, reason: from kotlin metadata */
    public int splitPortraitFboId;

    /* renamed from: W, reason: from kotlin metadata */
    public int splitPassWidth;

    /* renamed from: X, reason: from kotlin metadata */
    public int splitPassHeight;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final f supersample;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final f premulScratch;

    /* renamed from: a, reason: from kotlin metadata */
    public final int videoRotationDegrees;

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public final f boxedScratch;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean splitPortraitSampling;

    /* renamed from: b0, reason: from kotlin metadata */
    public boolean opaqueInsideSlotMask;

    /* renamed from: c, reason: from kotlin metadata */
    public final float maskThreshold;

    /* renamed from: d, reason: from kotlin metadata */
    public final float maskSoftness;

    /* renamed from: e, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final g.a egl;

    /* renamed from: g, reason: from kotlin metadata */
    public final int plainProgram;

    /* renamed from: h, reason: from kotlin metadata */
    public final int portraitProgram;

    /* renamed from: i, reason: from kotlin metadata */
    public final int baseHalfProgram;

    /* renamed from: j, reason: from kotlin metadata */
    public final int dualComposedProgram;

    /* renamed from: k, reason: from kotlin metadata */
    public final int outlineLayerProgram;

    /* renamed from: l, reason: from kotlin metadata */
    public final int outlineOnlyMaskedProgram;

    /* renamed from: m, reason: from kotlin metadata */
    public final int maskedProgram;

    /* renamed from: n, reason: from kotlin metadata */
    public final int boxDownsampleProgram;

    /* renamed from: o, reason: from kotlin metadata */
    public final int straightPremulProgram;

    /* renamed from: p, reason: from kotlin metadata */
    public final int straightUnpremulProgram;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final e plainHandles;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final e portraitHandles;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final e baseHalfHandles;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final b dualHandles;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final c outlineLayerHandles;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final d outlineOnlyMaskedHandles;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final b maskedHandles;

    /* renamed from: x, reason: from kotlin metadata */
    public final int oesTexId;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final SurfaceTexture surfaceTexture;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final g.b frameGate;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$SampleMode;", "", "<init>", "(Ljava/lang/String;I)V", "PLAIN", "SPLIT_BASE", "SPLIT_PORTRAIT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SampleMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SampleMode[] $VALUES;
        public static final SampleMode PLAIN = new SampleMode("PLAIN", 0);
        public static final SampleMode SPLIT_BASE = new SampleMode("SPLIT_BASE", 1);
        public static final SampleMode SPLIT_PORTRAIT = new SampleMode("SPLIT_PORTRAIT", 2);

        private static final /* synthetic */ SampleMode[] $values() {
            return new SampleMode[]{PLAIN, SPLIT_BASE, SPLIT_PORTRAIT};
        }

        static {
            SampleMode[] sampleModeArr$values = $values();
            $VALUES = sampleModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sampleModeArr$values);
        }

        private SampleMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<SampleMode> getEntries() {
            return $ENTRIES;
        }

        public static SampleMode valueOf(String str) {
            return (SampleMode) Enum.valueOf(SampleMode.class, str);
        }

        public static SampleMode[] values() {
            return (SampleMode[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0002\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006'"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$b;", "", "", "texture", "bgMask", "fgMask", "texMatrix", Key.ROTATION, "visible", "pan", "threshold", "softness", "verticalSplit", "bgMaskMode", "fgMaskMode", "splitPortraitMode", "outputPremul", "opaqueInside", "contentTexel", "<init>", "(IIIIIIIIIIIIIIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", CmcdData.OBJECT_TYPE_MANIFEST, "()I", "b", "c", "d", CmcdData.STREAM_TYPE_LIVE, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", TtmlNode.TAG_P, "g", CmcdData.STREAMING_FORMAT_HLS, "n", "j", "o", "k", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int texture;

        /* renamed from: b, reason: from kotlin metadata */
        public final int bgMask;

        /* renamed from: c, reason: from kotlin metadata */
        public final int fgMask;

        /* renamed from: d, reason: from kotlin metadata */
        public final int texMatrix;

        /* renamed from: e, reason: from kotlin metadata */
        public final int rotation;

        /* renamed from: f, reason: from kotlin metadata */
        public final int visible;

        /* renamed from: g, reason: from kotlin metadata */
        public final int pan;

        /* renamed from: h, reason: from kotlin metadata */
        public final int threshold;

        /* renamed from: i, reason: from kotlin metadata */
        public final int softness;

        /* renamed from: j, reason: from kotlin metadata */
        public final int verticalSplit;

        /* renamed from: k, reason: from kotlin metadata */
        public final int bgMaskMode;

        /* renamed from: l, reason: from kotlin metadata */
        public final int fgMaskMode;

        /* renamed from: m, reason: from kotlin metadata */
        public final int splitPortraitMode;

        /* renamed from: n, reason: from kotlin metadata */
        public final int outputPremul;

        /* renamed from: o, reason: from kotlin metadata */
        public final int opaqueInside;

        /* renamed from: p, reason: from kotlin metadata */
        public final int contentTexel;

        public b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.texture = i;
            this.bgMask = i2;
            this.fgMask = i3;
            this.texMatrix = i4;
            this.rotation = i5;
            this.visible = i6;
            this.pan = i7;
            this.threshold = i8;
            this.softness = i9;
            this.verticalSplit = i10;
            this.bgMaskMode = i11;
            this.fgMaskMode = i12;
            this.splitPortraitMode = i13;
            this.outputPremul = i14;
            this.opaqueInside = i15;
            this.contentTexel = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getBgMask() {
            return this.bgMask;
        }

        /* renamed from: b, reason: from getter */
        public final int getBgMaskMode() {
            return this.bgMaskMode;
        }

        /* renamed from: c, reason: from getter */
        public final int getContentTexel() {
            return this.contentTexel;
        }

        /* renamed from: d, reason: from getter */
        public final int getFgMask() {
            return this.fgMask;
        }

        /* renamed from: e, reason: from getter */
        public final int getFgMaskMode() {
            return this.fgMaskMode;
        }

        /* renamed from: f, reason: from getter */
        public final int getOpaqueInside() {
            return this.opaqueInside;
        }

        /* renamed from: g, reason: from getter */
        public final int getOutputPremul() {
            return this.outputPremul;
        }

        /* renamed from: h, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        /* renamed from: i, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: j, reason: from getter */
        public final int getSoftness() {
            return this.softness;
        }

        /* renamed from: k, reason: from getter */
        public final int getSplitPortraitMode() {
            return this.splitPortraitMode;
        }

        /* renamed from: l, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: m, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: n, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* renamed from: o, reason: from getter */
        public final int getVerticalSplit() {
            return this.verticalSplit;
        }

        /* renamed from: p, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b)\b\u0002\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b%\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b(\u0010\u001a¨\u0006+"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$c;", "", "", "texture", "fgMask", "bgMask", "texMatrix", Key.ROTATION, "visible", "pan", "threshold", "softness", "morphRadius", "morphSign", "outlineColor", "fgMaskMode", "bgMaskMode", "straightOutline", "outlineBgSlotMask", "personThreshold", "personSoftness", "<init>", "(IIIIIIIIIIIIIIIIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", TtmlNode.TAG_P, "()I", "b", "c", "d", "o", "e", CmcdData.STREAM_TYPE_LIVE, "f", "r", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "q", CmcdData.OBJECT_TYPE_MANIFEST, "j", "k", "n", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        public final int texture;

        /* renamed from: b, reason: from kotlin metadata */
        public final int fgMask;

        /* renamed from: c, reason: from kotlin metadata */
        public final int bgMask;

        /* renamed from: d, reason: from kotlin metadata */
        public final int texMatrix;

        /* renamed from: e, reason: from kotlin metadata */
        public final int rotation;

        /* renamed from: f, reason: from kotlin metadata */
        public final int visible;

        /* renamed from: g, reason: from kotlin metadata */
        public final int pan;

        /* renamed from: h, reason: from kotlin metadata */
        public final int threshold;

        /* renamed from: i, reason: from kotlin metadata */
        public final int softness;

        /* renamed from: j, reason: from kotlin metadata */
        public final int morphRadius;

        /* renamed from: k, reason: from kotlin metadata */
        public final int morphSign;

        /* renamed from: l, reason: from kotlin metadata */
        public final int outlineColor;

        /* renamed from: m, reason: from kotlin metadata */
        public final int fgMaskMode;

        /* renamed from: n, reason: from kotlin metadata */
        public final int bgMaskMode;

        /* renamed from: o, reason: from kotlin metadata */
        public final int straightOutline;

        /* renamed from: p, reason: from kotlin metadata */
        public final int outlineBgSlotMask;

        /* renamed from: q, reason: from kotlin metadata */
        public final int personThreshold;

        /* renamed from: r, reason: from kotlin metadata */
        public final int personSoftness;

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.texture = i;
            this.fgMask = i2;
            this.bgMask = i3;
            this.texMatrix = i4;
            this.rotation = i5;
            this.visible = i6;
            this.pan = i7;
            this.threshold = i8;
            this.softness = i9;
            this.morphRadius = i10;
            this.morphSign = i11;
            this.outlineColor = i12;
            this.fgMaskMode = i13;
            this.bgMaskMode = i14;
            this.straightOutline = i15;
            this.outlineBgSlotMask = i16;
            this.personThreshold = i17;
            this.personSoftness = i18;
        }

        /* renamed from: a, reason: from getter */
        public final int getBgMask() {
            return this.bgMask;
        }

        /* renamed from: b, reason: from getter */
        public final int getBgMaskMode() {
            return this.bgMaskMode;
        }

        /* renamed from: c, reason: from getter */
        public final int getFgMask() {
            return this.fgMask;
        }

        /* renamed from: d, reason: from getter */
        public final int getFgMaskMode() {
            return this.fgMaskMode;
        }

        /* renamed from: e, reason: from getter */
        public final int getMorphRadius() {
            return this.morphRadius;
        }

        /* renamed from: f, reason: from getter */
        public final int getMorphSign() {
            return this.morphSign;
        }

        /* renamed from: g, reason: from getter */
        public final int getOutlineBgSlotMask() {
            return this.outlineBgSlotMask;
        }

        /* renamed from: h, reason: from getter */
        public final int getOutlineColor() {
            return this.outlineColor;
        }

        /* renamed from: i, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        /* renamed from: j, reason: from getter */
        public final int getPersonSoftness() {
            return this.personSoftness;
        }

        /* renamed from: k, reason: from getter */
        public final int getPersonThreshold() {
            return this.personThreshold;
        }

        /* renamed from: l, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: m, reason: from getter */
        public final int getSoftness() {
            return this.softness;
        }

        /* renamed from: n, reason: from getter */
        public final int getStraightOutline() {
            return this.straightOutline;
        }

        /* renamed from: o, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: p, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: q, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* renamed from: r, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0002\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b#\u0010\u0018¨\u0006'"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$d;", "", "", "texture", "bgMask", "fgMask", "texMatrix", Key.ROTATION, "visible", "pan", "threshold", "softness", "morphRadius", "morphSign", "outlineColor", "bgMaskMode", "fgMaskMode", "clipToSubjectAndStroke", "opaqueInside", "<init>", "(IIIIIIIIIIIIIIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "n", "()I", "b", "c", "d", CmcdData.OBJECT_TYPE_MANIFEST, "e", "k", "f", TtmlNode.TAG_P, "g", "j", CmcdData.STREAMING_FORMAT_HLS, "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        public final int texture;

        /* renamed from: b, reason: from kotlin metadata */
        public final int bgMask;

        /* renamed from: c, reason: from kotlin metadata */
        public final int fgMask;

        /* renamed from: d, reason: from kotlin metadata */
        public final int texMatrix;

        /* renamed from: e, reason: from kotlin metadata */
        public final int rotation;

        /* renamed from: f, reason: from kotlin metadata */
        public final int visible;

        /* renamed from: g, reason: from kotlin metadata */
        public final int pan;

        /* renamed from: h, reason: from kotlin metadata */
        public final int threshold;

        /* renamed from: i, reason: from kotlin metadata */
        public final int softness;

        /* renamed from: j, reason: from kotlin metadata */
        public final int morphRadius;

        /* renamed from: k, reason: from kotlin metadata */
        public final int morphSign;

        /* renamed from: l, reason: from kotlin metadata */
        public final int outlineColor;

        /* renamed from: m, reason: from kotlin metadata */
        public final int bgMaskMode;

        /* renamed from: n, reason: from kotlin metadata */
        public final int fgMaskMode;

        /* renamed from: o, reason: from kotlin metadata */
        public final int clipToSubjectAndStroke;

        /* renamed from: p, reason: from kotlin metadata */
        public final int opaqueInside;

        public d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.texture = i;
            this.bgMask = i2;
            this.fgMask = i3;
            this.texMatrix = i4;
            this.rotation = i5;
            this.visible = i6;
            this.pan = i7;
            this.threshold = i8;
            this.softness = i9;
            this.morphRadius = i10;
            this.morphSign = i11;
            this.outlineColor = i12;
            this.bgMaskMode = i13;
            this.fgMaskMode = i14;
            this.clipToSubjectAndStroke = i15;
            this.opaqueInside = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getBgMask() {
            return this.bgMask;
        }

        /* renamed from: b, reason: from getter */
        public final int getBgMaskMode() {
            return this.bgMaskMode;
        }

        /* renamed from: c, reason: from getter */
        public final int getClipToSubjectAndStroke() {
            return this.clipToSubjectAndStroke;
        }

        /* renamed from: d, reason: from getter */
        public final int getFgMask() {
            return this.fgMask;
        }

        /* renamed from: e, reason: from getter */
        public final int getFgMaskMode() {
            return this.fgMaskMode;
        }

        /* renamed from: f, reason: from getter */
        public final int getMorphRadius() {
            return this.morphRadius;
        }

        /* renamed from: g, reason: from getter */
        public final int getMorphSign() {
            return this.morphSign;
        }

        /* renamed from: h, reason: from getter */
        public final int getOpaqueInside() {
            return this.opaqueInside;
        }

        /* renamed from: i, reason: from getter */
        public final int getOutlineColor() {
            return this.outlineColor;
        }

        /* renamed from: j, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        /* renamed from: k, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: l, reason: from getter */
        public final int getSoftness() {
            return this.softness;
        }

        /* renamed from: m, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: n, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: o, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* renamed from: p, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$e;", "", "", "texture", "texMatrix", Key.ROTATION, "visible", "pan", "threshold", "softness", "verticalSplit", "contentTexel", "<init>", "(IIIIIIIII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "f", "()I", "b", "e", "c", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.STREAMING_FORMAT_HLS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e {

        /* renamed from: a, reason: from kotlin metadata */
        public final int texture;

        /* renamed from: b, reason: from kotlin metadata */
        public final int texMatrix;

        /* renamed from: c, reason: from kotlin metadata */
        public final int rotation;

        /* renamed from: d, reason: from kotlin metadata */
        public final int visible;

        /* renamed from: e, reason: from kotlin metadata */
        public final int pan;

        /* renamed from: f, reason: from kotlin metadata */
        public final int threshold;

        /* renamed from: g, reason: from kotlin metadata */
        public final int softness;

        /* renamed from: h, reason: from kotlin metadata */
        public final int verticalSplit;

        /* renamed from: i, reason: from kotlin metadata */
        public final int contentTexel;

        public e(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.texture = i;
            this.texMatrix = i2;
            this.rotation = i3;
            this.visible = i4;
            this.pan = i5;
            this.threshold = i6;
            this.softness = i7;
            this.verticalSplit = i8;
            this.contentTexel = i9;
        }

        /* renamed from: a, reason: from getter */
        public final int getContentTexel() {
            return this.contentTexel;
        }

        /* renamed from: b, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        /* renamed from: c, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: d, reason: from getter */
        public final int getSoftness() {
            return this.softness;
        }

        /* renamed from: e, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: f, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: g, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* renamed from: h, reason: from getter */
        public final int getVerticalSplit() {
            return this.verticalSplit;
        }

        /* renamed from: i, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder$f;", "", "<init>", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", "d", "I", "c", "()I", "setTexId", "(I)V", "texId", "b", "setFboId", "fboId", "getWidth", "setWidth", "getHeight", "setHeight", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f {

        /* renamed from: a, reason: from kotlin metadata */
        public int texId;

        /* renamed from: b, reason: from kotlin metadata */
        public int fboId;

        /* renamed from: c, reason: from kotlin metadata */
        public int width;

        /* renamed from: d, reason: from kotlin metadata */
        public int height;

        public final void a(int width, int height) {
            if (this.texId != 0 && this.width == width && this.height == height) {
                return;
            }
            d();
            com.heytap.health.video.depth.g gVar = com.heytap.health.video.depth.g.a;
            int iE = gVar.e(width, height);
            this.texId = iE;
            this.fboId = gVar.b(iE);
            this.width = width;
            this.height = height;
        }

        /* renamed from: b, reason: from getter */
        public final int getFboId() {
            return this.fboId;
        }

        /* renamed from: c, reason: from getter */
        public final int getTexId() {
            return this.texId;
        }

        public final void d() {
            int i = this.fboId;
            if (i != 0) {
                GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
                this.fboId = 0;
            }
            int i2 = this.texId;
            if (i2 != 0) {
                GLES20.glDeleteTextures(1, new int[]{i2}, 0);
                this.texId = 0;
            }
            this.width = 0;
            this.height = 0;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class g {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SampleMode.values().length];
            try {
                iArr[SampleMode.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SampleMode.SPLIT_BASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SampleMode.SPLIT_PORTRAIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OverlayPlainVideoOffscreenFrameDecoder(@NotNull Context context, @NotNull Uri uri, int i, boolean z, float f2, float f3, @NotNull EGLContext shareContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        this.videoRotationDegrees = i;
        this.splitPortraitSampling = z;
        this.maskThreshold = f2;
        this.maskSoftness = f3;
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        g.a aVar = new g.a();
        this.egl = aVar;
        this.texMatrix = new float[16];
        this.verticalSplit = (z && il5.a.n(i)) ? 1 : 0;
        this.supersample = new f();
        this.premulScratch = new f();
        this.boxedScratch = new f();
        aVar.c(1, 1, shareContext);
        com.heytap.health.video.depth.g gVar = com.heytap.health.video.depth.g.a;
        pl5 pl5Var = pl5.a;
        int iC = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.e());
        this.plainProgram = iC;
        int iC2 = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.d());
        this.maskedProgram = iC2;
        this.boxDownsampleProgram = gVar.c("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            uniform vec2 uTexelSize;\n            varying vec2 vTexCoord;\n            vec4 premulTap(vec2 uv) {\n                return texture2D(uTexture, uv);\n            }\n            void main() {\n                vec2 t = uTexelSize * 0.5;\n                vec4 c =\n                    premulTap(vTexCoord + vec2(-t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2( t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2(-t.x,  t.y)) +\n                    premulTap(vTexCoord + vec2( t.x,  t.y));\n                gl_FragColor = c * 0.25;\n            }\n        ");
        this.straightPremulProgram = gVar.c("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", ql5.a.h());
        this.straightUnpremulProgram = gVar.c("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            varying vec2 vTexCoord;\n            void main() {\n                vec4 c = texture2D(uTexture, vTexCoord);\n                vec3 rgb = (c.a > 0.0001) ? (c.rgb / c.a) : vec3(0.0);\n                gl_FragColor = vec4(rgb, c.a);\n            }\n        ");
        if (z) {
            this.portraitProgram = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.j());
            this.baseHalfProgram = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.f());
            this.dualComposedProgram = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.g());
            this.outlineLayerProgram = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.h());
            this.outlineOnlyMaskedProgram = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5Var.c());
        } else {
            this.portraitProgram = 0;
            this.baseHalfProgram = 0;
            this.dualComposedProgram = 0;
            this.outlineLayerProgram = 0;
            this.outlineOnlyMaskedProgram = 0;
        }
        e eVarD = d(iC);
        this.plainHandles = eVarD;
        int i2 = this.portraitProgram;
        this.portraitHandles = i2 != 0 ? d(i2) : eVarD;
        int i3 = this.baseHalfProgram;
        this.baseHalfHandles = i3 != 0 ? d(i3) : eVarD;
        int i4 = this.dualComposedProgram;
        this.dualHandles = i4 != 0 ? c(i4, false) : A();
        int i5 = this.outlineLayerProgram;
        this.outlineLayerHandles = i5 != 0 ? h(i5) : B();
        int i6 = this.outlineOnlyMaskedProgram;
        this.outlineOnlyMaskedHandles = i6 != 0 ? i(i6) : C();
        this.maskedHandles = c(iC2, true);
        int iA = gVar.a();
        this.oesTexId = iA;
        SurfaceTexture surfaceTexture = new SurfaceTexture(iA);
        surfaceTexture.setDefaultBufferSize(720, 1280);
        this.surfaceTexture = surfaceTexture;
        this.frameGate = new g.b(surfaceTexture);
        Surface surface = new Surface(surfaceTexture);
        this.decoderSurface = surface;
        qb3 qb3Var = new qb3(surface, 0L, 0, 6, null);
        this.frameSource = qb3Var;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        qb3Var.i(appContext, uri);
        this.vertexBuffer = gVar.g(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.texCoordBuffer = gVar.g(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.sharedTexCoordBuffer = gVar.g(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        Pair<Integer, Integer> pairB = qb3Var.b();
        Pair<Float, Float> pairG = pairB == null ? TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f)) : VideoOrientation.a.g(pairB.getFirst().intValue(), pairB.getSecond().intValue(), i, i);
        this.contentTexelX = pairG.getFirst().floatValue();
        this.contentTexelY = pairG.getSecond().floatValue();
    }

    public static /* synthetic */ Bitmap R(OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, long j, int i, int i2, TextureWindowState textureWindowState, SampleMode sampleMode, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            textureWindowState = null;
        }
        TextureWindowState textureWindowState2 = textureWindowState;
        if ((i3 & 16) != 0) {
            sampleMode = overlayPlainVideoOffscreenFrameDecoder.splitPortraitSampling ? SampleMode.SPLIT_PORTRAIT : SampleMode.PLAIN;
        }
        return overlayPlainVideoOffscreenFrameDecoder.Q(j, i, i2, textureWindowState2, sampleMode);
    }

    public static /* synthetic */ void r(OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, int i, int i2, TextureWindowState textureWindowState, long j, OutlineMaskParams outlineMaskParams, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            z = false;
        }
        if ((i3 & 64) != 0) {
            z2 = false;
        }
        overlayPlainVideoOffscreenFrameDecoder.q(i, i2, textureWindowState, j, outlineMaskParams, z, z2);
    }

    public static final Unit s(c cVar, OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, TextureWindowState textureWindowState, OutlineMaskParams outlineMaskParams, int i, int i2, boolean z, boolean z2, int i3) {
        GLES20.glUniform1i(cVar.getTexture(), 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, overlayPlainVideoOffscreenFrameDecoder.fgMaskEnabled ? overlayPlainVideoOffscreenFrameDecoder.fgMaskTexId : 0);
        GLES20.glUniform1i(cVar.getFgMask(), 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, overlayPlainVideoOffscreenFrameDecoder.bgMaskEnabled ? overlayPlainVideoOffscreenFrameDecoder.bgMaskTexId : 0);
        GLES20.glUniform1i(cVar.getBgMask(), 2);
        GLES20.glUniformMatrix4fv(cVar.getTexMatrix(), 1, false, overlayPlainVideoOffscreenFrameDecoder.texMatrix, 0);
        GLES20.glUniform1i(cVar.getRotation(), il5.a.h(overlayPlainVideoOffscreenFrameDecoder.videoRotationDegrees));
        overlayPlainVideoOffscreenFrameDecoder.l(cVar.getVisible(), cVar.getPan(), textureWindowState);
        GLES20.glUniform1f(cVar.getThreshold(), outlineMaskParams.getThreshold());
        GLES20.glUniform1f(cVar.getSoftness(), outlineMaskParams.getSoftness());
        overlayPlainVideoOffscreenFrameDecoder.j(outlineMaskParams, i, i2, cVar.getMorphRadius(), cVar.getMorphSign(), cVar.getOutlineColor());
        GLES20.glUniform1f(cVar.getFgMaskMode(), overlayPlainVideoOffscreenFrameDecoder.fgMaskEnabled ? 1.0f : 0.0f);
        GLES20.glUniform1f(cVar.getBgMaskMode(), overlayPlainVideoOffscreenFrameDecoder.bgMaskEnabled ? 1.0f : 0.0f);
        GLES20.glUniform1f(cVar.getStraightOutline(), z ? 1.0f : 0.0f);
        GLES20.glUniform1f(cVar.getOutlineBgSlotMask(), z2 ? 1.0f : 0.0f);
        GLES20.glUniform1f(cVar.getPersonThreshold(), overlayPlainVideoOffscreenFrameDecoder.maskThreshold);
        GLES20.glUniform1f(cVar.getPersonSoftness(), overlayPlainVideoOffscreenFrameDecoder.maskSoftness);
        overlayPlainVideoOffscreenFrameDecoder.t(i3);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean v(OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, int i, int i2, TextureWindowState textureWindowState, long j, boolean z, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        return overlayPlainVideoOffscreenFrameDecoder.u(i, i2, textureWindowState, j, z, z2, z3, (i3 & 128) != 0 ? false : z4);
    }

    public static /* synthetic */ boolean x(OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, int i, int i2, TextureWindowState textureWindowState, long j, OutlineMaskParams outlineMaskParams, boolean z, boolean z2, int i3, Object obj) {
        return overlayPlainVideoOffscreenFrameDecoder.w(i, i2, textureWindowState, j, outlineMaskParams, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? true : z2);
    }

    public static final Unit y(d dVar, OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder, TextureWindowState textureWindowState, OutlineMaskParams outlineMaskParams, int i, int i2, boolean z, boolean z2, int i3) {
        GLES20.glUniform1i(dVar.getTexture(), 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, overlayPlainVideoOffscreenFrameDecoder.bgMaskEnabled ? overlayPlainVideoOffscreenFrameDecoder.bgMaskTexId : 0);
        GLES20.glUniform1i(dVar.getBgMask(), 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, overlayPlainVideoOffscreenFrameDecoder.fgMaskEnabled ? overlayPlainVideoOffscreenFrameDecoder.fgMaskTexId : 0);
        GLES20.glUniform1i(dVar.getFgMask(), 2);
        GLES20.glUniformMatrix4fv(dVar.getTexMatrix(), 1, false, overlayPlainVideoOffscreenFrameDecoder.texMatrix, 0);
        GLES20.glUniform1i(dVar.getRotation(), il5.a.h(overlayPlainVideoOffscreenFrameDecoder.videoRotationDegrees));
        overlayPlainVideoOffscreenFrameDecoder.l(dVar.getVisible(), dVar.getPan(), textureWindowState);
        GLES20.glUniform1f(dVar.getThreshold(), outlineMaskParams.getThreshold());
        GLES20.glUniform1f(dVar.getSoftness(), outlineMaskParams.getSoftness());
        overlayPlainVideoOffscreenFrameDecoder.j(outlineMaskParams, i, i2, dVar.getMorphRadius(), dVar.getMorphSign(), dVar.getOutlineColor());
        float f2 = 0.0f;
        if (dVar.getClipToSubjectAndStroke() >= 0) {
            GLES20.glUniform1f(dVar.getClipToSubjectAndStroke(), z ? 1.0f : 0.0f);
        }
        GLES20.glUniform1f(dVar.getBgMaskMode(), overlayPlainVideoOffscreenFrameDecoder.bgMaskEnabled ? 1.0f : 0.0f);
        int fgMaskMode = dVar.getFgMaskMode();
        if (z2 && overlayPlainVideoOffscreenFrameDecoder.fgMaskEnabled) {
            f2 = 1.0f;
        }
        GLES20.glUniform1f(fgMaskMode, f2);
        overlayPlainVideoOffscreenFrameDecoder.g(dVar.getOpaqueInside());
        overlayPlainVideoOffscreenFrameDecoder.t(i3);
        return Unit.INSTANCE;
    }

    public final b A() {
        return new b(-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
    }

    public final c B() {
        return new c(-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
    }

    public final d C() {
        return new d(-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
    }

    public final void D(int width, int height) {
        if (this.outputTexId != 0 && this.outputWidth == width && this.outputHeight == height) {
            return;
        }
        int i = this.outputFboId;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.outputFboId = 0;
        }
        int i2 = this.outputTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.outputTexId = 0;
        }
        com.heytap.health.video.depth.g gVar = com.heytap.health.video.depth.g.a;
        int iE = gVar.e(width, height);
        this.outputTexId = iE;
        this.outputFboId = gVar.b(iE);
        this.outputWidth = width;
        this.outputHeight = height;
    }

    public final void E(int width, int height) {
        if (this.splitBaseFboId != 0 && this.splitPassWidth == width && this.splitPassHeight == height) {
            return;
        }
        n();
        com.heytap.health.video.depth.g gVar = com.heytap.health.video.depth.g.a;
        int iE = gVar.e(width, height);
        this.splitBaseTexId = iE;
        this.splitBaseFboId = gVar.b(iE);
        int iE2 = gVar.e(width, height);
        this.splitPortraitTexId = iE2;
        this.splitPortraitFboId = gVar.b(iE2);
        this.splitPassWidth = width;
        this.splitPassHeight = height;
    }

    public final void F() {
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glFinish();
    }

    public final e G(SampleMode mode) {
        int i = g.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return this.plainHandles;
        }
        if (i == 2) {
            return this.baseHalfHandles;
        }
        if (i == 3) {
            return this.portraitHandles;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void H(String reason, long exportUs, long mappedUs) {
        tho.e("OverlayPlainOffscreenDec", "fact render fail reason=" + reason + " exportUs=" + exportUs + " mappedUs=" + mappedUs + " lastSamplePtsUs=" + this.frameSource.getLastSamplePtsUs() + " split=" + this.splitPortraitSampling);
    }

    public final void I(long timeUs, String mode, int outWidth, int outHeight) {
        if (tho.a.booleanValue()) {
            if ((700000 > timeUs || timeUs >= 900001) && timeUs < 1400000) {
                return;
            }
            tho.d("OverlayPlainOffscreenDec", "fact render ok exportUs=" + timeUs + " mode=" + mode + " lastSamplePtsUs=" + this.frameSource.getLastSamplePtsUs() + " out=" + outWidth + "x" + outHeight + " sharedTex=" + this.outputTexId);
        }
    }

    public final long J() {
        return this.frameSource.j();
    }

    public final boolean K(long timeUs, int outWidth, int outHeight) {
        if (outWidth <= 0 || outHeight <= 0 || !this.frameSource.g()) {
            return false;
        }
        long jH = this.frameSource.h(timeUs);
        if (!this.frameSource.d(timeUs)) {
            H("decode", timeUs, jH);
            return false;
        }
        this.egl.b(outWidth * 2, outHeight * 2);
        this.egl.a();
        if (g.b.d(this.frameGate, 0L, 1, null)) {
            this.surfaceTexture.getTransformMatrix(this.texMatrix);
            return true;
        }
        H("awaitUpdateTexImage", timeUs, jH);
        return false;
    }

    public final Integer L(SampleMode mode) {
        int i = g.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return Integer.valueOf(this.plainProgram);
        }
        if (i == 2) {
            Integer numValueOf = Integer.valueOf(this.baseHalfProgram);
            if (numValueOf.intValue() != 0) {
                return numValueOf;
            }
            return null;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Integer numValueOf2 = Integer.valueOf(this.portraitProgram);
        if (numValueOf2.intValue() != 0) {
            return numValueOf2;
        }
        return null;
    }

    public final void M() {
        this.egl.a();
        this.frameSource.l();
        this.frameGate.e();
        try {
            Result.Companion companion = Result.INSTANCE;
            this.decoderSurface.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.surfaceTexture.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        int i = this.oesTexId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
        m(this.bgMaskTexId);
        m(this.fgMaskTexId);
        this.bgMaskTexId = 0;
        this.fgMaskTexId = 0;
        int i2 = this.outputFboId;
        if (i2 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
            this.outputFboId = 0;
        }
        int i3 = this.outputTexId;
        if (i3 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.outputTexId = 0;
        }
        this.outputWidth = 0;
        this.outputHeight = 0;
        int i4 = this.plainProgram;
        if (i4 != 0) {
            GLES20.glDeleteProgram(i4);
        }
        n();
        int i5 = this.portraitProgram;
        if (i5 != 0) {
            GLES20.glDeleteProgram(i5);
        }
        int i6 = this.baseHalfProgram;
        if (i6 != 0) {
            GLES20.glDeleteProgram(i6);
        }
        int i7 = this.dualComposedProgram;
        if (i7 != 0) {
            GLES20.glDeleteProgram(i7);
        }
        int i8 = this.outlineLayerProgram;
        if (i8 != 0) {
            GLES20.glDeleteProgram(i8);
        }
        int i9 = this.outlineOnlyMaskedProgram;
        if (i9 != 0) {
            GLES20.glDeleteProgram(i9);
        }
        int i10 = this.maskedProgram;
        if (i10 != 0) {
            GLES20.glDeleteProgram(i10);
        }
        int i11 = this.boxDownsampleProgram;
        if (i11 != 0) {
            GLES20.glDeleteProgram(i11);
        }
        int i12 = this.straightPremulProgram;
        if (i12 != 0) {
            GLES20.glDeleteProgram(i12);
        }
        int i13 = this.straightUnpremulProgram;
        if (i13 != 0) {
            GLES20.glDeleteProgram(i13);
        }
        this.supersample.d();
        this.premulScratch.d();
        this.boxedScratch.d();
        this.egl.f();
    }

    public final boolean N(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow) throws Throwable {
        OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder;
        if (!this.splitPortraitSampling) {
            throw new IllegalStateException("renderDofSplitBaseToTexture requires splitPortraitSampling");
        }
        if (this.baseHalfProgram == 0) {
            throw new IllegalStateException("baseHalfProgram missing");
        }
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        E(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            overlayPlainVideoOffscreenFrameDecoder = this;
        } catch (Throwable th) {
            th = th;
            overlayPlainVideoOffscreenFrameDecoder = this;
        }
        try {
            boolean zO = overlayPlainVideoOffscreenFrameDecoder.o(outWidth, outHeight, textureWindow, SampleMode.SPLIT_BASE, timeUs);
            if (zO) {
                overlayPlainVideoOffscreenFrameDecoder.W(overlayPlainVideoOffscreenFrameDecoder.splitBaseFboId, outWidth, outHeight, false);
            }
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glFinish();
            overlayPlainVideoOffscreenFrameDecoder.drawingSharedOutput = false;
            return zO;
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            overlayPlainVideoOffscreenFrameDecoder.drawingSharedOutput = false;
            throw th3;
        }
    }

    public final boolean O(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, @Nullable OutlineMaskParams outlineParams) {
        boolean zP;
        int i;
        int i2;
        if (!this.splitPortraitSampling) {
            throw new IllegalStateException("renderDofSplitComposedToTexture requires splitPortraitSampling");
        }
        if (this.dualComposedProgram == 0) {
            throw new IllegalStateException("dualComposedProgram missing");
        }
        if (outlineParams != null) {
            if (this.outlineLayerProgram == 0) {
                throw new IllegalStateException("outlineLayerProgram missing");
            }
            if (this.outlineOnlyMaskedProgram == 0) {
                throw new IllegalStateException("outlineOnlyMaskedProgram missing");
            }
        }
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        D(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            if (outlineParams != null) {
                w(outWidth, outHeight, textureWindow, timeUs, outlineParams, false, true);
            }
            if (outlineParams != null) {
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                try {
                    zP = p(outWidth, outHeight, textureWindow, timeUs);
                    GLES20.glDisable(3042);
                } catch (Throwable th) {
                    GLES20.glDisable(3042);
                    throw th;
                }
            } else {
                zP = p(outWidth, outHeight, textureWindow, timeUs);
            }
            if (!zP) {
                F();
                this.drawingSharedOutput = false;
                return false;
            }
            if (outlineParams != null) {
                i = outWidth;
                i2 = outHeight;
                r(this, i, i2, textureWindow, timeUs, outlineParams, false, false, 96, null);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            W(this.outputFboId, i, i2, false);
            F();
            this.drawingSharedOutput = false;
            return true;
        } catch (Throwable th2) {
            this.drawingSharedOutput = false;
            throw th2;
        }
    }

    public final boolean P(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, @Nullable OutlineMaskParams outlineParams) {
        boolean zO;
        int i;
        int i2;
        if (!this.splitPortraitSampling) {
            throw new IllegalStateException("renderDofSplitPortraitToTexture requires splitPortraitSampling");
        }
        if (this.portraitProgram == 0) {
            throw new IllegalStateException("portraitProgram missing");
        }
        if (outlineParams != null) {
            if (this.outlineLayerProgram == 0) {
                throw new IllegalStateException("outlineLayerProgram missing");
            }
            if (this.outlineOnlyMaskedProgram == 0) {
                throw new IllegalStateException("outlineOnlyMaskedProgram missing");
            }
        }
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        E(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            if (outlineParams != null) {
                w(outWidth, outHeight, textureWindow, timeUs, outlineParams, false, true);
            }
            if (outlineParams != null) {
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                try {
                    zO = o(outWidth, outHeight, textureWindow, SampleMode.SPLIT_PORTRAIT, timeUs);
                    GLES20.glDisable(3042);
                } catch (Throwable th) {
                    GLES20.glDisable(3042);
                    throw th;
                }
            } else {
                zO = o(outWidth, outHeight, textureWindow, SampleMode.SPLIT_PORTRAIT, timeUs);
            }
            if (!zO) {
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glFinish();
                this.drawingSharedOutput = false;
                return false;
            }
            if (outlineParams != null) {
                i = outWidth;
                i2 = outHeight;
                r(this, i, i2, textureWindow, timeUs, outlineParams, false, false, 96, null);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            W(this.splitPortraitFboId, i, i2, false);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glFinish();
            this.drawingSharedOutput = false;
            return true;
        } catch (Throwable th2) {
            this.drawingSharedOutput = false;
            throw th2;
        }
    }

    @Nullable
    public final Bitmap Q(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, @NotNull SampleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!K(timeUs, outWidth, outHeight)) {
            return null;
        }
        D(outWidth, outHeight);
        k(outWidth, outHeight);
        if (!o(outWidth, outHeight, textureWindow, mode, timeUs)) {
            F();
            return null;
        }
        W(this.outputFboId, outWidth, outHeight, false);
        Bitmap bitmapH = com.heytap.health.video.depth.g.a.h(outWidth, outHeight);
        F();
        return bitmapH;
    }

    public final boolean S(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, @NotNull SampleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        D(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            boolean zO = o(outWidth, outHeight, textureWindow, mode, timeUs);
            if (zO) {
                W(this.outputFboId, outWidth, outHeight, false);
            }
            F();
            this.drawingSharedOutput = false;
            return zO;
        } catch (Throwable th) {
            this.drawingSharedOutput = false;
            throw th;
        }
    }

    public final boolean T(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, boolean splitPortrait, boolean applyBackgroundSlotMask, boolean applyForegroundSlotMask) {
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        D(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            if (this.opaqueInsideSlotMask && !splitPortrait) {
                GLES20.glDisable(3042);
            }
            boolean zV = v(this, outWidth, outHeight, textureWindow, timeUs, splitPortrait, applyBackgroundSlotMask, applyForegroundSlotMask, false, 128, null);
            if (zV) {
                W(this.outputFboId, outWidth, outHeight, false);
            }
            F();
            this.drawingSharedOutput = false;
            return zV;
        } catch (Throwable th) {
            this.drawingSharedOutput = false;
            throw th;
        }
    }

    public final boolean U(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, @NotNull OutlineMaskParams outlineParams) {
        Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
        if (!this.splitPortraitSampling) {
            throw new IllegalStateException("renderOutlineOnlyMaskedToTexture requires splitPortraitSampling");
        }
        if (this.outlineOnlyMaskedProgram == 0) {
            throw new IllegalStateException("outlineOnlyMaskedProgram missing");
        }
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        D(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            if (this.opaqueInsideSlotMask) {
                GLES20.glDisable(3042);
            }
            boolean zX = x(this, outWidth, outHeight, textureWindow, timeUs, outlineParams, false, false, 96, null);
            if (zX) {
                W(this.outputFboId, outWidth, outHeight, false);
            }
            F();
            this.drawingSharedOutput = false;
            return zX;
        } catch (Throwable th) {
            this.drawingSharedOutput = false;
            throw th;
        }
    }

    public final boolean V(long timeUs, int outWidth, int outHeight, @Nullable TextureWindowState textureWindow, boolean clipToBackgroundSlotMask, @Nullable OutlineMaskParams outlineParams) {
        int i;
        if (!this.splitPortraitSampling) {
            throw new IllegalStateException("renderPortraitOnlyToTexture requires splitPortraitSampling");
        }
        if (outlineParams != null && this.outlineLayerProgram == 0) {
            throw new IllegalStateException("outlineLayerProgram missing");
        }
        if (!K(timeUs, outWidth, outHeight)) {
            return false;
        }
        D(outWidth, outHeight);
        this.drawingSharedOutput = true;
        try {
            k(outWidth, outHeight);
            if (!u(outWidth, outHeight, textureWindow, timeUs, true, clipToBackgroundSlotMask, !clipToBackgroundSlotMask, outlineParams != null)) {
                F();
                this.drawingSharedOutput = false;
                return false;
            }
            if (outlineParams != null) {
                i = outHeight;
                q(outWidth, i, textureWindow, timeUs, outlineParams, true, clipToBackgroundSlotMask);
            } else {
                i = outHeight;
            }
            W(this.outputFboId, outWidth, i, outlineParams != null);
            F();
            this.drawingSharedOutput = false;
            return true;
        } catch (Throwable th) {
            this.drawingSharedOutput = false;
            throw th;
        }
    }

    public final void W(int destFbo, int outWidth, int outHeight, boolean sourcePremul) {
        int texId;
        int fboId;
        GLES20.glDisable(3042);
        int i = outWidth * 2;
        int i2 = outHeight * 2;
        if (sourcePremul) {
            texId = this.supersample.getTexId();
        } else {
            this.premulScratch.a(i, i2);
            z(this.straightPremulProgram, this.supersample.getTexId(), i, i2, this.premulScratch.getFboId(), i, i2, true, false);
            texId = this.premulScratch.getTexId();
        }
        int i3 = texId;
        if (sourcePremul) {
            fboId = destFbo;
        } else {
            this.boxedScratch.a(outWidth, outHeight);
            fboId = this.boxedScratch.getFboId();
        }
        z(this.boxDownsampleProgram, i3, i, i2, fboId, outWidth, outHeight, false, true);
        if (sourcePremul) {
            return;
        }
        z(this.straightUnpremulProgram, this.boxedScratch.getTexId(), outWidth, outHeight, destFbo, outWidth, outHeight, false, false);
    }

    public final void X(long durationUs) {
        this.frameSource.n(durationUs);
    }

    public final void Y(boolean enabled) {
        this.opaqueInsideSlotMask = enabled;
    }

    public final void Z(@Nullable Bitmap backgroundSlotMask, @Nullable Bitmap foregroundSlotMask) {
        this.egl.a();
        m(this.bgMaskTexId);
        m(this.fgMaskTexId);
        this.bgMaskTexId = 0;
        this.fgMaskTexId = 0;
        this.bgMaskEnabled = false;
        this.fgMaskEnabled = false;
        if (backgroundSlotMask != null && !backgroundSlotMask.isRecycled()) {
            Integer numH0 = h0(backgroundSlotMask);
            if (numH0 == null) {
                throw new IllegalStateException(("upload bgMask failed " + backgroundSlotMask.getWidth() + "x" + backgroundSlotMask.getHeight()).toString());
            }
            this.bgMaskTexId = numH0.intValue();
            this.bgMaskEnabled = true;
        }
        if (foregroundSlotMask == null || foregroundSlotMask.isRecycled()) {
            return;
        }
        Integer numH02 = h0(foregroundSlotMask);
        if (numH02 != null) {
            this.fgMaskTexId = numH02.intValue();
            this.fgMaskEnabled = true;
            return;
        }
        throw new IllegalStateException(("upload fgMask failed " + foregroundSlotMask.getWidth() + "x" + foregroundSlotMask.getHeight()).toString());
    }

    /* renamed from: a0, reason: from getter */
    public final int getOutputHeight() {
        return this.outputHeight;
    }

    /* renamed from: b0, reason: from getter */
    public final int getOutputTexId() {
        return this.outputTexId;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b, still in use, count: 2, list:
          (r1v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b) from 0x006d: MOVE (r16v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b) = (r1v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b)
          (r1v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b) from 0x0062: MOVE (r16v3 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b) = (r1v0 com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder.b c(int r18, boolean r19) {
        /*
            r17 = this;
            r0 = r18
            com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b r1 = new com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b
            java.lang.String r2 = "uTexture"
            int r2 = android.opengl.GLES20.glGetUniformLocation(r0, r2)
            java.lang.String r3 = "uBgMask"
            int r3 = android.opengl.GLES20.glGetUniformLocation(r0, r3)
            java.lang.String r4 = "uFgMask"
            int r4 = android.opengl.GLES20.glGetUniformLocation(r0, r4)
            java.lang.String r5 = "uTexMatrix"
            int r5 = android.opengl.GLES20.glGetUniformLocation(r0, r5)
            java.lang.String r6 = "uRotation"
            int r6 = android.opengl.GLES20.glGetUniformLocation(r0, r6)
            java.lang.String r7 = "uVisible"
            int r7 = android.opengl.GLES20.glGetUniformLocation(r0, r7)
            java.lang.String r8 = "uPan"
            int r8 = android.opengl.GLES20.glGetUniformLocation(r0, r8)
            java.lang.String r9 = "uThreshold"
            int r9 = android.opengl.GLES20.glGetUniformLocation(r0, r9)
            java.lang.String r10 = "uSoftness"
            int r10 = android.opengl.GLES20.glGetUniformLocation(r0, r10)
            java.lang.String r11 = "uVerticalSplit"
            int r11 = android.opengl.GLES20.glGetUniformLocation(r0, r11)
            java.lang.String r12 = "uBgMaskMode"
            int r12 = android.opengl.GLES20.glGetUniformLocation(r0, r12)
            java.lang.String r13 = "uFgMaskMode"
            int r13 = android.opengl.GLES20.glGetUniformLocation(r0, r13)
            if (r19 == 0) goto L55
            java.lang.String r15 = "uSplitPortraitMode"
            int r15 = android.opengl.GLES20.glGetUniformLocation(r0, r15)
            goto L56
        L55:
            r15 = -1
        L56:
            if (r19 == 0) goto L5f
            java.lang.String r14 = "uOutputPremul"
            int r14 = android.opengl.GLES20.glGetUniformLocation(r0, r14)
            goto L60
        L5f:
            r14 = -1
        L60:
            if (r19 == 0) goto L6d
            r16 = r1
            java.lang.String r1 = "uOpaqueInsideSlotMask"
            int r1 = android.opengl.GLES20.glGetUniformLocation(r0, r1)
            r17 = r1
            goto L71
        L6d:
            r16 = r1
            r17 = -1
        L71:
            java.lang.String r1 = "uContentTexel"
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r1)
            r1 = r16
            r16 = r0
            r0 = r1
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r15
            r15 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder.c(int, boolean):com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder$b");
    }

    /* renamed from: c0, reason: from getter */
    public final int getOutputWidth() {
        return this.outputWidth;
    }

    public final e d(int program) {
        return new e(GLES20.glGetUniformLocation(program, "uTexture"), GLES20.glGetUniformLocation(program, "uTexMatrix"), GLES20.glGetUniformLocation(program, "uRotation"), GLES20.glGetUniformLocation(program, "uVisible"), GLES20.glGetUniformLocation(program, "uPan"), GLES20.glGetUniformLocation(program, "uThreshold"), GLES20.glGetUniformLocation(program, "uSoftness"), GLES20.glGetUniformLocation(program, "uVerticalSplit"), GLES20.glGetUniformLocation(program, "uContentTexel"));
    }

    /* renamed from: d0, reason: from getter */
    public final int getSplitBaseTexId() {
        return this.splitBaseTexId;
    }

    public final void e(int fboId, int width, int height) {
        GLES20.glBindFramebuffer(36160, fboId);
        GLES20.glViewport(0, 0, width, height);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
    }

    /* renamed from: e0, reason: from getter */
    public final int getSplitPassHeight() {
        return this.splitPassHeight;
    }

    public final void f(b h, TextureWindowState textureWindow) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.oesTexId);
        GLES20.glUniform1i(h.getTexture(), 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.bgMaskEnabled ? this.bgMaskTexId : 0);
        GLES20.glUniform1i(h.getBgMask(), 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.fgMaskEnabled ? this.fgMaskTexId : 0);
        GLES20.glUniform1i(h.getFgMask(), 2);
        GLES20.glUniformMatrix4fv(h.getTexMatrix(), 1, false, this.texMatrix, 0);
        GLES20.glUniform1i(h.getRotation(), il5.a.h(this.videoRotationDegrees));
        l(h.getVisible(), h.getPan(), textureWindow);
    }

    /* renamed from: f0, reason: from getter */
    public final int getSplitPassWidth() {
        return this.splitPassWidth;
    }

    public final void g(int handle) {
        if (handle >= 0) {
            GLES20.glUniform1f(handle, this.opaqueInsideSlotMask ? 1.0f : 0.0f);
        }
    }

    /* renamed from: g0, reason: from getter */
    public final int getSplitPortraitTexId() {
        return this.splitPortraitTexId;
    }

    public final c h(int program) {
        return new c(GLES20.glGetUniformLocation(program, "uTexture"), GLES20.glGetUniformLocation(program, "uFgMask"), GLES20.glGetUniformLocation(program, "uBgMask"), GLES20.glGetUniformLocation(program, "uTexMatrix"), GLES20.glGetUniformLocation(program, "uRotation"), GLES20.glGetUniformLocation(program, "uVisible"), GLES20.glGetUniformLocation(program, "uPan"), GLES20.glGetUniformLocation(program, "uThreshold"), GLES20.glGetUniformLocation(program, "uSoftness"), GLES20.glGetUniformLocation(program, "uMorphRadiusDisplay"), GLES20.glGetUniformLocation(program, "uMorphSign"), GLES20.glGetUniformLocation(program, "uOutlineColor"), GLES20.glGetUniformLocation(program, "uFgMaskMode"), GLES20.glGetUniformLocation(program, "uBgMaskMode"), GLES20.glGetUniformLocation(program, "uStraightOutline"), GLES20.glGetUniformLocation(program, "uOutlineBgSlotMask"), GLES20.glGetUniformLocation(program, "uPersonThreshold"), GLES20.glGetUniformLocation(program, "uPersonSoftness"));
    }

    public final Integer h0(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        if (i == 0) {
            return null;
        }
        GLES20.glBindTexture(3553, i);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        return Integer.valueOf(i);
    }

    public final d i(int program) {
        return new d(GLES20.glGetUniformLocation(program, "uTexture"), GLES20.glGetUniformLocation(program, "uBgMask"), GLES20.glGetUniformLocation(program, "uFgMask"), GLES20.glGetUniformLocation(program, "uTexMatrix"), GLES20.glGetUniformLocation(program, "uRotation"), GLES20.glGetUniformLocation(program, "uVisible"), GLES20.glGetUniformLocation(program, "uPan"), GLES20.glGetUniformLocation(program, "uThreshold"), GLES20.glGetUniformLocation(program, "uSoftness"), GLES20.glGetUniformLocation(program, "uMorphRadiusDisplay"), GLES20.glGetUniformLocation(program, "uMorphSign"), GLES20.glGetUniformLocation(program, "uOutlineColor"), GLES20.glGetUniformLocation(program, "uBgMaskMode"), GLES20.glGetUniformLocation(program, "uFgMaskMode"), GLES20.glGetUniformLocation(program, "uClipToSubjectAndStroke"), GLES20.glGetUniformLocation(program, "uOpaqueInsideSlotMask"));
    }

    public final void j(OutlineMaskParams params, int widthPx, int heightPx, int morphRadiusHandle, int morphSignHandle, int colorHandle) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(widthPx, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(heightPx, 1);
        float fMax = Math.max(params.e(), 8.0f);
        GLES20.glUniform2f(morphRadiusHandle, fMax / fCoerceAtLeast, fMax / fCoerceAtLeast2);
        GLES20.glUniform1f(morphSignHandle, 1.0f);
        GLES20.glUniform4f(colorHandle, ((params.getColorArgb() >>> 16) & 255) / 255.0f, ((params.getColorArgb() >>> 8) & 255) / 255.0f, (params.getColorArgb() & 255) / 255.0f, ((params.getColorArgb() >>> 24) & 255) / 255.0f);
    }

    public final void k(int outWidth, int outHeight) {
        int i = outWidth * 2;
        int i2 = outHeight * 2;
        this.supersample.a(i, i2);
        e(this.supersample.getFboId(), i, i2);
    }

    public final void l(int visibleLoc, int panLoc, TextureWindowState textureWindow) {
        if (textureWindow == null || ic4.INSTANCE.b(textureWindow)) {
            textureWindow = null;
        }
        GLES20.glUniform2f(visibleLoc, textureWindow != null ? textureWindow.getVisibleWidth() : 1.0f, textureWindow != null ? textureWindow.getVisibleHeight() : 1.0f);
        GLES20.glUniform2f(panLoc, textureWindow != null ? textureWindow.getPanX() : 0.0f, textureWindow != null ? textureWindow.getPanY() : 0.0f);
    }

    public final void m(int texId) {
        if (texId != 0) {
            GLES20.glDeleteTextures(1, new int[]{texId}, 0);
        }
    }

    public final void n() {
        int i = this.splitBaseFboId;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.splitBaseFboId = 0;
        }
        int i2 = this.splitBaseTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.splitBaseTexId = 0;
        }
        int i3 = this.splitPortraitFboId;
        if (i3 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
            this.splitPortraitFboId = 0;
        }
        int i4 = this.splitPortraitTexId;
        if (i4 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i4}, 0);
            this.splitPortraitTexId = 0;
        }
        this.splitPassWidth = 0;
        this.splitPassHeight = 0;
    }

    public final boolean o(int outWidth, int outHeight, TextureWindowState textureWindow, SampleMode mode, long timeUs) {
        Integer numL = L(mode);
        if (numL == null) {
            return false;
        }
        int iIntValue = numL.intValue();
        e eVarG = G(mode);
        GLES20.glUseProgram(iIntValue);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.oesTexId);
        GLES20.glUniform1i(eVarG.getTexture(), 0);
        GLES20.glUniformMatrix4fv(eVarG.getTexMatrix(), 1, false, this.texMatrix, 0);
        GLES20.glUniform1i(eVarG.getRotation(), il5.a.h(this.videoRotationDegrees));
        l(eVarG.getVisible(), eVarG.getPan(), textureWindow);
        SampleMode sampleMode = SampleMode.SPLIT_PORTRAIT;
        if (mode == sampleMode || mode == SampleMode.SPLIT_BASE) {
            GLES20.glUniform1i(eVarG.getVerticalSplit(), this.verticalSplit);
        }
        if (mode == sampleMode) {
            GLES20.glUniform1f(eVarG.getThreshold(), this.maskThreshold);
            GLES20.glUniform1f(eVarG.getSoftness(), this.maskSoftness);
        }
        if (eVarG.getContentTexel() >= 0) {
            GLES20.glUniform2f(eVarG.getContentTexel(), this.contentTexelX, this.contentTexelY);
        }
        t(iIntValue);
        I(timeUs, mode.name(), outWidth, outHeight);
        return true;
    }

    public final boolean p(int outWidth, int outHeight, TextureWindowState textureWindow, long timeUs) {
        int i = this.dualComposedProgram;
        b bVar = this.dualHandles;
        GLES20.glUseProgram(i);
        f(bVar, textureWindow);
        GLES20.glUniform1i(bVar.getVerticalSplit(), this.verticalSplit);
        GLES20.glUniform1f(bVar.getThreshold(), this.maskThreshold);
        GLES20.glUniform1f(bVar.getSoftness(), this.maskSoftness);
        GLES20.glUniform1f(bVar.getBgMaskMode(), this.bgMaskEnabled ? 1.0f : 0.0f);
        GLES20.glUniform1f(bVar.getFgMaskMode(), this.fgMaskEnabled ? 1.0f : 0.0f);
        if (bVar.getContentTexel() >= 0) {
            GLES20.glUniform2f(bVar.getContentTexel(), this.contentTexelX, this.contentTexelY);
        }
        t(i);
        I(timeUs, "DUAL_COMPOSED(SPLIT_BASE+SPLIT_PORTRAIT)", outWidth, outHeight);
        return true;
    }

    public final void q(final int outWidth, final int outHeight, final TextureWindowState textureWindow, long timeUs, final OutlineMaskParams params, final boolean straightOutline, final boolean clipToBackgroundSlotMask) {
        final int i = this.outlineLayerProgram;
        final c cVar = this.outlineLayerHandles;
        GLES20.glDisable(3042);
        GLES20.glUseProgram(i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.oesTexId);
        exd.a.b(params.getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.yyd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OverlayPlainVideoOffscreenFrameDecoder.s(cVar, this, textureWindow, params, outWidth, outHeight, straightOutline, clipToBackgroundSlotMask, i);
            }
        });
        GLES20.glBindTexture(36197, 0);
        GLES20.glDisable(3042);
        I(timeUs, "DUAL_COMPOSED+OUTLINE_LAYER", outWidth, outHeight);
    }

    public final void t(int program) {
        com.heytap.health.video.depth.g.a.f(program, GLES20.glGetAttribLocation(program, "aPosition"), GLES20.glGetAttribLocation(program, "aTexCoord"), this.vertexBuffer, this.drawingSharedOutput ? this.sharedTexCoordBuffer : this.texCoordBuffer);
    }

    public final boolean u(int outWidth, int outHeight, TextureWindowState textureWindow, long timeUs, boolean splitPortrait, boolean applyBackgroundSlotMask, boolean applyForegroundSlotMask, boolean outputPremul) {
        int i = this.maskedProgram;
        b bVar = this.maskedHandles;
        GLES20.glUseProgram(i);
        f(bVar, textureWindow);
        GLES20.glUniform1i(bVar.getVerticalSplit(), this.verticalSplit);
        GLES20.glUniform1f(bVar.getThreshold(), this.maskThreshold);
        GLES20.glUniform1f(bVar.getSoftness(), this.maskSoftness);
        GLES20.glUniform1f(bVar.getBgMaskMode(), (applyBackgroundSlotMask && this.bgMaskEnabled) ? 1.0f : 0.0f);
        GLES20.glUniform1f(bVar.getFgMaskMode(), (applyForegroundSlotMask && this.fgMaskEnabled) ? 1.0f : 0.0f);
        GLES20.glUniform1f(bVar.getSplitPortraitMode(), splitPortrait ? 1.0f : 0.0f);
        if (bVar.getContentTexel() >= 0) {
            GLES20.glUniform2f(bVar.getContentTexel(), this.contentTexelX, this.contentTexelY);
        }
        g(bVar.getOpaqueInside());
        if (bVar.getOutputPremul() >= 0) {
            GLES20.glUniform1f(bVar.getOutputPremul(), outputPremul ? 1.0f : 0.0f);
        }
        t(i);
        I(timeUs, splitPortrait ? "MASKED_SPLIT_PORTRAIT" : "MASKED_PLAIN", outWidth, outHeight);
        return true;
    }

    public final boolean w(final int outWidth, final int outHeight, final TextureWindowState textureWindow, long timeUs, final OutlineMaskParams params, final boolean clipToSubjectAndStroke, final boolean applyFgMask) {
        final int i = this.outlineOnlyMaskedProgram;
        final d dVar = this.outlineOnlyMaskedHandles;
        GLES20.glUseProgram(i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.oesTexId);
        exd.a.b(params.getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.xyd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OverlayPlainVideoOffscreenFrameDecoder.y(dVar, this, textureWindow, params, outWidth, outHeight, clipToSubjectAndStroke, applyFgMask, i);
            }
        });
        GLES20.glBindTexture(36197, 0);
        I(timeUs, "MASKED_OUTLINE_ONLY", outWidth, outHeight);
        return true;
    }

    public final void z(int program, int sourceTexId, int srcWidth, int srcHeight, int destFboId, int destWidth, int destHeight, boolean straightSource, boolean setTexelSize) {
        if (program == 0) {
            throw new IllegalStateException("slot resolve program missing");
        }
        GLES20.glDisable(3042);
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, destWidth, destHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(program);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(program, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(program, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uTexture");
        if (iGlGetUniformLocation < 0) {
            throw new IllegalStateException("slot resolve uTexture missing");
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sourceTexId);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uAlpha");
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation2, 1.0f);
        }
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uStraightSource");
        if (straightSource) {
            if (iGlGetUniformLocation3 < 0) {
                throw new IllegalStateException("slot resolve uStraightSource missing");
            }
            GLES20.glUniform1f(iGlGetUniformLocation3, 1.0f);
        } else if (iGlGetUniformLocation3 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation3, 0.0f);
        }
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uOpaqueInsideSlotMask");
        if (iGlGetUniformLocation4 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation4, 0.0f);
        }
        if (setTexelSize) {
            int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(program, "uTexelSize");
            if (iGlGetUniformLocation5 < 0) {
                throw new IllegalStateException("slot resolve uTexelSize missing");
            }
            GLES20.glUniform2f(iGlGetUniformLocation5, 1.0f / RangesKt.coerceAtLeast(srcWidth, 1), 1.0f / RangesKt.coerceAtLeast(srcHeight, 1));
        }
        com.heytap.health.video.depth.g.a.f(program, iGlGetAttribLocation, iGlGetAttribLocation2, this.vertexBuffer, this.sharedTexCoordBuffer);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glBindTexture(3553, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OverlayPlainVideoOffscreenFrameDecoder(Context context, Uri uri, int i, boolean z, float f2, float f3, EGLContext eGLContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        EGLContext eGLContext2;
        boolean z2 = (i2 & 8) != 0 ? false : z;
        float f4 = (i2 & 16) != 0 ? 0.5f : f2;
        float f5 = (i2 & 32) != 0 ? 0.08f : f3;
        if ((i2 & 64) != 0) {
            EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            eGLContext2 = EGL_NO_CONTEXT;
        } else {
            eGLContext2 = eGLContext;
        }
        this(context, uri, i, z2, f4, f5, eGLContext2);
    }
}
