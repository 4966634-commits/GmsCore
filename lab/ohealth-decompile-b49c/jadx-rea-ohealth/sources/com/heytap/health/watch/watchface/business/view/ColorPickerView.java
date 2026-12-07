package com.heytap.health.watch.watchface.business.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$styleable;
import com.heytap.health.watch.watchface.business.view.ColorBrightnessSeekBarView;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListAdapter;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.MainColorToneListSpacingDecoration;
import com.oplus.aiunit.vision.fso;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.oin;
import com.oplus.aiunit.vision.vn8;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 72\u00020\u0001:\bÓ\u0001Ô\u0001Õ\u0001Ö\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010 J#\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b*\u0010$J\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\u0011J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020,2\b\b\u0002\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u0011J\u0017\u00106\u001a\u00020\n2\u0006\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\u0011J\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\u0011J\u0017\u0010=\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010\u000fJ\u0019\u0010?\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bA\u0010@J\u0019\u0010C\u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ%\u0010G\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ7\u0010M\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020,H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010O\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bO\u0010PJ#\u0010R\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020J0Q2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020J2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00062\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0006¢\u0006\u0004\bX\u00108J\u0017\u0010[\u001a\u00020,2\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u00020\n2\u0010\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010]¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u00020\n2\u0006\u0010a\u001a\u00020,¢\u0006\u0004\bb\u00104J\u001f\u0010c\u001a\u00020\n2\u0010\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010]¢\u0006\u0004\bc\u0010`J%\u0010g\u001a\u00020\n2\u0006\u0010d\u001a\u00020,2\u0006\u0010e\u001a\u00020,2\u0006\u0010f\u001a\u00020,¢\u0006\u0004\bg\u0010hJ\\\u0010m\u001a\u00020\n2M\u0010l\u001aI\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\n\u0018\u00010i¢\u0006\u0004\bm\u0010nJ2\u0010p\u001a\u00020\n2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n\u0018\u00010o¢\u0006\u0004\bp\u0010qJ\u0086\u0001\u0010t\u001a\u00020\n2w\u0010l\u001as\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(s\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0013\u0012\u00110J¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\n\u0018\u00010r¢\u0006\u0004\bt\u0010uJ8\u0010v\u001a\u00020\n2)\u0010l\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060%¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\n\u0018\u00010o¢\u0006\u0004\bv\u0010qJ2\u0010x\u001a\u00020\n2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110,¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\n\u0018\u00010o¢\u0006\u0004\bx\u0010qJ\u001d\u0010y\u001a\u00020\n2\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010]¢\u0006\u0004\by\u0010`J2\u0010z\u001a\u00020\n2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0004\u0012\u00020,\u0018\u00010o¢\u0006\u0004\bz\u0010qJ\u001b\u0010|\u001a\u00020\n2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00060%¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\u00020\n2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0080\u0001\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\n¢\u0006\u0005\b\u0082\u0001\u0010\u0011J\u0011\u0010\u0083\u0001\u001a\u00020\nH\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0011R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R`\u0010 \u0001\u001aI\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\n\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u008a\u0001\u0010£\u0001\u001as\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(s\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0013\u0012\u00110J¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\n\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R<\u0010¦\u0001\u001a%\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060%¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\n\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R6\u0010¨\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R6\u0010ª\u0001\u001a\u001f\u0012\u0013\u0012\u00110,¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\n\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¥\u0001R!\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R6\u0010¯\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bj\u0012\b\bk\u0012\u0004\b\b()\u0012\u0004\u0012\u00020,\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¥\u0001R#\u0010±\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¬\u0001R\u0018\u0010³\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010\u0019R#\u0010µ\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010¬\u0001R\u0018\u0010·\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¶\u0001\u00103R\u0018\u0010¹\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u00103R\u0018\u0010»\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010\u0019R\u001a\u0010½\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010¼\u0001R\u0018\u0010¿\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u00103R\u0017\u0010À\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010\u0019R\u0017\u0010Á\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0017\u0010Æ\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u0019R\u0017\u0010Ç\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0019R\u0017\u0010È\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u00103R\u0018\u0010Ê\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÉ\u0001\u00103R\u0017\u0010Í\u0001\u001a\u00030Ë\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010Ì\u0001R\u0019\u0010Ð\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010Ï\u0001R\u0013\u0010Ò\u0001\u001a\u00020,8F¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010.¨\u0006×\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "J", "(Landroid/util/AttributeSet;I)V", "progress", "l0", "(I)V", UserInfo.SEX_OTHER, "()V", ExifInterface.GPS_DIRECTION_TRUE, "X", HttpHeaders.CTX, "Landroid/graphics/Bitmap;", "bitmap", "h0", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "Z", "Y", "toolType", "c0", "color", "index", "b0", "(II)V", "source", "K", UserInfo.SEX_FEMALE, "(ILjava/lang/Integer;)V", "", "tones", "U", "(Ljava/util/List;I)I", "pickSource", "w0", "e0", "", "n0", "()Z", "show", "animate", "t0", "(ZZ)V", "I", "(Z)V", "S", "C", ExifInterface.LONGITUDE_WEST, "()I", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "H", "k0", "P", "setBrightnessSeekBarProgress", "baseColor", "s0", "(Ljava/lang/Integer;)V", "v0", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$c;", "Q", "(Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$c;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$d;", "state", "j0", "(Ljava/util/List;Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$d;)I", "toneIndex", "", "brightness", "applyBrightnessMapping", "R", "(IIIFZ)V", ExifInterface.LONGITUDE_EAST, "(IF)I", "Lkotlin/Pair;", "i0", "(I)Lkotlin/Pair;", "d0", "(I)F", "N", "(F)I", "g0", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lkotlin/Function0;", "provider", "setEyedropperBitmapProvider", "(Lkotlin/jvm/functions/Function0;)V", "preferDark", "setEyedropperPreferDark", "setInvertSamplingSourceProvider", "showEyedropper", "showInvert", "showRainbow", "m0", "(ZZZ)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "listener", "setOnColorPickedListener", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function1;", "setOnEyedropperColorResolvedListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function5;", "finalColor", "setOnColorPickedDetailListener", "(Lkotlin/jvm/functions/Function5;)V", "setOnTonesExtractedListener", "visible", "setOnBrightnessSeekBarVisibilityChangedListener", "setOnListTonePickedListener", "setOnToolActionRequestedListener", "colors", "o0", "(Ljava/util/List;)V", "L", "(Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$d;)V", "p0", "(Landroid/graphics/Bitmap;)V", "f0", "onDetachedFromWindow", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CoroutineScope;", "viewScope", "Lkotlinx/coroutines/Job;", "j", "Lkotlinx/coroutines/Job;", "toneExtractJob", "k", "toolPickJob", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", "colorsRv", "Landroid/view/View;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "brightnessContainer", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;", "n", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;", "brightnessSeekBar", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter;", "o", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/MainColorToneListAdapter;", "toneAdapter", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function3;", "onColorPicked", "q", "Lkotlin/jvm/functions/Function5;", "onColorPickedDetail", "r", "Lkotlin/jvm/functions/Function1;", "onTonesExtracted", CmcdData.STREAMING_FORMAT_SS, "onEyedropperColorResolved", "t", "onBrightnessSeekBarVisibilityChanged", "u", "Lkotlin/jvm/functions/Function0;", "onListTonePicked", "v", "onToolActionRequested", "w", "eyedropperBitmapProvider", "x", "preferDarkEyedropper", "y", "invertSamplingSourceProvider", "z", "lastBitmapIdentity", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "maxToneCount", "B", "brightnessSeekBarEnabled", "Ljava/lang/Integer;", "activeListToneColor", "D", "activeListToneIndex", "suppressBrightnessCallback", "brightnessSeekBarVisible", "Landroid/animation/ValueAnimator;", "G", "Landroid/animation/ValueAnimator;", "seekBarVisibilityAnimator", "pendingSeekBarReveal", "brightnessDispatchScheduled", "pendingBrightnessProgress", "M", "lastDispatchedBrightnessProgress", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "brightnessDispatchRunnable", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$e;", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$e;", "toolVisibilityConfig", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "isBrightnessTrackingTouch", "c", "d", "b", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerView.kt\ncom/heytap/health/watch/watchface/business/view/ColorPickerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,854:1\n1#2:855\n360#3,7:856\n*S KotlinDebug\n*F\n+ 1 ColorPickerView.kt\ncom/heytap/health/watch/watchface/business/view/ColorPickerView\n*L\n563#1:856,7\n*E\n"})
/* loaded from: classes2.dex */
public final class ColorPickerView extends FrameLayout {
    public static final int d0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int maxToneCount;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean brightnessSeekBarEnabled;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Integer activeListToneColor;

