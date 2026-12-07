package com.heytap.health.watch.notification.impl.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.PermissionAgreeStatus;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.ui.NotificationGuideActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kwc;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mwc;
import com.oplus.aiunit.vision.pwc;
import com.oplus.aiunit.vision.rwc;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/NotificationGuideActivity")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R#\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001d\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R#\u0010 \u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R#\u0010#\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R#\u0010&\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationGuideActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Lcom/heytap/health/watch/notification/PermissionAgreeStatus;", "agreeStatus", "La", "(Lcom/heytap/health/watch/notification/PermissionAgreeStatus;)V", "Ia", "Ea", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "mTag", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "j", "Lkotlin/Lazy;", "Aa", "()Landroid/widget/TextView;", "guideContent", "k", "ya", "apModeTitle", CmcdData.STREAM_TYPE_LIVE, "za", "apModeValue", CmcdData.OBJECT_TYPE_MANIFEST, "Ba", "stubModeTitle", "n", "Ca", "stubModeValue", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationGuideActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String mTag = "NTF_GuideActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy guideContent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zxc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationGuideActivity.Da(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy apModeTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ayc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationGuideActivity.wa(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy apModeValue = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.byc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationGuideActivity.xa(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy stubModeTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cyc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationGuideActivity.Ja(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy stubModeValue = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dyc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationGuideActivity.Ka(this.i);
        }
    });

    public static final TextView Da(NotificationGuideActivity notificationGuideActivity) {
        return (TextView) notificationGuideActivity.findViewById(R$id.guide_content);
    }

    public static final void Fa(final NotificationGuideActivity notificationGuideActivity, View view) throws SecurityException {
        NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
        PermissionAgreeStatus permissionAgreeStatusE = companion.e();
        if (permissionAgreeStatusE.getAllAgree()) {
            notificationGuideActivity.Ea();
            return;
        }
        if (!permissionAgreeStatusE.getIsWuyi()) {
            companion.o(notificationGuideActivity);
        } else if (!permissionAgreeStatusE.getApAgree()) {
            companion.s(notificationGuideActivity, new Function1() { // from class: com.oplus.aiunit.vision.fyc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotificationGuideActivity.Ga(this.i, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            if (permissionAgreeStatusE.getStubAgree()) {
                return;
            }
            companion.o(notificationGuideActivity);
        }
    }

    public static final Unit Ga(final NotificationGuideActivity notificationGuideActivity, boolean z) {
        COUIToolbar cOUIToolbar = notificationGuideActivity.mToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.gyc
                @Override // java.lang.Runnable
                public final void run() throws SecurityException {
                    NotificationGuideActivity.Ha(this.i);
                }
            }, 800L);
        }
        return Unit.INSTANCE;
    }

    public static final void Ha(NotificationGuideActivity notificationGuideActivity) throws SecurityException {
        notificationGuideActivity.Ia();
    }

    public static final TextView Ja(NotificationGuideActivity notificationGuideActivity) {
        return (TextView) notificationGuideActivity.findViewById(R$id.stub_mode_title);
    }

    public static final TextView Ka(NotificationGuideActivity notificationGuideActivity) {
        return (TextView) notificationGuideActivity.findViewById(R$id.stub_mode_value);
    }

    public static final TextView wa(NotificationGuideActivity notificationGuideActivity) {
        return (TextView) notificationGuideActivity.findViewById(R$id.ap_mode_title);
    }

    public static final TextView xa(NotificationGuideActivity notificationGuideActivity) {
        return (TextView) notificationGuideActivity.findViewById(R$id.ap_mode_value);
    }

    public final TextView Aa() {
        return (TextView) this.guideContent.getValue();
    }

    public final TextView Ba() {
        return (TextView) this.stubModeTitle.getValue();
    }

    public final TextView Ca() {
        return (TextView) this.stubModeValue.getValue();
    }

    public final void Ea() {
        try {
            pwc pwcVarA = rwc.a(lo4.managerApi.getCurrActiveMac());
            boolean zT6 = pwcVarA.t6();
            boolean zP4 = pwcVarA.P4();
            if (zT6) {
                u1.c().a("/ntf/NTFSwitchSettingActivity").addFlags(67108864).addFlags(268435456).navigation();
            } else if (zP4) {
                u1.c().a("/ntf/NotificationWuyiSyncActivity").addFlags(67108864).addFlags(268435456).navigation();
            } else {
                u1.c().a("/ntf/NotificationSyncActivity").addFlags(67108864).addFlags(268435456).navigation();
            }
            NotificationListenerUtil.INSTANCE.v(this);
            finish();
        } catch (Exception e) {
            f2b.g(this.mTag, e.getMessage());
        }
    }

    public final void Ia() throws SecurityException {
        PermissionAgreeStatus permissionAgreeStatusE = NotificationListenerUtil.INSTANCE.e();
        La(permissionAgreeStatusE);
        if (permissionAgreeStatusE.getAllAgree()) {
            Ea();
        }
    }

    public final void La(PermissionAgreeStatus agreeStatus) throws SecurityException {
        String string;
        String string2;
        if (!agreeStatus.getIsWuyi()) {
            ya().setVisibility(4);
            za().setVisibility(4);
            Ba().setVisibility(4);
            Ca().setVisibility(4);
            Aa().setText(getString(R$string.settings_notification_guide_msg));
            return;
        }
        kwc kwcVarA = mwc.a(lo4.managerApi.getCurrActiveMac());
        ya().setVisibility(0);
        za().setVisibility(0);
        Ba().setVisibility(0);
        Ca().setVisibility(0);
        Ba().setText(kwcVarA.E4());
        TextView textViewZa = za();
        if (agreeStatus.getApAgree()) {
            za().setTextColor(getResources().getColor(R$color.lib_base_colorPrimary, getTheme()));
            string = getString(R$string.settings_already_on_ntf);
        } else {
            NotificationListenerUtil.INSTANCE.t(this);
            za().setTextColor(getResources().getColor(R$color.lib_base_progress_disable_txtcolor, getTheme()));
            string = getString(R$string.settings_already_off_ntf);
        }
        textViewZa.setText(string);
        TextView textViewCa = Ca();
        if (agreeStatus.getStubAgree()) {
            Ca().setTextColor(getResources().getColor(R$color.lib_base_colorPrimary, getTheme()));
            string2 = getString(R$string.settings_already_on_ntf);
        } else {
            if (agreeStatus.getApAgree()) {
                NotificationListenerUtil.INSTANCE.u(this);
            }
            Ca().setTextColor(getResources().getColor(R$color.lib_base_progress_disable_txtcolor, getTheme()));
            string2 = getString(R$string.settings_already_off_ntf);
        }
        textViewCa.setText(string2);
        Aa().setText(kwcVarA.e1());
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws SecurityException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_notification_guide);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(com.heytap.health.watch.notification.R$string.notifications));
        initToolbar(this.mToolbar, true);
        La(NotificationListenerUtil.INSTANCE.e());
        findViewById(R$id.guide_button).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eyc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws SecurityException {
                NotificationGuideActivity.Fa(this.i, view);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws SecurityException {
        super.onResume();
        Ia();
    }

    public final TextView ya() {
        return (TextView) this.apModeTitle.getValue();
    }

    public final TextView za() {
        return (TextView) this.apModeValue.getValue();
    }
}
