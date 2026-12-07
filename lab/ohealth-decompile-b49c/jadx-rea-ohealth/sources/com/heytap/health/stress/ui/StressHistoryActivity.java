package com.heytap.health.stress.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.GradientProgressBar;
import com.heytap.health.base.view.ViewPagerTabLayout;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.hrv.HrvService;
import com.heytap.health.health_base.R$array;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.R$menu;
import com.heytap.health.stress.R$string;
import com.heytap.health.stress.ui.StressHistoryActivity;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.ex9;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pll;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.u1;
import com.support.panel.R$style;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/stress/StressHistoryActivity")
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002^_B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J-\u0010\u001d\u001a\u00020\u000b2\b\b\u0001\u0010\u001b\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020'2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020'2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020'2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0011J\u0019\u00108\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b8\u0010\u0019J\u0019\u00109\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b9\u0010\u0019J!\u0010:\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b:\u0010\u0017J\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\u0005R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0014\u0010\\\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010)¨\u0006`"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "Lcom/oplus/aiunit/vision/ex9;", "<init>", "()V", "", "position", "Landroidx/fragment/app/Fragment;", "xa", "(I)Landroidx/fragment/app/Fragment;", "", "Ba", "initView", "Ca", "recentStress", "Ga", "(I)V", "", "showText", "", "balance", "Ha", "(Ljava/lang/String;F)V", "Ia", "(Ljava/lang/String;)V", "Fa", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, "Ja", "(IILjava/lang/String;)V", "Lkotlin/Function0;", "block", "ua", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "enableCardTransition", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "j4", "a5", "H5", "t1", "finish", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "pageIndex", "", "j", "[Ljava/lang/String;", "mTabTitle", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "k", "Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "wa", "()Lcom/heytap/health/healthbase/view/MultiTouchViewPage;", "Ea", "(Lcom/heytap/health/healthbase/view/MultiTouchViewPage;)V", "mViewPager", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/Map;", "mFragmentMap", "Lcom/heytap/health/base/view/dialog/BaseNearBottomSheetDialog;", "n", "Lcom/heytap/health/base/view/dialog/BaseNearBottomSheetDialog;", "recentStressDialog", "o", "stressAssessmentDialog", TtmlNode.TAG_P, "stressValueDialog", "za", "isFromFamily", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressHistoryActivity.kt\ncom/heytap/health/stress/ui/StressHistoryActivity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,369:1\n382#2,3:370\n385#2,4:374\n1#3:373\n1869#4,2:378\n*S KotlinDebug\n*F\n+ 1 StressHistoryActivity.kt\ncom/heytap/health/stress/ui/StressHistoryActivity\n*L\n104#1:370,3\n104#1:374,4\n212#1:378,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StressHistoryActivity extends BaseActivity implements ex9 {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final List<Class<? extends Fragment>> r = CollectionsKt.listOf((Object[]) new Class[]{StressHistoryDayFragment.class, StressHistoryWeekFragment.class, StressHistoryMonthFragment.class, StressHistoryYearFragment.class});

    /* renamed from: i, reason: from kotlin metadata */
    public int pageIndex;

    /* renamed from: j, reason: from kotlin metadata */
    public String[] mTabTitle;

    /* renamed from: k, reason: from kotlin metadata */
    public MultiTouchViewPage mViewPager;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Fragment> mFragmentMap = new LinkedHashMap();

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public BaseNearBottomSheetDialog recentStressDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public BaseNearBottomSheetDialog stressAssessmentDialog;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public BaseNearBottomSheetDialog stressValueDialog;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isBind", "", "lastDataTime", "pageIndex", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;IJI)Landroid/content/Intent;", "", "TAG", "Ljava/lang/String;", "IS_BIND", "PAGE_INDEX", "LAST_DATA_TIME", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "fragmentClassList", "Ljava/util/List;", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.stress.ui.StressHistoryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, int isBind, long lastDataTime, int pageIndex) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) StressHistoryActivity.class);
            intent.putExtra("isBind", isBind);
            intent.putExtra("last_data_time", lastDataTime);
            intent.putExtra("page_index", pageIndex);
            return intent;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryActivity$b;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Lcom/heytap/health/stress/ui/StressHistoryActivity;Landroidx/fragment/app/FragmentManager;)V", "", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends FragmentStatePagerAdapter {
        public final /* synthetic */ StressHistoryActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull StressHistoryActivity stressHistoryActivity, FragmentManager fragmentManager) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.a = stressHistoryActivity;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            String[] strArr = this.a.mTabTitle;
            if (strArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabTitle");
                strArr = null;
            }
            return strArr.length;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            return this.a.xa(position);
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

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000bR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"com/heytap/health/stress/ui/StressHistoryActivity$initView$2", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "(IFI)V", "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", "Landroidx/fragment/app/Fragment;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/Fragment;", "getLastFragment", "()Landroidx/fragment/app/Fragment;", "setLastFragment", "(Landroidx/fragment/app/Fragment;)V", "lastFragment", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.stress.ui.StressHistoryActivity$initView$2, reason: invalid class name */
    public static final class AnonymousClass2 implements ViewPager.OnPageChangeListener {

        /* renamed from: i, reason: from kotlin metadata */
        public Fragment lastFragment;

        public AnonymousClass2() {
        }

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
            Fragment fragment = StressHistoryActivity.this.getSupportFragmentManager().getFragments().get(position);
            if (this.lastFragment == null) {
                this.lastFragment = StressHistoryActivity.this.getSupportFragmentManager().getFragments().get(0);
            }
            Fragment fragment2 = this.lastFragment;
            if (fragment2 != null) {
                if (fragment2 instanceof StressHistoryBaseFragment) {
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressHistoryBaseFragment");
                    ((StressHistoryBaseFragment) fragment2).J2();
                } else if (fragment2 instanceof StressHistoryDayFragment) {
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressHistoryDayFragment");
                    ((StressHistoryDayFragment) fragment2).N1();
                }
            }
            this.lastFragment = fragment;
            if (fragment instanceof StressHistoryBaseFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressHistoryBaseFragment");
                ((StressHistoryBaseFragment) fragment).A0();
            } else if (fragment instanceof StressHistoryDayFragment) {
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressHistoryDayFragment");
                ((StressHistoryDayFragment) fragment).T0();
            }
            StressHistoryActivity.this.ua(new Function0() { // from class: com.oplus.aiunit.vision.ull
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StressHistoryActivity.AnonymousClass2.b(position);
                }
            });
        }
    }

    public static final Unit Aa() {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
        return Unit.INSTANCE;
    }

    private final void Ba() {
        this.pageIndex = getIntent().getIntExtra("page_index", 0);
        Intent intent = getIntent();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
    }

    public static final Unit Da(StressHistoryActivity stressHistoryActivity, AlertDialog alertDialog, boolean z) {
        if (z) {
            u1.c().a("/hrv/StressDetailActivity").navigation(stressHistoryActivity);
            stressHistoryActivity.finish();
        }
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    private final void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_stress);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        String[] stringArray = getResources().getStringArray(R$array.health_base_tab_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        this.mTabTitle = stringArray;
        final ViewPagerTabLayout viewPagerTabLayout = (ViewPagerTabLayout) findViewById(com.heytap.health.stress.R$id.tab_health_stress_history);
        String[] strArr = this.mTabTitle;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabTitle");
            strArr = null;
        }
        viewPagerTabLayout.setTabsText(strArr);
        a.m(viewPagerTabLayout.getContext()).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.rll
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressHistoryActivity.ya(viewPagerTabLayout, (NearUIConfig.Status) obj);
            }
        }));
        rlo.d(this, viewPagerTabLayout);
        View viewFindViewById = findViewById(com.heytap.health.stress.R$id.vp_health_stress_history);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Ea((MultiTouchViewPage) viewFindViewById);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        b bVar = new b(this, supportFragmentManager);
        wa().setOffscreenPageLimit(3);
        wa().setAdapter(bVar);
        wa().setCurrentItem(this.pageIndex, false);
        wa().addOnPageChangeListener(new AnonymousClass2());
        Ca();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ua(Function0<Unit> block) {
        if (za()) {
            return;
        }
        block.invoke();
    }

    @JvmStatic
    @NotNull
    public static final Intent va(@NotNull Context context, int i, long j, int i2) {
        return INSTANCE.a(context, i, j, i2);
    }

    public static final Unit ya(ViewPagerTabLayout viewPagerTabLayout, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        viewPagerTabLayout.setSliderWidth(oth.a(viewPagerTabLayout.getContext(), status == NearUIConfig.Status.FOLD ? 76.0f : 112.0f));
        return Unit.INSTANCE;
    }

    private final boolean za() {
        return this.familyDetailConfig != null;
    }

    public final void Ca() {
        boolean z = false;
        if (hnh.m("health_common_sp_name").h("health_pop_stress_physical_mental", false)) {
            return;
        }
        Iterator<T> it = lo4.managerApi.getBoundDeviceInfos().iterator();
        while (it.hasNext()) {
            if (pll.a(((UserDeviceInfo) it.next()).getModel()).x0() && lo4.managerApi.m().c()) {
                z = true;
            }
        }
        rnl.c("StressHistoryActivity", "supportPhysicalMental: " + z);
        if (z) {
            final AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.setView(((HrvService) u1.c().g(HrvService.class)).h0(this, new Function1() { // from class: com.oplus.aiunit.vision.tll
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StressHistoryActivity.Da(this.i, alertDialogCreate, ((Boolean) obj).booleanValue());
                }
            }));
            alertDialogCreate.show();
        }
    }

    public final void Ea(@NotNull MultiTouchViewPage multiTouchViewPage) {
        Intrinsics.checkNotNullParameter(multiTouchViewPage, "<set-?>");
        this.mViewPager = multiTouchViewPage;
    }

    public final void Fa(String showText) {
        Ja(R$string.health_stress_average, R$string.health_stress_average_desc, showText);
    }

    public final void Ga(int recentStress) {
        if (this.recentStressDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.recentStressDialog = baseNearBottomSheetDialog;
            Intrinsics.checkNotNull(baseNearBottomSheetDialog);
            baseNearBottomSheetDialog.setContentView(R$layout.health_stress_recent_dialog);
        }
        BaseNearBottomSheetDialog baseNearBottomSheetDialog2 = this.recentStressDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog2);
        View contentView = baseNearBottomSheetDialog2.getContentView();
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_title)).setText(R$string.health_stress_recent);
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_value)).setText(recentStress <= 0 ? "- -" : String.valueOf(recentStress));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog3 = this.recentStressDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog3);
        baseNearBottomSheetDialog3.show();
    }

    @Override // com.oplus.aiunit.vision.ex9
    public void H5(@Nullable String showText) {
        Ia(showText);
    }

    public final void Ha(String showText, float balance) {
        if (this.stressAssessmentDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.stressAssessmentDialog = baseNearBottomSheetDialog;
            Intrinsics.checkNotNull(baseNearBottomSheetDialog);
            baseNearBottomSheetDialog.setContentView(R$layout.health_stress_assessment_dialog);
        }
        BaseNearBottomSheetDialog baseNearBottomSheetDialog2 = this.stressAssessmentDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog2);
        View contentView = baseNearBottomSheetDialog2.getContentView();
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_title)).setText(R$string.health_stress_assess);
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_value)).setText(showText);
        View viewFindViewById = contentView.findViewById(com.heytap.health.stress.R$id.stress_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GradientProgressBar gradientProgressBar = (GradientProgressBar) viewFindViewById;
        gradientProgressBar.setRadius(oth.a(this, 4.0f));
        gradientProgressBar.setCurrentProgress((int) bpl.b(balance));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog3 = this.stressAssessmentDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog3);
        baseNearBottomSheetDialog3.show();
    }

    public final void Ia(String showText) {
        Ja(R$string.health_stress_max, R$string.health_stress_max_desc, showText);
    }

    public final void Ja(@StringRes int title, @StringRes int desc, String showText) {
        if (this.stressValueDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.stressValueDialog = baseNearBottomSheetDialog;
            Intrinsics.checkNotNull(baseNearBottomSheetDialog);
            baseNearBottomSheetDialog.setContentView(R$layout.health_stress_average_dialog);
        }
        BaseNearBottomSheetDialog baseNearBottomSheetDialog2 = this.stressValueDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog2);
        View contentView = baseNearBottomSheetDialog2.getContentView();
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_title)).setText(title);
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_value)).setText(showText);
        ((TextView) contentView.findViewById(com.heytap.health.stress.R$id.stress_desc)).setText(desc);
        BaseNearBottomSheetDialog baseNearBottomSheetDialog3 = this.stressValueDialog;
        Intrinsics.checkNotNull(baseNearBottomSheetDialog3);
        baseNearBottomSheetDialog3.show();
    }

    @Override // com.oplus.aiunit.vision.ex9
    public void a5(@Nullable String showText) {
        Fa(showText);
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
            rnl.b("StressHistoryActivity", "dispatchTouchEvent:" + e);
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

    @Override // com.oplus.aiunit.vision.ex9
    public void j4(int recentStress) {
        Ga(recentStress);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.lib_base_card_white_bg));
        setContentView(R$layout.health_stress_activity_history);
        Ba();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_stress_menu_icon_history, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.stress.R$id.stress_desc) {
            ua(new Function0() { // from class: com.oplus.aiunit.vision.sll
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StressHistoryActivity.Aa();
                }
            });
            startActivity(new Intent(this, (Class<?>) StressDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.oplus.aiunit.vision.ex9
    public void t1(@Nullable String showText, float balance) {
        Ha(showText, balance);
    }

    @NotNull
    public final MultiTouchViewPage wa() {
        MultiTouchViewPage multiTouchViewPage = this.mViewPager;
        if (multiTouchViewPage != null) {
            return multiTouchViewPage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        return null;
    }

    public final Fragment xa(int position) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Map<Integer, Fragment> map = this.mFragmentMap;
        Integer numValueOf = Integer.valueOf(position);
        Fragment fragment = map.get(numValueOf);
        if (fragment == null) {
            List<Class<? extends Fragment>> list = r;
            Fragment fragmentNewInstance = ((position < 0 || position >= list.size()) ? StressHistoryDayFragment.class : list.get(position)).getDeclaredConstructor(null).newInstance(null);
            fragment = fragmentNewInstance;
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARGUMENT_MORE_DATA_DETAIL", this.familyDetailConfig);
            fragment.setArguments(bundle);
            Intrinsics.checkNotNullExpressionValue(fragmentNewInstance, "apply(...)");
            map.put(numValueOf, fragment);
        }
        return fragment;
    }
}
