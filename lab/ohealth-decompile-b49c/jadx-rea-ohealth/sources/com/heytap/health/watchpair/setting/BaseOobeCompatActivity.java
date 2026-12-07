package com.heytap.health.watchpair.setting;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.bandpair.setting.SetLocationPermissionActivity;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$menu;
import com.heytap.health.watchpair.R$raw;
import com.heytap.health.watchpair.R$style;
import com.heytap.health.watchpair.clause.ClauseActivity;
import com.heytap.health.watchpair.clause.ExperienceActivity;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.oversea.ui.SetSyncActivity;
import com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlGuideActivity;
import com.heytap.health.watchpair.parentalcontrol.SelectDeviceModelActivity;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.heytap.health.watchpair.setting.ui.OobePasswordActivity;
import com.heytap.health.watchpair.setting.ui.OobePermissionActivity;
import com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity;
import com.heytap.health.watchpair.setting.wearos.cdmpermission.WearosCDMPermissionActivity;
import com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectActivity;
import com.heytap.health.watchpair.setting.wearos.lock.WearosLockActivity;
import com.heytap.health.watchpair.setting.wearos.nfcguide.WearosNfcGuideActivity;
import com.heytap.health.watchpair.setting.wearos.notify.WearosNotifyActivity;
import com.heytap.health.watchpair.setting.wearos.notify.WearosOPlusNotifyActivity;
import com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionActivity;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncActivity;
import com.heytap.health.watchpair.setting.wearos.tos.WearosTOSActivity;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;
import com.oplus.aiunit.vision.blo;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.nsa;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH$¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010$\u001a\u00020#2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001aH$¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H&¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u000200¢\u0006\u0004\b4\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\"\u0010D\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R\"\u0010H\u001a\u0002058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bE\u00107\u001a\u0004\bF\u00109\"\u0004\bG\u0010;R\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010T\u001a\u00020I8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010M\"\u0004\bS\u0010OR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b^\u0010_R$\u0010f\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010_\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001e\u0010k\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030h0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\"\u0010s\u001a\u00020l8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010{\u001a\u00020t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006|"}, d2 = {"Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "Lcom/heytap/health/base/BaseOobeActivity;", "<init>", "()V", "", "Ja", "()Ljava/lang/Integer;", "", "Ia", "Ha", "nb", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "mb", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "lb", "Ua", "Ta", "ob", "Lcom/oplus/aiunit/vision/mb1;", "inflaterBean", "Ga", "(Lcom/oplus/aiunit/vision/mb1;)V", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "fragmentFactory", "", "tag", "Lcom/oplus/aiunit/vision/e68;", "Ya", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Lcom/oplus/aiunit/vision/e68;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Lcom/oplus/aiunit/vision/nsa;", "Qa", "()Lcom/oplus/aiunit/vision/nsa;", "Wa", "Xa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "layoutParams", "db", "(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;)V", "Pa", "Landroidx/constraintlayout/widget/Guideline;", "n", "Landroidx/constraintlayout/widget/Guideline;", "getTitleLine", "()Landroidx/constraintlayout/widget/Guideline;", "hb", "(Landroidx/constraintlayout/widget/Guideline;)V", "titleLine", "o", "getTitleTipLine", "ib", "titleTipLine", TtmlNode.TAG_P, "getCenterLine", "cb", "centerLine", "q", "getBtmLine", "bb", "btmLine", "Landroid/widget/TextView;", "r", "Landroid/widget/TextView;", "Na", "()Landroid/widget/TextView;", "jb", "(Landroid/widget/TextView;)V", "tvTitle", CmcdData.STREAMING_FORMAT_SS, "Oa", "kb", "tvTitleTip", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "t", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "Ka", "()Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "eb", "(Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;)V", "devicePageLayout", "Lcom/coui/appcompat/button/COUIButton;", "u", "Lcom/coui/appcompat/button/COUIButton;", "btn", "v", "getBtnTip", "()Lcom/coui/appcompat/button/COUIButton;", "setBtnTip", "(Lcom/coui/appcompat/button/COUIButton;)V", "btnTip", "", "Ljava/lang/Class;", "w", "Ljava/util/List;", "nodeListenerFilter", "Lcom/heytap/health/watchpair/view/OobeLayoutView;", "x", "Lcom/heytap/health/watchpair/view/OobeLayoutView;", "Ma", "()Lcom/heytap/health/watchpair/view/OobeLayoutView;", "gb", "(Lcom/heytap/health/watchpair/view/OobeLayoutView;)V", "oobeLayoutView", "Landroid/view/MenuItem;", "y", "Landroid/view/MenuItem;", "La", "()Landroid/view/MenuItem;", "fb", "(Landroid/view/MenuItem;)V", "menuSkip", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseOobeCompatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOobeCompatActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeCompatActivity\n+ 2 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n*L\n1#1,334:1\n47#2,2:335\n47#2,2:337\n*S KotlinDebug\n*F\n+ 1 BaseOobeCompatActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeCompatActivity\n*L\n218#1:335,2\n222#1:337,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseOobeCompatActivity extends BaseOobeActivity {

    /* renamed from: n, reason: from kotlin metadata */
    public Guideline titleLine;

    /* renamed from: o, reason: from kotlin metadata */
    public Guideline titleTipLine;

    /* renamed from: p, reason: from kotlin metadata */
    public Guideline centerLine;

    /* renamed from: q, reason: from kotlin metadata */
    public Guideline btmLine;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView tvTitle;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvTitleTip;

    /* renamed from: t, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: u, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public COUIButton btn;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public COUIButton btnTip;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<Class<?>> nodeListenerFilter;

    /* renamed from: x, reason: from kotlin metadata */
    public OobeLayoutView oobeLayoutView;

    /* renamed from: y, reason: from kotlin metadata */
    public MenuItem menuSkip;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 BaseOobeCompatActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeCompatActivity\n*L\n1#1,71:1\n218#2:72\n*E\n"})
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            BaseOobeCompatActivity.this.Wa();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 BaseOobeCompatActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeCompatActivity\n*L\n1#1,71:1\n222#2:72\n*E\n"})
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            BaseOobeCompatActivity.this.Xa();
        }
    }

    public BaseOobeCompatActivity() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DevicePairActivity.class);
        arrayList.add(ConnectErrorActivity.class);
        arrayList.add(WearosTOSActivity.class);
        this.nodeListenerFilter = arrayList;
    }

    public static final Unit Ra(BaseOobeCompatActivity baseOobeCompatActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeCompatActivity.Ma().setDefaultBottomLayoutParams(it);
        return Unit.INSTANCE;
    }

    public static final boolean Va(BaseOobeCompatActivity baseOobeCompatActivity, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeCompatActivity.Ua();
        return true;
    }

    public static final Unit Za(BaseOobeCompatActivity baseOobeCompatActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeCompatActivity.Ma().setPrefContentLayoutParams(it);
        return Unit.INSTANCE;
    }

    public final void Ga(@NotNull mb1 inflaterBean) {
        Intrinsics.checkNotNullParameter(inflaterBean, "inflaterBean");
        Ma().d(inflaterBean);
    }

    public final void Ha() {
        if (ob()) {
            Ga(Qa());
            COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_btm);
            this.btn = cOUIButton;
            if (cOUIButton != null) {
                blo.a(cOUIButton, new a());
            }
            COUIButton cOUIButton2 = (COUIButton) findViewById(R$id.btn_btmtip);
            this.btnTip = cOUIButton2;
            if (cOUIButton2 != null) {
                blo.a(cOUIButton2, new b());
                llo lloVarAb = ab();
                cOUIButton2.setVisibility(lloVarAb.getVisibility());
                cOUIButton2.setText(lloVarAb.getStrResid());
            }
            nb();
        }
    }

    public final void Ia() {
        Ga(Sa());
    }

    public final Integer Ja() {
        return this instanceof SelectDeviceModelActivity ? Integer.valueOf(R$raw.oobe_family_restore) : ((this instanceof ClauseActivity) || (this instanceof WearosTOSActivity) || (this instanceof ExperienceActivity) || (this instanceof ParentalControlGuideActivity) || (this instanceof OobeParentalControlActivity)) ? Integer.valueOf(R$raw.oobe_statement) : ((this instanceof SetNotificationPermissionActivity) || (this instanceof WearosNotifyActivity) || (this instanceof WearosOPlusNotifyActivity)) ? Integer.valueOf(R$raw.oobe_notification) : ((this instanceof OobePermissionActivity) || (this instanceof SetLocationPermissionActivity) || (this instanceof WearosSinglePermissionActivity) || (this instanceof WearosCDMPermissionActivity)) ? Integer.valueOf(R$raw.oobe_permission) : this instanceof HandSettingActivity ? Integer.valueOf(R$raw.oobe_wear) : ((this instanceof WearosSyncActivity) || (this instanceof SetSyncActivity)) ? Integer.valueOf(R$raw.oobe_done) : !(this instanceof WearosConnectActivity) ? ((this instanceof OobePasswordActivity) || (this instanceof WearosLockActivity)) ? Integer.valueOf(R$raw.oobe_lock) : this instanceof WearosNfcGuideActivity ? Integer.valueOf(R$raw.oobe_nfc) : Integer.valueOf(R$raw.oobe_bluetooth) : Integer.valueOf(R$raw.oobe_bluetooth);
    }

    @NotNull
    public final DevicePageLayout Ka() {
        DevicePageLayout devicePageLayout = this.devicePageLayout;
        if (devicePageLayout != null) {
            return devicePageLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        return null;
    }

    @NotNull
    public final MenuItem La() {
        MenuItem menuItem = this.menuSkip;
        if (menuItem != null) {
            return menuItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menuSkip");
        return null;
    }

    @NotNull
    public final OobeLayoutView Ma() {
        OobeLayoutView oobeLayoutView = this.oobeLayoutView;
        if (oobeLayoutView != null) {
            return oobeLayoutView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oobeLayoutView");
        return null;
    }

    @NotNull
    public final TextView Na() {
        TextView textView = this.tvTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        return null;
    }

    @NotNull
    public final TextView Oa() {
        TextView textView = this.tvTitleTip;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitleTip");
        return null;
    }

    public final void Pa(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Ma().f(layoutParams);
    }

    @NotNull
    public nsa Qa() {
        return new nsa(R$layout.layout_oobe_normal_btm, new Function1() { // from class: com.oplus.aiunit.vision.bc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseOobeCompatActivity.Ra(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @NotNull
    public abstract mb1 Sa();

    public abstract void Ta(@Nullable Bundle savedInstanceState);

    @CallSuper
    public void Ua() {
    }

    public abstract void Wa();

    public void Xa() {
    }

    @NotNull
    public final e68 Ya(@NotNull Function0<? extends Fragment> fragmentFactory, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(fragmentFactory, "fragmentFactory");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new e68(fragmentFactory, tag, new Function1() { // from class: com.oplus.aiunit.vision.dc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseOobeCompatActivity.Za(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @NotNull
    public llo ab() {
        return new llo();
    }

    public final void bb(@NotNull Guideline guideline) {
        Intrinsics.checkNotNullParameter(guideline, "<set-?>");
        this.btmLine = guideline;
    }

    public final void cb(@NotNull Guideline guideline) {
        Intrinsics.checkNotNullParameter(guideline, "<set-?>");
        this.centerLine = guideline;
    }

    public final void db(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Ma().setDefaultCenterLayoutParams(layoutParams);
    }

    public final void eb(@NotNull DevicePageLayout devicePageLayout) {
        Intrinsics.checkNotNullParameter(devicePageLayout, "<set-?>");
        this.devicePageLayout = devicePageLayout;
    }

    public final void fb(@NotNull MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "<set-?>");
        this.menuSkip = menuItem;
    }

    public final void gb(@NotNull OobeLayoutView oobeLayoutView) {
        Intrinsics.checkNotNullParameter(oobeLayoutView, "<set-?>");
        this.oobeLayoutView = oobeLayoutView;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb(@NotNull Guideline guideline) {
        Intrinsics.checkNotNullParameter(guideline, "<set-?>");
        this.titleLine = guideline;
    }

    public final void ib(@NotNull Guideline guideline) {
        Intrinsics.checkNotNullParameter(guideline, "<set-?>");
        this.titleTipLine = guideline;
    }

    public final void jb(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTitle = textView;
    }

    public final void kb(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvTitleTip = textView;
    }

    public boolean lb() {
        return false;
    }

    public boolean mb() {
        return false;
    }

    public final void nb() {
        COUIButton cOUIButton = this.btn;
        ViewParent parent = cOUIButton != null ? cOUIButton.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        COUIButton cOUIButton2 = this.btnTip;
        int i = (int) (((cOUIButton2 == null || cOUIButton2.getVisibility() != 0) ? 32 : 16) * getResources().getDisplayMetrics().density);
        view.setPadding(i, (int) (16 * getResources().getDisplayMetrics().density), i, (int) (24 * getResources().getDisplayMetrics().density));
    }

    public boolean ob() {
        return true;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getTheme().applyStyle(R$style.oobe_menu_text_style, true);
        ta(this.k, this.l);
        if (!this.nodeListenerFilter.contains(getClass())) {
            OobeHelper oobeHelper = OobeHelper.a;
            String mDeviceMac = this.k;
            Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
            String mDeviceModel = this.l;
            Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
            oobeHelper.c(mDeviceMac, mDeviceModel);
        }
        za(true);
        gb(new OobeLayoutView(this, null, 0, 6, null));
        setContentView(Ma());
        hb(Ma().getTitleLine());
        ib(Ma().getTitleTipLine());
        cb(Ma().getCenterLine());
        bb(Ma().getBtmLine());
        jb(Ma().getTvTitle());
        kb(Ma().getTvTitleTip());
        eb(Ma().getDevicePageLayout());
        Ma().setStepIcon(Ja());
        COUIToolbar toolbar = Ma().getToolbar();
        this.mToolbar = toolbar;
        toolbar.setTitle("");
        Ia();
        Ha();
        Ta(savedInstanceState);
        initToolbar(this.mToolbar, this.j);
        nb();
        Ma().h(mb());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.oobe_menu, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_skip);
        Intrinsics.checkNotNullExpressionValue(menuItemFindItem, "findItem(...)");
        fb(menuItemFindItem);
        La().setVisible(lb());
        blo.b(La(), new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.cc1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BaseOobeCompatActivity.Va(this.i, menuItem);
            }
        });
        return super.onCreateOptionsMenu(menu);
    }
}
