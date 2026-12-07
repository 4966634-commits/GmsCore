package com.heytap.sports.record.stat;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.sports.R$array;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.list.SportModeSelectPanelFrag;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.list.vm.SportTypeSelectViewModel;
import com.heytap.sports.record.stat.SportRecordsStatisticsActivity;
import com.heytap.sports.record.stat.p004const.SportStatDateType;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/RecordStatisticsListPage")
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0002STB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u0004J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J)\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00105\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00105\u001a\u0004\bO\u0010P¨\u0006W²\u0006\f\u0010V\u001a\u00020U8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/record/stat/SportRecordsStatisticsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "Ga", "initToolbar", "Fa", "", "sportType", "", "sportName", "Sa", "(ILjava/lang/String;)V", "Ua", "(I)V", "Ra", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "Ja", "Ma", "isFullScreen", "isScaleDisplayDensity", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "mSportType", "j", "mDefaultTabIndex", "", "k", "Ljava/lang/Long;", "mDefaultTime", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Integer;", "mDefaultGroupByIndex", "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "allSportNode", "Landroid/widget/TextView;", "n", "Lkotlin/Lazy;", "Da", "()Landroid/widget/TextView;", "tvSportTitle", "Landroid/widget/ImageView;", "o", "Aa", "()Landroid/widget/ImageView;", "ivSportTitle", "Landroid/view/View;", TtmlNode.TAG_P, "za", "()Landroid/view/View;", "constraintRoot", "Lcom/heytap/health/base/view/ViewPagerTabLayout;", "q", "Ea", "()Lcom/heytap/health/base/view/ViewPagerTabLayout;", "viewPagerTabLayout", "Landroidx/viewpager2/widget/ViewPager2;", "r", "Ca", "()Landroidx/viewpager2/widget/ViewPager2;", "mViewPager", "Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", CmcdData.STREAMING_FORMAT_SS, "Ba", "()Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "mViewModel", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/sports/record/list/vm/SportTypeSelectViewModel;", "selectTypeViveModel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordsStatisticsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordsStatisticsActivity.kt\ncom/heytap/sports/record/stat/SportRecordsStatisticsActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,274:1\n70#2,11:275\n70#2,11:286\n*S KotlinDebug\n*F\n+ 1 SportRecordsStatisticsActivity.kt\ncom/heytap/sports/record/stat/SportRecordsStatisticsActivity\n*L\n70#1:275,11\n113#1:286,11\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordsStatisticsActivity extends BaseActivity {
    public static final int u = 8;

    /* renamed from: j, reason: from kotlin metadata */
    public int mDefaultTabIndex;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Long mDefaultTime;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer mDefaultGroupByIndex;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public SportModeSelectNode allSportNode;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    public int mSportType = -2;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvSportTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatisticsActivity.Ta(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivSportTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatisticsActivity.Pa(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy constraintRoot = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ook
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatisticsActivity.ya(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPagerTabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatisticsActivity.Va(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatisticsActivity.Qa(this.i);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/record/stat/SportRecordsStatisticsActivity$b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "", "Landroidx/fragment/app/Fragment;", "fragments", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/List;)V", "", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public List<? extends Fragment> fragments;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull List<? extends Fragment> fragments) {
            super(fragmentManager, lifecycle);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(fragments, "fragments");
            this.fragments = fragments;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            return this.fragments.get(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.fragments.size();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    public SportRecordsStatisticsActivity() {
        final Function0 function0 = null;
        this.mViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SportStatisticsViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final ViewPager2 Ca() {
        Object value = this.mViewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    private final ViewPagerTabLayout Ea() {
        Object value = this.viewPagerTabLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPagerTabLayout) value;
    }

    private final void Fa() throws Resources.NotFoundException {
        String name;
        DataHelper dataHelper = DataHelper.a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        SportModeSelectNode sportModeSelectNodeC = dataHelper.c(resources, DataHelper.SportNameType.StatName);
        this.allSportNode = sportModeSelectNodeC;
        SportModeSelectNode sportModeSelectNodeFindNode = sportModeSelectNodeC != null ? sportModeSelectNodeC.findNode(this.mSportType) : null;
        if (sportModeSelectNodeFindNode == null) {
            sportModeSelectNodeFindNode = this.allSportNode;
        }
        if (sportModeSelectNodeFindNode == null || (name = sportModeSelectNodeFindNode.getName()) == null) {
            name = "";
        }
        Da().setText(name);
        pqc.d().a("moduleid", -1).a("element", name).b();
        Ua(this.mSportType);
    }

    private final void Ga() {
        this.mSportType = getIntent().getIntExtra("KEY_INTENT_SPORT_TYPE", this.mSportType);
        this.mDefaultTabIndex = getIntent().getIntExtra("KEY_INTENT_DEFAULT_TAB", this.mDefaultTabIndex);
        this.mDefaultTime = Long.valueOf(getIntent().getLongExtra("KEY_INTENT_DEFAULT_TIME", -1L));
        this.mDefaultGroupByIndex = Integer.valueOf(getIntent().getIntExtra("KEY_INTENT_GROUP_INDEX", -1));
        Long l = this.mDefaultTime;
        Intrinsics.checkNotNull(l);
        if (l.longValue() == -1) {
            this.mDefaultTime = null;
        }
        Integer num = this.mDefaultGroupByIndex;
        Intrinsics.checkNotNull(num);
        if (num.intValue() == -1) {
            this.mDefaultGroupByIndex = null;
        }
    }

    public static final void Ha(SportRecordsStatisticsActivity sportRecordsStatisticsActivity, View view) throws Resources.NotFoundException {
        sportRecordsStatisticsActivity.Ra();
    }

    public static final void Ia(SportRecordsStatisticsActivity sportRecordsStatisticsActivity, View view) throws Resources.NotFoundException {
        sportRecordsStatisticsActivity.Ra();
    }

    public static final SportTypeSelectViewModel Ka(Lazy<SportTypeSelectViewModel> lazy) {
        return lazy.getValue();
    }

    public static final Unit La(SportRecordsStatisticsActivity sportRecordsStatisticsActivity, Integer num) {
        SportModeSelectNode sportModeSelectNodeFindNode;
        String name;
        SportModeSelectNode sportModeSelectNode = sportRecordsStatisticsActivity.allSportNode;
        if (sportModeSelectNode != null) {
            Intrinsics.checkNotNull(num);
            sportModeSelectNodeFindNode = sportModeSelectNode.findNode(num.intValue());
        } else {
            sportModeSelectNodeFindNode = null;
        }
        if (sportModeSelectNodeFindNode == null || (name = sportModeSelectNodeFindNode.getName()) == null) {
            name = "";
        }
        pqc.d().a("moduleid", -1).a("element", name).b();
        sportRecordsStatisticsActivity.Da().setText(name);
        Intrinsics.checkNotNull(num);
        sportRecordsStatisticsActivity.mSportType = num.intValue();
        sportRecordsStatisticsActivity.Sa(num.intValue(), name);
        f2b.c("SportRecordsStatisticsActivity", "report sport mode type:" + num + "; name:" + name);
        pqc.a().a("moduleid", 1).a("element", name).b();
        return Unit.INSTANCE;
    }

    public static final Unit Na(SportRecordsStatisticsActivity sportRecordsStatisticsActivity, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        sportRecordsStatisticsActivity.Ea().setSliderWidth(oth.a(sportRecordsStatisticsActivity.Ea().getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    public static final void Oa(List list, int i) {
        pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i + 1)).b();
        Object obj = list.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.sports.record.stat.SportRecordsStatFragment");
        ((SportRecordsStatFragment) obj).X0();
    }

    public static final ImageView Pa(SportRecordsStatisticsActivity sportRecordsStatisticsActivity) {
        return (ImageView) sportRecordsStatisticsActivity.findViewById(R$id.iv_sport_type);
    }

    public static final ViewPager2 Qa(SportRecordsStatisticsActivity sportRecordsStatisticsActivity) {
        return (ViewPager2) sportRecordsStatisticsActivity.findViewById(R$id.view_pager);
    }

    private final void Ra() throws Resources.NotFoundException {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        DataHelper dataHelper = DataHelper.a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new SportModeSelectPanelFrag(this.mSportType, dataHelper.c(resources, DataHelper.SportNameType.SimpleName)));
        cOUIBottomSheetDialogFragment.show(getSupportFragmentManager(), "");
    }

    public static final TextView Ta(SportRecordsStatisticsActivity sportRecordsStatisticsActivity) {
        return (TextView) sportRecordsStatisticsActivity.findViewById(R$id.tv_sportType);
    }

    public static final ViewPagerTabLayout Va(SportRecordsStatisticsActivity sportRecordsStatisticsActivity) {
        return (ViewPagerTabLayout) sportRecordsStatisticsActivity.findViewById(R$id.tab_layout);
    }

    private final void initToolbar() {
        View viewFindViewById = findViewById(R$id.include_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        initToolbar(this, (COUIToolbar) viewFindViewById, true);
        Da().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kok
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                SportRecordsStatisticsActivity.Ha(this.i, view);
            }
        });
        Aa().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lok
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                SportRecordsStatisticsActivity.Ia(this.i, view);
            }
        });
        setTitle("");
    }

    public static final View ya(SportRecordsStatisticsActivity sportRecordsStatisticsActivity) {
        return sportRecordsStatisticsActivity.findViewById(R$id.view_bg);
    }

    public final ImageView Aa() {
        Object value = this.ivSportTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final SportStatisticsViewModel Ba() {
        return (SportStatisticsViewModel) this.mViewModel.getValue();
    }

    public final TextView Da() {
        Object value = this.tvSportTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void Ja() {
        final Function0 function0 = null;
        Ka(new ViewModelLazy(Reflection.getOrCreateKotlinClass(SportTypeSelectViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$initViewModel$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$initViewModel$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$initViewModel$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        })).o().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.hok
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordsStatisticsActivity.La(this.i, (Integer) obj);
            }
        }));
    }

    public final void Ma() throws Resources.NotFoundException {
        rlo.d(this, Ea());
        com.heytap.health.base.resposiveui.config.a.m(Ea().getContext()).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.iok
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordsStatisticsActivity.Na(this.i, (NearUIConfig.Status) obj);
            }
        }));
        String[] stringArray = getResources().getStringArray(R$array.sports_records_statistics_date_tabs);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        Ea().setTabsText(stringArray);
        final ArrayList arrayList = new ArrayList();
        int length = stringArray.length;
        int i = 0;
        while (i < length) {
            SportStatDateType sportStatDateType = i != 0 ? i != 1 ? i != 2 ? SportStatDateType.Total : SportStatDateType.Year : SportStatDateType.Month : SportStatDateType.Week;
            arrayList.add(i == this.mDefaultTabIndex ? SportRecordsStatFragment.INSTANCE.a(this.mSportType, sportStatDateType, this.mDefaultTime, this.mDefaultGroupByIndex) : SportRecordsStatFragment.INSTANCE.a(this.mSportType, sportStatDateType, null, null));
            i++;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        b bVar = new b(supportFragmentManager, getLifecycle(), arrayList);
        Ca().setUserInputEnabled(true);
        Ca().setAdapter(bVar);
        Ca().setOffscreenPageLimit(3);
        ViewPager2 viewPager2Ca = Ca();
        int length2 = stringArray.length;
        int i2 = this.mDefaultTabIndex;
        if (i2 < 0 || i2 >= length2) {
            i2 = 0;
        }
        viewPager2Ca.setCurrentItem(i2, false);
        Ea().setItemClickListener(new ViewPagerTabLayout.b() { // from class: com.oplus.aiunit.vision.jok
            @Override // com.heytap.health.base.view.ViewPagerTabLayout.b
            public final void a(int i3) {
                SportRecordsStatisticsActivity.Oa(arrayList, i3);
            }
        });
        Ca().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sports.record.stat.SportRecordsStatisticsActivity$initViewPager$3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(position + 1)).b();
                Fragment fragment = arrayList.get(position);
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.sports.record.stat.SportRecordsStatFragment");
                ((SportRecordsStatFragment) fragment).X0();
            }
        });
    }

    public final void Sa(int sportType, String sportName) {
        f2b.c("SportRecordsStatisticsActivity", "switchSportType() sportType:" + sportType);
        Ba().y().postValue(Integer.valueOf(sportType));
        Ua(sportType);
    }

    public final void Ua(int sportType) {
        if (ml0.o(this)) {
            View viewZa = za();
            int i = R$color.lib_base_card_white_bg;
            viewZa.setBackgroundColor(getColor(i));
            changeStatusBarStyle(this, getColor(i));
            return;
        }
        if (sportType == -2) {
            za().setBackgroundColor(-1);
            changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        } else {
            za().setBackgroundColor(0);
            changeStatusBarStyle(this, getColor(R$color.lib_base_common_background_color));
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity
    public boolean isScaleDisplayDensity() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (!bfk.j(resultCode)) {
            setResult(0);
            return;
        }
        SportModeSelectNode sportModeSelectNode = this.allSportNode;
        SportModeSelectNode sportModeSelectNodeFindNode = sportModeSelectNode != null ? sportModeSelectNode.findNode(resultCode) : null;
        if (sportModeSelectNodeFindNode != null) {
            Sa(sportModeSelectNodeFindNode.getType(), sportModeSelectNodeFindNode.getName());
        }
        setResult(resultCode);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        View decorView;
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        setContentView(R$layout.sports_activity_sport_records_statistics);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        Ga();
        initToolbar();
        Ja();
        Ma();
        Fa();
        pqc.d().a("moduleid", -1).b();
    }

    public final View za() {
        Object value = this.constraintRoot.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }
}
