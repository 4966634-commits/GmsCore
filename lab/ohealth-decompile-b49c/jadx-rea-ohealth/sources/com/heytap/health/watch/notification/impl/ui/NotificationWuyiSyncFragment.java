package com.heytap.health.watch.notification.impl.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.ArraySet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.google.android.clockwork.api.common.settings.IncomingCallSettingsApi;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.heytap.health.base.R$string;
import com.heytap.health.watch.notification.INotificationDataCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.c;
import com.heytap.health.watch.notification.impl.R$xml;
import com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l1d;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.mwc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.q2d;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.support.preference.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001f\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 JA\u0010!\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b!\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateRecyclerView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/recyclerview/widget/RecyclerView;", "", "rootKey", "onCreatePreferences", "(Landroid/os/Bundle;Ljava/lang/String;)V", "onDestroy", "nodeId", "", "o0", "(Ljava/lang/String;)Z", "Landroidx/preference/Preference;", "watchList", "allowNewApps", "phoneMute", "notificationsMute", "blockSilent", "r0", "(Landroidx/preference/Preference;Landroidx/preference/Preference;Landroidx/preference/Preference;Landroidx/preference/Preference;Landroidx/preference/Preference;)V", "t0", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "k", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "settingsModel", "Lcom/oplus/aiunit/vision/up4$b;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/up4$b;", "nodeStatusChangedListener", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationWuyiSyncFragment extends COUIPreferenceFragment {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public WatchSettingsModel settingsModel;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public up4.b nodeStatusChangedListener;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$a", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements up4.b {
        public final /* synthetic */ COUIJumpPreference j;
        public final /* synthetic */ COUISwitchLoadingPreference k;
        public final /* synthetic */ COUISwitchLoadingPreference l;
        public final /* synthetic */ COUISwitchLoadingPreference m;
        public final /* synthetic */ COUISwitchLoadingPreference n;

        public a(COUIJumpPreference cOUIJumpPreference, COUISwitchLoadingPreference cOUISwitchLoadingPreference, COUISwitchLoadingPreference cOUISwitchLoadingPreference2, COUISwitchLoadingPreference cOUISwitchLoadingPreference3, COUISwitchLoadingPreference cOUISwitchLoadingPreference4) {
            this.j = cOUIJumpPreference;
            this.k = cOUISwitchLoadingPreference;
            this.l = cOUISwitchLoadingPreference2;
            this.m = cOUISwitchLoadingPreference3;
            this.n = cOUISwitchLoadingPreference4;
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            f2b.o("NTF_WuyiSyncFragment", "onNodeStatusChanged: " + nodeStatus);
            if (nodeStatus != mvc.a.e) {
                if (nodeStatus == mvc.f.e) {
                    NotificationWuyiSyncFragment.this.r0(this.j, this.k, this.l, this.m, this.n);
                    iin.e(NotificationWuyiSyncFragment.this.getString(R$string.lib_base_disconnect_error));
                    u1.c().a("/ntf/NotificationWuyiSyncActivity").withFlags(335544320).navigation();
                    return;
                }
                return;
            }
            NotificationWuyiSyncFragment notificationWuyiSyncFragment = NotificationWuyiSyncFragment.this;
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            if (notificationWuyiSyncFragment.o0(nodeId)) {
                NotificationWuyiSyncFragment.this.r0(this.j, this.k, this.l, this.m, this.n);
            } else {
                NotificationWuyiSyncFragment.this.t0(this.j, this.k, this.l, this.m, this.n);
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.a.e);
            interests.add(mvc.f.e);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public final /* synthetic */ COUISwitchLoadingPreference a;
        public final /* synthetic */ NotificationWuyiSyncFragment b;

        public b(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationWuyiSyncFragment notificationWuyiSyncFragment) {
            this.a = cOUISwitchLoadingPreference;
            this.b = notificationWuyiSyncFragment;
        }

        public static final Unit d(boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference, SuccessOrFailure successOrFailure) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStartLoading: set wuyi_watch_allow_new_apps to ");
            sb.append(!z);
            sb.append(", result=");
            sb.append(successOrFailure);
            f2b.o("NTF_WuyiSyncFragment", sb.toString());
            if (successOrFailure.isSuccess()) {
                cOUISwitchLoadingPreference.setChecked(!z);
                cOUISwitchLoadingPreference.j();
            } else {
                cOUISwitchLoadingPreference.j();
            }
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            LiveData<SuccessOrFailure> liveData;
            final boolean zIsChecked = this.a.isChecked();
            WatchSettingsModel watchSettingsModel = this.b.settingsModel;
            if (watchSettingsModel != null) {
                SharedSetting<Boolean> SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS = NotificationSettingsApi.SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS;
                Intrinsics.checkNotNullExpressionValue(SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS, "SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS");
                SingleValueStream<SuccessOrFailure> singleValueStream = watchSettingsModel.set(SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS, Boolean.valueOf(!zIsChecked));
                if (singleValueStream == null || (liveData = singleValueStream.toLiveData()) == null) {
                    return;
                }
                NotificationWuyiSyncFragment notificationWuyiSyncFragment = this.b;
                final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.a;
                liveData.observe(notificationWuyiSyncFragment, new q2d(new Function1() { // from class: com.oplus.aiunit.vision.i2d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationWuyiSyncFragment.b.d(zIsChecked, cOUISwitchLoadingPreference, (SuccessOrFailure) obj);
                    }
                }));
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$c", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISwitch.d {
        public final /* synthetic */ COUISwitchLoadingPreference a;
        public final /* synthetic */ NotificationWuyiSyncFragment b;

        public c(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationWuyiSyncFragment notificationWuyiSyncFragment) {
            this.a = cOUISwitchLoadingPreference;
            this.b = notificationWuyiSyncFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference, SuccessOrFailure successOrFailure) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStartLoading: set wuyi_phone_mute to ");
            sb.append(!z);
            sb.append(", result=");
            sb.append(successOrFailure);
            f2b.o("NTF_WuyiSyncFragment", sb.toString());
            if (successOrFailure.isSuccess()) {
                cOUISwitchLoadingPreference.setChecked(!z);
                cOUISwitchLoadingPreference.j();
            } else {
                cOUISwitchLoadingPreference.j();
            }
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            LiveData<SuccessOrFailure> liveData;
            final boolean zIsChecked = this.a.isChecked();
            WatchSettingsModel watchSettingsModel = this.b.settingsModel;
            if (watchSettingsModel != null) {
                SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH = IncomingCallSettingsApi.SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, "SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH");
                SingleValueStream<SuccessOrFailure> singleValueStream = watchSettingsModel.set(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, Boolean.valueOf(!zIsChecked));
                if (singleValueStream == null || (liveData = singleValueStream.toLiveData()) == null) {
                    return;
                }
                NotificationWuyiSyncFragment notificationWuyiSyncFragment = this.b;
                final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.a;
                liveData.observe(notificationWuyiSyncFragment, new q2d(new Function1() { // from class: com.oplus.aiunit.vision.j2d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationWuyiSyncFragment.c.d(zIsChecked, cOUISwitchLoadingPreference, (SuccessOrFailure) obj);
                    }
                }));
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$d", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements COUISwitch.d {
        public final /* synthetic */ COUISwitchLoadingPreference a;
        public final /* synthetic */ NotificationWuyiSyncFragment b;

        public d(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationWuyiSyncFragment notificationWuyiSyncFragment) {
            this.a = cOUISwitchLoadingPreference;
            this.b = notificationWuyiSyncFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference, SuccessOrFailure successOrFailure) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStartLoading: set wuyi_phone_notification_mute to ");
            sb.append(!z);
            sb.append(", result=");
            sb.append(successOrFailure);
            f2b.o("NTF_WuyiSyncFragment", sb.toString());
            if (successOrFailure.isSuccess()) {
                cOUISwitchLoadingPreference.setChecked(!z);
                cOUISwitchLoadingPreference.j();
            } else {
                cOUISwitchLoadingPreference.j();
            }
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            LiveData<SuccessOrFailure> liveData;
            final boolean zIsChecked = this.a.isChecked();
            WatchSettingsModel watchSettingsModel = this.b.settingsModel;
            if (watchSettingsModel != null) {
                SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_PHONE_NO…TIONS_WHILE_WEARING_WATCH");
                SingleValueStream<SuccessOrFailure> singleValueStream = watchSettingsModel.set(sharedSetting, Boolean.valueOf(!zIsChecked));
                if (singleValueStream == null || (liveData = singleValueStream.toLiveData()) == null) {
                    return;
                }
                NotificationWuyiSyncFragment notificationWuyiSyncFragment = this.b;
                final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.a;
                liveData.observe(notificationWuyiSyncFragment, new q2d(new Function1() { // from class: com.oplus.aiunit.vision.k2d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationWuyiSyncFragment.d.d(zIsChecked, cOUISwitchLoadingPreference, (SuccessOrFailure) obj);
                    }
                }));
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$e", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements COUISwitch.d {
        public final /* synthetic */ COUISwitchLoadingPreference a;
        public final /* synthetic */ NotificationWuyiSyncFragment b;

        public e(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationWuyiSyncFragment notificationWuyiSyncFragment) {
            this.a = cOUISwitchLoadingPreference;
            this.b = notificationWuyiSyncFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference, SuccessOrFailure successOrFailure) {
            StringBuilder sb = new StringBuilder();
            sb.append("onStartLoading: set wuyi_phone_block_silent to ");
            sb.append(!z);
            sb.append(", result=");
            sb.append(successOrFailure);
            f2b.o("NTF_WuyiSyncFragment", sb.toString());
            if (successOrFailure.isSuccess()) {
                cOUISwitchLoadingPreference.setChecked(!z);
                cOUISwitchLoadingPreference.j();
            } else {
                cOUISwitchLoadingPreference.j();
            }
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            LiveData<SuccessOrFailure> liveData;
            final boolean zIsChecked = this.a.isChecked();
            WatchSettingsModel watchSettingsModel = this.b.settingsModel;
            if (watchSettingsModel != null) {
                SharedSetting<Boolean> SETTING_BLOCK_SILENT_NOTIFICATIONS = NotificationSettingsApi.SETTING_BLOCK_SILENT_NOTIFICATIONS;
                Intrinsics.checkNotNullExpressionValue(SETTING_BLOCK_SILENT_NOTIFICATIONS, "SETTING_BLOCK_SILENT_NOTIFICATIONS");
                SingleValueStream<SuccessOrFailure> singleValueStream = watchSettingsModel.set(SETTING_BLOCK_SILENT_NOTIFICATIONS, Boolean.valueOf(!zIsChecked));
                if (singleValueStream == null || (liveData = singleValueStream.toLiveData()) == null) {
                    return;
                }
                NotificationWuyiSyncFragment notificationWuyiSyncFragment = this.b;
                final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.a;
                liveData.observe(notificationWuyiSyncFragment, new q2d(new Function1() { // from class: com.oplus.aiunit.vision.p2d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationWuyiSyncFragment.e.d(zIsChecked, cOUISwitchLoadingPreference, (SuccessOrFailure) obj);
                    }
                }));
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$onCreatePreferences$11", "Lcom/heytap/health/watch/notification/INotificationDataCallback$Stub;", "onResult", "", "list", "", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$11, reason: invalid class name */
    public static final class AnonymousClass11 extends INotificationDataCallback.Stub {
        final /* synthetic */ COUISwitchLoadingPreference $phoneMain;

        public AnonymousClass11(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.$phoneMain = cOUISwitchLoadingPreference;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResult$lambda$1$lambda$0(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationRoomBean notificationRoomBean) {
            if (cOUISwitchLoadingPreference != null) {
                cOUISwitchLoadingPreference.setChecked(notificationRoomBean.getIsOpen());
            }
        }

        @Override // com.heytap.health.watch.notification.INotificationDataCallback
        public void onResult(List<NotificationRoomBean> list) {
            final NotificationRoomBean notificationRoomBean;
            if (list == null || (notificationRoomBean = list.get(0)) == null) {
                return;
            }
            NotificationWuyiSyncFragment notificationWuyiSyncFragment = NotificationWuyiSyncFragment.this;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.$phoneMain;
            FragmentActivity activity = notificationWuyiSyncFragment.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.g2d
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationWuyiSyncFragment.AnonymousClass11.onResult$lambda$1$lambda$0(cOUISwitchLoadingPreference, notificationRoomBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$onCreatePreferences$5", "Lcom/heytap/health/watch/notification/INotificationDataCallback$Stub;", "onResult", "", "list", "", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$5, reason: invalid class name */
    public static final class AnonymousClass5 extends INotificationDataCallback.Stub {
        final /* synthetic */ COUISwitchLoadingPreference $wristOff;

        public AnonymousClass5(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.$wristOff = cOUISwitchLoadingPreference;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResult$lambda$1$lambda$0(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationRoomBean notificationRoomBean) {
            if (cOUISwitchLoadingPreference != null) {
                cOUISwitchLoadingPreference.setChecked(notificationRoomBean.getIsOpen());
            }
        }

        @Override // com.heytap.health.watch.notification.INotificationDataCallback
        public void onResult(List<NotificationRoomBean> list) {
            final NotificationRoomBean notificationRoomBean;
            if (list == null || (notificationRoomBean = list.get(0)) == null) {
                return;
            }
            NotificationWuyiSyncFragment notificationWuyiSyncFragment = NotificationWuyiSyncFragment.this;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.$wristOff;
            FragmentActivity activity = notificationWuyiSyncFragment.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l2d
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationWuyiSyncFragment.AnonymousClass5.onResult$lambda$1$lambda$0(cOUISwitchLoadingPreference, notificationRoomBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$onCreatePreferences$7", "Lcom/heytap/health/watch/notification/INotificationDataCallback$Stub;", "onResult", "", "list", "", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$7, reason: invalid class name */
    public static final class AnonymousClass7 extends INotificationDataCallback.Stub {
        final /* synthetic */ COUISwitchLoadingPreference $screenOnPush;

        public AnonymousClass7(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.$screenOnPush = cOUISwitchLoadingPreference;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onResult$lambda$1$lambda$0(COUISwitchLoadingPreference cOUISwitchLoadingPreference, NotificationRoomBean notificationRoomBean) {
            if (cOUISwitchLoadingPreference != null) {
                cOUISwitchLoadingPreference.setChecked(notificationRoomBean.getIsOpen());
            }
        }

        @Override // com.heytap.health.watch.notification.INotificationDataCallback
        public void onResult(List<NotificationRoomBean> list) {
            final NotificationRoomBean notificationRoomBean;
            if (list == null || (notificationRoomBean = list.get(0)) == null) {
                return;
            }
            NotificationWuyiSyncFragment notificationWuyiSyncFragment = NotificationWuyiSyncFragment.this;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.$screenOnPush;
            FragmentActivity activity = notificationWuyiSyncFragment.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n2d
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationWuyiSyncFragment.AnonymousClass7.onResult$lambda$1$lambda$0(cOUISwitchLoadingPreference, notificationRoomBean);
                    }
                });
            }
        }
    }

    public static final boolean p0(NotificationWuyiSyncFragment notificationWuyiSyncFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intent intent = new Intent(notificationWuyiSyncFragment.getContext(), (Class<?>) NotificationWuyiAppListActivity.class);
        intent.putExtra("list_type", "LIST_TYPE_WATCH");
        notificationWuyiSyncFragment.startActivity(intent);
        return true;
    }

    public static final boolean q0(NotificationWuyiSyncFragment notificationWuyiSyncFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ip4 ip4Var = lo4.managerApi;
        if (ip4Var.getCurrentConnectId() == null) {
            iin.e(notificationWuyiSyncFragment.getString(R$string.lib_base_disconnect_error));
            return false;
        }
        if (notificationWuyiSyncFragment.o0(ip4Var.getCurrActiveMac())) {
            u1.c().a("/ntf/NotificationSyncActivity").withFlags(335544320).withBoolean("BUNDLE_MODE", true).navigation();
        } else {
            Intent intent = new Intent(notificationWuyiSyncFragment.getContext(), (Class<?>) NotificationWuyiAppListActivity.class);
            intent.putExtra("list_type", "LIST_TYPE_PHONE");
            notificationWuyiSyncFragment.startActivity(intent);
        }
        return true;
    }

    public static final void s0(Preference preference, Preference preference2, Preference preference3, Preference preference4, Preference preference5) {
        if (preference != null) {
            preference.setEnabled(false);
        }
        if (preference2 != null) {
            preference2.setEnabled(false);
        }
        if (preference3 != null) {
            preference3.setEnabled(false);
        }
        if (preference4 != null) {
            preference4.setEnabled(false);
        }
        if (preference5 != null) {
            preference5.setEnabled(false);
        }
    }

    public static final void u0(Preference preference, Preference preference2, Preference preference3, Preference preference4, Preference preference5) {
        if (preference != null) {
            preference.setEnabled(true);
        }
        if (preference2 != null) {
            preference2.setEnabled(true);
        }
        if (preference3 != null) {
            preference3.setEnabled(true);
        }
        if (preference4 != null) {
            preference4.setEnabled(true);
        }
        if (preference5 != null) {
            preference5.setEnabled(true);
        }
    }

    public final boolean o0(String nodeId) {
        return mwc.a(nodeId).n5();
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.settingsModel = l1d.a.h();
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        final NotificationWuyiSyncFragment notificationWuyiSyncFragment;
        f2b.o("NTF_WuyiSyncFragment", "onCreatePreferences: ");
        addPreferencesFromResource(R$xml.preference_wuyi_notification);
        COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("wuyi_watch_app_list");
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.c2d
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return NotificationWuyiSyncFragment.p0(this.a, preference);
                }
            });
        }
        COUISwitchLoadingPreference cOUISwitchLoadingPreference = (COUISwitchLoadingPreference) findPreference("wuyi_watch_allow_new_apps");
        if (cOUISwitchLoadingPreference != null) {
            cOUISwitchLoadingPreference.setOnLoadingStateChangedListener(new b(cOUISwitchLoadingPreference, this));
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference2 = (COUISwitchLoadingPreference) findPreference("wuyi_phone_mute");
        boolean z = cOUISwitchLoadingPreference2 != null && cOUISwitchLoadingPreference2.isChecked();
        WatchSettingsModel watchSettingsModel = this.settingsModel;
        if (watchSettingsModel != null) {
            SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH = IncomingCallSettingsApi.SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
            Intrinsics.checkNotNullExpressionValue(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, "SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH");
            watchSettingsModel.set(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, Boolean.valueOf(z));
        }
        if (cOUISwitchLoadingPreference2 != null) {
            cOUISwitchLoadingPreference2.setOnLoadingStateChangedListener(new c(cOUISwitchLoadingPreference2, this));
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference3 = (COUISwitchLoadingPreference) findPreference("wuyi_phone_notification_mute");
        boolean z2 = cOUISwitchLoadingPreference3 != null && cOUISwitchLoadingPreference3.isChecked();
        WatchSettingsModel watchSettingsModel2 = this.settingsModel;
        if (watchSettingsModel2 != null) {
            SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;
            Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_PHONE_NO…TIONS_WHILE_WEARING_WATCH");
            watchSettingsModel2.set(sharedSetting, Boolean.valueOf(z2));
        }
        if (cOUISwitchLoadingPreference3 != null) {
            cOUISwitchLoadingPreference3.setOnLoadingStateChangedListener(new d(cOUISwitchLoadingPreference3, this));
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference4 = (COUISwitchLoadingPreference) findPreference("wuyi_phone_wrist_off");
        com.heytap.health.watch.notification.c cVar = com.heytap.health.watch.notification.c.a;
        cVar.d("wrist_off_push", new AnonymousClass5(cOUISwitchLoadingPreference4));
        if (cOUISwitchLoadingPreference4 != null) {
            cOUISwitchLoadingPreference4.setOnLoadingStateChangedListener(new COUISwitch.d() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$6$1
                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void a() {
                    boolean zIsChecked = cOUISwitchLoadingPreference4.isChecked();
                    c.a.f("wrist_off_push", !zIsChecked, new NotificationWuyiSyncFragment$onCreatePreferences$6$1$onStartLoading$1(this, cOUISwitchLoadingPreference4, zIsChecked));
                }

                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void b() {
                }
            });
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference5 = (COUISwitchLoadingPreference) findPreference("wuyi_phone_screen_on_push");
        cVar.d("screen_on_push", new AnonymousClass7(cOUISwitchLoadingPreference5));
        if (cOUISwitchLoadingPreference5 != null) {
            cOUISwitchLoadingPreference5.setOnLoadingStateChangedListener(new COUISwitch.d() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$8$1
                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void a() {
                    boolean zIsChecked = cOUISwitchLoadingPreference5.isChecked();
                    c.a.f("screen_on_push", !zIsChecked, new NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1(this, cOUISwitchLoadingPreference5, zIsChecked));
                }

                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void b() {
                }
            });
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference6 = (COUISwitchLoadingPreference) findPreference("wuyi_phone_block_silent");
        if (cOUISwitchLoadingPreference6 != null) {
            cOUISwitchLoadingPreference6.setOnLoadingStateChangedListener(new e(cOUISwitchLoadingPreference6, this));
        }
        ip4 ip4Var = lo4.managerApi;
        boolean z3 = ip4Var.getCurrentConnectId() == null;
        boolean zO0 = o0(ip4Var.getCurrActiveMac());
        if (zO0 || z3) {
            notificationWuyiSyncFragment = this;
            notificationWuyiSyncFragment.r0(cOUIJumpPreference, cOUISwitchLoadingPreference, cOUISwitchLoadingPreference2, cOUISwitchLoadingPreference3, cOUISwitchLoadingPreference6);
        } else {
            notificationWuyiSyncFragment = this;
        }
        if (zO0) {
            iin.e(mwc.a(ip4Var.getCurrActiveMac()).l0());
        }
        if (z3) {
            iin.e(notificationWuyiSyncFragment.getString(R$string.lib_base_disconnect_error));
        }
        final COUIJumpPreference cOUIJumpPreference2 = (COUIJumpPreference) notificationWuyiSyncFragment.findPreference("wuyi_phone_app_list");
        if (cOUIJumpPreference2 != null) {
            cOUIJumpPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.d2d
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return NotificationWuyiSyncFragment.q0(this.a, preference);
                }
            });
        }
        final COUISwitchLoadingPreference cOUISwitchLoadingPreference7 = (COUISwitchLoadingPreference) notificationWuyiSyncFragment.findPreference("wuyi_phone_main");
        if (Intrinsics.areEqual(cOUISwitchLoadingPreference7 != null ? Boolean.valueOf(cOUISwitchLoadingPreference7.isChecked()) : null, Boolean.FALSE)) {
            if (cOUISwitchLoadingPreference2 != null) {
                cOUISwitchLoadingPreference2.setVisible(false);
            }
            if (cOUISwitchLoadingPreference3 != null) {
                cOUISwitchLoadingPreference3.setVisible(false);
            }
            if (cOUISwitchLoadingPreference4 != null) {
                cOUISwitchLoadingPreference4.setVisible(false);
            }
            if (cOUISwitchLoadingPreference5 != null) {
                cOUISwitchLoadingPreference5.setVisible(false);
            }
            if (cOUISwitchLoadingPreference6 != null) {
                cOUISwitchLoadingPreference6.setVisible(false);
            }
            if (cOUIJumpPreference2 != null) {
                cOUIJumpPreference2.setVisible(false);
            }
        }
        cVar.d("main_switch", notificationWuyiSyncFragment.new AnonymousClass11(cOUISwitchLoadingPreference7));
        if (cOUISwitchLoadingPreference7 != null) {
            final NotificationWuyiSyncFragment notificationWuyiSyncFragment2 = notificationWuyiSyncFragment;
            COUISwitch.d dVar = new COUISwitch.d() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$12$1
                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void a() {
                    boolean zIsChecked = cOUISwitchLoadingPreference7.isChecked();
                    c.a.f("main_switch", !zIsChecked, new NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1(zIsChecked, notificationWuyiSyncFragment2, cOUISwitchLoadingPreference3, cOUISwitchLoadingPreference2, cOUISwitchLoadingPreference7, cOUISwitchLoadingPreference4, cOUISwitchLoadingPreference5, cOUISwitchLoadingPreference6, cOUIJumpPreference2));
                }

                @Override // com.coui.appcompat.couiswitch.COUISwitch.d
                public void b() {
                }
            };
            cOUISwitchLoadingPreference3 = cOUISwitchLoadingPreference3;
            cOUISwitchLoadingPreference2 = cOUISwitchLoadingPreference2;
            cOUISwitchLoadingPreference6 = cOUISwitchLoadingPreference6;
            cOUISwitchLoadingPreference7.setOnLoadingStateChangedListener(dVar);
        }
        NotificationWuyiSyncFragment notificationWuyiSyncFragment3 = notificationWuyiSyncFragment;
        a aVar = notificationWuyiSyncFragment3.new a(cOUIJumpPreference, cOUISwitchLoadingPreference, cOUISwitchLoadingPreference2, cOUISwitchLoadingPreference3, cOUISwitchLoadingPreference6);
        notificationWuyiSyncFragment3.nodeStatusChangedListener = aVar;
        lo4.devicePrimary.nodeApi.b(aVar);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    @NotNull
    public RecyclerView onCreateRecyclerView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = inflater.inflate(R$layout.coui_preference_percent_recyclerview, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.recyclerview.widget.COUIRecyclerView");
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate;
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(onCreateLayoutManager());
        cOUIRecyclerView.setPadding(0, 0, 0, oth.a(jf8.a(), 16.0f));
        cc2.c(cOUIRecyclerView, false);
        return cOUIRecyclerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        up4.b bVar = this.nodeStatusChangedListener;
        if (bVar != null) {
            lo4.devicePrimary.nodeApi.a(bVar);
        }
    }

    public final void r0(final Preference watchList, final Preference allowNewApps, final Preference phoneMute, final Preference notificationsMute, final Preference blockSilent) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e2d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationWuyiSyncFragment.s0(watchList, allowNewApps, phoneMute, notificationsMute, blockSilent);
                }
            });
        }
    }

    public final void t0(final Preference watchList, final Preference allowNewApps, final Preference phoneMute, final Preference notificationsMute, final Preference blockSilent) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.f2d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationWuyiSyncFragment.u0(watchList, allowNewApps, phoneMute, notificationsMute, blockSilent);
                }
            });
        }
    }
}