    /* renamed from: D, reason: from kotlin metadata */
    public int activeListToneIndex;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean suppressBrightnessCallback;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean brightnessSeekBarVisible;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator seekBarVisibilityAnimator;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean pendingSeekBarReveal;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean brightnessDispatchScheduled;

    /* renamed from: L, reason: from kotlin metadata */
    public int pendingBrightnessProgress;

    /* renamed from: M, reason: from kotlin metadata */
    public int lastDispatchedBrightnessProgress;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final Runnable brightnessDispatchRunnable;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public ToolVisibility toolVisibilityConfig;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope viewScope;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Job toneExtractJob;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Job toolPickJob;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView colorsRv;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final View brightnessContainer;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ColorBrightnessSeekBarView brightnessSeekBar;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MainColorToneListAdapter toneAdapter;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Function3<? super Integer, ? super Integer, ? super Integer, Unit> onColorPicked;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Float, Unit> onColorPickedDetail;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Function1<? super List<Integer>, Unit> onTonesExtracted;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> onEyedropperColorResolved;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Boolean, Unit> onBrightnessSeekBarVisibilityChanged;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onListTonePicked;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Boolean> onToolActionRequested;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Function0<Bitmap> eyedropperBitmapProvider;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean preferDarkEyedropper;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Function0<InvertSamplingSource> invertSamplingSourceProvider;

