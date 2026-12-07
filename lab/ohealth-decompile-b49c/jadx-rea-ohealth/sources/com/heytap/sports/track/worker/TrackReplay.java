package com.heytap.sports.track.worker;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Dot;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sports.track.data.TraceStyle;
import com.heytap.sports.track.worker.TrackReplay;
import com.oplus.aiunit.vision.TrackConfig;
import com.oplus.aiunit.vision.ci6;
import com.oplus.aiunit.vision.crn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fi8;
import com.oplus.aiunit.vision.gm1;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.n9b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.us2;
import com.oplus.aiunit.vision.vs2;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wqe;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\r\b\u0007\u0018\u0000 Ë\u00012\u00020\u0001:\u0001jB\u0094\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012M\u0010\u0016\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u001c2\u0006\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J1\u0010&\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\"2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u001c2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00152\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u0010\u001bJ\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u0002002\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0003H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0015H\u0002¢\u0006\u0004\b7\u0010\u001bJ\u0010\u00108\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010\u001bJ\u000f\u0010;\u001a\u00020\u0015H\u0002¢\u0006\u0004\b;\u0010\u001bJ\u0010\u0010<\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b<\u00109J\u0010\u0010=\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b=\u00109J7\u0010@\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bB\u00109J\u001c\u0010E\u001a\u00020\u0015*\u00020\u000b2\u0006\u0010D\u001a\u00020CH\u0082@¢\u0006\u0004\bE\u0010FJ$\u0010J\u001a\u00020\u0015*\u00020\u000b2\u0006\u0010G\u001a\u00020C2\u0006\u0010I\u001a\u00020HH\u0082@¢\u0006\u0004\bJ\u0010KJ3\u0010P\u001a\u00020O*\u00020L2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010M\u001a\u00020\t2\b\b\u0002\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010QJ;\u0010S\u001a\u00020R*\u00020L2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010M\u001a\u00020\t2\b\b\u0002\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010TJ7\u0010X\u001a\u00020W*\b\u0012\u0004\u0012\u00020\u00030\u00022\u001c\b\u0002\u0010V\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015\u0018\u00010UH\u0002¢\u0006\u0004\bX\u0010YJd\u0010\\\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u000b2M\u0010[\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\r¢\u0006\u0004\b\\\u0010]J\u0015\u0010`\u001a\u00020\u00152\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aJ\u001c\u0010b\u001a\u00020\u00152\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH\u0086@¢\u0006\u0004\bb\u0010cJ\u0018\u0010e\u001a\u00020\u00152\u0006\u0010d\u001a\u00020\u0005H\u0086@¢\u0006\u0004\be\u0010fJ\u001d\u0010h\u001a\u00020\u00152\u0006\u0010g\u001a\u00020L2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bh\u0010iR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\bl\u0010k\u001a\u0004\bm\u0010nR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bs\u0010&\u001a\u0004\bt\u0010uR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wRi\u0010\u0016\u001aI\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020H8\u0002X\u0082D¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0082\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010&R(\u0010\u0088\u0001\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u007f\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R)\u0010\u008f\u0001\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008d\u0001R\u0016\u0010\u0097\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010&R\u0018\u0010\u0099\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010&R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0016\u0010¢\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0007\n\u0005\b¡\u0001\u0010&R\u0015\u0010£\u0001\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u0010&R\u0017\u0010¤\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010&R\u0018\u0010¦\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¥\u0001\u0010&R\u0017\u0010§\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010&R\u0019\u0010©\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u008d\u0001R\u001b\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010kR\u0017\u0010«\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010&R\u0019\u0010®\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0017\u00103\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010\u00ad\u0001R\u0018\u0010°\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010¯\u0001R\u0019\u0010²\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u008d\u0001R\u001c\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020R0\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b³\u0001\u0010kR$\u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\\\u0010µ\u0001R\u001e\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010kR\u001f\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020L0¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010º\u0001R\u001b\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020^0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010kR\u001c\u0010¾\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b½\u0001\u0010kR\u001c\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¯\u0001\u0010kR#\u0010Á\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0À\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010µ\u0001R\u001d\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u0002000\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010kR)\u0010Ç\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010\u008d\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R\u0017\u0010Ê\u0001\u001a\u00020H8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u0017\u0010Ì\u0001\u001a\u00020H8BX\u0082\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010É\u0001¨\u0006Í\u0001"}, d2 = {"Lcom/heytap/sports/track/worker/TrackReplay;", "", "", "Lcom/google/android/gms/maps/model/LatLng;", "tracks", "", "startFlags", "Lcom/oplus/aiunit/vision/hpn;", DBTableConstants.BreathRateTable.CONFIG, "", "totalDistance", "Lcom/google/android/gms/maps/a;", "map", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "progress", "", "index", "Landroid/animation/Animator;", "animator", "", "listener", "startComputation", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/hpn;FLcom/google/android/gms/maps/a;Lkotlin/jvm/functions/Function3;Z)V", "G", "()V", "", "originIndexAngel", "trackSize", "dividedNum", "e0", "(Ljava/util/Map;II)Ljava/util/List;", "", "lastBearing", "offsetBearing", "pointNum", UserInfo.SEX_FEMALE, "(Ljava/util/List;FFI)V", "latlngs", "w", "(Ljava/util/List;)Ljava/util/Map;", "Ljava/util/concurrent/atomic/AtomicInteger;", "initState", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "P", "Lcom/google/android/gms/maps/model/PolylineOptions;", "S", "()Lcom/google/android/gms/maps/model/PolylineOptions;", "lastLatLng", "latLng", "R", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)Lcom/google/android/gms/maps/model/PolylineOptions;", "Q", "k0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "z", ExifInterface.GPS_DIRECTION_TRUE, "U", "bearing", "Landroid/animation/ValueAnimator;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(ILcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;FLandroid/animation/ValueAnimator;)V", ExifInterface.LONGITUDE_WEST, "Lcom/oplus/aiunit/vision/us2;", "cameraUpdate", "r", "(Lcom/google/android/gms/maps/a;Lcom/oplus/aiunit/vision/us2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "time", "j0", "(Lcom/google/android/gms/maps/a;Lcom/oplus/aiunit/vision/us2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "anchorX", "anchorY", "Lcom/google/android/gms/maps/model/MarkerOptions;", "g0", "(Landroid/graphics/Bitmap;Lcom/google/android/gms/maps/model/LatLng;FF)Lcom/google/android/gms/maps/model/MarkerOptions;", "Lcom/oplus/aiunit/vision/n9b;", CmcdData.STREAMING_FORMAT_SS, "(Landroid/graphics/Bitmap;Lcom/google/android/gms/maps/a;Lcom/google/android/gms/maps/model/LatLng;FF)Lcom/oplus/aiunit/vision/n9b;", "Lkotlin/Function2;", "block", "Lcom/google/android/gms/maps/model/LatLngBounds;", "u", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Lcom/google/android/gms/maps/model/LatLngBounds;", "newMap", "newListener", "D", "(Lcom/google/android/gms/maps/a;Lkotlin/jvm/functions/Function3;)Lcom/heytap/sports/track/worker/TrackReplay;", "Lcom/oplus/aiunit/vision/qr;", Constants.EXTRA_INTENT_ACTION, "X", "(Lcom/oplus/aiunit/vision/qr;)V", "b0", "(Lcom/oplus/aiunit/vision/us2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fix", "i0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bitmap", "a0", "(Landroid/graphics/Bitmap;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "getStartFlags", "()Ljava/util/List;", "c", "Lcom/oplus/aiunit/vision/hpn;", "K", "()Lcom/oplus/aiunit/vision/hpn;", "d", "getTotalDistance", "()F", "e", "Lcom/google/android/gms/maps/a;", "f", "Lkotlin/jvm/functions/Function3;", "getListener", "()Lkotlin/jvm/functions/Function3;", "setListener", "(Lkotlin/jvm/functions/Function3;)V", "g", "J", "appearDuration", CmcdData.STREAMING_FORMAT_HLS, "adjust", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/android/gms/maps/model/LatLngBounds;", "()Lcom/google/android/gms/maps/model/LatLngBounds;", "Y", "(Lcom/google/android/gms/maps/model/LatLngBounds;)V", "bounds", "j", "Lcom/oplus/aiunit/vision/us2;", "N", "()Lcom/oplus/aiunit/vision/us2;", "Z", "(Lcom/oplus/aiunit/vision/us2;)V", "simpleCameraUpdate", "Landroid/view/animation/AccelerateInterpolator;", "k", "Landroid/view/animation/AccelerateInterpolator;", "interpolator", CmcdData.STREAM_TYPE_LIVE, "fixTime", CmcdData.OBJECT_TYPE_MANIFEST, "width", "n", "dispx", "o", "Lcom/oplus/aiunit/vision/n9b;", TtmlNode.TAG_HEAD, "Lcom/oplus/aiunit/vision/wqe;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/wqe;", "trackOverlay", "q", "tilt", "zoom_max", "zoom", "t", "zoom_sample", "recentBeaing", "v", "isAngleReady", "dashLineIndexs", "currentBeaing", "y", "Lcom/google/android/gms/maps/model/LatLng;", "currentCenterLatlng", "I", "drawingDisKm", "B", "toCenterIng", "C", "runningMarks", "Ljava/util/Map;", "bearingOriginList", ExifInterface.LONGITUDE_EAST, "bearingList", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "milesBitmap", "actionCacheBeforeInit", "H", "pauseIndex", "pauseIndexRunning", "", "distanceWithIndex", "simplePolylineOptions", "L", "()Z", "setInited", "(Z)V", "inited", UserInfo.SEX_OTHER, "()J", "zoomTime", "M", "replayingTime", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackReplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,794:1\n766#1,6:806\n772#1,4:821\n786#1,5:839\n216#2,2:795\n216#2,2:797\n1869#3,2:799\n1869#3,2:801\n1869#3,2:804\n1869#3,2:846\n1869#3,2:906\n1869#3,2:908\n470#4:803\n351#5,9:812\n360#5,2:844\n351#5,11:848\n351#5,11:859\n351#5,9:870\n360#5,2:893\n351#5,11:895\n91#6,14:825\n91#6,14:879\n*S KotlinDebug\n*F\n+ 1 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay\n*L\n614#1:806,6\n614#1:821,4\n614#1:839,5\n236#1:795,2\n252#1:797,2\n399#1:799,2\n413#1:801,2\n499#1:804,2\n694#1:846,2\n184#1:906,2\n488#1:908,2\n477#1:803\n614#1:812,9\n614#1:844,2\n706#1:848,11\n718#1:859,11\n771#1:870,9\n771#1:893,2\n771#1:895,11\n614#1:825,14\n775#1:879,14\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackReplay {

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int N = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int drawingDisKm;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean toCenterIng;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final List<n9b> runningMarks;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public Map<Integer, Float> bearingOriginList;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public List<Float> bearingList;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public SparseArray<Bitmap> milesBitmap;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final List<qr> actionCacheBeforeInit;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pauseIndex;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pauseIndexRunning;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Float> distanceWithIndex;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public List<PolylineOptions> simplePolylineOptions;

    /* renamed from: L, reason: from kotlin metadata */
    public volatile boolean inited;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<LatLng> tracks;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Boolean> startFlags;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TrackConfig config;

    /* renamed from: d, reason: from kotlin metadata */
    public final float totalDistance;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public com.google.android.gms.maps.a map;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function3<? super Float, ? super Integer, ? super Animator, Unit> listener;

    /* renamed from: g, reason: from kotlin metadata */
    public final long appearDuration;

    /* renamed from: h, reason: from kotlin metadata */
    public float adjust;

    /* renamed from: i, reason: from kotlin metadata */
    public LatLngBounds bounds;

    /* renamed from: j, reason: from kotlin metadata */
    public us2 simpleCameraUpdate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AccelerateInterpolator interpolator;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean fixTime;

    /* renamed from: m, reason: from kotlin metadata */
    public final float width;

    /* renamed from: n, reason: from kotlin metadata */
    public float dispx;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public n9b head;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public wqe trackOverlay;

    /* renamed from: q, reason: from kotlin metadata */
    public final float tilt;

    /* renamed from: r, reason: from kotlin metadata */
    public final float zoom_max;

    /* renamed from: s, reason: from kotlin metadata */
    public float zoom;

    /* renamed from: t, reason: from kotlin metadata */
    public float zoom_sample;

    /* renamed from: u, reason: from kotlin metadata */
    public float recentBeaing;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean isAngleReady;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> dashLineIndexs;

    /* renamed from: x, reason: from kotlin metadata */
    public volatile float currentBeaing;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public volatile LatLng currentCenterLatlng;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public volatile LatLng lastLatLng;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0090\u0001\u0010\u001a\u001a\u00020\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2M\u0010\u0018\u001aI\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u000f¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/track/worker/TrackReplay$a;", "", "<init>", "()V", "", "Lcom/google/android/gms/maps/model/LatLng;", "tracks", "", "startFlags", "Lcom/oplus/aiunit/vision/hpn;", DBTableConstants.BreathRateTable.CONFIG, "", "totalDistance", "Lcom/google/android/gms/maps/a;", "map", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "progress", "", "index", "Landroid/animation/Animator;", "animator", "", "listener", "Lcom/heytap/sports/track/worker/TrackReplay;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/hpn;FLcom/google/android/gms/maps/a;Lkotlin/jvm/functions/Function3;)Lcom/heytap/sports/track/worker/TrackReplay;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.track.worker.TrackReplay$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TrackReplay a(@NotNull List<LatLng> tracks, @NotNull List<Boolean> startFlags, @NotNull TrackConfig config, float totalDistance, @NotNull com.google.android.gms.maps.a map, @NotNull Function3<? super Float, ? super Integer, ? super Animator, Unit> listener) {
            Intrinsics.checkNotNullParameter(tracks, "tracks");
            Intrinsics.checkNotNullParameter(startFlags, "startFlags");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new TrackReplay(tracks, startFlags, config, totalDistance, map, listener, true, null);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/track/worker/TrackReplay$b", "Lcom/google/android/gms/maps/a$a;", "", "onCancel", "()V", Constants.JsbConstants.METHOD_FINISH, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements a.InterfaceC0203a {
        public final /* synthetic */ CancellableContinuation<Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.google.android.gms.maps.a.InterfaceC0203a
        public void onCancel() {
            CancellableContinuation<Unit> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }

        @Override // com.google.android.gms.maps.a.InterfaceC0203a
        public void onFinish() {
            CancellableContinuation<Unit> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTrackReplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay$await$6$1\n+ 2 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay\n*L\n1#1,794:1\n615#2,6:795\n*E\n"})
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            LatLng latLng = (LatLng) TrackReplay.this.tracks.get(iIntValue);
            float fFloatValue = ((Number) TrackReplay.this.bearingList.get(iIntValue)).floatValue();
            TrackReplay trackReplay = TrackReplay.this;
            trackReplay.V(iIntValue, trackReplay.lastLatLng, latLng, fFloatValue, animator);
            TrackReplay.this.lastLatLng = latLng;
            TrackReplay.this.recentBeaing = fFloatValue;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "core-ktx_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay\n+ 4 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay$await$2\n+ 5 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay$await$4\n+ 6 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay$await$3\n*L\n1#1,123:1\n95#2:124\n776#3,2:125\n778#3,5:128\n783#3,3:134\n767#4:127\n769#5:133\n768#6:137\n*E\n"})
    public static final class d implements Animator.AnimatorListener {
        public final /* synthetic */ CancellableContinuation i;
        public final /* synthetic */ CancellableContinuation j;

        public d(CancellableContinuation cancellableContinuation, CancellableContinuation cancellableContinuation2) {
            this.i = cancellableContinuation;
            this.j = cancellableContinuation2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animator) {
            if (this.j.isActive()) {
                CancellableContinuation cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animator) {
            if (this.i.isActive()) {
                CancellableContinuation cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animator) {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/track/worker/TrackReplay$e", "Lcom/google/android/gms/maps/a$a;", "", Constants.JsbConstants.METHOD_FINISH, "()V", "onCancel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements a.InterfaceC0203a {
        public final /* synthetic */ CancellableContinuation<Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.a = cancellableContinuation;
        }

        @Override // com.google.android.gms.maps.a.InterfaceC0203a
        public void onCancel() {
            CancellableContinuation<Unit> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }

        @Override // com.google.android.gms.maps.a.InterfaceC0203a
        public void onFinish() {
            CancellableContinuation<Unit> cancellableContinuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }
    }

    public /* synthetic */ TrackReplay(List list, List list2, TrackConfig trackConfig, float f, com.google.android.gms.maps.a aVar, Function3 function3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, trackConfig, f, aVar, function3, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit B(Ref.ObjectRef objectRef, TrackReplay trackReplay, Ref.FloatRef floatRef, int i, LatLng it) {
        float fAbs;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(objectRef.element, it) || trackReplay.startFlags.get(i).booleanValue()) {
            fAbs = 0.0f;
        } else {
            fAbs = Math.abs(fi8.a((LatLng) objectRef.element, it));
            floatRef.element += fAbs;
        }
        trackReplay.distanceWithIndex.put(Integer.valueOf(i), Float.valueOf(floatRef.element));
        if (trackReplay.startFlags.get(i).booleanValue()) {
            trackReplay.pauseIndex.add(Integer.valueOf(i));
            List<PolylineOptions> list = trackReplay.simplePolylineOptions;
            PolylineOptions polylineOptionsAdd = trackReplay.S().add(it);
            Intrinsics.checkNotNullExpressionValue(polylineOptionsAdd, "add(...)");
            list.add(polylineOptionsAdd);
        } else {
            if (fAbs >= 50.0d) {
                trackReplay.dashLineIndexs.add(Integer.valueOf(i));
                PolylineOptions polylineOptions = (PolylineOptions) CollectionsKt.last((List) trackReplay.simplePolylineOptions);
                List<PatternItem> pattern = polylineOptions.getPattern();
                if ((pattern != null ? pattern.size() : 0) > 0) {
                    Intrinsics.checkNotNull(polylineOptions.add(it));
                } else {
                    trackReplay.simplePolylineOptions.add(trackReplay.R((LatLng) objectRef.element, it));
                }
            } else {
                PolylineOptions polylineOptions2 = (PolylineOptions) CollectionsKt.last((List) trackReplay.simplePolylineOptions);
                List<PatternItem> pattern2 = polylineOptions2.getPattern();
                if ((pattern2 != null ? pattern2.size() : 0) == 0) {
                    Intrinsics.checkNotNull(polylineOptions2.add(it));
                } else {
                    List<PolylineOptions> list2 = trackReplay.simplePolylineOptions;
                    PolylineOptions polylineOptionsAdd2 = trackReplay.S().add((LatLng) objectRef.element).add(it);
                    Intrinsics.checkNotNullExpressionValue(polylineOptionsAdd2, "add(...)");
                    list2.add(polylineOptionsAdd2);
                }
            }
        }
        objectRef.element = it;
        return Unit.INSTANCE;
    }

    public static final void C(TrackReplay trackReplay) {
        trackReplay.map.l(trackReplay.N());
    }

    public static final void E(com.google.android.gms.maps.a aVar, TrackReplay trackReplay) {
        aVar.l(trackReplay.N());
    }

    public static final Unit H(TrackReplay trackReplay, AtomicInteger atomicInteger) throws Throwable {
        trackReplay.A(atomicInteger);
        return Unit.INSTANCE;
    }

    public static final Unit I(TrackReplay trackReplay, AtomicInteger atomicInteger) throws Throwable {
        Map<Integer, Float> mapW = trackReplay.w(trackReplay.tracks);
        trackReplay.bearingOriginList = mapW;
        trackReplay.bearingList = f0(trackReplay, mapW, trackReplay.tracks.size(), 0, 4, null);
        trackReplay.P();
        if (atomicInteger.decrementAndGet() == 0) {
            f2b.o("track_diy", "TrackReplay init success");
            trackReplay.inited = true;
            Iterator<T> it = trackReplay.actionCacheBeforeInit.iterator();
            while (it.hasNext()) {
                ((qr) it.next()).run();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object c0(TrackReplay trackReplay, us2 us2Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            us2Var = trackReplay.N();
        }
        return trackReplay.b0(us2Var, continuation);
    }

    public static final void d0(TrackReplay trackReplay) {
        for (PolylineOptions polylineOptions : trackReplay.simplePolylineOptions) {
            com.google.android.gms.maps.a aVar = trackReplay.map;
            polylineOptions.color(trackReplay.config.getTraceStyle().e());
            aVar.b(polylineOptions);
        }
    }

    public static /* synthetic */ List f0(TrackReplay trackReplay, Map map, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return trackReplay.e0(map, i, i2);
    }

    public static /* synthetic */ MarkerOptions h0(TrackReplay trackReplay, Bitmap bitmap, LatLng latLng, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            latLng = null;
        }
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        if ((i & 4) != 0) {
            f2 = 0.5f;
        }
        return trackReplay.g0(bitmap, latLng, f, f2);
    }

    public static /* synthetic */ n9b t(TrackReplay trackReplay, Bitmap bitmap, com.google.android.gms.maps.a aVar, LatLng latLng, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            latLng = null;
        }
        return trackReplay.s(bitmap, aVar, latLng, (i & 4) != 0 ? 0.5f : f, (i & 8) != 0 ? 0.5f : f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LatLngBounds v(TrackReplay trackReplay, List list, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        return trackReplay.u(list, function2);
    }

    public static final Unit y(TrackReplay trackReplay) {
        int size = (int) (trackReplay.tracks.size() / (trackReplay.M() / 1000.0d));
        f2b.o("track_diy", "each sec move track size : " + size);
        trackReplay.bearingList = trackReplay.e0(trackReplay.bearingOriginList, trackReplay.tracks.size(), size * 6);
        f2b.o("track_diy", "smoothAngle succeed " + size);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
    public final void A(AtomicInteger initState) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.first((List) this.tracks);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        this.simplePolylineOptions.add(S());
        Y(u(this.tracks, new Function2() { // from class: com.oplus.aiunit.vision.arn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TrackReplay.B(objectRef, this, floatRef, ((Integer) obj).intValue(), (LatLng) obj2);
            }
        }));
        us2 us2VarC = vs2.c(J(), (int) ((r2 * 30) / 36.0f), (int) (oth.d(jf8.a()) / 2.0f), (int) ((oth.e(jf8.a()) * 3.0f) / 36));
        Intrinsics.checkNotNullExpressionValue(us2VarC, "newLatLngBounds(...)");
        Z(us2VarC);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.brn
            @Override // java.lang.Runnable
            public final void run() {
                TrackReplay.C(this.i);
            }
        });
        for (PolylineOptions polylineOptions : this.simplePolylineOptions) {
            List<PatternItem> pattern = polylineOptions.getPattern();
            if ((pattern != null ? pattern.size() : 0) > 0) {
                f2b.o("track_diy", "TrackReplay track dottedLine track size:" + polylineOptions.getPoints().size());
            } else {
                f2b.o("track_diy", "TrackReplay track normalLine track size:" + polylineOptions.getPoints().size());
            }
        }
        this.adjust = this.totalDistance / ((Number) CollectionsKt.last(this.distanceWithIndex.values())).floatValue();
        f2b.o("track_diy", "simpleCameraUpdate finished inited true " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (initState.decrementAndGet() == 0) {
            f2b.o("track_diy", "TrackReplay init success " + this.actionCacheBeforeInit.size());
            this.inited = true;
            Iterator<T> it = this.actionCacheBeforeInit.iterator();
            while (it.hasNext()) {
                ((qr) it.next()).run();
            }
        }
    }

    @NotNull
    public final TrackReplay D(@NotNull final com.google.android.gms.maps.a newMap, @NotNull Function3<? super Float, ? super Integer, ? super Animator, Unit> newListener) {
        Intrinsics.checkNotNullParameter(newMap, "newMap");
        Intrinsics.checkNotNullParameter(newListener, "newListener");
        TrackReplay trackReplay = new TrackReplay(this.tracks, this.startFlags, this.config, this.totalDistance, newMap, newListener, false);
        trackReplay.adjust = this.adjust;
        trackReplay.Y(J());
        trackReplay.Z(N());
        trackReplay.bearingOriginList = this.bearingOriginList;
        trackReplay.bearingList = this.bearingList;
        trackReplay.dashLineIndexs.addAll(this.dashLineIndexs);
        trackReplay.pauseIndex.addAll(this.pauseIndex);
        trackReplay.distanceWithIndex.putAll(this.distanceWithIndex);
        trackReplay.simplePolylineOptions = new ArrayList(this.simplePolylineOptions);
        trackReplay.milesBitmap = this.milesBitmap;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zqn
            @Override // java.lang.Runnable
            public final void run() {
                TrackReplay.E(newMap, this);
            }
        });
        trackReplay.inited = true;
        f2b.o("track_diy", "TrackReplay copyWith: reused precomputed data, skip heavy init");
        return trackReplay;
    }

    public final void F(List<Float> list, float f, float f2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            float interpolation = (this.interpolator.getInterpolation((i2 * 1.0f) / i) * f2) + f;
            if (interpolation < 0.0f) {
                list.add(Float.valueOf(LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE + interpolation));
            } else if (interpolation > 360.0f) {
                list.add(Float.valueOf(interpolation % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE));
            } else {
                list.add(Float.valueOf(interpolation));
            }
        }
    }

    public final void G() {
        final AtomicInteger atomicInteger = new AtomicInteger(2);
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: com.oplus.aiunit.vision.xqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackReplay.H(this.i, atomicInteger);
            }
        }, 31, null);
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: com.oplus.aiunit.vision.yqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackReplay.I(this.i, atomicInteger);
            }
        }, 31, null);
    }

    @NotNull
    public final LatLngBounds J() {
        LatLngBounds latLngBounds = this.bounds;
        if (latLngBounds != null) {
            return latLngBounds;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bounds");
        return null;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final TrackConfig getConfig() {
        return this.config;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getInited() {
        return this.inited;
    }

    public final long M() {
        if (this.fixTime) {
            return ((15000 - (O() * 4)) - 200) - 1000;
        }
        int i = (int) (this.totalDistance / 1000);
        if (i < 2) {
            return 9000L;
        }
        if (i < 3) {
            return 12000L;
        }
        if (i < 5) {
            return 14000L;
        }
        return RangesKt.coerceAtLeast((long) (this.dispx / w0h.c(0.16f)), 14000L);
    }

    @NotNull
    public final us2 N() {
        us2 us2Var = this.simpleCameraUpdate;
        if (us2Var != null) {
            return us2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("simpleCameraUpdate");
        return null;
    }

    public final long O() {
        return this.fixTime ? 200L : 400L;
    }

    public final void P() {
        int iB = w0h.b(20.0f);
        int iB2 = w0h.b(25.0f);
        int iB3 = w0h.b(1.0f);
        Rect rect = new Rect();
        Paint paint = new Paint(1);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setTextSize(w0h.c(12.0f));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.getTextBounds("1", 0, 1, rect);
        float f = this.totalDistance / 1000;
        int i = f <= 20.0f ? 1 : f <= 100.0f ? 5 : 10;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(i, ((int) f) + 1), i);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            int i2 = first < 100 ? iB : iB2;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f2 = i2 / 2.0f;
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawCircle(f2, f2, f2, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-1);
            paint.setStrokeWidth(iB3);
            canvas.drawCircle(f2, f2, f2 - (iB3 / 2), paint);
            paint.setStyle(style);
            canvas.drawText(String.valueOf(first), bitmapCreateBitmap.getWidth() / 2.0f, (bitmapCreateBitmap.getHeight() / 2.0f) + (rect.height() / 2), paint);
            this.milesBitmap.put(first, bitmapCreateBitmap);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    public final void Q() {
        this.pauseIndexRunning.clear();
        this.pauseIndexRunning.addAll(this.pauseIndex);
        this.runningMarks.clear();
        this.drawingDisKm = 0;
        this.trackOverlay = null;
        this.toCenterIng = false;
        this.lastLatLng = this.tracks.get(0);
        this.currentBeaing = this.bearingList.get(0).floatValue();
    }

    public final PolylineOptions R(LatLng lastLatLng, LatLng latLng) {
        PolylineOptions polylineOptionsAdd = new PolylineOptions().color(Color.parseColor("#CCCCCC")).pattern(Arrays.asList(new Dot(), new Gap(10.0f), new Dash(30.0f), new Gap(10.0f))).startCap(new RoundCap()).endCap(new RoundCap()).width(this.width).add(lastLatLng).add(latLng);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsAdd, "add(...)");
        return polylineOptionsAdd;
    }

    public final PolylineOptions S() {
        PolylineOptions polylineOptionsWidth = new PolylineOptions().color(this.config.getTraceStyle().e()).startCap(new RoundCap()).endCap(new RoundCap()).width(this.width);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsWidth, "width(...)");
        return polylineOptionsWidth;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r2, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(Continuation<? super Unit> continuation) {
        TrackReplay$replayReady$1 trackReplay$replayReady$1;
        TrackReplay trackReplay;
        Object obj;
        if (continuation instanceof TrackReplay$replayReady$1) {
            trackReplay$replayReady$1 = (TrackReplay$replayReady$1) continuation;
            int i = trackReplay$replayReady$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$replayReady$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$replayReady$1 = new TrackReplay$replayReady$1(this, continuation);
            }
        }
        Object obj2 = trackReplay$replayReady$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = trackReplay$replayReady$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            TraceStyle traceStyle = this.config.getTraceStyle();
            trackReplay$replayReady$1.L$0 = this;
            trackReplay$replayReady$1.label = 1;
            Object objN = traceStyle.n(trackReplay$replayReady$1);
            if (objN != coroutine_suspended) {
                trackReplay = this;
                obj = objN;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            n9b n9bVarA = this.map.a(h0(this, this.config.getRunningBitmap(), this.lastLatLng, 0.0f, 0.0f, 6, null).zIndex(2.0f));
            this.head = n9bVarA;
            List<n9b> list = this.runningMarks;
            Intrinsics.checkNotNull(n9bVarA);
            list.add(n9bVarA);
            this.trackOverlay = this.map.b(S().add(this.lastLatLng));
            return Unit.INSTANCE;
        }
        TrackReplay trackReplay2 = (TrackReplay) trackReplay$replayReady$1.L$0;
        ResultKt.throwOnFailure(obj2);
        trackReplay = trackReplay2;
        obj = obj2;
        trackReplay.s((Bitmap) obj, this.map, this.lastLatLng, this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
        long j = this.appearDuration / 2;
        trackReplay$replayReady$1.L$0 = null;
        trackReplay$replayReady$1.label = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0137, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r13, r0) != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U(Continuation<? super Unit> continuation) {
        TrackReplay$replaying$1 trackReplay$replaying$1;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        TrackReplay trackReplay;
        Object obj;
        if (continuation instanceof TrackReplay$replaying$1) {
            trackReplay$replaying$1 = (TrackReplay$replaying$1) continuation;
            int i = trackReplay$replaying$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$replaying$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$replaying$1 = new TrackReplay$replaying$1(this, continuation);
            }
        }
        Object obj2 = trackReplay$replaying$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = trackReplay$replaying$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            f2b.o("track_diy", "replaying -> track animation duration: " + M());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.tracks.size() - 1);
            valueAnimatorOfInt.setDuration(M());
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            trackReplay$replaying$1.L$0 = SpillingKt.nullOutSpilledVariable(valueAnimatorOfInt);
            trackReplay$replaying$1.L$1 = SpillingKt.nullOutSpilledVariable(this);
            trackReplay$replaying$1.L$2 = valueAnimatorOfInt;
            trackReplay$replaying$1.I$0 = 0;
            trackReplay$replaying$1.I$1 = 0;
            trackReplay$replaying$1.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(trackReplay$replaying$1), 1);
            cancellableContinuationImpl.initCancellability();
            valueAnimatorOfInt.addUpdateListener(new c());
            valueAnimatorOfInt.addListener(new d(cancellableContinuationImpl, cancellableContinuationImpl));
            cancellableContinuationImpl.invokeOnCancellation(new crn(valueAnimatorOfInt));
            valueAnimatorOfInt.start();
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(trackReplay$replaying$1);
            }
            if (result != coroutine_suspended) {
                valueAnimator = valueAnimatorOfInt;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ValueAnimator valueAnimator3 = (ValueAnimator) trackReplay$replaying$1.L$0;
            ResultKt.throwOnFailure(obj2);
            valueAnimator = valueAnimator3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return Unit.INSTANCE;
            }
            TrackReplay trackReplay2 = (TrackReplay) trackReplay$replaying$1.L$1;
            ValueAnimator valueAnimator4 = (ValueAnimator) trackReplay$replaying$1.L$0;
            ResultKt.throwOnFailure(obj2);
            trackReplay = trackReplay2;
            valueAnimator2 = valueAnimator4;
            obj = obj2;
            trackReplay.s((Bitmap) obj, this.map, this.lastLatLng, this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            long j = (this.appearDuration * 3) / 2;
            trackReplay$replaying$1.L$0 = SpillingKt.nullOutSpilledVariable(valueAnimator2);
            trackReplay$replaying$1.L$1 = null;
            trackReplay$replaying$1.label = 3;
        }
        TraceStyle traceStyle = this.config.getTraceStyle();
        trackReplay$replaying$1.L$0 = SpillingKt.nullOutSpilledVariable(valueAnimator);
        trackReplay$replaying$1.L$1 = this;
        trackReplay$replaying$1.L$2 = null;
        trackReplay$replaying$1.label = 2;
        Object objB = traceStyle.b(trackReplay$replaying$1);
        if (objB != coroutine_suspended) {
            valueAnimator2 = valueAnimator;
            trackReplay = this;
            obj = objB;
            trackReplay.s((Bitmap) obj, this.map, this.lastLatLng, this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            long j2 = (this.appearDuration * 3) / 2;
            trackReplay$replaying$1.L$0 = SpillingKt.nullOutSpilledVariable(valueAnimator2);
            trackReplay$replaying$1.L$1 = null;
            trackReplay$replaying$1.label = 3;
        }
        return coroutine_suspended;
    }

    public final void V(int progress, LatLng lastLatLng, LatLng latLng, float bearing, ValueAnimator animator) {
        TrackReplay trackReplay;
        LatLng latLng2;
        Bitmap bitmap;
        wqe wqeVar = this.trackOverlay;
        if (wqeVar == null || Intrinsics.areEqual(latLng, lastLatLng)) {
            return;
        }
        float f = this.adjust;
        Float f2 = this.distanceWithIndex.get(Integer.valueOf(progress));
        Intrinsics.checkNotNull(f2);
        float fFloatValue = f * f2.floatValue();
        this.listener.invoke(Float.valueOf(fFloatValue / this.totalDistance), Integer.valueOf(progress), animator);
        int i = (int) (fFloatValue / 1000);
        if (i == this.drawingDisKm || (bitmap = this.milesBitmap.get(i)) == null) {
            trackReplay = this;
            latLng2 = latLng;
        } else {
            trackReplay = this;
            latLng2 = latLng;
            this.runningMarks.add(t(trackReplay, bitmap, this.map, latLng2, 0.0f, 0.0f, 12, null));
        }
        trackReplay.drawingDisKm = i;
        n9b n9bVar = trackReplay.head;
        if (n9bVar != null) {
            n9bVar.e(latLng2);
        }
        if (trackReplay.startFlags.get((trackReplay.pauseIndexRunning.isEmpty() || trackReplay.pauseIndexRunning.remove(Integer.valueOf(progress)) || progress <= trackReplay.pauseIndexRunning.get(0).intValue()) ? progress : trackReplay.pauseIndexRunning.remove(0).intValue()).booleanValue()) {
            trackReplay.trackOverlay = trackReplay.map.b(trackReplay.S().add(latLng2));
        } else {
            List<LatLng> listB = wqeVar.b();
            Intrinsics.checkNotNullExpressionValue(listB, "getPoints(...)");
            if (trackReplay.dashLineIndexs.contains(Integer.valueOf(progress))) {
                List<PatternItem> listA = wqeVar.a();
                if ((listA != null ? listA.size() : 0) > 0) {
                    listB.add(latLng2);
                    wqeVar.f(listB);
                } else {
                    trackReplay.trackOverlay = trackReplay.map.b(trackReplay.R(lastLatLng, latLng2));
                }
            } else {
                List<PatternItem> listA2 = wqeVar.a();
                if ((listA2 != null ? listA2.size() : 0) > 0) {
                    trackReplay.trackOverlay = trackReplay.map.b(trackReplay.S().add(lastLatLng).add(latLng2));
                } else {
                    listB.add(latLng2);
                    wqeVar.f(listB);
                }
            }
        }
        if (trackReplay.zoom == trackReplay.zoom_max) {
            trackReplay.currentCenterLatlng = latLng2;
            return;
        }
        trackReplay.currentBeaing = bearing;
        trackReplay.currentCenterLatlng = latLng2;
        us2 us2VarA = vs2.a(new CameraPosition(latLng2, trackReplay.zoom, trackReplay.tilt, bearing));
        Intrinsics.checkNotNullExpressionValue(us2VarA, "newCameraPosition(...)");
        trackReplay.map.l(us2VarA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bc, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(500, r6) != r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[PHI: r1
  0x0089: PHI (r1v7 com.heytap.sports.track.worker.TrackReplay) = (r1v5 com.heytap.sports.track.worker.TrackReplay), (r1v11 com.heytap.sports.track.worker.TrackReplay) binds: [B:28:0x0086, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c A[PHI: r1
  0x009c: PHI (r1v8 com.heytap.sports.track.worker.TrackReplay) = (r1v7 com.heytap.sports.track.worker.TrackReplay), (r1v12 com.heytap.sports.track.worker.TrackReplay) binds: [B:31:0x0099, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[LOOP:0: B:34:0x00a4->B:36:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W(Continuation<? super Unit> continuation) {
        TrackReplay$restore$1 trackReplay$restore$1;
        TrackReplay trackReplay;
        com.google.android.gms.maps.a aVar;
        us2 us2VarN;
        long jO;
        Iterator<T> it;
        if (continuation instanceof TrackReplay$restore$1) {
            trackReplay$restore$1 = (TrackReplay$restore$1) continuation;
            int i = trackReplay$restore$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$restore$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$restore$1 = new TrackReplay$restore$1(this, continuation);
            }
        }
        TrackReplay$restore$1 trackReplay$restore$12 = trackReplay$restore$1;
        Object obj = trackReplay$restore$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = trackReplay$restore$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zoom < this.zoom_max) {
                com.google.android.gms.maps.a aVar2 = this.map;
                us2 us2VarA = vs2.a(new CameraPosition(this.currentCenterLatlng, this.zoom, 0.0f, this.currentBeaing));
                Intrinsics.checkNotNullExpressionValue(us2VarA, "newCameraPosition(...)");
                long jO2 = O();
                trackReplay$restore$12.label = 1;
                trackReplay = this;
                if (trackReplay.j0(aVar2, us2VarA, jO2, trackReplay$restore$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            trackReplay$restore$12.label = 2;
            if (DelayKt.delay(100L, trackReplay$restore$12) != coroutine_suspended) {
                aVar = trackReplay.map;
                us2VarN = trackReplay.N();
                jO = trackReplay.O();
                trackReplay$restore$12.label = 3;
                if (trackReplay.j0(aVar, us2VarN, jO, trackReplay$restore$12) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                aVar = trackReplay.map;
                us2VarN = trackReplay.N();
                jO = trackReplay.O();
                trackReplay$restore$12.label = 3;
                if (trackReplay.j0(aVar, us2VarN, jO, trackReplay$restore$12) != coroutine_suspended) {
                    it = trackReplay.runningMarks.iterator();
                    while (it.hasNext()) {
                    }
                    trackReplay$restore$12.label = 4;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                trackReplay.listener.invoke(Boxing.boxFloat(-1.0f), Boxing.boxInt(-1), null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            trackReplay = this;
            it = trackReplay.runningMarks.iterator();
            while (it.hasNext()) {
                ((n9b) it.next()).b();
            }
            trackReplay$restore$12.label = 4;
        }
        trackReplay = this;
        trackReplay$restore$12.label = 2;
        if (DelayKt.delay(100L, trackReplay$restore$12) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    public final void X(@NotNull qr action) throws Throwable {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.inited) {
            action.run();
        } else {
            this.actionCacheBeforeInit.add(action);
        }
    }

    public final void Y(@NotNull LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(latLngBounds, "<set-?>");
        this.bounds = latLngBounds;
    }

    public final void Z(@NotNull us2 us2Var) {
        Intrinsics.checkNotNullParameter(us2Var, "<set-?>");
        this.simpleCameraUpdate = us2Var;
    }

    public final void a0(@NotNull Bitmap bitmap, int index) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.runningMarks.add(t(this, bitmap, this.map, this.tracks.get(RangesKt.coerceAtMost(index, r1.size() - 1)), 0.0f, 0.0f, 12, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b0(@Nullable us2 us2Var, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        TrackReplay$showSimple$1 trackReplay$showSimple$1;
        TrackReplay trackReplay;
        TrackReplay trackReplay2;
        us2 us2Var2;
        TrackReplay trackReplay3;
        TrackReplay trackReplay4;
        us2 us2Var3 = us2Var;
        if (continuation instanceof TrackReplay$showSimple$1) {
            trackReplay$showSimple$1 = (TrackReplay$showSimple$1) continuation;
            int i = trackReplay$showSimple$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$showSimple$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$showSimple$1 = new TrackReplay$showSimple$1(this, continuation);
            }
        }
        Object objN = trackReplay$showSimple$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = trackReplay$showSimple$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objN);
            f2b.o("track_diy", "==== showSimple ===");
            if (us2Var3 != null) {
                com.google.android.gms.maps.a aVar = this.map;
                trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
                trackReplay$showSimple$1.label = 1;
                if (r(aVar, us2Var3, trackReplay$showSimple$1) != coroutine_suspended) {
                    this.map.g();
                    X(new qr() { // from class: com.oplus.aiunit.vision.vqn
                        @Override // com.oplus.aiunit.vision.qr
                        public final void run() {
                            TrackReplay.d0(this.a);
                        }
                    });
                    TraceStyle traceStyle = this.config.getTraceStyle();
                    trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
                    trackReplay$showSimple$1.L$1 = this;
                    trackReplay$showSimple$1.label = 2;
                    objN = traceStyle.n(trackReplay$showSimple$1);
                    if (objN != coroutine_suspended) {
                    }
                }
            } else {
                this.map.g();
                for (PolylineOptions polylineOptions : this.simplePolylineOptions) {
                    com.google.android.gms.maps.a aVar2 = this.map;
                    polylineOptions.color(this.config.getTraceStyle().e());
                    aVar2.b(polylineOptions);
                }
                TraceStyle traceStyle2 = this.config.getTraceStyle();
                trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
                trackReplay$showSimple$1.L$1 = this;
                trackReplay$showSimple$1.label = 4;
                objN = traceStyle2.n(trackReplay$showSimple$1);
                if (objN != coroutine_suspended) {
                    trackReplay = this;
                    trackReplay.s((Bitmap) objN, this.map, this.tracks.get(0), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
                    TraceStyle traceStyle3 = this.config.getTraceStyle();
                    trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
                    trackReplay$showSimple$1.L$1 = this;
                    trackReplay$showSimple$1.label = 5;
                    objN = traceStyle3.b(trackReplay$showSimple$1);
                    if (objN != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            us2Var3 = (us2) trackReplay$showSimple$1.L$0;
            ResultKt.throwOnFailure(objN);
            this.map.g();
            X(new qr() { // from class: com.oplus.aiunit.vision.vqn
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    TrackReplay.d0(this.a);
                }
            });
            TraceStyle traceStyle4 = this.config.getTraceStyle();
            trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
            trackReplay$showSimple$1.L$1 = this;
            trackReplay$showSimple$1.label = 2;
            objN = traceStyle4.n(trackReplay$showSimple$1);
            if (objN != coroutine_suspended) {
                trackReplay2 = this;
                us2Var2 = us2Var3;
                trackReplay2.s((Bitmap) objN, this.map, this.tracks.get(0), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
                TraceStyle traceStyle5 = this.config.getTraceStyle();
                trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var2);
                trackReplay$showSimple$1.L$1 = this;
                trackReplay$showSimple$1.label = 3;
                objN = traceStyle5.b(trackReplay$showSimple$1);
                if (objN != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 2) {
            TrackReplay trackReplay5 = (TrackReplay) trackReplay$showSimple$1.L$1;
            us2Var2 = (us2) trackReplay$showSimple$1.L$0;
            ResultKt.throwOnFailure(objN);
            trackReplay2 = trackReplay5;
            trackReplay2.s((Bitmap) objN, this.map, this.tracks.get(0), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            TraceStyle traceStyle52 = this.config.getTraceStyle();
            trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var2);
            trackReplay$showSimple$1.L$1 = this;
            trackReplay$showSimple$1.label = 3;
            objN = traceStyle52.b(trackReplay$showSimple$1);
            if (objN != coroutine_suspended) {
                trackReplay3 = this;
                com.google.android.gms.maps.a aVar3 = this.map;
                List<LatLng> list = this.tracks;
                trackReplay3.s((Bitmap) objN, aVar3, list.get(list.size() - 1), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i2 == 3) {
            TrackReplay trackReplay6 = (TrackReplay) trackReplay$showSimple$1.L$1;
            ResultKt.throwOnFailure(objN);
            trackReplay3 = trackReplay6;
            com.google.android.gms.maps.a aVar32 = this.map;
            List<LatLng> list2 = this.tracks;
            trackReplay3.s((Bitmap) objN, aVar32, list2.get(list2.size() - 1), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            return Unit.INSTANCE;
        }
        if (i2 != 4) {
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TrackReplay trackReplay7 = (TrackReplay) trackReplay$showSimple$1.L$1;
            ResultKt.throwOnFailure(objN);
            trackReplay4 = trackReplay7;
            com.google.android.gms.maps.a aVar4 = this.map;
            List<LatLng> list3 = this.tracks;
            trackReplay4.s((Bitmap) objN, aVar4, list3.get(list3.size() - 1), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            return Unit.INSTANCE;
        }
        TrackReplay trackReplay8 = (TrackReplay) trackReplay$showSimple$1.L$1;
        us2 us2Var4 = (us2) trackReplay$showSimple$1.L$0;
        ResultKt.throwOnFailure(objN);
        trackReplay = trackReplay8;
        us2Var3 = us2Var4;
        trackReplay.s((Bitmap) objN, this.map, this.tracks.get(0), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
        TraceStyle traceStyle32 = this.config.getTraceStyle();
        trackReplay$showSimple$1.L$0 = SpillingKt.nullOutSpilledVariable(us2Var3);
        trackReplay$showSimple$1.L$1 = this;
        trackReplay$showSimple$1.label = 5;
        objN = traceStyle32.b(trackReplay$showSimple$1);
        if (objN != coroutine_suspended) {
            trackReplay4 = this;
            com.google.android.gms.maps.a aVar42 = this.map;
            List<LatLng> list32 = this.tracks;
            trackReplay4.s((Bitmap) objN, aVar42, list32.get(list32.size() - 1), this.config.getTraceStyle().getAnchorX(), this.config.getTraceStyle().getAnchorY());
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final List<Float> e0(Map<Integer, Float> originIndexAngel, int trackSize, int dividedNum) {
        Object next;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        float f = 0.0f;
        float f2 = 0.0f;
        for (Map.Entry<Integer, Float> entry : originIndexAngel.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            float fFloatValue = entry.getValue().floatValue();
            if (f2 == 0.0f) {
                linkedHashMap.put(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue));
            } else {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    double dAbs = Math.abs(fFloatValue - ((Number) next).floatValue());
                    if (90.0d <= dAbs && dAbs <= 270.0d) {
                        break;
                    }
                }
                if (next != null) {
                    linkedHashMap.put(Integer.valueOf(iIntValue), Float.valueOf(fFloatValue));
                    arrayList2.clear();
                }
            }
            arrayList2.add(Float.valueOf(fFloatValue));
            f2 = fFloatValue;
        }
        int i = 0;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            float fFloatValue2 = ((Number) entry2.getValue()).floatValue();
            if (iIntValue2 > 0) {
                int i2 = iIntValue2 - i;
                float f3 = fFloatValue2 - f;
                if (Math.abs(f3) > 180.0f) {
                    f3 = fFloatValue2 < f ? (LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE + fFloatValue2) - f : f3 - LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
                }
                if (i2 <= ((int) Math.abs(f3))) {
                    F(arrayList, f, f3, i2);
                } else {
                    int iAbs = dividedNum == 0 ? (int) (i2 * 0.2d) : (int) ((Math.abs(f3) / 360.0f) * dividedNum);
                    int i3 = i2 - iAbs;
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList.add(Float.valueOf(f));
                    }
                    F(arrayList, f, f3, iAbs);
                }
            }
            f = fFloatValue2;
            i = iIntValue2;
        }
        int size = arrayList.size();
        if (size <= trackSize) {
            while (true) {
                arrayList.add(Float.valueOf(f));
                if (size == trackSize) {
                    break;
                }
                size++;
            }
        }
        return arrayList;
    }

    public final MarkerOptions g0(Bitmap bitmap, LatLng latLng, float f, float f2) {
        MarkerOptions markerOptionsZIndex = new MarkerOptions().icon(gm1.a(bitmap)).anchor(f, f2).zIndex(10.0f);
        Intrinsics.checkNotNullExpressionValue(markerOptionsZIndex, "zIndex(...)");
        if (latLng != null) {
            markerOptionsZIndex.position(latLng);
        }
        return markerOptionsZIndex;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (W(r0) != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[PHI: r8
  0x0087: PHI (r8v4 boolean) = (r8v3 boolean), (r8v7 boolean) binds: [B:31:0x0084, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i0(boolean z, @NotNull Continuation<? super Unit> continuation) {
        TrackReplay$trackReplaying$1 trackReplay$trackReplaying$1;
        if (continuation instanceof TrackReplay$trackReplaying$1) {
            trackReplay$trackReplaying$1 = (TrackReplay$trackReplaying$1) continuation;
            int i = trackReplay$trackReplaying$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$trackReplaying$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$trackReplaying$1 = new TrackReplay$trackReplaying$1(this, continuation);
            }
        }
        Object obj = trackReplay$trackReplaying$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = trackReplay$trackReplaying$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.bearingList.isEmpty()) {
                f2b.o("track_diy", "trackReplaying >> bearingList.isNullOrEmpty() ");
                return Unit.INSTANCE;
            }
            this.fixTime = z;
            Q();
            trackReplay$trackReplaying$1.Z$0 = z;
            trackReplay$trackReplaying$1.label = 1;
            if (k0(trackReplay$trackReplaying$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z = trackReplay$trackReplaying$1.Z$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 == 2) {
                z = trackReplay$trackReplaying$1.Z$0;
                ResultKt.throwOnFailure(obj);
                trackReplay$trackReplaying$1.Z$0 = z;
                trackReplay$trackReplaying$1.label = 3;
                if (U(trackReplay$trackReplaying$1) != coroutine_suspended) {
                    trackReplay$trackReplaying$1.Z$0 = z;
                    trackReplay$trackReplaying$1.label = 4;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            z = trackReplay$trackReplaying$1.Z$0;
            ResultKt.throwOnFailure(obj);
            trackReplay$trackReplaying$1.Z$0 = z;
            trackReplay$trackReplaying$1.label = 4;
        }
        trackReplay$trackReplaying$1.Z$0 = z;
        trackReplay$trackReplaying$1.label = 2;
        if (T(trackReplay$trackReplaying$1) != coroutine_suspended) {
            trackReplay$trackReplaying$1.Z$0 = z;
            trackReplay$trackReplaying$1.label = 3;
            if (U(trackReplay$trackReplaying$1) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    public final Object j0(com.google.android.gms.maps.a aVar, us2 us2Var, long j, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        aVar.e(us2Var, (int) j, new e(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0173, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r6) != r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0183, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r6) == r0) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103 A[PHI: r1
  0x0103: PHI (r1v9 com.heytap.sports.track.worker.TrackReplay) = (r1v7 com.heytap.sports.track.worker.TrackReplay), (r1v10 com.heytap.sports.track.worker.TrackReplay) binds: [B:31:0x00ff, B:19:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e A[PHI: r1
  0x010e: PHI (r1v11 com.heytap.sports.track.worker.TrackReplay) = (r1v9 com.heytap.sports.track.worker.TrackReplay), (r1v12 com.heytap.sports.track.worker.TrackReplay) binds: [B:34:0x010a, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016b A[PHI: r1
  0x016b: PHI (r1v15 com.heytap.sports.track.worker.TrackReplay) = (r1v13 com.heytap.sports.track.worker.TrackReplay), (r1v16 com.heytap.sports.track.worker.TrackReplay) binds: [B:43:0x0168, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k0(Continuation<? super Unit> continuation) {
        TrackReplay$zoom$1 trackReplay$zoom$1;
        TrackReplay trackReplay;
        com.google.android.gms.maps.a aVar;
        us2 us2VarA;
        long jO;
        com.google.android.gms.maps.a aVar2;
        us2 us2VarA2;
        long jO2;
        com.google.android.gms.maps.a aVar3;
        us2 us2VarN;
        long jO3;
        if (continuation instanceof TrackReplay$zoom$1) {
            trackReplay$zoom$1 = (TrackReplay$zoom$1) continuation;
            int i = trackReplay$zoom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                trackReplay$zoom$1.label = i - Integer.MIN_VALUE;
            } else {
                trackReplay$zoom$1 = new TrackReplay$zoom$1(this, continuation);
            }
        }
        TrackReplay$zoom$1 trackReplay$zoom$12 = trackReplay$zoom$1;
        Object obj = trackReplay$zoom$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (trackReplay$zoom$12.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.zoom_sample = this.map.h().zoom;
                com.google.android.gms.maps.a aVar4 = this.map;
                us2 us2VarB = vs2.b(v(this, this.tracks, null, 1, null), 0);
                Intrinsics.checkNotNullExpressionValue(us2VarB, "newLatLngBounds(...)");
                long jO4 = O();
                trackReplay$zoom$12.label = 1;
                trackReplay = this;
                if (trackReplay.j0(aVar4, us2VarB, jO4, trackReplay$zoom$12) != coroutine_suspended) {
                    float fCoerceAtMost = RangesKt.coerceAtMost(trackReplay.map.h().zoom, trackReplay.zoom_max);
                    trackReplay.zoom = fCoerceAtMost;
                    f2b.o("track_diy", "zoom value : " + fCoerceAtMost);
                    if (trackReplay.zoom < trackReplay.zoom_max) {
                        trackReplay$zoom$12.label = 6;
                        if (DelayKt.delay(100L, trackReplay$zoom$12) != coroutine_suspended) {
                            aVar3 = trackReplay.map;
                            us2VarN = trackReplay.N();
                            jO3 = trackReplay.O() / 2;
                            trackReplay$zoom$12.label = 7;
                            if (trackReplay.j0(aVar3, us2VarN, jO3, trackReplay$zoom$12) != coroutine_suspended) {
                                trackReplay$zoom$12.label = 8;
                                break;
                            }
                        }
                    } else {
                        trackReplay.x();
                        trackReplay$zoom$12.label = 2;
                        if (DelayKt.delay(100L, trackReplay$zoom$12) != coroutine_suspended) {
                            aVar = trackReplay.map;
                            us2VarA = vs2.a(CameraPosition.builder().e(trackReplay.zoom).c(trackReplay.lastLatLng).a(trackReplay.currentBeaing).b());
                            Intrinsics.checkNotNullExpressionValue(us2VarA, "newCameraPosition(...)");
                            jO = trackReplay.O();
                            trackReplay$zoom$12.label = 3;
                            if (trackReplay.j0(aVar, us2VarA, jO, trackReplay$zoom$12) != coroutine_suspended) {
                                trackReplay$zoom$12.label = 4;
                                if (DelayKt.delay(100L, trackReplay$zoom$12) != coroutine_suspended) {
                                    trackReplay.map.g();
                                    aVar2 = trackReplay.map;
                                    us2VarA2 = vs2.a(CameraPosition.builder().e(trackReplay.zoom).d(trackReplay.tilt).c(trackReplay.lastLatLng).a(trackReplay.currentBeaing).b());
                                    Intrinsics.checkNotNullExpressionValue(us2VarA2, "newCameraPosition(...)");
                                    jO2 = trackReplay.O();
                                    trackReplay$zoom$12.label = 5;
                                    if (trackReplay.j0(aVar2, us2VarA2, jO2, trackReplay$zoom$12) != coroutine_suspended) {
                                        trackReplay$zoom$12.label = 9;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                float fCoerceAtMost2 = RangesKt.coerceAtMost(trackReplay.map.h().zoom, trackReplay.zoom_max);
                trackReplay.zoom = fCoerceAtMost2;
                f2b.o("track_diy", "zoom value : " + fCoerceAtMost2);
                if (trackReplay.zoom < trackReplay.zoom_max) {
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                aVar = trackReplay.map;
                us2VarA = vs2.a(CameraPosition.builder().e(trackReplay.zoom).c(trackReplay.lastLatLng).a(trackReplay.currentBeaing).b());
                Intrinsics.checkNotNullExpressionValue(us2VarA, "newCameraPosition(...)");
                jO = trackReplay.O();
                trackReplay$zoom$12.label = 3;
                if (trackReplay.j0(aVar, us2VarA, jO, trackReplay$zoom$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                trackReplay$zoom$12.label = 4;
                if (DelayKt.delay(100L, trackReplay$zoom$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                trackReplay.map.g();
                aVar2 = trackReplay.map;
                us2VarA2 = vs2.a(CameraPosition.builder().e(trackReplay.zoom).d(trackReplay.tilt).c(trackReplay.lastLatLng).a(trackReplay.currentBeaing).b());
                Intrinsics.checkNotNullExpressionValue(us2VarA2, "newCameraPosition(...)");
                jO2 = trackReplay.O();
                trackReplay$zoom$12.label = 5;
                if (trackReplay.j0(aVar2, us2VarA2, jO2, trackReplay$zoom$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                trackReplay$zoom$12.label = 9;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                aVar3 = trackReplay.map;
                us2VarN = trackReplay.N();
                jO3 = trackReplay.O() / 2;
                trackReplay$zoom$12.label = 7;
                if (trackReplay.j0(aVar3, us2VarN, jO3, trackReplay$zoom$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                trackReplay$zoom$12.label = 8;
                break;
            case 8:
                ResultKt.throwOnFailure(obj);
                trackReplay = this;
                trackReplay.map.g();
                trackReplay$zoom$12.label = 9;
                break;
            case 9:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object r(com.google.android.gms.maps.a aVar, us2 us2Var, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        aVar.f(us2Var, new b(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final n9b s(Bitmap bitmap, com.google.android.gms.maps.a aVar, LatLng latLng, float f, float f2) {
        n9b n9bVarA = aVar.a(g0(bitmap, latLng, f, f2).alpha(1.0f));
        Intrinsics.checkNotNull(n9bVarA);
        return n9bVarA;
    }

    public final LatLngBounds u(List<LatLng> list, Function2<? super Integer, ? super LatLng, Unit> function2) {
        LatLngBounds.a aVarBuilder = LatLngBounds.builder();
        Intrinsics.checkNotNullExpressionValue(aVarBuilder, "builder(...)");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            LatLng latLng = list.get(i);
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), latLng);
            }
            aVarBuilder.b(latLng);
        }
        LatLngBounds latLngBoundsA = aVarBuilder.a();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsA, "build(...)");
        return latLngBoundsA;
    }

    public final Map<Integer, Float> w(List<LatLng> latlngs) {
        List<LatLng> list = latlngs;
        if (list == null || list.isEmpty()) {
            return MapsKt.emptyMap();
        }
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        for (LatLng latLng : latlngs) {
            if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE || d2 > latLng.latitude) {
                d2 = latLng.latitude;
            }
            double d6 = latLng.latitude;
            if (d4 < d6) {
                d4 = d6;
            }
            double d7 = latLng.longitude;
            if (d5 < d7) {
                d5 = d7;
            }
            if (d3 == AudioStats.AUDIO_AMPLITUDE_NONE || d3 > d7) {
                d3 = d7;
            }
        }
        LatLng latLng2 = new LatLng(d2, d3);
        Object second = new ci6(latlngs, RangesKt.coerceAtLeast(RangesKt.coerceAtMost(fi8.a(latLng2, new LatLng(d4, d3)), fi8.a(latLng2, new LatLng(d2, d5))) / 10.0d, 80.0d)).c().second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return (Map) second;
    }

    public final void x() {
        if (this.isAngleReady) {
            return;
        }
        this.isAngleReady = true;
        z();
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: com.oplus.aiunit.vision.wqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackReplay.y(this.i);
            }
        }, 31, null);
    }

    public final void z() {
        int size = this.tracks.size() / 4;
        float fA = fi8.a(this.lastLatLng, this.tracks.get(size));
        Intrinsics.checkNotNullExpressionValue(this.map.j().a(this.lastLatLng), "toScreenLocation(...)");
        Intrinsics.checkNotNullExpressionValue(this.map.j().a(this.tracks.get(size)), "toScreenLocation(...)");
        float fSqrt = (float) Math.sqrt(Math.pow(r2.y - r0.y, 2.0d) + Math.pow(r2.x - r0.x, 2.0d));
        float fFloatValue = ((Number) CollectionsKt.last(this.distanceWithIndex.values())).floatValue() * (fSqrt / fA);
        this.dispx = fFloatValue;
        f2b.o("track_diy", fFloatValue + " : " + CollectionsKt.last(this.distanceWithIndex.values()) + " >< " + fSqrt + " : " + fA);
    }

    public TrackReplay(List<LatLng> list, List<Boolean> list2, TrackConfig trackConfig, float f, com.google.android.gms.maps.a aVar, Function3<? super Float, ? super Integer, ? super Animator, Unit> function3, boolean z) {
        this.tracks = list;
        this.startFlags = list2;
        this.config = trackConfig;
        this.totalDistance = f;
        this.map = aVar;
        this.listener = function3;
        this.appearDuration = 400L;
        this.interpolator = new AccelerateInterpolator();
        this.width = 16.0f;
        this.tilt = 55.0f;
        this.zoom_max = 18.3f;
        this.zoom = 18.0f;
        this.dashLineIndexs = new ArrayList();
        this.currentCenterLatlng = new LatLng(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
        this.lastLatLng = new LatLng(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
        this.runningMarks = new ArrayList();
        this.bearingOriginList = new LinkedHashMap();
        this.bearingList = new ArrayList();
        this.milesBitmap = new SparseArray<>();
        this.actionCacheBeforeInit = new ArrayList();
        this.pauseIndex = new ArrayList();
        this.pauseIndexRunning = new ArrayList();
        this.distanceWithIndex = new LinkedHashMap();
        this.simplePolylineOptions = new ArrayList();
        if (z) {
            G();
        }
    }
}
