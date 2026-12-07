package com.heytap.sports.record.load.cards;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wyk;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/record/load/cards/a;", "Lcom/heytap/sports/record/load/cards/b;", "<init>", "()V", "Landroidx/compose/runtime/MutableState;", "", "Lcom/heytap/sports/record/load/cards/a$b;", "dataState", "", "H", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/platform/ComposeView;", "x", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "lv", "Landroidx/compose/ui/graphics/Color;", "N", "(I)J", "u", "Ljava/util/List;", "lvTitles", "v", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurrentSportRecordCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurrentSportRecordCard.kt\ncom/heytap/sports/record/load/cards/CurrentSportRecordCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,212:1\n1225#2,6:213\n1225#2,6:259\n1225#2,6:265\n1225#2,6:276\n77#3:219\n73#4,7:220\n80#4:255\n84#4:275\n74#4,6:322\n80#4:356\n84#4:361\n78#5,11:227\n91#5:274\n78#5,11:290\n78#5,11:328\n91#5:360\n91#5:366\n456#6,8:238\n464#6,3:252\n467#6,3:271\n456#6,8:301\n464#6,3:315\n456#6,8:339\n464#6,3:353\n467#6,3:357\n467#6,3:363\n3737#7,6:246\n3737#7,6:309\n3737#7,6:347\n154#8:256\n154#8:257\n154#8:258\n164#8:282\n154#8:283\n164#8:319\n154#8:320\n164#8:321\n154#8:362\n87#9,6:284\n93#9:318\n97#9:367\n*S KotlinDebug\n*F\n+ 1 CurrentSportRecordCard.kt\ncom/heytap/sports/record/load/cards/CurrentSportRecordCard\n*L\n69#1:213,6\n89#1:259,6\n91#1:265,6\n197#1:276,6\n72#1:219\n73#1:220,7\n73#1:255\n73#1:275\n117#1:322,6\n117#1:356\n117#1:361\n73#1:227,11\n73#1:274\n104#1:290,11\n117#1:328,11\n117#1:360\n104#1:366\n73#1:238,8\n73#1:252,3\n73#1:271,3\n104#1:301,8\n104#1:315,3\n117#1:339,8\n117#1:353,3\n117#1:357,3\n104#1:363,3\n73#1:246,6\n104#1:309,6\n117#1:347,6\n81#1:256\n82#1:257\n87#1:258\n106#1:282\n107#1:283\n113#1:319\n113#1:320\n119#1:321\n155#1:362\n104#1:284,6\n104#1:318\n104#1:367\n*E\n"})
/* loaded from: classes7.dex */
public final class a extends b {
    public static final int w = 8;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> lvTitles = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.sports_exercise_intensity_lv_title0), Integer.valueOf(R$string.sports_exercise_intensity_lv_title1), Integer.valueOf(R$string.sports_exercise_intensity_lv_title2), Integer.valueOf(R$string.sports_exercise_intensity_lv_title3), Integer.valueOf(R$string.sports_exercise_intensity_lv_title4), Integer.valueOf(R$string.sports_exercise_intensity_lv_title5), Integer.valueOf(R$string.sports_exercise_intensity_lv_title6), Integer.valueOf(R$string.sports_exercise_intensity_lv_title7), Integer.valueOf(R$string.sports_exercise_intensity_lv_title8), Integer.valueOf(R$string.sports_exercise_intensity_lv_title9), Integer.valueOf(R$string.sports_exercise_intensity_lv_title10)});

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0012\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u001aR\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0018\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b-\u0010'R\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010%\u001a\u0004\b!\u0010\u0012\"\u0004\b/\u0010'¨\u00060"}, d2 = {"Lcom/heytap/sports/record/load/cards/a$b;", "", "", "clientDataId", "", "startTime", "endTime", "", "sportMode", "deviceUniqueId", DBHealthReviewPlan.TITLE, "img", "intensity", "<init>", "(Ljava/lang/String;JJILjava/lang/String;Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "setClientDataId", "(Ljava/lang/String;)V", "b", "J", "e", "()J", "setStartTime", "(J)V", "c", "getEndTime", "setEndTime", "d", "I", "setSportMode", "(I)V", "getDeviceUniqueId", "setDeviceUniqueId", "f", "setTitle", "g", "setImg", CmcdData.STREAMING_FORMAT_HLS, "setIntensity", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.load.cards.a$b, reason: from toString */
    public static final /* data */ class UIData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public String clientDataId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public long startTime;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public long endTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int sportMode;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public String deviceUniqueId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public String title;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public int img;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public int intensity;

        public UIData(@Nullable String str, long j, long j2, int i, @Nullable String str2, @NotNull String title, int i2, int i3) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.clientDataId = str;
            this.startTime = j;
            this.endTime = j2;
            this.sportMode = i;
            this.deviceUniqueId = str2;
            this.title = title;
            this.img = i2;
            this.intensity = i3;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getClientDataId() {
            return this.clientDataId;
        }

        /* renamed from: b, reason: from getter */
        public final int getImg() {
            return this.img;
        }

        /* renamed from: c, reason: from getter */
        public final int getIntensity() {
            return this.intensity;
        }

        /* renamed from: d, reason: from getter */
        public final int getSportMode() {
            return this.sportMode;
        }

        /* renamed from: e, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIData)) {
                return false;
            }
            UIData uIData = (UIData) other;
            return Intrinsics.areEqual(this.clientDataId, uIData.clientDataId) && this.startTime == uIData.startTime && this.endTime == uIData.endTime && this.sportMode == uIData.sportMode && Intrinsics.areEqual(this.deviceUniqueId, uIData.deviceUniqueId) && Intrinsics.areEqual(this.title, uIData.title) && this.img == uIData.img && this.intensity == uIData.intensity;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.clientDataId;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.sportMode)) * 31;
            String str2 = this.deviceUniqueId;
            return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.img)) * 31) + Integer.hashCode(this.intensity);
        }

        @NotNull
        public String toString() {
            return "UIData(clientDataId=" + this.clientDataId + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", sportMode=" + this.sportMode + ", deviceUniqueId=" + this.deviceUniqueId + ", title=" + this.title + ", img=" + this.img + ", intensity=" + this.intensity + ")";
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void H(final MutableState<List<UIData>> mutableState, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-669248545);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-669248545, i2, -1, "com.heytap.sports.record.load.cards.CurrentSportRecordCard.MyContent (CurrentSportRecordCard.kt:67)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            final List<UIData> value = mutableState.getValue();
            if (value.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.ed4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.record.load.cards.a.J(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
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
            int i3 = i2;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_exercise_load_current_day_record, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(36), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.sports_exercise_load_card_title, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 130960);
            composerStartRestartGroup.startReplaceGroup(-419130965);
            int size = value.size();
            final int i4 = 0;
            while (i4 < size) {
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion3 = Composer.INSTANCE;
                if (objRememberedValue == companion3.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(value) | composerStartRestartGroup.changed(i4) | composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == companion3.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.fd4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.heytap.sports.record.load.cards.a.K(value, i4, context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                q(ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), ComposableLambdaKt.rememberComposableLambda(1813196305, true, new Function3() { // from class: com.oplus.aiunit.vision.gd4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return com.heytap.sports.record.load.cards.a.L(value, i4, this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 3) & 896) | 48, 0);
                i4++;
                value = value;
                context = context;
            }
            composerStartRestartGroup.endReplaceGroup();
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
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.hd4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.load.cards.a.I(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit I(a aVar, MutableState mutableState, int i, Composer composer, int i2) {
        aVar.H(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit J(a aVar, MutableState mutableState, int i, Composer composer, int i2) {
        aVar.H(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit K(List list, int i, Context context) {
        u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", ((UIData) list.get(i)).getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", ((UIData) list.get(i)).getSportMode()).navigation(context);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit L(List list, int i, a aVar, BoxScope RoundedCard, Composer composer, int i2) {
        int i3;
        long jColorResource;
        String strStringResource;
        Intrinsics.checkNotNullParameter(RoundedCard, "$this$RoundedCard");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1813196305, i2, -1, "com.heytap.sports.record.load.cards.CurrentSportRecordCard.MyContent.<anonymous>.<anonymous> (CurrentSportRecordCard.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl((float) 16.34d), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(16), 0.0f, Dp.m4370constructorimpl(17), 5, null);
            composer.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ImageKt.Image(PainterResources_androidKt.painterResource(((UIData) list.get(i)).getImg(), composer, 0), (String) null, rowScopeInstance.align(BackgroundKt.m201backgroundbw27NRU(SizeKt.m605sizeVpY3zN4(companion, Dp.m4370constructorimpl((float) 46.98d), Dp.m4370constructorimpl(46)), ColorKt.Color(4287027230L), RoundedCornerShapeKt.getCircleShape()), companion2.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, Color.INSTANCE.m2085getBlack0d7_KjU(), 0, 2, null), composer, 1572912, 56);
            Modifier modifierAlign = rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl((float) 12.68d), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), companion2.getCenterVertically());
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String title = ((UIData) list.get(i)).getTitle();
            long sp = TextUnitKt.getSp(14);
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(title, (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_color_black, composer, 0), sp, (FontStyle) null, companion4.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130962);
            int size = aVar.lvTitles.size();
            int intensity = ((UIData) list.get(i)).getIntensity();
            if (intensity < 0 || intensity >= size) {
                i3 = 0;
                composer.startReplaceGroup(1480331343);
                jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composer, 0);
                if (((UIData) list.get(i)).getIntensity() == -1) {
                    composer.startReplaceGroup(1480497968);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_exercise_intensity_lv_title_add, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1480636011);
                    composer.endReplaceGroup();
                    strStringResource = "--";
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1480133501);
                jColorResource = aVar.N(((UIData) list.get(i)).getIntensity());
                i3 = 0;
                strStringResource = StringResources_androidKt.stringResource(aVar.lvTitles.get(((UIData) list.get(i)).getIntensity()).intValue(), composer, 0);
                composer.endReplaceGroup();
            }
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColorResource, TextUnitKt.getSp(18), (FontStyle) null, companion4.getW500(), wyk.c(i3, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130962);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(String.valueOf(DateFormat.format("HH:mm", ((UIData) list.get(i)).getStartTime())), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.sports_exercise_load_sport_record_date_time, composer, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit M(a aVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(390238828, i, -1, "com.heytap.sports.record.load.cards.CurrentSportRecordCard.initCompose.<anonymous> (CurrentSportRecordCard.kt:63)");
            }
            aVar.H(aVar.w().I(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final long N(int lv) {
        return (lv < 0 || lv >= 4) ? (4 > lv || lv >= 7) ? (7 > lv || lv >= 9) ? ColorKt.Color(4293606191L) : ColorKt.Color(4294932224L) : ColorKt.Color(4294947328L) : ColorKt.Color(4278238483L);
    }

    @Override // com.heytap.sports.record.load.cards.b
    public void x(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(390238828, true, new Function2() { // from class: com.oplus.aiunit.vision.dd4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.load.cards.a.M(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
