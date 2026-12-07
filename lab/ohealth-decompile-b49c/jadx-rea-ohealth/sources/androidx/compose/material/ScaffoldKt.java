package androidx.compose.material;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material.FabPosition;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.UiComposable;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¨\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0006\u0010!\u001a\u00020\"2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a§\u0002\u0010&\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\u0013\b\u0002\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\u0019\b\u0002\u0010+\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001a2\u0013\b\u0002\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010.\u001a\u00020\u00172\b\b\u0002\u0010/\u001a\u00020\t2 \b\u0002\u00100\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001d¢\u0006\u0002\b\u001a¢\u0006\u0002\b22\b\b\u0002\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00012\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u0002082\b\b\u0002\u0010;\u001a\u0002082\b\b\u0002\u0010<\u001a\u0002082\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a\u009f\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\u0013\b\u0002\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\u0019\b\u0002\u0010+\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001a2\u0013\b\u0002\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010.\u001a\u00020\u00172\b\b\u0002\u0010/\u001a\u00020\t2 \b\u0002\u00100\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001d¢\u0006\u0002\b\u001a¢\u0006\u0002\b22\b\b\u0002\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00012\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u0002082\b\b\u0002\u0010;\u001a\u0002082\b\b\u0002\u0010<\u001a\u0002082\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a¨\u0001\u0010A\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0006\u0010!\u001a\u00020\"2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0003ø\u0001\u0000¢\u0006\u0004\bB\u0010%\u001a¨\u0001\u0010C\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140\u001d¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001b2\u0006\u0010!\u001a\u00020\"2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0002\b\u001a¢\u0006\u0002\b\u001bH\u0003ø\u0001\u0000¢\u0006\u0004\bD\u0010%\u001a!\u0010E\u001a\u00020*2\b\b\u0002\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020,H\u0007¢\u0006\u0002\u0010I\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"1\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J"}, d2 = {"FabSpacing", "Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "LocalFabPlacement", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/FabPlacement;", "getLocalFabPlacement", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "<set-?>", "", "ScaffoldSubcomposeInMeasureFix", "getScaffoldSubcomposeInMeasureFix$annotations", "()V", "getScaffoldSubcomposeInMeasureFix", "()Z", "setScaffoldSubcomposeInMeasureFix", "(Z)V", "ScaffoldSubcomposeInMeasureFix$delegate", "Landroidx/compose/runtime/MutableState;", "LegacyScaffoldLayout", "", "isFabDocked", "fabPosition", "Landroidx/compose/material/FabPosition;", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", DataCollection.CONTENT, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "snackbar", "fab", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "bottomBar", "LegacyScaffoldLayout-i1QSOvI", "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Scaffold", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material/ScaffoldState;", "snackbarHost", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "isFloatingActionButtonDocked", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "drawerGesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerScrimColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Scaffold-u4IkXBM", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Scaffold-27mzLpw", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "ScaffoldLayout", "ScaffoldLayout-i1QSOvI", "ScaffoldLayoutWithMeasureFix", "ScaffoldLayoutWithMeasureFix-i1QSOvI", "rememberScaffoldState", "drawerState", "Landroidx/compose/material/DrawerState;", "snackbarHostState", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/ScaffoldState;", "material_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,818:1\n25#2:819\n25#2:826\n36#2:833\n1116#3,6:820\n1116#3,6:827\n1116#3,6:834\n1116#3,6:844\n1116#3,6:850\n154#4:840\n154#4:856\n81#5:841\n107#5,2:842\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n*L\n76#1:819\n77#1:826\n206#1:833\n76#1:820,6\n77#1:827,6\n206#1:834,6\n451#1:844,6\n629#1:850,6\n335#1:840\n815#1:856\n383#1:841\n383#1:842,2\n*E\n"})
/* loaded from: classes.dex */
public final class ScaffoldKt {

