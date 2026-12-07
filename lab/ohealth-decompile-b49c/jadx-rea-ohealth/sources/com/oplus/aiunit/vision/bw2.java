package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.recommend.bean.HealthCell;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.HealthStatusId;
import com.heytap.sports.recommend.bean.MenstrualStatusV2;
import com.heytap.sports.recommend.bean.MotionHealthStatus;
import com.heytap.sports.recommend.bean.MotionPostSportsStatus;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.ui.DataDetailPanelKt;
import com.heytap.sports.recommend.ui.DataShowKt;
import com.heytap.sports.recommend.ui.RecommendDataPanelFragment;
import com.heytap.sports.recommend.ui.RecommendDetailActivity;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.tlo;
import com.oplus.aiunit.vision.v15;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\r\u0010\f\u001a'\u0010\u0012\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0014\u0010\f\u001a;\u0010\u001c\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "v0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "onStartClick", "z0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthData", UserInfo.SEX_OTHER, "(Lcom/heytap/sports/recommend/bean/HealthStatus;Landroidx/compose/runtime/Composer;I)V", "M", "data", "", "Landroidx/compose/ui/graphics/Color;", "colors", "s0", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "Q", "Lcom/heytap/sports/recommend/bean/MotionHealthStatus;", "mainStatus", "", "isRisk", "", "iconTop", "onItemClick", "p0", "(Lcom/heytap/sports/recommend/bean/MotionHealthStatus;Ljava/lang/Boolean;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardEnter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardEnter.kt\ncom/heytap/sports/recommend/ui/CardEnterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,524:1\n77#2:525\n77#2:856\n1225#3,6:526\n1225#3,6:532\n1225#3,6:539\n1225#3,6:545\n1225#3,6:706\n1225#3,6:712\n1225#3,6:980\n1225#3,6:1026\n1225#3,6:1032\n1225#3,6:1038\n1225#3,6:1044\n1225#3,6:1050\n1225#3,6:1056\n154#4:538\n154#4:586\n154#4:622\n154#4:703\n154#4:704\n154#4:705\n154#4:723\n154#4:804\n154#4:805\n154#4:857\n154#4:892\n154#4:893\n154#4:978\n154#4:979\n154#4:1020\n68#5,6:551\n74#5:585\n78#5:632\n68#5,6:633\n74#5:667\n78#5:728\n69#5,5:858\n74#5:891\n67#5,7:926\n74#5:961\n78#5:966\n78#5:977\n69#5,5:986\n74#5:1019\n78#5:1025\n78#6,11:557\n78#6,11:593\n91#6:626\n91#6:631\n78#6,11:639\n78#6,11:674\n91#6:721\n91#6:727\n78#6,11:731\n91#6:763\n78#6,11:771\n91#6:809\n78#6,11:822\n91#6:854\n78#6,11:863\n78#6,11:896\n78#6,11:933\n91#6:965\n91#6:971\n91#6:976\n78#6,11:991\n91#6:1024\n456#7,8:568\n464#7,3:582\n456#7,8:604\n464#7,3:618\n467#7,3:623\n467#7,3:628\n456#7,8:650\n464#7,3:664\n456#7,8:685\n464#7,3:699\n467#7,3:718\n467#7,3:724\n456#7,8:742\n464#7,3:756\n467#7,3:760\n456#7,8:782\n464#7,3:796\n467#7,3:806\n456#7,8:833\n464#7,3:847\n467#7,3:851\n456#7,8:874\n464#7,3:888\n456#7,8:907\n464#7,3:921\n456#7,8:944\n464#7,3:958\n467#7,3:962\n467#7,3:968\n467#7,3:973\n456#7,8:1002\n464#7,3:1016\n467#7,3:1021\n3737#8,6:576\n3737#8,6:612\n3737#8,6:658\n3737#8,6:693\n3737#8,6:750\n3737#8,6:790\n3737#8,6:841\n3737#8,6:882\n3737#8,6:915\n3737#8,6:952\n3737#8,6:1010\n74#9,6:587\n80#9:621\n84#9:627\n74#9,6:668\n80#9:702\n84#9:722\n74#9,6:765\n80#9:799\n84#9:810\n91#10,2:729\n93#10:759\n97#10:764\n86#10,7:815\n93#10:850\n97#10:855\n91#10,2:894\n93#10:924\n97#10:972\n1563#11:800\n1634#11,3:801\n774#11:811\n865#11,2:812\n1869#11:925\n1870#11:967\n1#12:814\n*S KotlinDebug\n*F\n+ 1 CardEnter.kt\ncom/heytap/sports/recommend/ui/CardEnterKt\n*L\n75#1:525\n328#1:856\n76#1:526,6\n80#1:532,6\n99#1:539,6\n100#1:545,6\n167#1:706,6\n181#1:712,6\n513#1:980,6\n347#1:1026,6\n369#1:1032,6\n387#1:1038,6\n406#1:1044,6\n427#1:1050,6\n444#1:1056,6\n96#1:538\n113#1:586\n120#1:622\n143#1:703\n159#1:704\n162#1:705\n197#1:723\n253#1:804\n262#1:805\n458#1:857\n471#1:892\n479#1:893\n510#1:978\n511#1:979\n519#1:1020\n93#1:551,6\n93#1:585\n93#1:632\n129#1:633,6\n129#1:667\n129#1:728\n455#1:858,5\n455#1:891\n484#1:926,7\n484#1:961\n484#1:966\n455#1:977\n508#1:986,5\n508#1:1019\n508#1:1025\n93#1:557,11\n110#1:593,11\n110#1:626\n93#1:631\n129#1:639,11\n132#1:674,11\n132#1:721\n129#1:727\n204#1:731,11\n204#1:763\n233#1:771,11\n233#1:809\n310#1:822,11\n310#1:854\n455#1:863,11\n475#1:896,11\n484#1:933,11\n484#1:965\n475#1:971\n455#1:976\n508#1:991,11\n508#1:1024\n93#1:568,8\n93#1:582,3\n110#1:604,8\n110#1:618,3\n110#1:623,3\n93#1:628,3\n129#1:650,8\n129#1:664,3\n132#1:685,8\n132#1:699,3\n132#1:718,3\n129#1:724,3\n204#1:742,8\n204#1:756,3\n204#1:760,3\n233#1:782,8\n233#1:796,3\n233#1:806,3\n310#1:833,8\n310#1:847,3\n310#1:851,3\n455#1:874,8\n455#1:888,3\n475#1:907,8\n475#1:921,3\n484#1:944,8\n484#1:958,3\n484#1:962,3\n475#1:968,3\n455#1:973,3\n508#1:1002,8\n508#1:1016,3\n508#1:1021,3\n93#1:576,6\n110#1:612,6\n129#1:658,6\n132#1:693,6\n204#1:750,6\n233#1:790,6\n310#1:841,6\n455#1:882,6\n475#1:915,6\n484#1:952,6\n508#1:1010,6\n110#1:587,6\n110#1:621\n110#1:627\n132#1:668,6\n132#1:702\n132#1:722\n233#1:765,6\n233#1:799\n233#1:810\n204#1:729,2\n204#1:759\n204#1:764\n310#1:815,7\n310#1:850\n310#1:855\n475#1:894,2\n475#1:924\n475#1:972\n247#1:800\n247#1:801,3\n274#1:811\n274#1:812,2\n483#1:925\n483#1:967\n*E\n"})
/* loaded from: classes7.dex */
public final class bw2 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MotionHealthStatus.values().length];
            try {
                iArr[MotionHealthStatus.H_NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MotionHealthStatus.REAL_POOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MotionHealthStatus.POOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MotionHealthStatus.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MotionHealthStatus.GOOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MotionHealthStatus.EXCELLENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final COUIButton A0(final Function0 function0, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        COUIButton cOUIButton = new COUIButton(context, null, com.support.appcompat.R$attr.couiSmallButtonColorStyle);
        cOUIButton.setTextSize(12.0f);
        cOUIButton.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        cOUIButton.setIncludeFontPadding(true);
        cOUIButton.setSingleLine(true);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wu2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bw2.B0(function0, view);
            }
        });
        return cOUIButton;
    }

    public static final void B0(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit C0(String str, final Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        button.setText(str);
        button.setGravity(17);
        button.setTextColor(ColorKt.m2113toArgb8_81llA(Color.INSTANCE.m2096getWhite0d7_KjU()));
        button.setDrawableColor(-15477927);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zv2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bw2.D0(function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void D0(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit E0(Function0 function0, int i, Composer composer, int i2) {
        z0(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void M(final HealthStatus healthStatus, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-415430848);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-415430848, i2, -1, "com.heytap.sports.recommend.ui.EnterDataContent (CardEnter.kt:231)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            v15.Companion companion2 = v15.INSTANCE;
            String strH = companion2.h(healthStatus);
            if (strH == null || healthStatus == null) {
                composerStartRestartGroup.startReplaceGroup(225225524);
                strH = StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_device_data_sync_3, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(216266028);
            }
            composerStartRestartGroup.endReplaceGroup();
            if ((healthStatus != null ? healthStatus.getHealth() : null) == MotionHealthStatus.H_NULL && (healthStatus.getAfterMotion() == null || healthStatus.getAfterMotion() == MotionPostSportsStatus.P_NULL)) {
                composerStartRestartGroup.startReplaceGroup(225480468);
                strH = StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_device_data_sync_3, composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(216266028);
            }
            composerStartRestartGroup.endReplaceGroup();
            List listB = v15.Companion.b(companion2, healthStatus != null ? healthStatus.getHealth() : null, 0L, 2, null);
            List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(Color.m2049boximpl(ColorKt.Color(((Number) it.next()).longValue())));
            }
            if ((healthStatus != null ? healthStatus.getHealth() : null) == null || healthStatus.getHealth() == MotionHealthStatus.H_NULL) {
                composerStartRestartGroup.startReplaceGroup(225765265);
                int i3 = com.heytap.health.ui.R$color.lib_ui_black;
                arrayList = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0)), Color.m2049boximpl(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0))});
            } else {
                composerStartRestartGroup.startReplaceGroup(216266028);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i4 = i2 & 14;
            s0(healthStatus, arrayList, composerStartRestartGroup, i4);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(strH, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(16)), composerStartRestartGroup, 6);
            Q(healthStatus, composerStartRestartGroup, i4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xv2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.N(healthStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit N(HealthStatus healthStatus, int i, Composer composer, int i2) {
        M(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void O(final HealthStatus healthStatus, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1432366465);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1432366465, i2, -1, "com.heytap.sports.recommend.ui.EnterDataTitle (CardEnter.kt:202)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_start_title, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            int i3 = com.heytap.health.ui.R$color.lib_ui_black;
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jM2058copywmQWz5c$default, sp, (FontStyle) null, companion2.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g((healthStatus != null ? Integer.valueOf(healthStatus.getUpdateTimestamp()) : null) == null ? "" : v15.INSTANCE.c((System.currentTimeMillis() / 1000) - healthStatus.getUpdateTimestamp()), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.26f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, companion2.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yv2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.P(healthStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit P(HealthStatus healthStatus, int i, Composer composer, int i2) {
        O(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Q(@Nullable final HealthStatus healthStatus, @Nullable Composer composer, final int i) {
        final HealthCell healthCell;
        final HealthCell healthCell2;
        final HealthCell healthCell3;
        final HealthCell healthCell4;
        final HealthCell healthCell5;
        final HealthCell healthCell6;
        List<HealthCell> dataCell;
        Object next;
        List<HealthCell> dataCell2;
        Object next2;
        List<HealthCell> dataCell3;
        Object next3;
        List<HealthCell> dataCell4;
        Object next4;
        List<HealthCell> dataCell5;
        Object next5;
        List<HealthCell> dataCell6;
        Object next6;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1507369520);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1507369520, i2, -1, "com.heytap.sports.recommend.ui.NewDataIcon (CardEnter.kt:326)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            if (healthStatus == null || (dataCell6 = healthStatus.getDataCell()) == null) {
                healthCell = null;
            } else {
                Iterator<T> it = dataCell6.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next6 = it.next();
                        if (((HealthCell) next6).getHealthId() == HealthStatusId.MENSTRUAL_CELL) {
                            break;
                        }
                    } else {
                        next6 = null;
                        break;
                    }
                }
                healthCell = (HealthCell) next6;
            }
            if (healthStatus == null || (dataCell5 = healthStatus.getDataCell()) == null) {
                healthCell2 = null;
            } else {
                Iterator<T> it2 = dataCell5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next5 = it2.next();
                        if (((HealthCell) next5).getHealthId() == HealthStatusId.SLEEP_CELL) {
                            break;
                        }
                    } else {
                        next5 = null;
                        break;
                    }
                }
                healthCell2 = (HealthCell) next5;
            }
            if (healthStatus == null || (dataCell4 = healthStatus.getDataCell()) == null) {
                healthCell3 = null;
            } else {
                Iterator<T> it3 = dataCell4.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next4 = it3.next();
                        if (((HealthCell) next4).getHealthId() == HealthStatusId.HRV_CELL) {
                            break;
                        }
                    } else {
                        next4 = null;
                        break;
                    }
                }
                healthCell3 = (HealthCell) next4;
            }
            if (healthStatus == null || (dataCell3 = healthStatus.getDataCell()) == null) {
                healthCell4 = null;
            } else {
                Iterator<T> it4 = dataCell3.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        if (((HealthCell) next3).getHealthId() == HealthStatusId.BASE_CELL) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                healthCell4 = (HealthCell) next3;
            }
            if (healthStatus == null || (dataCell2 = healthStatus.getDataCell()) == null) {
                healthCell5 = null;
            } else {
                Iterator<T> it5 = dataCell2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next2 = it5.next();
                        if (((HealthCell) next2).getHealthId() == HealthStatusId.MOTION_CELL) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                healthCell5 = (HealthCell) next2;
            }
            if (healthStatus == null || (dataCell = healthStatus.getDataCell()) == null) {
                healthCell6 = null;
            } else {
                Iterator<T> it6 = dataCell.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (((HealthCell) next).getHealthId() == HealthStatusId.PRESS_CELL) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                healthCell6 = (HealthCell) next;
            }
            ArrayList<Function2> arrayList = new ArrayList();
            if (healthCell != null) {
                composerStartRestartGroup.startReplaceGroup(-1178104057);
                arrayList.add(ComposableLambdaKt.rememberComposableLambda(114046975, true, new Function2() { // from class: com.oplus.aiunit.vision.aw2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return bw2.R(healthStatus, healthCell, context, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54));
            } else {
                composerStartRestartGroup.startReplaceGroup(2120387762);
            }
            composerStartRestartGroup.endReplaceGroup();
            v15.Companion companion = v15.INSTANCE;
            final Boolean boolComponent2 = companion.l(healthCell2).component2();
            arrayList.add(ComposableLambdaKt.rememberComposableLambda(1461028218, true, new Function2() { // from class: com.oplus.aiunit.vision.qu2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.V(healthStatus, boolComponent2, healthCell2, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54));
            final Boolean boolComponent22 = companion.k(healthCell3).component2();
            arrayList.add(ComposableLambdaKt.rememberComposableLambda(-172276317, true, new Function2() { // from class: com.oplus.aiunit.vision.ru2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.Z(healthStatus, boolComponent22, healthCell3, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54));
            final Boolean boolComponent23 = companion.d(healthCell4).component2();
            arrayList.add(ComposableLambdaKt.rememberComposableLambda(1477860482, true, new Function2() { // from class: com.oplus.aiunit.vision.su2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.d0(healthStatus, boolComponent23, healthCell4, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54));
            final Boolean boolComponent24 = companion.m(healthCell5).component2();
            arrayList.add(ComposableLambdaKt.rememberComposableLambda(-1166970015, true, new Function2() { // from class: com.oplus.aiunit.vision.tu2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.g0(healthStatus, boolComponent24, healthCell5, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54));
            final Boolean boolComponent25 = companion.j(healthCell6).component2();
            arrayList.add(ComposableLambdaKt.rememberComposableLambda(483166784, true, new Function2() { // from class: com.oplus.aiunit.vision.uu2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.k0(healthStatus, boolComponent25, healthCell6, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(52));
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment center = companion3.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, 1, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(26))), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4280559136L) : ColorKt.Color(4294244341L), null, 2, null), composerStartRestartGroup, 0);
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, 1, null), Dp.m4370constructorimpl(4), 0.0f, 2, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1623736659);
            for (Function2 function2 : arrayList) {
                Alignment center2 = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion5);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion6.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                function2.invoke(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vu2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.o0(healthStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R(HealthStatus healthStatus, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(114046975, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:342)");
            }
            MotionHealthStatus health = healthStatus.getHealth();
            Boolean bool = Boolean.FALSE;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_menstrual_icon;
            boolean zChangedInstance = composer.changedInstance(healthCell) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.dv2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.S(context, healthCell);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit S(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.iv2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bw2.T();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_menstrual_state_title));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(1802508649, true, new Function2() { // from class: com.oplus.aiunit.vision.jv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.U(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit T() {
        u1.c().a("/menstrual_period/MenstrualDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1802508649, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:352)");
            }
            DataDetailPanelKt.W(MenstrualStatusV2.values()[healthCell.getHealthLevel().ordinal()], composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(HealthStatus healthStatus, Boolean bool, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1461028218, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:364)");
            }
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_sleep;
            boolean zChangedInstance = composer.changedInstance(healthCell) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ev2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.W(context, healthCell);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit W(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.ov2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bw2.X();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_sleep_quality));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-759807132, true, new Function2() { // from class: com.oplus.aiunit.vision.pv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.Y(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit X() {
        u1.c().a("/sleep/SleepHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Y(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-759807132, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:373)");
            }
            DataDetailPanelKt.h0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Z(HealthStatus healthStatus, Boolean bool, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-172276317, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:382)");
            }
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_hrv;
            boolean zChangedInstance = composer.changedInstance(healthCell) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.bv2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.a0(context, healthCell);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit a0(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.mv2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bw2.b0();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_sleep_hrv_1));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(203698445, true, new Function2() { // from class: com.oplus.aiunit.vision.nv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.c0(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit b0() {
        u1.c().a("/hrv/HrvHistoryActivity").withBoolean("allDay", false).navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c0(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(203698445, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:391)");
            }
            DataDetailPanelKt.e0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit d0(final HealthStatus healthStatus, Boolean bool, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1477860482, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:400)");
            }
            final long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_common_background_color, composer, 0);
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_base;
            boolean zChanged = composer.changed(jColorResource) | composer.changedInstance(healthCell) | composer.changedInstance(healthStatus) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.cv2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.e0(jColorResource, context, healthCell, healthStatus);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e0(long j, Context context, final HealthCell healthCell, final HealthStatus healthStatus) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(Integer.valueOf(ColorKt.m2113toArgb8_81llA(j)), null, 2, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_base_signs));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(1853835244, true, new Function2() { // from class: com.oplus.aiunit.vision.kv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.f0(healthCell, healthStatus, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f0(HealthCell healthCell, HealthStatus healthStatus, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1853835244, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:409)");
            }
            DataDetailPanelKt.E(healthCell, healthStatus != null ? healthStatus.getVersion() : 0, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g0(HealthStatus healthStatus, Boolean bool, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1166970015, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:422)");
            }
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_sport;
            boolean zChangedInstance = composer.changedInstance(healthCell) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.fv2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.h0(context, healthCell);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit h0(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.qv2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bw2.i0();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_sport_duration));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(-790995253, true, new Function2() { // from class: com.oplus.aiunit.vision.rv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.j0(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit i0() {
        u1.c().a("/sports/RecordStatisticsListPage").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit j0(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-790995253, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:431)");
            }
            DataDetailPanelKt.k0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit k0(HealthStatus healthStatus, Boolean bool, final HealthCell healthCell, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(483166784, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous> (CardEnter.kt:440)");
            }
            MotionHealthStatus health = healthStatus != null ? healthStatus.getHealth() : null;
            int i2 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_physical_mental;
            boolean zChangedInstance = composer.changedInstance(healthCell) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.zu2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.l0(context, healthCell);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            p0(health, bool, i2, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit l0(Context context, final HealthCell healthCell) {
        RecommendDataPanelFragment recommendDataPanelFragment = new RecommendDataPanelFragment(null, new Function0() { // from class: com.oplus.aiunit.vision.sv2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bw2.m0();
            }
        }, 1, 0 == true ? 1 : 0);
        recommendDataPanelFragment.setTitle(w0h.j(com.heytap.sports.recommend.R$string.recommend_physical_mental));
        recommendDataPanelFragment.setComposeContent(ComposableLambdaKt.composableLambdaInstance(859141546, true, new Function2() { // from class: com.oplus.aiunit.vision.tv2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bw2.n0(healthCell, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        DataDetailPanelKt.s0(context, recommendDataPanelFragment);
        return Unit.INSTANCE;
    }

    public static final Unit m0() {
        u1.c().a("/hrv/StressDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit n0(HealthCell healthCell, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(859141546, i, -1, "com.heytap.sports.recommend.ui.NewDataIcon.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CardEnter.kt:448)");
            }
            DataDetailPanelKt.b0(healthCell, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit o0(HealthStatus healthStatus, int i, Composer composer, int i2) {
        Q(healthStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0201  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p0(final MotionHealthStatus motionHealthStatus, final Boolean bool, int i, final Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        final int i6;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1346299746);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(motionHealthStatus == null ? -1 : motionHealthStatus.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(bool) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i7 = composerStartRestartGroup.changed(i5) ? 256 : 128;
                i4 |= i7;
            } else {
                i5 = i;
            }
            i4 |= i7;
        } else {
            i5 = i;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            i6 = i5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i3 & 4) != 0) {
                    i6 = com.heytap.sports.recommend.R$drawable.recommend_norm_ic_sleep;
                    i4 &= -897;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1346299746, i4, -1, "com.heytap.sports.recommend.ui.NewDataIconItem (CardEnter.kt:499)");
                }
                long jM2069unboximpl = DataShowKt.u0(motionHealthStatus, bool, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)).component3().m2069unboximpl();
                long jColor = !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4281874486L) : Color.INSTANCE.m2096getWhite0d7_KjU();
                Modifier.Companion companion = Modifier.INSTANCE;
                float f = 22;
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(44)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), jColor, null, 2, null);
                z = (i4 & 7168) != 2048;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.gv2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return bw2.q0(function0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierF = AnimateButtonClickModifierKt.f(modifierM202backgroundbw27NRU$default, null, (Function0) objRememberedValue, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierF);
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
                ImageKt.Image(PainterResources_androidKt.painterResource(i6, composerStartRestartGroup, (i4 >> 6) & 14), (String) null, SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, jM2069unboximpl, 0, 2, null), composerStartRestartGroup, 432, 56);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            }
            i6 = i5;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            long jM2069unboximpl2 = DataShowKt.u0(motionHealthStatus, bool, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.2f, 0.0f, 0.0f, 0.0f, 14, null)).component3().m2069unboximpl();
            long jColor2 = !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4281874486L) : Color.INSTANCE.m2096getWhite0d7_KjU();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            float f2 = 22;
            Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(44)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), jColor2, null, 2, null);
            if ((i4 & 7168) != 2048) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.gv2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.q0(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                Modifier modifierF2 = AnimateButtonClickModifierKt.f(modifierM202backgroundbw27NRU$default2, null, (Function0) objRememberedValue, 1, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierF2);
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
                    ImageKt.Image(PainterResources_androidKt.painterResource(i6, composerStartRestartGroup, (i4 >> 6) & 14), (String) null, SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(f2)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, jM2069unboximpl2, 0, 2, null), composerStartRestartGroup, 432, 56);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hv2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.r0(motionHealthStatus, bool, i6, function0, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit r0(MotionHealthStatus motionHealthStatus, Boolean bool, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        p0(motionHealthStatus, bool, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s0(final HealthStatus healthStatus, final List<Color> list, Composer composer, final int i) {
        Integer numValueOf;
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composer2;
        SportWorkingInfo info;
        List<SportCellInfo> data;
        Composer composerStartRestartGroup = composer.startRestartGroup(1051841950);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(healthStatus) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1051841950, i3, -1, "com.heytap.sports.recommend.ui.NewNormText (CardEnter.kt:269)");
            }
            if (healthStatus == null || (info = healthStatus.getInfo()) == null || (data = info.getData()) == null) {
                numValueOf = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : data) {
                    if (((SportCellInfo) obj).getStartTime() * 1000 >= z45.x(z45.t(System.currentTimeMillis()))) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int duration = 0;
                while (it.hasNext()) {
                    duration += ((SportCellInfo) it.next()).getDuration();
                }
                numValueOf = Integer.valueOf(duration);
            }
            String strM = (numValueOf == null || numValueOf.intValue() <= 0) ? "" : w0h.m(com.heytap.sports.recommend.R$string.recommend_analyze_sport_duration, String.valueOf(numValueOf.intValue() / 60));
            if (strM.length() == 0) {
                if (healthStatus != null) {
                    i2 = 18;
                    if (healthStatus.getUpdateTimestamp() < z45.x(z45.t(System.currentTimeMillis())) / 1000) {
                    }
                } else {
                    i2 = 18;
                }
                strM = w0h.j(com.heytap.sports.recommend.R$string.recommend_no_data_analyze_current);
            } else {
                i2 = 18;
            }
            if (strM.length() == 0 && healthStatus != null && healthStatus.getHealth() == MotionHealthStatus.H_NULL) {
                strM = w0h.j(com.heytap.sports.recommend.R$string.recommend_no_data_analyze_current);
            }
            if (healthStatus == null || strM.length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-656913757);
                TextKt.m1514Text4IGK_g(strM, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), TextUnitKt.getSp(i2), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.xu2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return bw2.t0(healthStatus, list, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-667990460);
            composerStartRestartGroup.endReplaceGroup();
            int i4 = a.$EnumSwitchMapping$0[healthStatus.getHealth().ordinal()];
            int i5 = i4 != 2 ? i4 != 3 ? i4 != 4 ? i4 != 5 ? i4 != 6 ? com.heytap.sports.recommend.R$string.recommend_no_data_analyze_current : com.heytap.sports.recommend.R$string.recommend_sport_ready_very_high : com.heytap.sports.recommend.R$string.recommend_sport_ready_high : com.heytap.sports.recommend.R$string.recommend_sport_ready_middle : com.heytap.sports.recommend.R$string.recommend_sport_ready_low : com.heytap.sports.recommend.R$string.recommend_sport_ready_very_low;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_sport_ready, composerStartRestartGroup, 0) + StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, list, 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, TextUnitKt.getSp(i2), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, LineBreak.INSTANCE.m4193getParagraphrAG3T2k(), Hyphens.INSTANCE.m4172getAutovmbZdU8(), (TextMotion) null, 20971506, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.yu2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return bw2.u0(healthStatus, list, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit t0(HealthStatus healthStatus, List list, int i, Composer composer, int i2) {
        s0(healthStatus, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit u0(HealthStatus healthStatus, List list, int i, Composer composer, int i2) {
        s0(healthStatus, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void v0(@Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(302709548);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            Modifier modifier3 = i5 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(302709548, i3, -1, "com.heytap.sports.recommend.ui.SportCardEnter (CardEnter.kt:71)");
            }
            RecommendDataVM recommendDataVM = RecommendDataVM.a;
            State stateCollectAsState = SnapshotStateKt.collectAsState(recommendDataVM.s(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(recommendDataVM.o(), null, composerStartRestartGroup, 0, 1);
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.pu2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.w0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Function0 function0 = (Function0) objRememberedValue;
            boolean zChanged = composerStartRestartGroup.changed((tlo) stateCollectAsState.getValue()) | composerStartRestartGroup.changed((HealthStatus) stateCollectAsState2.getValue());
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (Intrinsics.areEqual(stateCollectAsState.getValue(), tlo.d.a)) {
                    i4 = com.heytap.sports.recommend.R$drawable.recommend_enter_start;
                } else {
                    int i6 = a.$EnumSwitchMapping$0[((HealthStatus) stateCollectAsState2.getValue()).getHealth().ordinal()];
                    i4 = i6 != 1 ? i6 != 2 ? i6 != 3 ? com.heytap.sports.recommend.R$drawable.recommend_enter_normal : com.heytap.sports.recommend.R$drawable.recommend_enter_poor : com.heytap.sports.recommend.R$drawable.recommend_enter_real_poor : com.heytap.sports.recommend.R$drawable.recommend_enter_no_data;
                }
                objRememberedValue2 = Integer.valueOf(i4);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            int iIntValue = ((Number) objRememberedValue2).intValue();
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(20)));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue3;
            boolean zChanged2 = composerStartRestartGroup.changed(function0);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.av2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return bw2.x0(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierClip, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue4, 28, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Painter painterPainterResource = PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, 0);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifier4 = modifier3;
            ImageKt.Image(painterPainterResource, (String) null, boxScopeInstance.matchParentSize(companion4), (Alignment) null, ContentScale.INSTANCE.getFillBounds(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null), Dp.m4370constructorimpl(14));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (Intrinsics.areEqual(stateCollectAsState.getValue(), tlo.d.a)) {
                composerStartRestartGroup.startReplaceGroup(-2030621588);
                z0(function0, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2030535346);
                O((HealthStatus) stateCollectAsState2.getValue(), composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(10)), composerStartRestartGroup, 6);
                M((HealthStatus) stateCollectAsState2.getValue(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lv2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.y0(modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit w0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) RecommendDetailActivity.class));
        return Unit.INSTANCE;
    }

    public static final Unit x0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit y0(Modifier modifier, int i, int i2, Composer composer, int i3) {
        v0(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(showBackground = true)
    public static final void z0(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1212411485);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1212411485, i2, -1, "com.heytap.sports.recommend.ui.StartEnter (CardEnter.kt:127)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_start_title, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            int i3 = com.heytap.health.ui.R$color.lib_ui_black;
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jM2058copywmQWz5c$default, sp, (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_start_desc_main, composerStartRestartGroup, 0), (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(18), (FontStyle) null, companion4.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_start_desc_sub_1, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, companion4.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(27)), composerStartRestartGroup, 6);
            final String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.recommend.R$string.recommend_start_btn, composerStartRestartGroup, 0);
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.uv2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return bw2.A0(function0, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChanged = composerStartRestartGroup.changed(strStringResource2) | (i4 == 4);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.vv2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return bw2.C0(strStringResource2, function0, (COUIButton) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, companion, (Function1) objRememberedValue2, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.ui.R$drawable.lib_ui_ic_ai, composerStartRestartGroup, 0), (String) null, SizeKt.m603size3ABfNKs(boxScopeInstance.align(companion, companion2.getBottomEnd()), Dp.m4370constructorimpl(48)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wv2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bw2.E0(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
