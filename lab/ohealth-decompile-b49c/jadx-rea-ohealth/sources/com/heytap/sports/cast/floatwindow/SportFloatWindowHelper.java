package com.heytap.sports.cast.floatwindow;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.sports.cast.floatwindow.SportFloatWindowHelper;
import com.heytap.sports.cast.floatwindow.a;
import com.heytap.sports.cast.util.SportCastTimeoutJob;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.DragClampContext;
import com.oplus.aiunit.vision.ExpandMotionGeometry;
import com.oplus.aiunit.vision.FloatWindowDragClampRanges;
import com.oplus.aiunit.vision.FloatWindowExpandPosAnchor;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a18;
import com.oplus.aiunit.vision.b08;
import com.oplus.aiunit.vision.f18;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j08;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.t08;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.uz7;
import com.oplus.aiunit.vision.x08;
import com.oplus.aiunit.vision.x8k;
import com.oplus.aiunit.vision.xy7;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Â\u00022\u00020\u0001:\u0002\u008c\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0018J-\u0010$\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u000bJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0000¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0006H\u0000¢\u0006\u0004\b*\u0010\bJ\u001b\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0+H\u0000¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0000¢\u0006\u0004\b.\u0010\u000bJ\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001fH\u0000¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001fH\u0000¢\u0006\u0004\b2\u00101J!\u00104\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u0013H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001fH\u0000¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0013H\u0000¢\u0006\u0004\b8\u0010\u0015J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0000¢\u0006\u0004\b;\u0010<J/\u0010?\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u0013H\u0000¢\u0006\u0004\b?\u0010@J3\u0010C\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u001f2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010+H\u0000¢\u0006\u0004\bE\u0010-J\u000f\u0010F\u001a\u00020\tH\u0000¢\u0006\u0004\bF\u0010\u000bJ\u000f\u0010G\u001a\u00020\tH\u0000¢\u0006\u0004\bG\u0010\u000bJ\u000f\u0010H\u001a\u00020\tH\u0000¢\u0006\u0004\bH\u0010\u000bJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u0000¢\u0006\u0004\bK\u0010\u0018J\u000f\u0010L\u001a\u00020\tH\u0000¢\u0006\u0004\bL\u0010\u000bJ\u001f\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020M2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bQ\u0010JJ\u0017\u0010R\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bR\u0010JJS\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001f0+2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u00062\u0006\u0010V\u001a\u00020U2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010W\u001a\u00020\u00132\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\t2\b\b\u0002\u0010[\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\\\u0010\u0018J\u000f\u0010]\u001a\u00020\tH\u0000¢\u0006\u0004\b]\u0010\u000bJ\u000f\u0010^\u001a\u00020\tH\u0000¢\u0006\u0004\b^\u0010\u000bJ\u000f\u0010_\u001a\u00020\tH\u0000¢\u0006\u0004\b_\u0010\u000bJ\u000f\u0010`\u001a\u00020\tH\u0000¢\u0006\u0004\b`\u0010\u000bJ\u000f\u0010a\u001a\u00020\tH\u0000¢\u0006\u0004\ba\u0010\u000bJ?\u0010g\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\u0006\u0010b\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u001f2\u0006\u0010d\u001a\u00020\u00062\u0006\u0010e\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u0006H\u0000¢\u0006\u0004\bg\u0010hJ\u001f\u0010j\u001a\u00020\t2\u0006\u0010i\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\u0006H\u0000¢\u0006\u0004\bj\u0010kJk\u0010s\u001a\u00020U2\u0006\u0010l\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001f2\u0006\u0010d\u001a\u00020\u00062\u0006\u0010e\u001a\u00020\u00062\u0006\u0010m\u001a\u00020\u001f2\u0006\u0010n\u001a\u00020\u001f2\b\b\u0002\u0010o\u001a\u00020\u00132\b\b\u0002\u0010p\u001a\u00020\u00132\n\b\u0002\u0010q\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\bs\u0010tJC\u0010v\u001a\u00020U2\u0006\u0010\u0003\u001a\u00020u2\b\b\u0002\u0010o\u001a\u00020\u00132\b\b\u0002\u0010p\u001a\u00020\u00132\n\b\u0002\u0010q\u001a\u0004\u0018\u00010M2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u001fH\u0000¢\u0006\u0004\bx\u00107J\u000f\u0010y\u001a\u00020\u0013H\u0000¢\u0006\u0004\by\u0010\u0015J7\u0010|\u001a\u00020\t2\b\b\u0002\u0010z\u001a\u00020\u00132\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010=\u001a\u00020\u001f2\b\b\u0002\u0010{\u001a\u00020\u0013H\u0000¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u001fH\u0000¢\u0006\u0004\b~\u00101J\u0017\u0010\u007f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u007f\u0010JJ\u0019\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0080\u0001\u0010JJ\u001d\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0006\u0010=\u001a\u00020\u001fH\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0084\u0001\u0010JJ\u001a\u0010\u0086\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\u0013H\u0000¢\u0006\u0005\b\u0086\u0001\u0010\u0018J\u0019\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0087\u0001\u0010JJ\u001b\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u008b\u0001\u0010\u000bR\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009f\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010¡\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u0098\u0001R \u0010§\u0001\u001a\u00030¢\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R \u0010\u00ad\u0001\u001a\u00030¨\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R \u0010³\u0001\u001a\u00030®\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R \u0010¹\u0001\u001a\u00030´\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R \u0010¿\u0001\u001a\u00030º\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R \u0010Å\u0001\u001a\u00030À\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R&\u0010É\u0001\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010^\u001a\u0005\bÇ\u0001\u00107\"\u0005\bÈ\u0001\u00101R(\u0010Í\u0001\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010\u008d\u0001\u001a\u0006\bË\u0001\u0010\u008f\u0001\"\u0005\bÌ\u0001\u0010\u0005R*\u0010Õ\u0001\u001a\u00030Î\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R,\u0010Ý\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R,\u0010å\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R*\u0010ë\u0001\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0005\bê\u0001\u0010<R,\u0010ó\u0001\u001a\u0005\u0018\u00010ì\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R+\u0010ú\u0001\u001a\u0005\u0018\u00010ô\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b~\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R+\u0010ý\u0001\u001a\u0005\u0018\u00010ô\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bg\u0010õ\u0001\u001a\u0006\bû\u0001\u0010÷\u0001\"\u0006\bü\u0001\u0010ù\u0001R%\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bK\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R)\u0010\u0089\u0002\u001a\u00030\u0083\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b?\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R'\u0010\u008e\u0002\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bY\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\"\u0005\b\u008d\u0002\u0010JR&\u0010\u0092\u0002\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008f\u0002\u0010^\u001a\u0005\b\u0090\u0002\u00107\"\u0005\b\u0091\u0002\u00101R%\u0010\u0095\u0002\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bL\u0010^\u001a\u0005\b\u0093\u0002\u00107\"\u0005\b\u0094\u0002\u00101R%\u0010\u0098\u0002\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b(\u0010^\u001a\u0005\b\u0096\u0002\u00107\"\u0005\b\u0097\u0002\u00101R%\u0010\u009b\u0002\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010^\u001a\u0005\b\u0099\u0002\u00107\"\u0005\b\u009a\u0002\u00101R+\u0010¢\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\ba\u0010\u009d\u0002\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002\"\u0006\b \u0002\u0010¡\u0002R(\u0010¦\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010£\u0002\u001a\u0005\b¤\u0002\u0010\b\"\u0006\b¥\u0002\u0010\u008a\u0001R(\u0010ª\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b§\u0002\u0010£\u0002\u001a\u0005\b¨\u0002\u0010\b\"\u0006\b©\u0002\u0010\u008a\u0001R&\u0010®\u0002\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b«\u0002\u0010^\u001a\u0005\b¬\u0002\u00107\"\u0005\b\u00ad\u0002\u00101R'\u0010±\u0002\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b£\u0002\u0010\u008e\u0001\u001a\u0005\b¯\u0002\u0010\u0015\"\u0005\b°\u0002\u0010\u0018R6\u0010·\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b²\u0002\u0010³\u0002\u001a\u0005\b´\u0002\u0010-\"\u0006\bµ\u0002\u0010¶\u0002R)\u0010¾\u0002\u001a\u00030¸\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b¹\u0002\u0010&\u001a\u0006\bº\u0002\u0010»\u0002\"\u0006\b¼\u0002\u0010½\u0002R&\u0010Á\u0002\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b^\u0010\u008e\u0001\u001a\u0005\b¿\u0002\u0010\u0015\"\u0005\bÀ\u0002\u0010\u0018R&\u0010Ä\u0002\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b&\u0010\u008e\u0001\u001a\u0005\bÂ\u0002\u0010\u0015\"\u0005\bÃ\u0002\u0010\u0018R)\u0010È\u0002\u001a\u00030¸\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bÅ\u0002\u0010&\u001a\u0006\bÆ\u0002\u0010»\u0002\"\u0006\bÇ\u0002\u0010½\u0002R%\u0010Ê\u0002\u001a\t\u0012\u0004\u0012\u00020\r0þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b6\u0010ÿ\u0001\u001a\u0006\bÉ\u0002\u0010\u0081\u0002R%\u0010Ì\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b)\u0010ÿ\u0001\u001a\u0006\bË\u0002\u0010\u0081\u0002R%\u0010Î\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b'\u0010ÿ\u0001\u001a\u0006\bÍ\u0002\u0010\u0081\u0002R&\u0010Ñ\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÏ\u0002\u0010ÿ\u0001\u001a\u0006\bÐ\u0002\u0010\u0081\u0002R'\u0010Ó\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00060þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b;\u0010ÿ\u0001\u001a\u0006\bÒ\u0002\u0010\u0081\u0002R*\u0010Ù\u0002\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\f\u0010Ô\u0002\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R+\u0010Ý\u0002\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÚ\u0002\u0010Ô\u0002\u001a\u0006\bÛ\u0002\u0010Ö\u0002\"\u0006\bÜ\u0002\u0010Ø\u0002R%\u0010ß\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bG\u0010ÿ\u0001\u001a\u0006\bÞ\u0002\u0010\u0081\u0002R%\u0010á\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bO\u0010ÿ\u0001\u001a\u0006\bà\u0002\u0010\u0081\u0002R%\u0010ã\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130þ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bQ\u0010ÿ\u0001\u001a\u0006\bâ\u0002\u0010\u0081\u0002R&\u0010å\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÕ\u0002\u0010ÿ\u0001\u001a\u0006\bä\u0002\u0010\u0081\u0002R+\u0010ì\u0002\u001a\u0004\u0018\u00010M8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bæ\u0002\u0010ç\u0002\u001a\u0006\bè\u0002\u0010é\u0002\"\u0006\bê\u0002\u0010ë\u0002R'\u0010ï\u0002\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÙ\u0001\u0010\u008e\u0001\u001a\u0005\bí\u0002\u0010\u0015\"\u0005\bî\u0002\u0010\u0018R'\u0010ò\u0002\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÍ\u0002\u0010\u008e\u0001\u001a\u0005\bð\u0002\u0010\u0015\"\u0005\bñ\u0002\u0010\u0018R+\u0010õ\u0002\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010Ô\u0002\u001a\u0006\bó\u0002\u0010Ö\u0002\"\u0006\bô\u0002\u0010Ø\u0002R*\u0010ú\u0002\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010ö\u0002\u001a\u0006\b÷\u0002\u0010ø\u0002\"\u0005\bù\u0002\u0010\u001cR&\u0010û\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b÷\u0002\u0010ÿ\u0001\u001a\u0006\bæ\u0002\u0010\u0081\u0002R&\u0010ý\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bè\u0002\u0010ÿ\u0001\u001a\u0006\bü\u0002\u0010\u0081\u0002R \u0010\u0082\u0003\u001a\u00030þ\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÇ\u0001\u0010ÿ\u0002\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R \u0010\u0087\u0003\u001a\u00030\u0083\u00038\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÞ\u0002\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003¨\u0006\u0088\u0003"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a1", "()F", "", "h2", "()V", "Q", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "reason", "q2", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "", "Y0", "()Z", "active", "y1", "(Z)V", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, "A1", "(Landroid/app/PendingIntent;)V", DownloadService.KEY_FOREGROUND, "w1", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "B1", "(IIII)V", "J", "N", "z", "M", "r1", "Lkotlin/Pair;", "k2", "()Lkotlin/Pair;", "Q0", "displayId", "o2", "(I)V", "b1", "applyLayout", "l1", "(Ljava/lang/String;Z)V", "L", "()I", "U0", "Landroid/view/WindowManager$LayoutParams;", "lp", "P", "(Landroid/view/WindowManager$LayoutParams;)V", "traceId", "forceReattach", "v", "(Landroid/view/WindowManager$LayoutParams;ILjava/lang/String;Z)V", "targetDp", "layoutY", "e2", "(ILjava/lang/String;ILjava/lang/Integer;)V", "j0", "S0", "S", "j2", "s1", "(Ljava/lang/String;)V", "u", "y", "Lcom/heytap/sports/cast/floatwindow/a$a;", "bounds", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/String;)V", "U", "i1", "ratioX", "ratioY", "Lcom/oplus/aiunit/vision/rz7;", "targetRanges", "windowYIsScreenCoordinate", "layoutMinusScreenYOverride", "w", "(FFLcom/oplus/aiunit/vision/rz7;Ljava/lang/String;ZLjava/lang/Integer;)Lkotlin/Pair;", "fromDisplayChange", "j1", "g1", "I", "e1", "d1", "B", "dy", "screenH", "density", "scale", "beforeTransY", "t", "(Landroid/view/WindowManager$LayoutParams;FIFFF)V", "dx", "R0", "(FF)V", "screenW", "offsetY", "windowHeightPx", "ignoreVideoClamp", "forceVideoClamp", "videoBoundsOverride", "layoutMinusOverride", "n1", "(IIFFIIZZLcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/rz7;", "Lcom/oplus/aiunit/vision/mk6;", "o1", "(Lcom/oplus/aiunit/vision/mk6;ZZLcom/heytap/sports/cast/floatwindow/a$a;Ljava/lang/Integer;)Lcom/oplus/aiunit/vision/rz7;", "c1", "X0", "restoreDataPanelTopAnimation", "clearScreenCompensation", "m2", "(ZLjava/lang/String;IZ)V", CmcdData.STREAMING_FORMAT_SS, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "t1", "Lcom/oplus/aiunit/vision/u87;", "h1", "(I)Lcom/oplus/aiunit/vision/u87;", "C", "expanded", "L1", "l2", ResourcesUtil.ResourceType.RAW, "p2", "(F)V", "f1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Z", "()Landroid/content/Context;", "Lcom/oplus/aiunit/vision/t2k;", "b", "Lcom/oplus/aiunit/vision/t2k;", "B0", "()Lcom/oplus/aiunit/vision/t2k;", "mainScope", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "c", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "expandIdleTimeout", "Lcom/oplus/aiunit/vision/b08;", "d", "Lcom/oplus/aiunit/vision/b08;", "o0", "()Lcom/oplus/aiunit/vision/b08;", "expandIdleController", "e", "courseEntryRevealTimeout", "Lcom/heytap/sports/cast/floatwindow/h;", "f", "Lcom/heytap/sports/cast/floatwindow/h;", "a0", "()Lcom/heytap/sports/cast/floatwindow/h;", "courseEntryRevealController", "Landroid/hardware/display/DisplayManager;", "g", "Landroid/hardware/display/DisplayManager;", "h0", "()Landroid/hardware/display/DisplayManager;", "displayManager", "Lcom/oplus/aiunit/vision/xy7;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/xy7;", "getCastDisplayTracker$sport_cast_release", "()Lcom/oplus/aiunit/vision/xy7;", "castDisplayTracker", "Lcom/heytap/sports/cast/floatwindow/u;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/cast/floatwindow/u;", "getWindowController$sport_cast_release", "()Lcom/heytap/sports/cast/floatwindow/u;", "windowController", "Lcom/heytap/sports/cast/floatwindow/l;", "j", "Lcom/heytap/sports/cast/floatwindow/l;", "getDragController$sport_cast_release", "()Lcom/heytap/sports/cast/floatwindow/l;", "dragController", "Lcom/heytap/sports/cast/floatwindow/m;", "k", "Lcom/heytap/sports/cast/floatwindow/m;", "getExpandController$sport_cast_release", "()Lcom/heytap/sports/cast/floatwindow/m;", "expandController", CmcdData.STREAM_TYPE_LIVE, "d0", "E1", "currentDisplayId", CmcdData.OBJECT_TYPE_MANIFEST, "K0", "d2", "windowContext", "Landroid/view/WindowManager;", "n", "Landroid/view/WindowManager;", "M0", "()Landroid/view/WindowManager;", "g2", "(Landroid/view/WindowManager;)V", "windowManager", "Landroidx/compose/ui/platform/ComposeView;", "o", "Landroidx/compose/ui/platform/ComposeView;", "X", "()Landroidx/compose/ui/platform/ComposeView;", "v1", "(Landroidx/compose/ui/platform/ComposeView;)V", "composeView", "Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;", TtmlNode.TAG_P, "Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;", "A0", "()Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;", "S1", "(Lcom/heytap/sports/cast/floatwindow/FloatingWindowLifecycleOwner;)V", "lifecycleOwner", "q", "Landroid/view/WindowManager$LayoutParams;", "z0", "()Landroid/view/WindowManager$LayoutParams;", Node.I_TAG, "layoutParams", "Landroid/animation/ValueAnimator;", "r", "Landroid/animation/ValueAnimator;", "y0", "()Landroid/animation/ValueAnimator;", "Q1", "(Landroid/animation/ValueAnimator;)V", "layoutOnlyAnimator", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "F0", "()Ljava/lang/Runnable;", "W1", "(Ljava/lang/Runnable;)V", "pendingMotionSettleRunnable", "D0", "U1", "pendingCollapseDataRunnable", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "s0", "()Landroidx/compose/runtime/MutableState;", "expandedDataPanelTopDpState", "Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "x0", "()Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "P1", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;)V", "lastExpandStrategy", "Ljava/lang/String;", "w0", "()Ljava/lang/String;", "O1", "lastExpandReason", "x", "l0", "F1", "expandAnchorDataTopPx", "p0", "I1", "expandStartLayoutY", "r0", "K1", "expandStartWmScreenTopPx", "m0", "G1", "expandEndLayoutY", "Lcom/oplus/aiunit/vision/c08;", "Lcom/oplus/aiunit/vision/c08;", "I0", "()Lcom/oplus/aiunit/vision/c08;", "a2", "(Lcom/oplus/aiunit/vision/c08;)V", "posTraceExpandAnchor", UserInfo.SEX_FEMALE, "q0", "J1", "expandStartTranslationY", "D", "n0", "H1", "expandEndTranslationY", ExifInterface.LONGITUDE_EAST, "C0", "T1", "motionTraceSeq", "G0", "Y1", "pendingReapplyFromDisplayChange", "G", "Lkotlin/Pair;", "v0", "N1", "(Lkotlin/Pair;)V", "lastDisplaySizePx", "", "H", "u0", "()J", "M1", "(J)V", "lastDisplayChangedAtMs", "Z0", "b2", "isShowing", "f0", "setDesiredVisible$sport_cast_release", "desiredVisible", "K", "getGeneration$sport_cast_release", "setGeneration$sport_cast_release", "generation", "g0", "displayDataState", "W0", "isExpandedState", "Y", "contentOpacityState", UserInfo.SEX_OTHER, "k0", "enableDataPanelTopAnimationState", "t0", "forcedDataPanelTopDpState", "Ljava/lang/Integer;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Ljava/lang/Integer;", "u1", "(Ljava/lang/Integer;)V", "cachedLayoutToScreenDeltaPx", "R", "H0", "Z1", "pendingTeleportIntendedScreenX", "e0", "dataPanelHeightDpState", "L0", "windowHeightDpState", "V0", "isCourseProjectionState", "T0", "isCourseActivityForegroundState", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/sports/cast/floatwindow/a$a;", "c0", "()Lcom/heytap/sports/cast/floatwindow/a$a;", "D1", "(Lcom/heytap/sports/cast/floatwindow/a$a;)V", "courseVideoDragBoundsPx", "getPendingReapplyAfterVideoBounds$sport_cast_release", "X1", "pendingReapplyAfterVideoBounds", "E0", "V1", "pendingDesktopReapplyUntilPortrait", "J0", "c2", "stableDesktopLayoutMinusScreenY", "Landroid/app/PendingIntent;", "b0", "()Landroid/app/PendingIntent;", "setCourseReturnPendingIntent$sport_cast_release", "courseReturnPendingIntent", "castStateValue", "i0", "displayRevision", "Landroid/database/ContentObserver;", "Landroid/database/ContentObserver;", "getCastSettingsObserver$sport_cast_release", "()Landroid/database/ContentObserver;", "castSettingsObserver", "Landroid/hardware/display/DisplayManager$DisplayListener;", "Landroid/hardware/display/DisplayManager$DisplayListener;", "getDisplayListener$sport_cast_release", "()Landroid/hardware/display/DisplayManager$DisplayListener;", "displayListener", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportFloatWindowHelper {
    public static final int g0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int expandEndLayoutY;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public FloatWindowExpandPosAnchor posTraceExpandAnchor;

    /* renamed from: C, reason: from kotlin metadata */
    public float expandStartTranslationY;

    /* renamed from: D, reason: from kotlin metadata */
    public float expandEndTranslationY;

    /* renamed from: E, reason: from kotlin metadata */
    public int motionTraceSeq;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean pendingReapplyFromDisplayChange;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public Pair<Integer, Integer> lastDisplaySizePx;

    /* renamed from: H, reason: from kotlin metadata */
    public long lastDisplayChangedAtMs;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isShowing;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean desiredVisible;

    /* renamed from: K, reason: from kotlin metadata */
    public long generation;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final MutableState<WatchSportDisplayData> displayDataState;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isExpandedState;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> contentOpacityState;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> enableDataPanelTopAnimationState;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> forcedDataPanelTopDpState;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public Integer cachedLayoutToScreenDeltaPx;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public Integer pendingTeleportIntendedScreenX;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> dataPanelHeightDpState;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> windowHeightDpState;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isCourseProjectionState;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isCourseActivityForegroundState;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public a.VideoBoundsPx courseVideoDragBoundsPx;

    /* renamed from: X, reason: from kotlin metadata */
    public boolean pendingReapplyAfterVideoBounds;

    /* renamed from: Y, reason: from kotlin metadata */
    public boolean pendingDesktopReapplyUntilPortrait;

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public Integer stableDesktopLayoutMinusScreenY;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: a0, reason: from kotlin metadata */
    @Nullable
    public PendingIntent courseReturnPendingIntent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> castStateValue;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob expandIdleTimeout;

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> displayRevision;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final b08 expandIdleController;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final ContentObserver castSettingsObserver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob courseEntryRevealTimeout;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final DisplayManager.DisplayListener displayListener;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final h courseEntryRevealController;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final DisplayManager displayManager;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final xy7 castDisplayTracker;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final u windowController;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final l dragController;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final m expandController;

    /* renamed from: l, reason: from kotlin metadata */
    public int currentDisplayId;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Context windowContext;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public WindowManager windowManager;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ComposeView composeView;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public FloatingWindowLifecycleOwner lifecycleOwner;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public WindowManager.LayoutParams layoutParams;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator layoutOnlyAnimator;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Runnable pendingMotionSettleRunnable;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Runnable pendingCollapseDataRunnable;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> expandedDataPanelTopDpState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public FloatWindowExpandStrategy lastExpandStrategy;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public String lastExpandReason;

    /* renamed from: x, reason: from kotlin metadata */
    public int expandAnchorDataTopPx;

    /* renamed from: y, reason: from kotlin metadata */
    public int expandStartLayoutY;

    /* renamed from: z, reason: from kotlin metadata */
    public int expandStartWmScreenTopPx;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/cast/floatwindow/SportFloatWindowHelper$b", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ContentObserver {
        public b() {
            super(null);
        }

        public static final Unit b(SportFloatWindowHelper sportFloatWindowHelper) {
            sportFloatWindowHelper.Q0();
            return Unit.INSTANCE;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            t2k mainScope = SportFloatWindowHelper.this.getMainScope();
            final SportFloatWindowHelper sportFloatWindowHelper = SportFloatWindowHelper.this;
            mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.p9k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportFloatWindowHelper.b.b(sportFloatWindowHelper);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/heytap/sports/cast/floatwindow/SportFloatWindowHelper$c", "Landroid/hardware/display/DisplayManager$DisplayListener;", "", "displayId", "", "onDisplayAdded", "(I)V", "onDisplayRemoved", "onDisplayChanged", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements DisplayManager.DisplayListener {
        public c() {
        }

        public static final Unit c(int i, SportFloatWindowHelper sportFloatWindowHelper) {
            if (i != sportFloatWindowHelper.getCurrentDisplayId() || !sportFloatWindowHelper.Z0()) {
                return Unit.INSTANCE;
            }
            Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
            Pair<Integer, Integer> pairV0 = sportFloatWindowHelper.v0();
            if (pairJ0 != null && Intrinsics.areEqual(pairV0, pairJ0)) {
                t08.l(sportFloatWindowHelper, "displayChanged ignored: geometry unchanged size=" + pairJ0);
                return Unit.INSTANCE;
            }
            sportFloatWindowHelper.N1(pairJ0);
            sportFloatWindowHelper.M1(SystemClock.elapsedRealtime());
            sportFloatWindowHelper.Z1(null);
            t08.l(sportFloatWindowHelper, "displayChanged accepted: oldSize=" + pairV0 + ", newSize=" + pairJ0);
            if (f18.a.c(sportFloatWindowHelper.getPendingDesktopReapplyUntilPortrait(), pairJ0 != null ? pairJ0.getFirst().intValue() : 0, pairJ0 != null ? pairJ0.getSecond().intValue() : 0)) {
                sportFloatWindowHelper.V1(false);
                f2b.o("SportFloatWindowHelper", "displayChanged flush deferred desktop reapply: size=" + pairJ0);
                MutableState<Integer> mutableStateI0 = sportFloatWindowHelper.i0();
                mutableStateI0.setValue(Integer.valueOf(mutableStateI0.getValue().intValue() + 1));
                sportFloatWindowHelper.j1(true);
                return Unit.INSTANCE;
            }
            if (sportFloatWindowHelper.getPendingDesktopReapplyUntilPortrait()) {
                f2b.o("SportFloatWindowHelper", "displayChanged still waiting for portrait desktop reapply: size=" + pairJ0);
                return Unit.INSTANCE;
            }
            if (sportFloatWindowHelper.V0().getValue().booleanValue() && sportFloatWindowHelper.T0().getValue().booleanValue()) {
                sportFloatWindowHelper.X1(true);
                f2b.o("SportFloatWindowHelper", "displayChanged deferred during course foreground: oldSize=" + pairV0 + ", newSize=" + pairJ0 + ", videoBounds=" + sportFloatWindowHelper.getCourseVideoDragBoundsPx());
                sportFloatWindowHelper.i1("displayChanged_staleVideoBounds");
            } else if (sportFloatWindowHelper.X0()) {
                sportFloatWindowHelper.Y1(true);
                f2b.o("SportFloatWindowHelper", "displayChanged deferred during layout motion: oldSize=" + pairV0 + ", newSize=" + pairJ0);
            } else {
                f2b.o("SportFloatWindowHelper", "displayChanged reapply: oldSize=" + pairV0 + ", newSize=" + pairJ0 + ", clamp=" + n.l(sportFloatWindowHelper));
                MutableState<Integer> mutableStateI02 = sportFloatWindowHelper.i0();
                mutableStateI02.setValue(Integer.valueOf(mutableStateI02.getValue().intValue() + 1));
                sportFloatWindowHelper.j1(true);
            }
            return Unit.INSTANCE;
        }

        public static final Unit d(int i, SportFloatWindowHelper sportFloatWindowHelper) {
            if (i == sportFloatWindowHelper.getCurrentDisplayId()) {
                f2b.v("SportFloatWindowHelper", "current display " + i + " removed, fallback to default");
                sportFloatWindowHelper.b1(0);
            }
            return Unit.INSTANCE;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int displayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(final int displayId) {
            t2k mainScope = SportFloatWindowHelper.this.getMainScope();
            final SportFloatWindowHelper sportFloatWindowHelper = SportFloatWindowHelper.this;
            mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.q9k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportFloatWindowHelper.c.c(displayId, sportFloatWindowHelper);
                }
            });
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(final int displayId) {
            t2k mainScope = SportFloatWindowHelper.this.getMainScope();
            final SportFloatWindowHelper sportFloatWindowHelper = SportFloatWindowHelper.this;
            mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.r9k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportFloatWindowHelper.c.d(displayId, sportFloatWindowHelper);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportFloatWindowHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        t2k t2kVar = new t2k(null, 1, null == true ? 1 : 0);
        this.mainScope = t2kVar;
        SportCastTimeoutJob sportCastTimeoutJob = new SportCastTimeoutJob(t2kVar);
        this.expandIdleTimeout = sportCastTimeoutJob;
        this.expandIdleController = new b08(0L, new SportFloatWindowHelper$expandIdleController$1(sportCastTimeoutJob), new SportFloatWindowHelper$expandIdleController$2(sportCastTimeoutJob), 1, null);
        SportCastTimeoutJob sportCastTimeoutJob2 = new SportCastTimeoutJob(t2kVar);
        this.courseEntryRevealTimeout = sportCastTimeoutJob2;
        this.courseEntryRevealController = new h(0L, new SportFloatWindowHelper$courseEntryRevealController$1(sportCastTimeoutJob2), new SportFloatWindowHelper$courseEntryRevealController$2(sportCastTimeoutJob2), 1, null);
        Object systemService = context.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        DisplayManager displayManager = (DisplayManager) systemService;
        this.displayManager = displayManager;
        this.castDisplayTracker = new xy7(context, new Function0() { // from class: com.oplus.aiunit.vision.j9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.D(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.k9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(SportFloatWindowHelper.E(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.l9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SportFloatWindowHelper.F(this.i));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.m9k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportFloatWindowHelper.G(this.i, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.n9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SportFloatWindowHelper.H(this.i));
            }
        });
        this.windowController = new u(this);
        this.dragController = new l(this);
        this.expandController = new m(this);
        this.windowContext = context;
        Object systemService2 = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService2;
        this.expandedDataPanelTopDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.lastExpandStrategy = FloatWindowExpandStrategy.TOP_COMPENSATE;
        this.lastExpandReason = "default_top";
        this.displayDataState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null), null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.isExpandedState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.contentOpacityState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(a1()), null, 2, null);
        this.enableDataPanelTopAnimationState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.forcedDataPanelTopDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        Integer numValueOf = Integer.valueOf(DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE);
        this.dataPanelHeightDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(numValueOf, null, 2, null);
        this.windowHeightDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(numValueOf, null, 2, null);
        this.isCourseProjectionState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.isCourseActivityForegroundState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.castStateValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.displayRevision = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        b bVar = new b();
        this.castSettingsObserver = bVar;
        c cVar = new c();
        this.displayListener = cVar;
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("cast_business_info"), false, bVar);
        displayManager.registerDisplayListener(cVar, null);
        t2kVar.c(new Function0() { // from class: com.oplus.aiunit.vision.o9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.r(this.i);
            }
        });
    }

    public static final Unit C1(a.VideoBoundsPx videoBoundsPx, SportFloatWindowHelper sportFloatWindowHelper) {
        if (!videoBoundsPx.e()) {
            f2b.v("SportFloatWindowHelper", "setCourseVideoDragBounds: invalid bounds " + videoBoundsPx);
            sportFloatWindowHelper.U("setCourseVideoDragBounds invalid");
        } else if (sportFloatWindowHelper.courseVideoDragBoundsPx == null) {
            f2b.o("SportFloatWindowHelper", "setCourseVideoDragBounds: enter video clamp, bounds=" + videoBoundsPx);
            sportFloatWindowHelper.T(videoBoundsPx, "setCourseVideoDragBounds");
        } else {
            sportFloatWindowHelper.courseVideoDragBoundsPx = videoBoundsPx;
            DragClampContext dragClampContextE = n.e(sportFloatWindowHelper);
            boolean z = true;
            boolean z2 = dragClampContextE != null && n.b(sportFloatWindowHelper, videoBoundsPx, dragClampContextE.getScreenW(), dragClampContextE.getScreenH());
            f2b.o("SportFloatWindowHelper", "setCourseVideoDragBounds: update bounds=" + videoBoundsPx + ", plausible=" + z2 + ", pendingReapply=" + sportFloatWindowHelper.pendingReapplyAfterVideoBounds);
            if (sportFloatWindowHelper.isShowing) {
                if (z2 && !sportFloatWindowHelper.pendingReapplyAfterVideoBounds) {
                    z = false;
                }
                sportFloatWindowHelper.pendingReapplyAfterVideoBounds = z;
                sportFloatWindowHelper.i1("setCourseVideoDragBounds_update");
                if (z2) {
                    sportFloatWindowHelper.pendingReapplyAfterVideoBounds = false;
                    sportFloatWindowHelper.s1("video_bounds_plausible_update");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Pair D(SportFloatWindowHelper sportFloatWindowHelper) {
        return sportFloatWindowHelper.j0();
    }

    public static final float E(SportFloatWindowHelper sportFloatWindowHelper) {
        return sportFloatWindowHelper.windowContext.getResources().getDisplayMetrics().density;
    }

    public static final int F(SportFloatWindowHelper sportFloatWindowHelper) {
        return sportFloatWindowHelper.castStateValue.getValue().intValue();
    }

    public static final Unit G(SportFloatWindowHelper sportFloatWindowHelper, int i) {
        sportFloatWindowHelper.castStateValue.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final int H(SportFloatWindowHelper sportFloatWindowHelper) {
        return sportFloatWindowHelper.currentDisplayId;
    }

    public static final Unit K(SportFloatWindowHelper sportFloatWindowHelper) {
        f2b.o("SportFloatWindowHelper", "clearCourseVideoDragBounds: videoBounds=" + sportFloatWindowHelper.courseVideoDragBoundsPx);
        sportFloatWindowHelper.U("clearCourseVideoDragBounds");
        return Unit.INSTANCE;
    }

    public static final Unit N0(final SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, int i3, boolean z, boolean z2) {
        if (z) {
            sportFloatWindowHelper.L1(false);
        }
        sportFloatWindowHelper.b1(i3);
        if (!z2) {
            if (i2 == 2) {
                sportFloatWindowHelper.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.e9k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportFloatWindowHelper.O0(this.i);
                    }
                });
            } else if (i != i2) {
                sportFloatWindowHelper.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.f9k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportFloatWindowHelper.P0(this.i);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit O(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.S();
        try {
            try {
                sportFloatWindowHelper.context.getContentResolver().unregisterContentObserver(sportFloatWindowHelper.castSettingsObserver);
                sportFloatWindowHelper.displayManager.unregisterDisplayListener(sportFloatWindowHelper.displayListener);
            } catch (Exception e) {
                f2b.g("SportFloatWindowHelper", "destroy cleanup failed: " + e.getMessage());
            }
            return Unit.INSTANCE;
        } finally {
            sportFloatWindowHelper.mainScope.b();
        }
    }

    public static final Unit O0(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.y();
        return Unit.INSTANCE;
    }

    public static final Unit P0(SportFloatWindowHelper sportFloatWindowHelper) {
        k1(sportFloatWindowHelper, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit R(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.S();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void f2(SportFloatWindowHelper sportFloatWindowHelper, int i, String str, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        sportFloatWindowHelper.e2(i, str, i2, num);
    }

    public static final Unit i2(long j, SportFloatWindowHelper sportFloatWindowHelper) {
        long j2 = sportFloatWindowHelper.generation;
        if (j == j2 && sportFloatWindowHelper.desiredVisible) {
            sportFloatWindowHelper.j2();
        } else {
            x8k.a.d("float_show", "outcome=skip_stale generation=" + j + " current=" + j2 + " desired=" + sportFloatWindowHelper.desiredVisible);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void k1(SportFloatWindowHelper sportFloatWindowHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sportFloatWindowHelper.j1(z);
    }

    public static /* synthetic */ void m1(SportFloatWindowHelper sportFloatWindowHelper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        sportFloatWindowHelper.l1(str, z);
    }

    public static /* synthetic */ void n2(SportFloatWindowHelper sportFloatWindowHelper, boolean z, String str, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            str = "stopWindowYAnimation";
        }
        if ((i2 & 4) != 0) {
            i = sportFloatWindowHelper.motionTraceSeq;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        sportFloatWindowHelper.m2(z, str, i, z2);
    }

    public static /* synthetic */ FloatWindowDragClampRanges p1(SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, float f, float f2, int i3, int i4, boolean z, boolean z2, a.VideoBoundsPx videoBoundsPx, Integer num, int i5, Object obj) {
        if ((i5 & 64) != 0) {
            z = false;
        }
        if ((i5 & 128) != 0) {
            z2 = false;
        }
        if ((i5 & 256) != 0) {
            videoBoundsPx = sportFloatWindowHelper.courseVideoDragBoundsPx;
        }
        if ((i5 & 512) != 0) {
            num = null;
        }
        return sportFloatWindowHelper.n1(i, i2, f, f2, i3, i4, z, z2, videoBoundsPx, num);
    }

    public static /* synthetic */ FloatWindowDragClampRanges q1(SportFloatWindowHelper sportFloatWindowHelper, DragClampContext dragClampContext, boolean z, boolean z2, a.VideoBoundsPx videoBoundsPx, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            videoBoundsPx = sportFloatWindowHelper.courseVideoDragBoundsPx;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        return sportFloatWindowHelper.o1(dragClampContext, z, z2, videoBoundsPx, num);
    }

    public static final Unit r(SportFloatWindowHelper sportFloatWindowHelper) {
        sportFloatWindowHelper.Q0();
        return Unit.INSTANCE;
    }

    public static final Unit r2(SportFloatWindowHelper sportFloatWindowHelper, WatchSportDisplayData watchSportDisplayData, String str) {
        boolean isPaused = sportFloatWindowHelper.displayDataState.getValue().getIsPaused();
        sportFloatWindowHelper.displayDataState.setValue(watchSportDisplayData);
        if (isPaused != watchSportDisplayData.getIsPaused()) {
            f2b.o("SportFloatWindowHelper", "updateData: reason=" + str + ", isPaused " + isPaused + "->" + watchSportDisplayData.getIsPaused());
        }
        m1(sportFloatWindowHelper, "updateData_" + str, false, 2, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Pair x(SportFloatWindowHelper sportFloatWindowHelper, float f, float f2, FloatWindowDragClampRanges floatWindowDragClampRanges, String str, boolean z, Integer num, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            num = null;
        }
        return sportFloatWindowHelper.w(f, f2, floatWindowDragClampRanges, str, z2, num);
    }

    public static final Unit x1(SportFloatWindowHelper sportFloatWindowHelper, boolean z) {
        sportFloatWindowHelper.u(z);
        return Unit.INSTANCE;
    }

    public static final Unit z1(SportFloatWindowHelper sportFloatWindowHelper, boolean z) {
        sportFloatWindowHelper.isCourseProjectionState.setValue(Boolean.valueOf(z));
        if (!z) {
            sportFloatWindowHelper.isCourseActivityForegroundState.setValue(Boolean.FALSE);
            sportFloatWindowHelper.courseReturnPendingIntent = null;
        }
        m1(sportFloatWindowHelper, "setCourseProjectionActive", false, 2, null);
        return Unit.INSTANCE;
    }

    public final void A(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.expandController.i(reason);
    }

    @Nullable
    /* renamed from: A0, reason: from getter */
    public final FloatingWindowLifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final void A1(@Nullable PendingIntent pendingIntent) {
        this.courseReturnPendingIntent = pendingIntent;
    }

    public final void B() {
        this.dragController.f();
    }

    @NotNull
    /* renamed from: B0, reason: from getter */
    public final t2k getMainScope() {
        return this.mainScope;
    }

    public final void B1(int left, int top, int right, int bottom) {
        final a.VideoBoundsPx videoBoundsPx = new a.VideoBoundsPx(left, top, right, bottom);
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.d9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.C1(videoBoundsPx, this);
            }
        });
    }

    public final void C(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.expandController.j(reason);
    }

    /* renamed from: C0, reason: from getter */
    public final int getMotionTraceSeq() {
        return this.motionTraceSeq;
    }

    @Nullable
    /* renamed from: D0, reason: from getter */
    public final Runnable getPendingCollapseDataRunnable() {
        return this.pendingCollapseDataRunnable;
    }

    public final void D1(@Nullable a.VideoBoundsPx videoBoundsPx) {
        this.courseVideoDragBoundsPx = videoBoundsPx;
    }

    /* renamed from: E0, reason: from getter */
    public final boolean getPendingDesktopReapplyUntilPortrait() {
        return this.pendingDesktopReapplyUntilPortrait;
    }

    public final void E1(int i) {
        this.currentDisplayId = i;
    }

    @Nullable
    /* renamed from: F0, reason: from getter */
    public final Runnable getPendingMotionSettleRunnable() {
        return this.pendingMotionSettleRunnable;
    }

    public final void F1(int i) {
        this.expandAnchorDataTopPx = i;
    }

    /* renamed from: G0, reason: from getter */
    public final boolean getPendingReapplyFromDisplayChange() {
        return this.pendingReapplyFromDisplayChange;
    }

    public final void G1(int i) {
        this.expandEndLayoutY = i;
    }

    @Nullable
    /* renamed from: H0, reason: from getter */
    public final Integer getPendingTeleportIntendedScreenX() {
        return this.pendingTeleportIntendedScreenX;
    }

    public final void H1(float f) {
        this.expandEndTranslationY = f;
    }

    public final void I() {
        l.i(this.dragController, false, false, null, null, false, 31, null);
    }

    @Nullable
    /* renamed from: I0, reason: from getter */
    public final FloatWindowExpandPosAnchor getPosTraceExpandAnchor() {
        return this.posTraceExpandAnchor;
    }

    public final void I1(int i) {
        this.expandStartLayoutY = i;
    }

    public final void J() {
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.z8k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.K(this.i);
            }
        });
    }

    @Nullable
    /* renamed from: J0, reason: from getter */
    public final Integer getStableDesktopLayoutMinusScreenY() {
        return this.stableDesktopLayoutMinusScreenY;
    }

    public final void J1(float f) {
        this.expandStartTranslationY = f;
    }

    @NotNull
    /* renamed from: K0, reason: from getter */
    public final Context getWindowContext() {
        return this.windowContext;
    }

    public final void K1(int i) {
        this.expandStartWmScreenTopPx = i;
    }

    public final int L() {
        return this.windowController.s();
    }

    @NotNull
    public final MutableState<Integer> L0() {
        return this.windowHeightDpState;
    }

    public final void L1(boolean expanded) {
        this.expandController.r(expanded);
    }

    public final float M() {
        float fR1 = r1();
        int iIntValue = this.castStateValue.getValue().intValue();
        return uz7.a.a(iIntValue, fR1, (iIntValue == 1 || iIntValue == 2) ? z() : 1.0f);
    }

    @NotNull
    /* renamed from: M0, reason: from getter */
    public final WindowManager getWindowManager() {
        return this.windowManager;
    }

    public final void M1(long j) {
        this.lastDisplayChangedAtMs = j;
    }

    public final void N() {
        this.desiredVisible = false;
        this.generation++;
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.a9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.O(this.i);
            }
        });
    }

    public final void N1(@Nullable Pair<Integer, Integer> pair) {
        this.lastDisplaySizePx = pair;
    }

    public final void O1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastExpandReason = str;
    }

    public final void P(@NotNull WindowManager.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.windowController.t(lp);
    }

    public final void P1(@NotNull FloatWindowExpandStrategy floatWindowExpandStrategy) {
        Intrinsics.checkNotNullParameter(floatWindowExpandStrategy, "<set-?>");
        this.lastExpandStrategy = floatWindowExpandStrategy;
    }

    public final void Q() {
        this.desiredVisible = false;
        this.generation++;
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.y8k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.R(this.i);
            }
        });
    }

    public final void Q0() {
        this.castDisplayTracker.b(new Function5() { // from class: com.oplus.aiunit.vision.b9k
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return SportFloatWindowHelper.N0(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue(), ((Boolean) obj5).booleanValue());
            }
        });
    }

    public final void Q1(@Nullable ValueAnimator valueAnimator) {
        this.layoutOnlyAnimator = valueAnimator;
    }

    public final void R0(float dx, float dy) {
        this.dragController.l(dx, dy);
    }

    public final void R1(@Nullable WindowManager.LayoutParams layoutParams) {
        this.layoutParams = layoutParams;
    }

    public final void S() {
        this.windowController.u();
    }

    public final void S0() {
        this.windowController.w();
    }

    public final void S1(@Nullable FloatingWindowLifecycleOwner floatingWindowLifecycleOwner) {
        this.lifecycleOwner = floatingWindowLifecycleOwner;
    }

    public final void T(@NotNull a.VideoBoundsPx bounds, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.dragController.j(bounds, reason);
    }

    @NotNull
    public final MutableState<Boolean> T0() {
        return this.isCourseActivityForegroundState;
    }

    public final void T1(int i) {
        this.motionTraceSeq = i;
    }

    public final void U(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.dragController.k(reason);
    }

    public final boolean U0() {
        return this.windowController.O();
    }

    public final void U1(@Nullable Runnable runnable) {
        this.pendingCollapseDataRunnable = runnable;
    }

    @Nullable
    /* renamed from: V, reason: from getter */
    public final Integer getCachedLayoutToScreenDeltaPx() {
        return this.cachedLayoutToScreenDeltaPx;
    }

    @NotNull
    public final MutableState<Boolean> V0() {
        return this.isCourseProjectionState;
    }

    public final void V1(boolean z) {
        this.pendingDesktopReapplyUntilPortrait = z;
    }

    @NotNull
    public final MutableState<Integer> W() {
        return this.castStateValue;
    }

    @NotNull
    public final MutableState<Boolean> W0() {
        return this.isExpandedState;
    }

    public final void W1(@Nullable Runnable runnable) {
        this.pendingMotionSettleRunnable = runnable;
    }

    @Nullable
    /* renamed from: X, reason: from getter */
    public final ComposeView getComposeView() {
        return this.composeView;
    }

    public final boolean X0() {
        return this.expandController.l();
    }

    public final void X1(boolean z) {
        this.pendingReapplyAfterVideoBounds = z;
    }

    @NotNull
    public final MutableState<Float> Y() {
        return this.contentOpacityState;
    }

    /* renamed from: Y0, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    public final void Y1(boolean z) {
        this.pendingReapplyFromDisplayChange = z;
    }

    @NotNull
    /* renamed from: Z, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final boolean Z0() {
        return this.isShowing;
    }

    public final void Z1(@Nullable Integer num) {
        this.pendingTeleportIntendedScreenX = num;
    }

    @NotNull
    /* renamed from: a0, reason: from getter */
    public final h getCourseEntryRevealController() {
        return this.courseEntryRevealController;
    }

    public final float a1() {
        return a18.a.a();
    }

    public final void a2(@Nullable FloatWindowExpandPosAnchor floatWindowExpandPosAnchor) {
        this.posTraceExpandAnchor = floatWindowExpandPosAnchor;
    }

    @Nullable
    /* renamed from: b0, reason: from getter */
    public final PendingIntent getCourseReturnPendingIntent() {
        return this.courseReturnPendingIntent;
    }

    public final void b1(int displayId) {
        this.windowController.R(displayId);
    }

    public final void b2(boolean z) {
        this.isShowing = z;
    }

    @Nullable
    /* renamed from: c0, reason: from getter */
    public final a.VideoBoundsPx getCourseVideoDragBoundsPx() {
        return this.courseVideoDragBoundsPx;
    }

    public final int c1() {
        return this.expandController.m();
    }

    public final void c2(@Nullable Integer num) {
        this.stableDesktopLayoutMinusScreenY = num;
    }

    /* renamed from: d0, reason: from getter */
    public final int getCurrentDisplayId() {
        return this.currentDisplayId;
    }

    public final void d1() {
        this.dragController.n();
    }

    public final void d2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.windowContext = context;
    }

    @NotNull
    public final MutableState<Integer> e0() {
        return this.dataPanelHeightDpState;
    }

    public final void e1() {
        this.dragController.o();
    }

    public final void e2(int targetDp, @NotNull String reason, int traceId, @Nullable Integer layoutY) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.windowController.V(targetDp, reason, traceId, layoutY);
    }

    /* renamed from: f0, reason: from getter */
    public final boolean getDesiredVisible() {
        return this.desiredVisible;
    }

    public final void f1() {
        MutableState<Float> mutableState = this.contentOpacityState;
        mutableState.setValue(Float.valueOf(a18.a.b(mutableState.getValue().floatValue())));
        if (this.isExpandedState.getValue().booleanValue()) {
            t1("opacity_persist");
        }
    }

    @NotNull
    public final MutableState<WatchSportDisplayData> g0() {
        return this.displayDataState;
    }

    public final void g1() {
        this.dragController.p();
    }

    public final void g2(@NotNull WindowManager windowManager) {
        Intrinsics.checkNotNullParameter(windowManager, "<set-?>");
        this.windowManager = windowManager;
    }

    @NotNull
    /* renamed from: h0, reason: from getter */
    public final DisplayManager getDisplayManager() {
        return this.displayManager;
    }

    @Nullable
    public final ExpandMotionGeometry h1(int traceId) {
        return this.expandController.n(traceId);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void h2() {
        this.desiredVisible = true;
        final long j = this.generation + 1;
        this.generation = j;
        if (this.isShowing) {
            return;
        }
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.g9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.i2(j, this);
            }
        });
        pqc.d().a("pageid", "cast.SportFloatWindowHelper").a("moduleid", -1).b();
    }

    @NotNull
    public final MutableState<Integer> i0() {
        return this.displayRevision;
    }

    public final void i1(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.dragController.q(reason);
    }

    @Nullable
    public final Pair<Integer, Integer> j0() {
        return this.windowController.v();
    }

    public final void j1(boolean fromDisplayChange) {
        this.dragController.r(fromDisplayChange);
    }

    public final void j2() {
        this.windowController.W();
    }

    @NotNull
    public final MutableState<Boolean> k0() {
        return this.enableDataPanelTopAnimationState;
    }

    @NotNull
    public final Pair<Integer, Integer> k2() {
        return this.castDisplayTracker.c(122);
    }

    /* renamed from: l0, reason: from getter */
    public final int getExpandAnchorDataTopPx() {
        return this.expandAnchorDataTopPx;
    }

    public final void l1(@NotNull String reason, boolean applyLayout) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.windowController.T(reason, applyLayout);
    }

    public final void l2(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.expandController.u(reason);
    }

    /* renamed from: m0, reason: from getter */
    public final int getExpandEndLayoutY() {
        return this.expandEndLayoutY;
    }

    public final void m2(boolean restoreDataPanelTopAnimation, @NotNull String reason, int traceId, boolean clearScreenCompensation) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.expandController.v(restoreDataPanelTopAnimation, reason, traceId, clearScreenCompensation);
    }

    /* renamed from: n0, reason: from getter */
    public final float getExpandEndTranslationY() {
        return this.expandEndTranslationY;
    }

    @NotNull
    public final FloatWindowDragClampRanges n1(int screenW, int screenH, float density, float scale, int offsetY, int windowHeightPx, boolean ignoreVideoClamp, boolean forceVideoClamp, @Nullable a.VideoBoundsPx videoBoundsOverride, @Nullable Integer layoutMinusOverride) {
        return this.dragController.s(screenW, screenH, density, scale, offsetY, windowHeightPx, ignoreVideoClamp, forceVideoClamp, videoBoundsOverride, layoutMinusOverride);
    }

    @NotNull
    /* renamed from: o0, reason: from getter */
    public final b08 getExpandIdleController() {
        return this.expandIdleController;
    }

    @NotNull
    public final FloatWindowDragClampRanges o1(@NotNull DragClampContext context, boolean ignoreVideoClamp, boolean forceVideoClamp, @Nullable a.VideoBoundsPx videoBoundsOverride, @Nullable Integer layoutMinusOverride) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.dragController.t(context, ignoreVideoClamp, forceVideoClamp, videoBoundsOverride, layoutMinusOverride);
    }

    public final void o2(int displayId) {
        this.windowController.Z(displayId);
    }

    /* renamed from: p0, reason: from getter */
    public final int getExpandStartLayoutY() {
        return this.expandStartLayoutY;
    }

    public final void p2(float raw) {
        this.contentOpacityState.setValue(Float.valueOf(x08.a.a(raw)));
        if (this.isExpandedState.getValue().booleanValue()) {
            t1("opacity_drag");
        }
    }

    /* renamed from: q0, reason: from getter */
    public final float getExpandStartTranslationY() {
        return this.expandStartTranslationY;
    }

    public final void q2(@NotNull final WatchSportDisplayData data, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.isShowing) {
            this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.c9k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportFloatWindowHelper.r2(this.i, data, reason);
                }
            });
            return;
        }
        f2b.c("SportFloatWindowHelper", "updateData skipped: not showing, reason=" + reason);
    }

    /* renamed from: r0, reason: from getter */
    public final int getExpandStartWmScreenTopPx() {
        return this.expandStartWmScreenTopPx;
    }

    public final float r1() {
        Configuration configuration = this.windowContext.getResources().getConfiguration();
        int iFloatValue = configuration.screenWidthDp;
        int iFloatValue2 = configuration.screenHeightDp;
        if (iFloatValue <= 0 || iFloatValue2 <= 0) {
            Pair<Integer, Integer> pairJ0 = j0();
            if (pairJ0 == null) {
                return 1.0f;
            }
            float f = this.windowContext.getResources().getDisplayMetrics().density;
            if (f <= 0.0f) {
                return 1.0f;
            }
            iFloatValue = (int) (pairJ0.getFirst().floatValue() / f);
            iFloatValue2 = (int) (pairJ0.getSecond().floatValue() / f);
        }
        return j08.a.a(iFloatValue, iFloatValue2);
    }

    public final void s(int traceId) {
        this.expandController.e(traceId);
    }

    @NotNull
    public final MutableState<Integer> s0() {
        return this.expandedDataPanelTopDpState;
    }

    public final void s1(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.windowController.U(reason);
    }

    public final void t(@NotNull WindowManager.LayoutParams lp, float dy, int screenH, float density, float scale, float beforeTransY) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.dragController.b(lp, dy, screenH, density, scale, beforeTransY);
    }

    @NotNull
    public final MutableState<Float> t0() {
        return this.forcedDataPanelTopDpState;
    }

    public final void t1(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.expandController.p(reason);
    }

    public final void u(boolean foreground) {
        this.dragController.c(foreground);
    }

    /* renamed from: u0, reason: from getter */
    public final long getLastDisplayChangedAtMs() {
        return this.lastDisplayChangedAtMs;
    }

    public final void u1(@Nullable Integer num) {
        this.cachedLayoutToScreenDeltaPx = num;
    }

    public final void v(@NotNull WindowManager.LayoutParams lp, int traceId, @NotNull String reason, boolean forceReattach) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.windowController.r(lp, traceId, reason, forceReattach);
    }

    @Nullable
    public final Pair<Integer, Integer> v0() {
        return this.lastDisplaySizePx;
    }

    public final void v1(@Nullable ComposeView composeView) {
        this.composeView = composeView;
    }

    @NotNull
    public final Pair<Integer, Integer> w(float ratioX, float ratioY, @NotNull FloatWindowDragClampRanges targetRanges, @NotNull String reason, boolean windowYIsScreenCoordinate, @Nullable Integer layoutMinusScreenYOverride) {
        Intrinsics.checkNotNullParameter(targetRanges, "targetRanges");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return this.dragController.d(ratioX, ratioY, targetRanges, reason, windowYIsScreenCoordinate, layoutMinusScreenYOverride);
    }

    @NotNull
    /* renamed from: w0, reason: from getter */
    public final String getLastExpandReason() {
        return this.lastExpandReason;
    }

    public final void w1(final boolean foreground) {
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.i9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.x1(this.i, foreground);
            }
        });
    }

    @NotNull
    /* renamed from: x0, reason: from getter */
    public final FloatWindowExpandStrategy getLastExpandStrategy() {
        return this.lastExpandStrategy;
    }

    public final void y() {
        this.dragController.e();
    }

    @Nullable
    /* renamed from: y0, reason: from getter */
    public final ValueAnimator getLayoutOnlyAnimator() {
        return this.layoutOnlyAnimator;
    }

    public final void y1(final boolean active) {
        this.mainScope.c(new Function0() { // from class: com.oplus.aiunit.vision.h9k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportFloatWindowHelper.z1(this.i, active);
            }
        });
    }

    public final float z() {
        return this.castDisplayTracker.a(122);
    }

    @Nullable
    /* renamed from: z0, reason: from getter */
    public final WindowManager.LayoutParams getLayoutParams() {
        return this.layoutParams;
    }
}
