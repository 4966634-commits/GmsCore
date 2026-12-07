package com.heytap.sports.realtimeui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.compose.BackHandlerKt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Measured;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.realtimeui.RealtimeAction;
import com.heytap.sports.realtimeui.RealtimePanelState;
import com.heytap.sports.realtimeui.RealtimeSportScreenKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.RealtimeControlState;
import com.oplus.aiunit.vision.RealtimeCountdownUi;
import com.oplus.aiunit.vision.RealtimeGoalUi;
import com.oplus.aiunit.vision.RealtimeGpsUi;
import com.oplus.aiunit.vision.RealtimeGpsVisualSpec;
import com.oplus.aiunit.vision.RealtimeIndoorMetricCenteringSpec;
import com.oplus.aiunit.vision.RealtimeMetricUi;
import com.oplus.aiunit.vision.RealtimeScreenLayoutInfo;
import com.oplus.aiunit.vision.RealtimeSportUiState;
import com.oplus.aiunit.vision.RealtimeTrackPhoneLayoutSpec;
import com.oplus.aiunit.vision.TabletMetricLayoutResult;
import com.oplus.aiunit.vision.TabletPortraitMapShellLayout;
import com.oplus.aiunit.vision.gof;
import com.oplus.aiunit.vision.mof;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.umf;
import com.oplus.aiunit.vision.vof;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u009b\u0002\u0010-\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b-\u0010.\u001a?\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0002¢\u0006\u0004\b6\u00107\u001a\u0093\u0002\u0010:\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0006\u00108\u001a\u0002052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0004\b:\u0010;\u001a:\u0010<\u001a\u00020\u00042\u0006\u00108\u001a\u0002052\u0006\u0010\u001f\u001a\u00020\u001e2\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005H\u0003¢\u0006\u0004\b<\u0010=\u001au\u0010>\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00108\u001a\u0002052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\b>\u0010?\u001ag\u0010@\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00108\u001a\u0002052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\b@\u0010A\u001a\u0090\u0001\u0010B\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00108\u001a\u0002052\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\bB\u0010C\u001am\u0010D\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00108\u001a\u0002052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\bD\u0010E\u001ai\u0010H\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020F2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'2\b\b\u0002\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0004\bH\u0010I\u001aa\u0010J\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010G\u001a\u0004\u0018\u00010F2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\bJ\u0010K\u001a\u001f\u0010M\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u001aH\u0003¢\u0006\u0004\bM\u0010N\u001a_\u0010P\u001a\u00020\u0004*\u00020O2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00108\u001a\u0002052\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0003¢\u0006\u0004\bP\u0010Q\u001a\u0094\u0001\u0010R\u001a\u00020\u0004*\u00020O2\u0006\u00108\u001a\u0002052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%2\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\bR\u0010S\u001a+\u0010V\u001a\u00020\u00042\b\u0010T\u001a\u0004\u0018\u00010\u00102\u0006\u0010U\u001a\u00020\u001a2\b\b\u0002\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0004\bV\u0010W\u001a'\u0010X\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010[\u001a\u00020Z2\u0006\u00108\u001a\u000205H\u0002¢\u0006\u0004\b[\u0010\\\u001a\u0017\u0010]\u001a\u00020Z2\u0006\u00108\u001a\u000205H\u0002¢\u0006\u0004\b]\u0010\\\u001aE\u0010b\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0006\u00109\u001a\u00020\u00032\u0006\u0010`\u001a\u00020Z2\u0006\u0010a\u001a\u00020ZH\u0003¢\u0006\u0004\bb\u0010c\u001a\u001f\u0010e\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u00102\u0006\u0010d\u001a\u00020\u001aH\u0003¢\u0006\u0004\be\u0010f\u001aO\u0010n\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u00142\b\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010j\u001a\u00020\u00162\b\b\u0002\u0010k\u001a\u00020\u00162\b\b\u0002\u0010l\u001a\u00020\u00162\b\b\u0002\u0010m\u001a\u00020\u0016H\u0003¢\u0006\u0004\bn\u0010o\u001a¿\u0001\u0010z\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00132\u0006\u0010p\u001a\u00020\u00162\u0006\u0010r\u001a\u00020q2\u0006\u00101\u001a\u0002002\u0006\u0010s\u001a\u00020\u00162\u0006\u0010t\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010i\u001a\u0004\u0018\u00010h2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010x\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'2\b\b\u0002\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0004\bz\u0010{\u001a\u0086\u0001\u0010\u0088\u0001\u001a\u00020\u0003*\u00020\u00032\u0006\u0010|\u001a\u00020\u001a2\u0006\u0010}\u001a\u00020\u00162\u0006\u0010~\u001a\u00020\u00162\u0006\u0010\u007f\u001a\u0002022\u0015\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00012\u0011\u0010\u0085\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0084\u00010\u0083\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u009c\u0001\u0010\u008c\u0001\u001a\u00020\u00042\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010r\u001a\u00020q2\u0006\u00101\u001a\u0002002\u0006\u0010s\u001a\u00020\u00162\u0006\u0010t\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010i\u001a\u0004\u0018\u00010h2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010x\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u00162\u000b\b\u0002\u0010\u008b\u0001\u001a\u0004\u0018\u00010ZH\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001ad\u0010\u0090\u0001\u001a\u00020\u00042\u0006\u0010g\u001a\u00020\u00142\b\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010\u001b\u001a\u00020\u001a2\u0007\u0010\u008e\u0001\u001a\u00020\u00162\u0007\u0010\u008f\u0001\u001a\u00020Z2\u0006\u00109\u001a\u00020\u00032\b\b\u0002\u0010k\u001a\u00020\u00162\b\b\u0002\u0010l\u001a\u00020\u00162\b\b\u0002\u0010m\u001a\u00020\u0016H\u0003¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\"\u0010\u0092\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020h2\u0006\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a2\u0010\u0094\u0001\u001a\u00020\u00042\u0006\u0010~\u001a\u00020\u00162\u0006\u0010p\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a,\u0010\u0098\u0001\u001a\u00020\u00042\b\u0010\u0097\u0001\u001a\u00030\u0096\u00012\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u0003H\u0003¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009c\u0001²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009a\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u009b\u0001\u001a\u0002028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/arf;", "uiState", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "", "Landroidx/compose/runtime/Composable;", "mapSlot", "noticeSlot", "", "onCountdownConsumed", "Lcom/heytap/sports/realtimeui/RealtimeAction;", "onAction", "i1", "(Lcom/oplus/aiunit/vision/arf;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lcom/oplus/aiunit/vision/lof;", "countdown", "", "W1", "(Lcom/oplus/aiunit/vision/lof;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/uof;", "pages", "", "selectedPage", "lastDisconnectionText", "countdownValue", "", "isDarkTheme", "isLandscapeTablet", "usesTabletChrome", "Landroidx/compose/ui/graphics/Color;", "background", "interactionBlocked", "Lcom/oplus/aiunit/vision/fof;", "controlState", "Lcom/heytap/sports/realtimeui/RealtimePanelState;", "panelState", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "scrimInteractionSource", "Lkotlin/Function0;", "onToggleControlPanel", "onSwipeLeft", "onSwipeRight", "onCollapsePanel", "onPanelStateChange", "e1", "(Lcom/oplus/aiunit/vision/arf;Lkotlin/jvm/functions/Function3;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;ZZZJZLcom/oplus/aiunit/vision/fof;Lcom/heytap/sports/realtimeui/RealtimePanelState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "hasMap", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "layoutProfile", "", "viewportWidthDp", "viewportHeightDp", "Lcom/oplus/aiunit/vision/wof;", "T1", "(ZLcom/heytap/sports/realtimeui/RealtimeLayoutProfile;ZZFF)Lcom/oplus/aiunit/vision/wof;", "layoutInfo", "modifier", "u0", "(Lcom/oplus/aiunit/vision/arf;Lkotlin/jvm/functions/Function3;Lcom/oplus/aiunit/vision/wof;Ljava/util/List;ILjava/lang/String;ZJZLcom/oplus/aiunit/vision/fof;Lcom/heytap/sports/realtimeui/RealtimePanelState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "w0", "(Lcom/oplus/aiunit/vision/wof;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "F0", "(Lcom/oplus/aiunit/vision/arf;Lcom/oplus/aiunit/vision/wof;Ljava/util/List;IZJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "z1", "(Lcom/oplus/aiunit/vision/arf;Lcom/oplus/aiunit/vision/wof;Ljava/util/List;IZJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "E1", "(Lcom/oplus/aiunit/vision/arf;Lcom/oplus/aiunit/vision/wof;Lkotlin/jvm/functions/Function3;Ljava/util/List;IZJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "q0", "(Lcom/oplus/aiunit/vision/arf;Lcom/oplus/aiunit/vision/wof;Ljava/util/List;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/qjm;", "tabletLayout", "C1", "(Lcom/oplus/aiunit/vision/arf;Ljava/util/List;IZLcom/oplus/aiunit/vision/qjm;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "B0", "(Lcom/oplus/aiunit/vision/arf;Ljava/util/List;IZLcom/oplus/aiunit/vision/qjm;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "reservePlainTopSpace", "x1", "(Lcom/oplus/aiunit/vision/arf;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/BoxScope;", "V0", "(Landroidx/compose/foundation/layout/BoxScope;Lcom/oplus/aiunit/vision/arf;Lcom/oplus/aiunit/vision/wof;Ljava/util/List;ILjava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "X0", "(Landroidx/compose/foundation/layout/BoxScope;Lcom/oplus/aiunit/vision/wof;Lcom/oplus/aiunit/vision/fof;Lcom/heytap/sports/realtimeui/RealtimePanelState;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "text", "visible", "g0", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "d0", "(Lcom/oplus/aiunit/vision/arf;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "V1", "(Lcom/oplus/aiunit/vision/wof;)F", "U1", DBHealthReviewPlan.TITLE, "onBack", "topInset", "horizontalInset", "H1", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/Composer;I)V", "isWarning", "z0", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "metric", "Lcom/oplus/aiunit/vision/nof;", "goal", TtmlNode.ATTR_TTS_FONT_SIZE, "labelFontSizeSp", "lightValueColorArgb", "lightLabelColorArgb", "Q0", "(Lcom/oplus/aiunit/vision/uof;Lcom/oplus/aiunit/vision/nof;ZIIIILandroidx/compose/runtime/Composer;II)V", "activePage", "Lcom/heytap/sports/realtimeui/RealtimeLayout;", TtmlNode.TAG_LAYOUT, "columns", "secondaryTotalCount", "rowGap", "secondaryRowHeight", "columnGapOverride", "secondaryFontSizeOverride", "labelFontSizeOverride", "M0", "(Ljava/util/List;ILcom/heytap/sports/realtimeui/RealtimeLayout;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;IIZLcom/oplus/aiunit/vision/nof;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "enabled", "pageKey", "pageCount", "pageWidthPx", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "pageOffset", "Landroidx/compose/runtime/MutableState;", "Lkotlinx/coroutines/Job;", "settleJob", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "S1", "(Landroidx/compose/ui/Modifier;ZIIFLandroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "metrics", "gridWidthOverride", "D0", "(Ljava/util/List;Lcom/heytap/sports/realtimeui/RealtimeLayout;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;IIZLcom/oplus/aiunit/vision/nof;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Ljava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/unit/Dp;Landroidx/compose/runtime/Composer;III)V", "valueFontSize", "labelGap", "o0", "(Lcom/oplus/aiunit/vision/uof;Lcom/oplus/aiunit/vision/nof;ZIFLandroidx/compose/ui/Modifier;IIILandroidx/compose/runtime/Composer;II)V", "j0", "(Lcom/oplus/aiunit/vision/nof;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "J0", "(IIZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/oof;", "gps", "l0", "(Lcom/oplus/aiunit/vision/oof;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "page", "panelExpansionProgress", "sport_realtime_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeSportScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeSportScreen.kt\ncom/heytap/sports/realtimeui/RealtimeSportScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 13 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 16 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,1624:1\n1116#2,6:1625\n1116#2,6:1631\n1116#2,6:1637\n1116#2,6:1643\n1116#2,6:1649\n1116#2,6:1655\n1116#2,6:1661\n1116#2,6:1667\n1116#2,6:1673\n1116#2,6:1679\n1116#2,6:1685\n1116#2,6:1691\n1116#2,6:1697\n1116#2,6:1703\n1116#2,6:1709\n1116#2,6:1715\n1116#2,6:1721\n1116#2,6:2124\n1116#2,6:2132\n1116#2,6:2138\n1116#2,6:2144\n1116#2,6:2155\n1116#2,6:2161\n1116#2,6:2287\n1116#2,6:2295\n1116#2,6:2302\n1116#2,3:2324\n1119#2,3:2330\n1116#2,6:2334\n1116#2,6:2340\n1116#2,6:2346\n1116#2,6:2604\n1116#2,6:2669\n1116#2,6:2675\n1116#2,6:2974\n174#3:1727\n174#3:1728\n154#3:1729\n174#3:1770\n174#3:1771\n174#3:1772\n154#3:1773\n154#3:1774\n174#3:1816\n174#3:1817\n174#3:1818\n174#3:1854\n174#3:1855\n174#3:1856\n174#3:1897\n174#3:1898\n174#3:1899\n174#3:1940\n174#3:1941\n174#3:1942\n174#3:2058\n174#3:2098\n174#3:2099\n174#3:2100\n174#3:2101\n174#3:2102\n154#3:2108\n154#3:2109\n154#3:2110\n154#3:2111\n154#3:2112\n174#3:2113\n174#3:2114\n174#3:2115\n174#3:2116\n174#3:2117\n174#3:2118\n174#3:2119\n174#3:2120\n174#3:2121\n154#3:2122\n154#3:2123\n174#3:2130\n174#3:2131\n174#3:2150\n154#3:2151\n174#3:2152\n154#3:2153\n154#3:2154\n154#3:2167\n154#3:2168\n154#3:2169\n154#3:2205\n154#3:2206\n154#3:2212\n154#3:2249\n154#3:2286\n154#3:2293\n154#3:2294\n154#3:2301\n154#3:2313\n154#3:2352\n154#3:2353\n154#3:2354\n154#3:2355\n154#3:2359\n174#3:2428\n154#3:2429\n154#3:2513\n154#3:2514\n154#3:2515\n154#3:2516\n154#3:2527\n174#3:2528\n154#3:2529\n174#3:2561\n164#3:2567\n154#3:2568\n154#3:2569\n154#3:2601\n164#3:2602\n164#3:2603\n164#3:2610\n164#3:2644\n164#3:2645\n174#3:2716\n174#3:2752\n174#3:2753\n154#3:2754\n174#3:2760\n174#3:2796\n174#3:2797\n174#3:2798\n154#3:2852\n154#3:2853\n154#3:2889\n154#3:2890\n68#4,6:1730\n74#4:1764\n78#4:1769\n68#4,6:1905\n74#4:1939\n69#4,5:1943\n74#4:1976\n78#4:1981\n78#4:1986\n69#4,5:1987\n74#4:2020\n78#4:2025\n69#4,5:2059\n74#4:2092\n78#4:2097\n68#4,6:2717\n74#4:2751\n78#4:2759\n68#4,6:2799\n74#4:2833\n78#4:2838\n69#4,5:2897\n74#4:2930\n69#4,5:2931\n74#4:2964\n78#4:2969\n69#4,5:2980\n74#4:3013\n78#4:3018\n78#4:3024\n78#5,11:1736\n91#5:1768\n78#5,11:1782\n91#5:1814\n78#5,11:1825\n91#5:1860\n78#5,11:1868\n91#5:1903\n78#5,11:1911\n78#5,11:1948\n91#5:1980\n91#5:1985\n78#5,11:1992\n91#5:2024\n78#5,11:2028\n78#5,11:2064\n91#5:2096\n91#5:2106\n78#5,11:2176\n91#5:2210\n78#5,11:2220\n78#5,11:2257\n91#5:2311\n91#5:2317\n78#5,11:2365\n78#5,11:2398\n91#5:2434\n91#5:2440\n78#5,11:2448\n78#5,11:2484\n91#5:2520\n91#5:2525\n78#5,11:2532\n91#5:2565\n78#5,11:2572\n78#5,11:2613\n91#5:2650\n91#5:2655\n78#5,11:2687\n78#5,11:2723\n91#5:2758\n78#5,11:2767\n78#5,11:2805\n91#5:2837\n91#5:2842\n91#5:2847\n78#5,11:2860\n91#5:2894\n78#5,11:2902\n78#5,11:2936\n91#5:2968\n78#5,11:2985\n91#5:3017\n91#5:3023\n456#6,8:1747\n464#6,3:1761\n467#6,3:1765\n456#6,8:1793\n464#6,3:1807\n467#6,3:1811\n456#6,8:1836\n464#6,3:1850\n467#6,3:1857\n456#6,8:1879\n464#6,3:1893\n467#6,3:1900\n456#6,8:1922\n464#6,3:1936\n456#6,8:1959\n464#6,3:1973\n467#6,3:1977\n467#6,3:1982\n456#6,8:2003\n464#6,3:2017\n467#6,3:2021\n456#6,8:2039\n464#6,3:2053\n456#6,8:2075\n464#6,3:2089\n467#6,3:2093\n467#6,3:2103\n456#6,8:2187\n464#6,3:2201\n467#6,3:2207\n456#6,8:2231\n464#6,3:2245\n456#6,8:2268\n464#6,3:2282\n467#6,3:2308\n467#6,3:2314\n25#6:2323\n456#6,8:2376\n464#6,3:2390\n456#6,8:2409\n464#6,3:2423\n467#6,3:2431\n467#6,3:2437\n456#6,8:2459\n464#6,3:2473\n456#6,8:2495\n464#6,3:2509\n467#6,3:2517\n467#6,3:2522\n456#6,8:2543\n464#6,3:2557\n467#6,3:2562\n456#6,8:2583\n464#6,3:2597\n456#6,8:2624\n464#6,3:2638\n467#6,3:2647\n467#6,3:2652\n456#6,8:2698\n464#6,3:2712\n456#6,8:2734\n464#6,3:2748\n467#6,3:2755\n456#6,8:2778\n464#6,3:2792\n456#6,8:2816\n464#6,3:2830\n467#6,3:2834\n467#6,3:2839\n467#6,3:2844\n456#6,8:2871\n464#6,3:2885\n467#6,3:2891\n456#6,8:2913\n464#6,3:2927\n456#6,8:2947\n464#6,3:2961\n467#6,3:2965\n456#6,8:2996\n464#6,3:3010\n467#6,3:3014\n467#6,3:3020\n3737#7,6:1755\n3737#7,6:1801\n3737#7,6:1844\n3737#7,6:1887\n3737#7,6:1930\n3737#7,6:1967\n3737#7,6:2011\n3737#7,6:2047\n3737#7,6:2083\n3737#7,6:2195\n3737#7,6:2239\n3737#7,6:2276\n3737#7,6:2384\n3737#7,6:2417\n3737#7,6:2467\n3737#7,6:2503\n3737#7,6:2551\n3737#7,6:2591\n3737#7,6:2632\n3737#7,6:2706\n3737#7,6:2742\n3737#7,6:2786\n3737#7,6:2824\n3737#7,6:2879\n3737#7,6:2921\n3737#7,6:2955\n3737#7,6:3004\n58#8:1775\n92#8:2356\n58#8:2357\n75#8:2358\n74#9,6:1776\n80#9:1810\n84#9:1815\n74#9,6:1819\n80#9:1853\n84#9:1861\n74#9,6:1862\n80#9:1896\n84#9:1904\n78#9,2:2026\n80#9:2056\n84#9:2107\n73#9,7:2213\n80#9:2248\n84#9:2318\n75#9,5:2360\n80#9:2393\n84#9:2441\n74#9,6:2442\n80#9:2476\n84#9:2526\n74#9,6:2681\n80#9:2715\n74#9,6:2761\n80#9:2795\n84#9:2843\n84#9:2848\n1#10:2057\n87#11,6:2170\n93#11:2204\n97#11:2211\n86#11,7:2250\n93#11:2285\n97#11:2312\n91#11,2:2396\n93#11:2426\n97#11:2435\n86#11,7:2477\n93#11:2512\n97#11:2521\n91#11,2:2530\n93#11:2560\n97#11:2566\n91#11,2:2570\n93#11:2600\n91#11,2:2611\n93#11:2641\n97#11:2651\n97#11:2656\n87#11,6:2854\n93#11:2888\n97#11:2895\n487#12,4:2319\n491#12,2:2327\n495#12:2333\n487#13:2329\n1878#14,2:2394\n1869#14:2427\n1870#14:2430\n1880#14:2436\n1878#14,2:2642\n1880#14:2646\n774#14:2970\n865#14,2:2971\n1869#14:2973\n1870#14:3019\n81#15:2657\n107#15,2:2658\n81#15:2660\n107#15,2:2661\n81#15:2663\n107#15,2:2664\n81#15:2666\n107#15,2:2667\n81#15:2849\n107#15,2:2850\n74#16:2896\n*S KotlinDebug\n*F\n+ 1 RealtimeSportScreen.kt\ncom/heytap/sports/realtimeui/RealtimeSportScreenKt\n*L\n96#1:1625,6\n107#1:1631,6\n114#1:1637,6\n119#1:1643,6\n122#1:1649,6\n125#1:1655,6\n128#1:1661,6\n129#1:1667,6\n133#1:1673,6\n134#1:1679,6\n160#1:1685,6\n161#1:1691,6\n162#1:1697,6\n163#1:1703,6\n177#1:1709,6\n180#1:1715,6\n181#1:1721,6\n938#1:2124,6\n969#1:2132,6\n972#1:2138,6\n975#1:2144,6\n1078#1:2155,6\n1091#1:2161,6\n1183#1:2287,6\n1193#1:2295,6\n1205#1:2302,6\n1240#1:2324,3\n1240#1:2330,3\n1241#1:2334,6\n1242#1:2340,6\n1243#1:2346,6\n1598#1:2604,6\n259#1:2669,6\n260#1:2675,6\n1306#1:2974,6\n309#1:1727\n311#1:1728\n313#1:1729\n412#1:1770\n421#1:1771\n422#1:1772\n430#1:1773\n431#1:1774\n510#1:1816\n511#1:1817\n513#1:1818\n520#1:1854\n521#1:1855\n522#1:1856\n638#1:1897\n645#1:1898\n646#1:1899\n673#1:1940\n680#1:1941\n681#1:1942\n764#1:2058\n780#1:2098\n790#1:2099\n791#1:2100\n792#1:2101\n804#1:2102\n825#1:2108\n826#1:2109\n827#1:2110\n828#1:2111\n829#1:2112\n856#1:2113\n869#1:2114\n873#1:2115\n874#1:2116\n878#1:2117\n889#1:2118\n906#1:2119\n908#1:2120\n910#1:2121\n910#1:2122\n920#1:2123\n946#1:2130\n981#1:2131\n1051#1:2150\n1051#1:2151\n1056#1:2152\n1056#1:2153\n1077#1:2154\n1118#1:2167\n1119#1:2168\n1120#1:2169\n1127#1:2205\n1129#1:2206\n1149#1:2212\n1164#1:2249\n1173#1:2286\n1187#1:2293\n1192#1:2294\n1198#1:2301\n1210#1:2313\n1428#1:2352\n1429#1:2353\n1433#1:2354\n1434#1:2355\n1438#1:2359\n1468#1:2428\n1470#1:2429\n1507#1:2513\n1508#1:2514\n1511#1:2515\n1512#1:2516\n1533#1:2527\n1546#1:2528\n1548#1:2529\n1553#1:2561\n1575#1:2567\n1579#1:2568\n1580#1:2569\n1593#1:2601\n1596#1:2602\n1597#1:2603\n1601#1:2610\n1607#1:2644\n1609#1:2645\n566#1:2716\n574#1:2752\n575#1:2753\n585#1:2754\n592#1:2760\n595#1:2796\n600#1:2797\n601#1:2798\n1006#1:2852\n1007#1:2853\n1013#1:2889\n1015#1:2890\n344#1:1730,6\n344#1:1764\n344#1:1769\n667#1:1905,6\n667#1:1939\n676#1:1943,5\n676#1:1976\n676#1:1981\n667#1:1986\n709#1:1987,5\n709#1:2020\n709#1:2025\n760#1:2059,5\n760#1:2092\n760#1:2097\n563#1:2717,6\n563#1:2751\n563#1:2759\n596#1:2799,6\n596#1:2833\n596#1:2838\n1253#1:2897,5\n1253#1:2930\n1272#1:2931,5\n1272#1:2964\n1272#1:2969\n1303#1:2980,5\n1303#1:3013\n1303#1:3018\n1253#1:3024\n344#1:1736,11\n344#1:1768\n476#1:1782,11\n476#1:1814\n507#1:1825,11\n507#1:1860\n632#1:1868,11\n632#1:1903\n667#1:1911,11\n676#1:1948,11\n676#1:1980\n667#1:1985\n709#1:1992,11\n709#1:2024\n753#1:2028,11\n760#1:2064,11\n760#1:2096\n753#1:2106\n1115#1:2176,11\n1115#1:2210\n1151#1:2220,11\n1167#1:2257,11\n1167#1:2311\n1151#1:2317\n1443#1:2365,11\n1449#1:2398,11\n1449#1:2434\n1443#1:2440\n1497#1:2448,11\n1498#1:2484,11\n1498#1:2520\n1497#1:2525\n1545#1:2532,11\n1545#1:2565\n1577#1:2572,11\n1594#1:2613,11\n1594#1:2650\n1577#1:2655\n562#1:2687,11\n563#1:2723,11\n563#1:2758\n589#1:2767,11\n596#1:2805,11\n596#1:2837\n589#1:2842\n562#1:2847\n1003#1:2860,11\n1003#1:2894\n1253#1:2902,11\n1272#1:2936,11\n1272#1:2968\n1303#1:2985,11\n1303#1:3017\n1253#1:3023\n344#1:1747,8\n344#1:1761,3\n344#1:1765,3\n476#1:1793,8\n476#1:1807,3\n476#1:1811,3\n507#1:1836,8\n507#1:1850,3\n507#1:1857,3\n632#1:1879,8\n632#1:1893,3\n632#1:1900,3\n667#1:1922,8\n667#1:1936,3\n676#1:1959,8\n676#1:1973,3\n676#1:1977,3\n667#1:1982,3\n709#1:2003,8\n709#1:2017,3\n709#1:2021,3\n753#1:2039,8\n753#1:2053,3\n760#1:2075,8\n760#1:2089,3\n760#1:2093,3\n753#1:2103,3\n1115#1:2187,8\n1115#1:2201,3\n1115#1:2207,3\n1151#1:2231,8\n1151#1:2245,3\n1167#1:2268,8\n1167#1:2282,3\n1167#1:2308,3\n1151#1:2314,3\n1240#1:2323\n1443#1:2376,8\n1443#1:2390,3\n1449#1:2409,8\n1449#1:2423,3\n1449#1:2431,3\n1443#1:2437,3\n1497#1:2459,8\n1497#1:2473,3\n1498#1:2495,8\n1498#1:2509,3\n1498#1:2517,3\n1497#1:2522,3\n1545#1:2543,8\n1545#1:2557,3\n1545#1:2562,3\n1577#1:2583,8\n1577#1:2597,3\n1594#1:2624,8\n1594#1:2638,3\n1594#1:2647,3\n1577#1:2652,3\n562#1:2698,8\n562#1:2712,3\n563#1:2734,8\n563#1:2748,3\n563#1:2755,3\n589#1:2778,8\n589#1:2792,3\n596#1:2816,8\n596#1:2830,3\n596#1:2834,3\n589#1:2839,3\n562#1:2844,3\n1003#1:2871,8\n1003#1:2885,3\n1003#1:2891,3\n1253#1:2913,8\n1253#1:2927,3\n1272#1:2947,8\n1272#1:2961,3\n1272#1:2965,3\n1303#1:2996,8\n1303#1:3010,3\n1303#1:3014,3\n1253#1:3020,3\n344#1:1755,6\n476#1:1801,6\n507#1:1844,6\n632#1:1887,6\n667#1:1930,6\n676#1:1967,6\n709#1:2011,6\n753#1:2047,6\n760#1:2083,6\n1115#1:2195,6\n1151#1:2239,6\n1167#1:2276,6\n1443#1:2384,6\n1449#1:2417,6\n1497#1:2467,6\n1498#1:2503,6\n1545#1:2551,6\n1577#1:2591,6\n1594#1:2632,6\n562#1:2706,6\n563#1:2742,6\n589#1:2786,6\n596#1:2824,6\n1003#1:2879,6\n1253#1:2921,6\n1272#1:2955,6\n1303#1:3004,6\n431#1:1775\n1436#1:2356\n1436#1:2357\n1436#1:2358\n476#1:1776,6\n476#1:1810\n476#1:1815\n507#1:1819,6\n507#1:1853\n507#1:1861\n632#1:1862,6\n632#1:1896\n632#1:1904\n753#1:2026,2\n753#1:2056\n753#1:2107\n1151#1:2213,7\n1151#1:2248\n1151#1:2318\n1443#1:2360,5\n1443#1:2393\n1443#1:2441\n1497#1:2442,6\n1497#1:2476\n1497#1:2526\n562#1:2681,6\n562#1:2715\n589#1:2761,6\n589#1:2795\n589#1:2843\n562#1:2848\n1115#1:2170,6\n1115#1:2204\n1115#1:2211\n1167#1:2250,7\n1167#1:2285\n1167#1:2312\n1449#1:2396,2\n1449#1:2426\n1449#1:2435\n1498#1:2477,7\n1498#1:2512\n1498#1:2521\n1545#1:2530,2\n1545#1:2560\n1545#1:2566\n1577#1:2570,2\n1577#1:2600\n1594#1:2611,2\n1594#1:2641\n1594#1:2651\n1577#1:2656\n1003#1:2854,6\n1003#1:2888\n1003#1:2895\n1240#1:2319,4\n1240#1:2327,2\n1240#1:2333\n1240#1:2329\n1447#1:2394,2\n1458#1:2427\n1458#1:2430\n1447#1:2436\n1604#1:2642,2\n1604#1:2646\n1295#1:2970\n1295#1:2971,2\n1296#1:2973\n1296#1:3019\n107#1:2657\n107#1:2658,2\n128#1:2660\n128#1:2661,2\n133#1:2663\n133#1:2664,2\n177#1:2666\n177#1:2667,2\n938#1:2849\n938#1:2850,2\n1251#1:2896\n*E\n"})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt {
    public static final Unit A0(String str, boolean z, int i, Composer composer, int i2) {
        z0(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit A1(TabletMetricVariant tabletMetricVariant, RealtimeSportUiState arfVar, List list, int i, boolean z, Function0 function0, Function0 function02, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1016111288, i3, -1, "com.heytap.sports.realtimeui.RealtimeTabletLandscapeMapMetricPane.<anonymous>.<anonymous> (RealtimeSportScreen.kt:524)");
            }
            C1(arfVar, list, i, z, vof.y(tabletMetricVariant, BoxWithConstraints.mo491getMaxHeightD9Ej5fM(), 0, 4, null), function0, function02, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 12582912, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void B0(final RealtimeSportUiState arfVar, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final TabletMetricLayoutResult tabletMetricLayoutResult, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i2) {
        int i3;
        List<? extends List<RealtimeMetricUi>> list2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1625434591);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            list2 = list;
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(tabletMetricLayoutResult) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1625434591, i3, -1, "com.heytap.sports.realtimeui.RealtimeMetricContent (RealtimeSportScreen.kt:737)");
            }
            int columns = tabletMetricLayoutResult != null ? tabletMetricLayoutResult.getColumns() : 2;
            int size = arfVar.i().size();
            int primaryFontSizeSp = tabletMetricLayoutResult != null ? tabletMetricLayoutResult.getPrimaryFontSizeSp() : arfVar.getLayout() == RealtimeLayout.NO_MAP ? 64 : 58;
            int labelFontSizeSp = tabletMetricLayoutResult != null ? tabletMetricLayoutResult.getLabelFontSizeSp() : 14;
            float primaryToSecondaryGapDp = tabletMetricLayoutResult != null ? tabletMetricLayoutResult.getPrimaryToSecondaryGapDp() : vof.i(arfVar.getLayout(), size, columns, arfVar.getLayoutProfile()).getPrimaryToGridGapDp();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = primaryToSecondaryGapDp;
            int i4 = primaryFontSizeSp;
            int i5 = labelFontSizeSp;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, centerHorizontally, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            int i6 = i3;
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
            x1(arfVar, false, composerStartRestartGroup, (i6 & 14) | 48);
            RealtimeGoalUi realtimeGoalUiD = arfVar.getGoal();
            if (realtimeGoalUiD == null || !Intrinsics.areEqual(realtimeGoalUiD.getMetricKey(), arfVar.getPrimaryMetric().getKey())) {
                realtimeGoalUiD = null;
            }
            Modifier modifierM589height3ABfNKs = tabletMetricLayoutResult != null ? SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(tabletMetricLayoutResult.getPrimaryHeightDp())) : companion;
            Alignment center = companion2.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            RealtimeGoalUi realtimeGoalUi = realtimeGoalUiD;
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
            int i7 = i6 >> 3;
            int i8 = i7 & 896;
            Q0(arfVar.getPrimaryMetric(), realtimeGoalUi, z, i4, i5, -671088640, -1946157056, composerStartRestartGroup, i8, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 0);
            int i9 = i7 & 112;
            M0(list2, i, arfVar.getLayout(), arfVar.getLayoutProfile(), columns, size, z, arfVar.getGoal(), tabletMetricLayoutResult != null ? Dp.m4368boximpl(Dp.m4370constructorimpl(tabletMetricLayoutResult.getRowGapDp())) : null, tabletMetricLayoutResult != null ? Dp.m4368boximpl(Dp.m4370constructorimpl(tabletMetricLayoutResult.getSecondaryHeightDp())) : null, tabletMetricLayoutResult != null ? Dp.m4368boximpl(Dp.m4370constructorimpl(tabletMetricLayoutResult.getColumnGapDp())) : null, tabletMetricLayoutResult != null ? Integer.valueOf(tabletMetricLayoutResult.getSecondaryFontSizeSp()) : null, tabletMetricLayoutResult != null ? Integer.valueOf(tabletMetricLayoutResult.getLabelFontSizeSp()) : null, function0, function02, null, composerStartRestartGroup, (i7 & 126) | ((i6 << 9) & 3670016), (i6 >> 6) & 64512, 32768);
            composerStartRestartGroup = composerStartRestartGroup;
            if (tabletMetricLayoutResult == null && arfVar.getLayoutProfile() == RealtimeLayoutProfile.PHONE && arfVar.getLayout() == RealtimeLayout.MAP && list.size() > 1) {
                composerStartRestartGroup.startReplaceableGroup(-1460436061);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(20.0f)), composerStartRestartGroup, 6);
                J0(list.size(), i, z, companion, composerStartRestartGroup, i9 | ConfigPackage.FRAME_SIZE_4 | i8);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-1489947751);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.C0(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit B1(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, long j, Function0 function0, Function0 function02, int i2, Composer composer, int i3) {
        z1(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit C0(RealtimeSportUiState arfVar, List list, int i, boolean z, TabletMetricLayoutResult tabletMetricLayoutResult, Function0 function0, Function0 function02, int i2, Composer composer, int i3) {
        B0(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C1(final RealtimeSportUiState arfVar, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final TabletMetricLayoutResult tabletMetricLayoutResult, final Function0<Unit> function0, final Function0<Unit> function02, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        final Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1768112509);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(tabletMetricLayoutResult) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        }
        int i5 = 128 & i3;
        if (i5 == 0) {
            if ((12582912 & i2) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 8388608 : 4194304;
            }
            if ((4793491 & i4) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1768112509, i4, -1, "com.heytap.sports.realtimeui.RealtimeTabletMetricStack (RealtimeSportScreen.kt:707)");
                }
                Alignment center = tabletMetricLayoutResult.getVerticalAlignment() != TabletMetricVerticalAlignment.CENTER ? Alignment.INSTANCE.getCenter() : Alignment.INSTANCE.getTopCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                int i6 = i4;
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composer2 = composerStartRestartGroup;
                B0(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, composer2, i6 & 4194302);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeSportScreenKt.D1(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, modifier2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 12582912;
        modifier2 = modifier;
        if ((4793491 & i4) == 4793490) {
            if (i5 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (tabletMetricLayoutResult.getVerticalAlignment() != TabletMetricVerticalAlignment.CENTER) {
            }
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            int i62 = i4;
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                composer2 = composerStartRestartGroup;
                B0(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, composer2, i62 & 4194302);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D0(final List<RealtimeMetricUi> list, final RealtimeLayout realtimeLayout, final RealtimeLayoutProfile realtimeLayoutProfile, final int i, final int i2, final boolean z, final RealtimeGoalUi realtimeGoalUi, Dp dp, Dp dp2, Dp dp3, Integer num, Integer num2, Dp dp4, Composer composer, final int i3, final int i4, final int i5) {
        boolean z2;
        Dp dp5;
        Dp dp6;
        Dp dp7;
        int i6;
        int i7;
        Dp dp8;
        float f;
        float fM4370constructorimpl;
        Integer num3;
        float fM4370constructorimpl2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Iterator it;
        Composer composer2;
        final Integer num4;
        final Dp dp9;
        final Integer num5;
        final Dp dp10;
        final Dp dp11;
        final Dp dp12;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1328119521);
        int i8 = (i3 & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i3 : i3;
        int i9 = 1;
        if ((i3 & 48) == 0) {
            i8 |= composerStartRestartGroup.changed(realtimeLayout.ordinal()) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= composerStartRestartGroup.changed(realtimeLayoutProfile.ordinal()) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i8 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((196608 & i3) == 0) {
            z2 = z;
            i8 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((i3 & 1572864) == 0) {
            i8 |= composerStartRestartGroup.changed(realtimeGoalUi) ? 1048576 : 524288;
        }
        int i10 = 48;
        int i11 = i5 & 128;
        if (i11 != 0) {
            i8 |= 12582912;
            dp5 = dp;
        } else {
            dp5 = dp;
            if ((i3 & 12582912) == 0) {
                i8 |= composerStartRestartGroup.changed(dp5) ? 8388608 : 4194304;
            }
        }
        int i12 = i5 & 256;
        if (i12 != 0) {
            i8 |= 100663296;
            dp6 = dp2;
        } else {
            dp6 = dp2;
            if ((i3 & 100663296) == 0) {
                i8 |= composerStartRestartGroup.changed(dp6) ? 67108864 : 33554432;
            }
        }
        int i13 = i5 & 512;
        if (i13 != 0) {
            i8 |= 805306368;
            dp7 = dp3;
        } else {
            dp7 = dp3;
            if ((i3 & 805306368) == 0) {
                i8 |= composerStartRestartGroup.changed(dp7) ? 536870912 : 268435456;
            }
        }
        int i14 = 1024 & i5;
        if (i14 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = i4 | (composerStartRestartGroup.changed(num) ? 4 : 2);
        } else {
            i6 = i4;
        }
        int i15 = 2048 & i5;
        if (i15 != 0) {
            i6 |= 48;
            i7 = i15;
        } else if ((i4 & 48) == 0) {
            i7 = i15;
            i6 |= composerStartRestartGroup.changed(num2) ? 32 : 16;
        } else {
            i7 = i15;
        }
        int i16 = i6;
        int i17 = i5 & 4096;
        if (i17 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i16 |= composerStartRestartGroup.changed(dp4) ? 256 : 128;
            }
            if ((i8 & 306775187) != 306775186 && (i16 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                num5 = num2;
                dp10 = dp4;
                dp11 = dp7;
                dp12 = dp6;
                dp9 = dp5;
                composer2 = composerStartRestartGroup;
                num4 = num;
            } else {
                if (i11 != 0) {
                    dp5 = null;
                }
                if (i12 != 0) {
                    dp6 = null;
                }
                if (i13 != 0) {
                    dp7 = null;
                }
                Integer num6 = i14 == 0 ? null : num;
                Integer num7 = i7 == 0 ? null : num2;
                dp8 = i17 == 0 ? null : dp4;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1328119521, i8, i16, "com.heytap.sports.realtimeui.RealtimeMetricGrid (RealtimeSportScreen.kt:1423)");
                }
                boolean z3 = realtimeLayout != RealtimeLayout.MAP;
                boolean zB = umf.b(realtimeLayoutProfile);
                float fM4370constructorimpl3 = !z3 ? Dp.m4370constructorimpl(20) : Dp.m4370constructorimpl(40);
                int iIntValue = num6 == null ? num6.intValue() : !z3 ? 42 : 36;
                float fM4384unboximpl = dp7 == null ? dp7.m4384unboximpl() : Dp.m4370constructorimpl(24);
                if (dp8 == null) {
                    fM4370constructorimpl = dp8.m4384unboximpl();
                    f = fM4370constructorimpl3;
                } else {
                    f = fM4370constructorimpl3;
                    fM4370constructorimpl = Dp.m4370constructorimpl(288);
                }
                float f2 = fM4370constructorimpl;
                if (dp8 == null) {
                    num3 = num6;
                    fM4370constructorimpl2 = Dp.m4370constructorimpl(Dp.m4370constructorimpl(dp8.m4384unboximpl() - Dp.m4370constructorimpl((i - 1) * fM4384unboximpl)) / i);
                } else {
                    num3 = num6;
                    fM4370constructorimpl2 = Dp.m4370constructorimpl(132);
                }
                Dp dp13 = dp7;
                int iIntValue2 = num7 == null ? num7.intValue() : 14;
                Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(Modifier.INSTANCE, f2);
                Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Dp dp14 = dp6;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Dp dp15 = dp5;
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1076635175);
                it = CollectionsKt.chunked(list, i).iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List<RealtimeMetricUi> list2 = (List) next;
                    if (i18 > 0) {
                        composerStartRestartGroup.startReplaceableGroup(-2036759074);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, dp15 != null ? dp15.m4384unboximpl() : f), composerStartRestartGroup, 0);
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1230883892);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Modifier modifierM589height3ABfNKs = dp14 != null ? SizeKt.m589height3ABfNKs(Modifier.INSTANCE, dp14.m4384unboximpl()) : Modifier.INSTANCE;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = Arrangement.INSTANCE.m463spacedBy0680j_4(fM4384unboximpl);
                    float f3 = fM4384unboximpl;
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifier = modifierM589height3ABfNKs;
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, centerVertically, composerStartRestartGroup, i10);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Iterator it2 = it;
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(-558366514);
                    for (RealtimeMetricUi realtimeMetricUi : list2) {
                        o0(realtimeMetricUi, (realtimeGoalUi == null || !Intrinsics.areEqual(realtimeGoalUi.getMetricKey(), realtimeMetricUi.getKey())) ? null : realtimeGoalUi, z2, iIntValue, zB ? Dp.m4370constructorimpl(vof.r().getMetricLabelGapDp()) : Dp.m4370constructorimpl(i9), SizeKt.m608width3ABfNKs(Modifier.INSTANCE, fM4370constructorimpl2), iIntValue2, -436207616, -1946157056, composerStartRestartGroup, (i8 >> 9) & 896, 0);
                        z2 = z;
                        i9 = 1;
                    }
                    Composer composer3 = composerStartRestartGroup;
                    composer3.endReplaceableGroup();
                    composer3.startReplaceableGroup(-558341230);
                    int size = i - list2.size();
                    for (int i20 = 0; i20 < size; i20++) {
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, fM4370constructorimpl2), composer3, 0);
                    }
                    i9 = 1;
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    z2 = z;
                    composerStartRestartGroup = composer3;
                    i18 = i19;
                    it = it2;
                    i10 = 48;
                    fM4384unboximpl = f3;
                }
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                num4 = num3;
                dp9 = dp15;
                num5 = num7;
                dp10 = dp8;
                dp11 = dp13;
                dp12 = dp14;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.eqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeSportScreenKt.E0(list, realtimeLayout, realtimeLayoutProfile, i, i2, z, realtimeGoalUi, dp9, dp12, dp11, num4, num5, dp10, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i16 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i8 & 306775187) != 306775186) {
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            if (i14 == 0) {
            }
            if (i7 == 0) {
            }
            if (i17 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (realtimeLayout != RealtimeLayout.MAP) {
            }
            boolean zB2 = umf.b(realtimeLayoutProfile);
            if (!z3) {
            }
            int iIntValue3 = num6 == null ? num6.intValue() : !z3 ? 42 : 36;
            if (dp7 == null) {
            }
            if (dp8 == null) {
            }
            float f22 = fM4370constructorimpl;
            if (dp8 == null) {
            }
            Dp dp132 = dp7;
            int iIntValue22 = num7 == null ? num7.intValue() : 14;
            Modifier modifierM608width3ABfNKs2 = SizeKt.m608width3ABfNKs(Modifier.INSTANCE, f22);
            Arrangement.Vertical top2 = Arrangement.INSTANCE.getTop();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Dp dp142 = dp6;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Dp dp152 = dp5;
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1076635175);
                it = CollectionsKt.chunked(list, i).iterator();
                int i182 = 0;
                while (it.hasNext()) {
                }
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                num4 = num3;
                dp9 = dp152;
                num5 = num7;
                dp10 = dp8;
                dp11 = dp132;
                dp12 = dp142;
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit D1(RealtimeSportUiState arfVar, List list, int i, boolean z, TabletMetricLayoutResult tabletMetricLayoutResult, Function0 function0, Function0 function02, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        C1(arfVar, list, i, z, tabletMetricLayoutResult, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final Unit E0(List list, RealtimeLayout realtimeLayout, RealtimeLayoutProfile realtimeLayoutProfile, int i, int i2, boolean z, RealtimeGoalUi realtimeGoalUi, Dp dp, Dp dp2, Dp dp3, Integer num, Integer num2, Dp dp4, int i3, int i4, int i5, Composer composer, int i6) {
        D0(list, realtimeLayout, realtimeLayoutProfile, i, i2, z, realtimeGoalUi, dp, dp2, dp3, num, num2, dp4, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void E1(final RealtimeSportUiState arfVar, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final long j, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i2) {
        int i3;
        RealtimeScreenLayoutInfo realtimeScreenLayoutInfo2;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function32;
        List<? extends List<RealtimeMetricUi>> list2;
        int i4;
        boolean z2;
        long j2;
        Function0<Unit> function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(1686565010);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo2) ? 32 : 16;
        } else {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            function32 = function3;
            i3 |= composerStartRestartGroup.changedInstance(function32) ? 256 : 128;
        } else {
            function32 = function3;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            list2 = list;
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i2 & 24576) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        } else {
            i4 = i;
        }
        if ((196608 & i2) == 0) {
            z2 = z;
            i3 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((1572864 & i2) == 0) {
            j2 = j;
            i3 |= composerStartRestartGroup.changed(j2) ? 1048576 : 524288;
        } else {
            j2 = j;
        }
        if ((12582912 & i2) == 0) {
            function04 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function04) ? 8388608 : 4194304;
        } else {
            function04 = function0;
        }
        if ((100663296 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function03) ? 536870912 : 268435456;
        }
        if ((306783379 & i3) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1686565010, i3, -1, "com.heytap.sports.realtimeui.RealtimeTabletPortraitMapShell (RealtimeSportScreen.kt:554)");
            }
            final TabletMetricVariant tabletMetricVariant = TabletMetricVariant.MAP_PORTRAIT;
            final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo3 = realtimeScreenLayoutInfo2;
            final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function33 = function32;
            final List<? extends List<RealtimeMetricUi>> list3 = list2;
            final int i5 = i4;
            final boolean z3 = z2;
            final Function0<Unit> function05 = function04;
            final long j3 = j2;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -132685208, true, new Function3() { // from class: com.oplus.aiunit.vision.spf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RealtimeSportScreenKt.F1(tabletMetricVariant, j3, function33, arfVar, z3, function05, realtimeScreenLayoutInfo3, list3, i5, function02, function03, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), composerStartRestartGroup, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.upf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.G1(arfVar, realtimeScreenLayoutInfo, function3, list, i, z, j, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void F0(final RealtimeSportUiState arfVar, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final long j, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i2) {
        RealtimeSportUiState arfVar2;
        int i3;
        RealtimeScreenLayoutInfo realtimeScreenLayoutInfo2;
        List<? extends List<RealtimeMetricUi>> list2;
        int i4;
        boolean z2;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Function0<Unit> function06;
        Composer composerStartRestartGroup = composer.startRestartGroup(119131567);
        if ((i2 & 6) == 0) {
            arfVar2 = arfVar;
            i3 = (composerStartRestartGroup.changedInstance(arfVar2) ? 4 : 2) | i2;
        } else {
            arfVar2 = arfVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo2) ? 32 : 16;
        } else {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            list2 = list;
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 2048 : 1024;
        } else {
            i4 = i;
        }
        if ((i2 & 24576) == 0) {
            z2 = z;
            i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            function04 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function04) ? 1048576 : 524288;
        } else {
            function04 = function0;
        }
        if ((12582912 & i2) == 0) {
            function05 = function02;
            i3 |= composerStartRestartGroup.changedInstance(function05) ? 8388608 : 4194304;
        } else {
            function05 = function02;
        }
        if ((100663296 & i2) == 0) {
            function06 = function03;
            i3 |= composerStartRestartGroup.changedInstance(function06) ? 67108864 : 33554432;
        } else {
            function06 = function03;
        }
        if ((38347923 & i3) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(119131567, i3, -1, "com.heytap.sports.realtimeui.RealtimeMetricPane (RealtimeSportScreen.kt:448)");
            }
            if (!realtimeScreenLayoutInfo2.getHasMap()) {
                composerStartRestartGroup.startReplaceableGroup(1405897817);
                int i5 = 65534 & i3;
                int i6 = i3 >> 3;
                q0(arfVar2, realtimeScreenLayoutInfo2, list2, i4, z2, function04, function05, function06, composerStartRestartGroup, i5 | (458752 & i6) | (i6 & 3670016) | (i6 & 29360128));
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ppf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RealtimeSportScreenKt.G0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceableGroup(1389134195);
            composerStartRestartGroup.endReplaceableGroup();
            if (realtimeScreenLayoutInfo.getIsLandscapeTablet()) {
                composerStartRestartGroup.startReplaceableGroup(1406311233);
                int i7 = i3 >> 3;
                z1(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function02, function03, composerStartRestartGroup, (524286 & i3) | (i7 & 3670016) | (i7 & 29360128));
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qpf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RealtimeSportScreenKt.H0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceableGroup(1389134195);
            composerStartRestartGroup.endReplaceableGroup();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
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
            Dp phoneMapHeight = realtimeScreenLayoutInfo.getPhoneMapHeight();
            if (phoneMapHeight == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, phoneMapHeight.m4384unboximpl()), composerStartRestartGroup, 0);
            int i8 = i3 >> 3;
            int i9 = (i3 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168);
            int i10 = i3 >> 6;
            B0(arfVar, list, i, z, null, function02, function03, composerStartRestartGroup, i9 | (i10 & 458752) | (i10 & 3670016));
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.I0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit F1(TabletMetricVariant tabletMetricVariant, long j, Function3 function3, RealtimeSportUiState arfVar, boolean z, Function0 function0, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, Function0 function02, Function0 function03, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        boolean z2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-132685208, i3, -1, "com.heytap.sports.realtimeui.RealtimeTabletPortraitMapShell.<anonymous> (RealtimeSportScreen.kt:557)");
            }
            TabletPortraitMapShellLayout tabletPortraitMapShellLayoutA = vof.A(BoxWithConstraints.mo491getMaxHeightD9Ej5fM(), vof.G(tabletMetricVariant));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(tabletPortraitMapShellLayoutA.getMapHeightDp()));
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (function3 == null) {
                composer.startReplaceableGroup(-557553441);
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(951845730);
                function3.invoke(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), composer, 6);
                composer.endReplaceableGroup();
                Unit unit = Unit.INSTANCE;
            }
            H1(arfVar.getSportTitle(), z, function0, SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarTopDp()), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarHorizontalInsetDp()), composer, ConfigPackage.FRAME_SIZE_4);
            if (arfVar.getGps() == null || !vof.C(arfVar.getLayout(), arfVar.getLayoutProfile())) {
                z2 = z;
                composer.startReplaceableGroup(-578217730);
            } else {
                composer.startReplaceableGroup(-556966517);
                RealtimeGpsUi realtimeGpsUiE = arfVar.getGps();
                Modifier modifierAlign = boxScopeInstance.align(companion, companion2.getBottomEnd());
                float f = 16;
                z2 = z;
                l0(realtimeGpsUiE, z2, PaddingKt.m558paddingqDBjuR0$default(modifierAlign, 0.0f, 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 3, null), composer, 0);
            }
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(tabletPortraitMapShellLayoutA.getBottomHeightDp())), j, null, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(tabletPortraitMapShellLayoutA.getDataTopGapDp())), composer, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(tabletPortraitMapShellLayoutA.getMetricLayout().getHorizontalInsetDp()), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(tabletPortraitMapShellLayoutA.getControlBandHeightDp()), 7, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            C1(arfVar, list, i, z2, tabletPortraitMapShellLayoutA.getMetricLayout(), function02, function03, SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), composer, 12582912, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit G0(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, long j, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        F0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit G1(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, Function3 function3, List list, int i, boolean z, long j, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        E1(arfVar, realtimeScreenLayoutInfo, function3, list, i, z, j, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit H0(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, long j, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        F0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void H1(final String str, final boolean z, final Function0<Unit> function0, final Modifier modifier, final float f, final float f2, Composer composer, final int i) {
        int i2;
        Function0<Unit> function02;
        float f3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1066390540);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            function02 = function0;
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f3 = f;
            i2 |= composerStartRestartGroup.changed(f3) ? 16384 : 8192;
        } else {
            f3 = f;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1066390540, i2, -1, "com.heytap.sports.realtimeui.RealtimeTopBar (RealtimeSportScreen.kt:1065)");
            }
            final long jColor = ColorKt.Color(z ? 3875536895L : 3858759680L);
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sport_realtime_back, composerStartRestartGroup, 0);
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(modifier, f2, f3, f2, 0.0f, 8, null), 0.0f, 1, null), Dp.m4370constructorimpl(48));
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.gqf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.I1((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1224400529);
            boolean zChanged = ((i2 & 14) == 4) | composerStartRestartGroup.changed(jColor) | composerStartRestartGroup.changed(strStringResource) | ((i2 & 896) == 256);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                final Function0<Unit> function03 = function02;
                Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.hqf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.J1(str, jColor, strStringResource, function03, (COUIToolbar) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function12);
                objRememberedValue2 = function12;
            }
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.iqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.L1(str, z, function0, modifier, f, f2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit I0(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, long j, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        F0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final COUIToolbar I1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        COUIToolbar cOUIToolbar = new COUIToolbar(context);
        cOUIToolbar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        cOUIToolbar.setContentInsetsRelative(0, cOUIToolbar.getContentInsetEnd());
        cOUIToolbar.setContentInsetStartWithNavigation(0);
        cOUIToolbar.setTitleMargin(0, cOUIToolbar.getTitleMarginTop(), cOUIToolbar.getTitleMarginEnd(), cOUIToolbar.getTitleMarginBottom());
        return cOUIToolbar;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J0(final int i, final int i2, final boolean z, final Modifier modifier, Composer composer, final int i3) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(512275825);
        int i4 = (i3 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(512275825, i4, -1, "com.heytap.sports.realtimeui.RealtimePageIndicator (RealtimeSportScreen.kt:1542)");
            }
            if (i <= 1) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.dqf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RealtimeSportScreenKt.K0(i, i2, z, modifier, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifier, Dp.m4370constructorimpl(6.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = Arrangement.INSTANCE.m463spacedBy0680j_4(Dp.m4370constructorimpl(6));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(2129076899);
            for (int i5 = 0; i5 < i; i5++) {
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(6.0f)), RoundedCornerShapeKt.getCircleShape()), i5 == i2 ? ColorKt.Color(z ? 3875536895L : 3858759680L) : ColorKt.Color(z ? 1090519039 : 855638016), null, 2, null), composerStartRestartGroup, 0);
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
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.fqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.L0(i, i2, z, modifier, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit J1(String str, long j, String str2, final Function0 function0, COUIToolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        toolbar.setTitle(str);
        toolbar.setTitleTextColor(ColorKt.m2113toArgb8_81llA(j));
        Drawable drawable = AppCompatResources.getDrawable(toolbar.getContext(), com.support.appcompat.R$drawable.coui_back_arrow);
        if (drawable == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        toolbar.setNavigationIcon(drawable);
        toolbar.setNavigationContentDescription(str2);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uqf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RealtimeSportScreenKt.K1(function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit K0(int i, int i2, boolean z, Modifier modifier, int i3, Composer composer, int i4) {
        J0(i, i2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final void K1(Function0 function0, View view) {
        pqc.a().a("moduleid", 4).b();
        function0.invoke();
    }

    public static final Unit L0(int i, int i2, boolean z, Modifier modifier, int i3, Composer composer, int i4) {
        J0(i, i2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit L1(String str, boolean z, Function0 function0, Modifier modifier, float f, float f2, int i, Composer composer, int i2) {
        H1(str, z, function0, modifier, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M0(final List<? extends List<RealtimeMetricUi>> list, final int i, final RealtimeLayout realtimeLayout, final RealtimeLayoutProfile realtimeLayoutProfile, final int i2, final int i3, final boolean z, final RealtimeGoalUi realtimeGoalUi, Dp dp, Dp dp2, Dp dp3, Integer num, Integer num2, final Function0<Unit> function0, final Function0<Unit> function02, Modifier modifier, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        Dp dp4;
        Dp dp5;
        int i9;
        int i10;
        int i11;
        int i12;
        Object objRememberedValue;
        Composer.Companion companion;
        Object objRememberedValue2;
        int i13;
        final Animatable animatable;
        Object objRememberedValue3;
        final MutableState mutableState;
        boolean zChangedInstance;
        Object objRememberedValue4;
        Object obj;
        final Dp dp6;
        final Modifier modifier2;
        final Dp dp7;
        final Dp dp8;
        final Integer num3;
        final Integer num4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(141200466);
        if ((i4 & 6) == 0) {
            i7 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimeLayout.ordinal()) ? 256 : 128;
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimeLayoutProfile.ordinal()) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i8 = i2;
            i7 |= composerStartRestartGroup.changed(i8) ? 16384 : 8192;
        } else {
            i8 = i2;
        }
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i7 |= composerStartRestartGroup.changed(i3) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimeGoalUi) ? 8388608 : 4194304;
        }
        int i14 = i6 & 256;
        if (i14 != 0) {
            i7 |= 100663296;
            dp4 = dp;
        } else {
            dp4 = dp;
            if ((i4 & 100663296) == 0) {
                i7 |= composerStartRestartGroup.changed(dp4) ? 67108864 : 33554432;
            }
        }
        int i15 = i6 & 512;
        if (i15 != 0) {
            i7 |= 805306368;
            dp5 = dp2;
        } else {
            dp5 = dp2;
            if ((i4 & 805306368) == 0) {
                i7 |= composerStartRestartGroup.changed(dp5) ? 536870912 : 268435456;
            }
        }
        int i16 = i6 & 1024;
        if (i16 != 0) {
            i9 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i9 = i5 | (composerStartRestartGroup.changed(dp3) ? 4 : 2);
        } else {
            i9 = i5;
        }
        int i17 = i6 & 2048;
        if (i17 != 0) {
            i9 |= 48;
            i10 = i17;
        } else if ((i5 & 48) == 0) {
            i10 = i17;
            i9 |= composerStartRestartGroup.changed(num) ? 32 : 16;
        } else {
            i10 = i17;
        }
        int i18 = i9;
        int i19 = i6 & 4096;
        if (i19 == 0) {
            i11 = i18;
            if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i11 |= composerStartRestartGroup.changed(num2) ? 256 : 128;
            }
            if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i11 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
            }
            if ((i5 & 24576) == 0) {
                i11 |= composerStartRestartGroup.changedInstance(function02) ? 16384 : 8192;
            }
            i12 = i6 & 32768;
            if (i12 == 0) {
                i11 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i11 |= composerStartRestartGroup.changed(modifier) ? 131072 : 65536;
            }
            int i20 = i11;
            if ((i7 & 306783379) != 306783378 && (74899 & i20) == 74898 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                dp6 = dp3;
                num3 = num;
                num4 = num2;
                modifier2 = modifier;
                dp8 = dp5;
                dp7 = dp4;
            } else {
                final Dp dp9 = i14 == 0 ? null : dp4;
                final Dp dp10 = i15 == 0 ? null : dp5;
                Dp dp11 = i16 == 0 ? null : dp3;
                final Integer num5 = i10 == 0 ? null : num;
                Integer num6 = i19 == 0 ? null : num2;
                Modifier modifier3 = i12 == 0 ? Modifier.INSTANCE : modifier;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(141200466, i7, i20, "com.heytap.sports.realtimeui.RealtimePagedMetricGrid (RealtimeSportScreen.kt:1238)");
                }
                composerStartRestartGroup.startReplaceableGroup(773894976);
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                composerStartRestartGroup.endReplaceableGroup();
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 != companion.getEmpty()) {
                    i13 = 2;
                    objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    i13 = 2;
                }
                animatable = (Animatable) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                final Dp dp12 = dp11;
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, i13, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceableGroup();
                Integer numValueOf = Integer.valueOf(list.size());
                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                    obj = null;
                    objRememberedValue4 = new RealtimeSportScreenKt$RealtimePagedMetricGrid$1$1(mutableState, animatable, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    obj = null;
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                final Integer num7 = num6;
                final int i21 = i8;
                Modifier modifier4 = modifier3;
                BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, obj)), Alignment.INSTANCE.getTopCenter(), false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2043323844, true, new Function3() { // from class: com.oplus.aiunit.vision.sqf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return RealtimeSportScreenKt.N0(dp12, list, i, animatable, mutableState, coroutineScope, function0, function02, realtimeLayout, realtimeLayoutProfile, i21, i3, z, realtimeGoalUi, dp9, dp10, num5, num7, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }), composerStartRestartGroup, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                dp6 = dp12;
                modifier2 = modifier4;
                dp7 = dp9;
                dp8 = dp10;
                num3 = num5;
                num4 = num7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.tqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RealtimeSportScreenKt.P0(list, i, realtimeLayout, realtimeLayoutProfile, i2, i3, z, realtimeGoalUi, dp7, dp8, dp6, num3, num4, function0, function02, modifier2, i4, i5, i6, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i11 = i18 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i5 & 24576) == 0) {
        }
        i12 = i6 & 32768;
        if (i12 == 0) {
        }
        int i202 = i11;
        if ((i7 & 306783379) != 306783378) {
            if (i14 == 0) {
            }
            if (i15 == 0) {
            }
            if (i16 == 0) {
            }
            if (i10 == 0) {
            }
            if (i19 == 0) {
            }
            if (i12 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceableGroup(773894976);
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            composerStartRestartGroup.endReplaceableGroup();
            final CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 != companion.getEmpty()) {
            }
            animatable = (Animatable) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            final Dp dp122 = dp11;
            if (objRememberedValue3 == companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceableGroup();
            Integer numValueOf2 = Integer.valueOf(list.size());
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                obj = null;
                objRememberedValue4 = new RealtimeSportScreenKt$RealtimePagedMetricGrid$1$1(mutableState, animatable, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composerStartRestartGroup, 0);
                final Integer num72 = num6;
                final int i212 = i8;
                Modifier modifier42 = modifier3;
                BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, obj)), Alignment.INSTANCE.getTopCenter(), false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2043323844, true, new Function3() { // from class: com.oplus.aiunit.vision.sqf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return RealtimeSportScreenKt.N0(dp122, list, i, animatable, mutableState, coroutineScope2, function0, function02, realtimeLayout, realtimeLayoutProfile, i212, i3, z, realtimeGoalUi, dp9, dp10, num5, num72, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }), composerStartRestartGroup, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                dp6 = dp122;
                modifier2 = modifier42;
                dp7 = dp9;
                dp8 = dp10;
                num3 = num5;
                num4 = num72;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit N0(Dp dp, List list, int i, Animatable animatable, MutableState mutableState, CoroutineScope coroutineScope, Function0 function0, Function0 function02, RealtimeLayout realtimeLayout, RealtimeLayoutProfile realtimeLayoutProfile, int i2, int i3, boolean z, RealtimeGoalUi realtimeGoalUi, Dp dp2, Dp dp3, Integer num, Integer num2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i4) {
        float f;
        final float fCoerceIn;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        int i5 = (i4 & 6) == 0 ? i4 | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i4;
        if ((i5 & 19) == 18 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2043323844, i5, -1, "com.heytap.sports.realtimeui.RealtimePagedMetricGrid.<anonymous> (RealtimeSportScreen.kt:1250)");
            }
            float fMo305toPx0680j_4 = ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(BoxWithConstraints.mo492getMaxWidthD9Ej5fM());
            Dp dpM4368boximpl = dp != null ? Dp.m4368boximpl(BoxWithConstraints.mo492getMaxWidthD9Ej5fM()) : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierS1 = S1(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), list.size() > 1, i, list.size(), fMo305toPx0680j_4, animatable, mutableState, coroutineScope, function0, function02);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment topCenter = companion2.getTopCenter();
            composer2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composer2, 6);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierS1);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierM2219graphicsLayerAp8cVGQ$default = GraphicsLayerModifierKt.m2219graphicsLayerAp8cVGQ$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131067, null);
            Alignment topCenter2 = companion2.getTopCenter();
            composer2.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(topCenter2, false, composer2, 6);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM2219graphicsLayerAp8cVGQ$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            int i6 = 1;
            float f2 = 0.0f;
            D0((List) CollectionsKt.first(list), realtimeLayout, realtimeLayoutProfile, i2, i3, z, realtimeGoalUi, dp2, dp3, dp, num, num2, dpM4368boximpl, composer2, 0, 0, 0);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.startReplaceableGroup(327636279);
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i - 1), Integer.valueOf(i), Integer.valueOf(i + 1)});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0 && iIntValue < list.size()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                final float fFloatValue = ((Number) animatable.getValue()).floatValue() + ((iIntValue2 - i) * fMo305toPx0680j_4);
                if (fMo305toPx0680j_4 > f2) {
                    f = f2;
                    fCoerceIn = RangesKt.coerceIn(Math.abs(fFloatValue) / fMo305toPx0680j_4, f, 1.0f);
                } else {
                    f = f2;
                    fCoerceIn = f;
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i6, null);
                composer2.startReplaceableGroup(-1633490746);
                boolean zChanged = composer2.changed(fFloatValue) | composer2.changed(fCoerceIn);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.tpf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RealtimeSportScreenKt.O0(fFloatValue, fCoerceIn, (GraphicsLayerScope) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default, (Function1) objRememberedValue);
                Alignment topCenter3 = Alignment.INSTANCE.getTopCenter();
                composer2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(topCenter3, false, composer2, 6);
                composer2.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierGraphicsLayer);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy3, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                D0((List) list.get(iIntValue2), realtimeLayout, realtimeLayoutProfile, i2, i3, z, realtimeGoalUi, dp2, dp3, dp, num, num2, dpM4368boximpl, composer2, 0, 0, 0);
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                composer2 = composer;
                f2 = f;
                i6 = 1;
            }
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit O0(float f, float f2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationX(f);
        graphicsLayer.setAlpha(1.0f - (f2 * 0.46f));
        return Unit.INSTANCE;
    }

    public static final Unit P0(List list, int i, RealtimeLayout realtimeLayout, RealtimeLayoutProfile realtimeLayoutProfile, int i2, int i3, boolean z, RealtimeGoalUi realtimeGoalUi, Dp dp, Dp dp2, Dp dp3, Integer num, Integer num2, Function0 function0, Function0 function02, Modifier modifier, int i4, int i5, int i6, Composer composer, int i7) {
        M0(list, i, realtimeLayout, realtimeLayoutProfile, i2, i3, z, realtimeGoalUi, dp, dp2, dp3, num, num2, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Q0(final RealtimeMetricUi realtimeMetricUi, final RealtimeGoalUi realtimeGoalUi, final boolean z, final int i, int i2, int i3, int i4, Composer composer, final int i5, final int i6) {
        RealtimeMetricUi realtimeMetricUi2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long jColor;
        String captionAbove;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        String str;
        Modifier.Companion companion;
        float f;
        int i13;
        int i14;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        float f2;
        Object objRememberedValue;
        Composer.Companion companion2;
        int i15;
        Integer iconResourceId;
        int i16;
        final int i17;
        final int i18;
        final int i19;
        Integer colorArgb;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1897636957);
        if ((i5 & 6) == 0) {
            realtimeMetricUi2 = realtimeMetricUi;
            i7 = (composerStartRestartGroup.changed(realtimeMetricUi2) ? 4 : 2) | i5;
        } else {
            realtimeMetricUi2 = realtimeMetricUi;
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimeGoalUi) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i20 = i6 & 16;
        if (i20 == 0) {
            if ((i5 & 24576) == 0) {
                i8 = i2;
                i7 |= composerStartRestartGroup.changed(i8) ? 16384 : 8192;
            }
            if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                i9 = i3;
                i7 |= ((i6 & 32) == 0 && composerStartRestartGroup.changed(i9)) ? 131072 : 65536;
            } else {
                i9 = i3;
            }
            if ((i5 & 1572864) != 0) {
                i10 = i4;
                i7 |= ((i6 & 64) == 0 && composerStartRestartGroup.changed(i10)) ? 1048576 : 524288;
            } else {
                i10 = i4;
            }
            if ((i7 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i5 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i20 != 0) {
                        i8 = 14;
                    }
                    if ((i6 & 32) != 0) {
                        i7 &= -458753;
                        i9 = -671088640;
                    }
                    if ((i6 & 64) == 0) {
                        i7 &= -3670017;
                        i11 = -1946157056;
                        i12 = i9;
                    }
                    int i21 = i8;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1897636957, i7, -1, "com.heytap.sports.realtimeui.RealtimePrimaryMetric (RealtimeSportScreen.kt:1142)");
                    }
                    long jColor2 = z ? ColorKt.Color(3875536895L) : ColorKt.Color(i12);
                    if (realtimeGoalUi == null || (colorArgb = realtimeGoalUi.getColorArgb()) == null) {
                        Integer labelColorArgb = realtimeMetricUi2.getLabelColorArgb();
                        jColor = labelColorArgb == null ? ColorKt.Color(labelColorArgb.intValue()) : z ? ColorKt.Color(2332033023L) : ColorKt.Color(i11);
                    } else {
                        jColor = ColorKt.Color(colorArgb.intValue());
                    }
                    long j = jColor;
                    captionAbove = realtimeMetricUi2.getCaptionAbove();
                    float fM4370constructorimpl = Dp.m4370constructorimpl(captionAbove == null ? 40 : 0);
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Arrangement arrangement = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion4);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    if (captionAbove == null) {
                        composerStartRestartGroup.startReplaceableGroup(251338558);
                        long sp = TextUnitKt.getSp(18);
                        FontFamily fontFamilyB = mof.b();
                        FontWeight w600 = FontWeight.INSTANCE.getW600();
                        Integer captionColorArgb = realtimeMetricUi2.getCaptionColorArgb();
                        f = fM4370constructorimpl;
                        companion = companion4;
                        i14 = -1323940314;
                        i13 = 6;
                        TextKt.m1514Text4IGK_g(captionAbove, (Modifier) null, captionColorArgb != null ? ColorKt.Color(captionColorArgb.intValue()) : z ? ColorKt.Color(3875536895L) : ColorKt.Color(i12), sp, (FontStyle) null, w600, fontFamilyB, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 130450);
                        str = captionAbove;
                        composerStartRestartGroup = composerStartRestartGroup;
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(2)), composerStartRestartGroup, 6);
                    } else {
                        str = captionAbove;
                        companion = companion4;
                        f = fM4370constructorimpl;
                        i13 = 6;
                        i14 = -1323940314;
                        composerStartRestartGroup.startReplaceableGroup(208747689);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Alignment.Vertical centerVertically = companion3.getCenterVertically();
                    Arrangement.HorizontalOrVertical center = arrangement.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(i14);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.useNode();
                    } else {
                        composerStartRestartGroup.createNode(constructor2);
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    if (str != null || realtimeMetricUi.getIconResourceId() == null) {
                        f2 = f;
                        composerStartRestartGroup.startReplaceableGroup(1003709989);
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1047036612);
                        f2 = f;
                        SpacerKt.Spacer(SizeKt.m603size3ABfNKs(companion, f2), composerStartRestartGroup, 0);
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(4)), composerStartRestartGroup, i13);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    String formattedValue = realtimeMetricUi.getFormattedValue();
                    long sp2 = TextUnitKt.getSp(i);
                    FontFamily fontFamilyA = mof.a();
                    FontWeight w700 = FontWeight.INSTANCE.getW700();
                    composerStartRestartGroup.startReplaceableGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion2 = Composer.INSTANCE;
                    if (objRememberedValue == companion2.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.mqf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(RealtimeSportScreenKt.T0((Measured) obj));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Composer composer2 = composerStartRestartGroup;
                    float f3 = f2;
                    TextKt.m1514Text4IGK_g(formattedValue, rowScopeInstance.alignBy(companion, (Function1<? super Measured, Integer>) objRememberedValue), jColor2, sp2, (FontStyle) null, w700, fontFamilyA, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 130960);
                    Composer composer3 = composer2;
                    if (realtimeGoalUi != null) {
                        composer3.startReplaceableGroup(1047650039);
                        composer3.endReplaceableGroup();
                        i15 = 1849434622;
                    } else {
                        composer3.startReplaceableGroup(1047650040);
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(4)), composer3, i13);
                        Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(i >= 60 ? 36 : 32));
                        i15 = 1849434622;
                        composer3.startReplaceableGroup(1849434622);
                        Object objRememberedValue2 = composer3.rememberedValue();
                        if (objRememberedValue2 == companion2.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.nqf
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(RealtimeSportScreenKt.R0((Measured) obj));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        composer3.endReplaceableGroup();
                        j0(realtimeGoalUi, rowScopeInstance.alignBy(modifierM603size3ABfNKs, (Function1<? super Measured, Integer>) objRememberedValue2), composer3, 0);
                        Unit unit = Unit.INSTANCE;
                        composer3.endReplaceableGroup();
                    }
                    iconResourceId = realtimeMetricUi.getIconResourceId();
                    if (iconResourceId != null || str == null) {
                        iconResourceId = null;
                    }
                    if (iconResourceId != null) {
                        composer3.startReplaceableGroup(1048078211);
                        composer3.endReplaceableGroup();
                        i16 = 60;
                    } else {
                        composer3.startReplaceableGroup(1048078212);
                        int iIntValue = iconResourceId.intValue();
                        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(4)), composer3, i13);
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(iIntValue, composer3, 0);
                        Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(companion, f3);
                        composer3.startReplaceableGroup(i15);
                        Object objRememberedValue3 = composer3.rememberedValue();
                        if (objRememberedValue3 == companion2.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.oqf
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(RealtimeSportScreenKt.S0((Measured) obj));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue3);
                        }
                        composer3.endReplaceableGroup();
                        Modifier modifierAlignBy = rowScopeInstance.alignBy(modifierM603size3ABfNKs2, (Function1<? super Measured, Integer>) objRememberedValue3);
                        i16 = 60;
                        ImageKt.Image(painterPainterResource, (String) null, modifierAlignBy, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
                        composer3 = composer3;
                        Unit unit2 = Unit.INSTANCE;
                        composer3.endReplaceableGroup();
                    }
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(i < i16 ? 2 : 1)), composer3, 0);
                    if (realtimeGoalUi != null || (label = realtimeGoalUi.getLabel()) == null) {
                        String label = realtimeMetricUi.getLabel();
                    }
                    Composer composer4 = composer3;
                    TextKt.m1514Text4IGK_g(label, (Modifier) null, j, TextUnitKt.getSp(i21), (FontStyle) null, (FontWeight) null, mof.b(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 130994);
                    composerStartRestartGroup = composer4;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i17 = i12;
                    i18 = i11;
                    i19 = i21;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i6 & 32) != 0) {
                        i7 &= -458753;
                    }
                    if ((i6 & 64) != 0) {
                        i7 &= -3670017;
                    }
                }
                i12 = i9;
                i11 = i10;
                int i212 = i8;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                long jColor22 = z ? ColorKt.Color(3875536895L) : ColorKt.Color(i12);
                if (realtimeGoalUi == null) {
                    Integer labelColorArgb2 = realtimeMetricUi2.getLabelColorArgb();
                    if (labelColorArgb2 == null) {
                    }
                    long j2 = jColor;
                    captionAbove = realtimeMetricUi2.getCaptionAbove();
                    float fM4370constructorimpl2 = Dp.m4370constructorimpl(captionAbove == null ? 40 : 0);
                    Alignment.Companion companion32 = Alignment.INSTANCE;
                    Alignment.Horizontal centerHorizontally2 = companion32.getCenterHorizontally();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion42 = Modifier.INSTANCE;
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion52 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion52.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion42);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion52.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion52.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion52.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        if (captionAbove == null) {
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Alignment.Vertical centerVertically2 = companion32.getCenterVertically();
                        Arrangement.HorizontalOrVertical center2 = arrangement2.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically2, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(i14);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor22 = companion52.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion52.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion52.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion52.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting()) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            if (str != null) {
                                f2 = f;
                                composerStartRestartGroup.startReplaceableGroup(1003709989);
                                composerStartRestartGroup.endReplaceableGroup();
                                String formattedValue2 = realtimeMetricUi.getFormattedValue();
                                long sp22 = TextUnitKt.getSp(i);
                                FontFamily fontFamilyA2 = mof.a();
                                FontWeight w7002 = FontWeight.INSTANCE.getW700();
                                composerStartRestartGroup.startReplaceableGroup(1849434622);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                companion2 = Composer.INSTANCE;
                                if (objRememberedValue == companion2.getEmpty()) {
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                Composer composer22 = composerStartRestartGroup;
                                float f32 = f2;
                                TextKt.m1514Text4IGK_g(formattedValue2, rowScopeInstance2.alignBy(companion, (Function1<? super Measured, Integer>) objRememberedValue), jColor22, sp22, (FontStyle) null, w7002, fontFamilyA2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer22, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 130960);
                                Composer composer32 = composer22;
                                if (realtimeGoalUi != null) {
                                }
                                iconResourceId = realtimeMetricUi.getIconResourceId();
                                if (iconResourceId != null) {
                                    iconResourceId = null;
                                    if (iconResourceId != null) {
                                    }
                                    composer32.endReplaceableGroup();
                                    composer32.endNode();
                                    composer32.endReplaceableGroup();
                                    composer32.endReplaceableGroup();
                                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(i < i16 ? 2 : 1)), composer32, 0);
                                    if (realtimeGoalUi != null) {
                                        String label2 = realtimeMetricUi.getLabel();
                                        Composer composer42 = composer32;
                                        TextKt.m1514Text4IGK_g(label2, (Modifier) null, j2, TextUnitKt.getSp(i212), (FontStyle) null, (FontWeight) null, mof.b(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer42, 0, 0, 130994);
                                        composerStartRestartGroup = composer42;
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endNode();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        i17 = i12;
                                        i18 = i11;
                                        i19 = i212;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i17 = i9;
                i18 = i10;
                i19 = i8;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeSportScreenKt.U0(realtimeMetricUi, realtimeGoalUi, z, i, i19, i17, i18, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i7 |= 24576;
        i8 = i2;
        if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((i5 & 1572864) != 0) {
        }
        if ((i7 & 599187) == 599186) {
            composerStartRestartGroup.startDefaults();
            if ((i5 & 1) != 0) {
                if (i20 != 0) {
                }
                if ((i6 & 32) != 0) {
                }
                if ((i6 & 64) == 0) {
                    i12 = i9;
                    i11 = i10;
                }
                int i2122 = i8;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                long jColor222 = z ? ColorKt.Color(3875536895L) : ColorKt.Color(i12);
                if (realtimeGoalUi == null) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final int R0(Measured it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMeasuredHeight() / 2;
    }

    public static final int S0(Measured it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMeasuredHeight() / 2;
    }

    public static final Modifier S1(Modifier modifier, boolean z, int i, int i2, float f, Animatable<Float, AnimationVector1D> animatable, MutableState<Job> mutableState, CoroutineScope coroutineScope, Function0<Unit> function0, Function0<Unit> function02) {
        return !z ? modifier : SuspendingPointerInputFilterKt.pointerInput(modifier, new Object[]{Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f)}, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1(mutableState, i, i2, f, coroutineScope, animatable, function02, function0, null));
    }

    public static final int T0(Measured it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMeasuredHeight() / 2;
    }

    public static final RealtimeScreenLayoutInfo T1(boolean z, RealtimeLayoutProfile realtimeLayoutProfile, boolean z2, boolean z3, float f, float f2) {
        RealtimeTrackPhoneLayoutSpec realtimeTrackPhoneLayoutSpecV = (z && realtimeLayoutProfile == RealtimeLayoutProfile.PHONE) ? vof.v(f2) : null;
        return new RealtimeScreenLayoutInfo(z, realtimeLayoutProfile, z2, z3, realtimeTrackPhoneLayoutSpecV, realtimeTrackPhoneLayoutSpecV != null ? Dp.m4368boximpl(Dp.m4370constructorimpl(realtimeTrackPhoneLayoutSpecV.getMapHeightDp())) : null, (z2 && z) ? Dp.m4370constructorimpl(vof.t(f)) : Dp.m4370constructorimpl(0), vof.r(), f2, null);
    }

    public static final Unit U0(RealtimeMetricUi realtimeMetricUi, RealtimeGoalUi realtimeGoalUi, boolean z, int i, int i2, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        Q0(realtimeMetricUi, realtimeGoalUi, z, i, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    public static final float U1(RealtimeScreenLayoutInfo realtimeScreenLayoutInfo) {
        return realtimeScreenLayoutInfo.getUsesTabletChrome() ? Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarHorizontalInsetDp()) : Dp.m4370constructorimpl(0);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void V0(final BoxScope boxScope, final RealtimeSportUiState arfVar, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final List<? extends List<RealtimeMetricUi>> list, final int i, final String str, boolean z, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        int i4;
        boolean z2;
        int i5;
        float fM4370constructorimpl;
        Composer composerStartRestartGroup = composer.startRestartGroup(1029000602);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(arfVar) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        } else {
            i4 = i;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        int i6 = i3;
        if ((4793491 & i6) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z2 = z;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1029000602, i6, -1, "com.heytap.sports.realtimeui.RealtimeScreenChrome (RealtimeSportScreen.kt:843)");
            }
            RealtimeLayoutProfile layoutProfile = realtimeScreenLayoutInfo.getLayoutProfile();
            RealtimeLayoutProfile realtimeLayoutProfile = RealtimeLayoutProfile.PHONE;
            if (layoutProfile == realtimeLayoutProfile && arfVar.getLayout() == RealtimeLayout.NO_MAP) {
                composerStartRestartGroup.startReplaceableGroup(1775846599);
                J0(list.size(), i4, z, PaddingKt.m558paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(164.0f), 7, null), composerStartRestartGroup, ((i6 >> 9) & 112) | ((i6 >> 12) & 896));
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                if (realtimeScreenLayoutInfo.getLayoutProfile() != realtimeLayoutProfile) {
                    composerStartRestartGroup.startReplaceableGroup(1776350690);
                    J0(list.size(), i, z, umf.d(realtimeScreenLayoutInfo.getLayoutProfile(), arfVar.getLayout()) ? PaddingKt.m558paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getMapPageIndicatorBottomDp()), 7, null) : (realtimeScreenLayoutInfo.getIsLandscapeTablet() && realtimeScreenLayoutInfo.getHasMap()) ? PaddingKt.m558paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getMapPageIndicatorStartDp()), 0.0f, 0.0f, Dp.m4370constructorimpl(vof.K()), 6, null) : PaddingKt.m558paddingqDBjuR0$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(vof.K()), 7, null), composerStartRestartGroup, ((i6 >> 9) & 112) | ((i6 >> 12) & 896));
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1744928904);
                }
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (!realtimeScreenLayoutInfo.getHasMap() || umf.d(realtimeScreenLayoutInfo.getLayoutProfile(), arfVar.getLayout())) {
                z2 = z;
                i5 = 1744928904;
                composerStartRestartGroup.startReplaceableGroup(1744928904);
            } else {
                composerStartRestartGroup.startReplaceableGroup(1777579375);
                i5 = 1744928904;
                H1(arfVar.getSportTitle(), z, function0, realtimeScreenLayoutInfo.getIsLandscapeTablet() ? SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getDetailPaneWidthDp())) : SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), V1(realtimeScreenLayoutInfo), U1(realtimeScreenLayoutInfo), composerStartRestartGroup, (i6 >> 15) & 1008);
                z2 = z;
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (arfVar.getGps() == null || !vof.C(arfVar.getLayout(), arfVar.getLayoutProfile()) || umf.d(realtimeScreenLayoutInfo.getLayoutProfile(), arfVar.getLayout())) {
                composerStartRestartGroup.startReplaceableGroup(i5);
            } else {
                composerStartRestartGroup.startReplaceableGroup(1778261406);
                RealtimeGpsUi realtimeGpsUiE = arfVar.getGps();
                Modifier modifierAlign = boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                if (realtimeScreenLayoutInfo.getIsLandscapeTablet()) {
                    fM4370constructorimpl = Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getGpsTopDp());
                } else {
                    RealtimeTrackPhoneLayoutSpec phoneMapSpec = realtimeScreenLayoutInfo.getPhoneMapSpec();
                    if (phoneMapSpec == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    fM4370constructorimpl = Dp.m4370constructorimpl(phoneMapSpec.getGpsTopDp());
                }
                l0(realtimeGpsUiE, z2, PaddingKt.m558paddingqDBjuR0$default(modifierAlign, 0.0f, fM4370constructorimpl, realtimeScreenLayoutInfo.getIsLandscapeTablet() ? Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getGpsEndDp()) : Dp.m4370constructorimpl(16), 0.0f, 9, null), composerStartRestartGroup, (i6 >> 15) & 112);
            }
            composerStartRestartGroup.endReplaceableGroup();
            float f = 16;
            g0(str, arfVar.getDisconnectionText() != null, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(104), Dp.m4370constructorimpl(f), 0.0f, 8, null), composerStartRestartGroup, (i6 >> 15) & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z3 = z2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.opf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.W0(boxScope, arfVar, realtimeScreenLayoutInfo, list, i, str, z3, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float V1(RealtimeScreenLayoutInfo realtimeScreenLayoutInfo) {
        return realtimeScreenLayoutInfo.getIsLandscapeTablet() ? Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarTopDp()) : Dp.m4370constructorimpl(46);
    }

    public static final Unit W0(BoxScope boxScope, RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, String str, boolean z, Function0 function0, int i2, Composer composer, int i3) {
        V0(boxScope, arfVar, realtimeScreenLayoutInfo, list, i, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final String W1(RealtimeCountdownUi realtimeCountdownUi, Function1<? super Long, Unit> function1, Composer composer, int i) {
        composer.startReplaceableGroup(-2042286253);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2042286253, i, -1, "com.heytap.sports.realtimeui.rememberRealtimeCountdownValue (RealtimeSportScreen.kt:175)");
        }
        Object objValueOf = realtimeCountdownUi != null ? Long.valueOf(realtimeCountdownUi.getToken()) : null;
        composer.startReplaceableGroup(5004770);
        boolean zChanged = composer.changed(objValueOf);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            String value = realtimeCountdownUi != null ? realtimeCountdownUi.getValue() : null;
            if (value == null) {
                value = "";
            }
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(value, null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new gof();
            composer.updateRememberedValue(objRememberedValue2);
        }
        gof gofVar = (gof) objRememberedValue2;
        composer.endReplaceableGroup();
        Long lValueOf = realtimeCountdownUi != null ? Long.valueOf(realtimeCountdownUi.getToken()) : null;
        Boolean boolValueOf = realtimeCountdownUi != null ? Boolean.valueOf(realtimeCountdownUi.getAnimate()) : null;
        composer.startReplaceableGroup(-1224400529);
        boolean z = true;
        boolean zChanged2 = ((((i & 14) ^ 6) > 4 && composer.changed(realtimeCountdownUi)) || (i & 6) == 4) | composer.changed(mutableState) | composer.changedInstance(gofVar);
        if ((((i & 112) ^ 48) <= 32 || !composer.changed(function1)) && (i & 48) != 32) {
            z = false;
        }
        boolean z2 = zChanged2 | z;
        Object objRememberedValue3 = composer.rememberedValue();
        if (z2 || objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1(realtimeCountdownUi, gofVar, function1, mutableState, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceableGroup();
        EffectsKt.LaunchedEffect(lValueOf, boolValueOf, (Function2) objRememberedValue3, composer, 0);
        String strX1 = X1(mutableState);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return strX1;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void X0(final BoxScope boxScope, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final RealtimeControlState realtimeControlState, final RealtimePanelState realtimePanelState, final boolean z, final boolean z2, final MutableInteractionSource mutableInteractionSource, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function0<Unit> function0, final Function1<? super RealtimePanelState, Unit> function1, final Function1<? super RealtimeAction, Unit> function12, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer.Companion companion;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-360154115);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(realtimeControlState) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(realtimePanelState.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function12) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-360154115, i3, i4, "com.heytap.sports.realtimeui.RealtimeScreenOverlays (RealtimeSportScreen.kt:936)");
            }
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            int i5 = i3;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(realtimePanelState == RealtimePanelState.EXPANDED ? 1.0f : 0.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            float scrimAlpha = vof.e(Y0(mutableState)).getScrimAlpha();
            if (function3 == null) {
                composerStartRestartGroup.startReplaceableGroup(-522229337);
                composerStartRestartGroup.endReplaceableGroup();
                companion = companion2;
            } else {
                composerStartRestartGroup.startReplaceableGroup(1784269210);
                companion = companion2;
                function3.invoke(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(vof.k()), 0.0f, 0.0f, 13, null), composerStartRestartGroup, Integer.valueOf((i5 >> 18) & 112));
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (scrimAlpha > 0.0f) {
                composerStartRestartGroup.startReplaceableGroup(-522034532);
                Modifier modifierM234clickableO2vRcR0$default = Modifier.INSTANCE;
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifierM234clickableO2vRcR0$default, 0.0f, 1, null), Color.m2058copywmQWz5c$default(Color.INSTANCE.m2085getBlack0d7_KjU(), scrimAlpha, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                if (vof.b(realtimePanelState)) {
                    modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM234clickableO2vRcR0$default, mutableInteractionSource, null, false, null, null, function0, 28, null);
                }
                BoxKt.Box(modifierM202backgroundbw27NRU$default.then(modifierM234clickableO2vRcR0$default), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-557101019);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Float holdProgressOverride = realtimeControlState.getHoldProgressOverride();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierThen = boxScope.align(companion3, Alignment.INSTANCE.getBottomCenter()).then(realtimeScreenLayoutInfo.getUsesTabletChrome() ? SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getControlPanelWidthDp())) : SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null));
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            int i6 = i5 & 458752;
            boolean z3 = ((i5 & 1879048192) == 536870912) | (i6 == 131072);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.kpf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.a1(z2, function1, (RealtimePanelState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function13 = (Function1) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1633490746);
            boolean z4 = (i6 == 131072) | ((i4 & 14) == 4);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.lpf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.b1(z2, function12, (RealtimeAction) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function14 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(5004770);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.mpf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.c1(mutableState, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            RealtimeControlPanelKt.T(realtimeControlState, z, function13, function14, modifierThen, holdProgressOverride, (Function1) objRememberedValue4, composer2, ((i5 >> 6) & 14) | 1572864 | ((i5 >> 9) & 112), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.npf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.d1(boxScope, realtimeScreenLayoutInfo, realtimeControlState, realtimePanelState, z, z2, mutableInteractionSource, function3, function0, function1, function12, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String X1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final float Y0(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void Y1(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final void Z0(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final Unit a1(boolean z, Function1 function1, RealtimePanelState nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        if (!z) {
            function1.invoke(nextState);
        }
        return Unit.INSTANCE;
    }

    public static final Unit b1(boolean z, Function1 function1, RealtimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!z) {
            function1.invoke(action);
        }
        return Unit.INSTANCE;
    }

    public static final Unit c1(MutableState mutableState, float f) {
        Z0(mutableState, f);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void d0(final RealtimeSportUiState arfVar, final String str, final boolean z, Composer composer, final int i) {
        int i2;
        int i3;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1338934479);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1338934479, i2, -1, "com.heytap.sports.realtimeui.RealtimeCountdownLayer (RealtimeSportScreen.kt:1030)");
            }
            final RealtimeCountdownUi realtimeCountdownUiB = arfVar.getCountdown();
            if (realtimeCountdownUiB == null || (str.length() <= 0 && realtimeCountdownUiB.getAnimate())) {
                i3 = 2;
                z2 = false;
            } else {
                i3 = 2;
                z2 = true;
            }
            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, EnterTransition.INSTANCE.getNone(), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(260, 0, null, 6, null), 0.0f, i3, null), (String) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -812623015, true, new Function3() { // from class: com.oplus.aiunit.vision.fpf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RealtimeSportScreenKt.e0(realtimeCountdownUiB, str, arfVar, z, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), composerStartRestartGroup, 199680, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.f0(arfVar, str, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d1(BoxScope boxScope, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, RealtimeControlState realtimeControlState, RealtimePanelState realtimePanelState, boolean z, boolean z2, MutableInteractionSource mutableInteractionSource, Function3 function3, Function0 function0, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        X0(boxScope, realtimeScreenLayoutInfo, realtimeControlState, realtimePanelState, z, z2, mutableInteractionSource, function3, function0, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e0(RealtimeCountdownUi realtimeCountdownUi, String str, RealtimeSportUiState arfVar, boolean z, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-812623015, i, -1, "com.heytap.sports.realtimeui.RealtimeCountdownLayer.<anonymous> (RealtimeSportScreen.kt:1037)");
        }
        if (realtimeCountdownUi != null) {
            composer.startReplaceableGroup(1878451399);
            if (!realtimeCountdownUi.getAnimate()) {
                str = realtimeCountdownUi.getValue();
            }
            composer2 = composer;
            RealtimeCountdownOverlayKt.i(realtimeCountdownUi, str, arfVar.getSportTitle(), arfVar.getSportIconResourceId(), z, composer2, 0);
        } else {
            composer2 = composer;
            composer2.startReplaceableGroup(1840455753);
        }
        composer2.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void e1(final RealtimeSportUiState arfVar, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final List<? extends List<RealtimeMetricUi>> list, final int i, final String str, final String str2, final boolean z, final boolean z2, final boolean z3, final long j, final boolean z4, final RealtimeControlState realtimeControlState, final RealtimePanelState realtimePanelState, final MutableInteractionSource mutableInteractionSource, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function32, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function1<? super RealtimePanelState, Unit> function1, final Function1<? super RealtimeAction, Unit> function12, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        List<? extends List<RealtimeMetricUi>> list2;
        final int i6;
        String str3;
        int i7;
        int i8;
        Composer composerStartRestartGroup = composer.startRestartGroup(950406164);
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            list2 = list;
            i5 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i6 = i;
            i5 |= composerStartRestartGroup.changed(i6) ? 2048 : 1024;
        } else {
            i6 = i;
        }
        if ((i2 & 24576) == 0) {
            str3 = str;
            i5 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
        } else {
            str3 = str;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= composerStartRestartGroup.changed(str2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
        }
        int i9 = i5;
        if ((i2 & 805306368) == 0) {
            i9 |= composerStartRestartGroup.changed(j) ? 536870912 : 268435456;
        }
        int i10 = i9;
        if ((i3 & 6) == 0) {
            i7 = i3 | (composerStartRestartGroup.changed(z4) ? 4 : 2);
        } else {
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(realtimeControlState) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimePanelState.ordinal()) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function32) ? 16384 : 8192;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function03) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function04) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function1) ? 536870912 : 268435456;
        }
        int i11 = i7;
        if ((i4 & 6) == 0) {
            i8 = i4 | (composerStartRestartGroup.changedInstance(function12) ? 4 : 2);
        } else {
            i8 = i4;
        }
        if ((i10 & 306783379) == 306783378 && (306783379 & i11) == 306783378 && (i8 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(950406164, i10, i11, "com.heytap.sports.realtimeui.RealtimeSportCanvas (RealtimeSportScreen.kt:221)");
            }
            final String str4 = str3;
            final List<? extends List<RealtimeMetricUi>> list3 = list2;
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), j, null, 2, null), null, false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2109619202, true, new Function3() { // from class: com.oplus.aiunit.vision.bpf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RealtimeSportScreenKt.f1(arfVar, z2, z3, function3, list3, i6, str4, z, j, z4, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, str2, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.h1(arfVar, function3, list, i, str, str2, z, z2, z3, j, z4, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f0(RealtimeSportUiState arfVar, String str, boolean z, int i, Composer composer, int i2) {
        d0(arfVar, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f1(RealtimeSportUiState arfVar, boolean z, boolean z2, Function3 function3, List list, int i, String str, boolean z3, long j, boolean z4, RealtimeControlState realtimeControlState, RealtimePanelState realtimePanelState, MutableInteractionSource mutableInteractionSource, Function3 function32, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, Function1 function12, String str2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109619202, i3, -1, "com.heytap.sports.realtimeui.RealtimeSportCanvas.<anonymous> (RealtimeSportScreen.kt:225)");
            }
            RealtimeScreenLayoutInfo realtimeScreenLayoutInfoT1 = T1(arfVar.getLayout() == RealtimeLayout.MAP, arfVar.getLayoutProfile(), z, z2, BoxWithConstraints.mo492getMaxWidthD9Ej5fM(), BoxWithConstraints.mo491getMaxHeightD9Ej5fM());
            Modifier modifierPointerInput = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifierPointerInput, 0.0f, 1, null);
            if (z4) {
                composer.startReplaceableGroup(592136059);
                composer.startReplaceableGroup(1849434622);
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.dpf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RealtimeSportScreenKt.g1((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceableGroup();
                Modifier modifierClearAndSetSemantics = SemanticsModifierKt.clearAndSetSemantics(modifierPointerInput, (Function1) objRememberedValue);
                Boolean boolValueOf = Boolean.valueOf(z4);
                composer.startReplaceableGroup(1849434622);
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new RealtimeSportScreenKt$RealtimeSportCanvas$1$2$1(null);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceableGroup();
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierClearAndSetSemantics, boolValueOf, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2);
                composer.endReplaceableGroup();
            } else {
                composer.startReplaceableGroup(592705932);
                composer.endReplaceableGroup();
            }
            u0(arfVar, function3, realtimeScreenLayoutInfoT1, list, i, str, z3, j, z4, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, modifierFillMaxSize$default.then(modifierPointerInput), composer, 0, 0);
            d0(arfVar, str2, z3, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g0(final String str, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1261364846);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1261364846, i3, -1, "com.heytap.sports.realtimeui.RealtimeDisconnectionTopMessage (RealtimeSportScreen.kt:994)");
                }
                AnimatedVisibilityKt.AnimatedVisibility((z || str == null) ? false : true, modifier2, EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1827682118, true, new Function3() { // from class: com.oplus.aiunit.vision.jqf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RealtimeSportScreenKt.h0(str, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 112) | 200064, 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            final Modifier modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.kqf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RealtimeSportScreenKt.i0(str, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (z) {
                AnimatedVisibilityKt.AnimatedVisibility((z || str == null) ? false : true, modifier2, EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1827682118, true, new Function3() { // from class: com.oplus.aiunit.vision.jqf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RealtimeSportScreenKt.h0(str, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 112) | 200064, 16);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        final Modifier modifier32 = modifier2;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit g1(SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit h0(String str, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1827682118, i, -1, "com.heytap.sports.realtimeui.RealtimeDisconnectionTopMessage.<anonymous> (RealtimeSportScreen.kt:1001)");
        }
        if (str == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        float f = 24;
        float f2 = 8;
        Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Color.INSTANCE.m2096getWhite0d7_KjU(), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(f2));
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        composer.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
        composer.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion2.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sport_realtime_disconnect_info, composer, 0), (String) null, SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, 120);
        SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer, 6);
        TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorKt.Color(2315255808L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 6, 130034);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit h1(RealtimeSportUiState arfVar, Function3 function3, List list, int i, String str, String str2, boolean z, boolean z2, boolean z3, long j, boolean z4, RealtimeControlState realtimeControlState, RealtimePanelState realtimePanelState, MutableInteractionSource mutableInteractionSource, Function3 function32, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, Function1 function12, int i2, int i3, int i4, Composer composer, int i5) {
        e1(arfVar, function3, list, i, str, str2, z, z2, z3, j, z4, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4));
        return Unit.INSTANCE;
    }

    public static final Unit i0(String str, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        g0(str, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i1(@NotNull final RealtimeSportUiState uiState, @Nullable Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, @Nullable Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function32, @Nullable Function1<? super Long, Unit> function1, @NotNull final Function1<? super RealtimeAction, Unit> onAction, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function33;
        int i4;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function34;
        int i5;
        Function1<? super Long, Unit> function12;
        Function1<? super Long, Unit> function13;
        boolean zChanged;
        Object objRememberedValue;
        final MutableState mutableState;
        final RealtimePanelState realtimePanelStateP;
        boolean zChanged2;
        Object objRememberedValue2;
        final boolean zB;
        boolean zChanged3;
        Object objRememberedValue3;
        boolean zChanged4;
        Object objRememberedValue4;
        Object objRememberedValue5;
        Composer.Companion companion;
        final List listC;
        Object objRememberedValue6;
        int i6;
        final MutableState mutableState2;
        boolean zChangedInstance;
        Object objRememberedValue7;
        final int iCoerceIn;
        Object objRememberedValue8;
        RealtimeControlState realtimeControlState;
        MutableState mutableState3;
        boolean zChangedInstance2;
        Object objRememberedValue9;
        boolean zChanged5;
        Object objRememberedValue10;
        boolean zChanged6;
        Object objRememberedValue11;
        boolean zChanged7;
        Object objRememberedValue12;
        boolean zChanged8;
        Object objRememberedValue13;
        Composer composer2;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function35;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function36;
        final Function1<? super Long, Unit> function14;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Composer composerStartRestartGroup = composer.startRestartGroup(-316792342);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                function33 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function33) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    function34 = function32;
                    i3 |= composerStartRestartGroup.changedInstance(function34) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                        function12 = function1;
                        i3 |= composerStartRestartGroup.changedInstance(function12) ? 2048 : 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= composerStartRestartGroup.changedInstance(onAction) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i7 != 0) {
                            function33 = null;
                        }
                        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function37 = i4 == 0 ? null : function34;
                        if (i5 == 0) {
                            composerStartRestartGroup.startReplaceableGroup(1849434622);
                            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue14 = new Function1() { // from class: com.oplus.aiunit.vision.vqf
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RealtimeSportScreenKt.j1(((Long) obj).longValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                            }
                            function13 = (Function1) objRememberedValue14;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            function13 = function12;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-316792342, i3, -1, "com.heytap.sports.realtimeui.RealtimeSportScreen (RealtimeSportScreen.kt:97)");
                        }
                        boolean zW = vof.w(uiState.getTheme(), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0));
                        boolean zA = umf.a(uiState.getLayoutProfile());
                        boolean zC = umf.c(uiState.getLayoutProfile(), uiState.getLayout());
                        long jM2085getBlack0d7_KjU = !zW ? Color.INSTANCE.m2085getBlack0d7_KjU() : zC ? ColorKt.Color(4293980658L) : ColorKt.Color(4294375416L);
                        RealtimePanelState panelState = uiState.getControlState().getPanelState();
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(panelState.ordinal());
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(uiState.getControlState().getPanelState(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        realtimePanelStateP = vof.p(t1(mutableState), uiState.getControlState().getPhase());
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(realtimePanelStateP.ordinal());
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new RealtimeSportScreenKt$RealtimeSportScreen$2$1(realtimePanelStateP, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(realtimePanelStateP, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
                        zB = vof.B(uiState.getCountdown());
                        RealtimeControlState realtimeControlStateB = RealtimeControlState.b(uiState.getControlState(), null, null, realtimePanelStateP, null, null, null, null, 123, null);
                        composerStartRestartGroup.startReplaceableGroup(-1746271574);
                        zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(realtimePanelStateP.ordinal()) | composerStartRestartGroup.changed(zB);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.wqf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeSportScreenKt.v1(realtimePanelStateP, zB, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1746271574);
                        zChanged4 = composerStartRestartGroup.changed(realtimePanelStateP.ordinal()) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(zB);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.xqf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeSportScreenKt.w1(realtimePanelStateP, zB, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 1);
                        composerStartRestartGroup.startReplaceableGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue5 == companion.getEmpty()) {
                            objRememberedValue5 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue5;
                        composerStartRestartGroup.endReplaceableGroup();
                        listC = vof.c(uiState.i(), uiState.getLayoutProfile(), uiState.getLayout());
                        composerStartRestartGroup.startReplaceableGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 != companion.getEmpty()) {
                            i6 = i3;
                            objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        } else {
                            i6 = i3;
                        }
                        mutableState2 = (MutableState) objRememberedValue6;
                        composerStartRestartGroup.endReplaceableGroup();
                        Integer numValueOf = Integer.valueOf(listC.size());
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        zChangedInstance = composerStartRestartGroup.changedInstance(listC);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || objRememberedValue7 == companion.getEmpty()) {
                            objRememberedValue7 = new RealtimeSportScreenKt$RealtimeSportScreen$4$1(listC, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composerStartRestartGroup, 0);
                        iCoerceIn = RangesKt.coerceIn(k1(mutableState2), 0, CollectionsKt.getLastIndex(listC));
                        composerStartRestartGroup.startReplaceableGroup(1849434622);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 != companion.getEmpty()) {
                            realtimeControlState = realtimeControlStateB;
                            objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(uiState.getDisconnectionText(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        } else {
                            realtimeControlState = realtimeControlStateB;
                        }
                        mutableState3 = (MutableState) objRememberedValue8;
                        composerStartRestartGroup.endReplaceableGroup();
                        String strC = uiState.getDisconnectionText();
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(uiState);
                        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function38 = function33;
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue9 == companion.getEmpty()) {
                            objRememberedValue9 = new RealtimeSportScreenKt$RealtimeSportScreen$5$1(uiState, mutableState3, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        EffectsKt.LaunchedEffect(strC, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9, composerStartRestartGroup, 0);
                        String strW1 = W1(uiState.getCountdown(), function13, composerStartRestartGroup, (i6 >> 6) & 112);
                        String strM1 = m1(mutableState3);
                        composerStartRestartGroup.startReplaceableGroup(-1746271574);
                        zChanged5 = composerStartRestartGroup.changed(iCoerceIn) | composerStartRestartGroup.changedInstance(listC);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged5 || objRememberedValue10 == companion.getEmpty()) {
                            objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.yqf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeSportScreenKt.o1(iCoerceIn, listC, mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        Function0 function02 = (Function0) objRememberedValue10;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        zChanged6 = composerStartRestartGroup.changed(iCoerceIn);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged6 || objRememberedValue11 == companion.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.oplus.aiunit.vision.zqf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeSportScreenKt.p1(iCoerceIn, mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        Function0 function03 = (Function0) objRememberedValue11;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        zChanged7 = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged7 || objRememberedValue12 == companion.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.oplus.aiunit.vision.yof
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RealtimeSportScreenKt.q1(mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        }
                        Function0 function04 = (Function0) objRememberedValue12;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(5004770);
                        zChanged8 = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged8 || objRememberedValue13 == companion.getEmpty()) {
                            objRememberedValue13 = new Function1() { // from class: com.oplus.aiunit.vision.zof
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RealtimeSportScreenKt.r1(mutableState, (RealtimePanelState) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Function1<? super Long, Unit> function15 = function13;
                        composer2 = composerStartRestartGroup;
                        e1(uiState, function38, listC, iCoerceIn, strM1, strW1, zW, zA, zC, jM2085getBlack0d7_KjU, zB, realtimeControlState, realtimePanelStateP, mutableInteractionSource, function37, function0, function02, function03, function04, (Function1) objRememberedValue13, onAction, composer2, i6 & 126, (57344 & (i6 << 6)) | ConfigPackage.FRAME_SIZE_4, (i6 >> 12) & 14);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function35 = function38;
                        function36 = function37;
                        function14 = function15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        function35 = function33;
                        function36 = function34;
                        function14 = function12;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.apf
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RealtimeSportScreenKt.s1(uiState, function35, function36, function14, onAction, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= ConfigPackage.FRAME_SIZE_4;
                function12 = function1;
                if ((i & 24576) == 0) {
                }
                if ((i3 & 9363) == 9362) {
                    if (i7 != 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    boolean zW2 = vof.w(uiState.getTheme(), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0));
                    boolean zA2 = umf.a(uiState.getLayoutProfile());
                    boolean zC2 = umf.c(uiState.getLayoutProfile(), uiState.getLayout());
                    if (!zW2) {
                    }
                    RealtimePanelState panelState2 = uiState.getControlState().getPanelState();
                    composerStartRestartGroup.startReplaceableGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(panelState2.ordinal());
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(uiState.getControlState().getPanelState(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        mutableState = (MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        realtimePanelStateP = vof.p(t1(mutableState), uiState.getControlState().getPhase());
                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(realtimePanelStateP.ordinal());
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new RealtimeSportScreenKt$RealtimeSportScreen$2$1(realtimePanelStateP, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            composerStartRestartGroup.endReplaceableGroup();
                            EffectsKt.LaunchedEffect(realtimePanelStateP, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 0);
                            zB = vof.B(uiState.getCountdown());
                            RealtimeControlState realtimeControlStateB2 = RealtimeControlState.b(uiState.getControlState(), null, null, realtimePanelStateP, null, null, null, null, 123, null);
                            composerStartRestartGroup.startReplaceableGroup(-1746271574);
                            zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(realtimePanelStateP.ordinal()) | composerStartRestartGroup.changed(zB);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.wqf
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RealtimeSportScreenKt.v1(realtimePanelStateP, zB, mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                Function0 function05 = (Function0) objRememberedValue3;
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.startReplaceableGroup(-1746271574);
                                zChanged4 = composerStartRestartGroup.changed(realtimePanelStateP.ordinal()) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(zB);
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged4) {
                                    objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.xqf
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return RealtimeSportScreenKt.w1(realtimePanelStateP, zB, mutableState);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                    composerStartRestartGroup.endReplaceableGroup();
                                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 1);
                                    composerStartRestartGroup.startReplaceableGroup(1849434622);
                                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                    companion = Composer.INSTANCE;
                                    if (objRememberedValue5 == companion.getEmpty()) {
                                    }
                                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue5;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    listC = vof.c(uiState.i(), uiState.getLayoutProfile(), uiState.getLayout());
                                    composerStartRestartGroup.startReplaceableGroup(1849434622);
                                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue6 != companion.getEmpty()) {
                                    }
                                    mutableState2 = (MutableState) objRememberedValue6;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    Integer numValueOf2 = Integer.valueOf(listC.size());
                                    composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                    zChangedInstance = composerStartRestartGroup.changedInstance(listC);
                                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                    if (!zChangedInstance) {
                                        objRememberedValue7 = new RealtimeSportScreenKt$RealtimeSportScreen$4$1(listC, mutableState2, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composerStartRestartGroup, 0);
                                        iCoerceIn = RangesKt.coerceIn(k1(mutableState2), 0, CollectionsKt.getLastIndex(listC));
                                        composerStartRestartGroup.startReplaceableGroup(1849434622);
                                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue8 != companion.getEmpty()) {
                                        }
                                        mutableState3 = (MutableState) objRememberedValue8;
                                        composerStartRestartGroup.endReplaceableGroup();
                                        String strC2 = uiState.getDisconnectionText();
                                        composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                        zChangedInstance2 = composerStartRestartGroup.changedInstance(uiState);
                                        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function382 = function33;
                                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                                        if (!zChangedInstance2) {
                                            objRememberedValue9 = new RealtimeSportScreenKt$RealtimeSportScreen$5$1(uiState, mutableState3, null);
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                                            composerStartRestartGroup.endReplaceableGroup();
                                            EffectsKt.LaunchedEffect(strC2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9, composerStartRestartGroup, 0);
                                            String strW12 = W1(uiState.getCountdown(), function13, composerStartRestartGroup, (i6 >> 6) & 112);
                                            String strM12 = m1(mutableState3);
                                            composerStartRestartGroup.startReplaceableGroup(-1746271574);
                                            zChanged5 = composerStartRestartGroup.changed(iCoerceIn) | composerStartRestartGroup.changedInstance(listC);
                                            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                                            if (!zChanged5) {
                                                objRememberedValue10 = new Function0() { // from class: com.oplus.aiunit.vision.yqf
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return RealtimeSportScreenKt.o1(iCoerceIn, listC, mutableState2);
                                                    }
                                                };
                                                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                                                Function0 function022 = (Function0) objRememberedValue10;
                                                composerStartRestartGroup.endReplaceableGroup();
                                                composerStartRestartGroup.startReplaceableGroup(-1633490746);
                                                zChanged6 = composerStartRestartGroup.changed(iCoerceIn);
                                                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                                                if (!zChanged6) {
                                                    objRememberedValue11 = new Function0() { // from class: com.oplus.aiunit.vision.zqf
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return RealtimeSportScreenKt.p1(iCoerceIn, mutableState2);
                                                        }
                                                    };
                                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                                                    Function0 function032 = (Function0) objRememberedValue11;
                                                    composerStartRestartGroup.endReplaceableGroup();
                                                    composerStartRestartGroup.startReplaceableGroup(5004770);
                                                    zChanged7 = composerStartRestartGroup.changed(mutableState);
                                                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                                                    if (!zChanged7) {
                                                        objRememberedValue12 = new Function0() { // from class: com.oplus.aiunit.vision.yof
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return RealtimeSportScreenKt.q1(mutableState);
                                                            }
                                                        };
                                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                                                        Function0 function042 = (Function0) objRememberedValue12;
                                                        composerStartRestartGroup.endReplaceableGroup();
                                                        composerStartRestartGroup.startReplaceableGroup(5004770);
                                                        zChanged8 = composerStartRestartGroup.changed(mutableState);
                                                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                                                        if (!zChanged8) {
                                                            objRememberedValue13 = new Function1() { // from class: com.oplus.aiunit.vision.zof
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return RealtimeSportScreenKt.r1(mutableState, (RealtimePanelState) obj);
                                                                }
                                                            };
                                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                                                            composerStartRestartGroup.endReplaceableGroup();
                                                            Function1<? super Long, Unit> function152 = function13;
                                                            composer2 = composerStartRestartGroup;
                                                            e1(uiState, function382, listC, iCoerceIn, strM12, strW12, zW2, zA2, zC2, jM2085getBlack0d7_KjU, zB, realtimeControlState, realtimePanelStateP, mutableInteractionSource2, function37, function05, function022, function032, function042, (Function1) objRememberedValue13, onAction, composer2, i6 & 126, (57344 & (i6 << 6)) | ConfigPackage.FRAME_SIZE_4, (i6 >> 12) & 14);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                            }
                                                            function35 = function382;
                                                            function36 = function37;
                                                            function14 = function152;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function34 = function32;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            function12 = function1;
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        function33 = function3;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function34 = function32;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        function12 = function1;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j0(final RealtimeGoalUi realtimeGoalUi, Modifier modifier, Composer composer, final int i) {
        int i2;
        final Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1772274976);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(realtimeGoalUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1772274976, i2, -1, "com.heytap.sports.realtimeui.RealtimeGoalRing (RealtimeSportScreen.kt:1526)");
            }
            float progress = realtimeGoalUi.getProgress();
            Integer colorArgb = realtimeGoalUi.getColorArgb();
            modifier2 = modifier;
            ProgressIndicatorKt.m1398CircularProgressIndicatorDUhRLBM(progress, modifier2, colorArgb != null ? ColorKt.Color(colorArgb.intValue()) : ColorKt.Color(4279418354L), Dp.m4370constructorimpl(5), ColorKt.Color(4293126122L), 0, composerStartRestartGroup, (i2 & 112) | 27648, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xof
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.k0(realtimeGoalUi, modifier2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j1(long j) {
        return Unit.INSTANCE;
    }

    public static final Unit k0(RealtimeGoalUi realtimeGoalUi, Modifier modifier, int i, Composer composer, int i2) {
        j0(realtimeGoalUi, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final int k1(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l0(final RealtimeGpsUi realtimeGpsUi, final boolean z, final Modifier modifier, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(773162778);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(realtimeGpsUi) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(773162778, i2, -1, "com.heytap.sports.realtimeui.RealtimeGpsChip (RealtimeSportScreen.kt:1571)");
            }
            long jColor = z ? ColorKt.Color(3875536895L) : Color.INSTANCE.m2085getBlack0d7_KjU();
            RealtimeGpsVisualSpec realtimeGpsVisualSpecH = vof.h(realtimeGpsUi.getLevel());
            float f = (float) 12.25d;
            List listListOf = CollectionsKt.listOf((Object[]) new Dp[]{Dp.m4368boximpl(Dp.m4370constructorimpl((float) 5.36d)), Dp.m4368boximpl(Dp.m4370constructorimpl((float) 7.66d)), Dp.m4368boximpl(Dp.m4370constructorimpl((float) 9.95d)), Dp.m4368boximpl(Dp.m4370constructorimpl(f))});
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sport_realtime_gps_signal, composerStartRestartGroup, 0);
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier, Dp.m4370constructorimpl(63)), Dp.m4370constructorimpl(28)), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(335544320), null, 2, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical center = arrangement.getCenter();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
            String formattedLabel = realtimeGpsUi.getFormattedLabel();
            if (formattedLabel == null) {
                formattedLabel = "GPS";
            }
            TextKt.m1514Text4IGK_g(formattedLabel, (Modifier) null, jColor, TextUnitKt.getSp(12.25d), (FontStyle) null, FontWeight.INSTANCE.getW600(), mof.b(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 130962);
            composerStartRestartGroup = composerStartRestartGroup;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl((float) 12.8625d)), Dp.m4370constructorimpl(f));
            composerStartRestartGroup.startReplaceableGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(strStringResource);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ypf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RealtimeSportScreenKt.m0(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM589height3ABfNKs, false, (Function1) objRememberedValue, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl((float) 1.2d));
            Alignment.Vertical bottom = companion.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, bottom, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierSemantics$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(2103763315);
            int i3 = 0;
            for (Object obj : listListOf) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl((float) 2.3d)), ((Dp) obj).m4384unboximpl()), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl((float) 0.55d))), Color.m2058copywmQWz5c$default(jColor, i3 < realtimeGpsVisualSpecH.getActiveBars() ? 1.0f : realtimeGpsVisualSpecH.getInactiveAlpha(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                i3 = i4;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RealtimeSportScreenKt.n0(realtimeGpsUi, z, modifier, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void l1(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final Unit m0(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    public static final String m1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final Unit n0(RealtimeGpsUi realtimeGpsUi, boolean z, Modifier modifier, int i, Composer composer, int i2) {
        l0(realtimeGpsUi, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void n1(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o0(final RealtimeMetricUi realtimeMetricUi, final RealtimeGoalUi realtimeGoalUi, final boolean z, final int i, final float f, final Modifier modifier, int i2, int i3, int i4, Composer composer, final int i5, final int i6) {
        RealtimeMetricUi realtimeMetricUi2;
        int i7;
        Modifier modifier2;
        int i8;
        final int i9;
        int i10;
        int i11;
        long jColor;
        String label;
        Composer composer2;
        final int i12;
        final int i13;
        Integer colorArgb;
        Composer composerStartRestartGroup = composer.startRestartGroup(-417424252);
        if ((i5 & 6) == 0) {
            realtimeMetricUi2 = realtimeMetricUi;
            i7 = (composerStartRestartGroup.changed(realtimeMetricUi2) ? 4 : 2) | i5;
        } else {
            realtimeMetricUi2 = realtimeMetricUi;
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerStartRestartGroup.changed(realtimeGoalUi) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i5 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i7 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            modifier2 = modifier;
            i7 |= composerStartRestartGroup.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        int i14 = i6 & 64;
        if (i14 != 0) {
            i7 |= 1572864;
            i8 = i2;
        } else {
            i8 = i2;
            if ((i5 & 1572864) == 0) {
                i7 |= composerStartRestartGroup.changed(i8) ? 1048576 : 524288;
            }
        }
        if ((i5 & 12582912) == 0) {
            if ((i6 & 128) == 0) {
                i9 = i3;
                int i15 = composerStartRestartGroup.changed(i9) ? 8388608 : 4194304;
                i7 |= i15;
            } else {
                i9 = i3;
            }
            i7 |= i15;
        } else {
            i9 = i3;
        }
        if ((i5 & 100663296) == 0) {
            if ((i6 & 256) == 0) {
                i10 = i4;
                int i16 = composerStartRestartGroup.changed(i10) ? 67108864 : 33554432;
                i7 |= i16;
            } else {
                i10 = i4;
            }
            i7 |= i16;
        } else {
            i10 = i4;
        }
        if ((i7 & 38347923) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i12 = i10;
            composer2 = composerStartRestartGroup;
            i13 = i8;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i5 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                i11 = i14 != 0 ? 14 : i8;
                if ((128 & i6) != 0) {
                    i7 &= -29360129;
                    i9 = -436207616;
                }
                if ((256 & i6) != 0) {
                    i7 &= -234881025;
                    i10 = -1946157056;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((128 & i6) != 0) {
                    i7 &= -29360129;
                }
                if ((256 & i6) != 0) {
                    i7 &= -234881025;
                }
                i11 = i8;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417424252, i7, -1, "com.heytap.sports.realtimeui.RealtimeGridMetric (RealtimeSportScreen.kt:1491)");
            }
            long jColor2 = z ? ColorKt.Color(3875536895L) : ColorKt.Color(i9);
            if (realtimeGoalUi == null || (colorArgb = realtimeGoalUi.getColorArgb()) == null) {
                Integer labelColorArgb = realtimeMetricUi2.getLabelColorArgb();
                jColor = labelColorArgb != null ? ColorKt.Color(labelColorArgb.intValue()) : z ? ColorKt.Color(2332033023L) : ColorKt.Color(i10);
            } else {
                jColor = ColorKt.Color(colorArgb.intValue());
            }
            long j = jColor;
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Horizontal centerHorizontally = companion.getCenterHorizontally();
            int i17 = i10;
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            int i18 = i11;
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
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion3);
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
            int i19 = i9;
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(realtimeMetricUi2.getFormattedValue(), (Modifier) null, jColor2, TextUnitKt.getSp(i), (FontStyle) null, FontWeight.INSTANCE.getW700(), mof.a(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 130962);
            if (realtimeGoalUi == null) {
                composerStartRestartGroup.startReplaceableGroup(-486381092);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-486381091);
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                j0(realtimeGoalUi, SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(26)), composerStartRestartGroup, 48);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceableGroup();
            Integer iconResourceId = realtimeMetricUi2.getIconResourceId();
            if (iconResourceId == null) {
                composerStartRestartGroup.startReplaceableGroup(-486222217);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-486222216);
                int iIntValue = iconResourceId.intValue();
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                ImageKt.Image(PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(28)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                Unit unit2 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, f), composerStartRestartGroup, 0);
            if (realtimeGoalUi == null || (label = realtimeGoalUi.getLabel()) == null) {
                label = realtimeMetricUi2.getLabel();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(label, (Modifier) null, j, TextUnitKt.getSp(i18), (FontStyle) null, (FontWeight) null, mof.b(), 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 130482);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i12 = i17;
            i13 = i18;
            i9 = i19;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.pqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.p0(realtimeMetricUi, realtimeGoalUi, z, i, f, modifier, i13, i9, i12, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o1(int i, List list, MutableState mutableState) {
        l1(mutableState, RangesKt.coerceAtMost(i + 1, CollectionsKt.getLastIndex(list)));
        return Unit.INSTANCE;
    }

    public static final Unit p0(RealtimeMetricUi realtimeMetricUi, RealtimeGoalUi realtimeGoalUi, boolean z, int i, float f, Modifier modifier, int i2, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        o0(realtimeMetricUi, realtimeGoalUi, z, i, f, modifier, i2, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    public static final Unit p1(int i, MutableState mutableState) {
        l1(mutableState, RangesKt.coerceAtLeast(i - 1, 0));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q0(final RealtimeSportUiState arfVar, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1858551685);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function03) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1858551685, i3, -1, "com.heytap.sports.realtimeui.RealtimeIndoorMetricPane (RealtimeSportScreen.kt:628)");
            }
            final TabletMetricVariant tabletMetricVariantZ = vof.z(arfVar.getLayoutProfile(), arfVar.getLayout());
            if (tabletMetricVariantZ != null) {
                composerStartRestartGroup.startReplaceableGroup(1690313276);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                int i4 = i3;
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
                int i5 = i4 >> 9;
                H1(arfVar.getSportTitle(), z, function0, SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarTopDp()), U1(realtimeScreenLayoutInfo), composerStartRestartGroup, (i5 & 896) | (i5 & 112) | ConfigPackage.FRAME_SIZE_4);
                BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(vof.E(tabletMetricVariantZ)), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(182.0f), 7, null), null, false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -163598484, true, new Function3() { // from class: com.oplus.aiunit.vision.vpf
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RealtimeSportScreenKt.r0(tabletMetricVariantZ, arfVar, list, i, z, function02, function03, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.wpf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RealtimeSportScreenKt.s0(arfVar, realtimeScreenLayoutInfo, list, i, z, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            int i6 = i3;
            composerStartRestartGroup.startReplaceableGroup(1667138141);
            composerStartRestartGroup.endReplaceableGroup();
            RealtimeIndoorMetricCenteringSpec realtimeIndoorMetricCenteringSpecJ = vof.j(arfVar.getLayoutProfile());
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion4.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = i6 >> 9;
            H1(arfVar.getSportTitle(), z, function0, SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), Dp.m4370constructorimpl(realtimeIndoorMetricCenteringSpecJ.getToolbarTopDp()), U1(realtimeScreenLayoutInfo), composerStartRestartGroup, (i7 & 112) | ConfigPackage.FRAME_SIZE_4 | (i7 & 896));
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(realtimeIndoorMetricCenteringSpecJ.getToolbarTopDp()), 0.0f, Dp.m4370constructorimpl(realtimeIndoorMetricCenteringSpecJ.getPageIndicatorBottomDp()), 5, null);
            Alignment center = companion4.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion5.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion5.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion5.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion5.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            int i8 = i6 >> 3;
            B0(arfVar, list, i, z, null, function02, function03, composerStartRestartGroup, (i6 & 14) | 24576 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (458752 & i8) | (i8 & 3670016));
            composerStartRestartGroup = composerStartRestartGroup;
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
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.xpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.t0(arfVar, realtimeScreenLayoutInfo, list, i, z, function0, function02, function03, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit q1(MutableState mutableState) {
        u1(mutableState, RealtimePanelState.COLLAPSED);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r0(TabletMetricVariant tabletMetricVariant, RealtimeSportUiState arfVar, List list, int i, boolean z, Function0 function0, Function0 function02, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-163598484, i3, -1, "com.heytap.sports.realtimeui.RealtimeIndoorMetricPane.<anonymous>.<anonymous> (RealtimeSportScreen.kt:647)");
            }
            C1(arfVar, list, i, z, vof.y(tabletMetricVariant, BoxWithConstraints.mo491getMaxHeightD9Ej5fM(), 0, 4, null), function0, function02, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 12582912, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit r1(MutableState mutableState, RealtimePanelState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        u1(mutableState, it);
        return Unit.INSTANCE;
    }

    public static final Unit s0(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        q0(arfVar, realtimeScreenLayoutInfo, list, i, z, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit s1(RealtimeSportUiState arfVar, Function3 function3, Function3 function32, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        i1(arfVar, function3, function32, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit t0(RealtimeSportUiState arfVar, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, boolean z, Function0 function0, Function0 function02, Function0 function03, int i2, Composer composer, int i3) {
        q0(arfVar, realtimeScreenLayoutInfo, list, i, z, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final RealtimePanelState t1(MutableState<RealtimePanelState> mutableState) {
        return mutableState.getValue();
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void u0(final RealtimeSportUiState arfVar, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final List<? extends List<RealtimeMetricUi>> list, final int i, final String str, final boolean z, final long j, final boolean z2, final RealtimeControlState realtimeControlState, final RealtimePanelState realtimePanelState, final MutableInteractionSource mutableInteractionSource, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function32, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function1<? super RealtimePanelState, Unit> function1, final Function1<? super RealtimeAction, Unit> function12, final Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function33;
        RealtimeScreenLayoutInfo realtimeScreenLayoutInfo2;
        List<? extends List<RealtimeMetricUi>> list2;
        int i5;
        int i6;
        Function0<Unit> function05;
        Function0<Unit> function06;
        int i7;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1150625437);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            function33 = function3;
            i4 |= composerStartRestartGroup.changedInstance(function33) ? 32 : 16;
        } else {
            function33 = function3;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
            i4 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo2) ? 256 : 128;
        } else {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            list2 = list;
            i4 |= composerStartRestartGroup.changedInstance(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i2 & 24576) == 0) {
            i5 = i;
            i4 |= composerStartRestartGroup.changed(i5) ? 16384 : 8192;
        } else {
            i5 = i;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        int i8 = i4;
        if ((i2 & 12582912) == 0) {
            i8 |= composerStartRestartGroup.changed(j) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i8 |= composerStartRestartGroup.changed(z2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(realtimeControlState) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i3 & 6) == 0) {
            i6 = i3 | (composerStartRestartGroup.changed(realtimePanelState.ordinal()) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function32) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            function05 = function0;
            i6 |= composerStartRestartGroup.changedInstance(function05) ? 2048 : 1024;
        } else {
            function05 = function0;
        }
        if ((i3 & 24576) == 0) {
            function06 = function02;
            i6 |= composerStartRestartGroup.changedInstance(function06) ? 16384 : 8192;
        } else {
            function06 = function02;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function03) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function04) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function12) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= composerStartRestartGroup.changed(modifier) ? 536870912 : 268435456;
        }
        if ((i9 & 306783379) == 306783378 && (306783379 & i6) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1150625437, i9, i6, "com.heytap.sports.realtimeui.RealtimeInteractiveLayers (RealtimeSportScreen.kt:342)");
            }
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            if (umf.d(realtimeScreenLayoutInfo2.getLayoutProfile(), arfVar.getLayout())) {
                composerStartRestartGroup.startReplaceableGroup(-937888656);
                int i10 = i9 >> 3;
                int i11 = (i9 & 14) | (i10 & 112) | ((i9 << 3) & 896) | (i9 & 7168) | (i9 & 57344) | (i10 & 458752) | (i10 & 3670016);
                int i12 = i6 << 12;
                int i13 = i11 | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192);
                i7 = i6;
                E1(arfVar, realtimeScreenLayoutInfo2, function33, list2, i5, z, j, function05, function06, function03, composerStartRestartGroup, i13);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                i7 = i6;
                composerStartRestartGroup.startReplaceableGroup(-937397151);
                int i14 = i9 >> 6;
                w0(realtimeScreenLayoutInfo, j, function3, composerStartRestartGroup, (i14 & 14) | ((i9 >> 18) & 112) | ((i9 << 3) & 896));
                int i15 = i9 >> 3;
                int i16 = (i9 & 14) | (i15 & 112) | (i15 & 896) | (i15 & 7168) | (i14 & 57344) | (i14 & 458752);
                int i17 = i7 << 9;
                F0(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, function03, composerStartRestartGroup, i16 | (i17 & 3670016) | (i17 & 29360128) | (i17 & 234881024));
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
            }
            V0(boxScopeInstance, arfVar, realtimeScreenLayoutInfo, list, i, str, z, function0, composerStartRestartGroup, ((i9 << 3) & 112) | 6 | (i9 & 896) | (i9 & 7168) | (i9 & 57344) | (i9 & 458752) | (i9 & 3670016) | ((i7 << 12) & 29360128));
            int i18 = i7 << 15;
            int i19 = ((i9 >> 9) & 458752) | ((i9 >> 3) & 112) | 6 | ((i9 >> 21) & 896) | ((i7 << 9) & 7168) | ((i9 >> 6) & 57344) | (i18 & 3670016) | (i18 & 29360128);
            int i20 = i7 << 6;
            X0(boxScopeInstance, realtimeScreenLayoutInfo, realtimeControlState, realtimePanelState, z, z2, mutableInteractionSource, function32, function04, function1, function12, composerStartRestartGroup, i19 | (i20 & 234881024) | (i20 & 1879048192), (i7 >> 24) & 14);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.epf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.v0(arfVar, function3, realtimeScreenLayoutInfo, list, i, str, z, j, z2, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, modifier, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void u1(MutableState<RealtimePanelState> mutableState, RealtimePanelState realtimePanelState) {
        mutableState.setValue(realtimePanelState);
    }

    public static final Unit v0(RealtimeSportUiState arfVar, Function3 function3, RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, List list, int i, String str, boolean z, long j, boolean z2, RealtimeControlState realtimeControlState, RealtimePanelState realtimePanelState, MutableInteractionSource mutableInteractionSource, Function3 function32, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, Function1 function12, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        u0(arfVar, function3, realtimeScreenLayoutInfo, list, i, str, z, j, z2, realtimeControlState, realtimePanelState, mutableInteractionSource, function32, function0, function02, function03, function04, function1, function12, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    public static final Unit v1(RealtimePanelState realtimePanelState, boolean z, MutableState mutableState) {
        u1(mutableState, vof.q(realtimePanelState, z));
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void w0(final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final long j, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        RealtimeScreenLayoutInfo realtimeScreenLayoutInfo2;
        int i2;
        long j2;
        Modifier modifierM589height3ABfNKs;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(325576667);
        if ((i & 6) == 0) {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
            i2 = (composerStartRestartGroup.changed(realtimeScreenLayoutInfo2) ? 4 : 2) | i;
        } else {
            realtimeScreenLayoutInfo2 = realtimeScreenLayoutInfo;
            i2 = i;
        }
        if ((i & 48) == 0) {
            j2 = j;
            i2 |= composerStartRestartGroup.changed(j2) ? 32 : 16;
        } else {
            j2 = j;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325576667, i2, -1, "com.heytap.sports.realtimeui.RealtimeMapLayer (RealtimeSportScreen.kt:404)");
            }
            if (!realtimeScreenLayoutInfo2.getHasMap()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo3 = realtimeScreenLayoutInfo2;
                    final long j3 = j2;
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.hpf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RealtimeSportScreenKt.x0(realtimeScreenLayoutInfo3, j3, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            if (function3 == null) {
                composerStartRestartGroup.startReplaceableGroup(1218548114);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-653428657);
                if (realtimeScreenLayoutInfo.getIsLandscapeTablet()) {
                    modifierM589height3ABfNKs = OffsetKt.m515offsetVpY3zN4$default(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), realtimeScreenLayoutInfo.getTabletMapWidth()), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getMapStartDp()), 0.0f, 2, null);
                } else {
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Dp phoneMapHeight = realtimeScreenLayoutInfo.getPhoneMapHeight();
                    if (phoneMapHeight == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifierFillMaxWidth$default, phoneMapHeight.m4384unboximpl());
                }
                function3.invoke(modifierM589height3ABfNKs, composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 112));
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (realtimeScreenLayoutInfo.getIsLandscapeTablet()) {
                composerStartRestartGroup.startReplaceableGroup(1218923060);
                BoxKt.Box(BackgroundKt.background$default(OffsetKt.m515offsetVpY3zN4$default(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getMapFadeWidthDp())), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getMapStartDp()), 0.0f, 2, null), Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(j), Color.m2049boximpl(Color.INSTANCE.m2094getTransparent0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1219234920);
                Dp phoneMapHeight2 = realtimeScreenLayoutInfo.getPhoneMapHeight();
                if (phoneMapHeight2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                float f = 80;
                BoxKt.Box(BackgroundKt.background$default(OffsetKt.m515offsetVpY3zN4$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f)), 0.0f, ((Dp) RangesKt.coerceAtLeast(Dp.m4368boximpl(Dp.m4370constructorimpl(phoneMapHeight2.m4384unboximpl() - Dp.m4370constructorimpl(f))), Dp.m4368boximpl(Dp.m4370constructorimpl(0)))).m4384unboximpl(), 1, null), Brush.Companion.m2016verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(Color.INSTANCE.m2094getTransparent0d7_KjU()), Color.m2049boximpl(j)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.jpf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.y0(realtimeScreenLayoutInfo, j, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit w1(RealtimePanelState realtimePanelState, boolean z, MutableState mutableState) {
        u1(mutableState, vof.q(realtimePanelState, z));
        return Unit.INSTANCE;
    }

    public static final Unit x0(RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, long j, Function3 function3, int i, Composer composer, int i2) {
        w0(realtimeScreenLayoutInfo, j, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x1(final RealtimeSportUiState arfVar, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2105626948);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2105626948, i2, -1, "com.heytap.sports.realtimeui.RealtimeStatusMessages (RealtimeSportScreen.kt:818)");
            }
            String strM = arfVar.getWarningText();
            if (strM == null) {
                composerStartRestartGroup.startReplaceableGroup(-734902165);
            } else {
                composerStartRestartGroup.startReplaceableGroup(-734902164);
                z0(strM, true, composerStartRestartGroup, 48);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Modifier.Companion companion = Modifier.INSTANCE;
            RealtimeLayout realtimeLayoutF = arfVar.getLayout();
            RealtimeLayout realtimeLayout = RealtimeLayout.MAP;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, (realtimeLayoutF != realtimeLayout || arfVar.getWarningText() == null) ? arfVar.getLayout() == realtimeLayout ? Dp.m4370constructorimpl(0) : arfVar.getWarningText() != null ? Dp.m4370constructorimpl(34) : z ? Dp.m4370constructorimpl(60) : Dp.m4370constructorimpl(0) : Dp.m4370constructorimpl(12)), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.y1(arfVar, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit y0(RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, long j, Function3 function3, int i, Composer composer, int i2) {
        w0(realtimeScreenLayoutInfo, j, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit y1(RealtimeSportUiState arfVar, boolean z, int i, Composer composer, int i2) {
        x1(arfVar, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void z0(final String str, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-718085450);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-718085450, i3, -1, "com.heytap.sports.realtimeui.RealtimeMessageBanner (RealtimeSportScreen.kt:1112)");
            }
            long jColor = ColorKt.Color(z ? 4292556844L : 3858759680L);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            float f2 = 16;
            float f3 = 8;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), 0.0f, 8, null), ColorKt.Color(167772160), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f3));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.base.R$drawable.lib_base_menu_information, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(24)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, jColor, 0, 2, null), composerStartRestartGroup, 432, 56);
            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, jColor, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (14 & i3) | ConfigPackage.FRAME_SIZE_4, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ipf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.A0(str, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void z1(final RealtimeSportUiState arfVar, final RealtimeScreenLayoutInfo realtimeScreenLayoutInfo, final List<? extends List<RealtimeMetricUi>> list, final int i, final boolean z, final long j, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i2) {
        int i3;
        Function0<Unit> function03;
        Composer composerStartRestartGroup = composer.startRestartGroup(1799931004);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(arfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(realtimeScreenLayoutInfo) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            function03 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function03) ? 1048576 : 524288;
        } else {
            function03 = function0;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1799931004, i3, -1, "com.heytap.sports.realtimeui.RealtimeTabletLandscapeMapMetricPane (RealtimeSportScreen.kt:503)");
            }
            final TabletMetricVariant tabletMetricVariant = TabletMetricVariant.MAP_LANDSCAPE;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m608width3ABfNKs(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getDetailPaneWidthDp())), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getDetailPaneCornerRadiusDp()))), j, null, 2, null), 0.0f, Dp.m4370constructorimpl(realtimeScreenLayoutInfo.getTabletSpec().getTopBarTopDp() + 56.0f), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            final Function0<Unit> function04 = function03;
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m4370constructorimpl(vof.E(tabletMetricVariant)), 0.0f, Dp.m4370constructorimpl(vof.E(tabletMetricVariant)), Dp.m4370constructorimpl(182.0f), 2, null), null, false, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1016111288, true, new Function3() { // from class: com.oplus.aiunit.vision.aqf
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RealtimeSportScreenKt.A1(tabletMetricVariant, arfVar, list, i, z, function04, function02, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bqf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RealtimeSportScreenKt.B1(arfVar, realtimeScreenLayoutInfo, list, i, z, j, function0, function02, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
