package com.heytap.health.watch.notification.impl.ui;

import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.progressbar.COUICircleProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.notification.INotificationDataCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.R$string;
import com.heytap.health.watch.notification.c;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncActivity;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.l1d;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.pwc;
import com.oplus.aiunit.vision.rwc;
import com.oplus.aiunit.vision.uv5;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/NotificationSyncActivity")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J5\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\u00020\u00062\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00109\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onDestroy", "", "Lcom/heytap/health/watch/notification/NotificationRoomBean;", "roomBeans", "Lcom/oplus/aiunit/vision/pwc;", "ability", "Ljava/util/ArrayList;", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "Lkotlin/collections/ArrayList;", "ua", "(Ljava/util/List;Lcom/oplus/aiunit/vision/pwc;)Ljava/util/ArrayList;", "bean", "", "Ca", "(Lcom/heytap/health/watch/notification/NotificationRoomBean;Lcom/oplus/aiunit/vision/pwc;)Z", "items", "Da", "(Ljava/util/ArrayList;Lcom/oplus/aiunit/vision/pwc;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "mTag", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lkotlin/Lazy;", "ya", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolBar", "Landroidx/recyclerview/widget/RecyclerView;", "k", "xa", "()Landroidx/recyclerview/widget/RecyclerView;", "mRecycler", "Lcom/coui/appcompat/progressbar/COUICircleProgressBar;", CmcdData.STREAM_TYPE_LIVE, "va", "()Lcom/coui/appcompat/progressbar/COUICircleProgressBar;", "mLoading", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter;", "adapter", "n", "wa", "()Ljava/lang/String;", "setMMac", "(Ljava/lang/String;)V", "mMac", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationSyncActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSyncActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationSyncActivity\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,130:1\n38#2,5:131\n*S KotlinDebug\n*F\n+ 1 NotificationSyncActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationSyncActivity\n*L\n69#1:131,5\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationSyncActivity extends BaseActivity {

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public NotificationSyncAdapter adapter;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String mTag = "NTF_SyncActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mToolBar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h0d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationSyncActivity.Ba(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRecycler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i0d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationSyncActivity.Aa(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLoading = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j0d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationSyncActivity.za(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String mMac = "";

    public static final RecyclerView Aa(NotificationSyncActivity notificationSyncActivity) {
        return (RecyclerView) notificationSyncActivity.findViewById(R$id.recycler);
    }

    public static final COUIToolbar Ba(NotificationSyncActivity notificationSyncActivity) {
        return (COUIToolbar) notificationSyncActivity.findViewById(R$id.lib_base_toolbar);
    }

    public static final void Ea(NotificationSyncActivity notificationSyncActivity, pwc pwcVar, ArrayList arrayList) {
        notificationSyncActivity.xa().setLayoutManager(new LinearLayoutManager(notificationSyncActivity, 1, false));
        notificationSyncActivity.adapter = new NotificationSyncAdapter(pwcVar);
        notificationSyncActivity.xa().setAdapter(notificationSyncActivity.adapter);
        NotificationSyncAdapter notificationSyncAdapter = notificationSyncActivity.adapter;
        if (notificationSyncAdapter != null) {
            notificationSyncAdapter.z(arrayList);
        }
        notificationSyncActivity.va().setVisibility(8);
    }

    public static final COUICircleProgressBar za(NotificationSyncActivity notificationSyncActivity) {
        return (COUICircleProgressBar) notificationSyncActivity.findViewById(R$id.loading);
    }

    public final boolean Ca(NotificationRoomBean bean, pwc ability) {
        if (Intrinsics.areEqual(bean.getPackageName(), "breeno") && (!ability.S() || ability.R2())) {
            return true;
        }
        if (Intrinsics.areEqual(bean.getPackageName(), "flashback") && (!ability.z3() || ability.R2())) {
            return true;
        }
        if (Intrinsics.areEqual(bean.getPackageName(), "cloud_msg") && !ability.D1()) {
            return true;
        }
        if (!Intrinsics.areEqual(bean.getPackageName(), "wrist_off_push") || ability.U1()) {
            return Intrinsics.areEqual(bean.getPackageName(), "light_up") && !ability.Y3();
        }
        return true;
    }

    public final void Da(final ArrayList<NotificationSyncAdapter.Item> items, final pwc ability) {
        f2b.o(this.mTag, "showList: " + items.size());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k0d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationSyncActivity.Ea(this.i, ability, items);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_notification_sync);
        ya().setTitle(getResources().getString(R$string.notifications));
        initToolbar(ya(), true);
        this.mMac = lo4.managerApi.getCurrActiveMac();
        c.a.b(new INotificationDataCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationSyncActivity.onCreate.1
            @Override // com.heytap.health.watch.notification.INotificationDataCallback
            public void onResult(List<NotificationRoomBean> roomBeans) {
                Intrinsics.checkNotNullParameter(roomBeans, "roomBeans");
                pwc pwcVarA = rwc.a(NotificationSyncActivity.this.getMMac());
                NotificationSyncActivity.this.Da(NotificationSyncActivity.this.ua(roomBeans, pwcVarA), pwcVarA);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.adapter = null;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        NotificationSyncAdapter notificationSyncAdapter = this.adapter;
        if (notificationSyncAdapter != null) {
            notificationSyncAdapter.y();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList<NotificationSyncAdapter.Item> ua(List<NotificationRoomBean> roomBeans, pwc ability) {
        ArrayList<NotificationSyncAdapter.Item> arrayList = new ArrayList<>();
        if (oea.b(getIntent(), "BUNDLE_MODE", false)) {
            for (NotificationRoomBean notificationRoomBean : roomBeans) {
                if (!Ca(notificationRoomBean, ability) && notificationRoomBean.getViewType() == 0) {
                    arrayList.add(new NotificationSyncAdapter.Item(0, notificationRoomBean.getPackageName(), notificationRoomBean.getAppName(), notificationRoomBean.getIsOpen()));
                }
            }
        } else {
            if (!(ability instanceof uv5)) {
                throw new RuntimeException(ability + " not is " + uv5.class.getCanonicalName());
            }
            uv5 uv5Var = (uv5) ability;
            if (uv5Var.B4() && !uv5Var.a9()) {
                Iterator<NotificationRoomBean> it = roomBeans.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    NotificationRoomBean next = it.next();
                    if (Intrinsics.areEqual(next.getPackageName(), "main_switch")) {
                        arrayList.add(new NotificationSyncAdapter.Item(next.getViewType(), next.getPackageName(), next.getAppName(), next.getIsOpen()));
                        break;
                    }
                }
                arrayList.addAll(l1d.a.c());
                return arrayList;
            }
            for (NotificationRoomBean notificationRoomBean2 : roomBeans) {
                if (!Ca(notificationRoomBean2, ability)) {
                    arrayList.add(new NotificationSyncAdapter.Item(notificationRoomBean2.getViewType(), notificationRoomBean2.getPackageName(), notificationRoomBean2.getAppName(), notificationRoomBean2.getIsOpen()));
                }
            }
        }
        return arrayList;
    }

    public final COUICircleProgressBar va() {
        Object value = this.mLoading.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUICircleProgressBar) value;
    }

    @Nullable
    /* renamed from: wa, reason: from getter */
    public final String getMMac() {
        return this.mMac;
    }

    public final RecyclerView xa() {
        Object value = this.mRecycler.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final COUIToolbar ya() {
        Object value = this.mToolBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIToolbar) value;
    }
}
