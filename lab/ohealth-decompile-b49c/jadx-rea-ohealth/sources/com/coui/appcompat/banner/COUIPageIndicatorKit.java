package com.coui.appcompat.banner;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.banner.COUIPageIndicatorKit;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.support.indicator.R$attr;
import com.support.indicator.R$dimen;
import com.support.indicator.R$drawable;
import com.support.indicator.R$id;
import com.support.indicator.R$layout;
import com.support.indicator.R$styleable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bQ\b\u0016\u0018\u0000 Æ\u00012\u00020\u0001:\u0006Ç\u0001È\u0001É\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\rJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J7\u0010)\u001a\u00020(2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020$2\u0006\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000b¢\u0006\u0004\b4\u0010\u001cJ\u001f\u00107\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0014¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b9\u0010\rJ\u0015\u0010:\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\rJ\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b;\u0010\rJ\u0015\u0010<\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\rJ\u0015\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J%\u0010C\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\rJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006¢\u0006\u0004\bG\u0010\rR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010 R\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010 R\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010 R\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010 R\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010 R\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010 R\u0016\u0010V\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010 R\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010 R\u0016\u0010^\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010_\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\fR\u0016\u0010`\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\fR\u0016\u0010a\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\fR\u0016\u0010c\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\fR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010UR\u0016\u0010e\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010UR\u0016\u0010f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010UR\u0016\u0010g\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010UR\u0016\u0010h\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010UR\u0016\u0010i\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010UR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010kR\u001c\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010nR\u0014\u0010r\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010qR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010tR\u0016\u0010x\u001a\u0004\u0018\u00010v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010 R\u0015\u0010\u0080\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u007f\u0010 R\u0016\u0010\u0082\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010 R\u0016\u0010\u0084\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010 R\u0016\u0010\u0086\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\fR\u0016\u0010\u0088\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\fR\u0016\u0010\u008a\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\fR\u0016\u0010\u008c\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\fR\u0016\u0010\u008e\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\fR\u0016\u0010\u0090\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\fR\u0016\u0010\u0092\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\fR\u0016\u0010\u0094\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\fR\u0016\u0010\u0096\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\fR\u0016\u0010\u0098\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010\fR\u0016\u0010\u009a\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\fR\u0016\u0010\u009c\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\fR\u0016\u0010\u009e\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\fR\u0016\u0010 \u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\fR\u0016\u0010¢\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010\fR\u0016\u0010¤\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b£\u0001\u0010\fR\u0016\u0010¦\u0001\u001a\u00020$8\u0002X\u0082D¢\u0006\u0007\n\u0005\b¥\u0001\u0010\fR\u0018\u0010¨\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010 R\u0018\u0010ª\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010 R\u0018\u0010¬\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010\fR\u0018\u0010®\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010\fR\u0018\u0010°\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010\fR\u0018\u0010²\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010\fR\u0018\u0010´\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b³\u0001\u0010\fR\u0018\u0010¶\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bµ\u0001\u0010\fR\u0018\u0010¸\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010\fR\u0018\u0010º\u0001\u001a\u00020s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¹\u0001\u0010tR\u0018\u0010¼\u0001\u001a\u00020s8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b»\u0001\u0010tR\u0019\u0010¿\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0019\u0010Á\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¾\u0001R\u001f\u0010Å\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0005\bb\u0010Ä\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/coui/appcompat/banner/COUIPageIndicatorKit;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "", UserInfo.SEX_FEMALE, "(I)V", "", "stroke", "Landroid/widget/ImageView;", TtmlNode.TEXT_EMPHASIS_MARK_DOT, "color", ExifInterface.LONGITUDE_EAST, "(ZLandroid/widget/ImageView;I)V", "Landroid/view/View;", "t", "(ZI)Landroid/view/View;", DBDataCollection.COUNT, "C", "r", "J", "()V", "G", "B", "D", "I", "isPortStickyPath", "K", "(IZ)V", "", "controlX", "endX", "radius", "Landroid/graphics/Path;", "v", "(IFFFZ)Landroid/graphics/Path;", "distance", "u", "(FF)V", "w", "(Z)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "H", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "setDotsCount", "setCurrentPosition", "setTraceDotColor", "setPageIndicatorDotsColor", "Lcom/coui/appcompat/banner/COUIPageIndicatorKit$e;", "onDotClickListener", "setOnDotClickListener", "(Lcom/coui/appcompat/banner/COUIPageIndicatorKit$e;)V", "positionOffset", "positionOffsetPixels", "z", "(IFI)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "state", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "dotSize", "j", "dotSpacing", "k", "dotColor", CmcdData.STREAM_TYPE_LIVE, "dotStrokeWidth", CmcdData.OBJECT_TYPE_MANIFEST, "dotCornerRadius", "n", "traceDotColor", "o", "Z", "dotIsClickable", TtmlNode.TAG_P, "dotIsStrokeStyle", "q", "dotsCount", "currentPosition", CmcdData.STREAMING_FORMAT_SS, "lastPosition", "dotStepDistance", "traceLeft", "traceRight", "finalLeft", "x", "finalRight", "tranceCutTailRight", "isAnimated", "isAnimating", "isAnimatorCanceled", "isPaused", "needSettlePositionTemp", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "indicatorDotsParent", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "indicatorDots", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "tracePaint", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "traceRect", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "traceAnimator", "Landroid/os/Handler;", "L", "Landroid/os/Handler;", "mHandler", "M", "layoutWidth", "Q", "MSG_START_TRACE_ANIMATION", "R", "MIS_POSITION", ExifInterface.LONGITUDE_WEST, "DURATION_TRACE_ANIMATION", "d0", "FLOAT_HALF", "e0", "FLOAT_ONE", "f0", "FLOAT_SQRT_2", "g0", "STICKY_DISTANCE_FACTOR", "h0", "BEZIER_OFFSET_SLOPE", "i0", "BEZIER_OFFSET_INTERCEPT", "j0", "BEZIER_OFFSET_MAX_FACTOR", "k0", "BEZIER_OFFSET_MIN_FACTOR", "l0", "DISTANCE_TURN_POINT", "m0", "BEZIER_OFFSET_X_SLOPE", "n0", "BEZIER_OFFSET_X_INTERCEPT", "o0", "BEZIER_OFFSET_X_MAX_FACTOR", "p0", "BEZIER_OFFSET_X_MIN_FACTOR", "q0", "BEZIER_OFFSET_X_SLOPE_2", "r0", "BEZIER_OFFSET_X_INTERCEPT_2", "s0", "BEZIER_OFFSET_X_MAX_FACTOR_2", "t0", "BEZIER_OFFSET_X_MIN_FACTOR_2", "u0", "mPortPosition", "v0", "mDepartPosition", "w0", "mPortControlX", "x0", "mPortEndX", "y0", "mDepartControlX", "z0", "mDepartEndX", "A0", "mOffset", "B0", "mOffsetX", "C0", "mOffsetY", "D0", "mPortRect", "E0", "mDepartRect", "F0", "Landroid/graphics/Path;", "mPortStickyPath", "G0", "mDepartStickyPath", "H0", "Lkotlin/Lazy;", "()Z", "isSelfLayoutRtl", "I0", "c", "d", "e", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public class COUIPageIndicatorKit extends FrameLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean isAnimating;

    /* renamed from: A0, reason: from kotlin metadata */
    public float mOffset;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isAnimatorCanceled;

    /* renamed from: B0, reason: from kotlin metadata */
    public float mOffsetX;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isPaused;

    /* renamed from: C0, reason: from kotlin metadata */
    public float mOffsetY;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean needSettlePositionTemp;

    /* renamed from: D0, reason: from kotlin metadata */
    @NotNull
    public RectF mPortRect;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout indicatorDotsParent;

    /* renamed from: E0, reason: from kotlin metadata */
    @NotNull
    public RectF mDepartRect;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public final ArrayList<ImageView> indicatorDots;

    /* renamed from: F0, reason: from kotlin metadata */
    @NotNull
    public Path mPortStickyPath;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Paint tracePaint;

    /* renamed from: G0, reason: from kotlin metadata */
    @NotNull
    public Path mDepartStickyPath;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final RectF traceRect;

    /* renamed from: H0, reason: from kotlin metadata */
    @NotNull
    public final Lazy isSelfLayoutRtl;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public final ValueAnimator traceAnimator;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Handler mHandler;

    /* renamed from: M, reason: from kotlin metadata */
    public int layoutWidth;

    /* renamed from: Q, reason: from kotlin metadata */
    public final int MSG_START_TRACE_ANIMATION;

    /* renamed from: R, reason: from kotlin metadata */
    public final int MIS_POSITION;

    /* renamed from: W, reason: from kotlin metadata */
    public final int DURATION_TRACE_ANIMATION;

    /* renamed from: d0, reason: from kotlin metadata */
    public final float FLOAT_HALF;

    /* renamed from: e0, reason: from kotlin metadata */
    public final float FLOAT_ONE;

    /* renamed from: f0, reason: from kotlin metadata */
    public final float FLOAT_SQRT_2;

    /* renamed from: g0, reason: from kotlin metadata */
    public final float STICKY_DISTANCE_FACTOR;

    /* renamed from: h0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_SLOPE;

    /* renamed from: i, reason: from kotlin metadata */
    public int dotSize;

    /* renamed from: i0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_INTERCEPT;

    /* renamed from: j, reason: from kotlin metadata */
    public int dotSpacing;

    /* renamed from: j0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_MAX_FACTOR;

    /* renamed from: k, reason: from kotlin metadata */
    public int dotColor;

    /* renamed from: k0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_MIN_FACTOR;

    /* renamed from: l, reason: from kotlin metadata */
    public int dotStrokeWidth;

    /* renamed from: l0, reason: from kotlin metadata */
    public final float DISTANCE_TURN_POINT;

    /* renamed from: m, reason: from kotlin metadata */
    public int dotCornerRadius;

    /* renamed from: m0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_SLOPE;

    /* renamed from: n, reason: from kotlin metadata */
    public int traceDotColor;

    /* renamed from: n0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_INTERCEPT;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean dotIsClickable;

    /* renamed from: o0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_MAX_FACTOR;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean dotIsStrokeStyle;

    /* renamed from: p0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_MIN_FACTOR;

    /* renamed from: q, reason: from kotlin metadata */
    public int dotsCount;

    /* renamed from: q0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_SLOPE_2;

    /* renamed from: r, reason: from kotlin metadata */
    public int currentPosition;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public final float BEZIER_OFFSET_X_INTERCEPT_2;

    /* renamed from: s, reason: from kotlin metadata */
    public int lastPosition;

    /* renamed from: s0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_MAX_FACTOR_2;

    /* renamed from: t, reason: from kotlin metadata */
    public int dotStepDistance;

    /* renamed from: t0, reason: from kotlin metadata */
    public final float BEZIER_OFFSET_X_MIN_FACTOR_2;

    /* renamed from: u, reason: from kotlin metadata */
    public float traceLeft;

    /* renamed from: u0, reason: from kotlin metadata */
    public int mPortPosition;

    /* renamed from: v, reason: from kotlin metadata */
    public float traceRight;

    /* renamed from: v0, reason: from kotlin metadata */
    public int mDepartPosition;

    /* renamed from: w, reason: from kotlin metadata */
    public float finalLeft;

    /* renamed from: w0, reason: from kotlin metadata */
    public float mPortControlX;

    /* renamed from: x, reason: from kotlin metadata */
    public float finalRight;

    /* renamed from: x0, reason: from kotlin metadata */
    public float mPortEndX;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean tranceCutTailRight;

    /* renamed from: y0, reason: from kotlin metadata */
    public float mDepartControlX;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isAnimated;

    /* renamed from: z0, reason: from kotlin metadata */
    public float mDepartEndX;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/coui/appcompat/banner/COUIPageIndicatorKit$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationStart", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            if (!COUIPageIndicatorKit.this.isAnimatorCanceled) {
                COUIPageIndicatorKit.this.traceRect.right = COUIPageIndicatorKit.this.traceRect.left + COUIPageIndicatorKit.this.dotSize;
                COUIPageIndicatorKit.this.needSettlePositionTemp = false;
                COUIPageIndicatorKit.this.isAnimated = true;
                COUIPageIndicatorKit.this.invalidate();
            }
            COUIPageIndicatorKit.this.isAnimating = false;
            COUIPageIndicatorKit cOUIPageIndicatorKit = COUIPageIndicatorKit.this;
            cOUIPageIndicatorKit.currentPosition = cOUIPageIndicatorKit.lastPosition;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationStart(animation);
            COUIPageIndicatorKit.this.isAnimatorCanceled = false;
            COUIPageIndicatorKit cOUIPageIndicatorKit = COUIPageIndicatorKit.this;
            cOUIPageIndicatorKit.traceLeft = cOUIPageIndicatorKit.traceRect.left;
            COUIPageIndicatorKit cOUIPageIndicatorKit2 = COUIPageIndicatorKit.this;
            cOUIPageIndicatorKit2.traceRight = cOUIPageIndicatorKit2.traceRect.right;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/coui/appcompat/banner/COUIPageIndicatorKit$b", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            COUIPageIndicatorKit.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            COUIPageIndicatorKit cOUIPageIndicatorKit = COUIPageIndicatorKit.this;
            cOUIPageIndicatorKit.F(cOUIPageIndicatorKit.currentPosition);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/coui/appcompat/banner/COUIPageIndicatorKit$e;", "", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface e {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIPageIndicatorKit(@NotNull Context context, @NotNull AttributeSet attrs) {
        this(context, attrs, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    public static final void c(COUIPageIndicatorKit this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (this$0.isAnimatorCanceled) {
            return;
        }
        float f = this$0.traceLeft;
        float f2 = f - this$0.finalLeft;
        float f3 = this$0.traceRight;
        float f4 = f3 - this$0.finalRight;
        float f5 = f - (f2 * fFloatValue);
        RectF rectF = this$0.traceRect;
        float f6 = rectF.right;
        int i = this$0.dotSize;
        if (f5 > f6 - i) {
            f5 = f6 - i;
        }
        float f7 = f3 - (f4 * fFloatValue);
        if (f7 < rectF.left + i) {
            f7 = f + i;
        }
        if (this$0.needSettlePositionTemp) {
            rectF.left = f5;
            rectF.right = f7;
        } else if (this$0.tranceCutTailRight) {
            rectF.right = f7;
        } else {
            rectF.left = f5;
        }
        if (this$0.tranceCutTailRight) {
            this$0.mDepartControlX = rectF.right - (i * this$0.FLOAT_HALF);
        } else {
            this$0.mDepartControlX = rectF.left + (i * this$0.FLOAT_HALF);
        }
        float f8 = this$0.mDepartRect.left;
        float f9 = this$0.FLOAT_HALF;
        float f10 = f8 + (i * f9);
        this$0.mDepartEndX = f10;
        this$0.mDepartStickyPath = this$0.v(this$0.mDepartPosition, this$0.mDepartControlX, f10, i * f9, false);
        this$0.invalidate();
    }

    public static final void s(COUIPageIndicatorKit this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    public final void A(int position) {
        if (this.lastPosition != position) {
            if (this.isAnimated) {
                this.isAnimated = false;
            }
            this.tranceCutTailRight = !x() ? this.lastPosition <= position : this.lastPosition > position;
            I(position);
            this.mDepartPosition = position;
            K(position, false);
            if (this.lastPosition != position) {
                if (this.mHandler.hasMessages(this.MSG_START_TRACE_ANIMATION)) {
                    this.mHandler.removeMessages(this.MSG_START_TRACE_ANIMATION);
                }
                H();
                if ((position == this.indicatorDotsParent.getChildCount() - 1 && this.lastPosition == 0) || (position == 0 && this.lastPosition == this.indicatorDotsParent.getChildCount() - 1)) {
                    ValueAnimator valueAnimator = this.traceAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0L);
                    }
                } else {
                    ValueAnimator valueAnimator2 = this.traceAnimator;
                    if (valueAnimator2 != null) {
                        valueAnimator2.setDuration(240L);
                    }
                }
                this.mHandler.sendEmptyMessageDelayed(this.MSG_START_TRACE_ANIMATION, 100L);
            }
            this.lastPosition = position;
        }
    }

    public final void B() {
        this.isPaused = true;
    }

    public final void C(int count) {
        for (int i = 0; i < count; i++) {
            this.indicatorDotsParent.removeViewAt(r1.getChildCount() - 1);
            ArrayList<ImageView> arrayList = this.indicatorDots;
            Intrinsics.checkNotNull(arrayList);
            arrayList.remove(this.indicatorDots.size() - 1);
        }
    }

    public final void D() {
        this.isPaused = false;
    }

    public final void E(boolean stroke, ImageView dot, int color) {
        Drawable background = dot.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        if (stroke) {
            gradientDrawable.setStroke(this.dotStrokeWidth, color);
        } else {
            gradientDrawable.setColor(color);
        }
        gradientDrawable.setCornerRadius(this.dotCornerRadius);
    }

    public final void F(int position) {
        I(this.currentPosition);
        RectF rectF = this.traceRect;
        rectF.left = this.finalLeft;
        rectF.right = this.finalRight;
        invalidate();
    }

    public final void G() {
        if (this.traceAnimator == null) {
            return;
        }
        H();
        this.traceAnimator.start();
    }

    public final void H() {
        if (!this.isAnimatorCanceled) {
            this.isAnimatorCanceled = true;
        }
        ValueAnimator valueAnimator = this.traceAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.traceAnimator.end();
    }

    public final void I(int position) {
        if (x()) {
            float f = this.layoutWidth - (this.dotSpacing + (position * this.dotStepDistance));
            this.finalRight = f;
            this.finalLeft = f - this.dotSize;
        } else {
            int i = this.dotSpacing;
            int i2 = this.dotSize;
            float f2 = i + i2 + (position * this.dotStepDistance);
            this.finalRight = f2;
            this.finalLeft = f2 - i2;
        }
    }

    public final void J() {
        int i = this.dotsCount;
        if (i < 1) {
            return;
        }
        this.layoutWidth = this.dotStepDistance * i;
        requestLayout();
    }

    public final void K(int position, boolean isPortStickyPath) {
        if (isPortStickyPath) {
            RectF rectF = this.mPortRect;
            rectF.top = 0.0f;
            rectF.bottom = this.dotSize;
            if (x()) {
                this.mPortRect.right = this.layoutWidth - (this.dotSpacing + (position * this.dotStepDistance));
            } else {
                this.mPortRect.right = this.dotSpacing + this.dotSize + (position * this.dotStepDistance);
            }
            RectF rectF2 = this.mPortRect;
            rectF2.left = rectF2.right - this.dotSize;
            return;
        }
        RectF rectF3 = this.mDepartRect;
        rectF3.top = 0.0f;
        rectF3.bottom = this.dotSize;
        if (x()) {
            this.mDepartRect.right = this.layoutWidth - (this.dotSpacing + (position * this.dotStepDistance));
        } else {
            this.mDepartRect.right = this.dotSpacing + this.dotSize + (position * this.dotStepDistance);
        }
        RectF rectF4 = this.mDepartRect;
        rectF4.left = rectF4.right - this.dotSize;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        RectF rectF = this.traceRect;
        int i = this.dotCornerRadius;
        canvas.drawRoundRect(rectF, i, i, this.tracePaint);
        RectF rectF2 = this.mPortRect;
        int i2 = this.dotCornerRadius;
        canvas.drawRoundRect(rectF2, i2, i2, this.tracePaint);
        canvas.drawPath(this.mPortStickyPath, this.tracePaint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(this.layoutWidth, this.dotSize);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(int count) {
        for (final int i = 0; i < count; i++) {
            View viewT = t(this.dotIsStrokeStyle, this.dotColor);
            if (this.dotIsClickable) {
                viewT.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fe2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        COUIPageIndicatorKit.s(this.i, i, view);
                    }
                });
            }
            ArrayList<ImageView> arrayList = this.indicatorDots;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(viewT.findViewById(R$id.page_indicator_dot));
            this.indicatorDotsParent.addView(viewT);
        }
    }

    public final void setCurrentPosition(int position) {
        this.currentPosition = position;
        this.lastPosition = position;
        F(position);
    }

    public final void setDotsCount(int count) {
        int i = this.dotsCount;
        if (i > 0) {
            C(i);
        }
        this.dotsCount = count;
        J();
        r(count);
    }

    public final void setOnDotClickListener(@NotNull e onDotClickListener) {
        Intrinsics.checkNotNullParameter(onDotClickListener, "onDotClickListener");
    }

    public final void setPageIndicatorDotsColor(int color) {
        this.dotColor = color;
        ArrayList<ImageView> arrayList = this.indicatorDots;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<ImageView> it = this.indicatorDots.iterator();
        while (it.hasNext()) {
            ImageView dot = it.next();
            boolean z = this.dotIsStrokeStyle;
            Intrinsics.checkNotNullExpressionValue(dot, "dot");
            E(z, dot, color);
        }
    }

    public final void setTraceDotColor(int color) {
        this.traceDotColor = color;
        this.tracePaint.setColor(color);
    }

    public final View t(boolean stroke, int color) {
        View dot = LayoutInflater.from(getContext()).inflate(R$layout.coui_page_indicator_dot_layout, (ViewGroup) this, false);
        ImageView dotView = (ImageView) dot.findViewById(R$id.page_indicator_dot);
        dotView.setBackground(getContext().getResources().getDrawable(stroke ? R$drawable.coui_page_indicator_dot_stroke : R$drawable.coui_page_indicator_dot));
        ViewGroup.LayoutParams layoutParams = dotView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = this.dotSize;
        layoutParams2.height = i;
        layoutParams2.width = i;
        dotView.setLayoutParams(layoutParams2);
        int i2 = this.dotSpacing;
        layoutParams2.setMargins(i2, 0, i2, 0);
        Intrinsics.checkNotNullExpressionValue(dotView, "dotView");
        E(stroke, dotView, color);
        Intrinsics.checkNotNullExpressionValue(dot, "dot");
        return dot;
    }

    public final void u(float distance, float radius) {
        this.mOffset = Math.max(Math.min((this.BEZIER_OFFSET_SLOPE * distance) + (this.BEZIER_OFFSET_INTERCEPT * radius), this.BEZIER_OFFSET_MAX_FACTOR * radius), this.BEZIER_OFFSET_MIN_FACTOR * radius);
        float f = this.BEZIER_OFFSET_X_MAX_FACTOR;
        this.mOffsetX = f * radius;
        this.mOffsetY = 0.0f;
        if (distance < this.DISTANCE_TURN_POINT * radius) {
            this.mOffsetX = Math.max(Math.min((this.BEZIER_OFFSET_X_SLOPE_2 * distance) + (this.BEZIER_OFFSET_X_INTERCEPT_2 * radius), this.BEZIER_OFFSET_X_MAX_FACTOR_2 * radius), this.BEZIER_OFFSET_X_MIN_FACTOR_2);
            this.mOffsetY = (float) Math.sqrt(Math.pow(radius, 2.0d) - Math.pow(this.mOffsetX, 2.0d));
        } else {
            float fMax = Math.max(Math.min((this.BEZIER_OFFSET_X_SLOPE * distance) + (this.BEZIER_OFFSET_X_INTERCEPT * radius), f * radius), this.BEZIER_OFFSET_X_MIN_FACTOR * radius);
            this.mOffsetX = fMax;
            float f2 = 2;
            this.mOffsetY = ((distance - (fMax * f2)) * radius) / ((this.FLOAT_SQRT_2 * distance) - (f2 * radius));
        }
    }

    public final Path v(int position, float controlX, float endX, float radius, boolean isPortStickyPath) {
        Path path = isPortStickyPath ? this.mPortStickyPath : this.mDepartStickyPath;
        path.reset();
        float fAbs = Math.abs(controlX - endX);
        if (fAbs >= this.STICKY_DISTANCE_FACTOR * radius || position == this.MIS_POSITION) {
            w(isPortStickyPath);
            return path;
        }
        u(fAbs, radius);
        float f = this.FLOAT_HALF;
        float f2 = this.FLOAT_SQRT_2;
        float f3 = f * f2 * radius;
        float f4 = f * f2 * radius;
        if (controlX > endX) {
            this.mOffsetX = -this.mOffsetX;
            f3 = -f3;
        }
        if (fAbs < this.DISTANCE_TURN_POINT * radius) {
            path.moveTo(this.mOffsetX + controlX, this.mOffsetY + radius);
            float f5 = controlX + endX;
            path.quadTo(this.FLOAT_HALF * f5, this.mOffset + radius, endX - this.mOffsetX, this.mOffsetY + radius);
            path.lineTo(endX - this.mOffsetX, radius - this.mOffsetY);
            path.quadTo(f5 * this.FLOAT_HALF, radius - this.mOffset, this.mOffsetX + controlX, radius - this.mOffsetY);
            path.lineTo(controlX + this.mOffsetX, radius + this.mOffsetY);
            return path;
        }
        float f6 = controlX + f3;
        float f7 = radius + f4;
        path.moveTo(f6, f7);
        path.lineTo(this.mOffsetX + controlX, this.mOffsetY + radius);
        float f8 = controlX + endX;
        path.quadTo(this.FLOAT_HALF * f8, this.mOffset + radius, endX - this.mOffsetX, this.mOffsetY + radius);
        float f9 = endX - f3;
        path.lineTo(f9, f7);
        float f10 = radius - f4;
        path.lineTo(f9, f10);
        path.lineTo(endX - this.mOffsetX, radius - this.mOffsetY);
        path.quadTo(f8 * this.FLOAT_HALF, radius - this.mOffset, controlX + this.mOffsetX, radius - this.mOffsetY);
        path.lineTo(f6, f10);
        path.lineTo(f6, f7);
        return path;
    }

    public final void w(boolean isPortStickyPath) {
        if (isPortStickyPath) {
            this.mPortPosition = this.MIS_POSITION;
            this.mPortRect.setEmpty();
            this.mPortStickyPath.reset();
        } else {
            this.mDepartPosition = this.MIS_POSITION;
            this.mDepartRect.setEmpty();
            this.mDepartStickyPath.reset();
        }
    }

    public final boolean x() {
        return ((Boolean) this.isSelfLayoutRtl.getValue()).booleanValue();
    }

    public final void y(int state) {
        if (state != 1) {
            if (state != 2) {
                return;
            }
            D();
        } else {
            B();
            w(false);
            if (this.isAnimated) {
                this.isAnimated = false;
            }
        }
    }

    public final void z(int position, float positionOffset, int positionOffsetPixels) {
        int i;
        boolean zX = x();
        boolean z = zX == (this.currentPosition > position);
        if (z) {
            if (position == this.indicatorDotsParent.getChildCount() - 1 && this.currentPosition == this.indicatorDotsParent.getChildCount() - 1 && !zX) {
                int i2 = this.dotSpacing;
                int i3 = this.dotSize;
                float f = i2 + i3 + (this.dotStepDistance * position);
                RectF rectF = this.traceRect;
                rectF.right = f;
                rectF.left = f - i3;
            } else if (position != this.indicatorDotsParent.getChildCount() - 1 || (i = this.currentPosition) != 0 || positionOffset == 0.0f || zX) {
                if (zX) {
                    this.mPortPosition = position;
                    this.traceRect.right = this.layoutWidth - ((this.dotSpacing + (position * r4)) + (this.dotStepDistance * positionOffset));
                } else {
                    this.mPortPosition = position + 1;
                    this.traceRect.right = this.dotSpacing + this.dotSize + (position * r3) + (this.dotStepDistance * positionOffset);
                }
                if (this.isPaused) {
                    if (this.isAnimating || !this.isAnimated) {
                        RectF rectF2 = this.traceRect;
                        float f2 = rectF2.right;
                        float f3 = f2 - rectF2.left;
                        int i4 = this.dotSize;
                        if (f3 < i4) {
                            rectF2.left = f2 - i4;
                        }
                    } else {
                        RectF rectF3 = this.traceRect;
                        rectF3.left = rectF3.right - this.dotSize;
                    }
                } else if (this.isAnimated) {
                    RectF rectF4 = this.traceRect;
                    rectF4.left = rectF4.right - this.dotSize;
                } else {
                    RectF rectF5 = this.traceRect;
                    float f4 = rectF5.right;
                    float f5 = f4 - rectF5.left;
                    int i5 = this.dotSize;
                    if (f5 < i5) {
                        rectF5.left = f4 - i5;
                    }
                }
            } else {
                int i6 = this.dotSpacing;
                int i7 = this.dotSize;
                float f6 = i6 + i7 + (i * this.dotStepDistance);
                RectF rectF6 = this.traceRect;
                rectF6.right = f6;
                rectF6.left = f6 - i7;
            }
        } else if (position == this.indicatorDotsParent.getChildCount() - 1 && this.currentPosition == this.indicatorDotsParent.getChildCount() - 1 && zX) {
            float width = getWidth() - (this.dotSpacing + (this.dotStepDistance * position));
            RectF rectF7 = this.traceRect;
            rectF7.right = width;
            rectF7.left = width - this.dotSize;
        } else if (position == this.indicatorDotsParent.getChildCount() - 1 && this.currentPosition == 0 && positionOffset != 0.0f && zX) {
            float width2 = getWidth() - (this.dotSpacing + (this.currentPosition * this.dotStepDistance));
            RectF rectF8 = this.traceRect;
            rectF8.right = width2;
            rectF8.left = width2 - this.dotSize;
        } else {
            if (zX) {
                this.mPortPosition = position + 1;
                this.traceRect.left = ((this.layoutWidth - (this.dotStepDistance * (position + positionOffset))) - this.dotSpacing) - this.dotSize;
            } else {
                this.mPortPosition = position;
                this.traceRect.left = this.dotSpacing + (this.dotStepDistance * (position + positionOffset));
            }
            if (this.isPaused) {
                if (this.isAnimating || !this.isAnimated) {
                    RectF rectF9 = this.traceRect;
                    float f7 = rectF9.right;
                    float f8 = rectF9.left;
                    float f9 = f7 - f8;
                    int i8 = this.dotSize;
                    if (f9 < i8) {
                        rectF9.right = f8 + i8;
                    }
                } else {
                    RectF rectF10 = this.traceRect;
                    rectF10.right = rectF10.left + this.dotSize;
                }
            } else if (this.isAnimated) {
                RectF rectF11 = this.traceRect;
                rectF11.right = rectF11.left + this.dotSize;
            } else {
                RectF rectF12 = this.traceRect;
                float f10 = rectF12.right;
                float f11 = rectF12.left;
                float f12 = f10 - f11;
                int i9 = this.dotSize;
                if (f12 < i9) {
                    rectF12.right = f11 + i9;
                }
            }
        }
        if (this.traceRect.right > this.dotSpacing + this.dotSize + ((this.indicatorDotsParent.getChildCount() - 1) * this.dotStepDistance)) {
            this.traceRect.right = this.dotSpacing + this.dotSize + ((this.indicatorDotsParent.getChildCount() - 1) * this.dotStepDistance);
        }
        RectF rectF13 = this.traceRect;
        float f13 = rectF13.left;
        this.traceLeft = f13;
        float f14 = rectF13.right;
        this.traceRight = f14;
        this.mPortControlX = z ? f14 - (this.dotSize * this.FLOAT_HALF) : (this.dotSize * this.FLOAT_HALF) + f13;
        K(this.mPortPosition, true);
        float f15 = this.mPortRect.left;
        int i10 = this.dotSize;
        float f16 = this.FLOAT_HALF;
        float f17 = f15 + (i10 * f16);
        this.mPortEndX = f17;
        this.mPortStickyPath = v(this.mPortPosition, this.mPortControlX, f17, i10 * f16, true);
        if (positionOffset == 0.0f) {
            this.currentPosition = position;
            w(true);
        }
        invalidate();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/coui/appcompat/banner/COUIPageIndicatorKit$d;", "Landroid/os/Handler;", "Lcom/coui/appcompat/banner/COUIPageIndicatorKit;", "obj", "Landroid/os/Looper;", "looper", "<init>", "(Lcom/coui/appcompat/banner/COUIPageIndicatorKit;Landroid/os/Looper;)V", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "Ljava/lang/ref/WeakReference;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/ref/WeakReference;", "ref", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d extends Handler {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<COUIPageIndicatorKit> ref;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull COUIPageIndicatorKit obj, @NotNull Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(obj, "obj");
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.ref = new WeakReference<>(obj);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            COUIPageIndicatorKit cOUIPageIndicatorKit;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 17 && (cOUIPageIndicatorKit = this.ref.get()) != null) {
                cOUIPageIndicatorKit.G();
            }
            super.handleMessage(msg);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ d(COUIPageIndicatorKit cOUIPageIndicatorKit, Looper looper, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                looper = Looper.getMainLooper();
                Intrinsics.checkNotNullExpressionValue(looper, "getMainLooper()");
            }
            this(cOUIPageIndicatorKit, looper);
        }
    }

    public /* synthetic */ COUIPageIndicatorKit(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? R$attr.couiPageIndicatorStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public COUIPageIndicatorKit(@NotNull Context context, @NotNull AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        RectF rectF = new RectF();
        this.traceRect = rectF;
        this.MSG_START_TRACE_ANIMATION = 17;
        this.MIS_POSITION = -1;
        this.DURATION_TRACE_ANIMATION = 300;
        this.FLOAT_HALF = 0.5f;
        this.FLOAT_ONE = 1.0f;
        float fSqrt = (float) Math.sqrt(2.0d);
        this.FLOAT_SQRT_2 = fSqrt;
        this.STICKY_DISTANCE_FACTOR = 2.95f;
        this.BEZIER_OFFSET_SLOPE = -1.0f;
        this.BEZIER_OFFSET_INTERCEPT = 3.0f;
        this.BEZIER_OFFSET_MAX_FACTOR = 1.0f;
        this.DISTANCE_TURN_POINT = 2.8f;
        this.BEZIER_OFFSET_X_SLOPE = 7.5f - (2.5f * fSqrt);
        this.BEZIER_OFFSET_X_INTERCEPT = (7.5f * fSqrt) - 21;
        this.BEZIER_OFFSET_X_MAX_FACTOR = 1.5f;
        this.BEZIER_OFFSET_X_MIN_FACTOR = fSqrt * 0.5f;
        this.BEZIER_OFFSET_X_SLOPE_2 = 0.625f * fSqrt;
        this.BEZIER_OFFSET_X_INTERCEPT_2 = (-1.25f) * fSqrt;
        this.BEZIER_OFFSET_X_MAX_FACTOR_2 = fSqrt * 0.5f;
        this.mPortRect = new RectF();
        this.mDepartRect = new RectF();
        this.mPortStickyPath = new Path();
        this.mDepartStickyPath = new Path();
        this.isSelfLayoutRtl = LazyKt.lazy(new Function0<Boolean>() { // from class: com.coui.appcompat.banner.COUIPageIndicatorKit$isSelfLayoutRtl$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.getLayoutDirection() == 1);
            }
        });
        this.indicatorDots = new ArrayList<>();
        this.dotSize = context.getResources().getDimensionPixelSize(R$dimen.coui_page_indicator_dot_size);
        this.dotSpacing = context.getResources().getDimensionPixelSize(R$dimen.coui_page_indicator_dot_spacing);
        this.dotColor = 0;
        this.traceDotColor = 0;
        this.dotIsStrokeStyle = false;
        this.dotCornerRadius = this.dotSize / 2;
        this.dotIsClickable = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.COUIPageIndicator, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…Indicator,defStyleAttr,0)");
        this.traceDotColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_traceDotColor, this.traceDotColor);
        this.dotColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_dotColor, this.dotColor);
        this.dotSize = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSize, this.dotSize);
        this.dotSpacing = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSpacing, this.dotSpacing);
        this.dotCornerRadius = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotCornerRadius, this.dotSize / 2);
        this.dotIsClickable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPageIndicator_dotClickable, this.dotIsClickable);
        this.dotIsStrokeStyle = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPageIndicator_dotIsStrokeStyle, this.dotIsStrokeStyle);
        this.dotStrokeWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotStrokeWidth, this.dotStrokeWidth);
        typedArrayObtainStyledAttributes.recycle();
        rectF.top = 0.0f;
        rectF.bottom = this.dotSize;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.traceAnimator = valueAnimatorOfFloat;
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ge2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIPageIndicatorKit.c(this.i, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        Paint paint = new Paint(1);
        this.tracePaint = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.traceDotColor);
        this.dotStepDistance = this.dotSize + (this.dotSpacing * 2);
        this.mHandler = new d(this, null, 2, 0 == true ? 1 : 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.indicatorDotsParent = linearLayout;
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        addView(linearLayout);
        getViewTreeObserver().addOnGlobalLayoutListener(new b());
    }
}