    /* renamed from: z, reason: from kotlin metadata */
    public int lastBitmapIdentity;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/heytap/health/watch/watchface/business/view/ColorPickerView$a", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$b;", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;", "view", "", "progress", "", "fromUser", "", "c", "(Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;IZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;)V", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ColorBrightnessSeekBarView.b {
        public a() {
        }

        @Override // com.heytap.health.watch.watchface.business.view.ColorBrightnessSeekBarView.b
        public void a(ColorBrightnessSeekBarView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ColorPickerView.this.lastDispatchedBrightnessProgress = view.getCurrentProgress();
            ColorPickerView.this.pendingBrightnessProgress = view.getCurrentProgress();
        }

        @Override // com.heytap.health.watch.watchface.business.view.ColorBrightnessSeekBarView.b
        public void b(ColorBrightnessSeekBarView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ColorPickerView.this.O();
            ColorPickerView.this.T(view.getCurrentProgress());
        }

        @Override // com.heytap.health.watch.watchface.business.view.ColorBrightnessSeekBarView.b
        public void c(ColorBrightnessSeekBarView view, int progress, boolean fromUser) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (fromUser && !ColorPickerView.this.suppressBrightnessCallback && ColorPickerView.this.n0()) {
                if (view.getDragging()) {
                    ColorPickerView.this.l0(progress);
                } else {
                    ColorPickerView.this.T(progress);
                }
            }
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$c;", "", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/RectF;", "areaRect", "", "referenceWidth", "referenceHeight", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "c", "I", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.view.ColorPickerView$c, reason: from toString */
    public static final /* data */ class InvertSamplingSource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RectF areaRect;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int referenceWidth;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int referenceHeight;

        public InvertSamplingSource(@NotNull Bitmap bitmap, @NotNull RectF areaRect, int i, int i2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(areaRect, "areaRect");
            this.bitmap = bitmap;
            this.areaRect = areaRect;
            this.referenceWidth = i;
            this.referenceHeight = i2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RectF getAreaRect() {
            return this.areaRect;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* renamed from: c, reason: from getter */
        public final int getReferenceHeight() {
            return this.referenceHeight;
        }

        /* renamed from: d, reason: from getter */
        public final int getReferenceWidth() {
            return this.referenceWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvertSamplingSource)) {
                return false;
            }
            InvertSamplingSource invertSamplingSource = (InvertSamplingSource) other;
            return Intrinsics.areEqual(this.bitmap, invertSamplingSource.bitmap) && Intrinsics.areEqual(this.areaRect, invertSamplingSource.areaRect) && this.referenceWidth == invertSamplingSource.referenceWidth && this.referenceHeight == invertSamplingSource.referenceHeight;
        }

        public int hashCode() {
            return (((((this.bitmap.hashCode() * 31) + this.areaRect.hashCode()) * 31) + Integer.hashCode(this.referenceWidth)) * 31) + Integer.hashCode(this.referenceHeight);
        }

        @NotNull
        public String toString() {
            return "InvertSamplingSource(bitmap=" + this.bitmap + ", areaRect=" + this.areaRect + ", referenceWidth=" + this.referenceWidth + ", referenceHeight=" + this.referenceHeight + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$d;", "", "", "color", "toneIndex", "pickSource", "", "brightness", "<init>", "(Ljava/lang/Integer;IIF)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "I", "d", "c", UserInfo.SEX_FEMALE, "()F", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.view.ColorPickerView$d, reason: from toString */
    public static final /* data */ class PickerState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer color;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int toneIndex;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int pickSource;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float brightness;

        public PickerState() {
            this(null, 0, 0, 0.0f, 15, null);
        }

        /* renamed from: a, reason: from getter */
        public final float getBrightness() {
            return this.brightness;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        /* renamed from: c, reason: from getter */
        public final int getPickSource() {
            return this.pickSource;
        }

        /* renamed from: d, reason: from getter */
        public final int getToneIndex() {
            return this.toneIndex;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PickerState)) {
                return false;
            }
            PickerState pickerState = (PickerState) other;
            return Intrinsics.areEqual(this.color, pickerState.color) && this.toneIndex == pickerState.toneIndex && this.pickSource == pickerState.pickSource && Float.compare(this.brightness, pickerState.brightness) == 0;
        }

