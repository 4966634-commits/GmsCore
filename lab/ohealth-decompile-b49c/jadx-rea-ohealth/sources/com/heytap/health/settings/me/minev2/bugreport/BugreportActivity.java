package com.heytap.health.settings.me.minev2.bugreport;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$menu;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.minev2.bugreport.BugreportActivity;
import com.heytap.sporthealth.blib.basic.ui.BasicRecvActivity;
import com.oplus.aiunit.vision.l32;
import com.oplus.aiunit.vision.xt7;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/settings/me/minev2/bugreport/BugreportActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicRecvActivity;", "Lcom/heytap/health/settings/me/minev2/bugreport/BugReportViewModel;", "Lcom/oplus/aiunit/vision/l32;", "<init>", "()V", "Ljava/lang/Class;", "Oa", "()Ljava/lang/Class;", "", "initView", "", "Xa", "()Ljava/lang/CharSequence;", "", "result", "Ab", "(Ljava/util/List;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "T6", "onBackPressed", "ab", "()Z", "", "Qa", "()I", "Landroid/view/View;", "view", "xb", "(Landroid/view/View;Lcom/oplus/aiunit/vision/l32;)V", "requestReport", "(Landroid/view/View;)V", "Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", "r", "Lkotlin/Lazy;", "rb", "()Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", "navigationToolGoalDel", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.STREAMING_FORMAT_SS, "qb", "()Lcom/coui/appcompat/button/COUIButton;", "bgrRequest", "Landroidx/activity/result/ActivityResultLauncher;", "", "t", "Landroidx/activity/result/ActivityResultLauncher;", "requestPermission", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBugreportActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BugreportActivity.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugreportActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,242:1\n1869#2,2:243\n1869#2,2:245\n1869#2,2:247\n200#3:249\n200#3:250\n*S KotlinDebug\n*F\n+ 1 BugreportActivity.kt\ncom/heytap/health/settings/me/minev2/bugreport/BugreportActivity\n*L\n139#1:243,2\n148#1:245,2\n94#1:247,2\n100#1:249\n108#1:250\n*E\n"})
/* loaded from: classes11.dex */
public final class BugreportActivity extends BasicRecvActivity<BugReportViewModel, l32> {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigationToolGoalDel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n32
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BugreportActivity.wb(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy bgrRequest = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o32
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BugreportActivity.pb(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<String> requestPermission = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.p32
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            BugreportActivity.yb(this.a, ((Boolean) obj).booleanValue());
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public static final COUIButton pb(BugreportActivity bugreportActivity) {
        return (COUIButton) bugreportActivity.findViewById(R$id.bgr_request);
    }

    public static final Unit sb(BugreportActivity bugreportActivity, BugReport bugReport) {
        if (bugReport.getName().length() > 0) {
            xt7.l(R$string.settings_bgr_get_report_succeed);
        } else {
            xt7.l(R$string.settings_bgr_notify_request_error);
        }
        bugreportActivity.o2(0);
        return Unit.INSTANCE;
    }

    public static final boolean tb(BugreportActivity bugreportActivity, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BugReportViewModel) bugreportActivity.i).R();
        Iterator it2 = bugreportActivity.o.iterator();
        while (it2.hasNext()) {
            l32 l32Var = (l32) it2.next();
            if (l32Var.getIsSelected()) {
                bugreportActivity.p.notifyItemRemoved(bugreportActivity.o.indexOf(l32Var));
                it2.remove();
            }
        }
        ((BugReportViewModel) bugreportActivity.i).K();
        if (!bugreportActivity.o.isEmpty()) {
            return true;
        }
        bugreportActivity.T6();
        return true;
    }

    public static final Unit ub(BugreportActivity bugreportActivity, Boolean bool) {
        if (bool.booleanValue()) {
            bugreportActivity.qb().setText(R$string.settings_bgr_requesting);
        } else {
            bugreportActivity.qb().setText(R$string.settings_bgr_request_do);
        }
        return Unit.INSTANCE;
    }

    public static final Unit vb(BugreportActivity bugreportActivity, Boolean bool) {
        Boolean value = ((BugReportViewModel) bugreportActivity.i).O().getValue();
        Intrinsics.checkNotNull(value);
        Boolean bool2 = value;
        boolean zBooleanValue = bool2.booleanValue();
        Iterable mDataList = bugreportActivity.o;
        Intrinsics.checkNotNullExpressionValue(mDataList, "mDataList");
        Iterator it = mDataList.iterator();
        while (it.hasNext()) {
            ((l32) it.next()).e(zBooleanValue);
        }
        bugreportActivity.p.notifyItemRangeChanged(0, bugreportActivity.o.size(), bool2);
        if (zBooleanValue) {
            ActionBar supportActionBar = bugreportActivity.getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar);
            supportActionBar.setDisplayHomeAsUpEnabled(false);
            Toolbar toolbar = bugreportActivity.k;
            COUIToolbar cOUIToolbar = (COUIToolbar) (toolbar instanceof COUIToolbar ? toolbar : null);
            if (cOUIToolbar != null) {
                cOUIToolbar.setIsTitleCenterStyle(true);
            }
            bugreportActivity.k.setTitle("");
            bugreportActivity.k.getMenu().clear();
            bugreportActivity.k.inflateMenu(R$menu.settings_wearos_bugreport_del_opeion);
            bugreportActivity.qb().setVisibility(8);
            bugreportActivity.rb().setVisibility(0);
        } else {
            ActionBar supportActionBar2 = bugreportActivity.getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar2);
            supportActionBar2.setDisplayHomeAsUpEnabled(true);
            Toolbar toolbar2 = bugreportActivity.k;
            COUIToolbar cOUIToolbar2 = (COUIToolbar) (toolbar2 instanceof COUIToolbar ? toolbar2 : null);
            if (cOUIToolbar2 != null) {
                cOUIToolbar2.setIsTitleCenterStyle(false);
            }
            bugreportActivity.k.setTitle(bugreportActivity.Xa());
            bugreportActivity.k.getMenu().clear();
            bugreportActivity.k.inflateMenu(R$menu.settings_wearos_bugreport_del);
            bugreportActivity.qb().setVisibility(0);
            bugreportActivity.rb().setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static final COUINavigationView wb(BugreportActivity bugreportActivity) {
        return (COUINavigationView) bugreportActivity.findViewById(R$id.navigation_tool_goal_del);
    }

    public static final void yb(BugreportActivity bugreportActivity, boolean z) {
        if (z) {
            ((BugReportViewModel) bugreportActivity.i).Q();
        }
    }

    public static final void zb(BugreportActivity bugreportActivity) {
        MenuItem menuItemFindItem = bugreportActivity.k.getMenu().findItem(R$id.settings_navigation_delete);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    /* renamed from: Ab, reason: merged with bridge method [inline-methods] */
    public void Wa(@Nullable List<l32> result) {
        super.Wa(result);
        this.k.getMenu().clear();
        this.k.inflateMenu(R$menu.settings_wearos_bugreport_del);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    @NotNull
    public Class<BugReportViewModel> Oa() {
        return BugReportViewModel.class;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicRecvActivity, com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return R$layout.settings_wearos_delable_bugreport;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void T6() {
        super.T6();
        View emptyLayout = this.j.getEmptyLayout();
        if (emptyLayout != null) {
            emptyLayout.setClickable(false);
        }
        this.k.post(new Runnable() { // from class: com.oplus.aiunit.vision.u32
            @Override // java.lang.Runnable
            public final void run() {
                BugreportActivity.zb(this.i);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    @NotNull
    public CharSequence Xa() {
        String string = getString(R$string.settings_bgr_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public boolean ab() {
        return true;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicRecvActivity, com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicRecvActivity, com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
        super.initView();
        this.j.k(R$layout.settings_wearos_delable_bugreport_empty, 2);
        ((BugReportViewModel) this.i).M().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.q32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BugreportActivity.sb(this.i, (BugReport) obj);
            }
        }));
        rb().setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.r32
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return BugreportActivity.tb(this.i, menuItem);
            }
        });
        ((BugReportViewModel) this.i).N().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.s32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BugreportActivity.ub(this.i, (Boolean) obj);
            }
        }));
        ((BugReportViewModel) this.i).O().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.t32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BugreportActivity.vb(this.i, (Boolean) obj);
            }
        }));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Boolean value = ((BugReportViewModel) this.i).O().getValue();
        Intrinsics.checkNotNull(value);
        if (value.booleanValue()) {
            ((BugReportViewModel) this.i).R();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, android.app.Activity
    @SuppressLint({"NotifyDataSetChanged"})
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R$id.settings_navigation_delete) {
            ((BugReportViewModel) this.i).R();
        } else if (itemId == R$id.cancel_select) {
            Iterable mDataList = this.o;
            Intrinsics.checkNotNullExpressionValue(mDataList, "mDataList");
            Iterator it = mDataList.iterator();
            while (it.hasNext()) {
                ((l32) it.next()).f(false);
            }
            this.p.notifyDataSetChanged();
            ((BugReportViewModel) this.i).R();
        } else if (itemId == R$id.select_all) {
            Iterable mDataList2 = this.o;
            Intrinsics.checkNotNullExpressionValue(mDataList2, "mDataList");
            Iterator it2 = mDataList2.iterator();
            while (it2.hasNext()) {
                ((l32) it2.next()).f(true);
            }
            this.p.notifyItemRangeChanged(0, this.o.size(), 0);
        }
        return super.onOptionsItemSelected(item);
    }

    public final COUIButton qb() {
        Object value = this.bgrRequest.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIButton) value;
    }

    public final COUINavigationView rb() {
        Object value = this.navigationToolGoalDel.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUINavigationView) value;
    }

    public final void requestReport(@NotNull View view) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag();
        if (tag == null) {
            tag = "0";
        }
        if (System.currentTimeMillis() - Long.parseLong(tag.toString()) < TimeUnit.SECONDS.toMillis(2L)) {
            xt7.l(R$string.settings_bgr_action_limit);
        } else {
            view.setTag(Long.valueOf(System.currentTimeMillis()));
            ((BugReportViewModel) this.i).Q();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicRecvActivity, com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: xb, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@Nullable View view, @NotNull l32 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getSelectMode()) {
            item.f(!item.getIsSelected());
            this.p.notifyItemChanged(this.o.indexOf(item), 0);
            return;
        }
        Uri uriForFile = FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".provider", item.getFile());
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.setType("image/*");
        startActivity(intent);
    }
}
