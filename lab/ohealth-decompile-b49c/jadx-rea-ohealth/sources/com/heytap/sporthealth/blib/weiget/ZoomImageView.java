package com.heytap.sporthealth.blib.weiget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.weiget.ZoomImageView;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u00022\u00020\u0003:\b»\u0001¼\u0001½\u0001¾\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010#\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000e2\b\b\u0002\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0010J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u0010J\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0010J\u000f\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b.\u0010\u0010J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010\u0010J\u0015\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u000e2\u0006\u00101\u001a\u000200¢\u0006\u0004\b4\u00103J\u001f\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001505¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0015H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0015H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020\u0015H\u0016¢\u0006\u0004\b;\u00109J\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u0003H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u0003H\u0016¢\u0006\u0004\b?\u0010>J'\u0010B\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u0015¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bG\u0010\u001eJ\r\u0010H\u001a\u00020\u000e¢\u0006\u0004\bH\u0010\u0010J\u0017\u0010J\u001a\u00020\u000e2\b\b\u0002\u0010I\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010'J/\u0010O\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\b2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u000e2\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\u000e2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bU\u0010TJ\u0019\u0010X\u001a\u00020\u000e2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ1\u0010Z\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010I\u001a\u00020\u0012H\u0007¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\\H\u0014¢\u0006\u0004\b^\u0010_J\u0019\u0010b\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u00122\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bd\u0010cJ\u000f\u0010e\u001a\u00020\u000eH\u0016¢\u0006\u0004\be\u0010\u0010J\u0017\u0010g\u001a\u00020\u000e2\b\u0010f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u000eH\u0014¢\u0006\u0004\bi\u0010\u0010J\u000f\u0010j\u001a\u00020\u000eH\u0014¢\u0006\u0004\bj\u0010\u0010R\u0016\u0010l\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010\u0013R\u0016\u0010n\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010\u0013R\u0016\u0010p\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010\u0013R\u0016\u0010q\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0013R\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010x\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R§\u0001\u0010\u009a\u0001\u001a\u0080\u0001\u0012\u0015\u0012\u00130\u0015¢\u0006\u000e\b\u0091\u0001\u0012\t\b\u0092\u0001\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u00130\u0015¢\u0006\u000e\b\u0091\u0001\u0012\t\b\u0092\u0001\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u00130\u0015¢\u0006\u000e\b\u0091\u0001\u0012\t\b\u0092\u0001\u0012\u0004\b\b(\u0018\u0012\u0016\u0012\u00140\b¢\u0006\u000f\b\u0091\u0001\u0012\n\b\u0092\u0001\u0012\u0005\b\b(\u0093\u0001\u0012\u0016\u0012\u00140\b¢\u0006\u000f\b\u0091\u0001\u0012\n\b\u0092\u0001\u0012\u0005\b\b(\u0094\u0001\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b#\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001Ra\u0010£\u0001\u001a:\u0012\u0015\u0012\u00130\u0015¢\u0006\u000e\b\u0091\u0001\u0012\t\b\u0092\u0001\u0012\u0004\b\b(&\u0012\u0016\u0012\u00140\u0015¢\u0006\u000f\b\u0091\u0001\u0012\n\b\u0092\u0001\u0012\u0005\b\b(\u009c\u0001\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u009b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u0002000¤\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010§\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010©\u0001R\u001d\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010¥\u0001R\u0017\u0010¬\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u0013R\u0017\u0010\u00ad\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010\u0013R\u0018\u0010¯\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b®\u0001\u0010\u0013R\u0016\u0010°\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010§\u0001R\u0018\u0010²\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b±\u0001\u0010\u0013R\u0017\u0010³\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0013R\u0017\u0010¶\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010µ\u0001R\u0016\u0010¸\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u00109R\u0016\u0010º\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u00109¨\u0006¿\u0001"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ZoomImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/heytap/sporthealth/blib/weiget/MimicTarget;", "Lcom/heytap/sporthealth/blib/weiget/MimicFollower;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "L", "(Landroid/util/AttributeSet;)I", "", "M", "()V", "K", "", UserInfo.SEX_FEMALE, "()Z", "", "scale", "tx", "ty", "H", "(FFF)Z", "Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;", "strategy", "D", "(Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;)V", "targetScale", "targetTx", "targetTy", "effectiveMaxScale", "u", "(FFFLcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;F)V", "fire", "x", "(Z)V", "J", "Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;F)Lcom/heytap/sporthealth/blib/weiget/ScaleClampResult;", "cancelAllAnimations", "G", "z", "R", "Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$OnTransformChangedListener;", CmcdData.STREAM_TYPE_LIVE, "addOnTransformChangedListener", "(Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$OnTransformChangedListener;)V", "removeOnTransformChangedListener", "Lkotlin/Triple;", "getTransform", "()Lkotlin/Triple;", "getMimicScale", "()F", "getMimicTranslateX", "getMimicTranslateY", "follower", "c", "(Lcom/heytap/sporthealth/blib/weiget/MimicFollower;)V", "b", "translateX", "translateY", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFF)V", "factor", "setMaxScaleFactor", "(F)V", "setClampStrategy", "B", "animate", "P", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Bitmap;", "bm", "setImageBitmapAndCenter", "(Landroid/graphics/Bitmap;)V", "setImageBitmap", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", UserInfo.SEX_OTHER, "(FFFZ)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "computeScroll", "anchor", "setAnchor", "(Lcom/heytap/sporthealth/blib/weiget/MimicTarget;)V", "onAttachedToWindow", "onDetachedFromWindow", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mScale", "j", "mTranslateX", "k", "mTranslateY", "maxScaleFactor", "Lcom/heytap/sporthealth/blib/weiget/CoverLimitClampStrategy;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sporthealth/blib/weiget/CoverLimitClampStrategy;", "defaultCoverStrategy", "n", "Lcom/heytap/sporthealth/blib/weiget/TransformClampStrategy;", "clampStrategy", "Landroid/graphics/Matrix;", "o", "Landroid/graphics/Matrix;", "mMatrix", "Landroid/view/ScaleGestureDetector;", TtmlNode.TAG_P, "Landroid/view/ScaleGestureDetector;", "mScaleDetector", "Landroid/view/GestureDetector;", "q", "Landroid/view/GestureDetector;", "mGestureDetector", "Landroid/widget/OverScroller;", "r", "Landroid/widget/OverScroller;", "mScroller", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/Boolean;", "pendingShowAsCenterCrop", "Landroid/animation/ValueAnimator;", "t", "Landroid/animation/ValueAnimator;", "valueAnimator", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "viewW", "viewH", "Lkotlin/jvm/functions/Function5;", "getOnTransformChanged", "()Lkotlin/jvm/functions/Function5;", "setOnTransformChanged", "(Lkotlin/jvm/functions/Function5;)V", "onTransformChanged", "Lkotlin/Function2;", "y", "v", "Lkotlin/jvm/functions/Function2;", "getOnTap", "()Lkotlin/jvm/functions/Function2;", "setOnTap", "(Lkotlin/jvm/functions/Function2;)V", "onTap", "", "Ljava/util/List;", "transformListeners", "I", "anchorViewId", "Lcom/heytap/sporthealth/blib/weiget/MimicTarget;", "mimicTarget", "mimicFollowers", "mLastScale", "mLastTx", "C", "mLastTy", "mTouchSlop", ExifInterface.LONGITUDE_EAST, "mDownX", "mDownY", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "mLongClickRunnable", "getMinScale", "minScale", "getMaxScale", "maxScale", "OnTransformChangedListener", "ScaleListener", "GestureListener", "Companion", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZoomImageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomImageView.kt\ncom/heytap/sporthealth/blib/weiget/ZoomImageView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,795:1\n1#2:796\n*E\n"})
/* loaded from: classes10.dex */
public final class ZoomImageView extends AppCompatImageView implements MimicTarget, MimicFollower {
    public static final int I = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public float mLastScale;

