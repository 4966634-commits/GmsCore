package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.annotation.StringRes;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.eqc;
import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/QuicklyCheckupDescriptionV2Activity")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000eJC\u0010\u0017\u001a\u00020\u0006*\u00020\u00102.\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001c\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u0006*\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u000bR!\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010+R!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010+R!\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b1\u0010+¨\u00064"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionV2Activity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "finish", "Ra", "(Landroidx/compose/runtime/Composer;I)V", "Ua", "Landroidx/compose/foundation/layout/ColumnScope;", "Ljava/util/LinkedHashMap;", "", "", "Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionV2Activity$a;", "Lkotlin/collections/LinkedHashMap;", "dataList", "Pa", "(Landroidx/compose/foundation/layout/ColumnScope;Ljava/util/LinkedHashMap;Landroidx/compose/runtime/Composer;I)V", "lastPosition", "titleId", "items", "Ma", "(Landroidx/compose/foundation/layout/ColumnScope;IILjava/util/List;Landroidx/compose/runtime/Composer;I)V", "Ka", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/ey2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "db", "()Lcom/oplus/aiunit/vision/ey2;", "curDeviceAbility", "j", "fb", "noBindDevice", "k", "cb", "()Ljava/util/List;", "cardioItems", CmcdData.STREAM_TYPE_LIVE, "gb", "sleepItems", CmcdData.OBJECT_TYPE_MANIFEST, "eb", "hrvItems", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupDescriptionV2Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupDescriptionV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionV2Activity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,342:1\n73#2,7:343\n80#2:378\n84#2:383\n74#2,6:385\n80#2:419\n84#2:426\n74#2,6:431\n80#2:465\n84#2:520\n74#2,6:524\n80#2:558\n84#2:563\n78#3,11:350\n91#3:382\n78#3,11:391\n91#3:425\n78#3,11:437\n78#3,11:480\n91#3:513\n91#3:519\n78#3,11:530\n91#3:562\n456#4,8:361\n464#4,3:375\n467#4,3:379\n456#4,8:402\n464#4,3:416\n467#4,3:422\n456#4,8:448\n464#4,3:462\n456#4,8:491\n464#4,3:505\n467#4,3:510\n467#4,3:516\n456#4,8:541\n464#4,3:555\n467#4,3:559\n3737#5,6:369\n3737#5,6:410\n3737#5,6:456\n3737#5,6:499\n3737#5,6:549\n154#6:384\n154#6:420\n154#6:421\n154#6:429\n154#6:430\n154#6:468\n164#6:469\n154#6:470\n154#6:477\n154#6:509\n154#6:521\n154#6:522\n154#6:523\n216#7,2:427\n1878#8,2:466\n1880#8:515\n1225#9,6:471\n91#10,2:478\n93#10:508\n97#10:514\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupDescriptionV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionV2Activity\n*L\n89#1:343,7\n89#1:378\n89#1:383\n121#1:385,6\n121#1:419\n121#1:426\n268#1:431,6\n268#1:465\n268#1:520\n95#1:524,6\n95#1:558\n95#1:563\n89#1:350,11\n89#1:382\n121#1:391,11\n121#1:425\n268#1:437,11\n287#1:480,11\n287#1:513\n268#1:519\n95#1:530,11\n95#1:562\n89#1:361,8\n89#1:375,3\n89#1:379,3\n121#1:402,8\n121#1:416,3\n121#1:422,3\n268#1:448,8\n268#1:462,3\n287#1:491,8\n287#1:505,3\n287#1:510,3\n268#1:516,3\n95#1:541,8\n95#1:555,3\n95#1:559,3\n89#1:369,6\n121#1:410,6\n268#1:456,6\n287#1:499,6\n95#1:549,6\n121#1:384\n128#1:420\n148#1:421\n266#1:429\n273#1:430\n282#1:468\n283#1:469\n289#1:470\n303#1:477\n317#1:509\n324#1:521\n338#1:522\n99#1:523\n250#1:427,2\n276#1:466,2\n276#1:515\n294#1:471,6\n287#1:478,2\n287#1:508\n287#1:514\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDescriptionV2Activity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy curDeviceAbility = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q9f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupDescriptionV2Activity.bb();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy noBindDevice = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t9f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(QuicklyCheckupDescriptionV2Activity.jb());
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cardioItems = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u9f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupDescriptionV2Activity.Wa(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepItems = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v9f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupDescriptionV2Activity.lb(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy hrvItems = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w9f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return QuicklyCheckupDescriptionV2Activity.hb(this.i);
        }
    });

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionV2Activity$a;", "", "", "strId", "Lkotlin/Function0;", "", "clickBlock", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity$a, reason: from toString */
    public static final /* data */ class DescriptionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int strId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> clickBlock;

        public DescriptionItem(@StringRes int i, @NotNull Function0<Unit> clickBlock) {
            Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
            this.strId = i;
            this.clickBlock = clickBlock;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.clickBlock;
        }

        /* renamed from: b, reason: from getter */
        public final int getStrId() {
            return this.strId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionItem)) {
                return false;
            }
            DescriptionItem descriptionItem = (DescriptionItem) other;
            return this.strId == descriptionItem.strId && Intrinsics.areEqual(this.clickBlock, descriptionItem.clickBlock);
        }

        public int hashCode() {
            return (Integer.hashCode(this.strId) * 31) + this.clickBlock.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionItem(strId=" + this.strId + ", clickBlock=" + this.clickBlock + ")";
        }
    }

    public static final Unit La(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, ColumnScope columnScope, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionV2Activity.Ka(columnScope, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Na(DescriptionItem descriptionItem, int i, int i2, QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        descriptionItem.a().invoke();
        String string = quicklyCheckupDescriptionV2Activity.getString(descriptionItem.getStrId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        u03.a.t(i + i2 + 1, string);
        return Unit.INSTANCE;
    }

    public static final Unit Oa(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, ColumnScope columnScope, int i, int i2, List list, int i3, Composer composer, int i4) {
        quicklyCheckupDescriptionV2Activity.Ma(columnScope, i, i2, list, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Qa(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, ColumnScope columnScope, LinkedHashMap linkedHashMap, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionV2Activity.Pa(columnScope, linkedHashMap, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Sa(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-266487134, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.Descriptions.<anonymous>.<anonymous> (QuicklyCheckupDescriptionV2Activity.kt:94)");
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(dv0.c(Modifier.INSTANCE), 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            quicklyCheckupDescriptionV2Activity.Ua(composer, 0);
            quicklyCheckupDescriptionV2Activity.Pa(columnScopeInstance, MapsKt.linkedMapOf(TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_v2_description_cardio_label), quicklyCheckupDescriptionV2Activity.cb()), TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_v2_description_sleep_label), quicklyCheckupDescriptionV2Activity.gb()), TuplesKt.to(Integer.valueOf(R$string.health_cardiovascular_60s_v2_description_hrv_label), quicklyCheckupDescriptionV2Activity.eb())), composer, 6);
            quicklyCheckupDescriptionV2Activity.Ka(columnScopeInstance, composer, 6);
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

    public static final Unit Ta(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionV2Activity.Ra(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Va(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionV2Activity.Ua(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List Wa(final QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        List listMutableListOf = CollectionsKt.mutableListOf(new DescriptionItem(R$string.health_cardiovascular_ecg_title, new Function0() { // from class: com.oplus.aiunit.vision.j9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.ab();
            }
        }), new DescriptionItem(R$string.health_cardiovascular_60s_v2_description_heart_rate_title, new Function0() { // from class: com.oplus.aiunit.vision.k9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.Xa(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_blood_oxygen_title, new Function0() { // from class: com.oplus.aiunit.vision.l9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.Ya(this.i);
            }
        }));
        if (!quicklyCheckupDescriptionV2Activity.db().t0()) {
            listMutableListOf.add(new DescriptionItem(R$string.health_cardiovascular_60s_v2_description_vascular_age_title_v2, new Function0() { // from class: com.oplus.aiunit.vision.m9f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuicklyCheckupDescriptionV2Activity.Za(this.i);
                }
            }));
        }
        return CollectionsKt.toList(listMutableListOf);
    }

    public static final Unit Xa(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/heartrate/HeartRateDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit Ya(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/bloodoxygen/BloodOxygenDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit Za(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/cardiovascular/VascularDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit ab() {
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OperationWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("jumpUrl", "ecg/index.html?page=EcgExplaination");
        contextA.startActivity(intent);
        return Unit.INSTANCE;
    }

    public static final ey2 bb() {
        return gy2.b(lo4.managerApi.getCurrActiveMac());
    }

    public static final List hb(final QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        return CollectionsKt.listOf(new DescriptionItem(R$string.health_cardiovascular_60s_v2_hrv_state_title, new Function0() { // from class: com.oplus.aiunit.vision.x9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.ib(this.i);
            }
        }));
    }

    public static final Unit ib(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/hrv/StressDetailDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final boolean jb() {
        return lo4.managerApi.h() == null;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit kb(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(160799741, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.onCreate.<anonymous> (QuicklyCheckupDescriptionV2Activity.kt:68)");
            }
            quicklyCheckupDescriptionV2Activity.Ra(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final List lb(final QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        List listMutableListOf = CollectionsKt.mutableListOf(new DescriptionItem(R$string.health_cardiovascular_sleep_score_title, new Function0() { // from class: com.oplus.aiunit.vision.y9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.mb(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_wrist_temp_title, new Function0() { // from class: com.oplus.aiunit.vision.z9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.nb(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_60s_v2_sleep_base_hr_title, new Function0() { // from class: com.oplus.aiunit.vision.aaf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionV2Activity.ob(this.i);
            }
        }));
        if (!quicklyCheckupDescriptionV2Activity.db().r4()) {
            listMutableListOf.add(1, new DescriptionItem(R$string.health_cardiovascular_60s_v2_description_sleep_snore_title, new Function0() { // from class: com.oplus.aiunit.vision.g9f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QuicklyCheckupDescriptionV2Activity.pb(this.i);
                }
            }));
        }
        return CollectionsKt.toList(listMutableListOf);
    }

    public static final Unit mb(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/sleep/SleepScoreDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit nb(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/wrist_temperature/WristTemperatureDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit ob(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/heartrate/HeartRateDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    public static final Unit pb(QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity) {
        u1.c().a("/sleep/SleepSnoreDescriptionActivity").navigation(quicklyCheckupDescriptionV2Activity);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ka(@NotNull final ColumnScope columnScope, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(1124177649);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(columnScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1124177649, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.BottomDesText (QuicklyCheckupDescriptionV2Activity.kt:327)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_footer_hint, composerStartRestartGroup, 0);
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_color_text_black_4D, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(12);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strStringResource, columnScope.align(PaddingKt.m555paddingVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(20)), Alignment.INSTANCE.getCenterHorizontally()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.o9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionV2Activity.La(this.i, columnScope, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ma(@NotNull final ColumnScope columnScope, final int i, final int i2, @NotNull final List<DescriptionItem> items, @Nullable Composer composer, final int i3) {
        long j;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Composer composerStartRestartGroup = composer.startRestartGroup(-330898716);
        int i4 = (i3 & 48) == 0 ? (composerStartRestartGroup.changed(i) ? 32 : 16) | i3 : i3;
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(items) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(this) ? 16384 : 8192;
        }
        if ((i4 & 9361) == 9360 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-330898716, i4, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.DescriptionItemCard (QuicklyCheckupDescriptionV2Activity.kt:257)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composerStartRestartGroup, 0);
            ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_white, composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(i2, composerStartRestartGroup, (i4 >> 6) & 14);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            long j2 = jColorResource;
            long sp = TextUnitKt.getSp(12);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            int i5 = i4;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(8)), jM2058copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            composerStartRestartGroup = composerStartRestartGroup;
            float f2 = 0.0f;
            Object obj = null;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12)));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            int i6 = 0;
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
            composerStartRestartGroup.startReplaceGroup(1896116491);
            final int i7 = 0;
            for (Object obj2 : items) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final DescriptionItem descriptionItem = (DescriptionItem) obj2;
                if (i7 > 0) {
                    composerStartRestartGroup.startReplaceGroup(-1400155178);
                    j = j2;
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, 1, obj), Dp.m4370constructorimpl(f), f2, 2, obj), Dp.m4370constructorimpl((float) 0.33d)), Color.m2058copywmQWz5c$default(j, 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, i6);
                } else {
                    j = j2;
                    composerStartRestartGroup.startReplaceGroup(-1411699888);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                float f3 = f;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion3, Dp.m4370constructorimpl(50)), 0.0f, 1, null);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion4 = Composer.INSTANCE;
                if (objRememberedValue == companion4.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                boolean zChanged = composerStartRestartGroup.changed(descriptionItem) | ((i5 & 112) == 32) | composerStartRestartGroup.changed(i7) | composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion4.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.r9f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QuicklyCheckupDescriptionV2Activity.Na(descriptionItem, i, i7, this);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, mutableInteractionSource, null, true, null, null, (Function0) objRememberedValue2, 24, null), Dp.m4370constructorimpl(f3), 0.0f, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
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
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion5.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(descriptionItem.getStrId(), composerStartRestartGroup, 0);
                long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(j, 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
                long sp2 = TextUnitKt.getSp(16);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                Composer composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jM2058copywmQWz5c$default2, sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), composer2, 0);
                i6 = 0;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_cardiovascular_arrow_right, composer2, 0), "", hw0.b(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(24))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                composerStartRestartGroup = composer2;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                f = f3;
                i7 = i8;
                obj = null;
                f2 = 0.0f;
                j2 = j;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.s9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return QuicklyCheckupDescriptionV2Activity.Oa(this.i, columnScope, i, i2, items, i3, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Pa(@NotNull ColumnScope columnScope, @NotNull final LinkedHashMap<Integer, List<DescriptionItem>> dataList, @Nullable Composer composer, final int i) {
        final QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity;
        final ColumnScope columnScope2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2076855769);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(columnScope) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(dataList) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            quicklyCheckupDescriptionV2Activity = this;
            columnScope2 = columnScope;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2076855769, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.DescriptionItemList (QuicklyCheckupDescriptionV2Activity.kt:247)");
            }
            int size = 0;
            for (Map.Entry<Integer, List<DescriptionItem>> entry : dataList.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<DescriptionItem> value = entry.getValue();
                QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity2 = this;
                quicklyCheckupDescriptionV2Activity2.Ma(columnScope, size, iIntValue, value, composerStartRestartGroup, (i2 & 14) | (57344 & (i2 << 6)));
                size += value.size();
                this = quicklyCheckupDescriptionV2Activity2;
            }
            quicklyCheckupDescriptionV2Activity = this;
            columnScope2 = columnScope;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionV2Activity.Qa(this.i, columnScope2, dataList, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(showBackground = true)
    public final void Ra(@Nullable Composer composer, final int i) {
        int i2;
        final QuicklyCheckupDescriptionV2Activity quicklyCheckupDescriptionV2Activity;
        Composer composerStartRestartGroup = composer.startRestartGroup(1120014784);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            quicklyCheckupDescriptionV2Activity = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120014784, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.Descriptions (QuicklyCheckupDescriptionV2Activity.kt:87)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            String string = getString(R$string.health_cardiovascular_60s_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i3 = i2 & 14;
            mqc.d(this, string, composerStartRestartGroup, i3);
            quicklyCheckupDescriptionV2Activity = this;
            eqc.e(quicklyCheckupDescriptionV2Activity, null, ComposableLambdaKt.rememberComposableLambda(-266487134, true, new Function2() { // from class: com.oplus.aiunit.vision.h9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionV2Activity.Sa(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i3 | RendererCapabilities.DECODER_SUPPORT_MASK, 2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionV2Activity.Ta(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ua(@Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1439625503);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1439625503, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionV2Activity.HeaderTextList (QuicklyCheckupDescriptionV2Activity.kt:119)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_colorBlack, composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_v2_description_label1, composerStartRestartGroup, 0);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColorResource, 0.9f, 0.0f, 0.0f, 0.0f, 14, null);
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), jM2058copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(CardiovascularUtil.a.e() ? (db().t0() || fb()) ? R$string.health_cardiovascular_60s_v2_description_content1_v2_columbus : R$string.health_cardiovascular_60s_v2_description_content1_v2 : (db().t0() || fb()) ? R$string.health_cardiovascular_60s_v2_description_content1_no_ecg_columbus : R$string.health_cardiovascular_60s_v2_description_content1_no_ecg, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, Dp.m4370constructorimpl(f), 5, null), Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n9f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionV2Activity.Va(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    public final List<DescriptionItem> cb() {
        return (List) this.cardioItems.getValue();
    }

    public final ey2 db() {
        return (ey2) this.curDeviceAbility.getValue();
    }

    public final List<DescriptionItem> eb() {
        return (List) this.hrvItems.getValue();
    }

    public final boolean fb() {
        return ((Boolean) this.noBindDevice.getValue()).booleanValue();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    public final List<DescriptionItem> gb() {
        return (List) this.sleepItems.getValue();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(160799741, true, new Function2() { // from class: com.oplus.aiunit.vision.f9f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupDescriptionV2Activity.kb(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        u03.a.R();
    }
}
