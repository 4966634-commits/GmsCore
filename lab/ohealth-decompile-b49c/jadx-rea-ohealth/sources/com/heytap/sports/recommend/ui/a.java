package com.heytap.sports.recommend.ui;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.health.health_base.R$color;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.ui.GuideIndex;
import com.heytap.sports.recommend.ui.SelectItemDetail;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.iq3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u00002\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aK\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/recommend/ui/GuideIndex;", "selectedIndexState", "", "Lcom/heytap/sports/recommend/ui/SelectItemDetail;", "allSelectContentState", "", "selectChanged", "", CmcdData.STREAMING_FORMAT_SS, "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;II)V", "", "description", "selectContents", "Lkotlin/Function1;", "onClick", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "item", "selectList", "maxSelected", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sports/recommend/ui/SelectItemDetail;Ljava/util/List;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "allSelectedContent", "Lkotlin/Function0;", "onClickFinish", CmcdData.STREAM_TYPE_LIVE, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/MutableState;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "contentTitleResIds", "recommend_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSettingGuide.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingGuide.kt\ncom/heytap/sports/recommend/ui/SettingGuideKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,324:1\n1225#2,6:325\n1225#2,6:331\n1225#2,6:413\n1225#2,6:493\n1225#2,6:541\n1225#2,6:662\n1225#2,6:673\n1225#2,6:684\n73#3,7:337\n80#3:372\n84#3:429\n74#3,6:627\n80#3:661\n84#3:672\n78#4,11:344\n78#4,11:383\n91#4:423\n91#4:428\n78#4,11:459\n78#4,11:504\n91#4:536\n78#4,11:552\n91#4:584\n91#4:589\n78#4,11:598\n78#4,11:633\n91#4:671\n91#4:682\n456#5,8:355\n464#5,3:369\n456#5,8:394\n464#5,3:408\n467#5,3:420\n467#5,3:425\n456#5,8:470\n464#5,3:484\n456#5,8:515\n464#5,3:529\n467#5,3:533\n456#5,8:563\n464#5,3:577\n467#5,3:581\n467#5,3:586\n456#5,8:609\n464#5,3:623\n456#5,8:644\n464#5,3:658\n467#5,3:668\n467#5,3:679\n3737#6,6:363\n3737#6,6:402\n3737#6,6:478\n3737#6,6:523\n3737#6,6:571\n3737#6,6:617\n3737#6,6:652\n63#7,10:373\n73#7:411\n77#7:424\n1869#8:412\n1870#8:419\n1788#8,4:431\n774#8:435\n865#8,2:436\n2393#8,14:438\n1761#8,3:488\n1#9:430\n154#10:452\n154#10:491\n154#10:492\n154#10:538\n154#10:539\n154#10:540\n154#10:591\n87#11,6:453\n93#11:487\n97#11:590\n69#12,5:499\n74#12:532\n78#12:537\n69#12,5:547\n74#12:580\n78#12:585\n68#12,6:592\n74#12:626\n78#12:683\n*S KotlinDebug\n*F\n+ 1 SettingGuide.kt\ncom/heytap/sports/recommend/ui/SettingGuideKt\n*L\n131#1:325,6\n139#1:331,6\n191#1:413,6\n244#1:493,6\n275#1:541,6\n314#1:662,6\n319#1:673,6\n164#1:684,6\n181#1:337,7\n181#1:372\n181#1:429\n311#1:627,6\n311#1:661\n311#1:672\n181#1:344,11\n184#1:383,11\n184#1:423\n181#1:428\n227#1:459,11\n238#1:504,11\n238#1:536\n264#1:552,11\n264#1:584\n227#1:589\n301#1:598,11\n311#1:633,11\n311#1:671\n301#1:682\n181#1:355,8\n181#1:369,3\n184#1:394,8\n184#1:408,3\n184#1:420,3\n181#1:425,3\n227#1:470,8\n227#1:484,3\n238#1:515,8\n238#1:529,3\n238#1:533,3\n264#1:563,8\n264#1:577,3\n264#1:581,3\n227#1:586,3\n301#1:609,8\n301#1:623,3\n311#1:644,8\n311#1:658,3\n311#1:668,3\n301#1:679,3\n181#1:363,6\n184#1:402,6\n227#1:478,6\n238#1:523,6\n264#1:571,6\n301#1:617,6\n311#1:652,6\n184#1:373,10\n184#1:411\n184#1:424\n190#1:412\n190#1:419\n206#1:431,4\n210#1:435\n210#1:436,2\n210#1:438,14\n233#1:488,3\n228#1:452\n241#1:491\n242#1:492\n261#1:538\n267#1:539\n268#1:540\n302#1:591\n227#1:453,6\n227#1:487\n227#1:590\n238#1:499,5\n238#1:532\n238#1:537\n264#1:547,5\n264#1:580\n264#1:585\n301#1:592,6\n301#1:626\n301#1:683\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final List<Integer> a = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.recommend_sport_coach_setting_1), Integer.valueOf(R$string.recommend_sport_coach_setting_2), Integer.valueOf(R$string.recommend_sport_coach_setting_3), Integer.valueOf(R$string.recommend_sport_coach_setting_4), Integer.valueOf(R$string.recommend_sport_coach_setting_5)});

    public static final void A(SelectItemDetail selectItemDetail, List<SelectItemDetail> list, int i) {
        int i2;
        selectItemDetail.setSelected(!selectItemDetail.getSelected());
        if (selectItemDetail.getSelected()) {
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int orderIndex = ((SelectItemDetail) it.next()).getOrderIndex();
            while (it.hasNext()) {
                int orderIndex2 = ((SelectItemDetail) it.next()).getOrderIndex();
                if (orderIndex < orderIndex2) {
                    orderIndex = orderIndex2;
                }
            }
            selectItemDetail.setOrderIndex(orderIndex + 1);
        } else {
            selectItemDetail.setOrderIndex(0);
        }
        List<SelectItemDetail> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = list2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((SelectItemDetail) it2.next()).getSelected() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i2 > i) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((SelectItemDetail) obj).getOrderIndex() != 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it3.next();
            if (it3.hasNext()) {
                int orderIndex3 = ((SelectItemDetail) next).getOrderIndex();
                do {
                    Object next2 = it3.next();
                    int orderIndex4 = ((SelectItemDetail) next2).getOrderIndex();
                    if (orderIndex3 > orderIndex4) {
                        next = next2;
                        orderIndex3 = orderIndex4;
                    }
                } while (it3.hasNext());
            }
            SelectItemDetail selectItemDetail2 = (SelectItemDetail) next;
            selectItemDetail2.setSelected(false);
            selectItemDetail2.setOrderIndex(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ff  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@NotNull final Modifier modifier, @Nullable MutableState<GuideIndex> mutableState, @Nullable List<? extends List<SelectItemDetail>> list, @NotNull final Function0<Unit> onClickFinish, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        MutableState<GuideIndex> mutableState2;
        long j;
        List<? extends List<SelectItemDetail>> list2;
        MutableState<GuideIndex> mutableStateMutableStateOf$default;
        int i4;
        List<? extends List<SelectItemDetail>> listEmptyList;
        final MutableState<GuideIndex> mutableState3;
        boolean z;
        Composer composer2;
        int i5;
        int i6;
        RowScopeInstance rowScopeInstance;
        int i7;
        long jColorResource;
        boolean zChanged;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer3;
        final MutableState<GuideIndex> mutableState4;
        final List<? extends List<SelectItemDetail>> list3;
        int i8;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClickFinish, "onClickFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-536276908);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                mutableState2 = mutableState;
                if (composerStartRestartGroup.changed(mutableState2)) {
                    i8 = 32;
                }
                i3 |= i8;
            } else {
                mutableState2 = mutableState;
            }
            i8 = 16;
            i3 |= i8;
        } else {
            mutableState2 = mutableState;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            list2 = list;
            j = 4294967295L;
        } else {
            j = 4294967295L;
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                list2 = list;
                i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
            } else {
                list2 = list;
            }
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClickFinish) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            mutableState4 = mutableState2;
            list3 = list2;
            composer3 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GuideIndex.GUIDE_1, null, 2, null);
                    i3 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                } else {
                    mutableStateMutableStateOf$default = mutableState2;
                }
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                    i4 = i3;
                } else {
                    i4 = i3;
                    listEmptyList = list2;
                }
                mutableState3 = mutableStateMutableStateOf$default;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                }
                i4 = i3;
                listEmptyList = list2;
                mutableState3 = mutableState2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-536276908, i4, -1, "com.heytap.sports.recommend.ui.PreAndNextButton (SettingGuide.kt:225)");
            }
            float f = 16;
            int i10 = i4;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(modifier, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(24), 2, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            final GuideIndex value = mutableState3.getValue();
            boolean z2 = value != GuideIndex.GUIDE_1;
            String strStringResource = StringResources_androidKt.stringResource(R$string.recommend_next_topic, composerStartRestartGroup, 0);
            List<SelectItemDetail> list4 = listEmptyList.get(value.getValue());
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                z = false;
                if (value != GuideIndex.GUIDE_END) {
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z2) {
                }
                composer2.endReplaceGroup();
                Modifier modifierClip = ClipKt.clip(SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m4370constructorimpl(44)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(100)));
                if (z) {
                }
                Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(modifierClip, jColorResource, null, 2, null);
                if (((i10 & 112) ^ 48) <= i6) {
                    zChanged = ((((i10 & 112) ^ 48) <= i6 && composer2.changed(mutableState3)) || (i10 & 48) == i6) | composer2.changed(value.ordinal()) | ((i10 & 7168) == 2048);
                    objRememberedValue = composer2.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.c7i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.recommend.ui.a.n(value, onClickFinish, mutableState3);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                        boolean z3 = z;
                        Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(ClickableKt.m236clickableXHw0xAI$default(modifierM202backgroundbw27NRU$default, z3, null, null, (Function0) objRememberedValue, 6, null), null, false, i5, null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        composer2.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, i7);
                        composer2.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default);
                        if (composer2.getApplier() == null) {
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composer3 = composer2;
                            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, !z3 ? ColorKt.Color(j) : Color.m2058copywmQWz5c$default(ColorKt.Color(j), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, new FontWeight(500), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                            composer3.endReplaceableGroup();
                            composer3.endNode();
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            composer3.endNode();
                            composer3.endReplaceableGroup();
                            composer3.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            mutableState4 = mutableState3;
                            list3 = listEmptyList;
                        }
                    }
                } else {
                    zChanged = ((((i10 & 112) ^ 48) <= i6 && composer2.changed(mutableState3)) || (i10 & 48) == i6) | composer2.changed(value.ordinal()) | ((i10 & 7168) == 2048);
                    objRememberedValue = composer2.rememberedValue();
                    if (zChanged) {
                    }
                }
            } else {
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    if (((SelectItemDetail) it.next()).getSelected()) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (value != GuideIndex.GUIDE_END) {
                    composerStartRestartGroup.startReplaceGroup(-1136165381);
                    strStringResource = StringResources_androidKt.stringResource(R$string.recommend_start_finish, composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1143565422);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z2) {
                    composer2 = composerStartRestartGroup;
                    i5 = 3;
                    i6 = 32;
                    rowScopeInstance = rowScopeInstance2;
                    i7 = 6;
                    composer2.startReplaceGroup(-1143565422);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1136025602);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    rowScopeInstance = rowScopeInstance2;
                    Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance2, companion3, 1.0f, false, 2, null), Dp.m4370constructorimpl(44)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(100))), ColorResources_androidKt.colorResource(R$color.health_base_black_8alpha, composerStartRestartGroup, 0), null, 2, null);
                    boolean zChanged2 = composerStartRestartGroup.changed(value.ordinal()) | ((((i10 & 112) ^ 48) > 32 && composerStartRestartGroup.changed(mutableState3)) || (i10 & 48) == 32);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.b7i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.recommend.ui.a.m(value, mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierWrapContentSize$default2 = SizeKt.wrapContentSize$default(ClickableKt.m236clickableXHw0xAI$default(modifierM202backgroundbw27NRU$default2, false, null, null, (Function0) objRememberedValue2, 7, null), null, false, 3, null);
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default2);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    i6 = 32;
                    i5 = 3;
                    i7 = 6;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.recommend_pre_topic, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, new FontWeight(500), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion3, Dp.m4370constructorimpl(8)), composer2, 6);
                }
                composer2.endReplaceGroup();
                Modifier modifierClip2 = ClipKt.clip(SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m4370constructorimpl(44)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(100)));
                if (z) {
                    composer2.startReplaceGroup(-867888061);
                    jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_guide_next_disable, composer2, 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-867890494);
                    jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.recommend.R$color.recommend_guide_next_enable, composer2, 0);
                    composer2.endReplaceGroup();
                }
                Modifier modifierM202backgroundbw27NRU$default3 = BackgroundKt.m202backgroundbw27NRU$default(modifierClip2, jColorResource, null, 2, null);
                zChanged = ((((i10 & 112) ^ 48) <= i6 && composer2.changed(mutableState3)) || (i10 & 48) == i6) | composer2.changed(value.ordinal()) | ((i10 & 7168) == 2048);
                objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.c7i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.recommend.ui.a.n(value, onClickFinish, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                boolean z32 = z;
                Modifier modifierWrapContentSize$default3 = SizeKt.wrapContentSize$default(ClickableKt.m236clickableXHw0xAI$default(modifierM202backgroundbw27NRU$default3, z32, null, null, (Function0) objRememberedValue, 6, null), null, false, i5, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                composer2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center3, false, composer2, i7);
                composer2.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composer2.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default3);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.useNode();
                } else {
                    composer2.createNode(constructor22);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy3, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                composer3 = composer2;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, !z32 ? ColorKt.Color(j) : Color.m2058copywmQWz5c$default(ColorKt.Color(j), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, new FontWeight(500), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 199680, 0, 131026);
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableState4 = mutableState3;
                list3 = listEmptyList;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d7i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.recommend.ui.a.o(modifier, mutableState4, list3, onClickFinish, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(GuideIndex guideIndex, MutableState mutableState) {
        GuideIndex guideIndexA = GuideIndex.INSTANCE.a(guideIndex.getValue() - 1);
        if (guideIndexA != null) {
            mutableState.setValue(guideIndexA);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n(GuideIndex guideIndex, Function0 function0, MutableState mutableState) {
        GuideIndex guideIndexA = GuideIndex.INSTANCE.a(guideIndex.getValue() + 1);
        if (guideIndexA != null) {
            mutableState.setValue(guideIndexA);
        }
        if (guideIndex == GuideIndex.GUIDE_END) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit o(Modifier modifier, MutableState mutableState, List list, Function0 function0, int i, int i2, Composer composer, int i3) {
        l(modifier, mutableState, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(String str, List<SelectItemDetail> list, final Function1<? super SelectItemDetail, Unit> function1, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        List<SelectItemDetail> listEmptyList;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final String str3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1182152288);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                listEmptyList = list;
                i3 |= composerStartRestartGroup.changedInstance(listEmptyList) ? 32 : 16;
            }
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                String str4 = i4 == 0 ? "" : str2;
                if (i5 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1182152288, i3, -1, "com.heytap.sports.recommend.ui.SettingGuideItem (SettingGuide.kt:179)");
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Modifier.Companion companion = Modifier.INSTANCE;
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                iq3.d(str4, composerStartRestartGroup, i3 & 14);
                Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
                Arrangement.Horizontal start = arrangement.getStart();
                composerStartRestartGroup.startReplaceableGroup(1098475987);
                MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(start, arrangement.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurementHelper, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                FlowRowScopeInstance flowRowScopeInstance = FlowRowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-2087244626);
                for (final SelectItemDetail selectItemDetail : listEmptyList) {
                    boolean zChangedInstance = ((i3 & 896) == 256) | composerStartRestartGroup.changedInstance(selectItemDetail);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.h7i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.recommend.ui.a.q(function1, selectItemDetail);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    iq3.f(selectItemDetail, (Function0) objRememberedValue, composerStartRestartGroup, 0);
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
                str3 = str4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
            }
            final List<SelectItemDetail> list2 = listEmptyList;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.y6i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.recommend.ui.a.r(str3, list2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        listEmptyList = list;
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i3 & 147) == 146) {
            if (i4 == 0) {
            }
            if (i5 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Arrangement arrangement2 = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion3);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                iq3.d(str4, composerStartRestartGroup, i3 & 14);
                Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion3, 0.0f, 1, null), null, false, 3, null);
                Arrangement.Horizontal start2 = arrangement2.getStart();
                composerStartRestartGroup.startReplaceableGroup(1098475987);
                MeasurePolicy measurePolicyRowMeasurementHelper2 = FlowLayoutKt.rowMeasurementHelper(start2, arrangement2.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurementHelper2, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    FlowRowScopeInstance flowRowScopeInstance2 = FlowRowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-2087244626);
                    while (r0.hasNext()) {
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
                    }
                    str3 = str4;
                }
            }
        }
        final List list22 = listEmptyList;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit q(Function1 function1, SelectItemDetail selectItemDetail) {
        function1.invoke(selectItemDetail);
        return Unit.INSTANCE;
    }

    public static final Unit r(String str, List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        p(str, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(@Nullable MutableState<GuideIndex> mutableState, @NotNull final MutableState<List<List<SelectItemDetail>>> allSelectContentState, @Nullable MutableState<Integer> mutableState2, @Nullable Composer composer, final int i, final int i2) {
        final MutableState<GuideIndex> mutableStateMutableStateOf$default;
        int i3;
        MutableState<Integer> mutableStateMutableStateOf$default2;
        Object objRememberedValue;
        Composer.Companion companion;
        final int i4;
        boolean zChanged;
        Object objRememberedValue2;
        final MutableState<Integer> mutableState3;
        int i5;
        Intrinsics.checkNotNullParameter(allSelectContentState, "allSelectContentState");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1008430313);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mutableStateMutableStateOf$default = mutableState;
                if (composerStartRestartGroup.changed(mutableStateMutableStateOf$default)) {
                    i5 = 4;
                }
                i3 = i5 | i;
            } else {
                mutableStateMutableStateOf$default = mutableState;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            mutableStateMutableStateOf$default = mutableState;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(allSelectContentState) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i2 & 4) == 0) {
                mutableStateMutableStateOf$default2 = mutableState2;
                int i6 = composerStartRestartGroup.changed(mutableStateMutableStateOf$default2) ? 256 : 128;
                i3 |= i6;
            } else {
                mutableStateMutableStateOf$default2 = mutableState2;
            }
            i3 |= i6;
        } else {
            mutableStateMutableStateOf$default2 = mutableState2;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            mutableState3 = mutableStateMutableStateOf$default2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GuideIndex.GUIDE_1, null, 2, null);
                    i3 &= -15;
                }
                if ((i2 & 4) != 0) {
                    mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    i3 &= -897;
                }
                final MutableState<Integer> mutableState4 = mutableStateMutableStateOf$default2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1008430313, i3, -1, "com.heytap.sports.recommend.ui.SettingGuideView (SettingGuide.kt:129)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(GuideIndex.GUIDE_1, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState5 = (MutableState) objRememberedValue;
                i4 = ((GuideIndex) mutableState5.getValue()).compareTo(mutableStateMutableStateOf$default.getValue()) <= 0 ? 1 : -1;
                GuideIndex value = mutableStateMutableStateOf$default.getValue();
                zChanged = composerStartRestartGroup.changed(i4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.x6i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return com.heytap.sports.recommend.ui.a.t(i4, (AnimatedContentTransitionScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                AnimatedContentKt.AnimatedContent(value, null, (Function1) objRememberedValue2, null, null, null, ComposableLambdaKt.rememberComposableLambda(-365967192, true, new Function4() { // from class: com.oplus.aiunit.vision.z6i
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return com.heytap.sports.recommend.ui.a.w(mutableState5, allSelectContentState, mutableState4, (AnimatedContentScope) obj, (GuideIndex) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 58);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableState3 = mutableState4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                final MutableState mutableState42 = mutableStateMutableStateOf$default2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                final MutableState mutableState52 = (MutableState) objRememberedValue;
                if (((GuideIndex) mutableState52.getValue()).compareTo(mutableStateMutableStateOf$default.getValue()) <= 0) {
                }
                GuideIndex value2 = mutableStateMutableStateOf$default.getValue();
                zChanged = composerStartRestartGroup.changed(i4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.x6i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return com.heytap.sports.recommend.ui.a.t(i4, (AnimatedContentTransitionScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    AnimatedContentKt.AnimatedContent(value2, null, (Function1) objRememberedValue2, null, null, null, ComposableLambdaKt.rememberComposableLambda(-365967192, true, new Function4() { // from class: com.oplus.aiunit.vision.z6i
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return com.heytap.sports.recommend.ui.a.w(mutableState52, allSelectContentState, mutableState42, (AnimatedContentScope) obj, (GuideIndex) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572864, 58);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    mutableState3 = mutableState42;
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.a7i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.recommend.ui.a.z(mutableStateMutableStateOf$default, allSelectContentState, mutableState3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ContentTransform t(final int i, AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        ContentTransform contentTransform = new ContentTransform(EnterExitTransitionKt.slideInVertically$default(null, new Function1() { // from class: com.oplus.aiunit.vision.e7i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(com.heytap.sports.recommend.ui.a.u(i, ((Integer) obj).intValue()));
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.slideOutVertically$default(null, new Function1() { // from class: com.oplus.aiunit.vision.f7i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(com.heytap.sports.recommend.ui.a.v(i, ((Integer) obj).intValue()));
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), 0.0f, AnimatedContentKt.SizeTransform$default(false, null, 2, null), 4, null);
        contentTransform.setTargetContentZIndex(1.0f);
        return contentTransform;
    }

    public static final int u(int i, int i2) {
        return i2 * i;
    }

    public static final int v(int i, int i2) {
        return (-i2) * i;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w(MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, AnimatedContentScope AnimatedContent, final GuideIndex selectedIndex, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-365967192, i, -1, "com.heytap.sports.recommend.ui.SettingGuideView.<anonymous> (SettingGuide.kt:148)");
        }
        mutableState.setValue(selectedIndex);
        final List list = (List) mutableState2.getValue();
        String strStringResource = StringResources_androidKt.stringResource(a.get(selectedIndex.getValue()).intValue(), composer, 0);
        List list2 = (List) list.get(selectedIndex.getValue());
        boolean zChangedInstance = composer.changedInstance(list) | composer.changed(mutableState2) | composer.changed(mutableState3) | ((((i & 112) ^ 48) > 32 && composer.changed(selectedIndex.ordinal())) || (i & 48) == 32);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.g7i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.recommend.ui.a.y(selectedIndex, list, mutableState2, mutableState3, (SelectItemDetail) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        p(strStringResource, list2, (Function1) objRememberedValue, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void x(List<? extends List<SelectItemDetail>> list, MutableState<List<List<SelectItemDetail>>> mutableState, MutableState<Integer> mutableState2, GuideIndex guideIndex, SelectItemDetail selectItemDetail) {
        A(selectItemDetail, list.get(guideIndex.getValue()), GuideIndex.INSTANCE.b(guideIndex));
        mutableState.setValue(CollectionsKt.toList(list));
        mutableState2.setValue(Integer.valueOf(mutableState2.getValue().intValue() + 1));
    }

    public static final Unit y(GuideIndex guideIndex, List list, MutableState mutableState, MutableState mutableState2, SelectItemDetail selectItemDetail) {
        Intrinsics.checkNotNullParameter(selectItemDetail, "selectItemDetail");
        x(list, mutableState, mutableState2, guideIndex, selectItemDetail);
        return Unit.INSTANCE;
    }

    public static final Unit z(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, int i, int i2, Composer composer, int i3) {
        s(mutableState, mutableState2, mutableState3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
