package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.LayoutRes;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemScreenKt;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemActionPolicy;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.heytap.health.watch.watchface.view.WindowVisibilityImageView;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.y9e;
import com.oplus.aiunit.vision.zuo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u001aa\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\r2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a6\u0010!\u001a\u00020\u0004*\u00020\u001c2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0004*\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$\u001a'\u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0010H\u0003¢\u0006\u0004\b)\u0010*\u001aO\u00103\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+2\u0010\u0010.\u001a\f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u00030-2\u0010\u0010/\u001a\f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u00030-2\u0006\u00100\u001a\u00020\u00142\b\b\u0002\u00102\u001a\u000201H\u0003¢\u0006\u0004\b3\u00104\u001a\u001d\u00105\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0003¢\u0006\u0004\b5\u00106\u001a?\u00108\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u0002072\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b8\u00109\u001a=\u0010=\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010;\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00142\b\b\u0002\u00102\u001a\u000201H\u0003¢\u0006\u0004\b=\u0010>\u001a7\u0010C\u001a\u00020\u00042\b\b\u0001\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00142\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0003¢\u0006\u0004\bC\u0010D\u001a\u001d\u0010E\u001a\u000201*\u0002012\b\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\bE\u0010F\u001a\u001b\u0010I\u001a\u00020\u0004*\u00020G2\u0006\u0010H\u001a\u00020\u0010H\u0002¢\u0006\u0004\bI\u0010J\u001a\u0013\u0010K\u001a\u00020\u0004*\u00020GH\u0002¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010N\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u0010H\u0002¢\u0006\u0004\bN\u0010O\u001a\u0013\u0010Q\u001a\u00020\u0004*\u00020PH\u0002¢\u0006\u0004\bQ\u0010R\u001a\u0013\u0010S\u001a\u00020\u0004*\u00020PH\u0002¢\u0006\u0004\bS\u0010R\u001a\u0013\u0010T\u001a\u00020\u0004*\u00020PH\u0002¢\u0006\u0004\bT\u0010R\u001a\u0013\u0010U\u001a\u00020\u0004*\u00020PH\u0002¢\u0006\u0004\bU\u0010R\u001a\u0013\u0010V\u001a\u00020\u0004*\u00020GH\u0002¢\u0006\u0004\bV\u0010L\u001a\u0013\u0010W\u001a\u00020\u0004*\u00020GH\u0002¢\u0006\u0004\bW\u0010L\u001a\u001b\u0010Y\u001a\u00020\u0004*\u00020P2\u0006\u0010X\u001a\u00020\u0010H\u0002¢\u0006\u0004\bY\u0010Z\u001a'\u0010[\u001a\u00020\u0004*\u00020G2\b\u0010:\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b[\u0010\\\u001a#\u0010]\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00032\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b]\u0010^\"\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a\"\u0014\u0010d\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010a\"\u0014\u0010f\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010a¨\u0006h²\u0006\u000e\u00100\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010g\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "state", "Lkotlin/Function1;", "", "", "onCodeChanged", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "onApplyClick", "onEditClick", "Lkotlin/Function0;", "onReloadClick", "s0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$b;", "U", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "statusAlpha", "titleAlpha", "subtitleAlpha", "", "hideStatusSemantics", "hideCopySemantics", "l0", "(FFFZZLandroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$a;", "Q", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$a;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/watch/watchface/view/WindowVisibilityImageView;", "Lkotlin/ParameterName;", "name", "visible", "onVisibilityChanged", "g1", "(Lcom/heytap/health/watch/watchface/view/WindowVisibilityImageView;Lkotlin/jvm/functions/Function1;)V", "h1", "(Lcom/heytap/health/watch/watchface/view/WindowVisibilityImageView;)V", "", "resId", "playOnce", "alpha", "B0", "(IZFLandroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Landroidx/compose/animation/core/Animatable;", "transformAnim", "alphaAnim", "playLoops", "Landroidx/compose/ui/Modifier;", "modifier", "g0", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Landroidx/compose/animation/core/Animatable;Landroidx/compose/animation/core/Animatable;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "X", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$d;", "G0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "coverUrl", "reveal", "dotsVisible", "x0", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;FZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "layoutRes", "text", "enabled", "onClick", "a0", "(ILjava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "p1", "(Landroidx/compose/ui/Modifier;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Lcom/heytap/health/watch/watchface/view/WatchFaceView;", "progress", "b1", "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;F)V", "e1", "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;)V", "linear", "o1", "(F)F", "Landroid/widget/ImageView;", "m1", "(Landroid/widget/ImageView;)V", "a1", "r1", "d1", "q1", "j1", "degrees", "c1", "(Landroid/widget/ImageView;F)V", "f1", "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "n1", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Landroidx/compose/animation/core/CubicBezierEasing;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/compose/animation/core/CubicBezierEasing;", "couiMoveEase", "b", "redeemAlphaEase", "c", "redeemSuccessEase", "showLight", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemScreen.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,998:1\n77#2:999\n77#2:1294\n77#2:1295\n77#2:1464\n1225#3,6:1000\n1225#3,6:1041\n1225#3,6:1047\n1225#3,6:1096\n1225#3,6:1111\n1225#3,6:1117\n1225#3,6:1158\n1225#3,6:1164\n1225#3,6:1176\n1225#3,6:1183\n1225#3,6:1189\n1225#3,6:1195\n1225#3,6:1201\n1225#3,6:1207\n1225#3,6:1296\n1225#3,6:1302\n1225#3,6:1308\n1225#3,6:1314\n1225#3,6:1320\n1225#3,6:1326\n1225#3,6:1441\n1225#3,6:1465\n1225#3,6:1471\n1225#3,6:1477\n1225#3,6:1483\n1225#3,6:1489\n1225#3,6:1495\n1225#3,6:1572\n1225#3,6:1578\n1225#3,6:1619\n1225#3,6:1625\n1225#3,6:1632\n1225#3,6:1653\n1225#3,6:1659\n1225#3,6:1665\n1225#3,6:1671\n68#4,6:1006\n74#4:1040\n78#4:1057\n68#4,6:1123\n74#4:1157\n78#4:1174\n68#4,6:1213\n74#4:1247\n78#4:1293\n69#4,5:1370\n74#4:1403\n78#4:1458\n68#4,6:1501\n74#4:1535\n78#4:1652\n78#5,11:1012\n91#5:1056\n78#5,11:1066\n91#5:1109\n78#5,11:1129\n91#5:1173\n78#5,11:1219\n78#5,11:1255\n91#5:1287\n91#5:1292\n78#5,11:1341\n78#5,11:1375\n78#5,11:1411\n91#5:1452\n91#5:1457\n91#5:1462\n78#5,11:1507\n78#5,11:1543\n78#5,11:1590\n91#5:1641\n91#5:1646\n91#5:1651\n456#6,8:1023\n464#6,3:1037\n467#6,3:1053\n456#6,8:1077\n464#6,3:1091\n467#6,3:1106\n456#6,8:1140\n464#6,3:1154\n467#6,3:1170\n456#6,8:1230\n464#6,3:1244\n456#6,8:1266\n464#6,3:1280\n467#6,3:1284\n467#6,3:1289\n456#6,8:1352\n464#6,3:1366\n456#6,8:1386\n464#6,3:1400\n456#6,8:1422\n464#6,3:1436\n467#6,3:1449\n467#6,3:1454\n467#6,3:1459\n456#6,8:1518\n464#6,3:1532\n456#6,8:1554\n464#6,3:1568\n456#6,8:1601\n464#6,3:1615\n467#6,3:1638\n467#6,3:1643\n467#6,3:1648\n3737#7,6:1031\n3737#7,6:1085\n3737#7,6:1148\n3737#7,6:1238\n3737#7,6:1274\n3737#7,6:1360\n3737#7,6:1394\n3737#7,6:1430\n3737#7,6:1526\n3737#7,6:1562\n3737#7,6:1609\n154#8:1058\n154#8:1059\n154#8:1095\n154#8:1102\n154#8:1103\n154#8:1104\n154#8:1105\n154#8:1175\n154#8:1182\n154#8:1248\n154#8:1332\n154#8:1333\n154#8:1334\n154#8:1440\n154#8:1447\n154#8:1448\n154#8:1536\n154#8:1631\n74#9,6:1060\n80#9:1094\n84#9:1110\n74#9,6:1249\n80#9:1283\n84#9:1288\n74#9,6:1335\n80#9:1369\n73#9,7:1404\n80#9:1439\n84#9:1453\n84#9:1463\n74#9,6:1537\n80#9:1571\n74#9,6:1584\n80#9:1618\n84#9:1642\n84#9:1647\n81#10:1677\n107#10,2:1678\n81#10:1690\n107#10,2:1691\n81#10:1693\n107#10,2:1694\n64#11,5:1680\n64#11,5:1685\n*S KotlinDebug\n*F\n+ 1 RedeemScreen.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemScreenKt\n*L\n131#1:999\n370#1:1294\n371#1:1295\n549#1:1464\n132#1:1000,6\n141#1:1041,6\n153#1:1047,6\n183#1:1096,6\n231#1:1111,6\n233#1:1117,6\n243#1:1158,6\n254#1:1164,6\n266#1:1176,6\n274#1:1183,6\n275#1:1189,6\n276#1:1195,6\n277#1:1201,6\n280#1:1207,6\n372#1:1296,6\n373#1:1302,6\n437#1:1308,6\n474#1:1314,6\n459#1:1320,6\n471#1:1326,6\n515#1:1441,6\n550#1:1465,6\n551#1:1471,6\n552#1:1477,6\n553#1:1483,6\n554#1:1489,6\n555#1:1495,6\n617#1:1572,6\n630#1:1578,6\n639#1:1619,6\n648#1:1625,6\n655#1:1632,6\n673#1:1653,6\n690#1:1659,6\n720#1:1665,6\n730#1:1671,6\n137#1:1006,6\n137#1:1040\n137#1:1057\n234#1:1123,6\n234#1:1157\n234#1:1174\n310#1:1213,6\n310#1:1247\n310#1:1293\n503#1:1370,5\n503#1:1403\n503#1:1458\n596#1:1501,6\n596#1:1535\n596#1:1652\n137#1:1012,11\n137#1:1056\n171#1:1066,11\n171#1:1109\n234#1:1129,11\n234#1:1173\n310#1:1219,11\n311#1:1255,11\n311#1:1287\n310#1:1292\n495#1:1341,11\n503#1:1375,11\n509#1:1411,11\n509#1:1452\n503#1:1457\n495#1:1462\n596#1:1507,11\n597#1:1543,11\n627#1:1590,11\n627#1:1641\n597#1:1646\n596#1:1651\n137#1:1023,8\n137#1:1037,3\n137#1:1053,3\n171#1:1077,8\n171#1:1091,3\n171#1:1106,3\n234#1:1140,8\n234#1:1154,3\n234#1:1170,3\n310#1:1230,8\n310#1:1244,3\n311#1:1266,8\n311#1:1280,3\n311#1:1284,3\n310#1:1289,3\n495#1:1352,8\n495#1:1366,3\n503#1:1386,8\n503#1:1400,3\n509#1:1422,8\n509#1:1436,3\n509#1:1449,3\n503#1:1454,3\n495#1:1459,3\n596#1:1518,8\n596#1:1532,3\n597#1:1554,8\n597#1:1568,3\n627#1:1601,8\n627#1:1615,3\n627#1:1638,3\n597#1:1643,3\n596#1:1648,3\n137#1:1031,6\n171#1:1085,6\n234#1:1148,6\n310#1:1238,6\n311#1:1274,6\n495#1:1360,6\n503#1:1394,6\n509#1:1430,6\n596#1:1526,6\n597#1:1562,6\n627#1:1609,6\n174#1:1058\n175#1:1059\n182#1:1095\n184#1:1102\n191#1:1103\n199#1:1104\n206#1:1105\n258#1:1175\n269#1:1182\n314#1:1248\n498#1:1332\n499#1:1333\n500#1:1334\n514#1:1440\n516#1:1447\n524#1:1448\n600#1:1536\n650#1:1631\n171#1:1060,6\n171#1:1094\n171#1:1110\n311#1:1249,6\n311#1:1283\n311#1:1288\n495#1:1335,6\n495#1:1369\n509#1:1404,7\n509#1:1439\n509#1:1453\n495#1:1463\n597#1:1537,6\n597#1:1571\n627#1:1584,6\n627#1:1618\n627#1:1642\n597#1:1647\n276#1:1677\n276#1:1678,2\n553#1:1690\n553#1:1691,2\n554#1:1693\n554#1:1694,2\n376#1:1680,5\n430#1:1685,5\n*E\n"})
/* loaded from: classes2.dex */
public final class RedeemScreenKt {

    @NotNull
    public static final CubicBezierEasing a = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    @NotNull
    public static final CubicBezierEasing b = new CubicBezierEasing(0.2f, 0.0f, 0.2f, 1.0f);

    @NotNull
    public static final CubicBezierEasing c = new CubicBezierEasing(0.17f, 0.17f, 0.83f, 0.83f);

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemScreenKt$a", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", "Lcom/bumptech/glide/load/DataSource;", "dataSource", "c", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements syg<Drawable> {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ WindowVisibilityImageView j;

        public a(boolean z, WindowVisibilityImageView windowVisibilityImageView) {
            this.i = z;
            this.j = windowVisibilityImageView;
        }

        public static final void d(WindowVisibilityImageView windowVisibilityImageView) {
            RedeemScreenKt.a1(windowVisibilityImageView);
        }

        @Override // com.oplus.aiunit.vision.syg
        public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            return false;
        }

        @Override // com.oplus.aiunit.vision.syg
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean e(Drawable resource, Object model, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            AnimatedImageDrawable animatedImageDrawable = resource instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) resource : null;
            if (animatedImageDrawable != null) {
                animatedImageDrawable.setRepeatCount(this.i ? 0 : -1);
            }
            final WindowVisibilityImageView windowVisibilityImageView = this.j;
            windowVisibilityImageView.post(new Runnable() { // from class: com.oplus.aiunit.vision.sqg
                @Override // java.lang.Runnable
                public final void run() {
                    RedeemScreenKt.a.d(windowVisibilityImageView);
                }
            });
            return false;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RedeemActionPolicy.values().length];
            try {
                iArr[RedeemActionPolicy.APPLY_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RedeemActionPolicy.APPLY_AND_EDIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemScreenKt$c", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", "Lcom/bumptech/glide/load/DataSource;", "dataSource", "c", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements syg<Drawable> {
        public final /* synthetic */ WindowVisibilityImageView i;

        public c(WindowVisibilityImageView windowVisibilityImageView) {
            this.i = windowVisibilityImageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(WindowVisibilityImageView windowVisibilityImageView) {
            Intrinsics.checkNotNull(windowVisibilityImageView);
            RedeemScreenKt.d1(windowVisibilityImageView);
        }

        @Override // com.oplus.aiunit.vision.syg
        public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            return false;
        }

        @Override // com.oplus.aiunit.vision.syg
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean e(Drawable resource, Object model, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            AnimatedImageDrawable animatedImageDrawable = resource instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) resource : null;
            if (animatedImageDrawable != null) {
                animatedImageDrawable.setRepeatCount(-1);
            }
            final WindowVisibilityImageView windowVisibilityImageView = this.i;
            windowVisibilityImageView.post(new Runnable() { // from class: com.oplus.aiunit.vision.tqg
                @Override // java.lang.Runnable
                public final void run() {
                    RedeemScreenKt.c.d(windowVisibilityImageView);
                }
            });
            return false;
        }
    }

    public static final Unit A0(String str, Proto.DeviceInfo deviceInfo, float f, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        x0(str, deviceInfo, f, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @Composable
    public static final void B0(final int i, final boolean z, final float f, Composer composer, final int i2) {
        int i3;
        Object obj;
        final MutableState mutableState;
        Composer composerStartRestartGroup = composer.startRestartGroup(419885405);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(419885405, i4, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemWindowOverlay (RedeemScreen.kt:368)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final View view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            Integer numValueOf = Integer.valueOf(i);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changedInstance(context) | ((i4 & 14) == 4) | ((i4 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                mutableState = mutableState2;
                obj = new Function1() { // from class: com.oplus.aiunit.vision.aqg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RedeemScreenKt.C0(view, context, mutableState, i, z, (DisposableEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
                mutableState = mutableState2;
            }
            EffectsKt.DisposableEffect(numValueOf, boolValueOf, (Function1) obj, composerStartRestartGroup, i4 & 126);
            boolean z2 = (i4 & 896) == 256;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.bqg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RedeemScreenKt.E0(mutableState, f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.SideEffect((Function0) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cqg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RedeemScreenKt.F0(i, z, f, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final DisposableEffectResult C0(View view, Context context, final MutableState mutableState, int i, boolean z, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final ViewGroup viewGroup = (ViewGroup) view.getRootView().findViewById(R.id.content);
        if (viewGroup == null) {
            return new DisposableEffectResult() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemScreenKt$RedeemWindowOverlay$lambda$42$lambda$41$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                }
            };
        }
        final WindowVisibilityImageView windowVisibilityImageView = new WindowVisibilityImageView(context);
        windowVisibilityImageView.setScaleType(ImageView.ScaleType.MATRIX);
        windowVisibilityImageView.setClickable(false);
        windowVisibilityImageView.setImportantForAccessibility(2);
        h1(windowVisibilityImageView);
        windowVisibilityImageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.dqg
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                RedeemScreenKt.D0(windowVisibilityImageView, view2, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        final y9e y9eVar = new y9e(context);
        y9eVar.setElevation(y9eVar.getResources().getDisplayMetrics().density * 32.0f);
        y9eVar.addView(windowVisibilityImageView, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.setClipChildren(false);
        viewGroup.addView(y9eVar, new CoordinatorLayout.LayoutParams(-1, -1));
        mutableState.setValue(windowVisibilityImageView);
        com.bumptech.glide.a.u(windowVisibilityImageView).v(Integer.valueOf(i)).w0(new a(z, windowVisibilityImageView)).I0(windowVisibilityImageView);
        return new DisposableEffectResult() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemScreenKt$RedeemWindowOverlay$lambda$42$lambda$41$$inlined$onDispose$2
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                mutableState.setValue(null);
                com.bumptech.glide.a.u(windowVisibilityImageView).l(windowVisibilityImageView);
                viewGroup.removeView(y9eVar);
            }
        };
    }

    public static final void D0(WindowVisibilityImageView windowVisibilityImageView, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        a1(windowVisibilityImageView);
    }

    public static final Unit E0(MutableState mutableState, float f) {
        ImageView imageView = (ImageView) mutableState.getValue();
        if (imageView == null) {
            return Unit.INSTANCE;
        }
        if (f > 0.0f && imageView.getAlpha() == 0.0f) {
            Drawable drawable = imageView.getDrawable();
            AnimatedImageDrawable animatedImageDrawable = drawable instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) drawable : null;
            if (animatedImageDrawable != null) {
                animatedImageDrawable.stop();
                animatedImageDrawable.start();
            }
        }
        imageView.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static final Unit F0(int i, boolean z, float f, int i2, Composer composer, int i3) {
        B0(i, z, f, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void G0(final c.Success success, final Function1<? super RedeemResourceResp, Unit> function1, final Function1<? super RedeemResourceResp, Unit> function12, Composer composer, final int i) {
        int i2;
        Animatable animatable;
        Animatable animatable2;
        final Animatable animatable3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2067496077);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(success) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2067496077, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.SuccessContent (RedeemScreen.kt:547)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable4 = (Animatable) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Animatable animatable5 = (Animatable) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Animatable animatable6 = (Animatable) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState = (MutableState) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue5;
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(animatable4) | composerStartRestartGroup.changedInstance(animatable5) | composerStartRestartGroup.changedInstance(animatable6);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == companion.getEmpty()) {
                animatable = animatable4;
                animatable2 = animatable5;
                objRememberedValue6 = new RedeemScreenKt$SuccessContent$1$1(context, animatable, animatable2, mutableState, mutableState2, animatable6, null);
                animatable3 = animatable6;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                animatable = animatable4;
                animatable3 = animatable6;
                animatable2 = animatable5;
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composerStartRestartGroup, 6);
            if (H0(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-1348775974);
                B0(R$drawable.watch_face_redeem_light, true, 1.0f, composerStartRestartGroup, 432);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1370706955);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(50), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(40));
            Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = i2;
            l0(((Number) animatable.getValue()).floatValue(), ((Number) animatable3.getValue()).floatValue(), ((Number) animatable3.getValue()).floatValue(), true, false, composerStartRestartGroup, 27648);
            String coverUrl = success.getResource().getCoverUrl();
            Proto.DeviceInfo deviceInfo = success.getDeviceInfo();
            float fFloatValue = ((Number) animatable2.getValue()).floatValue();
            boolean zJ0 = J0(mutableState2);
            Modifier modifierP1 = p1(companion2, success.getDeviceInfo(), composerStartRestartGroup, 6);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.nqg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.L0((GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            x0(coverUrl, deviceInfo, fFloatValue, zJ0, GraphicsLayerModifierKt.graphicsLayer(modifierP1, (Function1) objRememberedValue7), composerStartRestartGroup, 0, 0);
            SpacerKt.Spacer(SizeKt.fillMaxHeight$default(ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(animatable3);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue8 == companion.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.oqg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.M0(animatable3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default, (Function1) objRememberedValue8);
            Alignment.Horizontal centerHorizontally2 = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierGraphicsLayer);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i4 = b.$EnumSwitchMapping$0[success.getPolicy().ordinal()];
            if (i4 == 1) {
                composerStartRestartGroup.startReplaceGroup(-865023571);
                int i5 = R$layout.watch_face_redeem_apply_button;
                String strStringResource = StringResources_androidKt.stringResource(R$string.watch_face_redeem_apply, composerStartRestartGroup, 0);
                boolean z = (success.getIsApplying() || success.getIsEditing()) ? false : true;
                boolean z2 = ((i3 & 112) == 32) | ((i3 & 14) == 4);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue9 == companion.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.oplus.aiunit.vision.pqg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedeemScreenKt.N0(function1, success);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                a0(i5, strStringResource, z, (Function0) objRememberedValue9, composerStartRestartGroup, 0);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            } else {
                if (i4 != 2) {
                    composerStartRestartGroup.startReplaceGroup(-859189364);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-864548124);
                int i6 = R$layout.watch_face_redeem_apply_button;
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.watch_face_redeem_apply, composerStartRestartGroup, 0);
                boolean z3 = (success.getIsApplying() || success.getIsEditing()) ? false : true;
                int i7 = i3 & 14;
                boolean z4 = ((i3 & 112) == 32) | (i7 == 4);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue10 == companion.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.qqg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedeemScreenKt.O0(function1, success);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                a0(i6, strStringResource2, z3, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
                int i8 = R$layout.watch_face_redeem_edit_button;
                String strStringResource3 = StringResources_androidKt.stringResource(R$string.watch_face_redeem_edit_watch_face, composerStartRestartGroup, 0);
                boolean z5 = (success.getIsApplying() || success.getIsEditing()) ? false : true;
                boolean z6 = ((i3 & 896) == 256) | (i7 == 4);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (z6 || objRememberedValue11 == companion.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.oplus.aiunit.vision.rqg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedeemScreenKt.P0(function12, success);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                a0(i8, strStringResource3, z5, (Function0) objRememberedValue11, composerStartRestartGroup, 0);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cpg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.Q0(success, function1, function12, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean H0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void I0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final boolean J0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void K0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit L0(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(1.1f);
        graphicsLayer.setScaleY(1.1f);
        return Unit.INSTANCE;
    }

    public static final Unit M0(Animatable animatable, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(((Number) animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    public static final Unit N0(Function1 function1, c.Success success) {
        function1.invoke(success.getResource());
        return Unit.INSTANCE;
    }

    public static final Unit O0(Function1 function1, c.Success success) {
        function1.invoke(success.getResource());
        return Unit.INSTANCE;
    }

    public static final Unit P0(Function1 function1, c.Success success) {
        function1.invoke(success.getResource());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Q(final c.Downloading downloading, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1377280633);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(downloading) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1377280633, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.DownloadingContent (RedeemScreen.kt:272)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable = (Animatable) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Animatable animatable2 = (Animatable) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState = (MutableState) objRememberedValue3;
            String coverUrl = downloading.getResource().getCoverUrl();
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new RedeemScreenKt$DownloadingContent$1$1(downloading, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            EffectsKt.LaunchedEffect(coverUrl, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(animatable2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new RedeemScreenKt$DownloadingContent$2$1(animatable, animatable2, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, 6);
            B0(R$drawable.watch_face_redeem_ring, false, ((Number) animatable2.getValue()).floatValue(), composerStartRestartGroup, 48);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(50), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(40));
            Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            l0(((Number) animatable2.getValue()).floatValue(), 0.0f, 0.0f, false, true, composerStartRestartGroup, 28080);
            Proto.DeviceInfo deviceInfo = downloading.getDeviceInfo();
            boolean zR = R(mutableState);
            Modifier modifierP1 = p1(companion2, downloading.getDeviceInfo(), composerStartRestartGroup, 6);
            int i3 = Animatable.$stable;
            g0(deviceInfo, animatable, animatable2, zR, modifierP1, composerStartRestartGroup, (i3 << 3) | (i3 << 6), 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fpg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.T(downloading, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Q0(c.Success success, Function1 function1, Function1 function12, int i, Composer composer, int i2) {
        G0(success, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean R(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void S(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit T(c.Downloading downloading, int i, Composer composer, int i2) {
        Q(downloading, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void U(final c.Input input, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1776837158);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(input) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1776837158, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.InputContent (RedeemScreen.kt:169)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(24), 0.0f, 0.0f, 13, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.watch_face_icon_redeem_ticket, composerStartRestartGroup, 0);
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(84));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.gpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.V((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageKt.Image(painterPainterResource, (String) null, SemanticsModifierKt.clearAndSetSemantics(modifierM603size3ABfNKs, (Function1) objRememberedValue), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R$string.watch_face_redeem_input_title, composerStartRestartGroup, 0);
            long jM2096getWhite0d7_KjU = Color.INSTANCE.m2096getWhite0d7_KjU();
            long sp = TextUnitKt.getSp(24);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jM2096getWhite0d7_KjU, sp, (FontStyle) null, companion3.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(R$string.watch_face_redeem_input_hint, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(3103784959L);
            long sp2 = TextUnitKt.getSp(16);
            FontWeight w400 = companion3.getW400();
            TextAlign.Companion companion4 = TextAlign.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, jColor, sp2, (FontStyle) null, w400, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion4.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130514);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(18)), composerStartRestartGroup, 6);
            RedeemCodeInputKt.f(input.getCode(), true, function1, null, composerStartRestartGroup, ((i2 << 3) & 896) | 48, 8);
            String errorMessage = input.getErrorMessage();
            if (errorMessage == null || StringsKt.isBlank(errorMessage)) {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-1617041102);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1608429922);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                TextKt.m1514Text4IGK_g(input.getErrorMessage(), (Modifier) null, ColorKt.Color(4292556844L), TextUnitKt.getSp(16), (FontStyle) null, companion3.getW400(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion4.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130514);
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hpg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.W(input, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit V(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit W(c.Input input, Function1 function1, int i, Composer composer, int i2) {
        U(input, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void X(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-227510130);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-227510130, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.LoadFailedContent (RedeemScreen.kt:493)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(24), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(28), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(32), 7, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), 0.0f, 1, null);
            Alignment topCenter = companion2.getTopCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Alignment.Horizontal centerHorizontally2 = companion2.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.watch_face_icon_redeem_load_fail, composerStartRestartGroup, 0);
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(100));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.dpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.Y((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageKt.Image(painterPainterResource, (String) null, SemanticsModifierKt.clearAndSetSemantics(modifierM603size3ABfNKs, (Function1) objRememberedValue), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            float f = 8;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R$string.watch_face_redeem_load_failed_title, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(3858759679L);
            long sp = TextUnitKt.getSp(20);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            FontWeight medium = companion4.getMedium();
            TextAlign.Companion companion5 = TextAlign.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColor, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130514);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.watch_face_redeem_load_failed_tips, composerStartRestartGroup, 0), (Modifier) null, ColorKt.Color(2332033023L), TextUnitKt.getSp(16), (FontStyle) null, companion4.getW400(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130514);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            a0(R$layout.watch_face_redeem_apply_button, StringResources_androidKt.stringResource(R$string.watch_face_redeem_reload, composerStartRestartGroup, 0), true, function0, composerStartRestartGroup, ((i2 << 9) & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.epg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.Z(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Y(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit Z(Function0 function0, int i, Composer composer, int i2) {
        X(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void a0(@LayoutRes final int i, final String str, final boolean z, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-601448284);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-601448284, i3, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemCouiButton (RedeemScreen.kt:716)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            int i4 = i3 & 112;
            int i5 = i3 & 7168;
            boolean z2 = ((i3 & 14) == 4) | (i4 == 32) | (i5 == 2048);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.spg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.b0(i, str, function0, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean z3 = ((i3 & 896) == 256) | (i4 == 32) | (i5 == 2048);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.tpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.d0(str, z, function0, (COUIButton) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierFillMaxWidth$default, (Function1) objRememberedValue2, composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.upg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.f0(i, str, z, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void a1(ImageView imageView) {
        int intrinsicWidth;
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || (intrinsicWidth = drawable.getIntrinsicWidth()) <= 0 || imageView.getWidth() == 0) {
            return;
        }
        imageView.getLocationOnScreen(new int[2]);
        float f = imageView.getResources().getDisplayMetrics().widthPixels / intrinsicWidth;
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        matrix.postTranslate(-r1[0], -r1[1]);
        imageView.setImageMatrix(matrix);
    }

    public static final COUIButton b0(int i, String str, final Function0 function0, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.coui.appcompat.button.COUIButton");
        COUIButton cOUIButton = (COUIButton) viewInflate;
        cOUIButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        cOUIButton.setText(str);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lqg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemScreenKt.c0(function0, view);
            }
        });
        return cOUIButton;
    }

    public static final void b1(WatchFaceView watchFaceView, float f) {
        ImageView ivWatchFaceImage = watchFaceView.getIvWatchFaceImage();
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        ivWatchFaceImage.setScaleX(1.0f);
        ivWatchFaceImage.setScaleY(1.0f);
        ivWatchFaceImage.setAlpha(fCoerceIn <= 0.0f ? 0.0f : 1.0f);
        float fO1 = o1(fCoerceIn);
        ivWatchFaceImage.setColorFilter(fO1 <= 1.01f ? null : new ColorMatrixColorFilter(new ColorMatrix(new float[]{fO1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fO1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fO1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        if (Build.VERSION.SDK_INT >= 31) {
            float f2 = (1.0f - fCoerceIn) * 80.0f;
            ivWatchFaceImage.setRenderEffect(f2 >= 0.5f ? RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.DECAL) : null);
        }
        RedeemAlbumRevealMaskLayout redeemAlbumRevealMaskLayout = (RedeemAlbumRevealMaskLayout) watchFaceView.findViewWithTag("redeem_reveal_mask");
        if (redeemAlbumRevealMaskLayout != null) {
            redeemAlbumRevealMaskLayout.j(b.transform(fCoerceIn), fCoerceIn < 1.0f);
        }
    }

    public static final void c0(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void c1(ImageView imageView, float f) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0 || intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f, intrinsicWidth / 2.0f, intrinsicHeight / 2.0f);
        matrix.postTranslate((imageView.getWidth() - intrinsicWidth) / 2.0f, (imageView.getHeight() - intrinsicHeight) / 2.0f);
        imageView.setImageMatrix(matrix);
        imageView.setAlpha(0.5f);
    }

    public static final Unit d0(String str, final boolean z, final Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        button.setText(str);
        button.setEnabled(z);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eqg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RedeemScreenKt.e0(z, function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void d1(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || imageView.getWidth() <= 0 || imageView.getHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(imageView.getWidth() / intrinsicWidth, imageView.getHeight() / intrinsicHeight);
        imageView.setImageMatrix(matrix);
    }

    public static final void e0(boolean z, Function0 function0, View view) {
        if (z) {
            function0.invoke();
        }
    }

    public static final void e1(WatchFaceView watchFaceView) {
        if (watchFaceView.findViewWithTag("redeem_reveal_mask") != null) {
            return;
        }
        ImageView ivWatchFaceImage = watchFaceView.getIvWatchFaceImage();
        ViewParent parent = ivWatchFaceImage.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        int iIndexOfChild = viewGroup.indexOfChild(ivWatchFaceImage);
        ViewGroup.LayoutParams layoutParams = ivWatchFaceImage.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        viewGroup.removeView(ivWatchFaceImage);
        RoundedImageView roundedImageView = ivWatchFaceImage instanceof RoundedImageView ? (RoundedImageView) ivWatchFaceImage : null;
        Context context = watchFaceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean z = false;
        if (roundedImageView != null && roundedImageView.e()) {
            z = true;
        }
        RedeemAlbumRevealMaskLayout redeemAlbumRevealMaskLayout = new RedeemAlbumRevealMaskLayout(context, z, roundedImageView != null ? roundedImageView.getCornerRadius() : 0.0f);
        redeemAlbumRevealMaskLayout.setTag("redeem_reveal_mask");
        redeemAlbumRevealMaskLayout.setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height, 17));
        ivWatchFaceImage.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        redeemAlbumRevealMaskLayout.addView(ivWatchFaceImage);
        viewGroup.addView(redeemAlbumRevealMaskLayout, iIndexOfChild);
    }

    public static final Unit f0(int i, String str, boolean z, Function0 function0, int i2, Composer composer, int i3) {
        a0(i, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void f1(WatchFaceView watchFaceView, String str, Proto.DeviceInfo deviceInfo) {
        ImageView ivWatchFaceImage = watchFaceView.getIvWatchFaceImage();
        if (str == null || StringsKt.isBlank(str)) {
            ivWatchFaceImage.setImageResource(R$drawable.watch_face_default_bg);
        } else if (deviceInfo != null) {
            l4a.y(ivWatchFaceImage, str, deviceInfo);
        } else {
            l4a.v(ivWatchFaceImage, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g0(final Proto.DeviceInfo deviceInfo, final Animatable<Float, ?> animatable, final Animatable<Float, ?> animatable2, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z2;
        int i4;
        boolean z3;
        Object objRememberedValue;
        boolean z4;
        Object objRememberedValue2;
        Object objRememberedValue3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-220840845);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(deviceInfo) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(animatable) : composerStartRestartGroup.changedInstance(animatable) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(animatable2) : composerStartRestartGroup.changedInstance(animatable2) ? 256 : 128;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i3 & 8339) == 8338 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-220840845, i3, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemDownloadingPreview (RedeemScreen.kt:456)");
                }
                z2 = true;
                i4 = i3 & 896;
                z3 = ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(animatable))) | (i4 != 256 || ((i3 & 512) != 0 && composerStartRestartGroup.changedInstance(animatable2)));
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.vpg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.h0(animatable, animatable2, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier4, (Function1) objRememberedValue);
                z4 = (i3 & 14) != 4;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.wpg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.i0(deviceInfo, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                if (i4 != 256 && ((i3 & 512) == 0 || !composerStartRestartGroup.changedInstance(animatable2))) {
                    z2 = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ypg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.j0(animatable2, (WatchFaceView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                AndroidView_androidKt.AndroidView(function1, modifierGraphicsLayer, (Function1) objRememberedValue3, composerStartRestartGroup, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zpg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RedeemScreenKt.k0(deviceInfo, animatable, animatable2, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 24576;
        modifier2 = modifier;
        if ((i3 & 8339) == 8338) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            z2 = true;
            if ((i3 & 112) != 32) {
                i4 = i3 & 896;
                if (i4 != 256) {
                    z3 = ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(animatable))) | (i4 != 256 || ((i3 & 512) != 0 && composerStartRestartGroup.changedInstance(animatable2)));
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.vpg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RedeemScreenKt.h0(animatable, animatable2, (GraphicsLayerScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifier4, (Function1) objRememberedValue);
                        if ((i3 & 14) != 4) {
                        }
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z4) {
                            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.wpg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RedeemScreenKt.i0(deviceInfo, (Context) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            Function1 function12 = (Function1) objRememberedValue2;
                            if (i4 != 256) {
                                z2 = false;
                            }
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!z2) {
                                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ypg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RedeemScreenKt.j0(animatable2, (WatchFaceView) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                AndroidView_androidKt.AndroidView(function12, modifierGraphicsLayer2, (Function1) objRememberedValue3, composerStartRestartGroup, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier3 = modifier4;
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final void g1(WindowVisibilityImageView windowVisibilityImageView, Function1<? super Boolean, Unit> function1) {
        windowVisibilityImageView.setOnWindowVisibilityChange(function1);
        function1.invoke(Boolean.valueOf(windowVisibilityImageView.getWindowVisibility() == 0));
    }

    public static final Unit h0(Animatable animatable, Animatable animatable2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float fFloatValue = ((Number) animatable.getValue()).floatValue();
        float f = 1.0f - fFloatValue;
        float f2 = ((0.3f * fFloatValue) + 0.7f) * 1.1f;
        graphicsLayer.setScaleX(f2);
        graphicsLayer.setScaleY(f2);
        graphicsLayer.setRotationX(16.0f * f);
        graphicsLayer.setRotationZ(f * 4.0f);
        graphicsLayer.setAlpha(((Number) animatable2.getValue()).floatValue());
        graphicsLayer.setCameraDistance((fFloatValue * 8.0f) + 8.0f);
        graphicsLayer.mo2251setTransformOrigin__ExYCQ(TransformOrigin.INSTANCE.m2448getCenterSzJe1aQ());
        return Unit.INSTANCE;
    }

    public static final void h1(final WindowVisibilityImageView windowVisibilityImageView) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        g1(windowVisibilityImageView, new Function1() { // from class: com.oplus.aiunit.vision.fqg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedeemScreenKt.i1(windowVisibilityImageView, booleanRef, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final WatchFaceView i0(Proto.DeviceInfo deviceInfo, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WatchFaceView watchFaceView = new WatchFaceView(context);
        watchFaceView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        watchFaceView.setWatchFaceInfo(deviceInfo);
        watchFaceView.f(deviceInfo);
        q1(watchFaceView);
        j1(watchFaceView);
        return watchFaceView;
    }

    public static final Unit i1(WindowVisibilityImageView windowVisibilityImageView, Ref.BooleanRef booleanRef, boolean z) {
        Drawable drawable = windowVisibilityImageView.getDrawable();
        AnimatedImageDrawable animatedImageDrawable = drawable instanceof AnimatedImageDrawable ? (AnimatedImageDrawable) drawable : null;
        if (animatedImageDrawable == null) {
            return Unit.INSTANCE;
        }
        if (z) {
            if (booleanRef.element) {
                booleanRef.element = false;
                animatedImageDrawable.start();
            }
        } else if (animatedImageDrawable.isRunning()) {
            booleanRef.element = true;
            animatedImageDrawable.stop();
        }
        return Unit.INSTANCE;
    }

    public static final Unit j0(Animatable animatable, WatchFaceView watchFaceView) {
        Intrinsics.checkNotNullParameter(watchFaceView, "watchFaceView");
        ImageView imageView = (ImageView) watchFaceView.findViewWithTag("redeem_dots_overlay");
        if (imageView != null) {
            imageView.setAlpha(((Number) animatable.getValue()).floatValue());
        }
        return Unit.INSTANCE;
    }

    public static final void j1(WatchFaceView watchFaceView) {
        if (watchFaceView.findViewWithTag("redeem_light_spot_overlay") != null) {
            return;
        }
        final WindowVisibilityImageView windowVisibilityImageViewC = watchFaceView.c();
        windowVisibilityImageViewC.setTag("redeem_light_spot_overlay");
        windowVisibilityImageViewC.setScaleType(ImageView.ScaleType.MATRIX);
        windowVisibilityImageViewC.setAlpha(0.0f);
        windowVisibilityImageViewC.setImageResource(R$drawable.watch_face_redeem_light_spot);
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setDuration(15000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.jqg
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RedeemScreenKt.k1(windowVisibilityImageViewC, valueAnimator);
            }
        });
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Intrinsics.checkNotNull(windowVisibilityImageViewC);
        g1(windowVisibilityImageViewC, new Function1() { // from class: com.oplus.aiunit.vision.kqg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RedeemScreenKt.l1(booleanRef, valueAnimatorOfFloat, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final Unit k0(Proto.DeviceInfo deviceInfo, Animatable animatable, Animatable animatable2, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        g0(deviceInfo, animatable, animatable2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void k1(WindowVisibilityImageView windowVisibilityImageView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(windowVisibilityImageView);
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1(windowVisibilityImageView, ((Float) animatedValue).floatValue());
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l0(final float f, final float f2, final float f3, final boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        Modifier modifierClearAndSetSemantics;
        Modifier modifierClearAndSetSemantics2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-421350813);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(f3) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421350813, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemHeader (RedeemScreen.kt:228)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1191197222);
                Modifier.Companion companion = Modifier.INSTANCE;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ipg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.m0((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                modifierClearAndSetSemantics = SemanticsModifierKt.clearAndSetSemantics(companion, (Function1) objRememberedValue);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1191196309);
                composerStartRestartGroup.endReplaceGroup();
                modifierClearAndSetSemantics = Modifier.INSTANCE;
            }
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-1191193702);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.jpg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.n0((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                modifierClearAndSetSemantics2 = SemanticsModifierKt.clearAndSetSemantics(companion2, (Function1) objRememberedValue2);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1191192789);
                composerStartRestartGroup.endReplaceGroup();
                modifierClearAndSetSemantics2 = Modifier.INSTANCE;
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R$string.watch_face_redeem_identifying, composerStartRestartGroup, 0);
            Color.Companion companion5 = Color.INSTANCE;
            int i3 = i2;
            long jM2096getWhite0d7_KjU = companion5.m2096getWhite0d7_KjU();
            Modifier modifier = modifierClearAndSetSemantics2;
            long sp = TextUnitKt.getSp(24);
            FontWeight.Companion companion6 = FontWeight.INSTANCE;
            FontWeight semiBold = companion6.getSemiBold();
            TextAlign.Companion companion7 = TextAlign.INSTANCE;
            int iM4262getCentere0LSkKk = companion7.m4262getCentere0LSkKk();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null);
            boolean z3 = (i3 & 14) == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.kpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.o0(f, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            TextKt.m1514Text4IGK_g(strStringResource, GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default2, (Function1) objRememberedValue3).then(modifierClearAndSetSemantics), jM2096getWhite0d7_KjU, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130512);
            String strStringResource2 = StringResources_androidKt.stringResource(R$string.watch_face_redeem_success_title, composerStartRestartGroup, 0);
            long jM2096getWhite0d7_KjU2 = companion5.m2096getWhite0d7_KjU();
            long sp2 = TextUnitKt.getSp(24);
            FontWeight semiBold2 = companion6.getSemiBold();
            int iM4262getCentere0LSkKk2 = companion7.m4262getCentere0LSkKk();
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null);
            boolean z4 = (i3 & 112) == 32;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.lpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.p0(f2, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            TextKt.m1514Text4IGK_g(strStringResource2, GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default3, (Function1) objRememberedValue4).then(modifier), jM2096getWhite0d7_KjU2, sp2, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk2), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130512);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            String strStringResource3 = StringResources_androidKt.stringResource(R$string.watch_face_redeem_success_subtitle, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(3103784959L);
            long sp3 = TextUnitKt.getSp(16);
            FontWeight w400 = companion6.getW400();
            int iM4262getCentere0LSkKk3 = companion7.m4262getCentere0LSkKk();
            boolean z5 = (i3 & 896) == 256;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.npg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.q0(f3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            TextKt.m1514Text4IGK_g(strStringResource3, GraphicsLayerModifierKt.graphicsLayer(companion3, (Function1) objRememberedValue5).then(modifier), jColor, sp3, (FontStyle) null, w400, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk3), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 130512);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(24)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.opg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.r0(f, f2, f3, z, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l1(Ref.BooleanRef booleanRef, ValueAnimator valueAnimator, boolean z) {
        if (z && !booleanRef.element) {
            booleanRef.element = true;
            valueAnimator.start();
        } else if (!z && booleanRef.element) {
            booleanRef.element = false;
            valueAnimator.cancel();
        }
        return Unit.INSTANCE;
    }

    public static final Unit m0(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final void m1(ImageView imageView) {
        Drawable drawable;
        int i = R$id.watch_face_redeem_dots_spread_played;
        Object tag = imageView.getTag(i);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool) || (drawable = imageView.getContext().getDrawable(R$drawable.watch_face_redeem_dots_spread)) == null) {
            return;
        }
        imageView.setTag(i, bool);
        if (!(drawable instanceof AnimatedImageDrawable)) {
            imageView.setImageDrawable(drawable);
            d1(imageView);
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawable;
        animatedImageDrawable.setRepeatCount(0);
        imageView.setImageDrawable(drawable);
        d1(imageView);
        animatedImageDrawable.start();
    }

    public static final Unit n0(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final void n1(String str, Proto.DeviceInfo deviceInfo) {
        if (str == null || StringsKt.isBlank(str) || deviceInfo == null) {
            return;
        }
        com.bumptech.glide.a.t(jf8.a()).x(str).c0(deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight()).c().f(ta6.d).U0();
    }

    public static final Unit o0(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static final float o1(float f) {
        float f2;
        float f3;
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (fCoerceIn <= 0.5f) {
            f2 = (fCoerceIn / 0.5f) * 0.29999995f;
            f3 = 1.2f;
        } else {
            f2 = ((fCoerceIn - 0.5f) / 0.5f) * (-0.5f);
            f3 = 1.5f;
        }
        return f2 + f3;
    }

    public static final Unit p0(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    @Composable
    public static final Modifier p1(Modifier modifier, Proto.DeviceInfo deviceInfo, Composer composer, int i) {
        Modifier modifierM589height3ABfNKs;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-429367407, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.redeemPreviewSize (RedeemScreen.kt:745)");
        }
        if (zuo.a.c(deviceInfo)) {
            composer.startReplaceGroup(-871637127);
            modifierM589height3ABfNKs = SizeKt.m603size3ABfNKs(modifier, PrimitiveResources_androidKt.dimensionResource(R$dimen.watch_face_flyer_id_container_size, composer, 0));
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-871540872);
            modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier, PrimitiveResources_androidKt.dimensionResource(R$dimen.watch_face_base_watch_face_view_bg_width, composer, 0)), PrimitiveResources_androidKt.dimensionResource(R$dimen.watch_face_base_watch_face_view_bg_height, composer, 0));
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierM589height3ABfNKs;
    }

    public static final Unit q0(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    public static final void q1(WatchFaceView watchFaceView) {
        if (watchFaceView.findViewWithTag("redeem_dots_overlay") != null) {
            return;
        }
        WindowVisibilityImageView windowVisibilityImageViewC = watchFaceView.c();
        windowVisibilityImageViewC.setTag("redeem_dots_overlay");
        windowVisibilityImageViewC.setAlpha(0.0f);
        Intrinsics.checkNotNull(windowVisibilityImageViewC);
        r1(windowVisibilityImageViewC);
        com.bumptech.glide.a.u(windowVisibilityImageViewC).v(Integer.valueOf(R$drawable.watch_face_redeem_dots)).w0(new c(windowVisibilityImageViewC)).I0(windowVisibilityImageViewC);
        h1(windowVisibilityImageViewC);
    }

    public static final Unit r0(float f, float f2, float f3, boolean z, boolean z2, int i, Composer composer, int i2) {
        l0(f, f2, f3, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void r1(final ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.gqg
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                RedeemScreenKt.s1(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        imageView.post(new Runnable() { // from class: com.oplus.aiunit.vision.hqg
            @Override // java.lang.Runnable
            public final void run() {
                RedeemScreenKt.t1(imageView);
            }
        });
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s0(@NotNull final com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c state, @NotNull final Function1<? super String, Unit> onCodeChanged, @NotNull final Function1<? super RedeemResourceResp, Unit> onApplyClick, @NotNull final Function1<? super RedeemResourceResp, Unit> onEditClick, @NotNull final Function0<Unit> onReloadClick, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCodeChanged, "onCodeChanged");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onEditClick, "onEditClick");
        Intrinsics.checkNotNullParameter(onReloadClick, "onReloadClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-703599932);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCodeChanged) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onApplyClick) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onEditClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onReloadClick) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-703599932, i2, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemScreen (RedeemScreen.kt:129)");
            }
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalSoftwareKeyboardController());
            Boolean boolValueOf = Boolean.valueOf(state instanceof c.Downloading);
            int i3 = i2 & 14;
            boolean zChanged = (i3 == 4) | composerStartRestartGroup.changed(softwareKeyboardController);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new RedeemScreenKt$RedeemScreen$1$1(state, softwareKeyboardController, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.mpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.t0((AnimatedContentTransitionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.xpg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.u0((com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            AnimatedContentKt.AnimatedContent(state, modifierFillMaxSize$default2, function1, null, "redeemState", (Function1) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(-1503352826, true, new Function4() { // from class: com.oplus.aiunit.vision.iqg
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return RedeemScreenKt.v0(onCodeChanged, onApplyClick, onEditClick, onReloadClick, (AnimatedContentScope) obj, (com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i3 | 1794480, 8);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mqg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedeemScreenKt.w0(state, onCodeChanged, onApplyClick, onEditClick, onReloadClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void s1(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        d1((ImageView) view);
    }

    public static final ContentTransform t0(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return (((AnimatedContent.getInitialState() instanceof c.Input) && (AnimatedContent.getTargetState() instanceof c.Downloading)) || ((AnimatedContent.getInitialState() instanceof c.Downloading) && (AnimatedContent.getTargetState() instanceof c.Success))) ? AnimatedContentKt.togetherWith(EnterTransition.INSTANCE.getNone(), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null)) : AnimatedContentKt.togetherWith(EnterTransition.INSTANCE.getNone(), ExitTransition.INSTANCE.getNone());
    }

    public static final void t1(ImageView imageView) {
        d1(imageView);
    }

    public static final Object u0(com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Reflection.getOrCreateKotlinClass(it.getClass());
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v0(Function1 function1, Function1 function12, Function1 function13, Function0 function0, AnimatedContentScope AnimatedContent, com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c screenState, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1503352826, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemScreen.<anonymous>.<anonymous> (RedeemScreen.kt:155)");
        }
        if (screenState instanceof c.Input) {
            composer.startReplaceGroup(-1613051346);
            U((c.Input) screenState, function1, composer, 0);
            composer.endReplaceGroup();
        } else if (screenState instanceof c.Downloading) {
            composer.startReplaceGroup(-1613048507);
            Q((c.Downloading) screenState, composer, 0);
            composer.endReplaceGroup();
        } else if (screenState instanceof c.Success) {
            composer.startReplaceGroup(-1613046052);
            G0((c.Success) screenState, function12, function13, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (!(screenState instanceof c.LoadFailed)) {
                composer.startReplaceGroup(-1613053010);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-1613042794);
            X(function0, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit w0(com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar, Function1 function1, Function1 function12, Function1 function13, Function0 function0, int i, Composer composer, int i2) {
        s0(cVar, function1, function12, function13, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x0(final String str, final Proto.DeviceInfo deviceInfo, final float f, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z2;
        Object objRememberedValue;
        boolean z3;
        Object objRememberedValue2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1672536779);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(deviceInfo) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1672536779, i3, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemSuccessPreview (RedeemScreen.kt:670)");
                }
                int i5 = i3 & 112;
                int i6 = i3 & 14;
                int i7 = i3 & 896;
                z2 = (i5 != 32) | (i6 != 4) | (i7 != 256);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ppg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.y0(deviceInfo, str, f, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                z3 = (i5 != 32) | (i6 != 4) | ((i3 & 7168) != 2048) | (i7 != 256);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.qpg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.z0(str, deviceInfo, z, f, (WatchFaceView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                AndroidView_androidKt.AndroidView(function1, modifier4, (Function1) objRememberedValue2, composerStartRestartGroup, (i3 >> 9) & 112, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rpg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RedeemScreenKt.A0(str, deviceInfo, f, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 24576;
        modifier2 = modifier;
        if ((i3 & 9363) == 9362) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            int i52 = i3 & 112;
            int i62 = i3 & 14;
            int i72 = i3 & 896;
            z2 = (i52 != 32) | (i62 != 4) | (i72 != 256);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ppg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemScreenKt.y0(deviceInfo, str, f, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                Function1 function12 = (Function1) objRememberedValue;
                if (i62 != 4) {
                }
                z3 = (i52 != 32) | (i62 != 4) | ((i3 & 7168) != 2048) | (i72 != 256);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.qpg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RedeemScreenKt.z0(str, deviceInfo, z, f, (WatchFaceView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    AndroidView_androidKt.AndroidView(function12, modifier4, (Function1) objRememberedValue2, composerStartRestartGroup, (i3 >> 9) & 112, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier4;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final WatchFaceView y0(Proto.DeviceInfo deviceInfo, String str, float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WatchFaceView watchFaceView = new WatchFaceView(context);
        watchFaceView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        watchFaceView.setWatchFaceInfo(deviceInfo);
        watchFaceView.f(deviceInfo);
        f1(watchFaceView, str, deviceInfo);
        WindowVisibilityImageView windowVisibilityImageViewC = watchFaceView.c();
        windowVisibilityImageViewC.setTag("redeem_dots_overlay");
        windowVisibilityImageViewC.setAlpha(0.0f);
        Intrinsics.checkNotNull(windowVisibilityImageViewC);
        r1(windowVisibilityImageViewC);
        e1(watchFaceView);
        b1(watchFaceView, f);
        return watchFaceView;
    }

    public static final Unit z0(String str, Proto.DeviceInfo deviceInfo, boolean z, float f, WatchFaceView watchFaceView) {
        Intrinsics.checkNotNullParameter(watchFaceView, "watchFaceView");
        String str2 = str == null ? "" : str;
        int i = R$id.fl_watch_face;
        if (!Intrinsics.areEqual(watchFaceView.getTag(i), str2)) {
            watchFaceView.setTag(i, str2);
            f1(watchFaceView, str, deviceInfo);
        }
        ImageView imageView = (ImageView) watchFaceView.findViewWithTag("redeem_dots_overlay");
        if (imageView != null) {
            if (z) {
                imageView.setAlpha(1.0f);
                m1(imageView);
            } else {
                imageView.setAlpha(0.0f);
            }
        }
        b1(watchFaceView, f);
        return Unit.INSTANCE;
    }
}
