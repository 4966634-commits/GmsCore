package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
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
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/zmg;", "Lcom/oplus/aiunit/vision/g51;", "Lcom/oplus/aiunit/vision/tbf;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "itemModel", "", "d", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Lcom/oplus/aiunit/vision/tbf;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecords60sDataItemBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Records60sDataItemBinder.kt\ncom/heytap/health/cardiovascular/adapter/binder/Records60sDataItemBinder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1#1,190:1\n774#2:191\n865#2,2:192\n1869#2:277\n1870#2:280\n256#3,2:194\n256#3,2:196\n256#3,2:198\n74#4,6:200\n80#4:234\n84#4:290\n78#5,11:206\n78#5,11:248\n91#5:284\n91#5:289\n456#6,8:217\n464#6,3:231\n456#6,8:259\n464#6,3:273\n467#6,3:281\n467#6,3:286\n3737#7,6:225\n3737#7,6:267\n164#8:235\n154#8:236\n154#8:237\n154#8:238\n154#8:278\n154#8:279\n64#9,9:239\n73#9:276\n77#9:285\n*S KotlinDebug\n*F\n+ 1 Records60sDataItemBinder.kt\ncom/heytap/health/cardiovascular/adapter/binder/Records60sDataItemBinder\n*L\n102#1:191\n102#1:192,2\n146#1:277\n146#1:280\n126#1:194,2\n171#1:196,2\n183#1:198,2\n128#1:200,6\n128#1:234\n128#1:290\n128#1:206,11\n139#1:248,11\n139#1:284\n128#1:289\n128#1:217,8\n128#1:231,3\n139#1:259,8\n139#1:273,3\n139#1:281,3\n128#1:286,3\n128#1:225,6\n139#1:267,6\n136#1:235\n142#1:236\n143#1:237\n144#1:238\n157#1:278\n159#1:279\n139#1:239,9\n139#1:276\n139#1:285\n*E\n"})
/* loaded from: classes8.dex */
public final class zmg extends g51<tbf> {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(List list, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678538037, i, -1, "com.heytap.health.cardiovascular.adapter.binder.Records60sDataItemBinder.onBind.<anonymous> (Records60sDataItemBinder.kt:127)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int i2 = 0;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), Color.m2058copywmQWz5c$default(jColorResource, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer, 0);
            Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(companion, null, false, 3, null);
            float f = 12;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(modifierWrapContentHeight$default2, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
            float f2 = 4;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl(f2));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_42 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl(8));
            composer.startReplaceableGroup(1098475987);
            MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(horizontalOrVerticalM463spacedBy0680j_4, horizontalOrVerticalM463spacedBy0680j_42, Integer.MAX_VALUE, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurementHelper, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            FlowRowScopeInstance flowRowScopeInstance = FlowRowScopeInstance.INSTANCE;
            composer.startReplaceGroup(-1271046158);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
                long sp = TextUnitKt.getSp(14);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, i2);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                TextKt.m1514Text4IGK_g(str, PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(Modifier.INSTANCE, Color.m2058copywmQWz5c$default(jColorResource, 0.04f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jM2058copywmQWz5c$default, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer, 0, 0, 65532);
                i2 = i2;
                jColorResource = jColorResource;
                f = f;
                f2 = f2;
            }
            composer.endReplaceGroup();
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

    @Override // com.oplus.aiunit.vision.g51
    public int a() {
        return com.heytap.health.cardiovascular.R$layout.health_cardiovascular_item_records_60s;
    }

    @Override // com.oplus.aiunit.vision.g51
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(@NotNull RecyclerView.ViewHolder viewHolder, @NotNull tbf itemModel) {
        int size;
        final List<String> listE;
        int size2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        AssessmentRecord recordData = itemModel.getRecordData();
        boolean isFirstItem = itemModel.getIsFirstItem();
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, oth.a(viewHolder.itemView.getContext(), isFirstItem ? 16.0f : 12.0f), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            viewHolder.itemView.setLayoutParams(marginLayoutParams);
        }
        String strF = z45.h(z45.t(recordData.getTimestamp())) ? z45.F(recordData.getTimestamp()) : z45.I(recordData.getTimestamp());
        ((TextView) viewHolder.itemView.findViewById(com.heytap.health.cardiovascular.R$id.tv_title)).setText(strF);
        TextView textView = (TextView) viewHolder.itemView.findViewById(com.heytap.health.cardiovascular.R$id.tv_risk_content);
        TextView textView2 = (TextView) viewHolder.itemView.findViewById(com.heytap.health.cardiovascular.R$id.tv_title_hint);
        if (itemModel.c()) {
            QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
            size2 = companion.d(recordData).size();
            Context context = viewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            listE = companion.e(context, recordData);
            size = listE.size();
        } else {
            b.Companion companion2 = com.heytap.health.cardiovascular.util.b.INSTANCE;
            int i = !companion2.o(recordData) ? 10 : 8;
            Context context2 = viewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            List<String> listJ = companion2.j(context2, recordData);
            List<y4h> listI = companion2.i(recordData);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (((y4h) obj).getIsRisk()) {
                    arrayList.add(obj);
                }
            }
            int size3 = arrayList.size();
            b.Companion companion3 = com.heytap.health.cardiovascular.util.b.INSTANCE;
            String focusMeasurementItems = recordData.getFocusMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(focusMeasurementItems, "getFocusMeasurementItems(...)");
            size = size3 + b.Companion.w(companion3, focusMeasurementItems, false, 2, null).size();
            listE = listJ;
            size2 = i;
        }
        View viewFindViewById = viewHolder.itemView.findViewById(com.heytap.health.cardiovascular.R$id.risk_item_compose_content);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ComposeView composeView = (ComposeView) viewFindViewById;
        if (size > 0) {
            textView.setTextColor(ColorKt.m2113toArgb8_81llA(ColorKt.Color(4294055776L)));
            textView.setText(viewHolder.itemView.getContext().getResources().getQuantityString(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_records_unusual_content, size, String.valueOf(size)));
            if (isFirstItem) {
                textView.setTextSize(20.0f);
                textView2.setText(viewHolder.itemView.getContext().getResources().getQuantityString(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_records_item_measure_count, size2, String.valueOf(size2)));
                composeView.setVisibility(0);
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-678538037, true, new Function2() { // from class: com.oplus.aiunit.vision.ymg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return zmg.e(listE, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
            } else {
                textView.setTextSize(14.0f);
                textView2.setText(CollectionsKt.joinToString$default(listE, "\n", null, null, 0, null, null, 62, null));
                composeView.setVisibility(8);
            }
        } else {
            textView.setTextSize(14.0f);
            textView.setText(viewHolder.itemView.getContext().getString(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_v2_result_normal));
            textView.setTextColor(viewHolder.itemView.getContext().getColor(com.heytap.health.health_base.R$color.health_base_black));
            textView2.setText(viewHolder.itemView.getContext().getResources().getQuantityString(com.heytap.health.cardiovascular.R$plurals.health_cardiovascular_60s_v2_records_item_measure_count, size2, String.valueOf(size2)));
            composeView.setVisibility(8);
        }
        viewHolder.itemView.setContentDescription(strF + " " + ((Object) textView.getText()));
    }
}
