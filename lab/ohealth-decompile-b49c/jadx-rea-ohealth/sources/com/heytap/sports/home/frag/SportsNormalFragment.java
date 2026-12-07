package com.heytap.sports.home.frag;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.home.SportsHomeViewModel;
import com.heytap.sports.home.compose.SportsHomeCommonKt;
import com.heytap.sports.home.frag.SportsNormalFragment;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw6;
import com.oplus.aiunit.vision.h2l;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/heytap/sports/home/frag/SportsNormalFragment;", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/odk;", "w0", "()Ljava/util/List;", "Landroid/view/View;", "o0", "()Landroid/view/View;", "", "n0", "()Z", "", "h0", "()I", "view", "", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "t", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "cardController", "Landroidx/recyclerview/widget/RecyclerView;", "u", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerCardLayout", "Lcom/heytap/sports/home/SportsHomeViewModel;", "v", "Lcom/heytap/sports/home/SportsHomeViewModel;", "sportsHomeViewModel", "w", "Ljava/lang/Integer;", "tabKey", "Landroidx/compose/runtime/MutableState;", "Landroid/graphics/Bitmap;", "x", "Landroidx/compose/runtime/MutableState;", "bgImg", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsNormalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsNormalFragment.kt\ncom/heytap/sports/home/frag/SportsNormalFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,160:1\n1225#2,6:161\n*S KotlinDebug\n*F\n+ 1 SportsNormalFragment.kt\ncom/heytap/sports/home/frag/SportsNormalFragment\n*L\n123#1:161,6\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsNormalFragment extends SportsBaseFragment {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int z = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public RecyclerCardController cardController;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerCardLayout;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public SportsHomeViewModel sportsHomeViewModel;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Integer tabKey;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Bitmap> bgImg = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/home/frag/SportsNormalFragment$a;", "", "<init>", "()V", "", "tabKey", "Lcom/heytap/sports/home/frag/SportsNormalFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/home/frag/SportsNormalFragment;", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.home.frag.SportsNormalFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportsNormalFragment a(int tabKey) {
            SportsNormalFragment sportsNormalFragment = new SportsNormalFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tabKey", tabKey);
            sportsNormalFragment.setArguments(bundle);
            return sportsNormalFragment;
        }

        public Companion() {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit A0(final SportsNormalFragment sportsNormalFragment, SportsHomeViewModel vm, Composer composer, int i) {
        MutableLiveData<SportsHomeRecordData> mutableLiveDataT;
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-697799470, i, -1, "com.heytap.sports.home.frag.SportsNormalFragment.listCard.<anonymous> (SportsNormalFragment.kt:107)");
        }
        Integer num = sportsNormalFragment.tabKey;
        if (num == null) {
            composer.startReplaceGroup(-502218490);
        } else {
            composer.startReplaceGroup(-502218489);
            final int iIntValue = num.intValue();
            if (iIntValue != 3) {
                switch (iIntValue) {
                    case 6:
                        mutableLiveDataT = vm.Y();
                        break;
                    case 7:
                        mutableLiveDataT = vm.a0();
                        break;
                    case 8:
                        mutableLiveDataT = vm.V();
                        break;
                    case 9:
                        mutableLiveDataT = vm.d0();
                        break;
                    case 10:
                        mutableLiveDataT = vm.b0();
                        break;
                    case 11:
                        mutableLiveDataT = vm.R();
                        break;
                    case 12:
                        mutableLiveDataT = vm.U();
                        break;
                    case 13:
                        mutableLiveDataT = vm.W();
                        break;
                    default:
                        mutableLiveDataT = null;
                        break;
                }
            } else {
                mutableLiveDataT = vm.T();
            }
            boolean zChangedInstance = composer.changedInstance(sportsNormalFragment) | composer.changed(iIntValue);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function3() { // from class: com.oplus.aiunit.vision.v1l
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SportsNormalFragment.B0(this.i, iIntValue, (String) obj, ((Integer) obj2).intValue(), (TrackMetadataStat) obj3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            h2l.y(iIntValue, mutableLiveDataT, (Function3) objRememberedValue, composer, 0);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit B0(SportsNormalFragment sportsNormalFragment, int i, String title, int i2, TrackMetadataStat record) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(record, "record");
        FragmentActivity activity = sportsNormalFragment.getActivity();
        if (activity != null) {
            pqc.a aVarA = pqc.a();
            SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(i));
            Intrinsics.checkNotNull(sportsTabEnumC);
            aVarA.a("moduleid", sportsTabEnumC.getMoreRecordsTrack()).a("position1", Integer.valueOf(i2 + 2)).c("element", title);
            u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", record.getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", record.getSportMode()).navigation(activity, record.getSportMode());
        }
        return Unit.INSTANCE;
    }

    public static final Unit u0(SportsNormalFragment sportsNormalFragment, Bitmap bitmap) {
        sportsNormalFragment.bgImg.setValue(bitmap);
        return Unit.INSTANCE;
    }

    private final List<odk> w0() {
        odk.Companion companion = odk.INSTANCE;
        return CollectionsKt.listOf((Object[]) new odk[]{companion.b(true, this, ComposableLambdaKt.composableLambdaInstance(-879532719, true, new Function3() { // from class: com.oplus.aiunit.vision.s1l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsNormalFragment.y0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        })), odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(-697799470, true, new Function3() { // from class: com.oplus.aiunit.vision.t1l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsNormalFragment.A0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null), odk.Companion.d(companion, false, this, ComposableLambdaKt.composableLambdaInstance(-516066221, true, new Function3() { // from class: com.oplus.aiunit.vision.u1l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportsNormalFragment.x0(this.i, (SportsHomeViewModel) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 1, null)});
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit x0(SportsNormalFragment sportsNormalFragment, SportsHomeViewModel vm, Composer composer, int i) {
        MutableLiveData<SportsHomeRecordData> mutableLiveDataT;
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-516066221, i, -1, "com.heytap.sports.home.frag.SportsNormalFragment.listCard.<anonymous> (SportsNormalFragment.kt:140)");
        }
        Integer num = sportsNormalFragment.tabKey;
        if (num == null) {
            composer.startReplaceGroup(1854182198);
        } else {
            composer.startReplaceGroup(1854182199);
            int iIntValue = num.intValue();
            if (iIntValue != 3) {
                switch (iIntValue) {
                    case 6:
                        mutableLiveDataT = vm.Y();
                        break;
                    case 7:
                        mutableLiveDataT = vm.a0();
                        break;
                    case 8:
                        mutableLiveDataT = vm.V();
                        break;
                    case 9:
                        mutableLiveDataT = vm.d0();
                        break;
                    case 10:
                        mutableLiveDataT = vm.b0();
                        break;
                    case 11:
                        mutableLiveDataT = vm.R();
                        break;
                    case 12:
                        mutableLiveDataT = vm.U();
                        break;
                    case 13:
                        mutableLiveDataT = vm.W();
                        break;
                    default:
                        mutableLiveDataT = null;
                        break;
                }
            } else {
                mutableLiveDataT = vm.T();
            }
            fw6.b(iIntValue, mutableLiveDataT, composer, 0);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y0(SportsNormalFragment sportsNormalFragment, SportsHomeViewModel it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-879532719, i, -1, "com.heytap.sports.home.frag.SportsNormalFragment.listCard.<anonymous> (SportsNormalFragment.kt:97)");
        }
        Integer num = sportsNormalFragment.tabKey;
        if (num == null) {
            composer.startReplaceGroup(1436268448);
        } else {
            composer.startReplaceGroup(1436268449);
            int iIntValue = num.intValue();
            SportsHomeViewModel sportsHomeViewModel = sportsNormalFragment.sportsHomeViewModel;
            Intrinsics.checkNotNull(sportsHomeViewModel);
            h2l.q(iIntValue, sportsHomeViewModel, sportsNormalFragment.bgImg, composer, 0);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_home_normal_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        Integer num;
        SportsTabEnum sportsTabEnumC;
        Integer fragmentHomeCardBg;
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("tabKey")) : null;
        this.tabKey = numValueOf;
        f2b.c("SportsNormalFragment", "initData() tabKey=" + numValueOf + "; this=" + this);
        if (getContext() == null || (num = this.tabKey) == null || (sportsTabEnumC = d3l.c(num)) == null || (fragmentHomeCardBg = sportsTabEnumC.getFragmentHomeCardBg()) == null) {
            return;
        }
        int iIntValue = fragmentHomeCardBg.intValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SportsHomeCommonKt.a(contextRequireContext, iIntValue, oth.a(getContext(), 328.0f), oth.a(getContext(), 240.0f), new Function1() { // from class: com.oplus.aiunit.vision.r1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsNormalFragment.u0(this.i, (Bitmap) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        f2b.c("SportsNormalFragment", "initView() this=" + this);
        this.recyclerCardLayout = (RecyclerView) g0(R$id.recycler_card_layout);
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), this.recyclerCardLayout);
        this.cardController = recyclerCardController;
        Intrinsics.checkNotNull(recyclerCardController);
        recyclerCardController.j(w0());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.sportsHomeViewModel = (SportsHomeViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportsHomeViewModel.class);
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    public boolean n0() {
        return false;
    }

    @Override // com.heytap.sports.home.frag.SportsBaseFragment
    @Nullable
    public View o0() {
        return this.recyclerCardLayout;
    }
}
