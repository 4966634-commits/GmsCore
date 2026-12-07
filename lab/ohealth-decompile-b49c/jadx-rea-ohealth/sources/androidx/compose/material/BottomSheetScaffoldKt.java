package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.FabPosition;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0093\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2'\u0010\r\u001a#\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f¢\u0006\u0002\b H\u0003ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001aÞ\u0002\u0010#\u001a\u00020\b2\u001c\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f¢\u0006\u0002\b 2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020&2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2\u0019\b\u0002\u0010)\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020\u00012 \b\u0002\u0010/\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\u0002\b\u001f¢\u0006\u0002\b 2\b\b\u0002\u00100\u001a\u00020\f2\b\b\u0002\u00101\u001a\u00020\u00162\b\b\u0002\u00102\u001a\u00020\u00012\b\b\u0002\u00103\u001a\u00020\u00192\b\b\u0002\u00104\u001a\u00020\u00192\b\b\u0002\u00105\u001a\u00020\u00192\b\b\u0002\u00106\u001a\u00020\u00192\b\b\u0002\u00107\u001a\u00020\u00192\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a\u0080\u0002\u0010#\u001a\u00020\b2\u001c\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f¢\u0006\u0002\b 2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020&2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2\u0019\b\u0002\u0010)\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020\u00012\b\b\u0002\u00106\u001a\u00020\u00192\b\b\u0002\u00107\u001a\u00020\u00192\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001aÅ\u0001\u0010=\u001a\u00020\b2\u0013\u0010'\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2&\u0010>\u001a\"\u0012\u0013\u0012\u001108¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f2&\u0010@\u001a\"\u0012\u0013\u0012\u00110A¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u001f2\u0013\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010(¢\u0006\u0002\b\u001f2\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\b0(¢\u0006\u0002\b\u001f2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020D0(2\u0006\u0010E\u001a\u00020\nH\u0003ø\u0001\u0000¢\u0006\u0004\bF\u0010G\u001a4\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00142\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020D0K2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u000eH\u0007\u001a \u0010H\u001a\u00020&2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\n2\u0006\u0010P\u001a\u00020*H\u0007\u001a>\u0010Q\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00142\u0006\u0010R\u001a\u00020S2\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020D0K2\u0014\b\u0002\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u000eH\u0007\u001a\u001c\u0010U\u001a\u00020V2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030W2\u0006\u0010X\u001a\u00020YH\u0002\u001a!\u0010Z\u001a\u00020&2\b\b\u0002\u0010O\u001a\u00020\n2\b\b\u0002\u0010P\u001a\u00020*H\u0007¢\u0006\u0002\u0010[\u001a+\u0010Z\u001a\u00020&2\b\b\u0002\u0010M\u001a\u00020N2\b\b\u0002\u0010O\u001a\u00020\n2\b\b\u0002\u0010P\u001a\u00020*H\u0007¢\u0006\u0002\u0010\\\u001a;\u0010]\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00142\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020D0K2\u0014\b\u0002\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0002\u0010^\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006_"}, d2 = {"BottomSheetScaffoldPositionalThreshold", "Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "BottomSheetScaffoldVelocityThreshold", "BottomSheetScaffoldWithDrawerDeprecated", "", "FabSpacing", "BottomSheet", "", "state", "Landroidx/compose/material/BottomSheetState;", "sheetGesturesEnabled", "", "calculateAnchors", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "sheetSize", "Landroidx/compose/material/DraggableAnchors;", "Landroidx/compose/material/BottomSheetValue;", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetElevation", "sheetBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "modifier", "Landroidx/compose/ui/Modifier;", DataCollection.CONTENT, "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "BottomSheet-0cLKjW4", "(Landroidx/compose/material/BottomSheetState;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;FJJLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomSheetScaffold", "sheetContent", "scaffoldState", "Landroidx/compose/material/BottomSheetScaffoldState;", "topBar", "Lkotlin/Function0;", "snackbarHost", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "sheetPeekHeight", "drawerContent", "drawerGesturesEnabled", "drawerShape", "drawerElevation", "drawerBackgroundColor", "drawerContentColor", "drawerScrimColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/foundation/layout/PaddingValues;", "BottomSheetScaffold-bGncdBI", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomSheetScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/Shape;FJJFLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;IIII)V", "BottomSheetScaffold-HnlDQGw", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomSheetScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/Shape;FJJFJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "BottomSheetScaffoldLayout", TtmlNode.TAG_BODY, "innerPadding", "bottomSheet", "", "layoutHeight", "sheetOffset", "", "sheetState", "BottomSheetScaffoldLayout-KCBPh4w", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILkotlin/jvm/functions/Function0;Landroidx/compose/material/BottomSheetState;Landroidx/compose/runtime/Composer;I)V", "BottomSheetScaffoldState", "initialValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmStateChange", "drawerState", "Landroidx/compose/material/DrawerState;", "bottomSheetState", "snackbarHostState", "BottomSheetState", "density", "Landroidx/compose/ui/unit/Density;", "confirmValueChange", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/material/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "rememberBottomSheetScaffoldState", "(Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetScaffoldState;", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetScaffoldState;", "rememberBottomSheetState", "(Landroidx/compose/material/BottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetState;", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,812:1\n74#2:813\n74#2:836\n74#2:843\n25#3:814\n50#3:821\n49#3:822\n25#3:829\n25#3:849\n1116#4,6:815\n1116#4,6:823\n1116#4,6:830\n1116#4,6:837\n1116#4,3:850\n1119#4,3:856\n1116#4,6:860\n1116#4,6:866\n1#5:844\n487#6,4:845\n491#6,2:853\n495#6:859\n487#7:855\n154#8:872\n154#8:873\n154#8:874\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt\n*L\n307#1:813\n455#1:836\n460#1:843\n348#1:814\n350#1:821\n350#1:822\n388#1:829\n613#1:849\n348#1:815,6\n350#1:823,6\n388#1:830,6\n456#1:837,6\n613#1:850,3\n613#1:856,3\n621#1:860,6\n688#1:866,6\n613#1:845,4\n613#1:853,2\n613#1:859\n613#1:855\n806#1:872\n807#1:873\n808#1:874\n*E\n"})
/* loaded from: classes.dex */
public final class BottomSheetScaffoldKt {

    @NotNull
    private static final String BottomSheetScaffoldWithDrawerDeprecated = "BottomSheetScaffold with a drawer has been deprecated. To achieve the same functionality, wrap your BottomSheetScaffold in aModalDrawer. See BottomSheetScaffoldWithDrawerSample for more details.";
    private static final float FabSpacing = Dp.m4370constructorimpl(16);
    private static final float BottomSheetScaffoldPositionalThreshold = Dp.m4370constructorimpl(56);
    private static final float BottomSheetScaffoldVelocityThreshold = Dp.m4370constructorimpl(125);

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u0015*\u00020\tH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0014\u001a\u00020\u0015*\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t*\u00020\u0015H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"androidx/compose/material/BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "toFloat", "", "offsetToFloat", "(J)F", "velocityToFloat", "toOffset", "(F)J", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, reason: invalid class name and case insensitive filesystem */
    public static final class C08641 implements NestedScrollConnection {
        final /* synthetic */ Orientation $orientation;
        final /* synthetic */ AnchoredDraggableState<?> $state;

        public C08641(AnchoredDraggableState<?> anchoredDraggableState, Orientation orientation) {
            this.$state = anchoredDraggableState;
            this.$orientation = orientation;
        }

        @JvmName(name = "offsetToFloat")
        private final float offsetToFloat(long j) {
            return this.$orientation == Orientation.Horizontal ? Offset.m1818getXimpl(j) : Offset.m1819getYimpl(j);
        }

        private final long toOffset(float f) {
            Orientation orientation = this.$orientation;
            float f2 = orientation == Orientation.Horizontal ? f : 0.0f;
            if (orientation != Orientation.Vertical) {
                f = 0.0f;
            }
            return OffsetKt.Offset(f2, f);
        }

