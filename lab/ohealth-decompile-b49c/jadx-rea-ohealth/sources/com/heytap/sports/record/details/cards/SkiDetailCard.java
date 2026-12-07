package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.video.AudioStats;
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
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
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
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.SkiDetailCard;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 82\u00020\u0001:\u00029:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R+\u00106\u001a\u00020.2\u0006\u0010/\u001a\u00020.8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00101¨\u0006;"}, d2 = {"Lcom/heytap/sports/record/details/cards/SkiDetailCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/MutableState;", "", "Lcom/heytap/sports/record/details/cards/SkiDetailCard$b;", "listData", "J", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "", "duration", "", "Q", "(I)Ljava/lang/String;", "distance", "P", "", RecordCombinedLineChart.KEY_SPEED, "Y", "(D)Ljava/lang/String;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "R", "(Lcom/heytap/databaseengine/model/SportMetaData;)Ljava/util/List;", "str", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;)D", "index", "U", "(ILjava/lang/String;)I", "t", "Landroid/view/View;", "composeView", "", "<set-?>", "u", "Landroidx/compose/runtime/MutableState;", ExifInterface.GPS_DIRECTION_TRUE, "()Z", "X", "(Z)V", "isExpand", "v", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkiDetailCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiDetailCard.kt\ncom/heytap/sports/record/details/cards/SkiDetailCard\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,393:1\n81#2:394\n107#2,2:395\n1225#3,6:397\n1225#3,6:403\n1225#3,6:548\n1225#3,6:554\n77#4:409\n1869#5,2:410\n1878#5,2:449\n1880#5:492\n1878#5,2:498\n1878#5,2:537\n1880#5:540\n1880#5:546\n154#6:412\n154#6:413\n164#6:491\n154#6:500\n154#6:501\n164#6:539\n154#6:547\n154#6:595\n154#6:596\n87#7,6:414\n93#7:448\n97#7:497\n87#7,6:502\n93#7:536\n97#7:545\n87#7,6:560\n93#7:594\n97#7:601\n78#8,11:420\n78#8,11:457\n91#8:489\n91#8:496\n78#8,11:508\n91#8:544\n78#8,11:566\n91#8:600\n456#9,8:431\n464#9,3:445\n456#9,8:468\n464#9,3:482\n467#9,3:486\n467#9,3:493\n456#9,8:519\n464#9,3:533\n467#9,3:541\n456#9,8:577\n464#9,3:591\n467#9,3:597\n3737#10,6:439\n3737#10,6:476\n3737#10,6:527\n3737#10,6:585\n74#11,6:451\n80#11:485\n84#11:490\n*S KotlinDebug\n*F\n+ 1 SkiDetailCard.kt\ncom/heytap/sports/record/details/cards/SkiDetailCard\n*L\n98#1:394\n98#1:395,2\n116#1:397,6\n117#1:403,6\n229#1:548,6\n230#1:554,6\n118#1:409\n331#1:410,2\n140#1:449,2\n140#1:492\n174#1:498,2\n199#1:537,2\n199#1:540\n174#1:546\n121#1:412\n131#1:413\n165#1:491\n179#1:500\n180#1:501\n212#1:539\n225#1:547\n252#1:595\n253#1:596\n128#1:414,6\n128#1:448\n128#1:497\n176#1:502,6\n176#1:536\n176#1:545\n222#1:560,6\n222#1:594\n222#1:601\n128#1:420,11\n141#1:457,11\n141#1:489\n128#1:496\n176#1:508,11\n176#1:544\n222#1:566,11\n222#1:600\n128#1:431,8\n128#1:445,3\n141#1:468,8\n141#1:482,3\n141#1:486,3\n128#1:493,3\n176#1:519,8\n176#1:533,3\n176#1:541,3\n222#1:577,8\n222#1:591,3\n222#1:597,3\n128#1:439,6\n141#1:476,6\n176#1:527,6\n222#1:585,6\n141#1:451,6\n141#1:485\n141#1:490\n*E\n"})
/* loaded from: classes7.dex */
public final class SkiDetailCard extends e0 {
    public static final int x = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public View composeView;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState isExpand = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<b>> listData = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0014\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/record/details/cards/SkiDetailCard$b;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", "f", "(I)V", "time", "b", "d", "dis", "", "D", "()D", "e", "(D)V", RecordCombinedLineChart.KEY_SPEED, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public int time;

        /* renamed from: b, reason: from kotlin metadata */
        public int dis;

        /* renamed from: c, reason: from kotlin metadata */
        public double speed;

        /* renamed from: a, reason: from getter */
        public final int getDis() {
            return this.dis;
        }

        /* renamed from: b, reason: from getter */
        public final double getSpeed() {
            return this.speed;
        }

        /* renamed from: c, reason: from getter */
        public final int getTime() {
            return this.time;
        }