        public int hashCode() {
            Integer num = this.color;
            return ((((((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.toneIndex)) * 31) + Integer.hashCode(this.pickSource)) * 31) + Float.hashCode(this.brightness);
        }

        @NotNull
        public String toString() {
            return "PickerState(color=" + this.color + ", toneIndex=" + this.toneIndex + ", pickSource=" + this.pickSource + ", brightness=" + this.brightness + ")";
        }

        public PickerState(@Nullable Integer num, int i, int i2, float f) {
            this.color = num;
            this.toneIndex = i;
            this.pickSource = i2;
            this.brightness = f;
        }

        public /* synthetic */ PickerState(Integer num, int i, int i2, float f, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 1.0f : f);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorPickerView$e;", "", "", "showEyedropper", "showInvert", "showRainbow", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.view.ColorPickerView$e, reason: from toString */
    public static final /* data */ class ToolVisibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean showEyedropper;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showInvert;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean showRainbow;

        public ToolVisibility(boolean z, boolean z2, boolean z3) {
            this.showEyedropper = z;
            this.showInvert = z2;
            this.showRainbow = z3;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getShowEyedropper() {
            return this.showEyedropper;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getShowInvert() {
            return this.showInvert;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getShowRainbow() {
            return this.showRainbow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolVisibility)) {
                return false;
            }
            ToolVisibility toolVisibility = (ToolVisibility) other;
            return this.showEyedropper == toolVisibility.showEyedropper && this.showInvert == toolVisibility.showInvert && this.showRainbow == toolVisibility.showRainbow;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.showEyedropper) * 31) + Boolean.hashCode(this.showInvert)) * 31) + Boolean.hashCode(this.showRainbow);
        }

        @NotNull
        public String toString() {
            return "ToolVisibility(showEyedropper=" + this.showEyedropper + ", showInvert=" + this.showInvert + ", showRainbow=" + this.showRainbow + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/watch/watchface/business/view/ColorPickerView$f", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationCancel", "(Landroid/animation/Animator;)V", "onAnimationEnd", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "canceled", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends AnimatorListenerAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        public boolean canceled;
        public final /* synthetic */ boolean k;

        public f(boolean z) {
            this.k = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.canceled = true;
            ColorPickerView.this.seekBarVisibilityAnimator = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ColorPickerView.this.seekBarVisibilityAnimator = null;
            if (this.canceled) {
                return;
            }
            if (!this.k) {
                ColorPickerView.this.I(false);
                return;
            }
            ColorPickerView.this.brightnessContainer.setAlpha(1.0f);
            Function0 function0 = ColorPickerView.this.onListTonePicked;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void D(ColorPickerView colorPickerView, int i, int i2, float f2, float f3, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        colorPickerView.H(MathKt.roundToInt(i + ((i2 - i) * fFloatValue)));
        colorPickerView.brightnessContainer.setAlpha(f2 + ((f3 - f2) * fFloatValue));
    }

    public static /* synthetic */ void G(ColorPickerView colorPickerView, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        colorPickerView.F(i, num);
    }

    public static final void M(ColorPickerView colorPickerView) {
        colorPickerView.brightnessDispatchScheduled = false;
        if (colorPickerView.n0()) {
            colorPickerView.T(colorPickerView.pendingBrightnessProgress);
        }
    }

    public static final void a0(ColorPickerView colorPickerView, int i) {
        colorPickerView.K(i, 2);
    }

    public static final Unit q0(ColorPickerView colorPickerView, int i, int i2) {
        colorPickerView.b0(i, i2);
        return Unit.INSTANCE;
    }

    public static final Unit r0(ColorPickerView colorPickerView, int i) {
        colorPickerView.c0(i);
        return Unit.INSTANCE;
    }

    private final void setBrightnessSeekBarProgress(int progress) {
        this.suppressBrightnessCallback = true;
        this.brightnessSeekBar.setProgress(RangesKt.coerceIn(progress, 0, 100));
        this.lastDispatchedBrightnessProgress = this.brightnessSeekBar.getCurrentProgress();
        this.pendingBrightnessProgress = this.brightnessSeekBar.getCurrentProgress();
        this.suppressBrightnessCallback = false;
    }

    public static /* synthetic */ void u0(ColorPickerView colorPickerView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        colorPickerView.t0(z, z2);
    }

    public final void C(boolean show) {
        final int i;
        P();
        int height = 0;
        boolean z = show && (this.brightnessContainer.getVisibility() != 0 || this.brightnessContainer.getHeight() <= 0);
        int iW = W();
        final int i2 = show ? iW : 0;
        if (z) {
            H(0);
            this.brightnessContainer.setAlpha(0.0f);
            this.brightnessContainer.setVisibility(0);
        }
        if (z) {
            i = height;
        } else if (show || this.brightnessContainer.getHeight() > 0) {
            height = this.brightnessContainer.getHeight();
            i = height;
        } else {
            i = iW;
        }
        final float alpha = z ? 0.0f : this.brightnessContainer.getAlpha();
        final float f2 = show ? 1.0f : 0.0f;
        if (i == i2 && alpha == f2) {
            I(show);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new kd2());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.hg3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ColorPickerView.D(this.i, i, i2, alpha, f2, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new f(show));
        valueAnimatorOfFloat.start();
        this.seekBarVisibilityAnimator = valueAnimatorOfFloat;
    }

    public final int E(int color, float brightness) {
        float[] fArr = {0.0f, fFloatValue, fFloatValue};
        Color.colorToHSV(color, fArr);
        Pair<Float, Float> pairI0 = i0(N(brightness));
        float fFloatValue = pairI0.component1().floatValue();
        float fFloatValue2 = pairI0.component2().floatValue();
        return Color.HSVToColor(Color.alpha(color), fArr);
    }

    public final void F(int source, Integer color) {
        this.activeListToneColor = null;
        this.activeListToneIndex = -1;
        s0(null);
        v0(null);
        u0(this, false, false, 2, null);
        w0(source, color);
    }

    public final void H(int height) {
        ViewGroup.LayoutParams layoutParams = this.brightnessContainer.getLayoutParams();
        if (layoutParams == null || layoutParams.height == height) {
            return;
        }
        layoutParams.height = height;
        this.brightnessContainer.requestLayout();
    }

    public final void I(boolean show) {
        this.brightnessContainer.setAlpha(1.0f);
        k0();
        this.brightnessContainer.setVisibility(show ? 0 : 8);
        requestLayout();
        if (show) {
            S();
        } else {
            this.pendingSeekBarReveal = false;
        }
    }

    public final void J(AttributeSet attrs, int defStyleAttr) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.ColorPickerView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.maxToneCount = RangesKt.coerceAtLeast(typedArrayObtainStyledAttributes.getInt(R$styleable.ColorPickerView_cpvMaxToneCount, 7), 1);
            this.brightnessSeekBarEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ColorPickerView_cpvEnableBrightnessSeekBar, false);
            typedArrayObtainStyledAttributes.recycle();
            t0(false, false);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void K(int color, int source) {
        boolean z = true;
        if (source != 2 && source != 3 && source != 1) {
            z = false;
        }
        int iU = z ? -1 : U(this.toneAdapter.y(), color);
        int i = iU >= 0 ? 0 : source;
        this.activeListToneColor = null;
        this.activeListToneIndex = -1;
        s0(null);
        v0(null);
        u0(this, false, false, 2, null);
        R(color, iU, i, 1.0f, false);
        if (!z) {
            this.toneAdapter.O(iU, Integer.valueOf(color));
        }
        w0(i, Integer.valueOf(color));
    }

    public final void L(@NotNull PickerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Integer> listY = this.toneAdapter.y();
        int iJ0 = j0(listY, state);
        boolean z = state.getPickSource() == 2 || state.getPickSource() == 3 || state.getPickSource() == 1;
        Integer num = z ? null : (Integer) CollectionsKt.getOrNull(listY, iJ0);
        if (!z) {
            this.toneAdapter.O(iJ0, state.getColor());
        }
        this.activeListToneColor = num;
        this.activeListToneIndex = z ? -1 : iJ0;
        s0(num);
        if (!this.brightnessSeekBar.getDragging()) {
            setBrightnessSeekBarProgress(N(state.getBrightness()));
        }
        v0(num);
        u0(this, this.brightnessSeekBarEnabled && state.getPickSource() == 0 && iJ0 >= 0 && num != null, false, 2, null);
        w0(state.getPickSource(), state.getColor());
    }

    public final int N(float brightness) {
        return MathKt.roundToInt(RangesKt.coerceIn(brightness, 0.0f, 1.0f) * 100);
    }

    public final void O() {
        if (this.brightnessDispatchScheduled) {
            this.brightnessDispatchScheduled = false;
            removeCallbacks(this.brightnessDispatchRunnable);
        }
    }

    public final void P() {
        ValueAnimator valueAnimator = this.seekBarVisibilityAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.seekBarVisibilityAnimator = null;
    }

    public final Bitmap Q(InvertSamplingSource source) {
        Object objM4889constructorimpl;
        Bitmap bitmap = source.getBitmap();
        if (bitmap.isRecycled()) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        RectF areaRect = source.getAreaRect();
        if (areaRect.width() <= 0.0f || areaRect.height() <= 0.0f) {
            return null;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(source.getReferenceWidth(), 1);
        float width = bitmap.getWidth() / iCoerceAtLeast;
        float height = bitmap.getHeight() / RangesKt.coerceAtLeast(source.getReferenceHeight(), 1);
        int iCoerceIn = RangesKt.coerceIn((int) Math.floor(areaRect.left * width), 0, bitmap.getWidth());
        int iCoerceIn2 = RangesKt.coerceIn((int) Math.floor(areaRect.top * height), 0, bitmap.getHeight());
        int iCoerceIn3 = RangesKt.coerceIn((int) Math.ceil(areaRect.right * width), 0, bitmap.getWidth());
        int iCoerceIn4 = RangesKt.coerceIn((int) Math.ceil(areaRect.bottom * height), 0, bitmap.getHeight());
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceIn3 - iCoerceIn, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceIn4 - iCoerceIn2, 0);
        if (iCoerceAtLeast2 <= 0 || iCoerceAtLeast3 <= 0) {
            return null;
        }
        if (iCoerceIn == 0 && iCoerceIn2 == 0 && iCoerceAtLeast2 == bitmap.getWidth() && iCoerceAtLeast3 == bitmap.getHeight()) {
            return bitmap;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Bitmap.createBitmap(bitmap, iCoerceIn, iCoerceIn2, iCoerceAtLeast2, iCoerceAtLeast3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final void R(int baseColor, int toneIndex, int pickSource, float brightness, boolean applyBrightnessMapping) {
        int iE = applyBrightnessMapping ? E(baseColor, brightness) : baseColor;
        Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3 = this.onColorPicked;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iE), Integer.valueOf(toneIndex), Integer.valueOf(pickSource));
        }
        Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Float, Unit> function5 = this.onColorPickedDetail;
        if (function5 != null) {
            function5.invoke(Integer.valueOf(baseColor), Integer.valueOf(iE), Integer.valueOf(toneIndex), Integer.valueOf(pickSource), Float.valueOf(brightness));
        }
    }

    public final void S() {
        if (this.pendingSeekBarReveal) {
            this.pendingSeekBarReveal = false;
            Function0<Unit> function0 = this.onListTonePicked;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void T(int progress) {
        Integer num = this.activeListToneColor;
        if (num != null) {
            int iIntValue = num.intValue();
            if (n0()) {
                this.lastDispatchedBrightnessProgress = progress;
                R(iIntValue, this.activeListToneIndex, 0, d0(progress), true);
            }
        }
    }

    public final int U(List<Integer> tones, int color) {
        int iB = oin.b(color);
        Iterator<Integer> it = tones.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (oin.b(it.next().intValue()) == iB) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean V() {
        return this.brightnessSeekBar.getDragging();
    }

    public final int W() {
        ViewGroup.LayoutParams layoutParams = this.brightnessSeekBar.getLayoutParams();
        int height = layoutParams != null ? layoutParams.height : 0;
        if (height <= 0) {
            height = this.brightnessSeekBar.getHeight() > 0 ? this.brightnessSeekBar.getHeight() : this.brightnessSeekBar.getMinimumHeight();
        }
        return RangesKt.coerceAtLeast(this.brightnessContainer.getPaddingTop() + this.brightnessContainer.getPaddingBottom() + height, 1);
    }

    public final void X() {
        Bitmap bitmapInvoke;
        Function1<? super Integer, Boolean> function1 = this.onToolActionRequested;
        if (function1 != null && function1.invoke(1).booleanValue()) {
            G(this, 1, null, 2, null);
            return;
        }
        Function0<Bitmap> function0 = this.eyedropperBitmapProvider;
        if (function0 == null || (bitmapInvoke = function0.invoke()) == null) {
            return;
        }
        G(this, 1, null, 2, null);
        Job job = this.toolPickJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.toolPickJob = BuildersKt__Builders_commonKt.launch$default(this.viewScope, null, null, new ColorPickerView$onEyedropperClick$1(this, bitmapInvoke, null), 3, null);
    }

    public final void Y() {
        InvertSamplingSource invertSamplingSourceInvoke;
        Function1<? super Integer, Boolean> function1 = this.onToolActionRequested;
        if (function1 != null && function1.invoke(3).booleanValue()) {
            G(this, 3, null, 2, null);
            return;
        }
        Function0<InvertSamplingSource> function0 = this.invertSamplingSourceProvider;
        if (function0 == null || (invertSamplingSourceInvoke = function0.invoke()) == null) {
            return;
        }
        G(this, 3, null, 2, null);
        Job job = this.toolPickJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.toolPickJob = BuildersKt__Builders_commonKt.launch$default(this.viewScope, null, null, new ColorPickerView$onInvertClick$1(this, invertSamplingSourceInvoke, null), 3, null);
    }

    public final void Z() {
        Function1<? super Integer, Boolean> function1 = this.onToolActionRequested;
        if (function1 != null && function1.invoke(2).booleanValue()) {
            G(this, 2, null, 2, null);
        } else {
            G(this, 2, null, 2, null);
            vn8.d().g(getContext(), -1, new HandPaintColorPickView.a() { // from class: com.oplus.aiunit.vision.ig3
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView.a
                public final void a(int i) {
                    ColorPickerView.a0(this.a, i);
                }
            });
        }
    }

    public final void b0(int color, int index) {
        this.activeListToneColor = Integer.valueOf(color);
        this.activeListToneIndex = index;
        s0(Integer.valueOf(color));
        v0(Integer.valueOf(color));
        boolean zN0 = n0();
        this.pendingSeekBarReveal = zN0;
        u0(this, zN0, false, 2, null);
        if (zN0) {
            setBrightnessSeekBarProgress(100);
        }
        R(color, index, 0, 1.0f, zN0);
    }

    public final void c0(int toolType) {
        if (toolType == 0) {
            X();
        } else if (toolType == 1) {
            Y();
        } else {
            if (toolType != 2) {
                return;
            }
            Z();
        }
    }

    public final float d0(int progress) {
        return RangesKt.coerceIn(progress, 0, 100) / 100.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (isEnabled()) {
            return super.dispatchTouchEvent(ev);
        }
        return true;
    }

    public final void e0() {
        this.toneAdapter.M(new MainColorToneListAdapter.ToolVisibility(this.toolVisibilityConfig.getShowEyedropper(), this.toolVisibilityConfig.getShowInvert() && this.invertSamplingSourceProvider != null, this.toolVisibilityConfig.getShowRainbow()));
    }

    public final void f0() {
        P();
        O();
        Job job = this.toneExtractJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.toolPickJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.onEyedropperColorResolved = null;
        vn8.d().c();
        CoroutineScopeKt.cancel$default(this.viewScope, null, 1, null);
    }

    public final int g0() {
        if (!this.brightnessSeekBarEnabled) {
            return 0;
        }
        int iW = W();
        ViewGroup.LayoutParams layoutParams = this.brightnessContainer.getLayoutParams();
        int height = layoutParams != null ? layoutParams.height : 0;
        if (this.brightnessContainer.getVisibility() != 0) {
            height = 0;
        } else if (height < 0) {
            height = this.brightnessContainer.getHeight();
        }
        return RangesKt.coerceAtLeast(iW - height, 0);
    }

    public final Integer h0(Context ctx, Bitmap bitmap) {
        return this.preferDarkEyedropper ? fso.a.e(ctx, bitmap) : fso.a.a(ctx, bitmap);
    }

    public final Pair<Float, Float> i0(int progress) {
        float fCoerceIn = RangesKt.coerceIn(progress, 0, 100) / 100.0f;
        Float fValueOf = Float.valueOf(1.0f);
        return fCoerceIn <= 0.5f ? new Pair<>(fValueOf, Float.valueOf((RangesKt.coerceIn(fCoerceIn / 0.5f, 0.0f, 1.0f) * 0.8f) + 0.2f)) : new Pair<>(Float.valueOf(1.0f - (RangesKt.coerceIn((fCoerceIn - 0.5f) / 0.5f, 0.0f, 1.0f) * 0.8f)), fValueOf);
    }

    public final int j0(List<Integer> tones, PickerState state) {
        int iU;
        Integer color = state.getColor();
        if (color != null && (iU = U(tones, color.intValue())) >= 0) {
            return iU;
        }
        int size = tones.size();
        int toneIndex = state.getToneIndex();
        if (toneIndex < 0 || toneIndex >= size) {
            return -1;
        }
        return state.getToneIndex();
    }

    public final void k0() {
        H(-2);
    }

    public final void l0(int progress) {
        this.pendingBrightnessProgress = progress;
        if (this.brightnessDispatchScheduled) {
            return;
        }
        this.brightnessDispatchScheduled = true;
        postOnAnimation(this.brightnessDispatchRunnable);
    }

    public final void m0(boolean showEyedropper, boolean showInvert, boolean showRainbow) {
        this.toolVisibilityConfig = new ToolVisibility(showEyedropper, showInvert, showRainbow);
        e0();
    }

    public final boolean n0() {
        return this.brightnessSeekBarEnabled && this.activeListToneColor != null && this.activeListToneIndex >= 0;
    }

    public final void o0(@NotNull List<Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (Intrinsics.areEqual(this.toneAdapter.y(), colors)) {
            return;
        }
        Job job = this.toneExtractJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.lastBitmapIdentity = 0;
        this.toneAdapter.N(colors);
        this.activeListToneColor = null;
        this.activeListToneIndex = -1;
        s0(null);
        v0(null);
        t0(false, false);
        Function1<? super List<Integer>, Unit> function1 = this.onTonesExtracted;
        if (function1 != null) {
            function1.invoke(colors);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        P();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041 A[PHI: r1
  0x0041: PHI (r1v1 android.graphics.Bitmap) = (r1v0 android.graphics.Bitmap), (r1v3 android.graphics.Bitmap) binds: [B:14:0x0029, B:22:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(@Nullable Bitmap bitmap) {
        Bitmap bitmap2;
        Bitmap bitmapInvoke;
        if (bitmap == null || bitmap.isRecycled()) {
            this.lastBitmapIdentity = 0;
            Job job = this.toneExtractJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.toneAdapter.N(CollectionsKt.emptyList());
            this.activeListToneColor = null;
            this.activeListToneIndex = -1;
            s0(null);
            v0(null);
            t0(false, false);
            w0(0, null);
            Function1<? super List<Integer>, Unit> function1 = this.onTonesExtracted;
            if (function1 != null) {
                function1.invoke(CollectionsKt.emptyList());
                return;
            }
            return;
        }
        int iIdentityHashCode = System.identityHashCode(bitmap);
        if (iIdentityHashCode == this.lastBitmapIdentity) {
            return;
        }
        this.lastBitmapIdentity = iIdentityHashCode;
        Job job2 = this.toneExtractJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Context applicationContext = getContext().getApplicationContext();
        if (this.onEyedropperColorResolved == null) {
            bitmap2 = bitmap;
        } else {
            Function0<Bitmap> function0 = this.eyedropperBitmapProvider;
            if (function0 != null && (bitmapInvoke = function0.invoke()) != null) {
                bitmap = bitmapInvoke.isRecycled() ? null : bitmapInvoke;
                if (bitmap == null) {
                }
            }
            bitmap2 = bitmap;
        }
        this.toneExtractJob = BuildersKt__Builders_commonKt.launch$default(this.viewScope, fw8.a.a("ColorPicker"), null, new ColorPickerView$submitSourceBitmap$1(bitmap, this, bitmap2, applicationContext, null), 2, null);
    }

    public final void s0(Integer baseColor) {
        if (baseColor == null) {
            this.brightnessSeekBar.l(-14540254, -4210753);
            return;
        }
        float[] fArr = new float[3];
        Color.colorToHSV(baseColor.intValue(), fArr);
        int iAlpha = Color.alpha(baseColor.intValue());
        this.brightnessSeekBar.m(new int[]{Color.HSVToColor(iAlpha, new float[]{fArr[0], 1.0f, 0.2f}), Color.HSVToColor(iAlpha, new float[]{fArr[0], 1.0f, 1.0f}), Color.HSVToColor(iAlpha, new float[]{fArr[0], 0.2f, 1.0f})}, new float[]{0.0f, 0.5f, 1.0f});
    }

    public final void setEyedropperBitmapProvider(@Nullable Function0<Bitmap> provider) {
        this.eyedropperBitmapProvider = provider;
    }

    public final void setEyedropperPreferDark(boolean preferDark) {
        this.preferDarkEyedropper = preferDark;
    }

    public final void setInvertSamplingSourceProvider(@Nullable Function0<InvertSamplingSource> provider) {
        this.invertSamplingSourceProvider = provider;
        e0();
    }

    public final void setOnBrightnessSeekBarVisibilityChangedListener(@Nullable Function1<? super Boolean, Unit> listener) {
        this.onBrightnessSeekBarVisibilityChanged = listener;
    }

    public final void setOnColorPickedDetailListener(@Nullable Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Float, Unit> listener) {
        this.onColorPickedDetail = listener;
    }

    public final void setOnColorPickedListener(@Nullable Function3<? super Integer, ? super Integer, ? super Integer, Unit> listener) {
        this.onColorPicked = listener;
    }

    public final void setOnEyedropperColorResolvedListener(@Nullable Function1<? super Integer, Unit> listener) {
        this.onEyedropperColorResolved = listener;
    }

    public final void setOnListTonePickedListener(@Nullable Function0<Unit> listener) {
        this.onListTonePicked = listener;
    }

    public final void setOnTonesExtractedListener(@Nullable Function1<? super List<Integer>, Unit> listener) {
        this.onTonesExtracted = listener;
    }

    public final void setOnToolActionRequestedListener(@Nullable Function1<? super Integer, Boolean> listener) {
        this.onToolActionRequested = listener;
    }

    public final void t0(boolean show, boolean animate) {
        if (this.brightnessSeekBarVisible == show) {
            if (show) {
                ValueAnimator valueAnimator = this.seekBarVisibilityAnimator;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    S();
                    return;
                }
                return;
            }
            return;
        }
        if (!show) {
            this.pendingSeekBarReveal = false;
        }
        this.brightnessSeekBarVisible = show;
        if (!animate || !isLaidOut() || !isAttachedToWindow()) {
            P();
            I(show);
            Function1<? super Boolean, Unit> function1 = this.onBrightnessSeekBarVisibilityChanged;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(show));
                return;
            }
            return;
        }
        C(show);
        Function1<? super Boolean, Unit> function12 = this.onBrightnessSeekBarVisibilityChanged;
        if (function12 != null) {
            function12.invoke(Boolean.valueOf(show));
        }
        if (show) {
            S();
        }
    }

    public final void v0(Integer baseColor) {
        this.brightnessSeekBar.setThumbBaseColor(baseColor);
    }

    public final void w0(int pickSource, Integer color) {
        if (pickSource == 1) {
            this.toneAdapter.L(0);
            return;
        }
        if (pickSource == 2) {
            this.toneAdapter.L(2);
            this.toneAdapter.B();
        } else if (pickSource != 3) {
            this.toneAdapter.L(-1);
        } else {
            this.toneAdapter.L(1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ColorPickerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        MainColorToneListAdapter mainColorToneListAdapter = new MainColorToneListAdapter(new Function2() { // from class: com.oplus.aiunit.vision.eg3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ColorPickerView.q0(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.fg3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorPickerView.r0(this.i, ((Integer) obj).intValue());
            }
        });
        this.toneAdapter = mainColorToneListAdapter;
        this.maxToneCount = 7;
        this.activeListToneIndex = -1;
        this.pendingBrightnessProgress = 100;
        this.lastDispatchedBrightnessProgress = 100;
        this.brightnessDispatchRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.gg3
            @Override // java.lang.Runnable
            public final void run() {
                ColorPickerView.M(this.i);
            }
        };
        this.toolVisibilityConfig = new ToolVisibility(true, true, true);
        setClipChildren(false);
        setClipToPadding(false);
        LayoutInflater.from(context).inflate(R$layout.watch_face_view_color_picker, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.main_colors_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.colorsRv = recyclerView;
        View viewFindViewById2 = findViewById(R$id.main_color_brightness_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.brightnessContainer = viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.main_color_brightness_seek);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ColorBrightnessSeekBarView colorBrightnessSeekBarView = (ColorBrightnessSeekBarView) viewFindViewById3;
        this.brightnessSeekBar = colorBrightnessSeekBarView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(mainColorToneListAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.addItemDecoration(new MainColorToneListSpacingDecoration(getResources().getDimensionPixelOffset(R$dimen.watch_face_main_color_tone_gap)));
        colorBrightnessSeekBarView.setMax(100);
        setBrightnessSeekBarProgress(100);
        s0(null);
        v0(null);
        colorBrightnessSeekBarView.setOnSeekChangeListener(new a());
        J(attributeSet, i);
        e0();
    }
}