        @JvmName(name = "velocityToFloat")
        private final float velocityToFloat(long j) {
            return this.$orientation == Orientation.Horizontal ? Velocity.m4605getXimpl(j) : Velocity.m4606getYimpl(j);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        @Nullable
        /* renamed from: onPostFling-RZ2iAVY */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo391onPostFlingRZ2iAVY(long j, long j2, @NotNull Continuation<? super Velocity> continuation) {
            BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1;
            if (continuation instanceof BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) {
                bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 = (BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) continuation;
                int i = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.label = i - Integer.MIN_VALUE;
                } else {
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 = new BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, continuation);
                }
            }
            Object obj = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState<?> anchoredDraggableState = this.$state;
                float fVelocityToFloat = velocityToFloat(j2);
                bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.J$0 = j2;
                bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.label = 1;
                if (anchoredDraggableState.settle(fVelocityToFloat, bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1.J$0;
                ResultKt.throwOnFailure(obj);
            }
            return Velocity.m4596boximpl(j2);
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPostScroll-DzOQY0M */
        public long mo392onPostScrollDzOQY0M(long consumed, long available, int source) {
            return NestedScrollSource.m3086equalsimpl0(source, NestedScrollSource.INSTANCE.m3091getDragWNlRxjI()) ? toOffset(this.$state.dispatchRawDelta(offsetToFloat(available))) : Offset.INSTANCE.m1834getZeroF1C5BW0();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        @Nullable
        /* renamed from: onPreFling-QWom1Mo */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo633onPreFlingQWom1Mo(long j, @NotNull Continuation<? super Velocity> continuation) {
            BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1;
            if (continuation instanceof BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) {
                bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 = (BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) continuation;
                int i = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.label = i - Integer.MIN_VALUE;
                } else {
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 = new BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, continuation);
                }
            }
            Object obj = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                float fVelocityToFloat = velocityToFloat(j);
                float fRequireOffset = this.$state.requireOffset();
                if (fVelocityToFloat >= 0.0f || fRequireOffset <= this.$state.getAnchors().minAnchor()) {
                    j = Velocity.INSTANCE.m4616getZero9UxMQ8M();
                } else {
                    AnchoredDraggableState<?> anchoredDraggableState = this.$state;
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.J$0 = j;
                    bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.label = 1;
                    if (anchoredDraggableState.settle(fVelocityToFloat, bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = bottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1.J$0;
                ResultKt.throwOnFailure(obj);
            }
            return Velocity.m4596boximpl(j);
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPreScroll-OzD1aCk */
        public long mo393onPreScrollOzD1aCk(long available, int source) {
            float fOffsetToFloat = offsetToFloat(available);
            return (fOffsetToFloat >= 0.0f || !NestedScrollSource.m3086equalsimpl0(source, NestedScrollSource.INSTANCE.m3091getDragWNlRxjI())) ? Offset.INSTANCE.m1834getZeroF1C5BW0() : toOffset(this.$state.dispatchRawDelta(fOffsetToFloat));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* renamed from: BottomSheet-0cLKjW4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1231BottomSheet0cLKjW4(final BottomSheetState bottomSheetState, final boolean z, final Function1<? super IntSize, ? extends DraggableAnchors<BottomSheetValue>> function1, final Shape shape, final float f, final long j, final long j2, Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Shape shape2;
        float f2;
        int i4;
        int i5;
        long j3;
        int i6;
        Modifier modifier2;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i7;
        Composer composerStartRestartGroup = composer.startRestartGroup(1407045933);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(bottomSheetState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else {
            if ((i & 112) == 0) {
                i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
            }
            if ((i2 & 4) == 0) {
                i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else if ((i & 896) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i2 & 8) == 0) {
                i3 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i & 7168) == 0) {
                    shape2 = shape;
                    i3 |= composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else {
                    if ((57344 & i) == 0) {
                        f2 = f;
                        i3 |= composerStartRestartGroup.changed(f2) ? 16384 : 8192;
                    }
                    if ((i2 & 32) == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & 458752) == 0) {
                        i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
                    }
                    if ((i2 & 64) == 0) {
                        i3 |= 1572864;
                        i4 = 458752;
                    } else {
                        i4 = 458752;
                        if ((3670016 & i) == 0) {
                            i5 = 1572864;
                            j3 = j2;
                            i3 |= composerStartRestartGroup.changed(j3) ? 1048576 : 524288;
                        }
                        int i8 = i5;
                        i6 = i2 & 128;
                        if (i6 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 29360128) == 0) {
                            i3 |= composerStartRestartGroup.changed(modifier) ? 8388608 : 4194304;
                        }
                        if ((i2 & 256) == 0) {
                            i7 = (234881024 & i) == 0 ? composerStartRestartGroup.changedInstance(function3) ? 67108864 : 33554432 : 100663296;
                            if ((191739611 & i3) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                                Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier;
                                if (ComposerKt.isTraceInProgress()) {
                                    modifier2 = modifier4;
                                } else {
                                    modifier2 = modifier4;
                                    ComposerKt.traceEventStart(1407045933, i3, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:611)");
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
                                Modifier modifier5 = modifier2;
                                Modifier modifierAnchoredDraggable$default = AnchoredDraggableKt.anchoredDraggable$default(modifier5, bottomSheetState.getAnchoredDraggableState$material_release(), Orientation.Vertical, z, false, null, false, 56, null);
                                composerStartRestartGroup.startReplaceableGroup(750843616);
                                zChangedInstance = composerStartRestartGroup.changedInstance(function1) | composerStartRestartGroup.changed(bottomSheetState);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                                    objRememberedValue2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                                        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                        public /* synthetic */ class WhenMappings {
                                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                            static {
                                                int[] iArr = new int[BottomSheetValue.values().length];
                                                try {
                                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                                } catch (NoSuchFieldError unused) {
                                                }
                                                try {
                                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                                } catch (NoSuchFieldError unused2) {
                                                }
                                                $EnumSwitchMapping$0 = iArr;
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(IntSize intSize) {
                                            m1237invokeozmzZPI(intSize.getPackedValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke-ozmzZPI, reason: not valid java name */
                                        public final void m1237invokeozmzZPI(long j4) {
                                            BottomSheetValue bottomSheetValue;
                                            DraggableAnchors<BottomSheetValue> draggableAnchorsInvoke = function1.invoke(IntSize.m4532boximpl(j4));
                                            int i9 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState.getAnchoredDraggableState$material_release().getTargetValue().ordinal()];
                                            if (i9 == 1) {
                                                bottomSheetValue = BottomSheetValue.Collapsed;
                                            } else {
                                                if (i9 != 2) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                bottomSheetValue = BottomSheetValue.Expanded;
                                                if (!draggableAnchorsInvoke.hasAnchorFor(bottomSheetValue)) {
                                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                                }
                                            }
                                            bottomSheetState.getAnchoredDraggableState$material_release().updateAnchors(draggableAnchorsInvoke, bottomSheetValue);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                int i9 = i3 >> 9;
                                int i10 = ((i3 >> 6) & 112) | i8 | (i9 & 896) | (i9 & 7168) | ((i3 << 3) & i4);
                                composer2 = composerStartRestartGroup;
                                SurfaceKt.m1454SurfaceFjzlyU(SemanticsModifierKt.semantics$default(OnRemeasuredModifierKt.onSizeChanged(modifierAnchoredDraggable$default, (Function1) objRememberedValue2), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        if (bottomSheetState.getAnchoredDraggableState$material_release().getAnchors().getSize() > 1) {
                                            if (bottomSheetState.isCollapsed()) {
                                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                                final CoroutineScope coroutineScope2 = coroutineScope;
                                                SemanticsPropertiesKt.expand$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2.1

                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
                                                    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1, reason: invalid class name and collision with other inner class name */
                                                    public static final class C00861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ BottomSheetState $state;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        public C00861(BottomSheetState bottomSheetState, Continuation<? super C00861> continuation) {
                                                            super(2, continuation);
                                                            this.$state = bottomSheetState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @NotNull
                                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                                            return new C00861(this.$state, continuation);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @Nullable
                                                        public final Object invokeSuspend(@NotNull Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                BottomSheetState bottomSheetState = this.$state;
                                                                this.label = 1;
                                                                if (bottomSheetState.expand(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        @Nullable
                                                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                                            return ((C00861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        if (bottomSheetState2.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(BottomSheetValue.Expanded).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new C00861(bottomSheetState2, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            } else {
                                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                                final CoroutineScope coroutineScope3 = coroutineScope;
                                                SemanticsPropertiesKt.collapse$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2.2

                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$2$1", f = "BottomSheetScaffold.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
                                                    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$2$1, reason: invalid class name */
                                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ BottomSheetState $state;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        public AnonymousClass1(BottomSheetState bottomSheetState, Continuation<? super AnonymousClass1> continuation) {
                                                            super(2, continuation);
                                                            this.$state = bottomSheetState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @NotNull
                                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                                            return new AnonymousClass1(this.$state, continuation);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @Nullable
                                                        public final Object invokeSuspend(@NotNull Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                BottomSheetState bottomSheetState = this.$state;
                                                                this.label = 1;
                                                                if (bottomSheetState.collapse(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        @Nullable
                                                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        if (bottomSheetState3.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(BottomSheetValue.Collapsed).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    }
                                }, 1, null), shape2, j, j3, null, f2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1944994153, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer3, int i11) {
                                        if ((i11 & 11) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1944994153, i11, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:653)");
                                        }
                                        Function3<ColumnScope, Composer, Integer, Unit> function32 = function3;
                                        composer3.startReplaceableGroup(-483455358);
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        composer3.startReplaceableGroup(-1323940314);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer3);
                                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                                        composer3.startReplaceableGroup(2058660585);
                                        function32.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endReplaceableGroup();
                                        composer3.endNode();
                                        composer3.endReplaceableGroup();
                                        composer3.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, i10, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = modifier5;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier3 = modifier;
                                composer2 = composerStartRestartGroup;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(@Nullable Composer composer3, int i11) {
                                        BottomSheetScaffoldKt.m1231BottomSheet0cLKjW4(bottomSheetState, z, function1, shape, f, j, j2, modifier3, function3, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i3 |= i7;
                        if ((191739611 & i3) == 38347922) {
                            if (i6 == 0) {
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
                            Modifier modifier52 = modifier2;
                            Modifier modifierAnchoredDraggable$default2 = AnchoredDraggableKt.anchoredDraggable$default(modifier52, bottomSheetState.getAnchoredDraggableState$material_release(), Orientation.Vertical, z, false, null, false, 56, null);
                            composerStartRestartGroup.startReplaceableGroup(750843616);
                            zChangedInstance = composerStartRestartGroup.changedInstance(function1) | composerStartRestartGroup.changed(bottomSheetState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance) {
                                objRememberedValue2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[BottomSheetValue.values().length];
                                            try {
                                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(IntSize intSize) {
                                        m1237invokeozmzZPI(intSize.getPackedValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke-ozmzZPI, reason: not valid java name */
                                    public final void m1237invokeozmzZPI(long j4) {
                                        BottomSheetValue bottomSheetValue;
                                        DraggableAnchors<BottomSheetValue> draggableAnchorsInvoke = function1.invoke(IntSize.m4532boximpl(j4));
                                        int i92 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState.getAnchoredDraggableState$material_release().getTargetValue().ordinal()];
                                        if (i92 == 1) {
                                            bottomSheetValue = BottomSheetValue.Collapsed;
                                        } else {
                                            if (i92 != 2) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bottomSheetValue = BottomSheetValue.Expanded;
                                            if (!draggableAnchorsInvoke.hasAnchorFor(bottomSheetValue)) {
                                                bottomSheetValue = BottomSheetValue.Collapsed;
                                            }
                                        }
                                        bottomSheetState.getAnchoredDraggableState$material_release().updateAnchors(draggableAnchorsInvoke, bottomSheetValue);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                composerStartRestartGroup.endReplaceableGroup();
                                int i92 = i3 >> 9;
                                int i102 = ((i3 >> 6) & 112) | i8 | (i92 & 896) | (i92 & 7168) | ((i3 << 3) & i4);
                                composer2 = composerStartRestartGroup;
                                SurfaceKt.m1454SurfaceFjzlyU(SemanticsModifierKt.semantics$default(OnRemeasuredModifierKt.onSizeChanged(modifierAnchoredDraggable$default2, (Function1) objRememberedValue2), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        if (bottomSheetState.getAnchoredDraggableState$material_release().getAnchors().getSize() > 1) {
                                            if (bottomSheetState.isCollapsed()) {
                                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                                final CoroutineScope coroutineScope22 = coroutineScope2;
                                                SemanticsPropertiesKt.expand$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2.1

                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
                                                    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1, reason: invalid class name and collision with other inner class name */
                                                    public static final class C00861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ BottomSheetState $state;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        public C00861(BottomSheetState bottomSheetState, Continuation<? super C00861> continuation) {
                                                            super(2, continuation);
                                                            this.$state = bottomSheetState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @NotNull
                                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                                            return new C00861(this.$state, continuation);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @Nullable
                                                        public final Object invokeSuspend(@NotNull Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                BottomSheetState bottomSheetState = this.$state;
                                                                this.label = 1;
                                                                if (bottomSheetState.expand(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        @Nullable
                                                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                                            return ((C00861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        if (bottomSheetState2.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(BottomSheetValue.Expanded).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope22, null, null, new C00861(bottomSheetState2, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            } else {
                                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                                SemanticsPropertiesKt.collapse$default(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2.2

                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                                                    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$2$1", f = "BottomSheetScaffold.kt", i = {}, l = {643}, m = "invokeSuspend", n = {}, s = {})
                                                    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$2$1, reason: invalid class name */
                                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ BottomSheetState $state;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        public AnonymousClass1(BottomSheetState bottomSheetState, Continuation<? super AnonymousClass1> continuation) {
                                                            super(2, continuation);
                                                            this.$state = bottomSheetState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @NotNull
                                                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                                            return new AnonymousClass1(this.$state, continuation);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        @Nullable
                                                        public final Object invokeSuspend(@NotNull Object obj) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            int i = this.label;
                                                            if (i == 0) {
                                                                ResultKt.throwOnFailure(obj);
                                                                BottomSheetState bottomSheetState = this.$state;
                                                                this.label = 1;
                                                                if (bottomSheetState.collapse(this) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                            } else {
                                                                if (i != 1) {
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                }
                                                                ResultKt.throwOnFailure(obj);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        @Nullable
                                                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final Boolean invoke() {
                                                        if (bottomSheetState3.getAnchoredDraggableState$material_release().getConfirmValueChange$material_release().invoke(BottomSheetValue.Collapsed).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            }
                                        }
                                    }
                                }, 1, null), shape2, j, j3, null, f2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1944994153, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer3, int i11) {
                                        if ((i11 & 11) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1944994153, i11, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:653)");
                                        }
                                        Function3<ColumnScope, Composer, Integer, Unit> function32 = function3;
                                        composer3.startReplaceableGroup(-483455358);
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                        composer3.startReplaceableGroup(-1323940314);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion3.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
                                        if (composer3.getApplier() == null) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        composer3.startReusableNode();
                                        if (composer3.getInserting()) {
                                            composer3.createNode(constructor);
                                        } else {
                                            composer3.useNode();
                                        }
                                        Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer3);
                                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                                        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                                        composer3.startReplaceableGroup(2058660585);
                                        function32.invoke(ColumnScopeInstance.INSTANCE, composer3, 6);
                                        composer3.endReplaceableGroup();
                                        composer3.endNode();
                                        composer3.endReplaceableGroup();
                                        composer3.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, i102, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier3 = modifier52;
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i5 = 1572864;
                    j3 = j2;
                    int i82 = i5;
                    i6 = i2 & 128;
                    if (i6 != 0) {
                    }
                    if ((i2 & 256) == 0) {
                    }
                    i3 |= i7;
                    if ((191739611 & i3) == 38347922) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                f2 = f;
                if ((i2 & 32) == 0) {
                }
                if ((i2 & 64) == 0) {
                }
                i5 = 1572864;
                j3 = j2;
                int i822 = i5;
                i6 = i2 & 128;
                if (i6 != 0) {
                }
                if ((i2 & 256) == 0) {
                }
                i3 |= i7;
                if ((191739611 & i3) == 38347922) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            shape2 = shape;
            if ((i2 & 16) != 0) {
            }
            f2 = f;
            if ((i2 & 32) == 0) {
            }
            if ((i2 & 64) == 0) {
            }
            i5 = 1572864;
            j3 = j2;
            int i8222 = i5;
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            if ((i2 & 256) == 0) {
            }
            i3 |= i7;
            if ((191739611 & i3) == 38347922) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        if ((i2 & 4) == 0) {
        }
        if ((i2 & 8) == 0) {
        }
        shape2 = shape;
        if ((i2 & 16) != 0) {
        }
        f2 = f;
        if ((i2 & 32) == 0) {
        }
        if ((i2 & 64) == 0) {
        }
        i5 = 1572864;
        j3 = j2;
        int i82222 = i5;
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        if ((i2 & 256) == 0) {
        }
        i3 |= i7;
        if ((191739611 & i3) == 38347922) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @Composable
    @ExperimentalMaterialApi
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][_]]")
    /* renamed from: BottomSheetScaffold-HnlDQGw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1232BottomSheetScaffoldHnlDQGw(@NotNull final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, @Nullable Modifier modifier, @Nullable BottomSheetScaffoldState bottomSheetScaffoldState, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function32, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, int i, boolean z, @Nullable Shape shape, float f, long j, long j2, float f2, long j3, long j4, @NotNull final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function33, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        final BottomSheetScaffoldState bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
        int i6;
        int i7;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3M1301getLambda1$material_release;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function23;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        long jM1293contentColorForek8zF_U;
        int i15;
        int i16;
        int iM1352getEnd5ygKITE;
        Shape large;
        float fM1229getSheetElevationD9Ej5fM;
        boolean z3;
        long jM1279getSurface0d7_KjU;
        float f3;
        int i17;
        long jM1268getBackground0d7_KjU;
        int i18;
        long jM1293contentColorForek8zF_U2;
        long j5;
        long j6;
        long j7;
        Function2<? super Composer, ? super Integer, Unit> function24;
        float f4;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final Density density;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer2;
        final boolean z4;
        final float f5;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final BottomSheetScaffoldState bottomSheetScaffoldState2;
        final long j8;
        final long j9;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function34;
        final int i19;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Shape shape2;
        final float f6;
        final long j10;
        final Modifier modifier3;
        final long j11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-423121424);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i20 = i4 & 2;
        if (i20 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 896) != 0) {
                if ((i4 & 4) == 0) {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState;
                    int i21 = composerStartRestartGroup.changed(bottomSheetScaffoldStateRememberBottomSheetScaffoldState) ? 256 : 128;
                    i5 |= i21;
                } else {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState;
                }
                i5 |= i21;
            } else {
                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState;
            }
            i6 = i4 & 8;
            int i22 = 1024;
            if (i6 == 0) {
                i5 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & 7168) == 0) {
                    i5 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                int i23 = 8192;
                if (i7 != 0) {
                    i5 |= 24576;
                    function3M1301getLambda1$material_release = function32;
                } else {
                    function3M1301getLambda1$material_release = function32;
                    if ((i2 & 57344) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function3M1301getLambda1$material_release) ? 16384 : 8192;
                    }
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function23 = function22;
                } else {
                    function23 = function22;
                    if ((i2 & 458752) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
                    }
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                    i10 = i;
                } else {
                    i10 = i;
                    if ((i2 & 3670016) == 0) {
                        i5 |= composerStartRestartGroup.changed(i10) ? 1048576 : 524288;
                    }
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i2 & 29360128) == 0) {
                        i5 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
                    }
                }
                if ((i2 & 234881024) == 0) {
                    i5 |= ((i4 & 256) == 0 && composerStartRestartGroup.changed(shape)) ? 67108864 : 33554432;
                }
                i12 = i4 & 512;
                if (i12 != 0) {
                    i5 |= 805306368;
                } else {
                    if ((i2 & 1879048192) == 0) {
                        i13 = i12;
                        i5 |= composerStartRestartGroup.changed(f) ? 536870912 : 268435456;
                    }
                    if ((i3 & 14) != 0) {
                        i14 = i3 | (((i4 & 1024) == 0 && composerStartRestartGroup.changed(j)) ? 4 : 2);
                    } else {
                        i14 = i3;
                    }
                    if ((i3 & 112) != 0) {
                        jM1293contentColorForek8zF_U = j2;
                        i14 |= ((i4 & 2048) == 0 && composerStartRestartGroup.changed(jM1293contentColorForek8zF_U)) ? 32 : 16;
                    } else {
                        jM1293contentColorForek8zF_U = j2;
                    }
                    i15 = i4 & 4096;
                    if (i15 != 0) {
                        i16 = i14;
                        if ((i3 & 896) == 0) {
                            i16 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
                        }
                        if ((i3 & 7168) == 0) {
                            if ((i4 & 8192) == 0 && composerStartRestartGroup.changed(j3)) {
                                i22 = 2048;
                            }
                            i16 |= i22;
                        }
                        if ((i3 & 57344) == 0) {
                            if ((i4 & 16384) == 0 && composerStartRestartGroup.changed(j4)) {
                                i23 = 16384;
                            }
                            i16 |= i23;
                        }
                        if ((i4 & 32768) != 0) {
                            i16 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i3 & 458752) == 0) {
                            i16 |= composerStartRestartGroup.changedInstance(function33) ? 131072 : 65536;
                        }
                        if ((1533916891 & i5) == 306783378 && (i16 & 374491) == 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            shape2 = shape;
                            j10 = j3;
                            j9 = j4;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            bottomSheetScaffoldState2 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                            z4 = z2;
                            function26 = function2;
                            f5 = f2;
                            j8 = jM1293contentColorForek8zF_U;
                            function34 = function3M1301getLambda1$material_release;
                            function27 = function23;
                            i19 = i10;
                            f6 = f;
                            j11 = j;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                }
                                Function2<? super Composer, ? super Integer, Unit> function28 = i6 == 0 ? null : function2;
                                if (i7 != 0) {
                                    function3M1301getLambda1$material_release = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m1301getLambda1$material_release();
                                }
                                if (i8 != 0) {
                                    function23 = null;
                                }
                                iM1352getEnd5ygKITE = i9 == 0 ? FabPosition.INSTANCE.m1352getEnd5ygKITE() : i10;
                                if (i11 != 0) {
                                    z2 = true;
                                }
                                if ((i4 & 256) == 0) {
                                    large = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getLarge();
                                    i5 &= -234881025;
                                } else {
                                    large = shape;
                                }
                                fM1229getSheetElevationD9Ej5fM = i13 == 0 ? BottomSheetScaffoldDefaults.INSTANCE.m1229getSheetElevationD9Ej5fM() : f;
                                if ((i4 & 1024) == 0) {
                                    i16 &= -15;
                                    z3 = z2;
                                    jM1279getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1279getSurface0d7_KjU();
                                } else {
                                    z3 = z2;
                                    jM1279getSurface0d7_KjU = j;
                                }
                                if ((i4 & 2048) != 0) {
                                    jM1293contentColorForek8zF_U = ColorsKt.m1293contentColorForek8zF_U(jM1279getSurface0d7_KjU, composerStartRestartGroup, i16 & 14);
                                    i16 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                }
                                int i24 = i16;
                                float fM1230getSheetPeekHeightD9Ej5fM = i15 == 0 ? BottomSheetScaffoldDefaults.INSTANCE.m1230getSheetPeekHeightD9Ej5fM() : f2;
                                Function2<? super Composer, ? super Integer, Unit> function29 = function28;
                                if ((i4 & 8192) == 0) {
                                    f3 = fM1230getSheetPeekHeightD9Ej5fM;
                                    i17 = i24 & (-7169);
                                    jM1268getBackground0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1268getBackground0d7_KjU();
                                } else {
                                    f3 = fM1230getSheetPeekHeightD9Ej5fM;
                                    i17 = i24;
                                    jM1268getBackground0d7_KjU = j3;
                                }
                                int i25 = i17;
                                if ((i4 & 16384) == 0) {
                                    i18 = i25 & (-57345);
                                    j5 = jM1268getBackground0d7_KjU;
                                    jM1293contentColorForek8zF_U2 = ColorsKt.m1293contentColorForek8zF_U(jM1268getBackground0d7_KjU, composerStartRestartGroup, (i25 >> 9) & 14);
                                    function24 = function29;
                                    f4 = f3;
                                    j6 = jM1293contentColorForek8zF_U;
                                    j7 = jM1279getSurface0d7_KjU;
                                    z2 = z3;
                                } else {
                                    i18 = i25;
                                    jM1293contentColorForek8zF_U2 = j4;
                                    j5 = jM1268getBackground0d7_KjU;
                                    j6 = jM1293contentColorForek8zF_U;
                                    j7 = jM1279getSurface0d7_KjU;
                                    z2 = z3;
                                    function24 = function29;
                                    f4 = f3;
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                }
                                if ((i4 & 1024) != 0) {
                                    i16 &= -15;
                                }
                                if ((i4 & 2048) != 0) {
                                    i16 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                }
                                int i26 = i16;
                                if ((i4 & 8192) != 0) {
                                    i26 &= -7169;
                                }
                                if ((i4 & 16384) != 0) {
                                    i26 &= -57345;
                                }
                                fM1229getSheetElevationD9Ej5fM = f;
                                f4 = f2;
                                j5 = j3;
                                jM1293contentColorForek8zF_U2 = j4;
                                i18 = i26;
                                j6 = jM1293contentColorForek8zF_U;
                                iM1352getEnd5ygKITE = i10;
                                function24 = function2;
                                large = shape;
                                j7 = j;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                function25 = function24;
                            } else {
                                function25 = function24;
                                ComposerKt.traceEventStart(-423121424, i5, i18, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:452)");
                            }
                            density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                            composerStartRestartGroup.startReplaceableGroup(750835211);
                            zChanged = composerStartRestartGroup.changed(bottomSheetScaffoldStateRememberBottomSheetScaffoldState) | composerStartRestartGroup.changed(density);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0<Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState.getBottomSheetState().setDensity$material_release(density);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
                            final float fMo305toPx0680j_4 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f4);
                            final float f7 = f4;
                            final long j12 = j7;
                            final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function35 = function3M1301getLambda1$material_release;
                            final int i27 = iM1352getEnd5ygKITE;
                            final Function2<? super Composer, ? super Integer, Unit> function210 = function23;
                            final Shape shape3 = large;
                            final BottomSheetScaffoldState bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                            final boolean z5 = z2;
                            final float f8 = fM1229getSheetElevationD9Ej5fM;
                            final long j13 = j6;
                            Function2<? super Composer, ? super Integer, Unit> function211 = function25;
                            int i28 = i18 >> 3;
                            long j14 = j5;
                            long j15 = jM1293contentColorForek8zF_U2;
                            SurfaceKt.m1454SurfaceFjzlyU(SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null), null, j14, j15, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -131096268, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                @Composable
                                public final void invoke(@Nullable Composer composer3, int i29) {
                                    if ((i29 & 11) == 2 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-131096268, i29, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:466)");
                                    }
                                    BottomSheetState bottomSheetState = bottomSheetScaffoldState3.getBottomSheetState();
                                    Function2<Composer, Integer, Unit> function212 = function25;
                                    Function3<PaddingValues, Composer, Integer, Unit> function36 = function33;
                                    final boolean z6 = z5;
                                    final BottomSheetScaffoldState bottomSheetScaffoldState4 = bottomSheetScaffoldState3;
                                    final float f9 = f7;
                                    final float f10 = fMo305toPx0680j_4;
                                    final Shape shape4 = shape3;
                                    final float f11 = f8;
                                    final long j16 = j12;
                                    final long j17 = j13;
                                    final Function3<ColumnScope, Composer, Integer, Unit> function37 = function3;
                                    ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer3, -1900337132, true, new Function3<Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Composer composer4, Integer num2) {
                                            invoke(num.intValue(), composer4, num2.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(final int i30, @Nullable Composer composer4, int i31) {
                                            int i32;
                                            Modifier modifierNestedScroll$default;
                                            if ((i31 & 14) == 0) {
                                                i32 = i31 | (composer4.changed(i30) ? 4 : 2);
                                            } else {
                                                i32 = i31;
                                            }
                                            if ((i32 & 91) == 18 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1900337132, i32, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:470)");
                                            }
                                            composer4.startReplaceableGroup(-816851224);
                                            if (z6) {
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                AnchoredDraggableState<BottomSheetValue> anchoredDraggableState$material_release = bottomSheetScaffoldState4.getBottomSheetState().getAnchoredDraggableState$material_release();
                                                BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                                                composer4.startReplaceableGroup(1157296644);
                                                boolean zChanged2 = composer4.changed(anchoredDraggableState$material_release);
                                                Object objRememberedValue2 = composer4.rememberedValue();
                                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue2 = BottomSheetScaffoldKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(bottomSheetScaffoldState5.getBottomSheetState().getAnchoredDraggableState$material_release(), Orientation.Vertical);
                                                    composer4.updateRememberedValue(objRememberedValue2);
                                                }
                                                composer4.endReplaceableGroup();
                                                modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion, (NestedScrollConnection) objRememberedValue2, null, 2, null);
                                            } else {
                                                modifierNestedScroll$default = Modifier.INSTANCE;
                                            }
                                            composer4.endReplaceableGroup();
                                            BottomSheetState bottomSheetState2 = bottomSheetScaffoldState4.getBottomSheetState();
                                            Modifier modifierM594requiredHeightInVpY3zN4$default = SizeKt.m594requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifierNestedScroll$default, 0.0f, 1, null), f9, 0.0f, 2, null);
                                            boolean z7 = z6;
                                            composer4.startReplaceableGroup(750836511);
                                            boolean zChanged3 = composer4.changed(i30) | composer4.changed(f10);
                                            final float f12 = f10;
                                            Object objRememberedValue3 = composer4.rememberedValue();
                                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue3 = new Function1<IntSize, DraggableAnchors<BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$1$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ DraggableAnchors<BottomSheetValue> invoke(IntSize intSize) {
                                                        return m1238invokeozmzZPI(intSize.getPackedValue());
                                                    }

                                                    @NotNull
                                                    /* renamed from: invoke-ozmzZPI, reason: not valid java name */
                                                    public final DraggableAnchors<BottomSheetValue> m1238invokeozmzZPI(long j18) {
                                                        final float fM4539getHeightimpl = IntSize.m4539getHeightimpl(j18);
                                                        final int i33 = i30;
                                                        final float f13 = f12;
                                                        return AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$1$1$1.1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(DraggableAnchorsConfig<BottomSheetValue> draggableAnchorsConfig) {
                                                                invoke2(draggableAnchorsConfig);
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                            public final void invoke2(@NotNull DraggableAnchorsConfig<BottomSheetValue> draggableAnchorsConfig) {
                                                                draggableAnchorsConfig.at(BottomSheetValue.Collapsed, i33 - f13);
                                                                float f14 = fM4539getHeightimpl;
                                                                if (f14 <= 0.0f || f14 == f13) {
                                                                    return;
                                                                }
                                                                draggableAnchorsConfig.at(BottomSheetValue.Expanded, i33 - f14);
                                                            }
                                                        });
                                                    }
                                                };
                                                composer4.updateRememberedValue(objRememberedValue3);
                                            }
                                            composer4.endReplaceableGroup();
                                            BottomSheetScaffoldKt.m1231BottomSheet0cLKjW4(bottomSheetState2, z7, (Function1) objRememberedValue3, shape4, f11, j16, j17, modifierM594requiredHeightInVpY3zN4$default, function37, composer4, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    });
                                    Function2<Composer, Integer, Unit> function213 = function210;
                                    final Function3<SnackbarHostState, Composer, Integer, Unit> function38 = function35;
                                    final BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState3;
                                    ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(composer3, -1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                            invoke(composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@Nullable Composer composer4, int i30) {
                                            if ((i30 & 11) == 2 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1011922215, i30, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:505)");
                                            }
                                            function38.invoke(bottomSheetScaffoldState5.getSnackbarHostState(), composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    });
                                    float f12 = f7;
                                    int i30 = i27;
                                    composer3.startReplaceableGroup(750837492);
                                    boolean zChanged2 = composer3.changed(bottomSheetScaffoldState3);
                                    final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState3;
                                    Object objRememberedValue2 = composer3.rememberedValue();
                                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$3$1
                                            {
                                                super(0);
                                            }

                                            /* JADX WARN: Can't rename method to resolve collision */
                                            @Override // kotlin.jvm.functions.Function0
                                            @NotNull
                                            public final Float invoke() {
                                                return Float.valueOf(bottomSheetScaffoldState6.getBottomSheetState().requireOffset());
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer3.endReplaceableGroup();
                                    BottomSheetScaffoldKt.m1234BottomSheetScaffoldLayoutKCBPh4w(function212, function36, composableLambda, function213, composableLambda2, f12, i30, (Function0) objRememberedValue2, bottomSheetState, composer3, 24960);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composerStartRestartGroup, (i28 & 7168) | (i28 & 896) | 1572864, 50);
                            composer2 = composerStartRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z4 = z2;
                            f5 = f7;
                            function26 = function211;
                            bottomSheetScaffoldState2 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                            j8 = j13;
                            j9 = j15;
                            long j16 = j7;
                            function34 = function3M1301getLambda1$material_release;
                            i19 = iM1352getEnd5ygKITE;
                            function27 = function23;
                            shape2 = large;
                            f6 = fM1229getSheetElevationD9Ej5fM;
                            j10 = j14;
                            modifier3 = modifier2;
                            j11 = j16;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(@Nullable Composer composer3, int i29) {
                                    BottomSheetScaffoldKt.m1232BottomSheetScaffoldHnlDQGw(function3, modifier3, bottomSheetScaffoldState2, function26, function34, function27, i19, z4, shape2, f6, j11, j8, f5, j10, j9, function33, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i16 = i14 | RendererCapabilities.DECODER_SUPPORT_MASK;
                    if ((i3 & 7168) == 0) {
                    }
                    if ((i3 & 57344) == 0) {
                    }
                    if ((i4 & 32768) != 0) {
                    }
                    if ((1533916891 & i5) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i20 != 0) {
                            }
                            if ((i4 & 4) != 0) {
                            }
                            if (i6 == 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if ((i4 & 256) == 0) {
                            }
                            if (i13 == 0) {
                            }
                            if ((i4 & 1024) == 0) {
                            }
                            if ((i4 & 2048) != 0) {
                            }
                            int i242 = i16;
                            if (i15 == 0) {
                            }
                            Function2<? super Composer, ? super Integer, Unit> function292 = function28;
                            if ((i4 & 8192) == 0) {
                            }
                            int i252 = i17;
                            if ((i4 & 16384) == 0) {
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                            composerStartRestartGroup.startReplaceableGroup(750835211);
                            zChanged = composerStartRestartGroup.changed(bottomSheetScaffoldStateRememberBottomSheetScaffoldState) | composerStartRestartGroup.changed(density);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new Function0<Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState.getBottomSheetState().setDensity$material_release(density);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                composerStartRestartGroup.endReplaceableGroup();
                                EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
                                final float fMo305toPx0680j_42 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f4);
                                final float f72 = f4;
                                final long j122 = j7;
                                final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function352 = function3M1301getLambda1$material_release;
                                final int i272 = iM1352getEnd5ygKITE;
                                final Function2<? super Composer, ? super Integer, Unit> function2102 = function23;
                                final Shape shape32 = large;
                                final BottomSheetScaffoldState bottomSheetScaffoldState32 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                                final boolean z52 = z2;
                                final float f82 = fM1229getSheetElevationD9Ej5fM;
                                final long j132 = j6;
                                Function2<? super Composer, ? super Integer, Unit> function2112 = function25;
                                int i282 = i18 >> 3;
                                long j142 = j5;
                                long j152 = jM1293contentColorForek8zF_U2;
                                SurfaceKt.m1454SurfaceFjzlyU(SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null), null, j142, j152, null, 0.0f, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -131096268, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer3, int i29) {
                                        if ((i29 & 11) == 2 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-131096268, i29, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:466)");
                                        }
                                        BottomSheetState bottomSheetState = bottomSheetScaffoldState32.getBottomSheetState();
                                        Function2<Composer, Integer, Unit> function212 = function25;
                                        Function3<PaddingValues, Composer, Integer, Unit> function36 = function33;
                                        final boolean z6 = z52;
                                        final BottomSheetScaffoldState bottomSheetScaffoldState4 = bottomSheetScaffoldState32;
                                        final float f9 = f72;
                                        final float f10 = fMo305toPx0680j_42;
                                        final Shape shape4 = shape32;
                                        final float f11 = f82;
                                        final long j162 = j122;
                                        final long j17 = j132;
                                        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37 = function3;
                                        ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composer3, -1900337132, true, new Function3<Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Composer composer4, Integer num2) {
                                                invoke(num.intValue(), composer4, num2.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(final int i30, @Nullable Composer composer4, int i31) {
                                                int i32;
                                                Modifier modifierNestedScroll$default;
                                                if ((i31 & 14) == 0) {
                                                    i32 = i31 | (composer4.changed(i30) ? 4 : 2);
                                                } else {
                                                    i32 = i31;
                                                }
                                                if ((i32 & 91) == 18 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1900337132, i32, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:470)");
                                                }
                                                composer4.startReplaceableGroup(-816851224);
                                                if (z6) {
                                                    Modifier.Companion companion = Modifier.INSTANCE;
                                                    AnchoredDraggableState<BottomSheetValue> anchoredDraggableState$material_release = bottomSheetScaffoldState4.getBottomSheetState().getAnchoredDraggableState$material_release();
                                                    BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                                                    composer4.startReplaceableGroup(1157296644);
                                                    boolean zChanged2 = composer4.changed(anchoredDraggableState$material_release);
                                                    Object objRememberedValue2 = composer4.rememberedValue();
                                                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                        objRememberedValue2 = BottomSheetScaffoldKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(bottomSheetScaffoldState5.getBottomSheetState().getAnchoredDraggableState$material_release(), Orientation.Vertical);
                                                        composer4.updateRememberedValue(objRememberedValue2);
                                                    }
                                                    composer4.endReplaceableGroup();
                                                    modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion, (NestedScrollConnection) objRememberedValue2, null, 2, null);
                                                } else {
                                                    modifierNestedScroll$default = Modifier.INSTANCE;
                                                }
                                                composer4.endReplaceableGroup();
                                                BottomSheetState bottomSheetState2 = bottomSheetScaffoldState4.getBottomSheetState();
                                                Modifier modifierM594requiredHeightInVpY3zN4$default = SizeKt.m594requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifierNestedScroll$default, 0.0f, 1, null), f9, 0.0f, 2, null);
                                                boolean z7 = z6;
                                                composer4.startReplaceableGroup(750836511);
                                                boolean zChanged3 = composer4.changed(i30) | composer4.changed(f10);
                                                final float f12 = f10;
                                                Object objRememberedValue3 = composer4.rememberedValue();
                                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue3 = new Function1<IntSize, DraggableAnchors<BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$1$1$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ DraggableAnchors<BottomSheetValue> invoke(IntSize intSize) {
                                                            return m1238invokeozmzZPI(intSize.getPackedValue());
                                                        }

                                                        @NotNull
                                                        /* renamed from: invoke-ozmzZPI, reason: not valid java name */
                                                        public final DraggableAnchors<BottomSheetValue> m1238invokeozmzZPI(long j18) {
                                                            final float fM4539getHeightimpl = IntSize.m4539getHeightimpl(j18);
                                                            final int i33 = i30;
                                                            final float f13 = f12;
                                                            return AnchoredDraggableKt.DraggableAnchors(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$1$1$1.1
                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(DraggableAnchorsConfig<BottomSheetValue> draggableAnchorsConfig) {
                                                                    invoke2(draggableAnchorsConfig);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                                public final void invoke2(@NotNull DraggableAnchorsConfig<BottomSheetValue> draggableAnchorsConfig) {
                                                                    draggableAnchorsConfig.at(BottomSheetValue.Collapsed, i33 - f13);
                                                                    float f14 = fM4539getHeightimpl;
                                                                    if (f14 <= 0.0f || f14 == f13) {
                                                                        return;
                                                                    }
                                                                    draggableAnchorsConfig.at(BottomSheetValue.Expanded, i33 - f14);
                                                                }
                                                            });
                                                        }
                                                    };
                                                    composer4.updateRememberedValue(objRememberedValue3);
                                                }
                                                composer4.endReplaceableGroup();
                                                BottomSheetScaffoldKt.m1231BottomSheet0cLKjW4(bottomSheetState2, z7, (Function1) objRememberedValue3, shape4, f11, j162, j17, modifierM594requiredHeightInVpY3zN4$default, function37, composer4, 0, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        });
                                        Function2<Composer, Integer, Unit> function213 = function2102;
                                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function38 = function352;
                                        final BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState32;
                                        ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(composer3, -1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@Nullable Composer composer4, int i30) {
                                                if ((i30 & 11) == 2 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1011922215, i30, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:505)");
                                                }
                                                function38.invoke(bottomSheetScaffoldState5.getSnackbarHostState(), composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        });
                                        float f12 = f72;
                                        int i30 = i272;
                                        composer3.startReplaceableGroup(750837492);
                                        boolean zChanged2 = composer3.changed(bottomSheetScaffoldState32);
                                        final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState32;
                                        Object objRememberedValue2 = composer3.rememberedValue();
                                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue2 = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2$3$1
                                                {
                                                    super(0);
                                                }

                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                @NotNull
                                                public final Float invoke() {
                                                    return Float.valueOf(bottomSheetScaffoldState6.getBottomSheetState().requireOffset());
                                                }
                                            };
                                            composer3.updateRememberedValue(objRememberedValue2);
                                        }
                                        composer3.endReplaceableGroup();
                                        BottomSheetScaffoldKt.m1234BottomSheetScaffoldLayoutKCBPh4w(function212, function36, composableLambda, function213, composableLambda2, f12, i30, (Function0) objRememberedValue2, bottomSheetState, composer3, 24960);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composerStartRestartGroup, (i282 & 7168) | (i282 & 896) | 1572864, 50);
                                composer2 = composerStartRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                z4 = z2;
                                f5 = f72;
                                function26 = function2112;
                                bottomSheetScaffoldState2 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                                j8 = j132;
                                j9 = j152;
                                long j162 = j7;
                                function34 = function3M1301getLambda1$material_release;
                                i19 = iM1352getEnd5ygKITE;
                                function27 = function23;
                                shape2 = large;
                                f6 = fM1229getSheetElevationD9Ej5fM;
                                j10 = j142;
                                modifier3 = modifier2;
                                j11 = j162;
                            }
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i13 = i12;
                if ((i3 & 14) != 0) {
                }
                if ((i3 & 112) != 0) {
                }
                i15 = i4 & 4096;
                if (i15 != 0) {
                }
                if ((i3 & 7168) == 0) {
                }
                if ((i3 & 57344) == 0) {
                }
                if ((i4 & 32768) != 0) {
                }
                if ((1533916891 & i5) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i7 = i4 & 16;
            int i232 = 8192;
            if (i7 != 0) {
            }
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            i9 = i4 & 64;
            if (i9 != 0) {
            }
            i11 = i4 & 128;
            if (i11 != 0) {
            }
            if ((i2 & 234881024) == 0) {
            }
            i12 = i4 & 512;
            if (i12 != 0) {
            }
            i13 = i12;
            if ((i3 & 14) != 0) {
            }
            if ((i3 & 112) != 0) {
            }
            i15 = i4 & 4096;
            if (i15 != 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            if ((i3 & 57344) == 0) {
            }
            if ((i4 & 32768) != 0) {
            }
            if ((1533916891 & i5) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 896) != 0) {
        }
        i6 = i4 & 8;
        int i222 = 1024;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        int i2322 = 8192;
        if (i7 != 0) {
        }
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        i9 = i4 & 64;
        if (i9 != 0) {
        }
        i11 = i4 & 128;
        if (i11 != 0) {
        }
        if ((i2 & 234881024) == 0) {
        }
        i12 = i4 & 512;
        if (i12 != 0) {
        }
        i13 = i12;
        if ((i3 & 14) != 0) {
        }
        if ((i3 & 112) != 0) {
        }
        i15 = i4 & 4096;
        if (i15 != 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        if ((i3 & 57344) == 0) {
        }
        if ((i4 & 32768) != 0) {
        }
        if ((1533916891 & i5) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = BottomSheetScaffoldWithDrawerDeprecated)
    @Composable
    @ExperimentalMaterialApi
    /* renamed from: BottomSheetScaffold-bGncdBI, reason: not valid java name */
    public static final void m1233BottomSheetScaffoldbGncdBI(@NotNull final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, @Nullable final Modifier modifier, @Nullable final BottomSheetScaffoldState bottomSheetScaffoldState, @Nullable final Function2<? super Composer, ? super Integer, Unit> function2, @Nullable final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function32, @Nullable final Function2<? super Composer, ? super Integer, Unit> function22, final int i, final boolean z, @Nullable final Shape shape, final float f, long j, final long j2, final float f2, @Nullable final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33, final boolean z2, @Nullable final Shape shape2, final float f3, long j3, final long j4, final long j5, long j6, final long j7, @NotNull final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function34, @Nullable Composer composer, final int i2, final int i3, final int i4, final int i5) {
        final long j8;
        int i6;
        long j9;
        long j10;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long jM1279getSurface0d7_KjU;
        long jM1279getSurface0d7_KjU2;
        long jM1268getBackground0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(46422755);
        if ((i3 & 14) == 0) {
            j8 = j;
            i6 = i3 | (((i5 & 1024) == 0 && composerStartRestartGroup.changed(j8)) ? 4 : 2);
        } else {
            j8 = j;
            i6 = i3;
        }
        if ((i3 & 29360128) == 0) {
            j9 = j3;
            i6 |= ((i5 & 131072) == 0 && composerStartRestartGroup.changed(j9)) ? 8388608 : 4194304;
        } else {
            j9 = j3;
        }
        if ((i4 & 14) == 0) {
            j10 = j6;
            i7 = i4 | (((i5 & 1048576) == 0 && composerStartRestartGroup.changed(j10)) ? 4 : 2);
        } else {
            j10 = j6;
            i7 = i4;
        }
        int i12 = i2 & 1;
        if (i12 == 0) {
            i9 = 131072;
            if ((i6 & 20971531) == 4194306 && (i7 & 11) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j11 = j9;
                    final long j12 = j10;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@Nullable Composer composer2, int i13) {
                            BottomSheetScaffoldKt.m1233BottomSheetScaffoldbGncdBI(function3, modifier, bottomSheetScaffoldState, function2, function32, function22, i, z, shape, f, j8, j2, f2, function33, z2, shape2, f3, j11, j4, j5, j12, j7, function34, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                    return;
                }
                return;
            }
            i8 = i5;
        } else {
            i8 = i5;
            i9 = 131072;
        }
        int i13 = i2;
        composerStartRestartGroup.startDefaults();
        if (i12 == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
            if ((2 & i8) != 0) {
                Modifier.Companion companion = Modifier.INSTANCE;
            }
            if ((i8 & 4) != 0) {
                i10 = -1879048193;
                rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                i13 &= -897;
            } else {
                i10 = -1879048193;
            }
            if ((i8 & 16) != 0) {
                ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m1302getLambda2$material_release();
            }
            if ((i8 & 64) != 0) {
                FabPosition.INSTANCE.m1352getEnd5ygKITE();
            }
            if ((i8 & 256) != 0) {
                MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getLarge();
                i13 &= -234881025;
            }
            if ((i8 & 512) != 0) {
                BottomSheetScaffoldDefaults.INSTANCE.m1229getSheetElevationD9Ej5fM();
            }
            if ((i8 & 1024) != 0) {
                i11 = i6 & (-15);
                jM1279getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1279getSurface0d7_KjU();
            } else {
                i11 = i6;
                jM1279getSurface0d7_KjU = j;
            }
            if ((i8 & 2048) != 0) {
                ColorsKt.m1293contentColorForek8zF_U(jM1279getSurface0d7_KjU, composerStartRestartGroup, i11 & 14);
                i11 &= ErrorInfo.OC_OPTION_ERROR_DIR;
            }
            if ((i8 & 4096) != 0) {
                BottomSheetScaffoldDefaults.INSTANCE.m1230getSheetPeekHeightD9Ej5fM();
            }
            if ((i8 & 32768) != 0) {
                MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getLarge();
                i11 &= -458753;
            }
            if ((65536 & i8) != 0) {
                DrawerDefaults.INSTANCE.m1321getElevationD9Ej5fM();
            }
            if ((i8 & i9) != 0) {
                jM1279getSurface0d7_KjU2 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1279getSurface0d7_KjU();
                i11 &= -29360129;
            } else {
                jM1279getSurface0d7_KjU2 = j3;
            }
            if ((i8 & 262144) != 0) {
                ColorsKt.m1293contentColorForek8zF_U(jM1279getSurface0d7_KjU2, composerStartRestartGroup, (i11 >> 21) & 14);
                i11 &= -234881025;
            }
            if ((i8 & 524288) != 0) {
                DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                i6 = i11 & i10;
            } else {
                i6 = i11;
            }
            if ((i8 & 1048576) != 0) {
                jM1268getBackground0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1268getBackground0d7_KjU();
                i7 &= -15;
            } else {
                jM1268getBackground0d7_KjU = j6;
            }
            if ((2097152 & i8) != 0) {
                ColorsKt.m1293contentColorForek8zF_U(jM1268getBackground0d7_KjU, composerStartRestartGroup, i7 & 14);
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            if ((i8 & 4) != 0) {
                i13 &= -897;
            }
            if ((i8 & 256) != 0) {
                i13 &= -234881025;
            }
            if ((i8 & 1024) != 0) {
                i6 &= -15;
            }
            if ((i8 & 2048) != 0) {
                i6 &= ErrorInfo.OC_OPTION_ERROR_DIR;
            }
            if ((i8 & 32768) != 0) {
                i6 &= -458753;
            }
            if ((i8 & i9) != 0) {
                i6 &= -29360129;
            }
            if ((i8 & 262144) != 0) {
                i6 &= -234881025;
            }
            if ((i8 & 524288) != 0) {
                i6 &= -1879048193;
            }
        }
        composerStartRestartGroup.endDefaults();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(46422755, i13, i6, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:595)");
        }
        throw new IllegalStateException(BottomSheetScaffoldWithDrawerDeprecated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][androidx.compose.ui.UiComposable][_]]")
    /* renamed from: BottomSheetScaffoldLayout-KCBPh4w, reason: not valid java name */
    public static final void m1234BottomSheetScaffoldLayoutKCBPh4w(final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function3<? super Integer, ? super Composer, ? super Integer, Unit> function32, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final float f, final int i, final Function0<Float> function0, final BottomSheetState bottomSheetState, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1621720523);
        if ((i2 & 14) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function32) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(bottomSheetState) ? 67108864 : 33554432;
        }
        if ((191739611 & i3) == 38347922 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1621720523, i3, -1, "androidx.compose.material.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:686)");
            }
            composerStartRestartGroup.startReplaceableGroup(750846060);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(function32) | composerStartRestartGroup.changedInstance(function2) | composerStartRestartGroup.changedInstance(function3) | composerStartRestartGroup.changed(f) | composerStartRestartGroup.changedInstance(function22) | composerStartRestartGroup.changedInstance(function23) | composerStartRestartGroup.changedInstance(function0) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(bottomSheetState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function24 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                        return m1239invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                    }

                    /* JADX WARN: Removed duplicated region for block: B:103:0x0253  */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x0259  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x0172  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x01b5  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x01d0 A[LOOP:4: B:74:0x01ce->B:75:0x01d0, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x01e6  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
                    /* JADX WARN: Removed duplicated region for block: B:89:0x0214  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x021b  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x0225  */
                    @NotNull
                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final MeasureResult m1239invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, long j) {
                        ArrayList arrayList;
                        int height;
                        final ArrayList arrayList2;
                        int i4;
                        int i5;
                        final ArrayList arrayList3;
                        int size;
                        int i6;
                        Object obj;
                        Placeable placeable;
                        final ArrayList arrayList4;
                        final int width;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        Object obj5;
                        int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
                        final int iM4325getMaxHeightimpl = Constraints.m4325getMaxHeightimpl(j);
                        long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot = BottomSheetScaffoldLayoutSlot.Sheet;
                        final Function3<Integer, Composer, Integer, Unit> function33 = function32;
                        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(bottomSheetScaffoldLayoutSlot, ComposableLambdaKt.composableLambdaInstance(-170696743, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$sheetPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i7) {
                                if ((i7 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-170696743, i7, -1, "androidx.compose.material.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:693)");
                                }
                                function33.invoke(Integer.valueOf(iM4325getMaxHeightimpl), composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        final ArrayList arrayList5 = new ArrayList(listSubcompose.size());
                        int size2 = listSubcompose.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            arrayList5.add(listSubcompose.get(i7).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                        }
                        Function2<Composer, Integer, Unit> function25 = function2;
                        if (function25 != null) {
                            List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(BottomSheetScaffoldLayoutSlot.TopBar, function25);
                            arrayList = new ArrayList(listSubcompose2.size());
                            int size3 = listSubcompose2.size();
                            for (int i8 = 0; i8 < size3; i8++) {
                                arrayList.add(listSubcompose2.get(i8).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList == null) {
                            height = 0;
                        } else {
                            if (arrayList.isEmpty()) {
                                obj5 = null;
                            } else {
                                obj5 = arrayList.get(0);
                                int height2 = ((Placeable) obj5).getHeight();
                                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                                if (1 <= lastIndex) {
                                    int i9 = 1;
                                    while (true) {
                                        Object obj6 = arrayList.get(i9);
                                        int height3 = ((Placeable) obj6).getHeight();
                                        if (height2 < height3) {
                                            height2 = height3;
                                            obj5 = obj6;
                                        }
                                        if (i9 == lastIndex) {
                                            break;
                                        }
                                        i9++;
                                    }
                                }
                            }
                            Placeable placeable2 = (Placeable) obj5;
                            if (placeable2 != null) {
                                height = placeable2.getHeight();
                            }
                        }
                        long jM4317copyZbe2FdA$default2 = Constraints.m4317copyZbe2FdA$default(jM4317copyZbe2FdA$default, 0, 0, 0, iM4325getMaxHeightimpl - height, 7, null);
                        BottomSheetScaffoldLayoutSlot bottomSheetScaffoldLayoutSlot2 = BottomSheetScaffoldLayoutSlot.Body;
                        final Function3<PaddingValues, Composer, Integer, Unit> function34 = function3;
                        final float f2 = f;
                        List<Measurable> listSubcompose3 = subcomposeMeasureScope.subcompose(bottomSheetScaffoldLayoutSlot2, ComposableLambdaKt.composableLambdaInstance(-389342674, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$bodyPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i10) {
                                if ((i10 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-389342674, i10, -1, "androidx.compose.material.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:704)");
                                }
                                function34.invoke(PaddingKt.m551PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, f2, 7, null), composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        ArrayList arrayList6 = new ArrayList(listSubcompose3.size());
                        int size4 = listSubcompose3.size();
                        for (int i10 = 0; i10 < size4; i10++) {
                            arrayList6.add(listSubcompose3.get(i10).mo3323measureBRTryo0(jM4317copyZbe2FdA$default2));
                        }
                        Function2<Composer, Integer, Unit> function26 = function22;
                        if (function26 != null) {
                            List<Measurable> listSubcompose4 = subcomposeMeasureScope.subcompose(BottomSheetScaffoldLayoutSlot.Fab, function26);
                            ArrayList arrayList7 = new ArrayList(listSubcompose4.size());
                            int size5 = listSubcompose4.size();
                            for (int i11 = 0; i11 < size5; i11++) {
                                arrayList7.add(listSubcompose4.get(i11).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                            }
                            arrayList2 = arrayList7;
                        } else {
                            arrayList2 = null;
                        }
                        if (arrayList2 != null) {
                            if (arrayList2.isEmpty()) {
                                i4 = iM4326getMaxWidthimpl;
                                obj4 = null;
                            } else {
                                obj4 = arrayList2.get(0);
                                int width2 = ((Placeable) obj4).getWidth();
                                int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                                if (1 <= lastIndex2) {
                                    int i12 = 1;
                                    while (true) {
                                        Object obj7 = arrayList2.get(i12);
                                        i4 = iM4326getMaxWidthimpl;
                                        int width3 = ((Placeable) obj7).getWidth();
                                        if (width2 < width3) {
                                            width2 = width3;
                                            obj4 = obj7;
                                        }
                                        if (i12 == lastIndex2) {
                                            break;
                                        }
                                        i12++;
                                        iM4326getMaxWidthimpl = i4;
                                    }
                                } else {
                                    i4 = iM4326getMaxWidthimpl;
                                }
                            }
                            Placeable placeable3 = (Placeable) obj4;
                            int width4 = placeable3 != null ? placeable3.getWidth() : 0;
                            if (arrayList2 == null) {
                                if (arrayList2.isEmpty()) {
                                    i5 = iM4325getMaxHeightimpl;
                                    obj3 = null;
                                } else {
                                    obj3 = arrayList2.get(0);
                                    int height4 = ((Placeable) obj3).getHeight();
                                    int lastIndex3 = CollectionsKt.getLastIndex(arrayList2);
                                    if (1 <= lastIndex3) {
                                        int i13 = 1;
                                        while (true) {
                                            Object obj8 = arrayList2.get(i13);
                                            i5 = iM4325getMaxHeightimpl;
                                            int height5 = ((Placeable) obj8).getHeight();
                                            if (height4 < height5) {
                                                height4 = height5;
                                                obj3 = obj8;
                                            }
                                            if (i13 == lastIndex3) {
                                                break;
                                            }
                                            i13++;
                                            iM4325getMaxHeightimpl = i5;
                                        }
                                    } else {
                                        i5 = iM4325getMaxHeightimpl;
                                    }
                                }
                                Placeable placeable4 = (Placeable) obj3;
                                final int height6 = placeable4 != null ? placeable4.getHeight() : 0;
                                List<Measurable> listSubcompose5 = subcomposeMeasureScope.subcompose(BottomSheetScaffoldLayoutSlot.Snackbar, function23);
                                arrayList3 = new ArrayList(listSubcompose5.size());
                                size = listSubcompose5.size();
                                for (i6 = 0; i6 < size; i6++) {
                                    arrayList3.add(listSubcompose5.get(i6).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                                }
                                if (arrayList3.isEmpty()) {
                                    obj = null;
                                } else {
                                    obj = arrayList3.get(0);
                                    int width5 = ((Placeable) obj).getWidth();
                                    int lastIndex4 = CollectionsKt.getLastIndex(arrayList3);
                                    if (1 <= lastIndex4) {
                                        int i14 = 1;
                                        while (true) {
                                            Object obj9 = arrayList3.get(i14);
                                            int width6 = ((Placeable) obj9).getWidth();
                                            if (width5 < width6) {
                                                obj = obj9;
                                                width5 = width6;
                                            }
                                            if (i14 == lastIndex4) {
                                                break;
                                            }
                                            i14++;
                                        }
                                    }
                                }
                                placeable = (Placeable) obj;
                                if (placeable != null) {
                                    arrayList4 = arrayList6;
                                    width = placeable.getWidth();
                                } else {
                                    arrayList4 = arrayList6;
                                    width = 0;
                                }
                                if (arrayList3.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    obj2 = arrayList3.get(0);
                                    int height7 = ((Placeable) obj2).getHeight();
                                    int lastIndex5 = CollectionsKt.getLastIndex(arrayList3);
                                    int i15 = 1;
                                    if (1 <= lastIndex5) {
                                        while (true) {
                                            Object obj10 = arrayList3.get(i15);
                                            int height8 = ((Placeable) obj10).getHeight();
                                            if (height7 < height8) {
                                                height7 = height8;
                                                obj2 = obj10;
                                            }
                                            if (i15 == lastIndex5) {
                                                break;
                                            }
                                            i15++;
                                        }
                                    }
                                }
                                Placeable placeable5 = (Placeable) obj2;
                                final int height9 = placeable5 != null ? placeable5.getHeight() : 0;
                                final Function0<Float> function02 = function0;
                                final int i16 = i;
                                final int i17 = width4;
                                final float f3 = f;
                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                final int i18 = height;
                                final ArrayList arrayList8 = arrayList;
                                final int i19 = i4;
                                final int i20 = i5;
                                return MeasureScope.layout$default(subcomposeMeasureScope, i19, i20, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1.1

                                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                    /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$1$WhenMappings */
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[BottomSheetValue.values().length];
                                            try {
                                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                        int i21;
                                        int iRoundToInt = MathKt.roundToInt(function02.invoke().floatValue());
                                        int i22 = i16;
                                        FabPosition.Companion companion = FabPosition.INSTANCE;
                                        int iMo299roundToPx0680j_4 = FabPosition.m1347equalsimpl0(i22, companion.m1353getStart5ygKITE()) ? subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : FabPosition.m1347equalsimpl0(i22, companion.m1351getCenter5ygKITE()) ? (i19 - i17) / 2 : (i19 - i17) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing);
                                        float fMo305toPx0680j_4 = subcomposeMeasureScope.mo305toPx0680j_4(f3);
                                        int i23 = height6;
                                        int iMo299roundToPx0680j_42 = fMo305toPx0680j_4 < ((float) (i23 / 2)) ? (iRoundToInt - i23) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : iRoundToInt - (i23 / 2);
                                        int i24 = (i19 - width) / 2;
                                        int i25 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState2.getCurrentValue().ordinal()];
                                        if (i25 == 1) {
                                            i21 = iMo299roundToPx0680j_42 - height9;
                                        } else {
                                            if (i25 != 2) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            i21 = i20 - height9;
                                        }
                                        int i26 = i21;
                                        List<Placeable> list = arrayList4;
                                        int i27 = i18;
                                        int size6 = list.size();
                                        for (int i28 = 0; i28 < size6; i28++) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i28), 0, i27, 0.0f, 4, null);
                                        }
                                        List<Placeable> list2 = arrayList8;
                                        if (list2 != null) {
                                            int size7 = list2.size();
                                            for (int i29 = 0; i29 < size7; i29++) {
                                                Placeable.PlacementScope.placeRelative$default(placementScope, list2.get(i29), 0, 0, 0.0f, 4, null);
                                            }
                                        }
                                        List<Placeable> list3 = arrayList5;
                                        int size8 = list3.size();
                                        for (int i30 = 0; i30 < size8; i30++) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, list3.get(i30), 0, iRoundToInt, 0.0f, 4, null);
                                        }
                                        List<Placeable> list4 = arrayList2;
                                        if (list4 != null) {
                                            int size9 = list4.size();
                                            for (int i31 = 0; i31 < size9; i31++) {
                                                Placeable.PlacementScope.placeRelative$default(placementScope, list4.get(i31), iMo299roundToPx0680j_4, iMo299roundToPx0680j_42, 0.0f, 4, null);
                                            }
                                        }
                                        List<Placeable> list5 = arrayList3;
                                        int size10 = list5.size();
                                        int i32 = 0;
                                        while (i32 < size10) {
                                            int i33 = i24;
                                            int i34 = i26;
                                            Placeable.PlacementScope.placeRelative$default(placementScope, list5.get(i32), i33, i34, 0.0f, 4, null);
                                            i32++;
                                            i26 = i34;
                                            i24 = i33;
                                        }
                                    }
                                }, 4, null);
                            }
                            i5 = iM4325getMaxHeightimpl;
                            List<Measurable> listSubcompose52 = subcomposeMeasureScope.subcompose(BottomSheetScaffoldLayoutSlot.Snackbar, function23);
                            arrayList3 = new ArrayList(listSubcompose52.size());
                            size = listSubcompose52.size();
                            while (i6 < size) {
                            }
                            if (arrayList3.isEmpty()) {
                            }
                            placeable = (Placeable) obj;
                            if (placeable != null) {
                            }
                            if (arrayList3.isEmpty()) {
                            }
                            Placeable placeable52 = (Placeable) obj2;
                            if (placeable52 != null) {
                            }
                            final Function0<Float> function022 = function0;
                            final int i162 = i;
                            final int i172 = width4;
                            final float f32 = f;
                            final BottomSheetState bottomSheetState22 = bottomSheetState;
                            final int i182 = height;
                            final List<? extends Placeable> arrayList82 = arrayList;
                            final int i192 = i4;
                            final int i202 = i5;
                            return MeasureScope.layout$default(subcomposeMeasureScope, i192, i202, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1.1

                                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                                /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$1$WhenMappings */
                                public /* synthetic */ class WhenMappings {
                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                    static {
                                        int[] iArr = new int[BottomSheetValue.values().length];
                                        try {
                                            iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        $EnumSwitchMapping$0 = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                    int i21;
                                    int iRoundToInt = MathKt.roundToInt(function022.invoke().floatValue());
                                    int i22 = i162;
                                    FabPosition.Companion companion = FabPosition.INSTANCE;
                                    int iMo299roundToPx0680j_4 = FabPosition.m1347equalsimpl0(i22, companion.m1353getStart5ygKITE()) ? subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : FabPosition.m1347equalsimpl0(i22, companion.m1351getCenter5ygKITE()) ? (i192 - i172) / 2 : (i192 - i172) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing);
                                    float fMo305toPx0680j_4 = subcomposeMeasureScope.mo305toPx0680j_4(f32);
                                    int i23 = height6;
                                    int iMo299roundToPx0680j_42 = fMo305toPx0680j_4 < ((float) (i23 / 2)) ? (iRoundToInt - i23) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : iRoundToInt - (i23 / 2);
                                    int i24 = (i192 - width) / 2;
                                    int i25 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState22.getCurrentValue().ordinal()];
                                    if (i25 == 1) {
                                        i21 = iMo299roundToPx0680j_42 - height9;
                                    } else {
                                        if (i25 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        i21 = i202 - height9;
                                    }
                                    int i26 = i21;
                                    List<Placeable> list = arrayList4;
                                    int i27 = i182;
                                    int size6 = list.size();
                                    for (int i28 = 0; i28 < size6; i28++) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i28), 0, i27, 0.0f, 4, null);
                                    }
                                    List<Placeable> list2 = arrayList82;
                                    if (list2 != null) {
                                        int size7 = list2.size();
                                        for (int i29 = 0; i29 < size7; i29++) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, list2.get(i29), 0, 0, 0.0f, 4, null);
                                        }
                                    }
                                    List<Placeable> list3 = arrayList5;
                                    int size8 = list3.size();
                                    for (int i30 = 0; i30 < size8; i30++) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, list3.get(i30), 0, iRoundToInt, 0.0f, 4, null);
                                    }
                                    List<Placeable> list4 = arrayList2;
                                    if (list4 != null) {
                                        int size9 = list4.size();
                                        for (int i31 = 0; i31 < size9; i31++) {
                                            Placeable.PlacementScope.placeRelative$default(placementScope, list4.get(i31), iMo299roundToPx0680j_4, iMo299roundToPx0680j_42, 0.0f, 4, null);
                                        }
                                    }
                                    List<Placeable> list5 = arrayList3;
                                    int size10 = list5.size();
                                    int i32 = 0;
                                    while (i32 < size10) {
                                        int i33 = i24;
                                        int i34 = i26;
                                        Placeable.PlacementScope.placeRelative$default(placementScope, list5.get(i32), i33, i34, 0.0f, 4, null);
                                        i32++;
                                        i26 = i34;
                                        i24 = i33;
                                    }
                                }
                            }, 4, null);
                        }
                        i4 = iM4326getMaxWidthimpl;
                        if (arrayList2 == null) {
                        }
                        List<Measurable> listSubcompose522 = subcomposeMeasureScope.subcompose(BottomSheetScaffoldLayoutSlot.Snackbar, function23);
                        arrayList3 = new ArrayList(listSubcompose522.size());
                        size = listSubcompose522.size();
                        while (i6 < size) {
                        }
                        if (arrayList3.isEmpty()) {
                        }
                        placeable = (Placeable) obj;
                        if (placeable != null) {
                        }
                        if (arrayList3.isEmpty()) {
                        }
                        Placeable placeable522 = (Placeable) obj2;
                        if (placeable522 != null) {
                        }
                        final Function0<Float> function0222 = function0;
                        final int i1622 = i;
                        final int i1722 = width4;
                        final float f322 = f;
                        final BottomSheetState bottomSheetState222 = bottomSheetState;
                        final int i1822 = height;
                        final List<? extends Placeable> arrayList822 = arrayList;
                        final int i1922 = i4;
                        final int i2022 = i5;
                        return MeasureScope.layout$default(subcomposeMeasureScope, i1922, i2022, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1.1

                            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                            /* renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$1$WhenMappings */
                            public /* synthetic */ class WhenMappings {
                                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    $EnumSwitchMapping$0 = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                int i21;
                                int iRoundToInt = MathKt.roundToInt(function0222.invoke().floatValue());
                                int i22 = i1622;
                                FabPosition.Companion companion = FabPosition.INSTANCE;
                                int iMo299roundToPx0680j_4 = FabPosition.m1347equalsimpl0(i22, companion.m1353getStart5ygKITE()) ? subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : FabPosition.m1347equalsimpl0(i22, companion.m1351getCenter5ygKITE()) ? (i1922 - i1722) / 2 : (i1922 - i1722) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing);
                                float fMo305toPx0680j_4 = subcomposeMeasureScope.mo305toPx0680j_4(f322);
                                int i23 = height6;
                                int iMo299roundToPx0680j_42 = fMo305toPx0680j_4 < ((float) (i23 / 2)) ? (iRoundToInt - i23) - subcomposeMeasureScope.mo299roundToPx0680j_4(BottomSheetScaffoldKt.FabSpacing) : iRoundToInt - (i23 / 2);
                                int i24 = (i1922 - width) / 2;
                                int i25 = WhenMappings.$EnumSwitchMapping$0[bottomSheetState222.getCurrentValue().ordinal()];
                                if (i25 == 1) {
                                    i21 = iMo299roundToPx0680j_42 - height9;
                                } else {
                                    if (i25 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    i21 = i2022 - height9;
                                }
                                int i26 = i21;
                                List<Placeable> list = arrayList4;
                                int i27 = i1822;
                                int size6 = list.size();
                                for (int i28 = 0; i28 < size6; i28++) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, list.get(i28), 0, i27, 0.0f, 4, null);
                                }
                                List<Placeable> list2 = arrayList822;
                                if (list2 != null) {
                                    int size7 = list2.size();
                                    for (int i29 = 0; i29 < size7; i29++) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, list2.get(i29), 0, 0, 0.0f, 4, null);
                                    }
                                }
                                List<Placeable> list3 = arrayList5;
                                int size8 = list3.size();
                                for (int i30 = 0; i30 < size8; i30++) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, list3.get(i30), 0, iRoundToInt, 0.0f, 4, null);
                                }
                                List<Placeable> list4 = arrayList2;
                                if (list4 != null) {
                                    int size9 = list4.size();
                                    for (int i31 = 0; i31 < size9; i31++) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, list4.get(i31), iMo299roundToPx0680j_4, iMo299roundToPx0680j_42, 0.0f, 4, null);
                                    }
                                }
                                List<Placeable> list5 = arrayList3;
                                int size10 = list5.size();
                                int i32 = 0;
                                while (i32 < size10) {
                                    int i33 = i24;
                                    int i34 = i26;
                                    Placeable.PlacementScope.placeRelative$default(placementScope, list5.get(i32), i33, i34, 0.0f, 4, null);
                                    i32++;
                                    i26 = i34;
                                    i24 = i33;
                                }
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function24);
                objRememberedValue = function24;
            }
            composerStartRestartGroup.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) objRememberedValue, composerStartRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i4) {
                    BottomSheetScaffoldKt.m1234BottomSheetScaffoldLayoutKCBPh4w(function2, function3, function32, function22, function23, f, i, function0, bottomSheetState, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }

    @Deprecated(message = "This constructor is deprecated. confirmStateChange has been renamed to confirmValueChange.", replaceWith = @ReplaceWith(expression = "BottomSheetScaffoldState(initialValue, animationSpec, confirmStateChange)", imports = {}))
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetState BottomSheetScaffoldState(@NotNull BottomSheetValue bottomSheetValue, @NotNull AnimationSpec<Float> animationSpec, @NotNull Function1<? super BottomSheetValue, Boolean> function1) {
        return new BottomSheetState(bottomSheetValue, animationSpec, function1);
    }

    public static /* synthetic */ BottomSheetState BottomSheetScaffoldState$default(BottomSheetValue bottomSheetValue, AnimationSpec animationSpec, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            animationSpec = AnchoredDraggableDefaults.INSTANCE.getAnimationSpec();
        }
        return BottomSheetScaffoldState(bottomSheetValue, (AnimationSpec<Float>) animationSpec, (Function1<? super BottomSheetValue, Boolean>) function1);
    }

    @Stable
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetState BottomSheetState(@NotNull BottomSheetValue bottomSheetValue, @NotNull Density density, @NotNull AnimationSpec<Float> animationSpec, @NotNull Function1<? super BottomSheetValue, Boolean> function1) {
        BottomSheetState bottomSheetState = new BottomSheetState(bottomSheetValue, animationSpec, function1);
        bottomSheetState.setDensity$material_release(density);
        return bottomSheetState;
    }

    public static /* synthetic */ BottomSheetState BottomSheetState$default(BottomSheetValue bottomSheetValue, Density density, AnimationSpec animationSpec, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            animationSpec = AnchoredDraggableDefaults.INSTANCE.getAnimationSpec();
        }
        if ((i & 8) != 0) {
            function1 = new Function1<BottomSheetValue, Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt.BottomSheetState.1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull BottomSheetValue bottomSheetValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        return BottomSheetState(bottomSheetValue, density, animationSpec, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState<?> anchoredDraggableState, Orientation orientation) {
        return new C08641(anchoredDraggableState, orientation);
    }

    @Composable
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(@Nullable BottomSheetState bottomSheetState, @Nullable SnackbarHostState snackbarHostState, @Nullable Composer composer, int i, int i2) {
        Composer composer2;
        composer.startReplaceableGroup(-1022285988);
        if ((i2 & 1) != 0) {
            composer2 = composer;
            bottomSheetState = rememberBottomSheetState(BottomSheetValue.Collapsed, null, null, composer2, 6, 6);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            composer2.startReplaceableGroup(-492369756);
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            snackbarHostState = (SnackbarHostState) objRememberedValue;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1022285988, i, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:348)");
        }
        composer2.startReplaceableGroup(511388516);
        boolean zChanged = composer2.changed(bottomSheetState) | composer2.changed(snackbarHostState);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new BottomSheetScaffoldState(bottomSheetState, snackbarHostState);
            composer2.updateRememberedValue(objRememberedValue2);
        }
        composer2.endReplaceableGroup();
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer2.endReplaceableGroup();
        return bottomSheetScaffoldState;
    }

    @Composable
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetState rememberBottomSheetState(@NotNull final BottomSheetValue bottomSheetValue, @Nullable final AnimationSpec<Float> animationSpec, @Nullable final Function1<? super BottomSheetValue, Boolean> function1, @Nullable Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1808153344);
        if ((i2 & 2) != 0) {
            animationSpec = AnchoredDraggableDefaults.INSTANCE.getAnimationSpec();
        }
        if ((i2 & 4) != 0) {
            function1 = new Function1<BottomSheetValue, Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt.rememberBottomSheetState.1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull BottomSheetValue bottomSheetValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1808153344, i, -1, "androidx.compose.material.rememberBottomSheetState (BottomSheetScaffold.kt:305)");
        }
        final Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        BottomSheetState bottomSheetState = (BottomSheetState) RememberSaveableKt.m1676rememberSaveable(new Object[]{animationSpec}, (Saver) BottomSheetState.INSTANCE.Saver(animationSpec, function1, density), (String) null, (Function0) new Function0<BottomSheetState>() { // from class: androidx.compose.material.BottomSheetScaffoldKt.rememberBottomSheetState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final BottomSheetState invoke() {
                return BottomSheetScaffoldKt.BottomSheetState(bottomSheetValue, density, animationSpec, function1);
            }
        }, composer, 72, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return bottomSheetState;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = BottomSheetScaffoldWithDrawerDeprecated)
    @ExperimentalMaterialApi
    @NotNull
    public static final BottomSheetScaffoldState BottomSheetScaffoldState(@NotNull DrawerState drawerState, @NotNull BottomSheetState bottomSheetState, @NotNull SnackbarHostState snackbarHostState) {
        throw new IllegalStateException(BottomSheetScaffoldWithDrawerDeprecated);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = BottomSheetScaffoldWithDrawerDeprecated)
    @Composable
    @ExperimentalMaterialApi
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(@Nullable DrawerState drawerState, @Nullable BottomSheetState bottomSheetState, @Nullable SnackbarHostState snackbarHostState, @Nullable Composer composer, int i, int i2) {
        Composer composer2;
        composer.startReplaceableGroup(-1353009744);
        if ((i2 & 1) != 0) {
            DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i2 & 2) != 0) {
            composer2 = composer;
            rememberBottomSheetState(BottomSheetValue.Collapsed, null, null, composer2, 6, 6);
        } else {
            composer2 = composer;
        }
        if ((i2 & 4) != 0) {
            composer2.startReplaceableGroup(-492369756);
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1353009744, i, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:388)");
        }
        throw new IllegalStateException(BottomSheetScaffoldWithDrawerDeprecated);
    }
}