        public final void d(int i) {
            this.dis = i;
        }

        public final void e(double d) {
            this.speed = d;
        }

        public final void f(int i) {
            this.time = i;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JY\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/sports/record/details/cards/SkiDetailCard$c", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements View.OnLayoutChangeListener {
        public final /* synthetic */ Continuation<Integer> i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Continuation<? super Integer> continuation) {
            this.i = continuation;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            if (bottom - top > oldBottom - oldTop) {
                Continuation<Integer> continuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(0));
            } else {
                Continuation<Integer> continuation2 = this.i;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m4889constructorimpl(-1));
            }
            if (v != null) {
                v.removeOnLayoutChangeListener(this);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(MutableState mutableState, final SkiDetailCard skiDetailCard, boolean z, ColumnScope LayoutCardRoot, Composer composer, int i) {
        Iterator it;
        int i2;
        Modifier.Companion companion;
        Object obj;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        int i3 = (i & 6) == 0 ? i | (composer.changed(LayoutCardRoot) ? 4 : 2) : i;
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1735974214, i3, -1, "com.heytap.sports.record.details.cards.SkiDetailCard.MyContent.<anonymous> (SkiDetailCard.kt:119)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null);
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_ski_trip_details, composer, 0);
            long sp = TextUnitKt.getSp(14);
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composer, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            int i4 = 1;
            TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, jColorResource, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
            Composer composer2 = composer;
            float f2 = 0.0f;
            Object obj2 = null;
            int i5 = 12;
            Modifier modifierHeight = IntrinsicKt.height(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), 0.0f, 8, null), IntrinsicSize.Min);
            char c2 = 46872;
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            int i6 = -1323940314;
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierHeight);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            int i7 = 2058660585;
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2.startReplaceGroup(931883277);
            Pair pair = TuplesKt.to(Integer.valueOf(R$string.sports_ski_trip_count_dec), null);
            Pair pair2 = TuplesKt.to(Integer.valueOf(R$string.sports_ski_detail_duration), null);
            Integer numValueOf = Integer.valueOf(R$string.sports_ski_detail_distance);
            cwk.Companion companion4 = cwk.INSTANCE;
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, TuplesKt.to(numValueOf, companion4.c()), TuplesKt.to(Integer.valueOf(R$string.sports_ski_detail_max_speed), companion4.h(0))});
            composer2.startReplaceGroup(931884158);
            Iterator it2 = listListOf.iterator();
            int i8 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair3 = (Pair) next;
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion5, i8 == 0 ? 2.0f : 3.0f, false, 2, null);
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                composer2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                composer2.startReplaceableGroup(i6);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion6.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
                int i10 = i5;
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion6.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion6.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion6.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(i7);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion5, f2, i4, obj2);
                String strStringResource2 = StringResources_androidKt.stringResource(((Number) pair3.getFirst()).intValue(), composer2, 0);
                long sp2 = TextUnitKt.getSp(14);
                TextAlign.Companion companion7 = TextAlign.INSTANCE;
                float f3 = f2;
                int i11 = i8;
                TextKt.m1514Text4IGK_g(strStringResource2, modifierFillMaxWidth$default, ColorResources_androidKt.colorResource(R$color.sports_tab_running_unselect_text_color, composer2, 0), sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion7.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130544);
                composer2 = composer;
                String str = (String) pair3.getSecond();
                if (str == null) {
                    composer2.startReplaceGroup(16085940);
                    composer2.endReplaceGroup();
                    i2 = i4;
                    companion = companion5;
                } else {
                    composer2.startReplaceGroup(16085941);
                    i2 = i4;
                    companion = companion5;
                    TextKt.m1514Text4IGK_g(str, SizeKt.fillMaxWidth$default(companion5, f3, i4, null), ColorResources_androidKt.colorResource(R$color.sports_chart_title_color, composer2, 0), TextUnitKt.getSp(i10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion7.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130544);
                    composer2 = composer;
                    Unit unit = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (i11 != listListOf.size() - 1) {
                    composer2.startReplaceGroup(-101243529);
                    obj = null;
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.67d)), f3, i2, null), ColorKt.Color(4293322470L), null, 2, null), composer2, 6);
                } else {
                    obj = null;
                    composer2.startReplaceGroup(-108251823);
                }
                composer2.endReplaceGroup();
                f2 = f3;
                obj2 = obj;
                i8 = i9;
                rowScopeInstance = rowScopeInstance2;
                i4 = 1;
                i7 = 2058660585;
                c2 = 46872;
                i6 = -1323940314;
                i5 = i10;
            }
            float f4 = f2;
            Object obj3 = obj2;
            char c3 = 6;
            composer2.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.startReplaceGroup(1823996395);
            Iterator it3 = ((Iterable) mutableState.getValue()).iterator();
            int i12 = 0;
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                b bVar = (b) next2;
                if (skiDetailCard.T() || i12 < 10) {
                    Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f4, 1, obj3), Dp.m4370constructorimpl(36)), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), i12 % 2 == 0 ? z ? ColorKt.Color(184549375) : ColorKt.Color(167772160) : ColorKt.Color(ViewCompat.MEASURED_SIZE_MASK), null, 2, null);
                    char c4 = 46872;
                    composer2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                    char c5 = 17958;
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor3 = companion8.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion8.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion8.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion8.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    composer2.startReplaceGroup(1836804178);
                    List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{String.valueOf(i13), skiDetailCard.Q(bVar.getTime()), skiDetailCard.P(bVar.getDis()), skiDetailCard.Y(bVar.getSpeed())});
                    composer2.startReplaceGroup(1836805179);
                    int i14 = 0;
                    for (Object obj4 : listListOf2) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str2 = (String) obj4;
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        Modifier modifierAlign = rowScopeInstance3.align(RowScope.weight$default(rowScopeInstance3, companion9, i14 == 0 ? 2.0f : 3.0f, false, 2, null), Alignment.INSTANCE.getCenterVertically());
                        long sp3 = TextUnitKt.getSp(14);
                        int iM4262getCentere0LSkKk = TextAlign.INSTANCE.m4262getCentere0LSkKk();
                        long jColorResource2 = ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composer2, 0);
                        TextAlign textAlignM4255boximpl = TextAlign.m4255boximpl(iM4262getCentere0LSkKk);
                        int i16 = i14;
                        RowScopeInstance rowScopeInstance4 = rowScopeInstance3;
                        Iterator it4 = it3;
                        TextKt.m1514Text4IGK_g(str2, modifierAlign, jColorResource2, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlignM4255boximpl, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                        composer2 = composer;
                        if (i16 != listListOf2.size() - 1) {
                            composer2.startReplaceGroup(1310960024);
                            f4 = 0.0f;
                            c3 = 6;
                            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion9, Dp.m4370constructorimpl((float) 0.67d)), 0.0f, 1, null), ColorKt.Color(4293322470L), null, 2, null), composer2, 6);
                        } else {
                            f4 = 0.0f;
                            c3 = 6;
                            composer2.startReplaceGroup(1301882542);
                        }
                        composer2.endReplaceGroup();
                        it3 = it4;
                        i14 = i15;
                        rowScopeInstance3 = rowScopeInstance4;
                        c4 = 46872;
                        c5 = 17958;
                    }
                    it = it3;
                    composer2.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                } else {
                    it = it3;
                }
                it3 = it;
                i12 = i13;
                obj3 = null;
            }
            composer2.endReplaceGroup();
            if (((List) mutableState.getValue()).size() > 10) {
                composer2.startReplaceGroup(1824065257);
                Modifier.Companion companion10 = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(companion10, null, false, 3, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
                Alignment.Companion companion11 = Alignment.INSTANCE;
                Modifier modifierAlign2 = LayoutCardRoot.align(modifierM558paddingqDBjuR0$default2, companion11.getCenterHorizontally());
                Object objRememberedValue = composer2.rememberedValue();
                Composer.Companion companion12 = Composer.INSTANCE;
                if (objRememberedValue == companion12.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composer2.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                boolean zChangedInstance = composer2.changedInstance(skiDetailCard);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == companion12.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.hqi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkiDetailCard.L(this.i);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierAlign2, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
                composer2.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion11.getTop(), composer2, 0);
                composer2.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor4 = companion13.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion13.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion13.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion13.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                Modifier modifierAlign3 = rowScopeInstance5.align(companion10, companion11.getCenterVertically());
                String strStringResource3 = StringResources_androidKt.stringResource(skiDetailCard.T() ? R$string.sports_ski_detail_hide : R$string.sports_ski_detail_more, composer2, 0);
                float f5 = f4;
                long sp4 = TextUnitKt.getSp(14);
                long jColorResource3 = ColorResources_androidKt.colorResource(R$color.sports_tab_running_unselect_text_color, composer2, 0);
                Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                TextKt.m1514Text4IGK_g(strStringResource3, modifierAlign3, jColorResource3, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composer2 = composer;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_expande, composer, 0), "", rowScopeInstance5.align(RotateKt.rotate(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion10, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(14)), skiDetailCard.T() ? 180.0f : f5), companion11.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
            } else {
                composer2.startReplaceGroup(701831580);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(SkiDetailCard skiDetailCard) {
        skiDetailCard.X(!skiDetailCard.T());
        return Unit.INSTANCE;
    }

    public static final Unit M(SkiDetailCard skiDetailCard, MutableState mutableState, int i, Composer composer, int i2) {
        skiDetailCard.J(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(SkiDetailCard skiDetailCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64946126, i, -1, "com.heytap.sports.record.details.cards.SkiDetailCard.initCompose.<anonymous> (SkiDetailCard.kt:102)");
            }
            skiDetailCard.J(skiDetailCard.listData, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean T() {
        return ((Boolean) this.isExpand.getValue()).booleanValue();
    }

    public static final Unit W(SkiDetailCard skiDetailCard, View view, OneTimeSport oneTimeSport) {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = skiDetailCard.t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new SkiDetailCard$renderView$1$1$1(oneTimeSport, view, skiDetailCard, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    private final void X(boolean z) {
        this.isExpand.setValue(Boolean.valueOf(z));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void J(final MutableState<List<b>> mutableState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1304352993);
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
                ComposerKt.traceEventStart(-1304352993, i2, -1, "com.heytap.sports.record.details.cards.SkiDetailCard.MyContent (SkiDetailCard.kt:114)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(Boolean.valueOf(T()));
            }
            if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            final boolean zO = ml0.o((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1735974214, true, new Function3() { // from class: com.oplus.aiunit.vision.fqi
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SkiDetailCard.K(mutableState, this, zO, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gqi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkiDetailCard.M(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final String P(int distance) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%1$.3f", Arrays.copyOf(new Object[]{Double.valueOf(fwk.a(distance) / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String Q(int duration) {
        int i = duration / 3600;
        int i2 = duration % 3600;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (duration > 3600) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%1$d:%2$02d:%3$02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.getDefault(), "%1$02d:%2$02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<b> R(SportMetaData metaData) {
        f2b.o("SkiDetailCard", "getSkiDetails");
        ArrayList arrayList = new ArrayList();
        if (metaData != null) {
            try {
                String runExtra = metaData.getRunExtra();
                if (runExtra == null) {
                    runExtra = "";
                }
                RunExtra runExtra2 = (RunExtra) nk8.a(runExtra, RunExtra.class);
                if (runExtra2 == null) {
                    f2b.o("SkiDetailCard", "RunExtra null");
                    return arrayList;
                }
                String skiDetail = runExtra2.getSkiDetail();
                if (TextUtils.isEmpty(skiDetail)) {
                    f2b.o("SkiDetailCard", "skiDetail str isEmpty");
                    return arrayList;
                }
                Intrinsics.checkNotNull(skiDetail);
                List<String> listSplit$default = StringsKt.split$default((CharSequence) skiDetail, new String[]{"|"}, false, 0, 6, (Object) null);
                f2b.o("SkiDetailCard", "getSkiDetails row:" + listSplit$default.size());
                if (listSplit$default.isEmpty()) {
                    f2b.o("SkiDetailCard", "skiDetail Items empty : size = 0");
                    return arrayList;
                }
                for (String str : listSplit$default) {
                    if (TextUtils.isEmpty(str)) {
                        f2b.o("SkiDetailCard", "skiDetail Items str empty");
                    } else {
                        List listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() >= 3) {
                            b bVar = new b();
                            bVar.f(U(0, (String) listSplit$default2.get(0)));
                            bVar.d(U(1, (String) listSplit$default2.get(1)));
                            bVar.e(V((String) listSplit$default2.get(2)));
                            arrayList.add(bVar);
                        } else {
                            f2b.o("SkiDetailCard", "skiDetail Items arr size err:" + listSplit$default2.size());
                        }
                    }
                }
            } catch (Exception unused) {
                f2b.c("SkiDetailCard", "RunExtra err");
            }
        }
        return arrayList;
    }

    public final int U(int index, String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            f2b.o("SkiDetailCard", "parse err:" + index);
            return 0;
        }
    }

    public final double V(String str) throws NumberFormatException {
        try {
            double d2 = Double.parseDouble(str);
            return d2 == AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : yyk.k(3600.0d / d2);
        } catch (Exception unused) {
            f2b.o("SkiDetailCard", "parse ski speed err");
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    public final String Y(double speed) {
        if (speed == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return "0";
        }
        String strM = yyk.m(fwk.m(speed));
        Intrinsics.checkNotNull(strM);
        return strM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
        if (lifecycleOwner == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataP = mSportRecordViewModel.P()) == null) {
            return;
        }
        mutableLiveDataP.observe(lifecycleOwner, new d(new Function1() { // from class: com.oplus.aiunit.vision.dqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiDetailCard.W(this.i, cardView, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @Nullable
    public Object o(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        c cVar = new c(safeContinuation);
        if (this.composeView == null || T() || this.listData.getValue().size() <= 10) {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m4889constructorimpl(Boxing.boxInt(-1)));
        } else {
            View view = this.composeView;
            Intrinsics.checkNotNull(view);
            view.addOnLayoutChangeListener(cVar);
            X(true);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        this.composeView = composeView;
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-64946126, true, new Function2() { // from class: com.oplus.aiunit.vision.eqi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SkiDetailCard.S(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