    /* renamed from: B, reason: from kotlin metadata */
    public float mLastTx;

    /* renamed from: C, reason: from kotlin metadata */
    public float mLastTy;

    /* renamed from: D, reason: from kotlin metadata */
    public final int mTouchSlop;

    /* renamed from: E, reason: from kotlin metadata */
    public float mDownX;

    /* renamed from: F, reason: from kotlin metadata */
    public float mDownY;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final Runnable mLongClickRunnable;

    /* renamed from: i, reason: from kotlin metadata */
    public float mScale;

    /* renamed from: j, reason: from kotlin metadata */
    public float mTranslateX;

    /* renamed from: k, reason: from kotlin metadata */
    public float mTranslateY;

    /* renamed from: l, reason: from kotlin metadata */
    public float maxScaleFactor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CoverLimitClampStrategy defaultCoverStrategy;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public TransformClampStrategy clampStrategy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Matrix mMatrix;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ScaleGestureDetector mScaleDetector;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final GestureDetector mGestureDetector;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final OverScroller mScroller;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Boolean pendingShowAsCenterCrop;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator valueAnimator;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Function5<? super Float, ? super Float, ? super Float, ? super Integer, ? super Integer, Unit> onTransformChanged;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Float, ? super Float, Unit> onTap;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<OnTransformChangedListener> transformListeners;

