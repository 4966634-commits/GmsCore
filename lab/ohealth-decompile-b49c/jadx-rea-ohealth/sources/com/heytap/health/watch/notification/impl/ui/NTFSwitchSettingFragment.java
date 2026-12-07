package com.heytap.health.watch.notification.impl.ui;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.R$string;
import com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingFragment;
import com.heytap.health.watch.notification.impl.ui.a;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.NotificationUIBean;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNTFSwitchSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n107#2,7:121\n124#2,6:128\n1869#3,2:134\n*S KotlinDebug\n*F\n+ 1 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingFragment\n*L\n47#1:121,7\n56#1:128,6\n57#1:134,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NTFSwitchSettingFragment extends BasicPreferenceFragment<NTFSwitchSettingViewModel> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingFragment\n*L\n1#1,130:1\n200#2:131\n47#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof NotificationUIBean)) {
                obj = null;
            }
            NotificationUIBean notificationUIBean = (NotificationUIBean) obj;
            Intrinsics.checkNotNull(notificationUIBean);
            return Boolean.valueOf(notificationUIBean.getMainSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public b(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.i = cOUISwitchLoadingPreference;
        }

        public final void a(Boolean bool) {
            this.i.j();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.i;
            Intrinsics.checkNotNull(bool);
            cOUISwitchLoadingPreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingFragment\n*L\n1#1,130:1\n200#2:131\n56#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof NotificationUIBean)) {
                obj = null;
            }
            NotificationUIBean notificationUIBean = (NotificationUIBean) obj;
            Intrinsics.checkNotNull(notificationUIBean);
            return Boolean.valueOf(notificationUIBean.getMainSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public d(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setVisible(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    public static final Unit I0(final NTFSwitchSettingFragment nTFSwitchSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(nTFSwitchSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.hpc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTFSwitchSettingFragment.L0(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit L0(NTFSwitchSettingFragment nTFSwitchSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_sync_notification);
        String string = jf8.a().getString(com.heytap.health.watch.notification.impl.R$string.settings_notification_guide_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        switchLoading.setSummary(string);
        LiveData<Y> liveDataX = nTFSwitchSettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new NTFSwitchSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new NTFSwitchSettingFragment$showScreen$1$1$2(nTFSwitchSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit M0(final NTFSwitchSettingFragment nTFSwitchSettingFragment, NotificationUIBean notificationUIBean, HCOUIPreferenceCategory category) {
        NTFSwitchSettingFragment nTFSwitchSettingFragment2;
        HCOUIPreferenceCategory hCOUIPreferenceCategory;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(com.heytap.health.watch.notification.impl.R$string.notification_apps);
        LiveData<Y> liveDataX = nTFSwitchSettingFragment.q0().x(new c());
        Object context = category.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new NTFSwitchSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(category)));
        for (final NotificationRoomBean notificationRoomBean : notificationUIBean.c()) {
            if (notificationRoomBean.getViewType() != 0) {
                nTFSwitchSettingFragment2 = nTFSwitchSettingFragment;
                hCOUIPreferenceCategory = category;
            } else {
                nTFSwitchSettingFragment2 = nTFSwitchSettingFragment;
                hCOUIPreferenceCategory = category;
                PrefDsl.F9(nTFSwitchSettingFragment2, hCOUIPreferenceCategory, null, false, new Function1() { // from class: com.oplus.aiunit.vision.gpc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NTFSwitchSettingFragment.P0(notificationRoomBean, nTFSwitchSettingFragment, (HCOUISwitchLoadingPreference) obj);
                    }
                }, 3, null);
            }
            nTFSwitchSettingFragment = nTFSwitchSettingFragment2;
            category = hCOUIPreferenceCategory;
        }
        return Unit.INSTANCE;
    }

    public static final Unit P0(final NotificationRoomBean notificationRoomBean, final NTFSwitchSettingFragment nTFSwitchSettingFragment, final HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(notificationRoomBean.getAppName());
        com.heytap.health.watch.notification.impl.ui.a.a.c(notificationRoomBean.getPackageName(), new a.InterfaceC0417a() { // from class: com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingFragment$showScreen$2$2$1$1
            @Override // com.heytap.health.watch.notification.impl.ui.a.InterfaceC0417a
            public void a(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), null, null, new NTFSwitchSettingFragment$showScreen$2$2$1$1$onResult$1(switchLoading, drawable, null), 3, null);
            }
        });
        switchLoading.setChecked(notificationRoomBean.getIsOpen());
        nTFSwitchSettingFragment.m7(switchLoading, new Function1() { // from class: com.oplus.aiunit.vision.ipc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTFSwitchSettingFragment.Q0(notificationRoomBean, switchLoading, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Q0(NotificationRoomBean notificationRoomBean, final HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        com.heytap.health.watch.notification.c.a.e(notificationRoomBean.getPackageName(), !hCOUISwitchLoadingPreference.isChecked(), new INotificationBooleanCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingFragment$showScreen$2$2$1$2$1
            @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
            public void onResult(boolean result) {
                hCOUISwitchLoadingPreference.o(result);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final NotificationUIBean notificationUIBeanX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.epc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTFSwitchSettingFragment.I0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.fpc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NTFSwitchSettingFragment.M0(this.i, notificationUIBeanX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
