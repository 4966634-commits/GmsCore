package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsRunComposeKt;
import com.heytap.sports.tabEdit.net.UserSportsConfigReq;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010#J+\u0010(\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0017¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00103J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020*062\u0006\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\rJ\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0=2\u0006\u00105\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010FJ\u0018\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0HH\u0096@¢\u0006\u0004\bJ\u0010KJ2\u0010O\u001a\b\u0012\u0004\u0012\u00020*0H2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u000b2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\u000bH\u0096@¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bQ\u00103¨\u0006R"}, d2 = {"Lcom/oplus/aiunit/vision/tfa;", "Lcom/oplus/aiunit/vision/qfa;", "<init>", "()V", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "", "o", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "", "visibleSeparator", "", TtmlNode.TAG_P, "(I)Ljava/util/List;", "Lcom/heytap/sports/home/SportsHomeViewModel;", "vm", "Landroidx/activity/ComponentActivity;", "lifecycleOwner", "Lcom/heytap/health/base/view/recyclercard/a;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/home/SportsHomeViewModel;Landroidx/activity/ComponentActivity;)Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/oplus/aiunit/vision/g3l;", "b", "()Lcom/oplus/aiunit/vision/g3l;", "", "x", "()Ljava/lang/Void;", "Lcom/heytap/health/operations/bean/MedalListBean;", "u", "()Ljava/util/List;", "Landroidx/fragment/app/FragmentActivity;", "act", "Landroidx/compose/runtime/MutableState;", "Lcom/oplus/aiunit/vision/e1l;", "f", "(Landroidx/fragment/app/FragmentActivity;)Landroidx/compose/runtime/MutableState;", "coachState", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/ach;", "highOrderData", "k", "(Landroidx/compose/runtime/MutableState;Landroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;I)V", "", "dataReadType", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Lcom/oplus/aiunit/vision/odk;", "q", "()Lcom/oplus/aiunit/vision/odk;", "d", "()Lcom/heytap/health/base/view/recyclercard/a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sportMode", "", "g", "Lcom/heytap/health/sport/model/MovingGoal;", "movingGoal", "e", "(Lcom/heytap/health/sport/model/MovingGoal;)V", "version", "", "t", "(II)[Ljava/lang/Integer;", "Landroid/content/Context;", "context", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)V", "", "n", "()Z", "r", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$b;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$a;", "cardList", "hideCardList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tfa implements qfa {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tfa$a", "Lcom/heytap/health/base/view/recyclercard/a;", "", "e", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends com.heytap.health.base.view.recyclercard.a {
        @Override // com.heytap.health.base.view.recyclercard.a
        public int e() {
            return com.heytap.sports.R$layout.sports_empty_card;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tfa$b", "Lcom/heytap/health/base/view/recyclercard/a;", "", "e", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.heytap.health.base.view.recyclercard.a {
        @Override // com.heytap.health.base.view.recyclercard.a
        public int e() {
            return com.heytap.sports.R$layout.sports_empty_card;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tfa$c", "Lcom/heytap/health/base/view/recyclercard/a;", "", "e", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends com.heytap.health.base.view.recyclercard.a {
        @Override // com.heytap.health.base.view.recyclercard.a
        public int e() {
            return com.heytap.sports.R$layout.sports_empty_card;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tfa$d", "Lcom/oplus/aiunit/vision/odk;", "", "e", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends odk {
        @Override // com.heytap.health.base.view.recyclercard.a
        public int e() {
            return com.heytap.sports.R$layout.sports_empty_card;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/tfa$e", "Lcom/heytap/health/base/view/recyclercard/a;", "", "e", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends com.heytap.health.base.view.recyclercard.a {
        @Override // com.heytap.health.base.view.recyclercard.a
        public int e() {
            return com.heytap.sports.R$layout.sports_empty_card;
        }
    }

    public static final Unit w(tfa tfaVar, MutableState mutableState, LiveData liveData, int i, Composer composer, int i2) throws Resources.NotFoundException {
        tfaVar.k(mutableState, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public TrackMetadataStat a(@NotNull String dataReadType) {
        Intrinsics.checkNotNullParameter(dataReadType, "dataReadType");
        return new TrackMetadataStat();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public SportsTabEnum b() {
        return new SportsTabEnum(3, Integer.valueOf(com.heytap.sports.R$drawable.sports_keep_card_bg), "fitness", new Triple(Integer.valueOf(com.heytap.sports.R$string.sports_ski_total_duration), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_static_consume), Integer.valueOf(com.heytap.sports.R$string.sports_keep_statistics_current_month_duration)), Integer.valueOf(com.heytap.health.sport.R$string.lib_core_his_record_titles_fit), Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_comp_physical_fit), Integer.valueOf(com.heytap.health.sport.R$string.fit_his_record_titles_fit), 4, null);
    }

    @Override // com.oplus.aiunit.vision.qfa
    public /* bridge */ /* synthetic */ Fragment c() {
        return (Fragment) x();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public com.heytap.health.base.view.recyclercard.a d() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.qfa
    public void e(@NotNull MovingGoal movingGoal) {
        Intrinsics.checkNotNullParameter(movingGoal, "movingGoal");
        u1.c().a("/sports/MovingActivity").withParcelable("EXTRA_KEY_MOVEMENT_GOAL", movingGoal).navigation();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public MutableState<SportsHomeGeneralReviewBean> f(@NotNull FragmentActivity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SportsHomeGeneralReviewBean(null, null, 0, false, 0, false, null, null, null, 511, null), null, 2, null);
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public List<String> g(int sportMode) {
        ArrayList arrayList = new ArrayList();
        if (sportMode == 1 || sportMode == 2) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            arrayList.add("android.permission.ACTIVITY_RECOGNITION");
            arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            return arrayList;
        }
        if (sportMode != 10) {
            return arrayList;
        }
        arrayList.add("android.permission.ACTIVITY_RECOGNITION");
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.qfa
    @Nullable
    public Object h(@NotNull List<UserSportsConfigReq.CardInfo> list, @NotNull List<UserSportsConfigReq.CardInfo> list2, @NotNull Continuation<? super BaseResponse<String>> continuation) {
        return new BaseResponse();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public com.heytap.health.base.view.recyclercard.a i() {
        return new b();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @Nullable
    public Object j(@NotNull Continuation<? super BaseResponse<UserSportsConfigReq.QueryResult>> continuation) {
        UserSportsConfigReq.QueryResult queryResult = new UserSportsConfigReq.QueryResult("", new ArrayList(), new ArrayList());
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setBody(queryResult);
        return baseResponse;
    }

    @Override // com.oplus.aiunit.vision.qfa
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void k(@NotNull final MutableState<SportsHomeGeneralReviewBean> coachState, @NotNull final LiveData<RunningHighOrderBean> highOrderData, @Nullable Composer composer, final int i) throws Resources.NotFoundException {
        int i2;
        Intrinsics.checkNotNullParameter(coachState, "coachState");
        Intrinsics.checkNotNullParameter(highOrderData, "highOrderData");
        Composer composerStartRestartGroup = composer.startRestartGroup(87647901);
        if ((i & 48) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(highOrderData) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 17) == 16 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87647901, i2, -1, "com.heytap.sports.international.InternationalSimpleAdapter.ComposeCoachTipsOrHighOrderCard (InternationalSimpleAdapter.kt:127)");
            }
            SportsRunComposeKt.l(highOrderData, composerStartRestartGroup, (i2 >> 3) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.sfa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return tfa.w(this.i, coachState, highOrderData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.qfa
    public void l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public com.heytap.health.base.view.recyclercard.a m() {
        return new e();
    }

    @Override // com.oplus.aiunit.vision.qfa
    public boolean n() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qfa
    public void o(@NotNull COUIToolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public List<Integer> p(int visibleSeparator) {
        return CollectionsKt.listOf((Object[]) new Integer[]{1, 4, 3, 2, Integer.valueOf(visibleSeparator), 6, 7, 8, 9, 10, 11, 12, 13});
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public odk q() {
        return new d();
    }

    @Override // com.oplus.aiunit.vision.qfa
    public boolean r() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public com.heytap.health.base.view.recyclercard.a s(@Nullable SportsHomeViewModel vm, @NotNull ComponentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return new c();
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public Integer[] t(int sportMode, int version) {
        return version == 2 ? new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_warm_up), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_aerobic_base), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_aerobic_endurance), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_critical_hr), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_anaerobic_endurance)} : new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_warm_up), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_aerobics), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_stamina), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_anaerobic_exercise), Integer.valueOf(com.heytap.sports.R$string.sports_health_charts_heart_rate_limit)};
    }

    @Override // com.oplus.aiunit.vision.qfa
    @NotNull
    public List<MedalListBean> u() {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public Void x() {
        return null;
    }
}
