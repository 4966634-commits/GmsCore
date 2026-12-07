package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.DividerKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.record.details.bean.RunningPostureVideoEntity;
import com.heytap.sports.record.details.bean.VideoItem;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "", "dataType", "Landroidx/compose/runtime/MutableState;", "", "Lcom/heytap/sports/record/details/bean/RunningPostureVideoEntity;", "videoEntityState", "", "isPreview", "", "d", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/MutableState;ZLandroidx/compose/runtime/Composer;II)V", "Lcom/heytap/sports/record/details/bean/VideoItem;", "list", "f", "(Ljava/util/List;ZLandroidx/compose/runtime/Composer;II)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImproveTrainingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImproveTrainingCard.kt\ncom/heytap/sports/record/details/running/card/ImproveTrainingCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,102:1\n1225#2,6:103\n1225#2,6:188\n77#3:109\n74#4,6:110\n80#4:144\n84#4:151\n73#4,7:152\n80#4:187\n84#4:243\n78#5,11:116\n91#5:150\n78#5,11:159\n78#5,11:200\n91#5:236\n91#5:242\n456#6,8:127\n464#6,3:141\n467#6,3:147\n456#6,8:170\n464#6,3:184\n456#6,8:211\n464#6,3:225\n467#6,3:233\n467#6,3:239\n3737#7,6:135\n3737#7,6:178\n3737#7,6:219\n154#8:145\n154#8:146\n154#8:229\n154#8:230\n154#8:231\n154#8:232\n154#8:238\n87#9,6:194\n93#9:228\n97#9:237\n*S KotlinDebug\n*F\n+ 1 ImproveTrainingCard.kt\ncom/heytap/sports/record/details/running/card/ImproveTrainingCardKt\n*L\n50#1:103,6\n75#1:188,6\n58#1:109\n58#1:110,6\n58#1:144\n58#1:151\n70#1:152,7\n70#1:187\n70#1:243\n58#1:116,11\n58#1:150\n70#1:159,11\n71#1:200,11\n71#1:236\n70#1:242\n58#1:127,8\n58#1:141,3\n58#1:147,3\n70#1:170,8\n70#1:184,3\n71#1:211,8\n71#1:225,3\n71#1:233,3\n70#1:239,3\n58#1:135,6\n70#1:178,6\n71#1:219,6\n60#1:145\n62#1:146\n87#1:229\n88#1:230\n89#1:231\n92#1:232\n96#1:238\n71#1:194,6\n71#1:228\n71#1:237\n*E\n"})
/* loaded from: classes7.dex */
public final class q5a {
    /* JADX WARN: Removed duplicated region for block: B:107:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@Nullable String str, @Nullable String str2, int i, @NotNull final MutableState<List<RunningPostureVideoEntity>> videoEntityState, boolean z, @Nullable Composer composer, final int i2, final int i3) {
        String str3;
        int i4;
        String str4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        Iterator<RunningPostureVideoEntity> it;
        List<VideoItem> videoList;
        List<VideoItem> list;
        int i9;
        String str5;
        final int i10;
        final String str6;
        final String str7;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(videoEntityState, "videoEntityState");
        Composer composerStartRestartGroup = composer.startRestartGroup(-650600945);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            str3 = str;
        } else if ((i2 & 6) == 0) {
            str3 = str;
            i4 = (composerStartRestartGroup.changed(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                str4 = str2;
                i4 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    i6 = i;
                    i4 |= composerStartRestartGroup.changed(i6) ? 256 : 128;
                }
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    i4 |= composerStartRestartGroup.changed(videoEntityState) ? 2048 : 1024;
                }
                i7 = i3 & 16;
                if (i7 == 0) {
                    if ((i2 & 24576) == 0) {
                        z2 = z;
                        i4 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
                    }
                    if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i11 != 0) {
                            str3 = "";
                        }
                        String str8 = i12 == 0 ? "" : str4;
                        i8 = i5 == 0 ? 0 : i6;
                        boolean z4 = i7 == 0 ? false : z2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-650600945, i4, -1, "com.heytap.sports.record.details.running.card.ImproveTrainingCard (ImproveTrainingCard.kt:48)");
                        }
                        if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                            composerStartRestartGroup.updateRememberedValue(videoEntityState);
                        }
                        it = videoEntityState.getValue().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                videoList = null;
                                break;
                            }
                            RunningPostureVideoEntity next = it.next();
                            if (next.getDataType() == i8) {
                                videoList = next.getVideoList();
                                break;
                            }
                        }
                        list = videoList;
                        if (list != null || list.isEmpty()) {
                            i9 = i8;
                            str5 = str3;
                            composerStartRestartGroup.startReplaceGroup(1132799315);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1837732374);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierA = vch.a(companion, (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
                            composerStartRestartGroup.startReplaceableGroup(-483455358);
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion2.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierA);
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
                            str5 = str3;
                            int i13 = i4;
                            i9 = i8;
                            xre.c(str5, null, 0, 0L, false, composerStartRestartGroup, (i4 & 14) | 24576, 14);
                            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composerStartRestartGroup, 6);
                            xre.e(str8, null, composerStartRestartGroup, (i13 >> 3) & 14, 2);
                            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(18)), composerStartRestartGroup, 6);
                            f(videoList, z4, composerStartRestartGroup, (i13 >> 9) & 112, 0);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i10 = i9;
                        str6 = str8;
                        str7 = str5;
                        z3 = z4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str7 = str3;
                        str6 = str4;
                        i10 = i6;
                        z3 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n5a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return q5a.e(str7, str6, i10, videoEntityState, z3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                z2 = z;
                if ((i4 & 9363) == 9362) {
                    if (i11 != 0) {
                    }
                    if (i12 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                    }
                    it = videoEntityState.getValue().iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    list = videoList;
                    if (list != null) {
                        i9 = i8;
                        str5 = str3;
                        composerStartRestartGroup.startReplaceGroup(1132799315);
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        i10 = i9;
                        str6 = str8;
                        str7 = str5;
                        z3 = z4;
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i6 = i;
            if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            z2 = z;
            if ((i4 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        str4 = str2;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        z2 = z;
        if ((i4 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit e(String str, String str2, int i, MutableState mutableState, boolean z, int i2, int i3, Composer composer, int i4) {
        d(str, str2, i, mutableState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final List<VideoItem> list, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        int size;
        final int i5;
        final boolean z3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1700588965);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = 2 & i2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                int i7 = 0;
                boolean z4 = i6 == 0 ? false : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1700588965, i4, -1, "com.heytap.sports.record.details.running.card.TrainingCourseItem (ImproveTrainingCard.kt:67)");
                }
                size = list.size();
                i5 = 0;
                while (i5 < size) {
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Vertical top = arrangement.getTop();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, i7);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i7);
                    int i8 = i7;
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i8));
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically = companion2.getCenterVertically();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(i5);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.o5a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return q5a.g(list, i5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i8);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
                    Composer composer3 = composerStartRestartGroup;
                    o1a.c(list.get(i5).getPreview(), ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(88)), Dp.m4370constructorimpl(52)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(4))), z4, composer3, (i4 << 3) & 896, 0);
                    boolean z5 = z4;
                    int i9 = i4;
                    xre.c(list.get(i5).getName(), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 0.0f, 14, null), 0, 0L, false, composer3, 48, 28);
                    Composer composer4 = composer3;
                    composer4.endReplaceableGroup();
                    composer4.endNode();
                    composer4.endReplaceableGroup();
                    composer4.endReplaceableGroup();
                    if (i5 != CollectionsKt.getLastIndex(list)) {
                        composer4.startReplaceGroup(-629768448);
                        float f = 10;
                        DividerKt.m1316DivideroMI9zvI(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), ColorKt.Color(0, 0, 0, 20), 0.0f, 0.0f, composer4, 6, 12);
                        composer4 = composer4;
                    } else {
                        composer4.startReplaceGroup(-633549921);
                    }
                    composer4.endReplaceGroup();
                    composer4.endReplaceableGroup();
                    composer4.endNode();
                    composer4.endReplaceableGroup();
                    composer4.endReplaceableGroup();
                    i5++;
                    z4 = z5;
                    i7 = 0;
                    composerStartRestartGroup = composer4;
                    i4 = i9;
                }
                z3 = z4;
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p5a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return q5a.h(list, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        z2 = z;
        i4 = i3;
        if ((i4 & 19) == 18) {
            int i72 = 0;
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            size = list.size();
            i5 = 0;
            while (i5 < size) {
            }
            z3 = z4;
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit g(List list, int i) {
        v1.a.a("/sports/RunningPostureVideoActivity", MapsKt.mutableMapOf(TuplesKt.to("videoUrl", ((VideoItem) list.get(i)).getVideo()), TuplesKt.to("videoTitle", ((VideoItem) list.get(i)).getName())));
        return Unit.INSTANCE;
    }

    public static final Unit h(List list, boolean z, int i, int i2, Composer composer, int i3) {
        f(list, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
