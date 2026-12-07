package com.heytap.sports.record.list;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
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
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.list.SportRecordListActivity;
import com.heytap.sports.record.list.SportRecordListFragment;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.list.vm.SportTypeSelectViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import fitness.support.v7.widget.JToolbar;
import kotlin.Function;
import kotlin.Lazy;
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
@Route(path = "/sports/RecordListPage")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 V2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001WB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u000fJ\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0012H\u0014¢\u0006\u0004\b&\u0010\u0015J\u0019\u0010'\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b'\u0010\u0015J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005J+\u0010.\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0005R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lcom/heytap/sports/record/list/SportRecordListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/sports/record/list/SportRecordListFragment$b;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "ta", "(Landroid/content/Intent;)V", "ya", "initToolbar", "", "isFullScreen", "()Z", "allowViewSizeControl", "enableCardTransition", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "initView", "hasData", "S7", "(Z)V", "baseActivity", "fitStatusBar", "(Lcom/heytap/health/base/base/BaseActivity;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "isScaleDisplayDensity", "outState", "onSaveInstanceState", "Ba", "ua", "recordType", "", "sportName", "", "dateTime", "Ca", "(ILjava/lang/String;Ljava/lang/Long;)V", "Aa", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "fitHisTitleSpinner", "Lfitness/support/v7/widget/JToolbar;", "j", "Lfitness/support/v7/widget/JToolbar;", "fitToolbar", "k", "I", "mRecordType", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Long;", "mDefaultJumpDateTime", "Landroid/util/SparseArray;", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/util/SparseArray;", "mCacheRecordPage", "n", "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "o", "mAllRecordFragment", "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", TtmlNode.TAG_P, "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "allSportNode", "Lcom/heytap/sports/record/list/vm/SportTypeSelectViewModel;", "q", "Lkotlin/Lazy;", "sa", "()Lcom/heytap/sports/record/list/vm/SportTypeSelectViewModel;", "mViewModel", "r", "J", "lastClickTime", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListActivity.kt\ncom/heytap/sports/record/list/SportRecordListActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,315:1\n70#2,11:316\n*S KotlinDebug\n*F\n+ 1 SportRecordListActivity.kt\ncom/heytap/sports/record/list/SportRecordListActivity\n*L\n75#1:316,11\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordListActivity extends BaseActivity implements SportRecordListFragment.b {
    public static final int t = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public TextView fitHisTitleSpinner;

    /* renamed from: j, reason: from kotlin metadata */
    public JToolbar fitToolbar;

    /* renamed from: k, reason: from kotlin metadata */
    public int mRecordType;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Long mDefaultJumpDateTime;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SparseArray<Fragment> mCacheRecordPage = new SparseArray<>();

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Fragment mCurrentFragment;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Fragment mAllRecordFragment;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public SportModeSelectNode allSportNode;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel;

    /* renamed from: r, reason: from kotlin metadata */
    public long lastClickTime;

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

    public SportRecordListActivity() {
        final Function0 function0 = null;
        this.mViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SportTypeSelectViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sports.record.list.SportRecordListActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sports.record.list.SportRecordListActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.sports.record.list.SportRecordListActivity$special$$inlined$viewModels$default$3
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

    public static /* synthetic */ void Da(SportRecordListActivity sportRecordListActivity, int i, String str, Long l, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            l = null;
        }
        sportRecordListActivity.Ca(i, str, l);
    }

    private final void initToolbar() {
        if (this.fitToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
        }
        JToolbar jToolbar = null;
        if (isFullScreen()) {
            JToolbar jToolbar2 = this.fitToolbar;
            if (jToolbar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
                jToolbar2 = null;
            }
            int paddingTop = jToolbar2.getPaddingTop() + oth.g();
            JToolbar jToolbar3 = this.fitToolbar;
            if (jToolbar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
                jToolbar3 = null;
            }
            JToolbar jToolbar4 = this.fitToolbar;
            if (jToolbar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
                jToolbar4 = null;
            }
            int paddingStart = jToolbar4.getPaddingStart();
            JToolbar jToolbar5 = this.fitToolbar;
            if (jToolbar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
                jToolbar5 = null;
            }
            int paddingEnd = jToolbar5.getPaddingEnd();
            JToolbar jToolbar6 = this.fitToolbar;
            if (jToolbar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
                jToolbar6 = null;
            }
            jToolbar3.setPadding(paddingStart, paddingTop, paddingEnd, jToolbar6.getPaddingBottom());
        }
        JToolbar jToolbar7 = this.fitToolbar;
        if (jToolbar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
            jToolbar7 = null;
        }
        jToolbar7.setTitle("");
        JToolbar jToolbar8 = this.fitToolbar;
        if (jToolbar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
            jToolbar8 = null;
        }
        initToolbar(this, jToolbar8, true);
        TextView textView = this.fitHisTitleSpinner;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitHisTitleSpinner");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                SportRecordListActivity.va(this.i, view);
            }
        });
        ((ImageView) findViewById(R$id.fit_his_title_down)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.slk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                SportRecordListActivity.wa(this.i, view);
            }
        });
        JToolbar jToolbar9 = this.fitToolbar;
        if (jToolbar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
            jToolbar9 = null;
        }
        jToolbar9.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordListActivity.xa(this.i, view);
            }
        });
        JToolbar jToolbar10 = this.fitToolbar;
        if (jToolbar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
        } else {
            jToolbar = jToolbar10;
        }
        jToolbar.setNavigationIcon(R$drawable.sports_badminton_arrow_back_black);
    }

    private final void ta(Intent intent) {
    }

    public static final void va(SportRecordListActivity sportRecordListActivity, View view) throws Resources.NotFoundException {
        sportRecordListActivity.Aa();
    }

    public static final void wa(SportRecordListActivity sportRecordListActivity, View view) throws Resources.NotFoundException {
        sportRecordListActivity.Aa();
    }

    public static final void xa(SportRecordListActivity sportRecordListActivity, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sportRecordListActivity.lastClickTime > 1000) {
            sportRecordListActivity.lastClickTime = jCurrentTimeMillis;
            return;
        }
        Fragment fragment = sportRecordListActivity.mCurrentFragment;
        SportRecordListFragment sportRecordListFragment = fragment instanceof SportRecordListFragment ? (SportRecordListFragment) fragment : null;
        if (sportRecordListFragment != null) {
            sportRecordListFragment.b3();
        }
    }

    private final void ya() {
        sa().o().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ulk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordListActivity.za(this.i, (Integer) obj);
            }
        }));
    }

    public static final Unit za(SportRecordListActivity sportRecordListActivity, Integer num) {
        SportModeSelectNode sportModeSelectNodeFindNode;
        String name;
        SportModeSelectNode sportModeSelectNode = sportRecordListActivity.allSportNode;
        TextView textView = null;
        if (sportModeSelectNode != null) {
            Intrinsics.checkNotNull(num);
            sportModeSelectNodeFindNode = sportModeSelectNode.findNode(num.intValue());
        } else {
            sportModeSelectNodeFindNode = null;
        }
        if (sportModeSelectNodeFindNode == null || (name = sportModeSelectNodeFindNode.getName()) == null) {
            name = "";
        }
        String str = name;
        TextView textView2 = sportRecordListActivity.fitHisTitleSpinner;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitHisTitleSpinner");
        } else {
            textView = textView2;
        }
        textView.setText(str);
        Intrinsics.checkNotNull(num);
        Da(sportRecordListActivity, num.intValue(), str, null, 4, null);
        f2b.c("SportRecordListActivity", "report sport mode type:" + num + "; name:" + str);
        pqc.a().a("moduleid", 1).a("element", str).b();
        return Unit.INSTANCE;
    }

    public final void Aa() throws Resources.NotFoundException {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        DataHelper dataHelper = DataHelper.a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new SportModeSelectPanelFrag(this.mRecordType, dataHelper.c(resources, DataHelper.SportNameType.SimpleName)));
        cOUIBottomSheetDialogFragment.show(getSupportFragmentManager(), "");
    }

    public final void Ba(Bundle savedInstanceState) throws NumberFormatException {
        int i;
        if (savedInstanceState != null) {
            this.mRecordType = savedInstanceState.getInt(Consistents.BUND_TAG, this.mRecordType);
            this.mDefaultJumpDateTime = Long.valueOf(savedInstanceState.getLong("KEY_JUMP_DATE_TIME"));
        }
        if (this.mRecordType == 0 && getIntent() != null) {
            int intExtra = getIntent().getIntExtra(Consistents.BUND_TAG, 0);
            this.mRecordType = intExtra;
            if (intExtra == 0) {
                try {
                    String stringExtra = getIntent().getStringExtra(Consistents.BUND_TAG);
                    Intrinsics.checkNotNull(stringExtra);
                    i = Integer.parseInt(stringExtra);
                } catch (Exception e) {
                    f2b.c("SportRecordListActivity", e.getMessage());
                    i = -2;
                }
                this.mRecordType = i;
            }
        }
        Long l = this.mDefaultJumpDateTime;
        if ((l == null || (l != null && l.longValue() == 0)) && getIntent() != null) {
            this.mDefaultJumpDateTime = Long.valueOf(getIntent().getLongExtra("KEY_JUMP_DATE_TIME", 0L));
        }
        Long l2 = this.mDefaultJumpDateTime;
        if (l2 != null && l2.longValue() == 0) {
            this.mDefaultJumpDateTime = null;
        }
    }

    public final void Ca(int recordType, String sportName, Long dateTime) {
        f2b.c("SportRecordListActivity", "switchPage() type=" + recordType + "; sportName=" + sportName);
        this.mRecordType = recordType;
        Fragment fragmentA = this.mCacheRecordPage.get(recordType);
        if (fragmentA == null) {
            fragmentA = SportRecordListFragment.INSTANCE.a(recordType, sportName, dateTime);
            this.mCacheRecordPage.put(recordType, fragmentA);
        }
        if (this.mAllRecordFragment == null && -2 == recordType) {
            this.mAllRecordFragment = fragmentA;
        }
        if (fragmentA.isVisible()) {
            return;
        }
        if (!fragmentA.isAdded()) {
            Fragment fragment = this.mCurrentFragment;
            if (fragment == null || Intrinsics.areEqual(fragment, fragmentA)) {
                getSupportFragmentManager().beginTransaction().replace(R$id.fit_record_list_content, fragmentA).commitAllowingStateLoss();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                Fragment fragment2 = this.mCurrentFragment;
                Intrinsics.checkNotNull(fragment2);
                fragmentTransactionBeginTransaction.hide(fragment2).add(R$id.fit_record_list_content, fragmentA).commitAllowingStateLoss();
            }
        } else if (this.mCurrentFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
            Fragment fragment3 = this.mCurrentFragment;
            Intrinsics.checkNotNull(fragment3);
            fragmentTransactionBeginTransaction2.hide(fragment3).show(fragmentA).commitAllowingStateLoss();
        }
        this.mCurrentFragment = fragmentA;
    }

    @Override // com.heytap.sports.record.list.SportRecordListFragment.b
    public void S7(boolean hasData) {
        JToolbar jToolbar = this.fitToolbar;
        if (jToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitToolbar");
            jToolbar = null;
        }
        f2b.c("SportRecordListActivity", "onStatDataChanged(" + hasData + ") mToolbar:" + jToolbar);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.v31
    public void fitStatusBar(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        fitStatusBar(baseActivity, true, isFullScreen());
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initView() {
        View viewFindViewById = findViewById(R$id.fit_his_title_spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.fitHisTitleSpinner = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.fit_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.fitToolbar = (JToolbar) viewFindViewById2;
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
        if (resultCode != 0) {
            Fragment fragment = this.mCacheRecordPage.get(resultCode);
            Fragment fragment2 = this.mCacheRecordPage.get(DataHelper.a.a(resultCode));
            if (fragment instanceof SportRecordListFragment) {
                ((SportRecordListFragment) fragment).a3();
            }
            if (!Intrinsics.areEqual(fragment2, fragment) && (fragment2 instanceof SportRecordListFragment)) {
                ((SportRecordListFragment) fragment2).a3();
            }
            Fragment fragment3 = this.mAllRecordFragment;
            if (fragment3 == fragment || !(fragment3 instanceof SportRecordListFragment)) {
                return;
            }
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type com.heytap.sports.record.list.SportRecordListFragment");
            ((SportRecordListFragment) fragment3).a3();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose"})
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException, NumberFormatException {
        View decorView;
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_activity_list);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(getResources().getDrawable(R$color.sports_records_page_bg));
        }
        Window window2 = getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        initView();
        Ba(savedInstanceState);
        initToolbar();
        ya();
        ua();
        ta(getIntent());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        ta(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(Consistents.BUND_TAG, this.mRecordType);
    }

    public final SportTypeSelectViewModel sa() {
        return (SportTypeSelectViewModel) this.mViewModel.getValue();
    }

    public final void ua() throws Resources.NotFoundException {
        String name;
        DataHelper dataHelper = DataHelper.a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        SportModeSelectNode sportModeSelectNodeC = dataHelper.c(resources, DataHelper.SportNameType.RecordName);
        this.allSportNode = sportModeSelectNodeC;
        TextView textView = null;
        SportModeSelectNode sportModeSelectNodeFindNode = sportModeSelectNodeC != null ? sportModeSelectNodeC.findNode(this.mRecordType) : null;
        if (sportModeSelectNodeFindNode == null) {
            sportModeSelectNodeFindNode = this.allSportNode;
        }
        if (sportModeSelectNodeFindNode == null || (name = sportModeSelectNodeFindNode.getName()) == null) {
            name = "";
        }
        TextView textView2 = this.fitHisTitleSpinner;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fitHisTitleSpinner");
        } else {
            textView = textView2;
        }
        textView.setText(name);
        Ca(sportModeSelectNodeFindNode != null ? sportModeSelectNodeFindNode.getType() : -2, name, this.mDefaultJumpDateTime);
    }
}
