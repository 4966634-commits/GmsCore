package com.heytap.health.wrist_temperature.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.wrist_temperature.R$array;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$menu;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/wrist_temperature/WristTemperatureHistoryActivity")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0002CDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0012¨\u0006E"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "Ca", "initView", "Lkotlin/Function0;", "block", "va", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "j", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "mViewPager", "", "k", "J", "xa", "()J", "setJumpDate", "(J)V", "jumpDate", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "wa", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryWeekFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryWeekFragment;", "wristTemperatureHistoryWeekFragment", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryMonthFragment;", "n", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryMonthFragment;", "wristTemperatureHistoryMonthFragment", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryYearFragment;", "o", "Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryYearFragment;", "wristTemperatureHistoryYearFragment", "za", "isFromFamily", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureHistoryActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public MultiTouchViewPage mViewPager;

    /* renamed from: k, reason: from kotlin metadata */
    public long jumpDate;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public WristTemperatureHistoryWeekFragment wristTemperatureHistoryWeekFragment = new WristTemperatureHistoryWeekFragment();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public WristTemperatureHistoryMonthFragment wristTemperatureHistoryMonthFragment = new WristTemperatureHistoryMonthFragment();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public WristTemperatureHistoryYearFragment wristTemperatureHistoryYearFragment = new WristTemperatureHistoryYearFragment();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryActivity$b;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "", "tabList", "<init>", "(Lcom/heytap/health/wrist_temperature/ui/WristTemperatureHistoryActivity;Landroidx/fragment/app/FragmentManager;[Ljava/lang/String;)V", "", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", "Lcom/heytap/health/base/base/BaseFragment;", "frg", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/base/BaseFragment;)Lcom/heytap/health/base/base/BaseFragment;", "[Ljava/lang/String;", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends FragmentStatePagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String[] tabList;
        public final /* synthetic */ WristTemperatureHistoryActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull WristTemperatureHistoryActivity wristTemperatureHistoryActivity, @NotNull FragmentManager fragmentManager, String[] tabList) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            this.b = wristTemperatureHistoryActivity;
            this.tabList = tabList;
        }

        public final BaseFragment a(BaseFragment frg) {
            Bundle arguments = frg.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putSerializable("ARGUMENT_MORE_DATA_DETAIL", this.b.getFamilyDetailConfig());
            arguments.putLong("SLEEP_JUMP_DATE", this.b.getJumpDate());
            frg.setArguments(arguments);
            return frg;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.tabList.length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            return position != 0 ? position != 1 ? a(this.b.wristTemperatureHistoryYearFragment) : a(this.b.wristTemperatureHistoryMonthFragment) : a(this.b.wristTemperatureHistoryWeekFragment);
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

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000bR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristTemperatureHistoryActivity$initView$2", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "(IFI)V", "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/Fragment;", "getLastFragment", "()Landroidx/fragment/app/Fragment;", "setLastFragment", "(Landroidx/fragment/app/Fragment;)V", "lastFragment", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryActivity$initView$2, reason: invalid class name */
    public static final class AnonymousClass2 implements ViewPager.OnPageChangeListener {

        /* renamed from: i, reason: from kotlin metadata */
        public Fragment lastFragment;

        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(int i) {
            int i2 = i + 1;
            pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i2)).b();
            pqc.d().a("moduleid", 2).a("position1", Integer.valueOf(i2)).b();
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
            Fragment fragment = WristTemperatureHistoryActivity.this.getSupportFragmentManager().getFragments().get(position);
            if (this.lastFragment == null) {
                this.lastFragment = WristTemperatureHistoryActivity.this.getSupportFragmentManager().getFragments().get(0);
            }
            Fragment fragment2 = this.lastFragment;
            if (fragment2 != null) {
                if (fragment2 instanceof WristTemperatureHistoryBaseFragment) {
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment");
                    ((WristTemperatureHistoryBaseFragment) fragment2).x2();
                } else if (fragment2 instanceof WristTemperatureHistoryDayFragment) {
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryDayFragment");
                    ((WristTemperatureHistoryDayFragment) fragment2).i1();
                }
            }
            this.lastFragment = fragment;
            if (fragment instanceof WristTemperatureHistoryBaseFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryBaseFragment");
                ((WristTemperatureHistoryBaseFragment) fragment).u0();
            } else if (fragment instanceof WristTemperatureHistoryDayFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristTemperatureHistoryDayFragment");
                ((WristTemperatureHistoryDayFragment) fragment).H0();
            }
            WristTemperatureHistoryActivity.this.va(new Function0() { // from class: com.oplus.aiunit.vision.nxp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WristTemperatureHistoryActivity.AnonymousClass2.b(position);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Aa() {
        pqc.d().a("moduleid", -1).b();
        return Unit.INSTANCE;
    }

    public static final Unit Ba() {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
        return Unit.INSTANCE;
    }

    private final void Ca() {
        Intent intent = getIntent();
        if ((intent != null ? intent.getSerializableExtra("jump_date") : null) != null) {
            Intent intent2 = getIntent();
            Serializable serializableExtra = intent2 != null ? intent2.getSerializableExtra("jump_date") : null;
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.Long");
            this.jumpDate = ((Long) serializableExtra).longValue();
        }
        Intent intent3 = getIntent();
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = (FamilyMoreDataDetailConfigBean) (intent3 != null ? intent3.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
        this.familyDetailConfig = familyMoreDataDetailConfigBean;
        if (familyMoreDataDetailConfigBean != null) {
            f2b.o("WTActivity", "is folk ssoid is " + familyMoreDataDetailConfigBean.getSsoid());
        }
    }

    private final void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.mCOUIToolbar = cOUIToolbar;
        MultiTouchViewPage multiTouchViewPage = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(getString(R$string.health_wrist_temperature));
        COUIToolbar cOUIToolbar2 = this.mCOUIToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar2 = null;
        }
        cOUIToolbar2.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        COUIToolbar cOUIToolbar3 = this.mCOUIToolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar3 = null;
        }
        initToolbar(this, cOUIToolbar3, true);
        String[] stringArray = getResources().getStringArray(R$array.health_wrist_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.wrist_temperature.R$id.tab_health_wrist_temperature_history);
        viewPagerTabLayout.setTabsText(stringArray);
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.mxp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WristTemperatureHistoryActivity.ya(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        View viewFindViewById2 = findViewById(com.heytap.health.wrist_temperature.R$id.vp_health_wrist_temperature_history);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mViewPager = (MultiTouchViewPage) viewFindViewById2;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        b bVar = new b(this, supportFragmentManager, stringArray);
        MultiTouchViewPage multiTouchViewPage2 = this.mViewPager;
        if (multiTouchViewPage2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage2 = null;
        }
        multiTouchViewPage2.setOffscreenPageLimit(3);
        MultiTouchViewPage multiTouchViewPage3 = this.mViewPager;
        if (multiTouchViewPage3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            multiTouchViewPage3 = null;
        }
        multiTouchViewPage3.setAdapter(bVar);
        MultiTouchViewPage multiTouchViewPage4 = this.mViewPager;
        if (multiTouchViewPage4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            multiTouchViewPage = multiTouchViewPage4;
        }
        multiTouchViewPage.addOnPageChangeListener(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void va(Function0<Unit> block) {
        if (za()) {
            return;
        }
        block.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ya(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 100.0f : 149.0f));
        return Unit.INSTANCE;
    }

    private final boolean za() {
        return this.familyDetailConfig != null;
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
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        setContentView(R$layout.health_wrist_temperature_activity_history);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_common_background_color));
        Ca();
        initView();
        va(new Function0() { // from class: com.oplus.aiunit.vision.lxp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WristTemperatureHistoryActivity.Aa();
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_wrist_temperature_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.wrist_temperature.R$id.wrist_desc) {
            startActivity(new Intent(this, (Class<?>) WristTemperatureDescriptionActivity.class));
            va(new Function0() { // from class: com.oplus.aiunit.vision.kxp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WristTemperatureHistoryActivity.Ba();
                }
            });
        }
        return super.onOptionsItemSelected(item);
    }

    @Nullable
    /* renamed from: wa, reason: from getter */
    public final FamilyMoreDataDetailConfigBean getFamilyDetailConfig() {
        return this.familyDetailConfig;
    }

    /* renamed from: xa, reason: from getter */
    public final long getJumpDate() {
        return this.jumpDate;
    }
}
