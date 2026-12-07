package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.StringRes;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.sports.home.frag.badminton.BadmintonHomeVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006!²\u0006\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\nX\u008a\u0084\u0002²\u0006 \u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001e \u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u001d8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/te9;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "vm", "<init>", "(Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "", "e", "()I", "o", "Lcom/heytap/sports/home/frag/badminton/BadmintonHomeVM;", "Lkotlin/Function1;", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "click", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "foldState", "", "Lcom/oplus/aiunit/vision/te9$b;", "kotlin.jvm.PlatformType", "dataList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeAdvanceData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeAdvanceData.kt\ncom/heytap/sports/home/card/badminton/HomeAdvanceData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,305:1\n81#2:306\n81#2:307\n77#3:308\n*S KotlinDebug\n*F\n+ 1 HomeAdvanceData.kt\ncom/heytap/sports/home/card/badminton/HomeAdvanceData\n*L\n83#1:306\n84#1:307\n83#1:308\n*E\n"})
/* loaded from: classes7.dex */
public final class te9 extends com.heytap.health.base.view.recyclercard.a {
    public static final int r = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final BadmintonHomeVM vm;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, Unit> click;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/te9$b;", "", "", "iconRes", "titleRes", "", DBHealthReviewPlan.DESC, DBBloodSugar.TREND, "", "isNoData", "isNoTrend", "<init>", "(IILjava/lang/String;IZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "Ljava/lang/String;", "d", "e", "Z", "()Z", "f", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.te9$b, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int iconRes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int titleRes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String desc;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int trend;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isNoData;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isNoTrend;

        public Data(@DrawableRes int i, @StringRes int i2, @NotNull String desc, @IntRange(from = -1, to = 1) int i3, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.iconRes = i;
            this.titleRes = i2;
            this.desc = desc;
            this.trend = i3;
            this.isNoData = z;
            this.isNoTrend = z2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* renamed from: b, reason: from getter */
        public final int getIconRes() {
            return this.iconRes;
        }

        /* renamed from: c, reason: from getter */
        public final int getTitleRes() {
            return this.titleRes;
        }

        /* renamed from: d, reason: from getter */
        public final int getTrend() {
            return this.trend;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getIsNoData() {
            return this.isNoData;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return this.iconRes == data.iconRes && this.titleRes == data.titleRes && Intrinsics.areEqual(this.desc, data.desc) && this.trend == data.trend && this.isNoData == data.isNoData && this.isNoTrend == data.isNoTrend;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsNoTrend() {
            return this.isNoTrend;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.iconRes) * 31) + Integer.hashCode(this.titleRes)) * 31) + this.desc.hashCode()) * 31) + Integer.hashCode(this.trend)) * 31) + Boolean.hashCode(this.isNoData)) * 31) + Boolean.hashCode(this.isNoTrend);
        }

        @NotNull
        public String toString() {
            return "Data(iconRes=" + this.iconRes + ", titleRes=" + this.titleRes + ", desc=" + this.desc + ", trend=" + this.trend + ", isNoData=" + this.isNoData + ", isNoTrend=" + this.isNoTrend + ")";
        }
    }

    public te9(@NotNull BadmintonHomeVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.vm = vm;
        this.click = new Function1() { // from class: com.oplus.aiunit.vision.se9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return te9.q((Context) obj);
            }
        };
    }

    public static final Unit q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (iln.b()) {
            pqc.a().a("moduleid", 10).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_badminton)).b();
            u1.c().a("/sports/SportHighOrderActivity").withInt("sportMode", 31).navigation();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r(te9 te9Var, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(121769423, i, -1, "com.heytap.sports.home.card.badminton.HomeAdvanceData.renderView.<anonymous> (HomeAdvanceData.kt:82)");
            }
            LiveData<NearUIConfig.Status> liveDataP = com.heytap.health.base.resposiveui.config.a.m((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).p();
            Intrinsics.checkNotNullExpressionValue(liveDataP, "getUiStatus(...)");
            ye9.g(s(LiveDataAdapterKt.observeAsState(liveDataP, composer, 0)), t(LiveDataAdapterKt.observeAsState(te9Var.vm.s(), new ArrayList(), composer, 0)), te9Var.click, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final NearUIConfig.Status s(State<? extends NearUIConfig.Status> state) {
        return state.getValue();
    }

    public static final List<Data> t(State<? extends List<Data>> state) {
        return state.getValue();
    }

    public static final void u(te9 te9Var, View view) {
        Function1<Context, Unit> function1 = te9Var.click;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        function1.invoke(context);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_home_badminton_advance_record;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void i() {
        super.i();
        f2b.c("SportsBadminton_HomeAdvanceData", "onShow");
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        f2b.c("SportsBadminton_HomeAdvanceData", "renderView");
        ((ComposeView) cardView.findViewById(com.heytap.sports.R$id.layout_container)).setContent(ComposableLambdaKt.composableLambdaInstance(121769423, true, new Function2() { // from class: com.oplus.aiunit.vision.qe9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return te9.r(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        a(cardView, com.heytap.sports.R$id.layout_title).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.re9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                te9.u(this.i, view);
            }
        });
    }
}