    /* renamed from: x, reason: from kotlin metadata */
    public int anchorViewId;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public MimicTarget mimicTarget;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final List<MimicFollower> mimicFollowers;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\u0010\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/heytap/sporthealth/blib/weiget/ZoomImageView;)V", "onDown", "", "e", "Landroid/view/MotionEvent;", "onScroll", "e1", "e2", "distanceX", "", "distanceY", "onDoubleTap", "onSingleTapConfirmed", "onFling", "velocityX", "velocityY", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            ScaleClampResult scaleClampResultD = ZoomImageView.this.clampStrategy.d(ZoomImageView.this.mScale, ZoomImageView.this.mTranslateX, ZoomImageView.this.mTranslateY, ZoomImageView.this.mScale * 1.5f > ZoomImageView.this.getMaxScale() + 0.001f ? ZoomImageView.this.getMinScale() : RangesKt.coerceAtMost(ZoomImageView.this.mScale * 1.5f, ZoomImageView.this.getMaxScale()), e.getX(), e.getY());
            ZoomImageView.v(ZoomImageView.this, scaleClampResultD.getScale(), scaleClampResultD.getTx(), scaleClampResultD.getTy(), null, 0.0f, 24, null);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            if (ZoomImageView.this.getDrawable() == null) {
                return false;
            }
            ZoomImageView.this.mScroller.fling((int) ZoomImageView.this.mTranslateX, (int) ZoomImageView.this.mTranslateY, (int) velocityX, (int) velocityY, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            ZoomImageView.this.postInvalidateOnAnimation();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float distanceX, float distanceY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            ValueAnimator valueAnimator = ZoomImageView.this.valueAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ZoomImageView.this.mTranslateX -= distanceX;
            ZoomImageView.this.mTranslateY -= distanceY;
            ZoomImageView.E(ZoomImageView.this, null, 1, null);
            ZoomImageView.y(ZoomImageView.this, false, 1, null);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            Function2<Float, Float, Unit> onTap = ZoomImageView.this.getOnTap();
            if (onTap == null) {
                return true;
            }
            onTap.invoke(Float.valueOf(e.getX()), Float.valueOf(e.getY()));
            return true;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J7\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$OnTransformChangedListener;", "", "", "scale", "tx", "ty", "", "viewW", "viewH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFII)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnTransformChangedListener {
        void a(float scale, float tx, float ty, int viewW, int viewH);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/ZoomImageView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/heytap/sporthealth/blib/weiget/ZoomImageView;)V", "onScaleBegin", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScale", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            ScaleClampResult scaleClampResultD = ZoomImageView.this.clampStrategy.d(ZoomImageView.this.mScale, ZoomImageView.this.mTranslateX, ZoomImageView.this.mTranslateY, detector.getScaleFactor() * ZoomImageView.this.mScale, detector.getFocusX(), detector.getFocusY());
            ZoomImageView.this.mScale = scaleClampResultD.getScale();
            ZoomImageView.this.mTranslateX = scaleClampResultD.getTx();
            ZoomImageView.this.mTranslateY = scaleClampResultD.getTy();
            ZoomImageView.y(ZoomImageView.this, false, 1, null);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            ZoomImageView.this.cancelAllAnimations();
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ZoomImageView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final float C(ZoomImageView zoomImageView) {
        return zoomImageView.maxScaleFactor;
    }

    public static /* synthetic */ void E(ZoomImageView zoomImageView, TransformClampStrategy transformClampStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            transformClampStrategy = zoomImageView.clampStrategy;
        }
        zoomImageView.D(transformClampStrategy);
    }

    public static final void I(ZoomImageView zoomImageView) {
        zoomImageView.performLongClick();
    }

    private final int L(AttributeSet attrs) {
        int attributeCount = attrs.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (Intrinsics.areEqual(attrs.getAttributeName(i), "layout_anchor")) {
                return attrs.getAttributeResourceValue(i, -1);
            }
        }
        return -1;
    }

    public static final void N(ZoomImageView zoomImageView) {
        zoomImageView.P(false);
    }

    public static final float Q(ZoomImageView zoomImageView) {
        return zoomImageView.maxScaleFactor;
    }

    private final void R() {
        MimicTarget mimicTarget = this.mimicTarget;
        if (mimicTarget != null) {
            mimicTarget.b(this);
        }
        this.mimicTarget = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelAllAnimations() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mScroller.abortAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getMaxScale() {
        return this.clampStrategy.getViewMaxScale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getMinScale() {
        return this.clampStrategy.getViewMinScale();
    }

    public static /* synthetic */ void v(ZoomImageView zoomImageView, float f, float f2, float f3, TransformClampStrategy transformClampStrategy, float f4, int i, Object obj) {
        if ((i & 8) != 0) {
            transformClampStrategy = zoomImageView.clampStrategy;
        }
        TransformClampStrategy transformClampStrategy2 = transformClampStrategy;
        if ((i & 16) != 0) {
            f4 = transformClampStrategy2.getViewMaxScale();
        }
        zoomImageView.u(f, f2, f3, transformClampStrategy2, f4);
    }

    public static final void w(ZoomImageView zoomImageView, float f, float f2, float f3, float f4, float f5, float f6, TransformClampStrategy transformClampStrategy, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        zoomImageView.mScale = f + ((f2 - f) * fFloatValue);
        zoomImageView.mTranslateX = f3 + ((f4 - f3) * fFloatValue);
        zoomImageView.mTranslateY = f5 + ((f6 - f5) * fFloatValue);
        zoomImageView.D(transformClampStrategy);
        y(zoomImageView, false, 1, null);
    }

    public static /* synthetic */ void y(ZoomImageView zoomImageView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        zoomImageView.x(z);
    }

    private final void z() {
        View rootView;
        KeyEvent.Callback callbackFindViewById;
        if (this.anchorViewId == -1 || this.mimicTarget != null || (rootView = getRootView()) == null || (callbackFindViewById = rootView.findViewById(this.anchorViewId)) == null || callbackFindViewById == this || !(callbackFindViewById instanceof MimicTarget)) {
            return;
        }
        setAnchor((MimicTarget) callbackFindViewById);
    }

    public final ScaleClampResult A(TransformClampStrategy strategy, float scale) {
        TranslateClampResult translateClampResultE = strategy.e(scale, -3.4028235E38f, -3.4028235E38f);
        TranslateClampResult translateClampResultE2 = strategy.e(scale, Float.MAX_VALUE, Float.MAX_VALUE);
        return new ScaleClampResult(scale, (translateClampResultE.getTx() / 2.0f) + (translateClampResultE2.getTx() / 2.0f), (translateClampResultE.getTy() / 2.0f) + (translateClampResultE2.getTy() / 2.0f));
    }

    public final void B() {
        setClampStrategy(this.defaultCoverStrategy);
    }

    public final void D(TransformClampStrategy strategy) {
        if (getDrawable() == null) {
            return;
        }
        if (Math.abs(this.mScale) > Float.MAX_VALUE || this.mScale <= 0.0f) {
            this.mScale = RangesKt.coerceAtLeast(strategy.getViewMinScale(), 0.01f);
        }
        if (Math.abs(this.mTranslateX) > Float.MAX_VALUE) {
            this.mTranslateX = (getWidth() - (r0.getIntrinsicWidth() * this.mScale)) / 2.0f;
        }
        if (Math.abs(this.mTranslateY) > Float.MAX_VALUE) {
            this.mTranslateY = (getHeight() - (r0.getIntrinsicHeight() * this.mScale)) / 2.0f;
        }
        TranslateClampResult translateClampResultE = strategy.e(this.mScale, this.mTranslateX, this.mTranslateY);
        this.mTranslateX = translateClampResultE.getTx();
        this.mTranslateY = translateClampResultE.getTy();
    }

    public final boolean F() {
        Drawable drawable = getDrawable();
        return drawable != null && getWidth() > 0 && getHeight() > 0 && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0;
    }

    public final void G() {
    }

    public final boolean H(float scale, float tx, float ty) {
        return Math.abs(scale) <= Float.MAX_VALUE && Math.abs(tx) <= Float.MAX_VALUE && Math.abs(ty) <= Float.MAX_VALUE;
    }

    public final void J() {
        if (this.mimicFollowers.isEmpty()) {
            return;
        }
        Iterator it = CollectionsKt.toList(this.mimicFollowers).iterator();
        while (it.hasNext()) {
            ((MimicFollower) it.next()).a(this.mScale, this.mTranslateX, this.mTranslateY);
        }
    }

    public final void K() {
        Drawable drawable = getDrawable();
        float intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0.0f;
        float intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0.0f;
        this.defaultCoverStrategy.a(getWidth(), getHeight(), intrinsicWidth, intrinsicHeight);
        TransformClampStrategy transformClampStrategy = this.clampStrategy;
        if (transformClampStrategy != this.defaultCoverStrategy) {
            transformClampStrategy.a(getWidth(), getHeight(), intrinsicWidth, intrinsicHeight);
        }
        f2b.c("ZoomImageView", "bounds min=" + getMinScale() + " max=" + getMaxScale() + " factor=" + this.maxScaleFactor + " view=" + getWidth() + "x" + getHeight() + " img=" + ((int) intrinsicWidth) + "x" + ((int) intrinsicHeight));
    }

    public final void M() {
        if (getDrawable() == null) {
            return;
        }
        if (getWidth() == 0 || getHeight() == 0) {
            this.pendingShowAsCenterCrop = Boolean.FALSE;
        } else {
            post(new Runnable() { // from class: com.oplus.aiunit.vision.e2q
                @Override // java.lang.Runnable
                public final void run() {
                    ZoomImageView.N(this.i);
                }
            });
        }
    }

    @JvmOverloads
    public final void O(float scale, float tx, float ty, boolean animate) {
        if (!H(scale, tx, ty)) {
            P(false);
            return;
        }
        if (this.mScale == scale && tx == this.mTranslateX && ty == this.mTranslateY) {
            return;
        }
        float maxScale = getMaxScale();
        float fMax = Math.max(maxScale, scale);
        f2b.c("ZoomImageView", "setTransform in scale=" + scale + " tx=" + tx + " ty=" + ty + " animate=" + animate + " rawMax=" + maxScale + " effectiveMax=" + fMax);
        if (animate) {
            v(this, scale, tx, ty, null, fMax, 8, null);
            return;
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mScale = RangesKt.coerceIn(scale, getMinScale(), fMax);
        this.mTranslateX = tx;
        this.mTranslateY = ty;
        E(this, null, 1, null);
        f2b.c("ZoomImageView", "setTransform out scale=" + this.mScale + " min=" + getMinScale() + " rawMax=" + maxScale + " effectiveMax=" + fMax + " tx=" + this.mTranslateX + " ty=" + this.mTranslateY);
        x(false);
    }

    public final void P(boolean animate) {
        if (getDrawable() == null || getWidth() == 0 || getHeight() == 0) {
            this.pendingShowAsCenterCrop = Boolean.valueOf(animate);
            return;
        }
        CoverLimitClampStrategy coverLimitClampStrategy = new CoverLimitClampStrategy(null, 0.0f, 0.0f, new Function0() { // from class: com.oplus.aiunit.vision.g2q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(ZoomImageView.Q(this.i));
            }
        }, 7, null);
        coverLimitClampStrategy.a(getWidth(), getHeight(), r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        ScaleClampResult scaleClampResultA = A(coverLimitClampStrategy, coverLimitClampStrategy.getViewMinScale());
        f2b.c("ZoomImageView", "showAsCenterCrop targetScale=" + scaleClampResultA.getScale() + " animate=" + animate);
        if (animate) {
            v(this, scaleClampResultA.getScale(), scaleClampResultA.getTx(), scaleClampResultA.getTy(), coverLimitClampStrategy, 0.0f, 16, null);
            return;
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mScale = scaleClampResultA.getScale();
        this.mTranslateX = scaleClampResultA.getTx();
        this.mTranslateY = scaleClampResultA.getTy();
        D(coverLimitClampStrategy);
        x(false);
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicFollower
    public void a(float scale, float translateX, float translateY) {
        if (this.mScale == scale && this.mTranslateX == translateX && this.mTranslateY == translateY) {
            return;
        }
        O(scale, translateX, translateY, false);
    }

    public final void addOnTransformChangedListener(@NotNull OnTransformChangedListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.transformListeners.add(l);
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicTarget
    public void b(@NotNull MimicFollower follower) {
        Intrinsics.checkNotNullParameter(follower, "follower");
        this.mimicFollowers.remove(follower);
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicTarget
    public void c(@NotNull MimicFollower follower) {
        Intrinsics.checkNotNullParameter(follower, "follower");
        if (this.mimicFollowers.contains(follower)) {
            return;
        }
        this.mimicFollowers.add(follower);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            float f = this.mTranslateX;
            float f2 = this.mTranslateY;
            float currX = this.mScroller.getCurrX();
            float currY = this.mScroller.getCurrY();
            this.mTranslateX = currX;
            this.mTranslateY = currY;
            E(this, null, 1, null);
            float f3 = this.mTranslateX;
            if ((currX != f3 || currY != this.mTranslateY) && f == f3 && f2 == this.mTranslateY) {
                this.mScroller.abortAnimation();
            }
            y(this, false, 1, null);
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent event) {
        return false;
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicTarget
    /* renamed from: getMimicScale, reason: from getter */
    public float getMScale() {
        return this.mScale;
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicTarget
    /* renamed from: getMimicTranslateX, reason: from getter */
    public float getMTranslateX() {
        return this.mTranslateX;
    }

    @Override // com.heytap.sporthealth.blib.weiget.MimicTarget
    /* renamed from: getMimicTranslateY, reason: from getter */
    public float getMTranslateY() {
        return this.mTranslateY;
    }

    @Nullable
    public final Function2<Float, Float, Unit> getOnTap() {
        return this.onTap;
    }

    @Nullable
    public final Function5<Float, Float, Float, Integer, Integer, Unit> getOnTransformChanged() {
        return this.onTransformChanged;
    }

    @NotNull
    public final Triple<Float, Float, Float> getTransform() {
        return new Triple<>(Float.valueOf(this.mScale), Float.valueOf(this.mTranslateX), Float.valueOf(this.mTranslateY));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        z();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        R();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        K();
        Boolean bool = this.pendingShowAsCenterCrop;
        if (bool != null) {
            P(bool.booleanValue());
            this.pendingShowAsCenterCrop = null;
        } else if (getDrawable() != null) {
            P(false);
        }
        G();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getDrawable() == null) {
            return false;
        }
        float x = event.getX();
        float y = event.getY();
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            cancelAllAnimations();
            this.mDownX = x;
            this.mDownY = y;
            postDelayed(this.mLongClickRunnable, ViewConfiguration.getLongPressTimeout());
        } else if (actionMasked == 1) {
            removeCallbacks(this.mLongClickRunnable);
        } else if (actionMasked == 2) {
            float f = x - this.mDownX;
            float f2 = y - this.mDownY;
            float f3 = (f * f) + (f2 * f2);
            int i = this.mTouchSlop;
            if (f3 > i * i) {
                removeCallbacks(this.mLongClickRunnable);
            }
        } else if (actionMasked == 3) {
        }
        this.mScaleDetector.onTouchEvent(event);
        if (!this.mScaleDetector.isInProgress()) {
            this.mGestureDetector.onTouchEvent(event);
        }
        return true;
    }

    public final void removeOnTransformChangedListener(@NotNull OnTransformChangedListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.transformListeners.remove(l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setAnchor(@Nullable MimicTarget anchor) {
        if (anchor == this.mimicTarget) {
            return;
        }
        R();
        View view = anchor instanceof View ? (View) anchor : null;
        this.anchorViewId = view != null ? view.getId() : -1;
        this.mimicTarget = anchor;
        if (anchor == 0 || anchor == this) {
            return;
        }
        anchor.c(this);
        a(anchor.getMScale(), anchor.getMTranslateX(), anchor.getMTranslateY());
    }

    public final void setClampStrategy(@NotNull TransformClampStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        cancelAllAnimations();
        this.clampStrategy = strategy;
        K();
        if (F()) {
            this.mScale = RangesKt.coerceIn(this.mScale, getMinScale(), RangesKt.coerceAtLeast(getMaxScale(), getMinScale()));
            E(this, null, 1, null);
            y(this, false, 1, null);
        }
        G();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bm) {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        setImageDrawable(PixelSpaceBitmapDrawableKt.a(resources, bm));
        K();
    }

    public final void setImageBitmapAndCenter(@Nullable Bitmap bm) {
        setImageBitmap(bm);
        M();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        super.setImageDrawable(PixelSpaceBitmapDrawableKt.b(resources, drawable));
    }

    public final void setMaxScaleFactor(float factor) {
        if (factor <= 0.0f) {
            return;
        }
        this.maxScaleFactor = factor;
        K();
        float f = this.mScale;
        if (getDrawable() != null && this.mScale > getMaxScale()) {
            this.mScale = getMaxScale();
            E(this, null, 1, null);
            y(this, false, 1, null);
        }
        f2b.c("ZoomImageView", "setMaxScaleFactor factor=" + factor + " maxScale=" + getMaxScale() + " mScale=" + this.mScale + " oldScale=" + f);
    }

    public final void setOnTap(@Nullable Function2<? super Float, ? super Float, Unit> function2) {
        this.onTap = function2;
    }

    public final void setOnTransformChanged(@Nullable Function5<? super Float, ? super Float, ? super Float, ? super Integer, ? super Integer, Unit> function5) {
        this.onTransformChanged = function5;
    }

    public final void u(float targetScale, final float targetTx, final float targetTy, final TransformClampStrategy strategy, float effectiveMaxScale) {
        if (!H(targetScale, targetTx, targetTy)) {
            P(false);
            return;
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float fCoerceIn = RangesKt.coerceIn(targetScale, strategy.getViewMinScale(), effectiveMaxScale);
        final float f = this.mScale;
        final float f2 = this.mTranslateX;
        final float f3 = this.mTranslateY;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.f2q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ZoomImageView.w(this.i, f, fCoerceIn, f2, targetTx, f3, targetTy, strategy, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.valueAnimator = valueAnimatorOfFloat;
    }

    public final void x(boolean fire) {
        Function5<? super Float, ? super Float, ? super Float, ? super Integer, ? super Integer, Unit> function5;
        this.mMatrix.reset();
        Matrix matrix = this.mMatrix;
        float f = this.mScale;
        matrix.postScale(f, f);
        this.mMatrix.postTranslate(this.mTranslateX, this.mTranslateY);
        setImageMatrix(this.mMatrix);
        float f2 = this.mScale;
        if (f2 == this.mLastScale && this.mTranslateX == this.mLastTx && this.mTranslateY == this.mLastTy) {
            return;
        }
        this.mLastScale = f2;
        this.mLastTx = this.mTranslateX;
        this.mLastTy = this.mTranslateY;
        if (!this.transformListeners.isEmpty()) {
            List list = CollectionsKt.toList(this.transformListeners);
            int width = getWidth();
            int height = getHeight();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((OnTransformChangedListener) it.next()).a(this.mScale, this.mTranslateX, this.mTranslateY, width, height);
            }
        }
        if (fire && (function5 = this.onTransformChanged) != null) {
            function5.invoke(Float.valueOf(this.mScale), Float.valueOf(this.mTranslateX), Float.valueOf(this.mTranslateY), Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
        }
        J();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ZoomImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ZoomImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ZoomImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScale = 1.0f;
        this.maxScaleFactor = 3.0f;
        CoverLimitClampStrategy coverLimitClampStrategy = new CoverLimitClampStrategy(null, 0.0f, 0.0f, new Function0() { // from class: com.oplus.aiunit.vision.c2q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(ZoomImageView.C(this.i));
            }
        }, 7, null);
        this.defaultCoverStrategy = coverLimitClampStrategy;
        this.clampStrategy = coverLimitClampStrategy;
        this.mMatrix = new Matrix();
        this.mScroller = new OverScroller(context);
        this.transformListeners = new ArrayList();
        this.anchorViewId = -1;
        this.mimicFollowers = new ArrayList();
        this.mLastScale = -1.0f;
        this.mLastTx = -1.0f;
        this.mLastTy = -1.0f;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mLongClickRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.d2q
            @Override // java.lang.Runnable
            public final void run() {
                ZoomImageView.I(this.i);
            }
        };
        super.setScaleType(ImageView.ScaleType.MATRIX);
        if (attributeSet != null) {
            setEnabled(attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "enabled", isEnabled()));
        }
        this.anchorViewId = attributeSet != null ? L(attributeSet) : -1;
        this.mScaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        GestureDetector gestureDetector = new GestureDetector(context, new GestureListener());
        this.mGestureDetector = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }
}
