package com.heytap.sports.realtimeui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.button.COUIButton;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimeControlPanelKt;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.RealtimeControlPanelVisualSpec;
import com.oplus.aiunit.vision.RealtimeControlState;
import com.oplus.aiunit.vision.dof;
import com.oplus.aiunit.vision.mof;
import com.oplus.aiunit.vision.tof;
import com.oplus.aiunit.vision.vof;
import com.oplus.aiunit.vision.w42;
import com.support.appcompat.R$attr;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b>\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001as\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0015H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aE\u0010'\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b'\u0010(\u001aA\u0010*\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\b*\u0010+\u001aA\u0010-\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\b-\u0010+\u001a7\u0010/\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00170$H\u0003¢\u0006\u0004\b/\u00100\u001a%\u00102\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170$H\u0003¢\u0006\u0004\b2\u00103\u001aM\u00107\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b7\u00108\u001a=\u00109\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0006\u00105\u001a\u00020\u0001H\u0003¢\u0006\u0004\b9\u0010:\u001aG\u0010B\u001a\u00020\u0017*\u00020;2\u0006\u00104\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010@\u001a\u00020\u00012\b\b\u0002\u0010A\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010C\u001a/\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020D2\u0006\u0010?\u001a\u00020>2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\bG\u0010H\u001am\u0010N\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u00105\u001a\u00020\u00012\b\b\u0002\u0010L\u001a\u00020K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00170$H\u0003¢\u0006\u0004\bN\u0010O\u001a/\u0010P\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00192\u0006\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020\u00062\u0006\u0010L\u001a\u00020KH\u0003¢\u0006\u0004\bP\u0010Q\u001a'\u0010S\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010U\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0019H\u0003¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010W\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0019H\u0003¢\u0006\u0004\bW\u0010V\"\u0014\u0010Z\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u0014\u0010\\\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010Y\"\u0014\u0010^\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010Y\"\u0014\u0010`\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010Y\"\u0014\u0010b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010Y\"\u0014\u0010d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010Y\"\u0014\u0010f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010Y\"\u0014\u0010h\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010Y\"\u0014\u0010j\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010Y\"\u0014\u0010l\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010Y\"\u001a\u0010p\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010Y\u001a\u0004\bn\u0010o\"\u001a\u0010u\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u001a\u0010x\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bv\u0010r\u001a\u0004\bw\u0010t\"\u0014\u0010z\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010r\"\u0014\u0010|\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010r\"\u0014\u0010~\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010r\"\u0015\u0010\u0080\u0001\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010r¨\u0006\u0089\u0001²\u0006\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0082\u0001\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0083\u0001\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0084\u0001\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0085\u0001\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0086\u0001\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0087\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0088\u0001\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/core/SpringSpec;", "", "h1", "()Landroidx/compose/animation/core/SpringSpec;", "", "isDarkTheme", "Landroidx/compose/ui/graphics/Color;", "e1", "(Z)J", "glyphSizePx", "textSizePx", "", "f1", "(FF)I", "contentWidthPx", "glyphGapPx", "labelWidthPx", "g1", "(FIIF)Z", "Lcom/oplus/aiunit/vision/fof;", "controlState", "Lkotlin/Function1;", "Lcom/heytap/sports/realtimeui/RealtimePanelState;", "", "onPanelStateChange", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", "holdProgressOverride", "onExpansionProgressChange", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/oplus/aiunit/vision/fof;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/Float;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "enabled", "Landroidx/compose/foundation/gestures/DraggableState;", "state", "Lkotlin/Function0;", "onDragStarted", "onDragStopped", "i1", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/gestures/DraggableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "onExpand", "H", "(Lcom/oplus/aiunit/vision/fof;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "onCollapse", "M", "onUnlock", "P", "(Lcom/oplus/aiunit/vision/fof;ZLjava/lang/Float;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "onClick", "K", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", Constants.EXTRA_INTENT_ACTION, "disabledAlpha", "highlighted", "D0", "(Lcom/heytap/sports/realtimeui/RealtimeAction;ZFZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "J0", "(Lcom/heytap/sports/realtimeui/RealtimeAction;ZZLkotlin/jvm/functions/Function0;FLandroidx/compose/runtime/Composer;I)V", "Lcom/coui/appcompat/button/COUIButton;", "background", DownloadService.KEY_FOREGROUND, "", "label", "glyphSizeDp", "marqueeLabel", "Z0", "(Lcom/coui/appcompat/button/COUIButton;Lcom/heytap/sports/realtimeui/RealtimeAction;JJLjava/lang/String;FZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "", "b1", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;IF)Ljava/lang/CharSequence;", "progressColor", "progressOverride", "Landroidx/compose/ui/unit/Dp;", "glyphSize", "onConfirmed", "v0", "(Landroidx/compose/ui/Modifier;Lcom/heytap/sports/realtimeui/RealtimeAction;ZJJJLjava/lang/Float;FFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "A0", "(Lcom/heytap/sports/realtimeui/RealtimeAction;Ljava/lang/String;JFLandroidx/compose/runtime/Composer;I)V", "color", "R", "(Lcom/heytap/sports/realtimeui/RealtimeAction;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "c1", "(Lcom/heytap/sports/realtimeui/RealtimeAction;)I", "d1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "ControlGreen", "b", "ControlGray", "c", "ControlDarkPanel", "d", "ControlDarkGray", "e", "ControlDarkPrimary", "f", "ControlDarkDragBar", "g", "ControlRed", CmcdData.STREAMING_FORMAT_HLS, "ControlDarkRed", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "ControlRedProgress", "j", "LockedControlGray", "k", "getLockedControlProgress", "()J", "LockedControlProgress", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "getCollapsedControlGlyphSize", "()F", "CollapsedControlGlyphSize", CmcdData.OBJECT_TYPE_MANIFEST, "getExpandedControlGlyphSize", "ExpandedControlGlyphSize", "n", "CollapsedPanelHeight", "o", "ExpandedPanelHeight", TtmlNode.TAG_P, "LockedPanelHeight", "q", "ControlPanelFlingThreshold", "pendingPanelState", "panelHeightPx", "isDragging", "releaseHeightVelocityPx", "dragStartHeightPx", "dragAccumulatedYPx", "dragInitialState", "pressed", "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeControlPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeControlPanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,954:1\n1116#2,6:955\n1116#2,6:963\n1116#2,6:969\n1116#2,6:975\n1116#2,6:981\n1116#2,6:987\n1116#2,6:993\n1116#2,6:999\n1116#2,6:1005\n1116#2,6:1011\n1116#2,6:1017\n1116#2,6:1023\n1116#2,6:1029\n1116#2,6:1035\n1116#2,6:1041\n1116#2,6:1047\n1116#2,6:1089\n1116#2,6:1173\n1116#2,6:1230\n1116#2,6:1285\n1116#2,6:1291\n1116#2,6:1332\n1116#2,6:1338\n1116#2,6:1387\n1116#2,6:1393\n1116#2,6:1404\n1116#2,6:1410\n1116#2,6:1416\n1116#2,6:1422\n1116#2,6:1428\n1116#2,6:1474\n1116#2,6:1574\n1116#2,6:1621\n74#3:961\n1#4:962\n154#5:1053\n154#5:1100\n154#5:1136\n154#5:1137\n154#5:1171\n154#5:1172\n154#5:1190\n154#5:1226\n154#5:1229\n154#5:1242\n154#5:1277\n154#5:1283\n154#5:1284\n154#5:1349\n154#5:1350\n154#5:1351\n154#5:1473\n154#5:1511\n174#5:1538\n174#5:1585\n154#5:1635\n154#5:1636\n154#5:1637\n154#5:1638\n154#5:1639\n154#5:1640\n68#6,6:1054\n74#6:1088\n78#6:1099\n69#6,5:1243\n74#6:1276\n78#6:1282\n68#6,6:1297\n74#6:1331\n78#6:1348\n68#6,6:1352\n74#6:1386\n78#6:1403\n69#6,5:1434\n74#6:1467\n78#6:1472\n68#6,6:1539\n74#6:1573\n78#6:1584\n68#6,6:1586\n74#6:1620\n78#6:1631\n78#7,11:1060\n91#7:1098\n78#7,11:1107\n78#7,11:1140\n91#7:1183\n91#7:1188\n78#7,11:1197\n91#7:1240\n78#7,11:1248\n91#7:1281\n78#7,11:1303\n91#7:1347\n78#7,11:1358\n91#7:1402\n78#7,11:1439\n91#7:1471\n78#7,11:1482\n91#7:1515\n78#7,11:1545\n91#7:1583\n78#7,11:1592\n91#7:1630\n456#8,8:1071\n464#8,3:1085\n467#8,3:1095\n456#8,8:1118\n464#8,3:1132\n456#8,8:1151\n464#8,3:1165\n467#8,3:1180\n467#8,3:1185\n456#8,8:1208\n464#8,3:1222\n467#8,3:1237\n456#8,8:1259\n464#8,3:1273\n467#8,3:1278\n456#8,8:1314\n464#8,3:1328\n467#8,3:1344\n456#8,8:1369\n464#8,3:1383\n467#8,3:1399\n456#8,8:1450\n464#8,3:1464\n467#8,3:1468\n456#8,8:1493\n464#8,3:1507\n467#8,3:1512\n456#8,8:1556\n464#8,3:1570\n467#8,3:1580\n456#8,8:1603\n464#8,3:1617\n467#8,3:1627\n3737#9,6:1079\n3737#9,6:1126\n3737#9,6:1159\n3737#9,6:1216\n3737#9,6:1267\n3737#9,6:1322\n3737#9,6:1377\n3737#9,6:1458\n3737#9,6:1501\n3737#9,6:1564\n3737#9,6:1611\n74#10,6:1101\n80#10:1135\n84#10:1189\n74#10,6:1191\n80#10:1225\n84#10:1241\n91#11,2:1138\n93#11:1168\n97#11:1184\n91#11,2:1480\n93#11:1510\n97#11:1516\n1878#12,2:1169\n1880#12:1179\n1878#12,2:1227\n1880#12:1236\n81#13:1517\n107#13,2:1518\n81#13:1520\n107#13,2:1521\n81#13:1523\n107#13,2:1524\n81#13:1526\n107#13,2:1527\n81#13:1529\n107#13,2:1530\n81#13:1532\n107#13,2:1533\n81#13:1535\n107#13,2:1536\n81#13:1632\n107#13,2:1633\n*S KotlinDebug\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeControlPanelKt\n*L\n142#1:955,6\n150#1:963,6\n157#1:969,6\n158#1:975,6\n159#1:981,6\n160#1:987,6\n161#1:993,6\n162#1:999,6\n164#1:1005,6\n169#1:1011,6\n187#1:1017,6\n190#1:1023,6\n194#1:1029,6\n199#1:1035,6\n222#1:1041,6\n229#1:1047,6\n260#1:1089,6\n349#1:1173,6\n381#1:1230,6\n429#1:1285,6\n454#1:1291,6\n465#1:1332,6\n476#1:1338,6\n549#1:1387,6\n550#1:1393,6\n805#1:1404,6\n806#1:1410,6\n807#1:1416,6\n825#1:1422,6\n850#1:1428,6\n892#1:1474,6\n274#1:1574,6\n291#1:1621,6\n144#1:961\n250#1:1053\n331#1:1100\n336#1:1136\n338#1:1137\n351#1:1171\n352#1:1172\n370#1:1190\n374#1:1226\n376#1:1229\n399#1:1242\n404#1:1277\n424#1:1283\n425#1:1284\n522#1:1349\n540#1:1350\n542#1:1351\n891#1:1473\n897#1:1511\n268#1:1538\n285#1:1585\n94#1:1635\n95#1:1636\n96#1:1637\n97#1:1638\n98#1:1639\n99#1:1640\n212#1:1054,6\n212#1:1088\n212#1:1099\n398#1:1243,5\n398#1:1276\n398#1:1282\n449#1:1297,6\n449#1:1331\n449#1:1348\n538#1:1352,6\n538#1:1386\n538#1:1403\n845#1:1434,5\n845#1:1467\n845#1:1472\n265#1:1539,6\n265#1:1573\n265#1:1584\n282#1:1586,6\n282#1:1620\n282#1:1631\n212#1:1060,11\n212#1:1098\n330#1:1107,11\n335#1:1140,11\n335#1:1183\n330#1:1188\n369#1:1197,11\n369#1:1240\n398#1:1248,11\n398#1:1281\n449#1:1303,11\n449#1:1347\n538#1:1358,11\n538#1:1402\n845#1:1439,11\n845#1:1471\n888#1:1482,11\n888#1:1515\n265#1:1545,11\n265#1:1583\n282#1:1592,11\n282#1:1630\n212#1:1071,8\n212#1:1085,3\n212#1:1095,3\n330#1:1118,8\n330#1:1132,3\n335#1:1151,8\n335#1:1165,3\n335#1:1180,3\n330#1:1185,3\n369#1:1208,8\n369#1:1222,3\n369#1:1237,3\n398#1:1259,8\n398#1:1273,3\n398#1:1278,3\n449#1:1314,8\n449#1:1328,3\n449#1:1344,3\n538#1:1369,8\n538#1:1383,3\n538#1:1399,3\n845#1:1450,8\n845#1:1464,3\n845#1:1468,3\n888#1:1493,8\n888#1:1507,3\n888#1:1512,3\n265#1:1556,8\n265#1:1570,3\n265#1:1580,3\n282#1:1603,8\n282#1:1617,3\n282#1:1627,3\n212#1:1079,6\n330#1:1126,6\n335#1:1159,6\n369#1:1216,6\n398#1:1267,6\n449#1:1322,6\n538#1:1377,6\n845#1:1458,6\n888#1:1501,6\n265#1:1564,6\n282#1:1611,6\n330#1:1101,6\n330#1:1135\n330#1:1189\n369#1:1191,6\n369#1:1225\n369#1:1241\n335#1:1138,2\n335#1:1168\n335#1:1184\n888#1:1480,2\n888#1:1510\n888#1:1516\n340#1:1169,2\n340#1:1179\n375#1:1227,2\n375#1:1236\n150#1:1517\n150#1:1518,2\n157#1:1520\n157#1:1521,2\n158#1:1523\n158#1:1524,2\n159#1:1526\n159#1:1527,2\n160#1:1529\n160#1:1530,2\n161#1:1532\n161#1:1533,2\n162#1:1535\n162#1:1536,2\n805#1:1632\n805#1:1633,2\n*E\n"})
/* loaded from: classes7.dex */
public final class RealtimeControlPanelKt {
    public static final long a = ColorKt.Color(4280804712L);
    public static final long b = ColorKt.Color(4293651435L);
    public static final long c = ColorKt.Color(4280163870L);
    public static final long d = ColorKt.Color(452984831);
    public static final long e = ColorKt.Color(3875536895L);
    public static final long f = ColorKt.Color(1090519039);
    public static final long g = ColorKt.Color(4292556844L);
    public static final long h = ColorKt.Color(4294929505L);
    public static final long i = ColorKt.Color(651900972);
    public static final long j = ColorKt.Color(335544320);
    public static final long k = ColorKt.Color(4282137660L);
    public static final float l = Dp.m4370constructorimpl(28);
    public static final float m = Dp.m4370constructorimpl(24);
    public static final float n = Dp.m4370constructorimpl(132);
    public static final float o = Dp.m4370constructorimpl(392);
    public static final float p = Dp.m4370constructorimpl(108);
    public static final float q = Dp.m4370constructorimpl(720);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[RealtimePanelState.values().length];
            try {
                iArr[RealtimePanelState.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimePanelState.EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RealtimePanelState.LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RealtimeAction.values().length];
            try {
                iArr2[RealtimeAction.LOCK_INTERACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RealtimeAction.UNLOCK_INTERACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RealtimeAction.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RealtimeAction.RESUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RealtimeAction.SWITCH_TO_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RealtimeAction.OPEN_SETTINGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RealtimeAction.STOP_LOCAL_DISPLAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[RealtimeAction.REQUEST_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RealtimeControlGlyph.values().length];
            try {
                iArr3[RealtimeControlGlyph.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[RealtimeControlGlyph.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[RealtimeControlGlyph.LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[RealtimeControlGlyph.UNLOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[RealtimeControlGlyph.FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[RealtimeControlGlyph.SETTINGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[RealtimeControlGlyph.STOP_LOCAL_DISPLAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[RealtimeControlGlyph.END.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void A0(final RealtimeAction realtimeAction, final String str, final long j2, final float f2, Composer composer, final int i2) {
        int i3;
        String str2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-247141452);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(realtimeAction.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-247141452, i3, -1, "com.heytap.sports.realtimeui.RealtimeMarqueeActionLabel (RealtimeControlPanel.kt:882)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.anf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeControlPanelKt.B0((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierClearAndSetSemantics = SemanticsModifierKt.clearAndSetSemantics(modifierM556paddingVpY3zN4$default, (Function1) objRememberedValue);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierClearAndSetSemantics);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = i3 >> 3;
            R(realtimeAction, j2, SizeKt.m603size3ABfNKs(companion, f2), composerStartRestartGroup, (i3 & 14) | (i4 & 112));
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(str2, BasicMarqueeKt.m208basicMarquee1Mj1MLw$default(rowScopeInstance.weight(companion, 1.0f, false), Integer.MAX_VALUE, 0, 0, 0, null, 0.0f, 62, null), j2, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), mof.b(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4311getClipgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680 | (i4 & 14) | (i3 & 896), 3504, 116624);
            composerStartRestartGroup = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bnf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.C0(realtimeAction, str, j2, f2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit B0(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit C0(RealtimeAction realtimeAction, String str, long j2, float f2, int i2, Composer composer, int i3) {
        A0(realtimeAction, str, j2, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void D0(final RealtimeAction realtimeAction, final boolean z, final float f2, final boolean z2, final boolean z3, final Function0<Unit> function0, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Function0<Unit> function02;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1604418249);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(realtimeAction.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            function02 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : 65536;
        } else {
            function02 = function0;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1604418249, i3, -1, "com.heytap.sports.realtimeui.RealtimeRoundAction (RealtimeControlPanel.kt:444)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(d1(realtimeAction), composerStartRestartGroup, 0);
            final long jM2085getBlack0d7_KjU = (!z3 && z2) ? e : Color.INSTANCE.m2085getBlack0d7_KjU();
            final long j2 = z3 ? a : z2 ? d : b;
            Modifier modifierAlpha = AlphaKt.alpha(modifier, z ? 1.0f : f2);
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            int i4 = i3 & 112;
            boolean zChanged = composerStartRestartGroup.changed(strStringResource) | (i4 == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.bof
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeControlPanelKt.E0(strStringResource, z, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierAlpha, false, (Function1) objRememberedValue, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierSemantics$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(5004770);
            boolean z4 = (57344 & i3) == 16384;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.wmf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeControlPanelKt.F0(z3, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1224400529);
            boolean zChanged2 = (i4 == 32) | ((i3 & 14) == 4) | composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(jM2085getBlack0d7_KjU) | ((i3 & 458752) == 131072);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                final Function0<Unit> function03 = function02;
                Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.xmf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeControlPanelKt.G0(realtimeAction, j2, jM2085getBlack0d7_KjU, z, function03, (COUIButton) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function12);
                objRememberedValue3 = function12;
            }
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            AndroidView_androidKt.AndroidView(function1, modifierFillMaxSize$default, (Function1) objRememberedValue3, composer2, 48, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ymf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.I0(realtimeAction, z, f2, z2, z3, function0, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit E0(String str, boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m3715setRolekuIjeqM(semantics, Role.INSTANCE.m3699getButtono7Vup1c());
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        if (!z) {
            SemanticsPropertiesKt.disabled(semantics);
        }
        return Unit.INSTANCE;
    }

    public static final COUIButton F0(boolean z, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new COUIButton(context, null, z ? R$attr.couiButtonColorfulDefaultStyle : R$attr.couiButtonColorfulWhiteStyle);
    }

    public static final Unit G0(RealtimeAction realtimeAction, long j2, long j3, final boolean z, final Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        a1(button, realtimeAction, j2, j3, null, l, false, 32, null);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.enf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RealtimeControlPanelKt.H0(z, function0, view);
            }
        });
        button.setEnabled(true);
        button.setClickable(z);
        button.setFocusable(z);
        button.setImportantForAccessibility(z ? 0 : 2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void H(final RealtimeControlState realtimeControlState, final boolean z, final Function0<Unit> function0, final Function1<? super RealtimeAction, Unit> function1, Composer composer, final int i2) {
        float f2;
        boolean z2;
        boolean z3 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(2140243951);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(realtimeControlState) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2140243951, i4, -1, "com.heytap.sports.realtimeui.CollapsedControls (RealtimeControlPanel.kt:327)");
            }
            List<RealtimeAction> listA = dof.a.a(realtimeControlState);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            K(z3, function0, composerStartRestartGroup, (i4 >> 3) & 126);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            float f3 = 24;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(modifierFillMaxWidth$default, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), 0.0f, 8, null);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl(8));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-1419785442);
            int i5 = 0;
            for (Object obj : listA) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final RealtimeAction realtimeAction = (RealtimeAction) obj;
                boolean zD = dof.a.d(realtimeControlState, realtimeAction);
                float fD = vof.d(realtimeControlState.getPhase());
                Modifier modifierM589height3ABfNKs = i5 == 1 ? SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m4370constructorimpl(56)) : SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(56));
                if (i5 == 1) {
                    f2 = fD;
                    z2 = true;
                } else {
                    f2 = fD;
                    z2 = false;
                }
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                boolean zChanged = ((i4 & 7168) == 2048) | composerStartRestartGroup.changed(realtimeAction.ordinal());
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.wnf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RealtimeControlPanelKt.I(function1, realtimeAction);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                D0(realtimeAction, zD, f2, z3, z2, (Function0) objRememberedValue, modifierM589height3ABfNKs, composerStartRestartGroup, (i4 << 6) & 7168);
                z3 = z;
                i5 = i6;
            }
            composerStartRestartGroup.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xnf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RealtimeControlPanelKt.J(realtimeControlState, z, function0, function1, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void H0(boolean z, Function0 function0, View view) {
        if (z) {
            function0.invoke();
        }
    }

    public static final Unit I(Function1 function1, RealtimeAction realtimeAction) {
        function1.invoke(realtimeAction);
        return Unit.INSTANCE;
    }

    public static final Unit I0(RealtimeAction realtimeAction, boolean z, float f2, boolean z2, boolean z3, Function0 function0, Modifier modifier, int i2, Composer composer, int i3) {
        D0(realtimeAction, z, f2, z2, z3, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit J(RealtimeControlState realtimeControlState, boolean z, Function0 function0, Function1 function1, int i2, Composer composer, int i3) {
        H(realtimeControlState, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J0(final RealtimeAction realtimeAction, final boolean z, final boolean z2, final Function0<Unit> function0, final float f2, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1132430091);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(realtimeAction.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1132430091, i3, -1, "com.heytap.sports.realtimeui.RealtimeSheetAction (RealtimeControlPanel.kt:508)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(d1(realtimeAction), composerStartRestartGroup, 0);
            boolean z3 = realtimeAction == RealtimeAction.PAUSE || realtimeAction == RealtimeAction.RESUME;
            boolean z4 = realtimeAction == RealtimeAction.REQUEST_END;
            long jM2085getBlack0d7_KjU = (z4 && z2) ? h : z4 ? g : (!z2 || z3) ? Color.INSTANCE.m2085getBlack0d7_KjU() : e;
            long j2 = z3 ? a : z2 ? d : b;
            if (z4) {
                composerStartRestartGroup.startReplaceableGroup(-742560902);
                int i4 = i3 << 3;
                v0(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(24), 0.0f, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(56)), realtimeAction, z, j2, jM2085getBlack0d7_KjU, i, null, f2, m, function0, composerStartRestartGroup, (i4 & 896) | (i4 & 112) | 100859910 | ((i3 << 9) & 29360128) | ((i3 << 18) & 1879048192), 64);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                final long j3 = jM2085getBlack0d7_KjU;
                final long j4 = j2;
                composerStartRestartGroup.startReplaceableGroup(-742072404);
                final int i5 = z3 ? R$attr.couiButtonColorfulDefaultStyle : R$attr.couiButtonColorfulWhiteStyle;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierAlpha = AlphaKt.alpha(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(24), 0.0f, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(56)), z ? 1.0f : f2);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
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
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(i5);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ynf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RealtimeControlPanelKt.K0(i5, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                boolean zChanged2 = composerStartRestartGroup.changed(j4) | ((i3 & 14) == 4) | composerStartRestartGroup.changed(j3) | composerStartRestartGroup.changed(strStringResource) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.znf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RealtimeControlPanelKt.L0(realtimeAction, j4, j3, strStringResource, z, function0, (tof) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue2 = function12;
                }
                composerStartRestartGroup.endReplaceableGroup();
                AndroidView_androidKt.AndroidView(function1, modifierFillMaxSize$default, (Function1) objRememberedValue2, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.aof
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.N0(realtimeAction, z, z2, function0, f2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void K(final boolean z, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(731309071);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(731309071, i3, -1, "com.heytap.sports.realtimeui.DragBar (RealtimeControlPanel.kt:420)");
            }
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(36)), Dp.m4370constructorimpl(4)), RoundedCornerShapeKt.RoundedCornerShape(50)), z ? f : ColorKt.Color(855638016), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            BoxKt.Box(ClickableKt.m234clickableO2vRcR0$default(modifierM202backgroundbw27NRU$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0, 28, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zmf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.L(z, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final tof K0(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new tof(context, i2);
    }

    public static final Unit L(boolean z, Function0 function0, int i2, Composer composer, int i3) {
        K(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit L0(RealtimeAction realtimeAction, long j2, long j3, String str, final boolean z, final Function0 function0, tof button) {
        Intrinsics.checkNotNullParameter(button, "button");
        Z0(button, realtimeAction, j2, j3, str, m, true);
        button.setContentDescription(str);
        button.z(z);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cnf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RealtimeControlPanelKt.M0(z, function0, view);
            }
        });
        button.setEnabled(true);
        button.setClickable(z);
        button.setFocusable(z);
        button.setImportantForAccessibility(0);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void M(final RealtimeControlState realtimeControlState, final boolean z, final Function0<Unit> function0, final Function1<? super RealtimeAction, Unit> function1, Composer composer, final int i2) {
        boolean z2 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-225587987);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(realtimeControlState) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225587987, i4, -1, "com.heytap.sports.realtimeui.ExpandedControls (RealtimeControlPanel.kt:366)");
            }
            List<RealtimeAction> listC = dof.a.c(realtimeControlState);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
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
            K(z2, function0, composerStartRestartGroup, (i4 >> 3) & 126);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(24)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-115704560);
            int i5 = 0;
            for (Object obj : listC) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final RealtimeAction realtimeAction = (RealtimeAction) obj;
                if (i5 > 0) {
                    composerStartRestartGroup.startReplaceableGroup(669803166);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-726611839);
                }
                composerStartRestartGroup.endReplaceableGroup();
                boolean zD = dof.a.d(realtimeControlState, realtimeAction);
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                boolean zChanged = ((i4 & 7168) == 2048) | composerStartRestartGroup.changed(realtimeAction.ordinal());
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vmf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RealtimeControlPanelKt.N(function1, realtimeAction);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                J0(realtimeAction, zD, z2, (Function0) objRememberedValue, vof.d(realtimeControlState.getPhase()), composerStartRestartGroup, (i4 << 3) & 896);
                z2 = z;
                i5 = i6;
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gnf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RealtimeControlPanelKt.O(realtimeControlState, z, function0, function1, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void M0(boolean z, Function0 function0, View view) {
        if (z) {
            function0.invoke();
        }
    }

    public static final Unit N(Function1 function1, RealtimeAction realtimeAction) {
        function1.invoke(realtimeAction);
        return Unit.INSTANCE;
    }

    public static final Unit N0(RealtimeAction realtimeAction, boolean z, boolean z2, Function0 function0, float f2, int i2, Composer composer, int i3) {
        J0(realtimeAction, z, z2, function0, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit O(RealtimeControlState realtimeControlState, boolean z, Function0 function0, Function1 function1, int i2, Composer composer, int i3) {
        M(realtimeControlState, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void P(final RealtimeControlState realtimeControlState, final boolean z, final Float f2, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Function0<Unit> function02;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1814918354);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(realtimeControlState) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            function02 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1814918354, i3, -1, "com.heytap.sports.realtimeui.LockedControl (RealtimeControlPanel.kt:395)");
            }
            dof dofVar = dof.a;
            RealtimeAction realtimeAction = (RealtimeAction) CollectionsKt.singleOrNull((List) dofVar.a(realtimeControlState));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            Alignment topCenter = Alignment.INSTANCE.getTopCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composerStartRestartGroup, 6);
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
            if (realtimeAction == RealtimeAction.UNLOCK_INTERACTION) {
                composerStartRestartGroup.startReplaceableGroup(1571722615);
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(312)), Dp.m4370constructorimpl(56));
                boolean zD = dofVar.d(realtimeControlState, realtimeAction);
                long jColor = z ? ColorKt.Color(4280953386L) : j;
                Color.Companion companion3 = Color.INSTANCE;
                v0(modifierM589height3ABfNKs, realtimeAction, zD, jColor, z ? companion3.m2096getWhite0d7_KjU() : companion3.m2085getBlack0d7_KjU(), e1(z), f2, vof.d(realtimeControlState.getPhase()), 0.0f, function02, composerStartRestartGroup, ((i3 << 12) & 3670016) | 6 | ((i3 << 18) & 1879048192), 256);
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(1555186378);
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.tnf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.Q(realtimeControlState, z, f2, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit Q(RealtimeControlState realtimeControlState, boolean z, Float f2, Function0 function0, int i2, Composer composer, int i3) {
        P(realtimeControlState, z, f2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void R(final RealtimeAction realtimeAction, final long j2, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        long j3;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2083527992);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(realtimeAction.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            j3 = j2;
            i3 |= composerStartRestartGroup.changed(j3) ? 32 : 16;
        } else {
            j3 = j2;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2083527992, i3, -1, "com.heytap.sports.realtimeui.RealtimeControlGlyphIcon (RealtimeControlPanel.kt:918)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(c1(realtimeAction), composerStartRestartGroup, 0), (String) null, modifier2, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, j3, 0, 2, null), composerStartRestartGroup, (i3 & 896) | 48, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dnf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeControlPanelKt.S(realtimeAction, j2, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit S(RealtimeAction realtimeAction, long j2, Modifier modifier, int i2, Composer composer, int i3) {
        R(realtimeAction, j2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void T(@NotNull final RealtimeControlState controlState, final boolean z, @NotNull final Function1<? super RealtimePanelState, Unit> onPanelStateChange, @NotNull final Function1<? super RealtimeAction, Unit> onAction, @Nullable Modifier modifier, @Nullable Float f2, @Nullable Function1<? super Float, Unit> function1, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Float f3;
        int i7;
        Function1<? super Float, Unit> function12;
        final Function1<? super Float, Unit> function13;
        Object objRememberedValue;
        Composer.Companion companion;
        final MutableState mutableState;
        final RealtimePanelState realtimePanelStateT0;
        int i8;
        float f4;
        Object objRememberedValue2;
        float f5;
        int i9;
        MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        Object objRememberedValue4;
        final MutableState mutableState4;
        Object objRememberedValue5;
        Object objRememberedValue6;
        MutableState mutableState5;
        Object objRememberedValue7;
        Modifier modifier3;
        boolean zChangedInstance;
        Object objRememberedValue8;
        boolean zChanged;
        Object objRememberedValue9;
        final MutableState mutableState6;
        final float fCoerceIn;
        boolean zChanged2;
        Object objRememberedValue10;
        boolean z2;
        RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpec;
        final Function1 function14;
        boolean zChanged3;
        Object objRememberedValue11;
        boolean zChanged4;
        Object objRememberedValue12;
        boolean zChanged5;
        Object objRememberedValue13;
        final MutableState mutableState7;
        final MutableState mutableState8;
        final MutableState mutableState9;
        final float f6;
        boolean zChanged6;
        Object objRememberedValue14;
        Modifier modifierM202backgroundbw27NRU$default;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Function1<? super Float, Unit> function15;
        final Modifier modifier4;
        final Float f7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(controlState, "controlState");
        Intrinsics.checkNotNullParameter(onPanelStateChange, "onPanelStateChange");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Composer composerStartRestartGroup = composer.startRestartGroup(1628698953);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(controlState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onPanelStateChange) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onAction) ? 2048 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i6 = 6;
                f3 = f2;
            } else {
                i6 = 6;
                f3 = f2;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= composerStartRestartGroup.changed(f3) ? 131072 : 65536;
                }
            }
            i7 = i3 & 64;
            if (i7 == 0) {
                i4 |= 1572864;
                function12 = function1;
            } else {
                function12 = function1;
                if ((i2 & 1572864) == 0) {
                    i4 |= composerStartRestartGroup.changedInstance(function12) ? 1048576 : 524288;
                }
            }
            if ((i4 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i5 != 0) {
                    f3 = null;
                }
                if (i7 == 0) {
                    composerStartRestartGroup.startReplaceableGroup(1849434622);
                    Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function1() { // from class: com.oplus.aiunit.vision.fnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.U(((Float) obj).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    function13 = (Function1) objRememberedValue15;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    function13 = function12;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1628698953, i4, -1, "com.heytap.sports.realtimeui.RealtimeControlPanel (RealtimeControlPanel.kt:142)");
                }
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                final float fMo305toPx0680j_4 = density.mo305toPx0680j_4(n);
                final float fMo305toPx0680j_42 = density.mo305toPx0680j_4(o);
                float fMo305toPx0680j_43 = density.mo305toPx0680j_4(p);
                final float fMo305toPx0680j_44 = density.mo305toPx0680j_4(q);
                float fCoerceAtLeast = RangesKt.coerceAtLeast(fMo305toPx0680j_42 - fMo305toPx0680j_4, 0.0f);
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue != companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue = mutableStateMutableStateOf$default;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                realtimePanelStateT0 = t0(mutableState);
                if (realtimePanelStateT0 == null) {
                    realtimePanelStateT0 = controlState.getPanelState();
                }
                i8 = a.$EnumSwitchMapping$0[realtimePanelStateT0.ordinal()];
                Float f8 = f3;
                if (i8 != 1) {
                    f4 = fMo305toPx0680j_4;
                } else if (i8 == 2) {
                    f4 = fMo305toPx0680j_42;
                } else {
                    if (i8 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f4 = fMo305toPx0680j_43;
                }
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 != companion.getEmpty()) {
                    f5 = fCoerceAtLeast;
                    i9 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f4), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    f5 = fCoerceAtLeast;
                    i9 = 2;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 != companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, i9, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue3 = mutableStateMutableStateOf$default2;
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 != companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, i9, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue4 = mutableStateMutableStateOf$default3;
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 != companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(f4), null, i9, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                    objRememberedValue5 = mutableStateMutableStateOf$default4;
                }
                MutableState mutableState10 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 != companion.getEmpty()) {
                    mutableState5 = mutableState10;
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableState5 = mutableState10;
                }
                final MutableState mutableState11 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 != companion.getEmpty()) {
                    modifier3 = modifier2;
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(controlState.getPanelState(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    modifier3 = modifier2;
                }
                MutableState mutableState12 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceableGroup();
                RealtimePanelState panelState = controlState.getPanelState();
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(controlState);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == companion.getEmpty()) {
                    objRememberedValue8 = new RealtimeControlPanelKt$RealtimeControlPanel$2$1(controlState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(panelState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                Float fValueOf = Float.valueOf(f4);
                Boolean boolValueOf = Boolean.valueOf(X(mutableState3));
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(f4);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue9 == companion.getEmpty()) {
                    objRememberedValue9 = new RealtimeControlPanelKt$RealtimeControlPanel$3$1(f4, mutableState3, mutableState2, mutableState4, null);
                    mutableState6 = mutableState2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    mutableState6 = mutableState2;
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(fValueOf, boolValueOf, (Function2) objRememberedValue9, composerStartRestartGroup, 0);
                float fMo301toDpu2uoSUM = density.mo301toDpu2uoSUM(V(mutableState6));
                fCoerceIn = f5 <= 0.0f ? RangesKt.coerceIn((V(mutableState6) - fMo305toPx0680j_4) / f5, 0.0f, 1.0f) : realtimePanelStateT0 == RealtimePanelState.EXPANDED ? 1.0f : 0.0f;
                RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpecE = vof.e(fCoerceIn);
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                zChanged2 = ((3670016 & i4) != 1048576) | composerStartRestartGroup.changed(fCoerceIn);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue10 == companion.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.inf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RealtimeControlPanelKt.h0(function13, fCoerceIn);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.SideEffect((Function0) objRememberedValue10, composerStartRestartGroup, 0);
                boolean z3 = realtimePanelStateT0 != RealtimePanelState.LOCKED;
                boolean z4 = realtimePanelStateT0 != RealtimePanelState.EXPANDED;
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                int i11 = i4 & 896;
                boolean z5 = z3;
                z2 = i11 != 256;
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (z2) {
                    realtimeControlPanelVisualSpec = realtimeControlPanelVisualSpecE;
                    if (objRememberedValue16 == companion.getEmpty()) {
                    }
                    function14 = (Function1) objRememberedValue16;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                    zChanged3 = composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(fMo305toPx0680j_42);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3 || objRememberedValue11 == companion.getEmpty()) {
                        objRememberedValue11 = new Function1() { // from class: com.oplus.aiunit.vision.knf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.j0(fMo305toPx0680j_4, fMo305toPx0680j_42, mutableState11, mutableState6, ((Float) obj).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    DraggableState draggableStateRememberDraggableState = DraggableKt.rememberDraggableState((Function1) objRememberedValue11, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                    zChanged4 = (i11 != 256) | composerStartRestartGroup.changed(realtimePanelStateT0.ordinal()) | composerStartRestartGroup.changed(function14) | ((i4 & 7168) != 2048);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4 || objRememberedValue12 == companion.getEmpty()) {
                        objRememberedValue12 = new Function1() { // from class: com.oplus.aiunit.vision.lnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.k0(onPanelStateChange, realtimePanelStateT0, onAction, function14, (RealtimeAction) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    final Function1 function16 = (Function1) objRememberedValue12;
                    composerStartRestartGroup.endReplaceableGroup();
                    Modifier modifier5 = modifier3;
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifier5, fMo301toDpu2uoSUM);
                    boolean zA = vof.a(realtimePanelStateT0, controlState.getPhase(), controlState.getPendingAction());
                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                    zChanged5 = composerStartRestartGroup.changed(realtimePanelStateT0.ordinal());
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged5 || objRememberedValue13 == companion.getEmpty()) {
                        final MutableState mutableState13 = mutableState5;
                        mutableState7 = mutableState6;
                        final RealtimePanelState realtimePanelState = realtimePanelStateT0;
                        mutableState8 = mutableState12;
                        mutableState9 = mutableState11;
                        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.mnf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RealtimeControlPanelKt.l0(realtimePanelState, mutableState3, mutableState7, mutableState13, mutableState8, mutableState4, mutableState9);
                            }
                        };
                        mutableState5 = mutableState13;
                        mutableState4 = mutableState4;
                        objRememberedValue13 = function0;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState7 = mutableState6;
                        mutableState8 = mutableState12;
                        mutableState9 = mutableState11;
                    }
                    Function0 function02 = (Function0) objRememberedValue13;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                    f6 = f5;
                    zChanged6 = composerStartRestartGroup.changed(f6) | composerStartRestartGroup.changed(fMo305toPx0680j_44) | composerStartRestartGroup.changed(function14);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged6 || objRememberedValue14 == companion.getEmpty()) {
                        final MutableState mutableState14 = mutableState8;
                        final MutableState mutableState15 = mutableState7;
                        final MutableState mutableState16 = mutableState9;
                        final MutableState mutableState17 = mutableState4;
                        final MutableState mutableState18 = mutableState5;
                        objRememberedValue14 = new Function1() { // from class: com.oplus.aiunit.vision.nnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.m0(f6, fMo305toPx0680j_44, function14, mutableState14, mutableState18, mutableState15, mutableState16, mutableState17, mutableState3, ((Float) obj).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Modifier modifierI1 = i1(modifierM589height3ABfNKs, zA, draggableStateRememberDraggableState, function02, (Function1) objRememberedValue14);
                    if (z5) {
                        float f9 = 32;
                        modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f9), Dp.m4370constructorimpl(f9), 0.0f, 0.0f, 12, null)), z ? c : Color.INSTANCE.m2096getWhite0d7_KjU(), null, 2, null);
                    } else {
                        modifierM202backgroundbw27NRU$default = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = modifierI1.then(modifierM202backgroundbw27NRU$default);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierThen);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor);
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    if (z5) {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceableGroup(1975024177);
                        final boolean z6 = z4;
                        final RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpec2 = realtimeControlPanelVisualSpec;
                        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer2, -1507986413, true, new Function2() { // from class: com.oplus.aiunit.vision.pnf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RealtimeControlPanelKt.o0(z6, realtimeControlPanelVisualSpec2, controlState, z, function14, function16, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        ComposableLambdaKt.composableLambda(composer2, -805949465, true, new Function2() { // from class: com.oplus.aiunit.vision.qnf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RealtimeControlPanelKt.q0(z6, realtimeControlPanelVisualSpec2, controlState, z, function14, function16, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }).invoke(composer2, Integer.valueOf(i6));
                        composableLambda.invoke(composer2, Integer.valueOf(i6));
                        composer2.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1974688571);
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        boolean zChanged7 = composerStartRestartGroup.changed(function14);
                        Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                        if (zChanged7 || objRememberedValue17 == companion.getEmpty()) {
                            objRememberedValue17 = new Function0() { // from class: com.oplus.aiunit.vision.onf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeControlPanelKt.n0(function14);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        P(controlState, z, f8, (Function0) objRememberedValue17, composerStartRestartGroup, (i4 & 126) | ((i4 >> 9) & 896));
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceableGroup();
                    }
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function15 = function13;
                    modifier4 = modifier5;
                    f7 = f8;
                } else {
                    realtimeControlPanelVisualSpec = realtimeControlPanelVisualSpecE;
                }
                objRememberedValue16 = new Function1() { // from class: com.oplus.aiunit.vision.jnf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeControlPanelKt.i0(onPanelStateChange, mutableState, (RealtimePanelState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                function14 = (Function1) objRememberedValue16;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                zChanged3 = composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(fMo305toPx0680j_42);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    objRememberedValue11 = new Function1() { // from class: com.oplus.aiunit.vision.knf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RealtimeControlPanelKt.j0(fMo305toPx0680j_4, fMo305toPx0680j_42, mutableState11, mutableState6, ((Float) obj).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    composerStartRestartGroup.endReplaceableGroup();
                    DraggableState draggableStateRememberDraggableState2 = DraggableKt.rememberDraggableState((Function1) objRememberedValue11, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1224400529);
                    zChanged4 = (i11 != 256) | composerStartRestartGroup.changed(realtimePanelStateT0.ordinal()) | composerStartRestartGroup.changed(function14) | ((i4 & 7168) != 2048);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        objRememberedValue12 = new Function1() { // from class: com.oplus.aiunit.vision.lnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.k0(onPanelStateChange, realtimePanelStateT0, onAction, function14, (RealtimeAction) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        final Function1 function162 = (Function1) objRememberedValue12;
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifier52 = modifier3;
                        Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(modifier52, fMo301toDpu2uoSUM);
                        boolean zA2 = vof.a(realtimePanelStateT0, controlState.getPhase(), controlState.getPendingAction());
                        composerStartRestartGroup.startReplaceableGroup(-1224400529);
                        zChanged5 = composerStartRestartGroup.changed(realtimePanelStateT0.ordinal());
                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                        if (zChanged5) {
                            final MutableState mutableState132 = mutableState5;
                            mutableState7 = mutableState6;
                            final RealtimePanelState realtimePanelState2 = realtimePanelStateT0;
                            mutableState8 = mutableState12;
                            mutableState9 = mutableState11;
                            Function0 function03 = new Function0() { // from class: com.oplus.aiunit.vision.mnf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeControlPanelKt.l0(realtimePanelState2, mutableState3, mutableState7, mutableState132, mutableState8, mutableState4, mutableState9);
                                }
                            };
                            mutableState5 = mutableState132;
                            mutableState4 = mutableState4;
                            objRememberedValue13 = function03;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                            Function0 function022 = (Function0) objRememberedValue13;
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.startReplaceableGroup(-1224400529);
                            f6 = f5;
                            zChanged6 = composerStartRestartGroup.changed(f6) | composerStartRestartGroup.changed(fMo305toPx0680j_44) | composerStartRestartGroup.changed(function14);
                            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged6) {
                                final MutableState mutableState142 = mutableState8;
                                final MutableState mutableState152 = mutableState7;
                                final MutableState mutableState162 = mutableState9;
                                final MutableState mutableState172 = mutableState4;
                                final MutableState mutableState182 = mutableState5;
                                objRememberedValue14 = new Function1() { // from class: com.oplus.aiunit.vision.nnf
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RealtimeControlPanelKt.m0(f6, fMo305toPx0680j_44, function14, mutableState142, mutableState182, mutableState152, mutableState162, mutableState172, mutableState3, ((Float) obj).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                                composerStartRestartGroup.endReplaceableGroup();
                                Modifier modifierI12 = i1(modifierM589height3ABfNKs2, zA2, draggableStateRememberDraggableState2, function022, (Function1) objRememberedValue14);
                                if (z5) {
                                }
                                Modifier modifierThen2 = modifierI12.then(modifierM202backgroundbw27NRU$default);
                                composerStartRestartGroup.startReplaceableGroup(733328855);
                                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierThen2);
                                if (composerStartRestartGroup.getApplier() == null) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                }
                                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion22.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                                if (!composerM1583constructorimpl.getInserting()) {
                                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    if (z5) {
                                    }
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    function15 = function13;
                                    modifier4 = modifier52;
                                    f7 = f8;
                                }
                            }
                        }
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f7 = f3;
                function15 = function12;
                composer2 = composerStartRestartGroup;
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hnf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeControlPanelKt.s0(controlState, z, onPanelStateChange, onAction, modifier4, f7, function15, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 24576;
        modifier2 = modifier;
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        if ((i4 & 599187) == 599186) {
            if (i10 != 0) {
            }
            if (i5 != 0) {
            }
            if (i7 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Density density2 = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            final float fMo305toPx0680j_45 = density2.mo305toPx0680j_4(n);
            final float fMo305toPx0680j_422 = density2.mo305toPx0680j_4(o);
            float fMo305toPx0680j_432 = density2.mo305toPx0680j_4(p);
            final float fMo305toPx0680j_442 = density2.mo305toPx0680j_4(q);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(fMo305toPx0680j_422 - fMo305toPx0680j_45, 0.0f);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue != companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            realtimePanelStateT0 = t0(mutableState);
            if (realtimePanelStateT0 == null) {
            }
            i8 = a.$EnumSwitchMapping$0[realtimePanelStateT0.ordinal()];
            Float f82 = f3;
            if (i8 != 1) {
            }
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 != companion.getEmpty()) {
            }
            mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 != companion.getEmpty()) {
            }
            mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 != companion.getEmpty()) {
            }
            mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 != companion.getEmpty()) {
            }
            MutableState mutableState102 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 != companion.getEmpty()) {
            }
            final MutableState mutableState112 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 != companion.getEmpty()) {
            }
            MutableState mutableState122 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceableGroup();
            RealtimePanelState panelState2 = controlState.getPanelState();
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(controlState);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue8 = new RealtimeControlPanelKt$RealtimeControlPanel$2$1(controlState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(panelState2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                Float fValueOf2 = Float.valueOf(f4);
                Boolean boolValueOf2 = Boolean.valueOf(X(mutableState3));
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                zChanged = composerStartRestartGroup.changed(f4);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue9 = new RealtimeControlPanelKt$RealtimeControlPanel$3$1(f4, mutableState3, mutableState2, mutableState4, null);
                    mutableState6 = mutableState2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    composerStartRestartGroup.endReplaceableGroup();
                    EffectsKt.LaunchedEffect(fValueOf2, boolValueOf2, (Function2) objRememberedValue9, composerStartRestartGroup, 0);
                    float fMo301toDpu2uoSUM2 = density2.mo301toDpu2uoSUM(V(mutableState6));
                    if (f5 <= 0.0f) {
                    }
                    RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpecE2 = vof.e(fCoerceIn);
                    composerStartRestartGroup.startReplaceableGroup(-1633490746);
                    zChanged2 = ((3670016 & i4) != 1048576) | composerStartRestartGroup.changed(fCoerceIn);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.inf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RealtimeControlPanelKt.h0(function13, fCoerceIn);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.SideEffect((Function0) objRememberedValue10, composerStartRestartGroup, 0);
                        if (realtimePanelStateT0 != RealtimePanelState.LOCKED) {
                        }
                        if (realtimePanelStateT0 != RealtimePanelState.EXPANDED) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        int i112 = i4 & 896;
                        boolean z52 = z3;
                        if (i112 != 256) {
                        }
                        Object objRememberedValue162 = composerStartRestartGroup.rememberedValue();
                        if (z2) {
                        }
                        objRememberedValue162 = new Function1() { // from class: com.oplus.aiunit.vision.jnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.i0(onPanelStateChange, mutableState, (RealtimePanelState) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue162);
                        function14 = (Function1) objRememberedValue162;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1224400529);
                        zChanged3 = composerStartRestartGroup.changed(fMo305toPx0680j_45) | composerStartRestartGroup.changed(fMo305toPx0680j_422);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (zChanged3) {
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit U(float f2) {
        return Unit.INSTANCE;
    }

    public static final float V(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void W(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    public static final boolean X(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void Y(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final float Z(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void Z0(COUIButton cOUIButton, RealtimeAction realtimeAction, long j2, long j3, String str, float f2, boolean z) {
        CharSequence charSequenceB1;
        cOUIButton.setDrawableColor(ColorKt.m2113toArgb8_81llA(j2));
        cOUIButton.setStrokeColor(ColorKt.m2113toArgb8_81llA(j2));
        cOUIButton.setTextColor(ColorKt.m2113toArgb8_81llA(j3));
        cOUIButton.setTextSize(2, 16.0f);
        cOUIButton.setIncludeFontPadding(false);
        if (!z) {
            cOUIButton.setGravity(17);
        }
        cOUIButton.setCompoundDrawablesRelative(null, null, null, null);
        int iApplyDimension = (int) TypedValue.applyDimension(1, f2, cOUIButton.getResources().getDisplayMetrics());
        Drawable drawable = AppCompatResources.getDrawable(cOUIButton.getContext(), c1(realtimeAction));
        if (drawable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTint(ColorKt.m2113toArgb8_81llA(j3));
        drawableMutate.setBounds(0, 0, iApplyDimension, iApplyDimension);
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "apply(...)");
        if (!z || str == null || str.length() == 0) {
            if (str == null) {
                SpannableString spannableString = new SpannableString("￼");
                spannableString.setSpan(new ImageSpan(drawableMutate, 2), 0, 1, 33);
                charSequenceB1 = spannableString;
            } else {
                charSequenceB1 = b1(drawableMutate, str, iApplyDimension, cOUIButton.getTextSize());
            }
            cOUIButton.setText(charSequenceB1);
            return;
        }
        cOUIButton.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 4.0f, cOUIButton.getResources().getDisplayMetrics()));
        cOUIButton.setSingleLine(true);
        cOUIButton.setMarqueeRepeatLimit(-1);
        cOUIButton.setHorizontalFadingEdgeEnabled(false);
        cOUIButton.setDrawableColor(ColorKt.m2113toArgb8_81llA(j2));
        cOUIButton.setStrokeColor(ColorKt.m2113toArgb8_81llA(j2));
        cOUIButton.setSelected(true);
        tof tofVar = cOUIButton instanceof tof ? (tof) cOUIButton : null;
        if (tofVar != null) {
            tofVar.x(str, drawableMutate, iApplyDimension);
            return;
        }
        cOUIButton.setCompoundDrawablesRelative(drawableMutate, null, null, null);
        cOUIButton.setText(str);
        cOUIButton.setEllipsize(TextUtils.TruncateAt.MARQUEE);
    }

    public static final void a0(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    public static /* synthetic */ void a1(COUIButton cOUIButton, RealtimeAction realtimeAction, long j2, long j3, String str, float f2, boolean z, int i2, Object obj) {
        Z0(cOUIButton, realtimeAction, j2, j3, str, f2, (i2 & 32) != 0 ? false : z);
    }

    public static final float b0(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final CharSequence b1(Drawable drawable, String str, int i2, float f2) {
        SpannableString spannableString = new SpannableString("￼ " + str);
        spannableString.setSpan(new ImageSpan(drawable, 2), 0, 1, 33);
        spannableString.setSpan(new w42(f1((float) i2, f2)), 2, spannableString.length(), 33);
        return spannableString;
    }

    public static final void c0(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    @DrawableRes
    public static final int c1(RealtimeAction realtimeAction) {
        switch (a.$EnumSwitchMapping$2[vof.f(realtimeAction).getGlyph().ordinal()]) {
            case 1:
                return R$drawable.sport_realtime_figma_ic_pause;
            case 2:
                return R$drawable.sport_realtime_figma_ic_play;
            case 3:
            case 4:
                return R$drawable.sport_realtime_figma_ic_lock;
            case 5:
                return R$drawable.sport_realtime_figma_ic_float_window;
            case 6:
                return R$drawable.sport_realtime_ic_settings;
            case 7:
                return R$drawable.sport_realtime_figma_ic_phone_stop;
            case 8:
                return R$drawable.sport_realtime_figma_ic_end;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final float d0(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    @StringRes
    public static final int d1(RealtimeAction realtimeAction) {
        switch (a.$EnumSwitchMapping$1[realtimeAction.ordinal()]) {
            case 1:
                return R$string.sport_realtime_lock;
            case 2:
                return R$string.sport_realtime_unlock;
            case 3:
                return R$string.sport_realtime_pause;
            case 4:
                return R$string.sport_realtime_resume;
            case 5:
                return R$string.sport_realtime_switch_to_float;
            case 6:
                return R$string.sport_realtime_open_settings;
            case 7:
                return R$string.sport_realtime_stop_local_display;
            case 8:
                return R$string.sport_realtime_request_end;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void e0(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    public static final long e1(boolean z) {
        return z ? k : Color.INSTANCE.m2096getWhite0d7_KjU();
    }

    public static final RealtimePanelState f0(MutableState<RealtimePanelState> mutableState) {
        return mutableState.getValue();
    }

    public static final int f1(float f2, float f3) {
        return MathKt.roundToInt((f3 - f2) / 2.0f);
    }

    public static final void g0(MutableState<RealtimePanelState> mutableState, RealtimePanelState realtimePanelState) {
        mutableState.setValue(realtimePanelState);
    }

    public static final boolean g1(float f2, int i2, int i3, float f3) {
        return f2 > 0.0f && ((float) (i2 + i3)) + f3 <= f2;
    }

    public static final Unit h0(Function1 function1, float f2) {
        function1.invoke(Float.valueOf(f2));
        return Unit.INSTANCE;
    }

    public static final SpringSpec<Float> h1() {
        return AnimationSpecKt.spring(1.0f, 400.0f, Float.valueOf(0.5f));
    }

    public static final Unit i0(Function1 function1, MutableState mutableState, RealtimePanelState nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        u0(mutableState, nextState);
        function1.invoke(nextState);
        return Unit.INSTANCE;
    }

    public static final Modifier i1(Modifier modifier, boolean z, DraggableState draggableState, Function0<Unit> function0, Function1<? super Float, Unit> function1) {
        return !z ? modifier : DraggableKt.draggable$default(modifier, draggableState, Orientation.Vertical, z, null, false, new RealtimeControlPanelKt$realtimePanelVerticalSwipe$1(function0, null), new RealtimeControlPanelKt$realtimePanelVerticalSwipe$2(function1, null), false, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, null);
    }

    public static final Unit j0(float f2, float f3, MutableState mutableState, MutableState mutableState2, float f4) {
        e0(mutableState, d0(mutableState) + f4);
        W(mutableState2, RangesKt.coerceIn(V(mutableState2) - f4, f2, f3));
        return Unit.INSTANCE;
    }

    public static final Unit k0(Function1 function1, RealtimePanelState realtimePanelState, Function1 function12, Function1 function13, RealtimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i2 = a.$EnumSwitchMapping$1[action.ordinal()];
        if (i2 == 1) {
            function1.invoke(RealtimePanelState.LOCKED);
        } else if (i2 != 2) {
            RealtimePanelState realtimePanelStateO = vof.o(realtimePanelState, action);
            if (realtimePanelStateO != null) {
                function13.invoke(realtimePanelStateO);
            }
            function12.invoke(action);
        } else {
            function1.invoke(RealtimePanelState.COLLAPSED);
        }
        return Unit.INSTANCE;
    }

    public static final Unit l0(RealtimePanelState realtimePanelState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        Y(mutableState, true);
        c0(mutableState3, V(mutableState2));
        g0(mutableState4, realtimePanelState);
        a0(mutableState5, 0.0f);
        e0(mutableState6, 0.0f);
        return Unit.INSTANCE;
    }

    public static final Unit m0(float f2, float f3, Function1 function1, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, float f4) {
        RealtimePanelState realtimePanelStateN = vof.n(f0(mutableState), b0(mutableState2), V(mutableState3), 0.0f, d0(mutableState4), f2, f4, f3);
        a0(mutableState5, -f4);
        function1.invoke(realtimePanelStateN);
        Y(mutableState6, false);
        return Unit.INSTANCE;
    }

    public static final Unit n0(Function1 function1) {
        function1.invoke(RealtimePanelState.COLLAPSED);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit o0(boolean z, RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpec, RealtimeControlState realtimeControlState, boolean z2, final Function1 function1, Function1 function12, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1507986413, i2, -1, "com.heytap.sports.realtimeui.RealtimeControlPanel.<anonymous>.<anonymous> (RealtimeControlPanel.kt:263)");
            }
            if (z || realtimeControlPanelVisualSpec.getExpandedContentAlpha() > 0.01f) {
                composer.startReplaceableGroup(934783354);
                Modifier modifierAlpha = AlphaKt.alpha(OffsetKt.m515offsetVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(realtimeControlPanelVisualSpec.getExpandedContentOffsetDp()), 1, null), realtimeControlPanelVisualSpec.getExpandedContentAlpha());
                composer.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composer.startReplaceableGroup(5004770);
                boolean zChanged = composer.changed(function1);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.snf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RealtimeControlPanelKt.p0(function1);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                M(realtimeControlState, z2, (Function0) objRememberedValue, function12, composer, 0);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(923339983);
            }
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit p0(Function1 function1) {
        function1.invoke(RealtimePanelState.COLLAPSED);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q0(boolean z, RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpec, RealtimeControlState realtimeControlState, boolean z2, final Function1 function1, Function1 function12, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-805949465, i2, -1, "com.heytap.sports.realtimeui.RealtimeControlPanel.<anonymous>.<anonymous> (RealtimeControlPanel.kt:280)");
            }
            if (!z || realtimeControlPanelVisualSpec.getCollapsedContentAlpha() > 0.01f) {
                composer.startReplaceableGroup(-1173228314);
                Modifier modifierAlpha = AlphaKt.alpha(OffsetKt.m515offsetVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(realtimeControlPanelVisualSpec.getCollapsedContentOffsetDp()), 1, null), realtimeControlPanelVisualSpec.getCollapsedContentAlpha());
                composer.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierAlpha);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composer.startReplaceableGroup(5004770);
                boolean zChanged = composer.changed(function1);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.unf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RealtimeControlPanelKt.r0(function1);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                H(realtimeControlState, z2, (Function0) objRememberedValue, function12, composer, 0);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(-1185477189);
            }
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit r0(Function1 function1) {
        function1.invoke(RealtimePanelState.EXPANDED);
        return Unit.INSTANCE;
    }

    public static final Unit s0(RealtimeControlState realtimeControlState, boolean z, Function1 function1, Function1 function12, Modifier modifier, Float f2, Function1 function13, int i2, int i3, Composer composer, int i4) {
        T(realtimeControlState, z, function1, function12, modifier, f2, function13, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final RealtimePanelState t0(MutableState<RealtimePanelState> mutableState) {
        return mutableState.getValue();
    }

    public static final void u0(MutableState<RealtimePanelState> mutableState, RealtimePanelState realtimePanelState) {
        mutableState.setValue(realtimePanelState);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v0(final Modifier modifier, final RealtimeAction realtimeAction, final boolean z, final long j2, final long j3, final long j4, Float f2, float f3, float f4, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        final Float f5;
        int i5;
        final String strStringResource;
        Object objRememberedValue;
        Composer.Companion companion;
        Float f6;
        MutableState mutableState;
        Object objRememberedValue2;
        Animatable animatable;
        int i6;
        int i7;
        boolean zChangedInstance;
        Object objRememberedValue3;
        int i8;
        MutableState mutableState2;
        int i9;
        float f7;
        Animatable animatable2;
        final boolean z2;
        Float f8;
        RealtimeAction realtimeAction2;
        Modifier modifierPointerInput;
        boolean zChanged;
        Object objRememberedValue4;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final float f9;
        final float f10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(132590565);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(realtimeAction.ordinal()) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(j3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(j4) ? 131072 : 65536;
        }
        int i10 = i3 & 64;
        if (i10 != 0) {
            i4 |= 1572864;
            f5 = f2;
        } else {
            f5 = f2;
            if ((i2 & 1572864) == 0) {
                i4 |= composerStartRestartGroup.changed(f5) ? 1048576 : 524288;
            }
        }
        int i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changed(f3) ? 8388608 : 4194304;
        }
        int i12 = i3 & 256;
        if (i12 == 0) {
            if ((i2 & 100663296) == 0) {
                i5 = i12;
                i4 |= composerStartRestartGroup.changed(f4) ? 67108864 : 33554432;
            }
            if ((i2 & 805306368) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function0) ? 536870912 : 268435456;
            }
            if ((i4 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                Float f11 = i10 == 0 ? null : f5;
                float f12 = i11 == 0 ? 1.0f : f3;
                float f13 = i5 == 0 ? l : f4;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(132590565, i4, -1, "com.heytap.sports.realtimeui.RealtimeHoldAction (RealtimeControlPanel.kt:802)");
                }
                strStringResource = StringResources_androidKt.stringResource(d1(realtimeAction), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue != companion.getEmpty()) {
                    f6 = f11;
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue = mutableStateMutableStateOf$default;
                } else {
                    f6 = f11;
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                animatable = (Animatable) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                Boolean boolValueOf = Boolean.valueOf(x0(mutableState));
                Boolean boolValueOf2 = Boolean.valueOf(z);
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                i6 = i4 & 896;
                i7 = i4;
                zChangedInstance = ((1879048192 & i4) != 536870912) | ((3670016 & i4) != 1048576) | composerStartRestartGroup.changedInstance(animatable) | (i6 != 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                    i8 = i6;
                    mutableState2 = mutableState;
                    i9 = i7;
                    f7 = 0.0f;
                    RealtimeControlPanelKt$RealtimeHoldAction$1$1 realtimeControlPanelKt$RealtimeHoldAction$1$1 = new RealtimeControlPanelKt$RealtimeHoldAction$1$1(f6, animatable, z, function0, mutableState2, null);
                    animatable2 = animatable;
                    z2 = z;
                    composerStartRestartGroup.updateRememberedValue(realtimeControlPanelKt$RealtimeHoldAction$1$1);
                    objRememberedValue3 = realtimeControlPanelKt$RealtimeHoldAction$1$1;
                } else {
                    i8 = i6;
                    mutableState2 = mutableState;
                    z2 = z;
                    animatable2 = animatable;
                    i9 = i7;
                    f7 = 0.0f;
                }
                composerStartRestartGroup.endReplaceableGroup();
                int i13 = i9 >> 3;
                f8 = f6;
                MutableState mutableState3 = mutableState2;
                EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, f8, (Function2) objRememberedValue3, composerStartRestartGroup, (i13 & 112) | ((i9 >> 12) & 896));
                if (f8 == null || !z2) {
                    realtimeAction2 = realtimeAction;
                    composerStartRestartGroup.startReplaceableGroup(-1362452283);
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierPointerInput = Modifier.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-1363210481);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    composerStartRestartGroup.startReplaceableGroup(5004770);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == companion.getEmpty()) {
                        objRememberedValue5 = new RealtimeControlPanelKt$RealtimeHoldAction$gesture$1$1(mutableState3, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    realtimeAction2 = realtimeAction;
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion2, realtimeAction2, boolValueOf3, (Function2) objRememberedValue5);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(modifier, !z2 ? 1.0f : f12), RoundedCornerShapeKt.RoundedCornerShape(50)), j2, null, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                zChanged = composerStartRestartGroup.changed(strStringResource) | (i8 != 256);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.rnf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RealtimeControlPanelKt.z0(strStringResource, z2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierThen = SemanticsModifierKt.semantics$default(modifierM202backgroundbw27NRU$default, false, (Function1) objRememberedValue4, 1, null).then(modifierPointerInput);
                Alignment.Companion companion3 = Alignment.INSTANCE;
                Alignment center = companion3.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierThen);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                if (((Number) animatable2.getValue()).floatValue() <= f7) {
                    composerStartRestartGroup.startReplaceableGroup(905625255);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(boxScopeInstance.align(Modifier.INSTANCE, companion3.getCenterStart()), f7, 1, null), ((Number) animatable2.getValue()).floatValue()), j4, null, 2, null), composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(872154307);
                }
                composerStartRestartGroup.endReplaceableGroup();
                float f14 = f13;
                A0(realtimeAction2, strStringResource, j3, f14, composerStartRestartGroup, (i13 & 14) | ((i9 >> 6) & 896) | ((i9 >> 15) & 7168));
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f9 = f14;
                f10 = f12;
                f5 = f8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f10 = f3;
                f9 = f4;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vnf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeControlPanelKt.w0(modifier, realtimeAction, z, j2, j3, j4, f5, f10, f9, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 100663296;
        i5 = i12;
        if ((i2 & 805306368) == 0) {
        }
        if ((i4 & 306783379) == 306783378) {
            if (i10 == 0) {
            }
            if (i11 == 0) {
            }
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            strStringResource = StringResources_androidKt.stringResource(d1(realtimeAction), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue != companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
            }
            animatable = (Animatable) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            Boolean boolValueOf4 = Boolean.valueOf(x0(mutableState));
            Boolean boolValueOf22 = Boolean.valueOf(z);
            composerStartRestartGroup.startReplaceableGroup(-1224400529);
            i6 = i4 & 896;
            i7 = i4;
            zChangedInstance = ((1879048192 & i4) != 536870912) | ((3670016 & i4) != 1048576) | composerStartRestartGroup.changedInstance(animatable) | (i6 != 256);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                i8 = i6;
                mutableState2 = mutableState;
                i9 = i7;
                f7 = 0.0f;
                RealtimeControlPanelKt$RealtimeHoldAction$1$1 realtimeControlPanelKt$RealtimeHoldAction$1$12 = new RealtimeControlPanelKt$RealtimeHoldAction$1$1(f6, animatable, z, function0, mutableState2, null);
                animatable2 = animatable;
                z2 = z;
                composerStartRestartGroup.updateRememberedValue(realtimeControlPanelKt$RealtimeHoldAction$1$12);
                objRememberedValue3 = realtimeControlPanelKt$RealtimeHoldAction$1$12;
                composerStartRestartGroup.endReplaceableGroup();
                int i132 = i9 >> 3;
                f8 = f6;
                MutableState mutableState32 = mutableState2;
                EffectsKt.LaunchedEffect(boolValueOf4, boolValueOf22, f8, (Function2) objRememberedValue3, composerStartRestartGroup, (i132 & 112) | ((i9 >> 12) & 896));
                if (f8 == null) {
                    realtimeAction2 = realtimeAction;
                    composerStartRestartGroup.startReplaceableGroup(-1362452283);
                    composerStartRestartGroup.endReplaceableGroup();
                    modifierPointerInput = Modifier.INSTANCE;
                    Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(AlphaKt.alpha(modifier, !z2 ? 1.0f : f12), RoundedCornerShapeKt.RoundedCornerShape(50)), j2, null, 2, null);
                    composerStartRestartGroup.startReplaceableGroup(-1633490746);
                    zChanged = composerStartRestartGroup.changed(strStringResource) | (i8 != 256);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.rnf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RealtimeControlPanelKt.z0(strStringResource, z2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifierThen2 = SemanticsModifierKt.semantics$default(modifierM202backgroundbw27NRU$default2, false, (Function1) objRememberedValue4, 1, null).then(modifierPointerInput);
                        Alignment.Companion companion32 = Alignment.INSTANCE;
                        Alignment center2 = companion32.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion42.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierThen2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion42.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion42.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion42.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            if (((Number) animatable2.getValue()).floatValue() <= f7) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            float f142 = f13;
                            A0(realtimeAction2, strStringResource, j3, f142, composerStartRestartGroup, (i132 & 14) | ((i9 >> 6) & 896) | ((i9 >> 15) & 7168));
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            f9 = f142;
                            f10 = f12;
                            f5 = f8;
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit w0(Modifier modifier, RealtimeAction realtimeAction, boolean z, long j2, long j3, long j4, Float f2, float f3, float f4, Function0 function0, int i2, int i3, Composer composer, int i4) {
        v0(modifier, realtimeAction, z, j2, j3, j4, f2, f3, f4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final boolean x0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void y0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit z0(String str, boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m3715setRolekuIjeqM(semantics, Role.INSTANCE.m3699getButtono7Vup1c());
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        if (!z) {
            SemanticsPropertiesKt.disabled(semantics);
        }
        return Unit.INSTANCE;
    }
}
