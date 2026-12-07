package com.heytap.health.step.detail.ui.stephistory2;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.adapter.FragmentViewHolder;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.base.view.OnPageChangeCallback;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sport.sportrecord.SportRecordService;
import com.heytap.health.step.R$array;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$menu;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.StepDetailActivity;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailDayFrag;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailMonthFrag;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailWeekFrag;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailYearFrag;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.tcl;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.z61;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/step/StepHistoryActivity")
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002STB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\nJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R#\u0010G\u001a\n C*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010-\u001a\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010-\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u000e¨\u0006U"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/StepDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "Lcom/oplus/aiunit/vision/z61;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "initView", "", "allowViewSizeControl", "()Z", "enableCardTransition", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "ya", "()Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "onRestoreInstanceState", "outState", "onSaveInstanceState", "onDestroy", "finish", "Ja", "Ea", "initToolbar", "Da", "", CityBean.POS, "Na", "(I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "defaultTabIndex", "Lcom/oplus/aiunit/vision/tcl;", "j", "Lkotlin/Lazy;", "Aa", "()Lcom/oplus/aiunit/vision/tcl;", "stepGoalLogic", "", "k", "J", "lastClickTime", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", CmcdData.STREAM_TYPE_LIVE, "Ba", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "viewModel", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "Landroidx/viewpager2/widget/ViewPager2;", "n", "Landroidx/viewpager2/widget/ViewPager2;", "stepDetailVp2", "Lcom/heytap/health/base/view/ViewPagerTabLayout;", "kotlin.jvm.PlatformType", "o", "Ca", "()Lcom/heytap/health/base/view/ViewPagerTabLayout;", "viewPagerTabLayout", TtmlNode.TAG_P, "Landroid/view/Menu;", "currentMenu", "Lcom/heytap/health/base/share/SportShareDataBean;", "q", "za", "()Lcom/heytap/health/base/share/SportShareDataBean;", "shareDataBean", "Ga", "isFromFamily", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleFragAdapter", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailActivity extends BaseActivity implements z61 {

    /* renamed from: i, reason: from kotlin metadata */
    public int defaultTabIndex;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: n, reason: from kotlin metadata */
    public ViewPager2 stepDetailVp2;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Menu currentMenu;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy stepGoalLogic = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.k8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailActivity.La(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    public long lastClickTime = System.currentTimeMillis();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailActivity.Oa(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPagerTabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailActivity.Pa(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy shareDataBean = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailActivity.Ka();
        }
    });

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/StepDetailActivity$SimpleFragAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "fragmentList", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/StepDetailActivity;Landroidx/fragment/app/FragmentActivity;Ljava/util/List;)V", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "Landroidx/viewpager2/adapter/FragmentViewHolder;", "holder", "", "t", "(Landroidx/viewpager2/adapter/FragmentViewHolder;)V", CmcdData.STREAMING_FORMAT_SS, "(I)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "j", "Ljava/util/List;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStepDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailActivity.kt\ncom/heytap/health/step/detail/ui/stephistory2/StepDetailActivity$SimpleFragAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,358:1\n295#2,2:359\n295#2,2:361\n295#2,2:363\n295#2,2:365\n*S KotlinDebug\n*F\n+ 1 StepDetailActivity.kt\ncom/heytap/health/step/detail/ui/stephistory2/StepDetailActivity$SimpleFragAdapter\n*L\n312#1:359,2\n313#1:361,2\n314#1:363,2\n315#1:365,2\n*E\n"})
    public final class SimpleFragAdapter extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final FragmentActivity activity;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public List<? extends StepDetailBaseFrag> fragmentList;
        public final /* synthetic */ StepDetailActivity k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleFragAdapter(@NotNull StepDetailActivity stepDetailActivity, @NotNull FragmentActivity activity, List<? extends StepDetailBaseFrag> fragmentList) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(fragmentList, "fragmentList");
            this.k = stepDetailActivity;
            this.activity = activity;
            this.fragmentList = fragmentList;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            f2b.o("StepDetailActivity", "createFragment:" + position + " ===");
            StepDetailBaseFrag stepDetailBaseFrag = this.fragmentList.get(position);
            StepDetailActivity stepDetailActivity = this.k;
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", stepDetailActivity.familyDetailConfig);
            stepDetailBaseFrag.setArguments(bundle);
            return stepDetailBaseFrag;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.fragmentList.size();
        }

        @Nullable
        public final StepDetailBaseFrag s(int position) {
            Object next;
            Fragment fragment;
            Object next2;
            Object next3;
            Object next4;
            List<Fragment> fragments = this.activity.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (position < 0 || position >= fragments.size()) {
                return null;
            }
            if (position == 0) {
                Iterator<T> it = fragments.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Fragment) next) instanceof StepDetailDayFrag) {
                        break;
                    }
                }
                fragment = (Fragment) next;
            } else if (position == 1) {
                Iterator<T> it2 = fragments.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (((Fragment) next2) instanceof StepDetailWeekFrag) {
                        break;
                    }
                }
                fragment = (Fragment) next2;
            } else if (position == 2) {
                Iterator<T> it3 = fragments.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (((Fragment) next3) instanceof StepDetailMonthFrag) {
                        break;
                    }
                }
                fragment = (Fragment) next3;
            } else if (position != 3) {
                fragment = null;
            } else {
                Iterator<T> it4 = fragments.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                    if (((Fragment) next4) instanceof StepDetailYearFrag) {
                        break;
                    }
                }
                fragment = (Fragment) next4;
            }
            StepDetailBaseFrag stepDetailBaseFrag = (StepDetailBaseFrag) fragment;
            if ((stepDetailBaseFrag != null ? stepDetailBaseFrag.getView() : null) == null) {
                return null;
            }
            return stepDetailBaseFrag;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(@NotNull FragmentViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewDetachedFromWindow(holder);
            f2b.o("StepDetailActivity", "onViewDetachedFromWindow:" + holder.getAdapterPosition());
            this.fragmentList.get(holder.getAdapterPosition()).O2();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public static final Unit Fa(StepDetailActivity stepDetailActivity, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        stepDetailActivity.Ca().setSliderWidth(oth.a(stepDetailActivity.Ca().getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final boolean Ga() {
        return this.familyDetailConfig != null;
    }

    public static final Unit Ha(Integer num) {
        return Unit.INSTANCE;
    }

    public static final Unit Ia(int i) {
        f2b.o("StepDetailActivity", "reset goal success");
        return Unit.INSTANCE;
    }

    private final void Ja() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            this.defaultTabIndex = stringExtra != null ? Integer.parseInt(stringExtra) : 0;
        } catch (Exception e) {
            f2b.h("StepDetailActivity", "parseIntent exception: ", e);
        }
        Intent intent = getIntent();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
    }

    public static final SportShareDataBean Ka() {
        return new SportShareDataBean();
    }

    public static final tcl La(final StepDetailActivity stepDetailActivity) {
        return new tcl(stepDetailActivity, new Function1() { // from class: com.oplus.aiunit.vision.o8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailActivity.Ma(this.i, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit Ma(StepDetailActivity stepDetailActivity, int i) {
        stepDetailActivity.Ba().i0().postValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final StepDetailViewModel Oa(StepDetailActivity stepDetailActivity) {
        return (StepDetailViewModel) new ViewModelProvider(stepDetailActivity).get(StepDetailViewModel.class);
    }

    public static final ViewPagerTabLayout Pa(StepDetailActivity stepDetailActivity) {
        return (ViewPagerTabLayout) stepDetailActivity.findViewById(R$id.view_pager_tab_layout);
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.step_steps));
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
    }

    @NotNull
    public final tcl Aa() {
        return (tcl) this.stepGoalLogic.getValue();
    }

    public final StepDetailViewModel Ba() {
        return (StepDetailViewModel) this.viewModel.getValue();
    }

    public final ViewPagerTabLayout Ca() {
        return (ViewPagerTabLayout) this.viewPagerTabLayout.getValue();
    }

    public final void Da() {
        ViewPager2 viewPager2 = this.stepDetailVp2;
        final ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        ViewPager2 viewPager23 = this.stepDetailVp2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
        } else {
            viewPager22 = viewPager23;
        }
        viewPager2.registerOnPageChangeCallback(new OnPageChangeCallback(viewPager22) { // from class: com.heytap.health.step.detail.ui.stephistory2.StepDetailActivity$initPageSelectedListener$1
            @Override // com.heytap.health.base.view.OnPageChangeCallback, androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                f2b.o("StepDetailActivity", "initPageSelectedListener onPageSelected:" + position);
                ViewPager2 viewPager24 = this.j.stepDetailVp2;
                if (viewPager24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
                    viewPager24 = null;
                }
                RecyclerView.Adapter adapter = viewPager24.getAdapter();
                if (adapter instanceof StepDetailActivity.SimpleFragAdapter) {
                    StepDetailActivity.SimpleFragAdapter simpleFragAdapter = (StepDetailActivity.SimpleFragAdapter) adapter;
                    StepDetailBaseFrag stepDetailBaseFragS = simpleFragAdapter.s(position);
                    if (stepDetailBaseFragS != null) {
                        stepDetailBaseFragS.Z1();
                    }
                    StepDetailBaseFrag stepDetailBaseFragS2 = simpleFragAdapter.s(position - 1);
                    if (stepDetailBaseFragS2 != null) {
                        stepDetailBaseFragS2.U1();
                    }
                    StepDetailBaseFrag stepDetailBaseFragS3 = simpleFragAdapter.s(position + 1);
                    if (stepDetailBaseFragS3 != null) {
                        stepDetailBaseFragS3.U1();
                    }
                }
            }
        });
    }

    public final void Ea() {
        za().setCardTitleType(w0h.j(R$string.step_steps));
        Object objNavigation = u1.c().a("/sports/SportRecordService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.sport.sportrecord.SportRecordService");
        ((SportRecordService) objNavigation).U2(null, za(), null);
    }

    public final void Na(int pos) {
        f2b.o("StepDetailActivity", "switchToPos");
        Ca().setCurrentPosition(pos);
        ViewPager2 viewPager2 = this.stepDetailVp2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(pos, false);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        finishToMoveBack(this);
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R$id.step_detail_vp2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewPager2 viewPager2 = (ViewPager2) viewFindViewById;
        this.stepDetailVp2 = viewPager2;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        viewPager2.setAdapter(new SimpleFragAdapter(this, this, CollectionsKt.listOf((Object[]) new StepDetailBaseFrag[]{new StepDetailDayFrag(), new StepDetailWeekFrag(), new StepDetailMonthFrag(), new StepDetailYearFrag()})));
        ViewPager2 viewPager23 = this.stepDetailVp2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
        } else {
            viewPager22 = viewPager23;
        }
        viewPager22.setOffscreenPageLimit(4);
        String[] stringArray = getResources().getStringArray(R$array.lib_base_day_week_month_year);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        Ca().setTabsText(stringArray);
        Ca().n(this.defaultTabIndex, false);
        a.m(Ca().getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.p8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailActivity.Fa(this.i, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, Ca());
        Na(this.defaultTabIndex);
        initToolbar();
        Da();
        Ea();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.step_activity_step_detail);
        changeStatusBarStyle(this, w0h.e(R$color.lib_base_card_white_bg));
        Ja();
        initView();
        if (savedInstanceState != null) {
            int i = savedInstanceState.getInt("curVpPos");
            ViewPager2 viewPager2 = this.stepDetailVp2;
            ViewPager2 viewPager22 = null;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
                viewPager2 = null;
            }
            f2b.o("StepDetailActivity", "onCreate saveInstance vp:" + viewPager2 + ",curVpPos:" + i);
            ViewPager2 viewPager23 = this.stepDetailVp2;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            } else {
                viewPager22 = viewPager23;
            }
            viewPager22.setCurrentItem(i);
        }
        Ba().m0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.i8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailActivity.Ha((Integer) obj);
            }
        }));
        Ba().G0();
        new StepResLogic().e(this);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (Ga()) {
            getMenuInflater().inflate(R$menu.step_menu_history_step_family, menu);
            bc6.b(menu.findItem(R$id.instruction), R$drawable.lib_base_menu_information_xiaomi);
        } else {
            getMenuInflater().inflate(R$menu.step_menu_history_step, menu);
        }
        this.currentMenu = menu;
        menu.findItem(R$id.step_resource).setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Ba().F0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (System.currentTimeMillis() - this.lastClickTime < 500) {
            return true;
        }
        this.lastClickTime = System.currentTimeMillis();
        int itemId = item.getItemId();
        if (itemId == R$id.step_goal) {
            if (iln.c()) {
                return true;
            }
            pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 1).a("targetstep", Integer.valueOf(Aa().getStepGoal())).b();
            Aa().i(new Function1() { // from class: com.oplus.aiunit.vision.j8l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StepDetailActivity.Ia(((Integer) obj).intValue());
                }
            });
        } else if (itemId == R$id.instruction) {
            if (!Ga()) {
                pqc.a().a("moduleid", 2).a("position1", 2).a("position2", 2).b();
            }
            u1.c().a("/step/StepDataInstructionActivity").navigation();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        int i = savedInstanceState.getInt("curVpPos");
        ViewPager2 viewPager2 = this.stepDetailVp2;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        f2b.o("StepDetailActivity", "onRestoreInstanceState vp:" + viewPager2 + ",curVpPos:" + i);
        ViewPager2 viewPager23 = this.stepDetailVp2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
        } else {
            viewPager22 = viewPager23;
        }
        viewPager22.setCurrentItem(i);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ViewPager2 viewPager2 = this.stepDetailVp2;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        f2b.o("StepDetailActivity", "onSaveInstanceState curVpPos:" + viewPager2.getCurrentItem());
        ViewPager2 viewPager23 = this.stepDetailVp2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
        } else {
            viewPager22 = viewPager23;
        }
        outState.putInt("curVpPos", viewPager22.getCurrentItem());
    }

    @Nullable
    public final StepDetailBaseFrag ya() {
        ViewPager2 viewPager2 = this.stepDetailVp2;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager2 = null;
        }
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        if (adapter == null) {
            return null;
        }
        SimpleFragAdapter simpleFragAdapter = (SimpleFragAdapter) adapter;
        ViewPager2 viewPager23 = this.stepDetailVp2;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager23 = null;
        }
        ViewPager2 viewPager24 = this.stepDetailVp2;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
            viewPager24 = null;
        }
        f2b.o("StepDetailActivity", "getCurSelectedFragment vp:" + viewPager23 + ", curItem:" + viewPager24.getCurrentItem());
        ViewPager2 viewPager25 = this.stepDetailVp2;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepDetailVp2");
        } else {
            viewPager22 = viewPager25;
        }
        return simpleFragAdapter.s(viewPager22.getCurrentItem());
    }

    public final SportShareDataBean za() {
        return (SportShareDataBean) this.shareDataBean.getValue();
    }
}
