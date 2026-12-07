package com.heytap.sports.home.frag;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.sport.services.AiTrainerConsentService;
import com.heytap.health.sport.services.SportRecommendService;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt;
import com.heytap.sports.home.compose.SportsCalendarComposeKt;
import com.heytap.sports.home.compose.SportsHomeLastRecordComposeKt;
import com.heytap.sports.home.frag.SportsHomeAllFragment;
import com.oplus.aiunit.vision.SportsHomeCalendarData;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vr5;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xo3;
import com.platform.account.webview.constant.Constants;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\b*\u0003>BF\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R+\u0010.\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010-R\u001d\u00104\u001a\u0004\u0018\u00010/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001d\u00109\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006M²\u0006\u000e\u0010L\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/sports/home/frag/SportsHomeAllFragment;", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "<init>", "()V", "", "f1", "", "Lcom/oplus/aiunit/vision/odk;", "R0", "()Ljava/util/List;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", Constants.JS_ACTION_ON_RESUME, "onDetach", "Landroid/view/View;", "o0", "()Landroid/view/View;", "", "n0", "()Z", "", "h0", "()I", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "t", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "u", "Z", "isChinese", "Landroidx/recyclerview/widget/RecyclerView;", "v", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerCardLayout", "<set-?>", "w", "Landroidx/compose/runtime/MutableState;", "Q0", "i1", "(Z)V", "isDeviceSupportedRecommend", "Lcom/heytap/health/sport/services/SportRecommendService;", "x", "Lkotlin/Lazy;", "P0", "()Lcom/heytap/health/sport/services/SportRecommendService;", "recommendService", "Lcom/heytap/health/sport/services/AiTrainerConsentService;", "y", "M0", "()Lcom/heytap/health/sport/services/AiTrainerConsentService;", "consentService", "", "z", "Ljava/lang/String;", "lastRecommendMac", "com/heytap/sports/home/frag/SportsHomeAllFragment$c", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/sports/home/frag/SportsHomeAllFragment$c;", "deviceConnListener", "com/heytap/sports/home/frag/SportsHomeAllFragment$d", "B", "Lcom/heytap/sports/home/frag/SportsHomeAllFragment$d;", "deviceListener", "com/heytap/sports/home/frag/SportsHomeAllFragment$b", "C", "Lcom/heytap/sports/home/frag/SportsHomeAllFragment$b;", "deviceAppListChangeListener", "D", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "foldState", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeAllFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeAllFragment.kt\ncom/heytap/sports/home/frag/SportsHomeAllFragment\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,253:1\n81#2:254\n107#2,2:255\n81#2:257\n107#2,2:258\n1225#3,6:260\n1225#3,6:266\n1225#3,6:272\n1225#3,6:278\n1225#3,6:284\n*S KotlinDebug\n*F\n+ 1 SportsHomeAllFragment.kt\ncom/heytap/sports/home/frag/SportsHomeAllFragment\n*L\n67#1:254\n67#1:255,2\n171#1:257\n171#1:258,2\n171#1:260,6\n172#1:266,6\n176#1:272,6\n185#1:278,6\n215#1:284,6\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeAllFragment extends SportsBaseFragment {

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int E = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isChinese;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerCardLayout;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public String lastRecommendMac;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableState isDeviceSupportedRecommend = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy recommendService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ezk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeAllFragment.e1();
        }
    });

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy consentService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fzk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeAllFragment.L0();
        }
    });

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final c deviceConnListener = new c();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final d deviceListener = new d();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final b deviceAppListChangeListener = new b();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/home/frag/SportsHomeAllFragment$a;", "", "<init>", "()V", "Lcom/heytap/sports/home/frag/SportsHomeAllFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/home/frag/SportsHomeAllFragment;", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.frag.SportsHomeAllFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportsHomeAllFragment a() {
            SportsHomeAllFragment sportsHomeAllFragment = new SportsHomeAllFragment();
            sportsHomeAllFragment.setArguments(new Bundle());
            return sportsHomeAllFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/home/frag/SportsHomeAllFragment$b", "Lcom/oplus/aiunit/vision/mq5;", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mq5 {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
        @Override // com.oplus.aiunit.vision.mq5
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void appListChange(AppListBean appListBean) {
            boolean z;
            SportRecommendService sportRecommendServiceP0;
            Intrinsics.checkNotNullParameter(appListBean, "appListBean");
            boolean zContains = appListBean.getInstallAppSet().contains(11);
            SportsHomeAllFragment sportsHomeAllFragment = SportsHomeAllFragment.this;
            if (!zContains || (sportRecommendServiceP0 = sportsHomeAllFragment.P0()) == null) {
                z = false;
            } else {
                z = true;
                if (!sportRecommendServiceP0.Z3()) {
                }
            }
            sportsHomeAllFragment.i1(z);
        }

        @Override // com.oplus.aiunit.vision.mq5
        public void m5(HashSet<Integer> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            set.add(11);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/home/frag/SportsHomeAllFragment$c", "Lcom/oplus/aiunit/vision/vr5;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements vr5 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.vr5
        public void M6(UserDeviceInfo info, int state) {
            SportRecommendService sportRecommendServiceP0;
            Intrinsics.checkNotNullParameter(info, "info");
            if (UserDeviceInfo.isConnected(state) && (sportRecommendServiceP0 = SportsHomeAllFragment.this.P0()) != null) {
                sportRecommendServiceP0.z1();
            }
            SportsHomeAllFragment.this.f1();
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/sports/home/frag/SportsHomeAllFragment$d", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements tx5 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            if (!StringsKt.equals(currActiveMac, SportsHomeAllFragment.this.lastRecommendMac, true)) {
                AiTrainerConsentService aiTrainerConsentServiceM0 = SportsHomeAllFragment.this.M0();
                if (aiTrainerConsentServiceM0 != null) {
                    aiTrainerConsentServiceM0.Q1();
                }
                SportsHomeAllFragment.this.lastRecommendMac = currActiveMac;
            }
            SportsHomeAllFragment sportsHomeAllFragment = SportsHomeAllFragment.this;
            SportRecommendService sportRecommendServiceP0 = sportsHomeAllFragment.P0();
            sportsHomeAllFragment.i1(sportRecommendServiceP0 != null && sportRecommendServiceP0.Z3());
            SportsHomeAllFragment.this.f1();
            FragmentActivity fragmentActivityRequireActivity = SportsHomeAllFragment.this.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ((SportsHomeViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportsHomeViewModel.class)).K0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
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

    public static final AiTrainerConsentService L0() {
        Object objNavigation = u1.c().a("/recommend/AiTrainerConsentService").navigation();
        if (objNavigation instanceof AiTrainerConsentService) {
            return (AiTrainerConsentService) objNavigation;
        }
        return null;
    }

    private final List<odk> R0() {
        odk.Companion companion = odk.INSTANCE;
        odk odkVarB = companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(102943833, true, new Function3() { // from class: com.oplus.aiunit.vision.azk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsHomeAllFragment.X0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }));
        odk odkVarD = odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(-1345063014, true, new Function3() { // from class: com.oplus.aiunit.vision.bzk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsHomeAllFragment.S0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null);
        odk odkVarD2 = odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(1501897435, true, new Function3() { // from class: com.oplus.aiunit.vision.czk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsHomeAllFragment.T0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null);
        xo3 xo3Var = xo3.a;
        return CollectionsKt.listOf((Object[]) new odk[]{odkVarB, odkVarD, odkVarD2, odk.Companion.d(companion, false, this, xo3Var.e(), 1, null), companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(-1394116259, true, new Function3() { // from class: com.oplus.aiunit.vision.dzk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsHomeAllFragment.V0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        })), companion.b(true, this, xo3Var.d()), rfa.a().q()});
    }

    @Composable
    public static final Unit S0(SportsHomeAllFragment sportsHomeAllFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1345063014, i, -1, "com.heytap.sports.home.frag.SportsHomeAllFragment.listCard.<anonymous> (SportsHomeAllFragment.kt:178)");
        }
        FragmentActivity activity = sportsHomeAllFragment.getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (!sportsHomeAllFragment.Q0() || baseActivity == null) {
            composer.startReplaceGroup(1264885992);
        } else {
            composer.startReplaceGroup(179603783);
            SportRecommendService sportRecommendServiceP0 = sportsHomeAllFragment.P0();
            if (sportRecommendServiceP0 == null) {
                composer.startReplaceGroup(1272784140);
            } else {
                composer.startReplaceGroup(179604885);
                sportRecommendServiceP0.K(baseActivity, composer, 0);
            }
            composer.endReplaceGroup();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit T0(final SportsHomeAllFragment sportsHomeAllFragment, SportsHomeViewModel vm, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1501897435, i, -1, "com.heytap.sports.home.frag.SportsHomeAllFragment.listCard.<anonymous> (SportsHomeAllFragment.kt:184)");
        }
        MutableLiveData<SportsHomeRecordData> mutableLiveDataX = vm.X();
        boolean zChangedInstance = composer.changedInstance(sportsHomeAllFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function3() { // from class: com.oplus.aiunit.vision.gzk
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SportsHomeAllFragment.U0(this.i, (String) obj, ((Integer) obj2).intValue(), (TrackMetadataStat) obj3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        SportsHomeLastRecordComposeKt.h(mutableLiveDataX, (Function3) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit U0(SportsHomeAllFragment sportsHomeAllFragment, String title, int i, TrackMetadataStat record) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(record, "record");
        FragmentActivity activity = sportsHomeAllFragment.getActivity();
        if (activity != null) {
            pqc.a().a("moduleid", 3).a("position1", Integer.valueOf(i + 2)).a("element", title).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
            if (TextUtils.isEmpty(record.getClientDataId())) {
                f2b.o("SportsHomeAllFragment", "onBindViewHolder: data exception ");
            } else {
                u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", record.getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", record.getSportMode()).navigation(activity, record.getSportMode());
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V0(final SportsHomeAllFragment sportsHomeAllFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1394116259, i, -1, "com.heytap.sports.home.frag.SportsHomeAllFragment.listCard.<anonymous> (SportsHomeAllFragment.kt:211)");
        }
        MutableLiveData<SportsHomeCalendarData> mutableLiveDataD = it.D();
        boolean z = sportsHomeAllFragment.isChinese;
        boolean zChangedInstance = composer.changedInstance(sportsHomeAllFragment);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.hzk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportsHomeAllFragment.W0(this.i, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        SportsCalendarComposeKt.h(mutableLiveDataD, z, (Function1) objRememberedValue, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit W0(SportsHomeAllFragment sportsHomeAllFragment, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, i);
        u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, -2).withLong("KEY_JUMP_DATE_TIME", calendar.getTimeInMillis()).navigation(sportsHomeAllFragment.requireActivity());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X0(SportsHomeAllFragment sportsHomeAllFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(102943833, i, -1, "com.heytap.sports.home.frag.SportsHomeAllFragment.listCard.<anonymous> (SportsHomeAllFragment.kt:170)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        final MutableState mutableState = (MutableState) objRememberedValue;
        LiveData<NearUIConfig.Status> liveDataP = a.m(sportsHomeAllFragment.requireActivity()).p();
        FragmentActivity fragmentActivityRequireActivity = sportsHomeAllFragment.requireActivity();
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            e eVar = new e(new Function1() { // from class: com.oplus.aiunit.vision.izk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportsHomeAllFragment.b1(mutableState, (NearUIConfig.Status) obj);
                }
            });
            composer.updateRememberedValue(eVar);
            objRememberedValue2 = eVar;
        }
        liveDataP.observe(fragmentActivityRequireActivity, (Observer) objRememberedValue2);
        MutableLiveData<List<List<Pair<Integer, Integer>>>> mutableLiveDataE = it.E();
        MutableLiveData<Boolean> mutableLiveDataZ0 = it.z0();
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.jzk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(SportsHomeAllFragment.c1(mutableState));
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        SportsAnnularPercentCardComposeKt.k(mutableLiveDataE, mutableLiveDataZ0, (Function0) objRememberedValue3, composer, RendererCapabilities.DECODER_SUPPORT_MASK);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final boolean Z0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void a1(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit b1(MutableState mutableState, NearUIConfig.Status status) {
        f2b.c("SportsHomeAllFragment", " CardAnnularPercentCompose getUiStatus() observe status:" + status);
        a1(mutableState, status == NearUIConfig.Status.FOLD);
        return Unit.INSTANCE;
    }

    public static final boolean c1(MutableState mutableState) {
        return Z0(mutableState);
    }

    public static final SportRecommendService e1() {
        Object objNavigation = u1.c().a("/recommend/SportRecommendService").navigation();
        if (objNavigation instanceof SportRecommendService) {
            return (SportRecommendService) objNavigation;
        }
        return null;
    }

    public final AiTrainerConsentService M0() {
        return (AiTrainerConsentService) this.consentService.getValue();
    }

    public final SportRecommendService P0() {
        return (SportRecommendService) this.recommendService.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Q0() {
        return ((Boolean) this.isDeviceSupportedRecommend.getValue()).booleanValue();
    }

    public final void f1() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportsHomeAllFragment$refreshExerciseLoadCard$1(this, null), 3, null);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_home_all_fragment;
    }

    public final void i1(boolean z) {
        this.isDeviceSupportedRecommend.setValue(Boolean.valueOf(z));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.isChinese = Intrinsics.areEqual(Locale.CHINA.getLanguage(), bra.c());
        this.recyclerCardLayout = (RecyclerView) g0(R$id.recycler_card_layout);
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), this.recyclerCardLayout);
        this.cardController = recyclerCardController;
        Intrinsics.checkNotNull(recyclerCardController);
        recyclerCardController.j(R0());
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    public boolean n0() {
        return true;
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    @Nullable
    public View o0() {
        return this.recyclerCardLayout;
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        f1();
        ip4 ip4Var = lo4.managerApi;
        this.lastRecommendMac = ip4Var.getCurrActiveMac();
        SportRecommendService sportRecommendServiceP0 = P0();
        boolean z = false;
        if (sportRecommendServiceP0 != null && sportRecommendServiceP0.Z3()) {
            z = true;
        }
        i1(z);
        ip4Var.e(this.deviceListener);
        ip4Var.q(this.deviceConnListener);
        lo4.businessApi.k(this.deviceAppListChangeListener);
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        ip4 ip4Var = lo4.managerApi;
        ip4Var.t(this.deviceListener);
        ip4Var.B(this.deviceConnListener);
        lo4.businessApi.b(this.deviceAppListChangeListener);
        super.onDetach();
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (i1f.c()) {
            SportRecommendService sportRecommendServiceP0 = P0();
            boolean z = false;
            if (sportRecommendServiceP0 != null && sportRecommendServiceP0.Z3()) {
                z = true;
            }
            i1(z);
        }
    }
}
