package com.heytap.health.hrv.ui.detail;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.hrv.R$array;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.R$menu;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.ui.detail.StressDetailActivity;
import com.heytap.health.hrv.viewmodel.StressStatChartVM;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/hrv/StressDetailActivity")
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "va", "initView", "ua", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "enableCardTransition", "()Z", "allowViewSizeControl", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "j", "Ljava/util/List;", "fragmentList", "", "k", "I", "defaultPosition", "", "", "sa", "()[Ljava/lang/String;", "tabTitles", CmcdData.STREAM_TYPE_LIVE, "HrvDetailPagerAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StressDetailActivity extends BaseActivity {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Class<? extends Fragment>> fragmentList = CollectionsKt.listOf((Object[]) new Class[]{StressDetailDataFragment.class, StressStatBaseFragment.class, StressStatBaseFragment.class, StressStatBaseFragment.class});

    /* renamed from: k, reason: from kotlin metadata */
    public int defaultPosition;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDetailActivity$HrvDetailPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/heytap/health/hrv/ui/detail/StressDetailActivity;Landroidx/fragment/app/FragmentManager;)V", "getItem", "Landroidx/fragment/app/Fragment;", "position", "", "getCount", "getPageTitle", "", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HrvDetailPagerAdapter extends FragmentStatePagerAdapter {
        public final /* synthetic */ StressDetailActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HrvDetailPagerAdapter(@NotNull StressDetailActivity stressDetailActivity, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.a = stressDetailActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.a.sa().length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            Object obj;
            List list = this.a.fragmentList;
            if (position < 0 || position >= list.size()) {
                obj = StressDetailDataFragment.class;
                if (position != 0 && (position == 1 || position == 2 || position == 3)) {
                    obj = StressStatBaseFragment.class;
                }
            } else {
                obj = list.get(position);
            }
            Object objNewInstance = ((Class) obj).getDeclaredConstructor(null).newInstance(null);
            StressDetailActivity stressDetailActivity = this.a;
            Fragment fragment = (Fragment) objNewInstance;
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", stressDetailActivity.familyDetailConfig);
            bundle.putInt("FRAG_POSITION", position);
            fragment.setArguments(bundle);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "apply(...)");
            return fragment;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            return (CharSequence) ArraysKt.getOrNull(this.a.sa(), position);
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

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_hrv_title);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.hrv.R$id.tab_layout_hrv_detail);
        viewPagerTabLayout.setTabsText(sa());
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.xkl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressDetailActivity.ta(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        MultiTouchViewPage multiTouchViewPage = (MultiTouchViewPage) findViewById(com.heytap.health.hrv.R$id.viewpager_hrv_detail);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        multiTouchViewPage.setAdapter(new HrvDetailPagerAdapter(this, supportFragmentManager));
        multiTouchViewPage.setCurrentItem(this.defaultPosition, false);
        multiTouchViewPage.setOffscreenPageLimit(3);
        multiTouchViewPage.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.ui.detail.StressDetailActivity.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                List<Fragment> fragments = StressDetailActivity.this.getSupportFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                StressDetailActivity stressDetailActivity = StressDetailActivity.this;
                Iterator<T> it = fragments.iterator();
                while (it.hasNext()) {
                    Intrinsics.areEqual(((Fragment) it.next()).getClass(), CollectionsKt.getOrNull(stressDetailActivity.fragmentList, position));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String[] sa() throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(R$array.health_hrv_data_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ta(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final void ua() {
        ((StressStatChartVM) new ViewModelProvider(this).get(StressStatChartVM.class)).y();
    }

    private final void va() {
        try {
            String stringExtra = getIntent().getStringExtra("tab");
            f2b.c("StressDetailActivity", "parseIntent tab = " + stringExtra);
            if (stringExtra != null) {
                this.defaultPosition = Integer.parseInt(stringExtra);
            }
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = null;
            if (Build.VERSION.SDK_INT >= 33) {
                Intent intent = getIntent();
                if (intent != null) {
                    familyMoreDataDetailConfigBean = (FamilyMoreDataDetailConfigBean) intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL", FamilyMoreDataDetailConfigBean.class);
                }
            } else {
                Intent intent2 = getIntent();
                Serializable serializableExtra = intent2 != null ? intent2.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null;
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.heytap.health.health.family.FamilyMoreDataDetailConfigBean");
                familyMoreDataDetailConfigBean = (FamilyMoreDataDetailConfigBean) serializableExtra;
            }
            this.familyDetailConfig = familyMoreDataDetailConfigBean;
            f2b.c("StressDetailActivity", "parseIntent familyDetailConfig = " + familyMoreDataDetailConfigBean);
        } catch (Exception e) {
            f2b.g("StressDetailActivity", "parseIntent exception: " + e);
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_hrv_detail_activity);
        changeStatusBarStyle(this, ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        va();
        initView();
        ua();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_hrv_menu_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.hrv.R$id.description) {
            startActivity(new Intent(this, (Class<?>) StressDetailDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}
