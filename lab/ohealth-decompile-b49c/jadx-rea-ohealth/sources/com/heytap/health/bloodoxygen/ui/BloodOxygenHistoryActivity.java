package com.heytap.health.bloodoxygen.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.R$menu;
import com.heytap.health.bloodoxygen.R$string;
import com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenStoreViewModel;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$array;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.oy0;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.rlo;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/bloodoxygen/BloodOxygenHistoryActivity")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000223B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0013R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00066²\u0006\f\u00105\u001a\u0002048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "Ca", "initView", "xa", "Lkotlin/Function0;", "block", "ua", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "finish", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "defaultPosition", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "j", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "za", "isFromFamily", "", "", "va", "()[Ljava/lang/String;", "tabTitles", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "BloodOxygenPagerAdapter", "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenStoreViewModel;", "storeViewModel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenHistoryActivity.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,231:1\n70#2,11:232\n*S KotlinDebug\n*F\n+ 1 BloodOxygenHistoryActivity.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity\n*L\n166#1:232,11\n*E\n"})
/* loaded from: classes8.dex */
public final class BloodOxygenHistoryActivity extends BaseActivity {

    @NotNull
    public static final List<Class<? extends Fragment>> l = CollectionsKt.listOf((Object[]) new Class[]{BloodOxygenDayFragment.class, BloodOxygenWeekFragment.class, BloodOxygenMonthFragment.class, BloodOxygenYearFragment.class});

    /* renamed from: i, reason: from kotlin metadata */
    public int defaultPosition;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity$BloodOxygenPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity;Landroidx/fragment/app/FragmentManager;)V", "getItem", "Landroidx/fragment/app/Fragment;", "position", "", "getCount", "getPageTitle", "", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class BloodOxygenPagerAdapter extends FragmentStatePagerAdapter {
        public final /* synthetic */ BloodOxygenHistoryActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BloodOxygenPagerAdapter(@NotNull BloodOxygenHistoryActivity bloodOxygenHistoryActivity, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.a = bloodOxygenHistoryActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.va().length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            List list = BloodOxygenHistoryActivity.l;
            Object objNewInstance = ((Class) ((position < 0 || position >= list.size()) ? BloodOxygenDayFragment.class : list.get(position))).getDeclaredConstructor(null).newInstance(null);
            BloodOxygenHistoryActivity bloodOxygenHistoryActivity = this.a;
            Fragment fragment = (Fragment) objNewInstance;
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", bloodOxygenHistoryActivity.familyDetailConfig);
            fragment.setArguments(bundle);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "apply(...)");
            return fragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return (CharSequence) ArraysKt.getOrNull(this.a.va(), position);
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

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity$initView$2", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrolled", "", "position", "", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onPageScrollStateChanged", "state", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBloodOxygenHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenHistoryActivity.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity$initView$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1869#2,2:232\n*S KotlinDebug\n*F\n+ 1 BloodOxygenHistoryActivity.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenHistoryActivity$initView$2\n*L\n144#1:232,2\n*E\n"})
    /* renamed from: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity$initView$2, reason: invalid class name */
    public static final class AnonymousClass2 implements ViewPager.OnPageChangeListener {
        public AnonymousClass2() {
        }

        public static final Unit b(int i) {
            qy0.INSTANCE.a().f(i + 1);
            return Unit.INSTANCE;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(final int position) {
            oy0.a("BloodOxygenHistoryActivity", "onPageSelected() position=" + position);
            List<Fragment> fragments = BloodOxygenHistoryActivity.this.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                boolean zAreEqual = Intrinsics.areEqual(fragment.getClass(), CollectionsKt.getOrNull(BloodOxygenHistoryActivity.l, position));
                if (fragment instanceof BloodOxygenDayFragment) {
                    ((BloodOxygenDayFragment) fragment).t2(zAreEqual);
                } else if (fragment instanceof BloodOxygenHistoryBaseFragment) {
                    ((BloodOxygenHistoryBaseFragment) fragment).m2(zAreEqual);
                }
            }
            BloodOxygenHistoryActivity.this.ua(new Function0() { // from class: com.oplus.aiunit.vision.rq1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BloodOxygenHistoryActivity.AnonymousClass2.b(position);
                }
            });
        }
    }

    public static final Unit Aa(BloodOxygenHistoryActivity bloodOxygenHistoryActivity) {
        bloodOxygenHistoryActivity.xa();
        qy0.INSTANCE.a().n();
        return Unit.INSTANCE;
    }

    public static final Unit Ba() {
        qy0.INSTANCE.a().j();
        return Unit.INSTANCE;
    }

    private final void Ca() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            oy0.a("BloodOxygenHistoryActivity", "parseIntent tab = " + stringExtra);
            if (stringExtra != null) {
                this.defaultPosition = Integer.parseInt(stringExtra);
            }
            Intent intent = getIntent();
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
            this.familyDetailConfig = familyMoreDataDetailConfigBean;
            oy0.a("BloodOxygenHistoryActivity", "parseIntent familyDetailConfig = " + familyMoreDataDetailConfigBean);
        } catch (Exception e) {
            oy0.b("BloodOxygenHistoryActivity", "parseIntent exception: " + e);
        }
    }

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_blood_oxygen);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.bloodoxygen.R$id.tab_layout_blood_oxygen_history);
        viewPagerTabLayout.setTabsText(va());
        com.heytap.health.base.resposiveui.config.a.m(viewPagerTabLayout.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.qq1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BloodOxygenHistoryActivity.wa(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        MultiTouchViewPage multiTouchViewPage = (MultiTouchViewPage) findViewById(com.heytap.health.bloodoxygen.R$id.viewpager_blood_oxygen_history);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        multiTouchViewPage.setAdapter(new BloodOxygenPagerAdapter(this, supportFragmentManager));
        multiTouchViewPage.setCurrentItem(this.defaultPosition, false);
        multiTouchViewPage.setOffscreenPageLimit(3);
        multiTouchViewPage.addOnPageChangeListener(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ua(Function0<Unit> block) {
        if (za()) {
            return;
        }
        block.invoke();
    }

    public static final Unit wa(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final void xa() {
        final Function0 function0 = null;
        ya(new ViewModelLazy(Reflection.getOrCreateKotlinClass(BloodOxygenStoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity$initViewModel$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity$initViewModel$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryActivity$initViewModel$$inlined$viewModels$default$3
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
        })).o();
    }

    public static final BloodOxygenStoreViewModel ya(Lazy<BloodOxygenStoreViewModel> lazy) {
        return lazy.getValue();
    }

    private final boolean za() {
        return this.familyDetailConfig != null;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            oy0.b("BloodOxygenHistoryActivity", "dispatchTouchEvent:" + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_blood_oxygen_activity_history);
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        Ca();
        initView();
        ua(new Function0() { // from class: com.oplus.aiunit.vision.pq1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenHistoryActivity.Aa(this.i);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_blood_oxygen_menu_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.health_base.R$id.description) {
            ua(new Function0() { // from class: com.oplus.aiunit.vision.oq1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BloodOxygenHistoryActivity.Ba();
                }
            });
            startActivity(new Intent(this, (Class<?>) BloodOxygenDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    @NotNull
    public final String[] va() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(R$array.health_base_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }
}