    @NotNull
    private static final MutableState ScaffoldSubcomposeInMeasureFix$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    @NotNull
    private static final ProvidableCompositionLocal<FabPlacement> LocalFabPlacement = CompositionLocalKt.staticCompositionLocalOf(new Function0<FabPlacement>() { // from class: androidx.compose.material.ScaffoldKt$LocalFabPlacement$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final FabPlacement invoke() {
            return null;
        }
    });
    private static final float FabSpacing = Dp.m4370constructorimpl(16);

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @UiComposable
    /* renamed from: LegacyScaffoldLayout-i1QSOvI, reason: not valid java name */
    public static final void m1419LegacyScaffoldLayouti1QSOvI(final boolean z, final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final WindowInsets windowInsets, final Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(141059468);
        if ((i2 & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(windowInsets) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? 8388608 : 4194304;
        }
        if ((23967451 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(141059468, i3, -1, "androidx.compose.material.LegacyScaffoldLayout (Scaffold.kt:627)");
            }
            composerStartRestartGroup.startReplaceableGroup(188877366);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(function2) | composerStartRestartGroup.changedInstance(function22) | composerStartRestartGroup.changed(windowInsets) | composerStartRestartGroup.changedInstance(function23) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changedInstance(function24) | composerStartRestartGroup.changedInstance(function3);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function25 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.ScaffoldKt$LegacyScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                        return m1427invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                    }

                    @NotNull
                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final MeasureResult m1427invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, long j) {
                        final int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
                        final int iM4325getMaxHeightimpl = Constraints.m4325getMaxHeightimpl(j);
                        final long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        final Function2<Composer, Integer, Unit> function26 = function2;
                        final Function2<Composer, Integer, Unit> function27 = function22;
                        final Function2<Composer, Integer, Unit> function28 = function23;
                        final int i4 = i;
                        final boolean z2 = z;
                        final WindowInsets windowInsets2 = windowInsets;
                        final Function2<Composer, Integer, Unit> function29 = function24;
                        final Function3<PaddingValues, Composer, Integer, Unit> function32 = function3;
                        return MeasureScope.layout$default(subcomposeMeasureScope, iM4326getMaxWidthimpl, iM4325getMaxHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ScaffoldKt$LegacyScaffoldLayout$1$1.1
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

                            /* JADX WARN: Removed duplicated region for block: B:90:0x022c  */
                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                                Object obj;
                                Object obj2;
                                final FabPlacement fabPlacement;
                                int i5;
                                Object obj3;
                                Integer numValueOf;
                                Object obj4;
                                Object obj5;
                                int iMo299roundToPx0680j_4;
                                int i6;
                                int iMo299roundToPx0680j_42;
                                List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, function26);
                                long j2 = jM4317copyZbe2FdA$default;
                                final ArrayList arrayList = new ArrayList(listSubcompose.size());
                                int size = listSubcompose.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    arrayList.add(listSubcompose.get(i7).mo3323measureBRTryo0(j2));
                                }
                                if (arrayList.isEmpty()) {
                                    obj = null;
                                } else {
                                    obj = arrayList.get(0);
                                    int height = ((Placeable) obj).getHeight();
                                    int lastIndex = CollectionsKt.getLastIndex(arrayList);
                                    if (1 <= lastIndex) {
                                        int i8 = 1;
                                        while (true) {
                                            Object obj6 = arrayList.get(i8);
                                            int height2 = ((Placeable) obj6).getHeight();
                                            if (height < height2) {
                                                obj = obj6;
                                                height = height2;
                                            }
                                            if (i8 == lastIndex) {
                                                break;
                                            } else {
                                                i8++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable = (Placeable) obj;
                                int height3 = placeable != null ? placeable.getHeight() : 0;
                                List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function27);
                                WindowInsets windowInsets3 = windowInsets2;
                                SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                long j3 = jM4317copyZbe2FdA$default;
                                ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
                                int size2 = listSubcompose2.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    arrayList2.add(listSubcompose2.get(i9).mo3323measureBRTryo0(ConstraintsKt.m4342offsetNN6EwU(j3, (-windowInsets3.getLeft(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection())) - windowInsets3.getRight(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection()), -windowInsets3.getBottom(subcomposeMeasureScope2))));
                                }
                                if (arrayList2.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    obj2 = arrayList2.get(0);
                                    int height4 = ((Placeable) obj2).getHeight();
                                    int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                                    if (1 <= lastIndex2) {
                                        int i10 = 1;
                                        while (true) {
                                            Object obj7 = arrayList2.get(i10);
                                            int height5 = ((Placeable) obj7).getHeight();
                                            if (height4 < height5) {
                                                obj2 = obj7;
                                                height4 = height5;
                                            }
                                            if (i10 == lastIndex2) {
                                                break;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable2 = (Placeable) obj2;
                                int height6 = placeable2 != null ? placeable2.getHeight() : 0;
                                List<Measurable> listSubcompose3 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function28);
                                WindowInsets windowInsets4 = windowInsets2;
                                SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope;
                                long j4 = jM4317copyZbe2FdA$default;
                                ArrayList arrayList3 = new ArrayList(listSubcompose3.size());
                                int size3 = listSubcompose3.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    arrayList3.add(listSubcompose3.get(i11).mo3323measureBRTryo0(ConstraintsKt.m4342offsetNN6EwU(j4, (-windowInsets4.getLeft(subcomposeMeasureScope3, subcomposeMeasureScope3.getLayoutDirection())) - windowInsets4.getRight(subcomposeMeasureScope3, subcomposeMeasureScope3.getLayoutDirection()), -windowInsets4.getBottom(subcomposeMeasureScope3))));
                                    i11++;
                                    listSubcompose3 = listSubcompose3;
                                    height6 = height6;
                                }
                                int i12 = height6;
                                if (arrayList3.isEmpty()) {
                                    fabPlacement = null;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        obj4 = null;
                                    } else {
                                        obj4 = arrayList3.get(0);
                                        int width = ((Placeable) obj4).getWidth();
                                        int lastIndex3 = CollectionsKt.getLastIndex(arrayList3);
                                        if (1 <= lastIndex3) {
                                            int i13 = 1;
                                            while (true) {
                                                Object obj8 = arrayList3.get(i13);
                                                int width2 = ((Placeable) obj8).getWidth();
                                                if (width < width2) {
                                                    obj4 = obj8;
                                                    width = width2;
                                                }
                                                if (i13 == lastIndex3) {
                                                    break;
                                                } else {
                                                    i13++;
                                                }
                                            }
                                        }
                                    }
                                    Placeable placeable3 = (Placeable) obj4;
                                    int width3 = placeable3 != null ? placeable3.getWidth() : 0;
                                    if (arrayList3.isEmpty()) {
                                        obj5 = null;
                                    } else {
                                        obj5 = arrayList3.get(0);
                                        int height7 = ((Placeable) obj5).getHeight();
                                        int lastIndex4 = CollectionsKt.getLastIndex(arrayList3);
                                        if (1 <= lastIndex4) {
                                            int i14 = 1;
                                            while (true) {
                                                Object obj9 = arrayList3.get(i14);
                                                int height8 = ((Placeable) obj9).getHeight();
                                                if (height7 < height8) {
                                                    obj5 = obj9;
                                                    height7 = height8;
                                                }
                                                if (i14 == lastIndex4) {
                                                    break;
                                                } else {
                                                    i14++;
                                                }
                                            }
                                        }
                                    }
                                    Placeable placeable4 = (Placeable) obj5;
                                    int height9 = placeable4 != null ? placeable4.getHeight() : 0;
                                    if (width3 != 0 && height9 != 0) {
                                        int i15 = i4;
                                        FabPosition.Companion companion = FabPosition.INSTANCE;
                                        if (!FabPosition.m1347equalsimpl0(i15, companion.m1353getStart5ygKITE())) {
                                            if (!FabPosition.m1347equalsimpl0(i15, companion.m1352getEnd5ygKITE())) {
                                                iMo299roundToPx0680j_4 = (iM4326getMaxWidthimpl - width3) / 2;
                                            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                                i6 = iM4326getMaxWidthimpl;
                                                iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                                iMo299roundToPx0680j_4 = (i6 - iMo299roundToPx0680j_42) - width3;
                                            } else {
                                                iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                            }
                                            fabPlacement = new FabPlacement(z2, iMo299roundToPx0680j_4, width3, height9);
                                        } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                            iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                            fabPlacement = new FabPlacement(z2, iMo299roundToPx0680j_4, width3, height9);
                                        } else {
                                            i6 = iM4326getMaxWidthimpl;
                                            iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                            iMo299roundToPx0680j_4 = (i6 - iMo299roundToPx0680j_42) - width3;
                                            fabPlacement = new FabPlacement(z2, iMo299roundToPx0680j_4, width3, height9);
                                        }
                                    }
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope4 = subcomposeMeasureScope;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                                final Function2<Composer, Integer, Unit> function210 = function29;
                                List<Measurable> listSubcompose4 = subcomposeMeasureScope4.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(-252607998, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bottomBarPlaceables$1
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

                                    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                    @Composable
                                    public final void invoke(@Nullable Composer composer2, int i16) {
                                        if ((i16 & 11) == 2 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-252607998, i16, -1, "androidx.compose.material.LegacyScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:714)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(ScaffoldKt.getLocalFabPlacement().provides(fabPlacement), function210, composer2, ProvidedValue.$stable);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }));
                                long j5 = jM4317copyZbe2FdA$default;
                                final ArrayList arrayList4 = new ArrayList(listSubcompose4.size());
                                int size4 = listSubcompose4.size();
                                for (int i16 = 0; i16 < size4; i16++) {
                                    arrayList4.add(listSubcompose4.get(i16).mo3323measureBRTryo0(j5));
                                }
                                if (arrayList4.isEmpty()) {
                                    i5 = 0;
                                    obj3 = null;
                                } else {
                                    i5 = 0;
                                    obj3 = arrayList4.get(0);
                                    int height10 = ((Placeable) obj3).getHeight();
                                    int lastIndex5 = CollectionsKt.getLastIndex(arrayList4);
                                    if (1 <= lastIndex5) {
                                        int i17 = height10;
                                        int i18 = 1;
                                        while (true) {
                                            Object obj10 = arrayList4.get(i18);
                                            int height11 = ((Placeable) obj10).getHeight();
                                            if (i17 < height11) {
                                                obj3 = obj10;
                                                i17 = height11;
                                            }
                                            if (i18 == lastIndex5) {
                                                break;
                                            } else {
                                                i18++;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable5 = (Placeable) obj3;
                                final Integer numValueOf2 = placeable5 != null ? Integer.valueOf(placeable5.getHeight()) : null;
                                if (fabPlacement != null) {
                                    SubcomposeMeasureScope subcomposeMeasureScope5 = subcomposeMeasureScope;
                                    numValueOf = Integer.valueOf(numValueOf2 == null ? fabPlacement.getHeight() + subcomposeMeasureScope5.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing) + windowInsets2.getBottom(subcomposeMeasureScope5) : z2 ? numValueOf2.intValue() + (fabPlacement.getHeight() / 2) : numValueOf2.intValue() + fabPlacement.getHeight() + subcomposeMeasureScope5.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing));
                                } else {
                                    numValueOf = null;
                                }
                                int iIntValue = i12 != 0 ? i12 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets2.getBottom(subcomposeMeasureScope)) : i5;
                                int i19 = iM4325getMaxHeightimpl - height3;
                                final SubcomposeMeasureScope subcomposeMeasureScope6 = subcomposeMeasureScope;
                                ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                                final WindowInsets windowInsets5 = windowInsets2;
                                final Function3<PaddingValues, Composer, Integer, Unit> function33 = function32;
                                List<Measurable> listSubcompose5 = subcomposeMeasureScope6.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(230985361, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bodyContentPlaceables$1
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
                                    public final void invoke(@Nullable Composer composer2, int i20) {
                                        Integer num;
                                        if ((i20 & 11) == 2 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(230985361, i20, -1, "androidx.compose.material.LegacyScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:748)");
                                        }
                                        PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(windowInsets5, subcomposeMeasureScope6);
                                        function33.invoke(PaddingKt.m550PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope6.getLayoutDirection()), arrayList.isEmpty() ? paddingValuesAsPaddingValues.getTop() : Dp.m4370constructorimpl(0), PaddingKt.calculateEndPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope6.getLayoutDirection()), (arrayList4.isEmpty() || (num = numValueOf2) == null) ? paddingValuesAsPaddingValues.getBottom() : subcomposeMeasureScope6.mo302toDpu2uoSUM(num.intValue())), composer2, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }));
                                long j6 = jM4317copyZbe2FdA$default;
                                ArrayList arrayList5 = new ArrayList(listSubcompose5.size());
                                int size5 = listSubcompose5.size();
                                while (i5 < size5) {
                                    long j7 = j6;
                                    arrayList5.add(listSubcompose5.get(i5).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j7, 0, 0, 0, i19, 7, null)));
                                    i5++;
                                    j6 = j7;
                                    fabPlacement = fabPlacement;
                                }
                                FabPlacement fabPlacement2 = fabPlacement;
                                int size6 = arrayList5.size();
                                int i20 = 0;
                                while (i20 < size6) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList5.get(i20), 0, height3, 0.0f, 4, null);
                                    i20++;
                                    arrayList2 = arrayList2;
                                    arrayList3 = arrayList3;
                                }
                                ArrayList arrayList6 = arrayList2;
                                ArrayList arrayList7 = arrayList3;
                                int size7 = arrayList.size();
                                for (int i21 = 0; i21 < size7; i21++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList.get(i21), 0, 0, 0.0f, 4, null);
                                }
                                int i22 = iM4325getMaxHeightimpl;
                                int size8 = arrayList6.size();
                                for (int i23 = 0; i23 < size8; i23++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList6.get(i23), 0, i22 - iIntValue, 0.0f, 4, null);
                                }
                                int i24 = iM4325getMaxHeightimpl;
                                int size9 = arrayList4.size();
                                for (int i25 = 0; i25 < size9; i25++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList4.get(i25), 0, i24 - (numValueOf2 != null ? numValueOf2.intValue() : 0), 0.0f, 4, null);
                                }
                                int i26 = iM4325getMaxHeightimpl;
                                int size10 = arrayList7.size();
                                for (int i27 = 0; i27 < size10; i27++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) arrayList7.get(i27), fabPlacement2 != null ? fabPlacement2.getLeft() : 0, i26 - (numValueOf != null ? numValueOf.intValue() : 0), 0.0f, 4, null);
                                }
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function25);
                objRememberedValue = function25;
            }
            composerStartRestartGroup.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) objRememberedValue, composerStartRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$LegacyScaffoldLayout$2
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
                    ScaffoldKt.m1419LegacyScaffoldLayouti1QSOvI(z, i, function2, function3, function22, function23, windowInsets, function24, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* renamed from: Scaffold-27mzLpw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1420Scaffold27mzLpw(@Nullable Modifier modifier, @Nullable ScaffoldState scaffoldState, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, int i, boolean z, @Nullable Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, boolean z2, @Nullable Shape shape, float f, long j, long j2, long j3, long j4, long j5, @NotNull final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function33, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        ScaffoldState scaffoldState2;
        Function2<? super Composer, ? super Integer, Unit> function2M1307getLambda5$material_release;
        int i6;
        int i7;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3M1309getLambda7$material_release;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function2M1310getLambda8$material_release;
        int i9;
        int iM1352getEnd5ygKITE;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j6;
        Shape large;
        float fM1321getElevationD9Ej5fM;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i19;
        long jM1279getSurface0d7_KjU;
        long jM1293contentColorForek8zF_U;
        int i20;
        int i21;
        long scrimColor;
        int i22;
        long jM1268getBackground0d7_KjU;
        Shape shape2;
        Modifier modifier3;
        Function2<? super Composer, ? super Integer, Unit> function25;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function34;
        ScaffoldState scaffoldState3;
        long j7;
        int i23;
        int i24;
        int i25;
        Function2<? super Composer, ? super Integer, Unit> function26;
        long j8;
        long j9;
        boolean z4;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function35;
        boolean z5;
        int i26;
        long j10;
        int i27;
        Composer composer2;
        final Modifier modifier4;
        final ScaffoldState scaffoldState4;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function36;
        final Function2<? super Composer, ? super Integer, Unit> function29;
        final int i28;
        final boolean z6;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37;
        final boolean z7;
        final Shape shape3;
        final float f2;
        final long j11;
        final long j12;
        final long j13;
        final long j14;
        final long j15;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1037492569);
        int i29 = i4 & 1;
        if (i29 != 0) {
            i5 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 14) == 0) {
            modifier2 = modifier;
            i5 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            if ((i4 & 2) == 0) {
                scaffoldState2 = scaffoldState;
                int i30 = composerStartRestartGroup.changed(scaffoldState2) ? 32 : 16;
                i5 |= i30;
            } else {
                scaffoldState2 = scaffoldState;
            }
            i5 |= i30;
        } else {
            scaffoldState2 = scaffoldState;
        }
        int i31 = i4 & 4;
        if (i31 != 0) {
            i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i2 & 896) == 0) {
                function2M1307getLambda5$material_release = function2;
                i5 |= composerStartRestartGroup.changedInstance(function2M1307getLambda5$material_release) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 == 0) {
                i5 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & 7168) == 0) {
                    i5 |= composerStartRestartGroup.changedInstance(function22) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                int i32 = 8192;
                if (i7 != 0) {
                    i5 |= 24576;
                    function3M1309getLambda7$material_release = function3;
                } else {
                    function3M1309getLambda7$material_release = function3;
                    if ((i2 & 57344) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function3M1309getLambda7$material_release) ? 16384 : 8192;
                    }
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function2M1310getLambda8$material_release = function23;
                } else {
                    function2M1310getLambda8$material_release = function23;
                    if ((i2 & 458752) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function2M1310getLambda8$material_release) ? 131072 : 65536;
                    }
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                    iM1352getEnd5ygKITE = i;
                } else {
                    iM1352getEnd5ygKITE = i;
                    if ((i2 & 3670016) == 0) {
                        i5 |= composerStartRestartGroup.changed(iM1352getEnd5ygKITE) ? 1048576 : 524288;
                    }
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i2 & 29360128) == 0) {
                        i5 |= composerStartRestartGroup.changed(z3) ? 8388608 : 4194304;
                    }
                }
                i11 = i4 & 256;
                if (i11 != 0) {
                    i5 |= 100663296;
                } else {
                    if ((i2 & 234881024) == 0) {
                        i12 = i11;
                        i5 |= composerStartRestartGroup.changedInstance(function32) ? 67108864 : 33554432;
                    }
                    i13 = i4 & 512;
                    if (i13 == 0) {
                        i5 |= 805306368;
                    } else {
                        if ((i2 & 1879048192) == 0) {
                            i14 = i13;
                            i5 |= composerStartRestartGroup.changed(z2) ? 536870912 : 268435456;
                        }
                        if ((i3 & 14) == 0) {
                            i15 = i3 | (((i4 & 1024) == 0 && composerStartRestartGroup.changed(shape)) ? 4 : 2);
                        } else {
                            i15 = i3;
                        }
                        i16 = i4 & 2048;
                        if (i16 == 0) {
                            if ((i3 & 112) == 0) {
                                i17 = i16;
                                i15 |= composerStartRestartGroup.changed(f) ? 32 : 16;
                            }
                            if ((i3 & 896) != 0) {
                                i18 = i29;
                                j6 = j;
                                i15 |= ((i4 & 4096) == 0 && composerStartRestartGroup.changed(j6)) ? 256 : 128;
                            } else {
                                i18 = i29;
                                j6 = j;
                            }
                            if ((i3 & 7168) == 0) {
                                i15 |= ((i4 & 8192) == 0 && composerStartRestartGroup.changed(j2)) ? 2048 : 1024;
                            }
                            if ((i3 & 57344) == 0) {
                                if ((i4 & 16384) == 0 && composerStartRestartGroup.changed(j3)) {
                                    i32 = 16384;
                                }
                                i15 |= i32;
                            }
                            if ((i3 & 458752) == 0) {
                                i15 |= ((i4 & 32768) == 0 && composerStartRestartGroup.changed(j4)) ? 131072 : 65536;
                            }
                            if ((i3 & 3670016) == 0) {
                                i15 |= ((i4 & 65536) == 0 && composerStartRestartGroup.changed(j5)) ? 1048576 : 524288;
                            }
                            if ((i4 & 131072) == 0) {
                                i15 |= 12582912;
                            } else if ((i3 & 29360128) == 0) {
                                i15 |= composerStartRestartGroup.changedInstance(function33) ? 8388608 : 4194304;
                            }
                            if ((1533916891 & i5) != 306783378 && (i15 & 23967451) == 4793490 && composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                f2 = f;
                                j13 = j3;
                                j14 = j4;
                                j15 = j5;
                                composer2 = composerStartRestartGroup;
                                modifier4 = modifier2;
                                scaffoldState4 = scaffoldState2;
                                i28 = iM1352getEnd5ygKITE;
                                z6 = z3;
                                function27 = function2M1307getLambda5$material_release;
                                function37 = function32;
                                shape3 = shape;
                                j12 = j2;
                                j11 = j6;
                                function36 = function3M1309getLambda7$material_release;
                                function29 = function2M1310getLambda8$material_release;
                                function28 = function22;
                                z7 = z2;
                            } else {
                                composerStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i18 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if ((i4 & 2) != 0) {
                                        ScaffoldState scaffoldStateRememberScaffoldState = rememberScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                        i5 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                        scaffoldState2 = scaffoldStateRememberScaffoldState;
                                    }
                                    if (i31 != 0) {
                                        function2M1307getLambda5$material_release = ComposableSingletons$ScaffoldKt.INSTANCE.m1307getLambda5$material_release();
                                    }
                                    Function2<? super Composer, ? super Integer, Unit> function2M1308getLambda6$material_release = i6 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m1308getLambda6$material_release() : function22;
                                    if (i7 != 0) {
                                        function3M1309getLambda7$material_release = ComposableSingletons$ScaffoldKt.INSTANCE.m1309getLambda7$material_release();
                                    }
                                    if (i8 != 0) {
                                        function2M1310getLambda8$material_release = ComposableSingletons$ScaffoldKt.INSTANCE.m1310getLambda8$material_release();
                                    }
                                    if (i9 != 0) {
                                        iM1352getEnd5ygKITE = FabPosition.INSTANCE.m1352getEnd5ygKITE();
                                    }
                                    if (i10 != 0) {
                                        z3 = false;
                                    }
                                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function38 = i12 == 0 ? null : function32;
                                    boolean z8 = i14 == 0 ? true : z2;
                                    if ((i4 & 1024) == 0) {
                                        large = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getLarge();
                                        i15 &= -15;
                                    } else {
                                        large = shape;
                                    }
                                    int i33 = i15;
                                    fM1321getElevationD9Ej5fM = i17 == 0 ? DrawerDefaults.INSTANCE.m1321getElevationD9Ej5fM() : f;
                                    if ((i4 & 4096) == 0) {
                                        function24 = function2M1308getLambda6$material_release;
                                        i19 = i33 & (-897);
                                        jM1279getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1279getSurface0d7_KjU();
                                    } else {
                                        function24 = function2M1308getLambda6$material_release;
                                        i19 = i33;
                                        jM1279getSurface0d7_KjU = j;
                                    }
                                    Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function39 = function38;
                                    if ((i4 & 8192) == 0) {
                                        jM1293contentColorForek8zF_U = ColorsKt.m1293contentColorForek8zF_U(jM1279getSurface0d7_KjU, composerStartRestartGroup, (i19 >> 6) & 14);
                                        i19 &= -7169;
                                    } else {
                                        jM1293contentColorForek8zF_U = j2;
                                    }
                                    if ((i4 & 16384) == 0) {
                                        int i34 = i19;
                                        i20 = 6;
                                        scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                        i21 = i34 & (-57345);
                                    } else {
                                        int i35 = i19;
                                        i20 = 6;
                                        i21 = i35;
                                        scrimColor = j3;
                                    }
                                    int i36 = i21;
                                    if ((i4 & 32768) == 0) {
                                        jM1268getBackground0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, i20).m1268getBackground0d7_KjU();
                                        i22 = i36 & (-458753);
                                    } else {
                                        i22 = i36;
                                        jM1268getBackground0d7_KjU = j4;
                                    }
                                    if ((i4 & 65536) == 0) {
                                        long jM1293contentColorForek8zF_U2 = ColorsKt.m1293contentColorForek8zF_U(jM1268getBackground0d7_KjU, composerStartRestartGroup, (i22 >> 15) & 14);
                                        long j16 = jM1268getBackground0d7_KjU;
                                        i24 = i22 & (-3670017);
                                        i25 = 57344;
                                        j8 = jM1293contentColorForek8zF_U;
                                        j9 = jM1279getSurface0d7_KjU;
                                        z4 = z3;
                                        z5 = z8;
                                        i26 = 458752;
                                        j10 = jM1293contentColorForek8zF_U2;
                                        j7 = j16;
                                        Function2<? super Composer, ? super Integer, Unit> function210 = function2M1307getLambda5$material_release;
                                        shape2 = large;
                                        modifier3 = modifier2;
                                        function25 = function210;
                                        ScaffoldState scaffoldState5 = scaffoldState2;
                                        function34 = function3M1309getLambda7$material_release;
                                        scaffoldState3 = scaffoldState5;
                                        function35 = function39;
                                        i23 = i5;
                                        function26 = function24;
                                        composerStartRestartGroup.endDefaults();
                                        int i37 = i25;
                                        if (ComposerKt.isTraceInProgress()) {
                                            i27 = i26;
                                        } else {
                                            i27 = i26;
                                            ComposerKt.traceEventStart(1037492569, i23, i24, "androidx.compose.material.Scaffold (Scaffold.kt:332)");
                                        }
                                        int i38 = i24 << 3;
                                        composer2 = composerStartRestartGroup;
                                        m1421Scaffoldu4IkXBM(WindowInsetsKt.m628WindowInsetsa9UjIt4$default(Dp.m4370constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null), modifier3, scaffoldState3, function25, function26, function34, function2M1310getLambda8$material_release, iM1352getEnd5ygKITE, z4, function35, z5, shape2, fM1321getElevationD9Ej5fM, j9, j8, scrimColor, j7, j10, function33, composer2, (i23 << 3) & 2147483632, ((i23 >> 27) & 14) | (i38 & 112) | (i38 & 896) | (i38 & 7168) | (i38 & i37) | (i38 & i27) | (i38 & 3670016) | (i38 & 29360128) | (i38 & 234881024), 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                        modifier4 = modifier3;
                                        scaffoldState4 = scaffoldState3;
                                        function27 = function25;
                                        function28 = function26;
                                        function36 = function34;
                                        function29 = function2M1310getLambda8$material_release;
                                        i28 = iM1352getEnd5ygKITE;
                                        z6 = z4;
                                        function37 = function35;
                                        z7 = z5;
                                        shape3 = shape2;
                                        f2 = fM1321getElevationD9Ej5fM;
                                        j11 = j9;
                                        j12 = j8;
                                        j13 = scrimColor;
                                        j14 = j7;
                                        j15 = j10;
                                    } else {
                                        Function2<? super Composer, ? super Integer, Unit> function211 = function2M1307getLambda5$material_release;
                                        shape2 = large;
                                        modifier3 = modifier2;
                                        function25 = function211;
                                        ScaffoldState scaffoldState6 = scaffoldState2;
                                        function34 = function3M1309getLambda7$material_release;
                                        scaffoldState3 = scaffoldState6;
                                        j7 = jM1268getBackground0d7_KjU;
                                        i23 = i5;
                                        i24 = i22;
                                        i25 = 57344;
                                        function26 = function24;
                                        j8 = jM1293contentColorForek8zF_U;
                                        j9 = jM1279getSurface0d7_KjU;
                                        z4 = z3;
                                        function35 = function39;
                                        z5 = z8;
                                        i26 = 458752;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i4 & 2) != 0) {
                                        i5 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                    }
                                    if ((i4 & 1024) != 0) {
                                        i15 &= -15;
                                    }
                                    i24 = i15;
                                    if ((i4 & 4096) != 0) {
                                        i24 &= -897;
                                    }
                                    if ((i4 & 8192) != 0) {
                                        i24 &= -7169;
                                    }
                                    if ((i4 & 16384) != 0) {
                                        i24 &= -57345;
                                    }
                                    if ((32768 & i4) != 0) {
                                        i24 &= -458753;
                                    }
                                    if ((i4 & 65536) != 0) {
                                        i24 &= -3670017;
                                    }
                                    ScaffoldState scaffoldState7 = scaffoldState2;
                                    function34 = function3M1309getLambda7$material_release;
                                    scaffoldState3 = scaffoldState7;
                                    function35 = function32;
                                    fM1321getElevationD9Ej5fM = f;
                                    scrimColor = j3;
                                    j7 = j4;
                                    j9 = j6;
                                    modifier3 = modifier2;
                                    i23 = i5;
                                    z4 = z3;
                                    function25 = function2M1307getLambda5$material_release;
                                    i25 = 57344;
                                    i26 = 458752;
                                    function26 = function22;
                                    z5 = z2;
                                    shape2 = shape;
                                    j8 = j2;
                                }
                                j10 = j5;
                                composerStartRestartGroup.endDefaults();
                                int i372 = i25;
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                int i382 = i24 << 3;
                                composer2 = composerStartRestartGroup;
                                m1421Scaffoldu4IkXBM(WindowInsetsKt.m628WindowInsetsa9UjIt4$default(Dp.m4370constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null), modifier3, scaffoldState3, function25, function26, function34, function2M1310getLambda8$material_release, iM1352getEnd5ygKITE, z4, function35, z5, shape2, fM1321getElevationD9Ej5fM, j9, j8, scrimColor, j7, j10, function33, composer2, (i23 << 3) & 2147483632, ((i23 >> 27) & 14) | (i382 & 112) | (i382 & 896) | (i382 & 7168) | (i382 & i372) | (i382 & i27) | (i382 & 3670016) | (i382 & 29360128) | (i382 & 234881024), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                modifier4 = modifier3;
                                scaffoldState4 = scaffoldState3;
                                function27 = function25;
                                function28 = function26;
                                function36 = function34;
                                function29 = function2M1310getLambda8$material_release;
                                i28 = iM1352getEnd5ygKITE;
                                z6 = z4;
                                function37 = function35;
                                z7 = z5;
                                shape3 = shape2;
                                f2 = fM1321getElevationD9Ej5fM;
                                j11 = j9;
                                j12 = j8;
                                j13 = scrimColor;
                                j14 = j7;
                                j15 = j10;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$3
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

                                    public final void invoke(@Nullable Composer composer3, int i39) {
                                        ScaffoldKt.m1420Scaffold27mzLpw(modifier4, scaffoldState4, function27, function28, function36, function29, i28, z6, function37, z7, shape3, f2, j11, j12, j13, j14, j15, function33, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i15 |= 48;
                        i17 = i16;
                        if ((i3 & 896) != 0) {
                        }
                        if ((i3 & 7168) == 0) {
                        }
                        if ((i3 & 57344) == 0) {
                        }
                        if ((i3 & 458752) == 0) {
                        }
                        if ((i3 & 3670016) == 0) {
                        }
                        if ((i4 & 131072) == 0) {
                        }
                        if ((1533916891 & i5) != 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i18 != 0) {
                                }
                                if ((i4 & 2) != 0) {
                                }
                                if (i31 != 0) {
                                }
                                if (i6 == 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i9 != 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i12 == 0) {
                                }
                                if (i14 == 0) {
                                }
                                if ((i4 & 1024) == 0) {
                                }
                                int i332 = i15;
                                if (i17 == 0) {
                                }
                                if ((i4 & 4096) == 0) {
                                }
                                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function392 = function38;
                                if ((i4 & 8192) == 0) {
                                }
                                if ((i4 & 16384) == 0) {
                                }
                                int i362 = i21;
                                if ((i4 & 32768) == 0) {
                                }
                                if ((i4 & 65536) == 0) {
                                }
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                        }
                    }
                    i14 = i13;
                    if ((i3 & 14) == 0) {
                    }
                    i16 = i4 & 2048;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if ((i3 & 896) != 0) {
                    }
                    if ((i3 & 7168) == 0) {
                    }
                    if ((i3 & 57344) == 0) {
                    }
                    if ((i3 & 458752) == 0) {
                    }
                    if ((i3 & 3670016) == 0) {
                    }
                    if ((i4 & 131072) == 0) {
                    }
                    if ((1533916891 & i5) != 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                    }
                }
                i12 = i11;
                i13 = i4 & 512;
                if (i13 == 0) {
                }
                i14 = i13;
                if ((i3 & 14) == 0) {
                }
                i16 = i4 & 2048;
                if (i16 == 0) {
                }
                i17 = i16;
                if ((i3 & 896) != 0) {
                }
                if ((i3 & 7168) == 0) {
                }
                if ((i3 & 57344) == 0) {
                }
                if ((i3 & 458752) == 0) {
                }
                if ((i3 & 3670016) == 0) {
                }
                if ((i4 & 131072) == 0) {
                }
                if ((1533916891 & i5) != 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i7 = i4 & 16;
            int i322 = 8192;
            if (i7 != 0) {
            }
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            i9 = i4 & 64;
            if (i9 != 0) {
            }
            i10 = i4 & 128;
            if (i10 != 0) {
            }
            i11 = i4 & 256;
            if (i11 != 0) {
            }
            i12 = i11;
            i13 = i4 & 512;
            if (i13 == 0) {
            }
            i14 = i13;
            if ((i3 & 14) == 0) {
            }
            i16 = i4 & 2048;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i3 & 896) != 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            if ((i3 & 57344) == 0) {
            }
            if ((i3 & 458752) == 0) {
            }
            if ((i3 & 3670016) == 0) {
            }
            if ((i4 & 131072) == 0) {
            }
            if ((1533916891 & i5) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        function2M1307getLambda5$material_release = function2;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        int i3222 = 8192;
        if (i7 != 0) {
        }
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        i9 = i4 & 64;
        if (i9 != 0) {
        }
        i10 = i4 & 128;
        if (i10 != 0) {
        }
        i11 = i4 & 256;
        if (i11 != 0) {
        }
        i12 = i11;
        i13 = i4 & 512;
        if (i13 == 0) {
        }
        i14 = i13;
        if ((i3 & 14) == 0) {
        }
        i16 = i4 & 2048;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i3 & 896) != 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        if ((i3 & 57344) == 0) {
        }
        if ((i3 & 458752) == 0) {
        }
        if ((i3 & 3670016) == 0) {
        }
        if ((i4 & 131072) == 0) {
        }
        if ((1533916891 & i5) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:315:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /* renamed from: Scaffold-u4IkXBM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1421Scaffoldu4IkXBM(@NotNull final WindowInsets windowInsets, @Nullable Modifier modifier, @Nullable ScaffoldState scaffoldState, @Nullable Function2<? super Composer, ? super Integer, Unit> function2, @Nullable Function2<? super Composer, ? super Integer, Unit> function22, @Nullable Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3, @Nullable Function2<? super Composer, ? super Integer, Unit> function23, int i, boolean z, @Nullable Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, boolean z2, @Nullable Shape shape, float f, long j, long j2, long j3, long j4, long j5, @NotNull final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function33, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        ScaffoldState scaffoldStateRememberScaffoldState;
        int i6;
        int i7;
        int i8;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function34;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        long j6;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3M1305getLambda3$material_release;
        Function2<? super Composer, ? super Integer, Unit> function2M1306getLambda4$material_release;
        int iM1352getEnd5ygKITE;
        boolean z3;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function35;
        boolean z4;
        Shape large;
        float fM1321getElevationD9Ej5fM;
        Shape shape2;
        int i23;
        long jM1279getSurface0d7_KjU;
        long jM1293contentColorForek8zF_U;
        int i24;
        long scrimColor;
        long jM1268getBackground0d7_KjU;
        int i25;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        long jM1293contentColorForek8zF_U2;
        int i26;
        long j7;
        Function2<? super Composer, ? super Integer, Unit> function26;
        Shape shape3;
        int i27;
        Shape shape4;
        boolean zChanged;
        Object objRememberedValue;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Composer composer2;
        Shape shape5;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        final Function2<? super Composer, ? super Integer, Unit> function29;
        final ScaffoldState scaffoldState2;
        final boolean z5;
        final float f2;
        final long j8;
        final long j9;
        final long j10;
        final long j11;
        final Shape shape6;
        final Modifier modifier3;
        final boolean z6;
        final Function2<? super Composer, ? super Integer, Unit> function210;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function36;
        final int i28;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37;
        final long j12;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1288630565);
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(windowInsets) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i29 = i4 & 2;
        if (i29 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 896) != 0) {
                if ((i4 & 4) == 0) {
                    scaffoldStateRememberScaffoldState = scaffoldState;
                    int i30 = composerStartRestartGroup.changed(scaffoldStateRememberScaffoldState) ? 256 : 128;
                    i5 |= i30;
                } else {
                    scaffoldStateRememberScaffoldState = scaffoldState;
                }
                i5 |= i30;
            } else {
                scaffoldStateRememberScaffoldState = scaffoldState;
            }
            i6 = i4 & 8;
            int i31 = 1024;
            if (i6 == 0) {
                i5 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & 7168) == 0) {
                    i5 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
                }
                i7 = i4 & 16;
                int i32 = 8192;
                if (i7 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 57344) == 0) {
                    i5 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function34 = function3;
                } else {
                    function34 = function3;
                    if ((i2 & 458752) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function34) ? 131072 : 65536;
                    }
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                    function24 = function23;
                } else {
                    function24 = function23;
                    if ((i2 & 3670016) == 0) {
                        i5 |= composerStartRestartGroup.changedInstance(function24) ? 1048576 : 524288;
                    }
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                    i11 = i;
                } else {
                    i11 = i;
                    if ((i2 & 29360128) == 0) {
                        i5 |= composerStartRestartGroup.changed(i11) ? 8388608 : 4194304;
                    }
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else {
                    if ((i2 & 234881024) == 0) {
                        i13 = i12;
                        i5 |= composerStartRestartGroup.changed(z) ? 67108864 : 33554432;
                    }
                    i14 = i4 & 512;
                    if (i14 == 0) {
                        i5 |= 805306368;
                    } else {
                        if ((i2 & 1879048192) == 0) {
                            i15 = i14;
                            i5 |= composerStartRestartGroup.changedInstance(function32) ? 536870912 : 268435456;
                        }
                        i16 = i4 & 1024;
                        if (i16 != 0) {
                            i18 = i3 | 6;
                            i17 = i16;
                        } else if ((i3 & 14) == 0) {
                            i17 = i16;
                            i18 = i3 | (composerStartRestartGroup.changed(z2) ? 4 : 2);
                        } else {
                            i17 = i16;
                            i18 = i3;
                        }
                        if ((i3 & 112) == 0) {
                            i18 |= ((i4 & 2048) == 0 && composerStartRestartGroup.changed(shape)) ? 32 : 16;
                        }
                        int i33 = i18;
                        i19 = i4 & 4096;
                        if (i19 != 0) {
                            i20 = i33 | RendererCapabilities.DECODER_SUPPORT_MASK;
                        } else {
                            i20 = i33;
                            if ((i3 & 896) == 0) {
                                i20 |= composerStartRestartGroup.changed(f) ? 256 : 128;
                            }
                            if ((i3 & 7168) != 0) {
                                if ((i4 & 8192) == 0) {
                                    i21 = i19;
                                    if (composerStartRestartGroup.changed(j)) {
                                        i31 = 2048;
                                    }
                                } else {
                                    i21 = i19;
                                }
                                i20 |= i31;
                            } else {
                                i21 = i19;
                            }
                            if ((i3 & 57344) != 0) {
                                i22 = i21;
                                if ((i4 & 16384) == 0 && composerStartRestartGroup.changed(j2)) {
                                    i32 = 16384;
                                }
                                i20 |= i32;
                            } else {
                                i22 = i21;
                            }
                            if ((i3 & 458752) == 0) {
                                i20 |= ((32768 & i4) == 0 && composerStartRestartGroup.changed(j3)) ? 131072 : 65536;
                            }
                            if ((i3 & 3670016) == 0) {
                                i20 |= ((i4 & 65536) == 0 && composerStartRestartGroup.changed(j4)) ? 1048576 : 524288;
                            }
                            if ((i3 & 29360128) != 0) {
                                j6 = j5;
                                i20 |= ((i4 & 131072) == 0 && composerStartRestartGroup.changed(j6)) ? 8388608 : 4194304;
                            } else {
                                j6 = j5;
                            }
                            if ((262144 & i4) != 0) {
                                if ((i3 & 234881024) == 0) {
                                    i20 |= composerStartRestartGroup.changedInstance(function33) ? 67108864 : 33554432;
                                }
                                if ((i5 & 1533916891) == 306783378 && (i20 & 191739611) == 38347922 && composerStartRestartGroup.getSkipping()) {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    function210 = function22;
                                    f2 = f;
                                    j8 = j2;
                                    j9 = j3;
                                    j10 = j4;
                                    composer2 = composerStartRestartGroup;
                                    j11 = j6;
                                    function36 = function34;
                                    function29 = function24;
                                    modifier3 = modifier2;
                                    scaffoldState2 = scaffoldStateRememberScaffoldState;
                                    i28 = i11;
                                    function28 = function2;
                                    z5 = z;
                                    function37 = function32;
                                    z6 = z2;
                                    shape6 = shape;
                                    j12 = j;
                                } else {
                                    composerStartRestartGroup.startDefaults();
                                    if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                        if (i29 != 0) {
                                            modifier2 = Modifier.INSTANCE;
                                        }
                                        if ((i4 & 4) != 0) {
                                            i5 &= -897;
                                            scaffoldStateRememberScaffoldState = rememberScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                        }
                                        Function2<? super Composer, ? super Integer, Unit> function2M1303getLambda1$material_release = i6 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m1303getLambda1$material_release() : function2;
                                        Function2<? super Composer, ? super Integer, Unit> function2M1304getLambda2$material_release = i7 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m1304getLambda2$material_release() : function22;
                                        function3M1305getLambda3$material_release = i8 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m1305getLambda3$material_release() : function34;
                                        function2M1306getLambda4$material_release = i9 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m1306getLambda4$material_release() : function24;
                                        iM1352getEnd5ygKITE = i10 == 0 ? FabPosition.INSTANCE.m1352getEnd5ygKITE() : i11;
                                        z3 = i13 == 0 ? false : z;
                                        function35 = i15 == 0 ? null : function32;
                                        z4 = i17 == 0 ? true : z2;
                                        Function2<? super Composer, ? super Integer, Unit> function211 = function2M1303getLambda1$material_release;
                                        Function2<? super Composer, ? super Integer, Unit> function212 = function2M1304getLambda2$material_release;
                                        if ((i4 & 2048) == 0) {
                                            large = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getLarge();
                                            i20 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                        } else {
                                            large = shape;
                                        }
                                        int i34 = i20;
                                        fM1321getElevationD9Ej5fM = i22 == 0 ? DrawerDefaults.INSTANCE.m1321getElevationD9Ej5fM() : f;
                                        if ((i4 & 8192) == 0) {
                                            shape2 = large;
                                            i23 = i5;
                                            jM1279getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m1279getSurface0d7_KjU();
                                            i34 &= -7169;
                                        } else {
                                            shape2 = large;
                                            i23 = i5;
                                            jM1279getSurface0d7_KjU = j;
                                        }
                                        if ((i4 & 16384) == 0) {
                                            jM1293contentColorForek8zF_U = ColorsKt.m1293contentColorForek8zF_U(jM1279getSurface0d7_KjU, composerStartRestartGroup, (i34 >> 9) & 14);
                                            i34 &= -57345;
                                        } else {
                                            jM1293contentColorForek8zF_U = j2;
                                        }
                                        if ((32768 & i4) == 0) {
                                            i24 = 6;
                                            scrimColor = DrawerDefaults.INSTANCE.getScrimColor(composerStartRestartGroup, 6);
                                            i34 &= -458753;
                                        } else {
                                            i24 = 6;
                                            scrimColor = j3;
                                        }
                                        if ((i4 & 65536) == 0) {
                                            i25 = i34 & (-3670017);
                                            jM1268getBackground0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, i24).m1268getBackground0d7_KjU();
                                        } else {
                                            jM1268getBackground0d7_KjU = j4;
                                            i25 = i34;
                                        }
                                        if ((i4 & 131072) == 0) {
                                            function25 = function211;
                                            i26 = i25 & (-29360129);
                                            jM1293contentColorForek8zF_U2 = ColorsKt.m1293contentColorForek8zF_U(jM1268getBackground0d7_KjU, composerStartRestartGroup, (i25 >> 18) & 14);
                                            i27 = i23;
                                            j7 = jM1268getBackground0d7_KjU;
                                            function26 = function212;
                                            shape3 = shape2;
                                        } else {
                                            function25 = function211;
                                            jM1293contentColorForek8zF_U2 = j5;
                                            i26 = i25;
                                            j7 = jM1268getBackground0d7_KjU;
                                            function26 = function212;
                                            shape3 = shape2;
                                            i27 = i23;
                                        }
                                    } else {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        if ((i4 & 4) != 0) {
                                            i5 &= -897;
                                        }
                                        if ((i4 & 2048) != 0) {
                                            i20 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                                        }
                                        int i35 = i20;
                                        if ((i4 & 8192) != 0) {
                                            i35 &= -7169;
                                        }
                                        if ((i4 & 16384) != 0) {
                                            i35 &= -57345;
                                        }
                                        if ((32768 & i4) != 0) {
                                            i35 &= -458753;
                                        }
                                        if ((i4 & 65536) != 0) {
                                            i35 &= -3670017;
                                        }
                                        if ((i4 & 131072) != 0) {
                                            i35 &= -29360129;
                                        }
                                        function26 = function22;
                                        z3 = z;
                                        z4 = z2;
                                        shape3 = shape;
                                        fM1321getElevationD9Ej5fM = f;
                                        jM1293contentColorForek8zF_U = j2;
                                        scrimColor = j3;
                                        j7 = j4;
                                        jM1293contentColorForek8zF_U2 = j6;
                                        function3M1305getLambda3$material_release = function34;
                                        function2M1306getLambda4$material_release = function24;
                                        iM1352getEnd5ygKITE = i11;
                                        function25 = function2;
                                        function35 = function32;
                                        i26 = i35;
                                        i27 = i5;
                                        jM1279getSurface0d7_KjU = j;
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    final Function2<? super Composer, ? super Integer, Unit> function213 = function26;
                                    if (ComposerKt.isTraceInProgress()) {
                                        shape4 = shape3;
                                    } else {
                                        shape4 = shape3;
                                        ComposerKt.traceEventStart(-1288630565, i27, i26, "androidx.compose.material.Scaffold (Scaffold.kt:204)");
                                    }
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    zChanged = composerStartRestartGroup.changed(windowInsets);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new MutableWindowInsets(windowInsets);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    final MutableWindowInsets mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                                    final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function38 = function3M1305getLambda3$material_release;
                                    final Function2<? super Composer, ? super Integer, Unit> function214 = function2M1306getLambda4$material_release;
                                    final int i36 = iM1352getEnd5ygKITE;
                                    final ScaffoldState scaffoldState3 = scaffoldStateRememberScaffoldState;
                                    final boolean z7 = z3;
                                    final long j13 = j7;
                                    final long j14 = jM1293contentColorForek8zF_U2;
                                    Function2<? super Composer, ? super Integer, Unit> function215 = function25;
                                    int i37 = i27;
                                    final ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, -219833176, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer3, Integer num) {
                                            invoke(modifier4, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                        @Composable
                                        public final void invoke(@NotNull Modifier modifier4, @Nullable Composer composer3, int i38) {
                                            int i39;
                                            if ((i38 & 14) == 0) {
                                                i39 = i38 | (composer3.changed(modifier4) ? 4 : 2);
                                            } else {
                                                i39 = i38;
                                            }
                                            if ((i39 & 91) == 18 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-219833176, i39, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:209)");
                                            }
                                            composer3.startReplaceableGroup(188860046);
                                            boolean zChanged2 = composer3.changed(mutableWindowInsets) | composer3.changed(windowInsets);
                                            final MutableWindowInsets mutableWindowInsets2 = mutableWindowInsets;
                                            final WindowInsets windowInsets2 = windowInsets;
                                            Object objRememberedValue2 = composer3.rememberedValue();
                                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(WindowInsets windowInsets3) {
                                                        invoke2(windowInsets3);
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                    public final void invoke2(@NotNull WindowInsets windowInsets3) {
                                                        mutableWindowInsets2.setInsets(WindowInsetsKt.exclude(windowInsets2, windowInsets3));
                                                    }
                                                };
                                                composer3.updateRememberedValue(objRememberedValue2);
                                            }
                                            composer3.endReplaceableGroup();
                                            Modifier modifierOnConsumedWindowInsetsChanged = WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier4, (Function1) objRememberedValue2);
                                            long j15 = j13;
                                            long j16 = j14;
                                            final boolean z8 = z7;
                                            final int i40 = i36;
                                            final Function2<Composer, Integer, Unit> function216 = function25;
                                            final Function3<PaddingValues, Composer, Integer, Unit> function39 = function33;
                                            final Function2<Composer, Integer, Unit> function217 = function214;
                                            final MutableWindowInsets mutableWindowInsets3 = mutableWindowInsets;
                                            final Function2<Composer, Integer, Unit> function218 = function213;
                                            final Function3<SnackbarHostState, Composer, Integer, Unit> function310 = function38;
                                            final ScaffoldState scaffoldState4 = scaffoldState3;
                                            SurfaceKt.m1454SurfaceFjzlyU(modifierOnConsumedWindowInsetsChanged, null, j15, j16, null, 0.0f, ComposableLambdaKt.composableLambda(composer3, 1772955108, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.2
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
                                                public final void invoke(@Nullable Composer composer4, int i41) {
                                                    if ((i41 & 11) == 2 && composer4.getSkipping()) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(1772955108, i41, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:218)");
                                                    }
                                                    boolean z9 = z8;
                                                    int i42 = i40;
                                                    Function2<Composer, Integer, Unit> function219 = function216;
                                                    Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                                    final Function3<SnackbarHostState, Composer, Integer, Unit> function312 = function310;
                                                    final ScaffoldState scaffoldState5 = scaffoldState4;
                                                    ScaffoldKt.m1422ScaffoldLayouti1QSOvI(z9, i42, function219, function311, ComposableLambdaKt.composableLambda(composer4, 433906483, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.2.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(2);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                            invoke(composer5, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                        @Composable
                                                        public final void invoke(@Nullable Composer composer5, int i43) {
                                                            if ((i43 & 11) == 2 && composer5.getSkipping()) {
                                                                composer5.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(433906483, i43, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:225)");
                                                            }
                                                            function312.invoke(scaffoldState5.getSnackbarHostState(), composer5, 0);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }), function217, mutableWindowInsets3, function218, composer4, 24576);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), composer3, 1572864, 50);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    });
                                    if (function35 == null) {
                                        composerStartRestartGroup.startReplaceableGroup(-1013846315);
                                        function27 = function213;
                                        int i38 = i26 << 9;
                                        Shape shape7 = shape4;
                                        DrawerKt.m1324ModalDrawerGs3lGvM(function35, modifier2, scaffoldStateRememberScaffoldState.getDrawerState(), z4, shape7, fM1321getElevationD9Ej5fM, jM1279getSurface0d7_KjU, jM1293contentColorForek8zF_U, scrimColor, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1409196448, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$1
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
                                            public final void invoke(@Nullable Composer composer3, int i39) {
                                                if ((i39 & 11) == 2 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1409196448, i39, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:244)");
                                                }
                                                composableLambda.invoke(Modifier.INSTANCE, composer3, 54);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }), composerStartRestartGroup, ((i37 >> 27) & 14) | 805306368 | (i37 & 112) | (i38 & 7168) | (i38 & 57344) | (i38 & 458752) | (i38 & 3670016) | (i38 & 29360128) | (i38 & 234881024), 0);
                                        shape5 = shape7;
                                        composer2 = composerStartRestartGroup;
                                        composer2.endReplaceableGroup();
                                    } else {
                                        function27 = function213;
                                        composer2 = composerStartRestartGroup;
                                        shape5 = shape4;
                                        composer2.startReplaceableGroup(-1013845806);
                                        composableLambda.invoke(modifier2, composer2, Integer.valueOf(((i37 >> 3) & 14) | 48));
                                        composer2.endReplaceableGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    function28 = function215;
                                    function29 = function2M1306getLambda4$material_release;
                                    scaffoldState2 = scaffoldStateRememberScaffoldState;
                                    z5 = z3;
                                    f2 = fM1321getElevationD9Ej5fM;
                                    j8 = jM1293contentColorForek8zF_U;
                                    j9 = scrimColor;
                                    j10 = j7;
                                    j11 = jM1293contentColorForek8zF_U2;
                                    shape6 = shape5;
                                    modifier3 = modifier2;
                                    z6 = z4;
                                    long j15 = jM1279getSurface0d7_KjU;
                                    function210 = function27;
                                    function36 = function3M1305getLambda3$material_release;
                                    i28 = iM1352getEnd5ygKITE;
                                    function37 = function35;
                                    j12 = j15;
                                }
                                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$2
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

                                        public final void invoke(@Nullable Composer composer3, int i39) {
                                            ScaffoldKt.m1421Scaffoldu4IkXBM(windowInsets, modifier3, scaffoldState2, function28, function210, function36, function29, i28, z5, function37, z6, shape6, f2, j12, j8, j9, j10, j11, function33, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i20 |= 100663296;
                            if ((i5 & 1533916891) == 306783378) {
                                composerStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0) {
                                    if (i29 != 0) {
                                    }
                                    if ((i4 & 4) != 0) {
                                    }
                                    if (i6 == 0) {
                                    }
                                    if (i7 == 0) {
                                    }
                                    if (i8 == 0) {
                                    }
                                    if (i9 == 0) {
                                    }
                                    if (i10 == 0) {
                                    }
                                    if (i13 == 0) {
                                    }
                                    if (i15 == 0) {
                                    }
                                    if (i17 == 0) {
                                    }
                                    Function2<? super Composer, ? super Integer, Unit> function2112 = function2M1303getLambda1$material_release;
                                    Function2<? super Composer, ? super Integer, Unit> function2122 = function2M1304getLambda2$material_release;
                                    if ((i4 & 2048) == 0) {
                                    }
                                    int i342 = i20;
                                    if (i22 == 0) {
                                    }
                                    if ((i4 & 8192) == 0) {
                                    }
                                    if ((i4 & 16384) == 0) {
                                    }
                                    if ((32768 & i4) == 0) {
                                    }
                                    if ((i4 & 65536) == 0) {
                                    }
                                    if ((i4 & 131072) == 0) {
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    final Function2<? super Composer, ? super Integer, Unit> function2132 = function26;
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    zChanged = composerStartRestartGroup.changed(windowInsets);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged) {
                                        objRememberedValue = new MutableWindowInsets(windowInsets);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                        composerStartRestartGroup.endReplaceableGroup();
                                        final MutableWindowInsets mutableWindowInsets2 = (MutableWindowInsets) objRememberedValue;
                                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function382 = function3M1305getLambda3$material_release;
                                        final Function2<? super Composer, ? super Integer, Unit> function2142 = function2M1306getLambda4$material_release;
                                        final int i362 = iM1352getEnd5ygKITE;
                                        final ScaffoldState scaffoldState32 = scaffoldStateRememberScaffoldState;
                                        final boolean z72 = z3;
                                        final long j132 = j7;
                                        final long j142 = jM1293contentColorForek8zF_U2;
                                        Function2<? super Composer, ? super Integer, Unit> function2152 = function25;
                                        int i372 = i27;
                                        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> composableLambda2 = ComposableLambdaKt.composableLambda(composerStartRestartGroup, -219833176, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(3);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer3, Integer num) {
                                                invoke(modifier4, composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                            @Composable
                                            public final void invoke(@NotNull Modifier modifier4, @Nullable Composer composer3, int i382) {
                                                int i39;
                                                if ((i382 & 14) == 0) {
                                                    i39 = i382 | (composer3.changed(modifier4) ? 4 : 2);
                                                } else {
                                                    i39 = i382;
                                                }
                                                if ((i39 & 91) == 18 && composer3.getSkipping()) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-219833176, i39, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:209)");
                                                }
                                                composer3.startReplaceableGroup(188860046);
                                                boolean zChanged2 = composer3.changed(mutableWindowInsets2) | composer3.changed(windowInsets);
                                                final MutableWindowInsets mutableWindowInsets22 = mutableWindowInsets2;
                                                final WindowInsets windowInsets2 = windowInsets;
                                                Object objRememberedValue2 = composer3.rememberedValue();
                                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                                    objRememberedValue2 = new Function1<WindowInsets, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1$1$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(WindowInsets windowInsets3) {
                                                            invoke2(windowInsets3);
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(@NotNull WindowInsets windowInsets3) {
                                                            mutableWindowInsets22.setInsets(WindowInsetsKt.exclude(windowInsets2, windowInsets3));
                                                        }
                                                    };
                                                    composer3.updateRememberedValue(objRememberedValue2);
                                                }
                                                composer3.endReplaceableGroup();
                                                Modifier modifierOnConsumedWindowInsetsChanged = WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(modifier4, (Function1) objRememberedValue2);
                                                long j152 = j132;
                                                long j16 = j142;
                                                final boolean z8 = z72;
                                                final int i40 = i362;
                                                final Function2<? super Composer, ? super Integer, Unit> function216 = function25;
                                                final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function39 = function33;
                                                final Function2<? super Composer, ? super Integer, Unit> function217 = function2142;
                                                final MutableWindowInsets mutableWindowInsets3 = mutableWindowInsets2;
                                                final Function2<? super Composer, ? super Integer, Unit> function218 = function2132;
                                                final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function310 = function382;
                                                final ScaffoldState scaffoldState4 = scaffoldState32;
                                                SurfaceKt.m1454SurfaceFjzlyU(modifierOnConsumedWindowInsetsChanged, null, j152, j16, null, 0.0f, ComposableLambdaKt.composableLambda(composer3, 1772955108, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.2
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
                                                    public final void invoke(@Nullable Composer composer4, int i41) {
                                                        if ((i41 & 11) == 2 && composer4.getSkipping()) {
                                                            composer4.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(1772955108, i41, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:218)");
                                                        }
                                                        boolean z9 = z8;
                                                        int i42 = i40;
                                                        Function2<Composer, Integer, Unit> function219 = function216;
                                                        Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function312 = function310;
                                                        final ScaffoldState scaffoldState5 = scaffoldState4;
                                                        ScaffoldKt.m1422ScaffoldLayouti1QSOvI(z9, i42, function219, function311, ComposableLambdaKt.composableLambda(composer4, 433906483, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.2.1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            /* JADX WARN: Multi-variable type inference failed */
                                                            {
                                                                super(2);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function2
                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                                invoke(composer5, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                                                            @Composable
                                                            public final void invoke(@Nullable Composer composer5, int i43) {
                                                                if ((i43 & 11) == 2 && composer5.getSkipping()) {
                                                                    composer5.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(433906483, i43, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:225)");
                                                                }
                                                                function312.invoke(scaffoldState5.getSnackbarHostState(), composer5, 0);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }), function217, mutableWindowInsets3, function218, composer4, 24576);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }), composer3, 1572864, 50);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        });
                                        if (function35 == null) {
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        function28 = function2152;
                                        function29 = function2M1306getLambda4$material_release;
                                        scaffoldState2 = scaffoldStateRememberScaffoldState;
                                        z5 = z3;
                                        f2 = fM1321getElevationD9Ej5fM;
                                        j8 = jM1293contentColorForek8zF_U;
                                        j9 = scrimColor;
                                        j10 = j7;
                                        j11 = jM1293contentColorForek8zF_U2;
                                        shape6 = shape5;
                                        modifier3 = modifier2;
                                        z6 = z4;
                                        long j152 = jM1279getSurface0d7_KjU;
                                        function210 = function27;
                                        function36 = function3M1305getLambda3$material_release;
                                        i28 = iM1352getEnd5ygKITE;
                                        function37 = function35;
                                        j12 = j152;
                                    }
                                }
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                            }
                        }
                        if ((i3 & 7168) != 0) {
                        }
                        if ((i3 & 57344) != 0) {
                        }
                        if ((i3 & 458752) == 0) {
                        }
                        if ((i3 & 3670016) == 0) {
                        }
                        if ((i3 & 29360128) != 0) {
                        }
                        if ((262144 & i4) != 0) {
                        }
                        if ((i5 & 1533916891) == 306783378) {
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                        }
                    }
                    i15 = i14;
                    i16 = i4 & 1024;
                    if (i16 != 0) {
                    }
                    if ((i3 & 112) == 0) {
                    }
                    int i332 = i18;
                    i19 = i4 & 4096;
                    if (i19 != 0) {
                    }
                    if ((i3 & 7168) != 0) {
                    }
                    if ((i3 & 57344) != 0) {
                    }
                    if ((i3 & 458752) == 0) {
                    }
                    if ((i3 & 3670016) == 0) {
                    }
                    if ((i3 & 29360128) != 0) {
                    }
                    if ((262144 & i4) != 0) {
                    }
                    if ((i5 & 1533916891) == 306783378) {
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                    }
                }
                i13 = i12;
                i14 = i4 & 512;
                if (i14 == 0) {
                }
                i15 = i14;
                i16 = i4 & 1024;
                if (i16 != 0) {
                }
                if ((i3 & 112) == 0) {
                }
                int i3322 = i18;
                i19 = i4 & 4096;
                if (i19 != 0) {
                }
                if ((i3 & 7168) != 0) {
                }
                if ((i3 & 57344) != 0) {
                }
                if ((i3 & 458752) == 0) {
                }
                if ((i3 & 3670016) == 0) {
                }
                if ((i3 & 29360128) != 0) {
                }
                if ((262144 & i4) != 0) {
                }
                if ((i5 & 1533916891) == 306783378) {
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                }
            }
            i7 = i4 & 16;
            int i322 = 8192;
            if (i7 != 0) {
            }
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            i9 = i4 & 64;
            if (i9 != 0) {
            }
            i10 = i4 & 128;
            if (i10 != 0) {
            }
            i12 = i4 & 256;
            if (i12 != 0) {
            }
            i13 = i12;
            i14 = i4 & 512;
            if (i14 == 0) {
            }
            i15 = i14;
            i16 = i4 & 1024;
            if (i16 != 0) {
            }
            if ((i3 & 112) == 0) {
            }
            int i33222 = i18;
            i19 = i4 & 4096;
            if (i19 != 0) {
            }
            if ((i3 & 7168) != 0) {
            }
            if ((i3 & 57344) != 0) {
            }
            if ((i3 & 458752) == 0) {
            }
            if ((i3 & 3670016) == 0) {
            }
            if ((i3 & 29360128) != 0) {
            }
            if ((262144 & i4) != 0) {
            }
            if ((i5 & 1533916891) == 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 896) != 0) {
        }
        i6 = i4 & 8;
        int i312 = 1024;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        int i3222 = 8192;
        if (i7 != 0) {
        }
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        i9 = i4 & 64;
        if (i9 != 0) {
        }
        i10 = i4 & 128;
        if (i10 != 0) {
        }
        i12 = i4 & 256;
        if (i12 != 0) {
        }
        i13 = i12;
        i14 = i4 & 512;
        if (i14 == 0) {
        }
        i15 = i14;
        i16 = i4 & 1024;
        if (i16 != 0) {
        }
        if ((i3 & 112) == 0) {
        }
        int i332222 = i18;
        i19 = i4 & 4096;
        if (i19 != 0) {
        }
        if ((i3 & 7168) != 0) {
        }
        if ((i3 & 57344) != 0) {
        }
        if ((i3 & 458752) == 0) {
        }
        if ((i3 & 3670016) == 0) {
        }
        if ((i3 & 29360128) != 0) {
        }
        if ((262144 & i4) != 0) {
        }
        if ((i5 & 1533916891) == 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @UiComposable
    /* renamed from: ScaffoldLayout-i1QSOvI, reason: not valid java name */
    public static final void m1422ScaffoldLayouti1QSOvI(final boolean z, final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final WindowInsets windowInsets, final Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-468424875);
        if ((i2 & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(windowInsets) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? 8388608 : 4194304;
        }
        if ((23967451 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468424875, i3, -1, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:409)");
            }
            if (getScaffoldSubcomposeInMeasureFix()) {
                composerStartRestartGroup.startReplaceableGroup(-2103098080);
                composer2 = composerStartRestartGroup;
                m1423ScaffoldLayoutWithMeasureFixi1QSOvI(z, i, function2, function3, function22, function23, windowInsets, function24, composer2, i3 & 33554430);
                composer2.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-2103097736);
                composer2 = composerStartRestartGroup;
                m1419LegacyScaffoldLayouti1QSOvI(z, i, function2, function3, function22, function23, windowInsets, function24, composer2, i3 & 33554430);
                composer2.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1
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

                public final void invoke(@Nullable Composer composer3, int i4) {
                    ScaffoldKt.m1422ScaffoldLayouti1QSOvI(z, i, function2, function3, function22, function23, windowInsets, function24, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    @UiComposable
    /* renamed from: ScaffoldLayoutWithMeasureFix-i1QSOvI, reason: not valid java name */
    public static final void m1423ScaffoldLayoutWithMeasureFixi1QSOvI(final boolean z, final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final WindowInsets windowInsets, final Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1285900760);
        if ((i2 & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(windowInsets) ? 1048576 : 524288;
        }
        if ((29360128 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? 8388608 : 4194304;
        }
        if ((23967451 & i3) == 4793490 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1285900760, i3, -1, "androidx.compose.material.ScaffoldLayoutWithMeasureFix (Scaffold.kt:449)");
            }
            composerStartRestartGroup.startReplaceableGroup(188870142);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(function2) | composerStartRestartGroup.changedInstance(function22) | composerStartRestartGroup.changed(windowInsets) | composerStartRestartGroup.changedInstance(function23) | composerStartRestartGroup.changed(i) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changedInstance(function24) | composerStartRestartGroup.changedInstance(function3);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function2<SubcomposeMeasureScope, Constraints, MeasureResult> function25 = new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                        return m1428invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                    }

                    /* JADX WARN: Removed duplicated region for block: B:93:0x0243  */
                    @NotNull
                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final MeasureResult m1428invoke0kLqBqw(@NotNull final SubcomposeMeasureScope subcomposeMeasureScope, long j) {
                        Object obj;
                        Object obj2;
                        final FabPlacement fabPlacement;
                        Object obj3;
                        final Integer numValueOf;
                        int iIntValue;
                        int iMo299roundToPx0680j_4;
                        int height;
                        Object obj4;
                        Object obj5;
                        int iMo299roundToPx0680j_42;
                        int iMo299roundToPx0680j_43;
                        int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
                        final int iM4325getMaxHeightimpl = Constraints.m4325getMaxHeightimpl(j);
                        long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, function2);
                        ArrayList arrayList = new ArrayList(listSubcompose.size());
                        int size = listSubcompose.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            arrayList.add(listSubcompose.get(i4).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                        }
                        if (arrayList.isEmpty()) {
                            obj = null;
                        } else {
                            obj = arrayList.get(0);
                            int height2 = ((Placeable) obj).getHeight();
                            int lastIndex = CollectionsKt.getLastIndex(arrayList);
                            if (1 <= lastIndex) {
                                int i5 = 1;
                                while (true) {
                                    Object obj6 = arrayList.get(i5);
                                    int height3 = ((Placeable) obj6).getHeight();
                                    if (height2 < height3) {
                                        obj = obj6;
                                        height2 = height3;
                                    }
                                    if (i5 == lastIndex) {
                                        break;
                                    }
                                    i5++;
                                }
                            }
                        }
                        Placeable placeable = (Placeable) obj;
                        final int height4 = placeable != null ? placeable.getHeight() : 0;
                        List<Measurable> listSubcompose2 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function22);
                        WindowInsets windowInsets2 = windowInsets;
                        final ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
                        int size2 = listSubcompose2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            arrayList2.add(listSubcompose2.get(i6).mo3323measureBRTryo0(ConstraintsKt.m4342offsetNN6EwU(jM4317copyZbe2FdA$default, (-windowInsets2.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets2.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets2.getBottom(subcomposeMeasureScope))));
                            i6++;
                            listSubcompose2 = listSubcompose2;
                        }
                        if (arrayList2.isEmpty()) {
                            obj2 = null;
                        } else {
                            obj2 = arrayList2.get(0);
                            int height5 = ((Placeable) obj2).getHeight();
                            int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                            if (1 <= lastIndex2) {
                                Object obj7 = obj2;
                                int i7 = height5;
                                int i8 = 1;
                                while (true) {
                                    Object obj8 = arrayList2.get(i8);
                                    int height6 = ((Placeable) obj8).getHeight();
                                    if (i7 < height6) {
                                        obj7 = obj8;
                                        i7 = height6;
                                    }
                                    if (i8 == lastIndex2) {
                                        break;
                                    }
                                    i8++;
                                }
                                obj2 = obj7;
                            }
                        }
                        Placeable placeable2 = (Placeable) obj2;
                        int height7 = placeable2 != null ? placeable2.getHeight() : 0;
                        List<Measurable> listSubcompose3 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function23);
                        WindowInsets windowInsets3 = windowInsets;
                        final ArrayList arrayList3 = new ArrayList(listSubcompose3.size());
                        int size3 = listSubcompose3.size();
                        int i9 = 0;
                        while (i9 < size3) {
                            arrayList3.add(listSubcompose3.get(i9).mo3323measureBRTryo0(ConstraintsKt.m4342offsetNN6EwU(jM4317copyZbe2FdA$default, (-windowInsets3.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection())) - windowInsets3.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection()), -windowInsets3.getBottom(subcomposeMeasureScope))));
                            i9++;
                            height7 = height7;
                            arrayList = arrayList;
                            listSubcompose3 = listSubcompose3;
                        }
                        int i10 = height7;
                        final ArrayList arrayList4 = arrayList;
                        if (arrayList3.isEmpty()) {
                            fabPlacement = null;
                        } else {
                            if (arrayList3.isEmpty()) {
                                obj4 = null;
                            } else {
                                obj4 = arrayList3.get(0);
                                int width = ((Placeable) obj4).getWidth();
                                int lastIndex3 = CollectionsKt.getLastIndex(arrayList3);
                                if (1 <= lastIndex3) {
                                    Object obj9 = obj4;
                                    int i11 = width;
                                    int i12 = 1;
                                    while (true) {
                                        Object obj10 = arrayList3.get(i12);
                                        int width2 = ((Placeable) obj10).getWidth();
                                        if (i11 < width2) {
                                            obj9 = obj10;
                                            i11 = width2;
                                        }
                                        if (i12 == lastIndex3) {
                                            break;
                                        }
                                        i12++;
                                    }
                                    obj4 = obj9;
                                }
                            }
                            Placeable placeable3 = (Placeable) obj4;
                            int width3 = placeable3 != null ? placeable3.getWidth() : 0;
                            if (arrayList3.isEmpty()) {
                                obj5 = null;
                            } else {
                                obj5 = arrayList3.get(0);
                                int height8 = ((Placeable) obj5).getHeight();
                                int lastIndex4 = CollectionsKt.getLastIndex(arrayList3);
                                if (1 <= lastIndex4) {
                                    Object obj11 = obj5;
                                    int i13 = height8;
                                    int i14 = 1;
                                    while (true) {
                                        Object obj12 = arrayList3.get(i14);
                                        int height9 = ((Placeable) obj12).getHeight();
                                        if (i13 < height9) {
                                            obj11 = obj12;
                                            i13 = height9;
                                        }
                                        if (i14 == lastIndex4) {
                                            break;
                                        }
                                        i14++;
                                    }
                                    obj5 = obj11;
                                }
                            }
                            Placeable placeable4 = (Placeable) obj5;
                            int height10 = placeable4 != null ? placeable4.getHeight() : 0;
                            if (width3 != 0 && height10 != 0) {
                                int i15 = i;
                                FabPosition.Companion companion = FabPosition.INSTANCE;
                                if (!FabPosition.m1347equalsimpl0(i15, companion.m1353getStart5ygKITE())) {
                                    if (!FabPosition.m1347equalsimpl0(i15, companion.m1352getEnd5ygKITE())) {
                                        iMo299roundToPx0680j_42 = (iM4326getMaxWidthimpl - width3) / 2;
                                    } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                        iMo299roundToPx0680j_43 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                        iMo299roundToPx0680j_42 = (iM4326getMaxWidthimpl - iMo299roundToPx0680j_43) - width3;
                                    } else {
                                        iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    }
                                    fabPlacement = new FabPlacement(z, iMo299roundToPx0680j_42, width3, height10);
                                } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                                    iMo299roundToPx0680j_42 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    fabPlacement = new FabPlacement(z, iMo299roundToPx0680j_42, width3, height10);
                                } else {
                                    iMo299roundToPx0680j_43 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                    iMo299roundToPx0680j_42 = (iM4326getMaxWidthimpl - iMo299roundToPx0680j_43) - width3;
                                    fabPlacement = new FabPlacement(z, iMo299roundToPx0680j_42, width3, height10);
                                }
                            }
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                        final Function2<Composer, Integer, Unit> function26 = function24;
                        List<Measurable> listSubcompose4 = subcomposeMeasureScope.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(-1617485343, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bottomBarPlaceables$1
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

                            @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i16) {
                                if ((i16 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1617485343, i16, -1, "androidx.compose.material.ScaffoldLayoutWithMeasureFix.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:535)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(ScaffoldKt.getLocalFabPlacement().provides(fabPlacement), function26, composer2, ProvidedValue.$stable);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        final ArrayList arrayList5 = new ArrayList(listSubcompose4.size());
                        int size4 = listSubcompose4.size();
                        for (int i16 = 0; i16 < size4; i16++) {
                            arrayList5.add(listSubcompose4.get(i16).mo3323measureBRTryo0(jM4317copyZbe2FdA$default));
                        }
                        if (arrayList5.isEmpty()) {
                            obj3 = null;
                        } else {
                            obj3 = arrayList5.get(0);
                            int height11 = ((Placeable) obj3).getHeight();
                            int lastIndex5 = CollectionsKt.getLastIndex(arrayList5);
                            if (1 <= lastIndex5) {
                                int i17 = 1;
                                while (true) {
                                    Object obj13 = arrayList5.get(i17);
                                    int height12 = ((Placeable) obj13).getHeight();
                                    if (height11 < height12) {
                                        height11 = height12;
                                        obj3 = obj13;
                                    }
                                    if (i17 == lastIndex5) {
                                        break;
                                    }
                                    i17++;
                                }
                            }
                        }
                        Placeable placeable5 = (Placeable) obj3;
                        final Integer numValueOf2 = placeable5 != null ? Integer.valueOf(placeable5.getHeight()) : null;
                        if (fabPlacement != null) {
                            WindowInsets windowInsets4 = windowInsets;
                            boolean z2 = z;
                            if (numValueOf2 == null) {
                                height = fabPlacement.getHeight() + subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing) + windowInsets4.getBottom(subcomposeMeasureScope);
                            } else {
                                if (z2) {
                                    iIntValue = numValueOf2.intValue();
                                    iMo299roundToPx0680j_4 = fabPlacement.getHeight() / 2;
                                } else {
                                    iIntValue = numValueOf2.intValue() + fabPlacement.getHeight();
                                    iMo299roundToPx0680j_4 = subcomposeMeasureScope.mo299roundToPx0680j_4(ScaffoldKt.FabSpacing);
                                }
                                height = iMo299roundToPx0680j_4 + iIntValue;
                            }
                            numValueOf = Integer.valueOf(height);
                        } else {
                            numValueOf = null;
                        }
                        final int iIntValue2 = i10 != 0 ? i10 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets.getBottom(subcomposeMeasureScope)) : 0;
                        int i18 = iM4325getMaxHeightimpl - height4;
                        ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                        final WindowInsets windowInsets5 = windowInsets;
                        final Function3<PaddingValues, Composer, Integer, Unit> function32 = function3;
                        final Integer num = numValueOf2;
                        List<Measurable> listSubcompose5 = subcomposeMeasureScope.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(-914494158, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bodyContentPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                                invoke(composer2, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            @Composable
                            public final void invoke(@Nullable Composer composer2, int i19) {
                                Integer num2;
                                if ((i19 & 11) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-914494158, i19, -1, "androidx.compose.material.ScaffoldLayoutWithMeasureFix.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:569)");
                                }
                                PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(windowInsets5, subcomposeMeasureScope);
                                function32.invoke(PaddingKt.m550PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), arrayList4.isEmpty() ? paddingValuesAsPaddingValues.getTop() : Dp.m4370constructorimpl(0), PaddingKt.calculateEndPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), (arrayList5.isEmpty() || (num2 = numValueOf2) == null) ? paddingValuesAsPaddingValues.getBottom() : subcomposeMeasureScope.mo302toDpu2uoSUM(num2.intValue())), composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        final ArrayList arrayList6 = new ArrayList(listSubcompose5.size());
                        int i19 = 0;
                        for (int size5 = listSubcompose5.size(); i19 < size5; size5 = size5) {
                            arrayList6.add(listSubcompose5.get(i19).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(jM4317copyZbe2FdA$default, 0, 0, 0, i18, 7, null)));
                            i19++;
                            listSubcompose5 = listSubcompose5;
                        }
                        final FabPlacement fabPlacement2 = fabPlacement;
                        return MeasureScope.layout$default(subcomposeMeasureScope, iM4326getMaxWidthimpl, iM4325getMaxHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1.1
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
                                List<Placeable> list = arrayList6;
                                int i20 = height4;
                                int size6 = list.size();
                                for (int i21 = 0; i21 < size6; i21++) {
                                    Placeable.PlacementScope.place$default(placementScope, list.get(i21), 0, i20, 0.0f, 4, null);
                                }
                                List<Placeable> list2 = arrayList4;
                                int size7 = list2.size();
                                for (int i22 = 0; i22 < size7; i22++) {
                                    Placeable.PlacementScope.place$default(placementScope, list2.get(i22), 0, 0, 0.0f, 4, null);
                                }
                                List<Placeable> list3 = arrayList2;
                                int i23 = iM4325getMaxHeightimpl;
                                int i24 = iIntValue2;
                                int size8 = list3.size();
                                for (int i25 = 0; i25 < size8; i25++) {
                                    Placeable.PlacementScope.place$default(placementScope, list3.get(i25), 0, i23 - i24, 0.0f, 4, null);
                                }
                                List<Placeable> list4 = arrayList5;
                                int i26 = iM4325getMaxHeightimpl;
                                Integer num2 = num;
                                int size9 = list4.size();
                                for (int i27 = 0; i27 < size9; i27++) {
                                    Placeable.PlacementScope.place$default(placementScope, list4.get(i27), 0, i26 - (num2 != null ? num2.intValue() : 0), 0.0f, 4, null);
                                }
                                List<Placeable> list5 = arrayList3;
                                FabPlacement fabPlacement3 = fabPlacement2;
                                int i28 = iM4325getMaxHeightimpl;
                                Integer num3 = numValueOf;
                                int size10 = list5.size();
                                for (int i29 = 0; i29 < size10; i29++) {
                                    Placeable.PlacementScope.place$default(placementScope, list5.get(i29), fabPlacement3 != null ? fabPlacement3.getLeft() : 0, i28 - (num3 != null ? num3.intValue() : 0), 0.0f, 4, null);
                                }
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function25);
                objRememberedValue = function25;
            }
            composerStartRestartGroup.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) objRememberedValue, composerStartRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayoutWithMeasureFix$2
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
                    ScaffoldKt.m1423ScaffoldLayoutWithMeasureFixi1QSOvI(z, i, function2, function3, function22, function23, windowInsets, function24, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                }
            });
        }
    }

    @NotNull
    public static final ProvidableCompositionLocal<FabPlacement> getLocalFabPlacement() {
        return LocalFabPlacement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ExperimentalMaterialApi
    public static final boolean getScaffoldSubcomposeInMeasureFix() {
        return ((Boolean) ScaffoldSubcomposeInMeasureFix$delegate.getValue()).booleanValue();
    }

    @ExperimentalMaterialApi
    public static /* synthetic */ void getScaffoldSubcomposeInMeasureFix$annotations() {
    }

    @Composable
    @NotNull
    public static final ScaffoldState rememberScaffoldState(@Nullable DrawerState drawerState, @Nullable SnackbarHostState snackbarHostState, @Nullable Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1569641925);
        if ((i2 & 1) != 0) {
            drawerState = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i2 & 2) != 0) {
            composer.startReplaceableGroup(-492369756);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            snackbarHostState = (SnackbarHostState) objRememberedValue;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1569641925, i, -1, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:76)");
        }
        composer.startReplaceableGroup(-492369756);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new ScaffoldState(drawerState, snackbarHostState);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        ScaffoldState scaffoldState = (ScaffoldState) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return scaffoldState;
    }

    @ExperimentalMaterialApi
    public static final void setScaffoldSubcomposeInMeasureFix(boolean z) {
        ScaffoldSubcomposeInMeasureFix$delegate.setValue(Boolean.valueOf(z));
    }
}
