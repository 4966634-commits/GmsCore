package com.heytap.health.watch.notification.impl.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.progressbar.COUICircleProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.ui.NotificationWuyiAppListActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.l1d;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.v1d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "va", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/google/android/libraries/wear/companion/settings/notifications/App;", zzfjs.zzaA, "", "Da", "(Lcom/google/android/libraries/wear/companion/settings/notifications/App;)Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "mTag", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lkotlin/Lazy;", "Ca", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolBar", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Ba", "()Landroidx/recyclerview/widget/RecyclerView;", "mRecycler", "Lcom/coui/appcompat/progressbar/COUICircleProgressBar;", CmcdData.STREAM_TYPE_LIVE, "Aa", "()Lcom/coui/appcompat/progressbar/COUICircleProgressBar;", "mLoading", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "mSubscribe", "n", "za", "()Z", "mIsWatchList", "AppListAdapter", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationWuyiAppListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationWuyiAppListActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1869#2,2:219\n*S KotlinDebug\n*F\n+ 1 NotificationWuyiAppListActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity\n*L\n101#1:219,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationWuyiAppListActivity extends BaseActivity {

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public StreamDisposable mSubscribe;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String mTag = "NTF_WuyiAppListActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mToolBar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m1d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationWuyiAppListActivity.Ha(this.i);
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRecycler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n1d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationWuyiAppListActivity.Ga(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLoading = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o1d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationWuyiAppListActivity.Fa(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mIsWatchList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p1d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(NotificationWuyiAppListActivity.Ea(this.i));
        }
    });

    private final COUICircleProgressBar Aa() {
        Object value = this.mLoading.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUICircleProgressBar) value;
    }

    private final RecyclerView Ba() {
        Object value = this.mRecycler.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final COUIToolbar Ca() {
        Object value = this.mToolBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIToolbar) value;
    }

    public static final boolean Ea(NotificationWuyiAppListActivity notificationWuyiAppListActivity) {
        return Intrinsics.areEqual("LIST_TYPE_WATCH", oea.h(notificationWuyiAppListActivity.getIntent(), "list_type"));
    }

    public static final COUICircleProgressBar Fa(NotificationWuyiAppListActivity notificationWuyiAppListActivity) {
        return (COUICircleProgressBar) notificationWuyiAppListActivity.findViewById(R$id.loading);
    }

    public static final RecyclerView Ga(NotificationWuyiAppListActivity notificationWuyiAppListActivity) {
        return (RecyclerView) notificationWuyiAppListActivity.findViewById(R$id.recycler);
    }

    public static final COUIToolbar Ha(NotificationWuyiAppListActivity notificationWuyiAppListActivity) {
        return (COUIToolbar) notificationWuyiAppListActivity.findViewById(R$id.lib_base_toolbar);
    }

    private final void va() {
        final NotificationFilteringModel notificationFilteringModelG = l1d.a.g();
        if (notificationFilteringModelG != null) {
            final AppListAdapter appListAdapter = new AppListAdapter(notificationFilteringModelG, this, null, 4, null);
            Ba().setLayoutManager(new LinearLayoutManager(this, 1, false));
            Ba().setAdapter(appListAdapter);
            final ConcurrentHashMap<String, Bitmap> concurrentHashMap = new ConcurrentHashMap<>();
            appListAdapter.u(concurrentHashMap);
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.q1d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationWuyiAppListActivity.wa(this.i, notificationFilteringModelG, concurrentHashMap, appListAdapter);
                }
            });
        }
    }

    public static final void wa(final NotificationWuyiAppListActivity notificationWuyiAppListActivity, NotificationFilteringModel notificationFilteringModel, final ConcurrentHashMap concurrentHashMap, final AppListAdapter appListAdapter) {
        notificationWuyiAppListActivity.mSubscribe = notificationFilteringModel.getAppMuteStates().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.r1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationWuyiAppListActivity.xa(this.i, concurrentHashMap, appListAdapter, (AppMuteStates) obj);
            }
        });
    }

    public static final Unit xa(final NotificationWuyiAppListActivity notificationWuyiAppListActivity, ConcurrentHashMap concurrentHashMap, final AppListAdapter appListAdapter, AppMuteStates status) {
        Drawable icon;
        Intrinsics.checkNotNullParameter(status, "status");
        final ArrayList<AppMuteState> arrayList = new ArrayList();
        f2b.o(notificationWuyiAppListActivity.mTag, "subscribe: receive AppMuteStates: " + status.getAllAppMuteStates().size());
        for (AppMuteState appMuteState : status.getAllAppMuteStates()) {
            App app = appMuteState.getApp();
            if (notificationWuyiAppListActivity.za()) {
                if (app.getType() == AppType.WATCH && notificationWuyiAppListActivity.Da(app)) {
                    arrayList.add(appMuteState);
                }
            } else if (app.getType() != AppType.WATCH && !Intrinsics.areEqual(app.getPackageName(), "com.coloros.alarmclock")) {
                arrayList.add(appMuteState);
            }
        }
        int iA = oth.a(notificationWuyiAppListActivity, 36.0f);
        for (AppMuteState appMuteState2 : arrayList) {
            String packageName = appMuteState2.getApp().getPackageName();
            if (concurrentHashMap.get(packageName) == null && (icon = appMuteState2.getApp().getIcon()) != null) {
                concurrentHashMap.put(packageName, DrawableKt.toBitmap$default(icon, iA, iA, null, 4, null));
            }
        }
        notificationWuyiAppListActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s1d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationWuyiAppListActivity.ya(appListAdapter, arrayList, notificationWuyiAppListActivity);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void ya(AppListAdapter appListAdapter, ArrayList arrayList, NotificationWuyiAppListActivity notificationWuyiAppListActivity) {
        appListAdapter.submitList(arrayList);
        notificationWuyiAppListActivity.Aa().setVisibility(8);
    }

    public final boolean Da(App app) {
        return (StringsKt.startsWith$default(app.getPackageName(), "com.heytap", false, 2, (Object) null) || StringsKt.startsWith$default(app.getPackageName(), "com.opus", false, 2, (Object) null) || StringsKt.startsWith$default(app.getPackageName(), "com.oplus", false, 2, (Object) null)) ? false : true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_notification_app_list_wuyi);
        Ca().setTitle(za() ? getResources().getString(R$string.notification_watch_app_list) : getResources().getString(R$string.notification_phone_app_list));
        initToolbar(Ca(), true);
        va();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        StreamDisposable streamDisposable = this.mSubscribe;
        if (streamDisposable == null || streamDisposable.isDisposed()) {
            return;
        }
        streamDisposable.dispose();
    }

    public final boolean za() {
        return ((Boolean) this.mIsWatchList.getValue()).booleanValue();
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001.B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity$AppListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/google/android/libraries/wear/companion/settings/notifications/AppMuteState;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "notificationModel", "Landroidx/lifecycle/LifecycleOwner;", "activity", "Lcom/heytap/health/watch/notification/impl/ui/NotificationListDiffer;", "diff", "<init>", "(Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;Landroidx/lifecycle/LifecycleOwner;Lcom/heytap/health/watch/notification/impl/ui/NotificationListDiffer;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Landroid/graphics/Bitmap;", "cache", "u", "(Ljava/util/concurrent/ConcurrentHashMap;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "t", "()Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "j", "Landroidx/lifecycle/LifecycleOwner;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/LifecycleOwner;", "k", "Ljava/util/concurrent/ConcurrentHashMap;", "bitmapCache", "AppViewHolder", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AppListAdapter extends ListAdapter<AppMuteState, RecyclerView.ViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final NotificationFilteringModel notificationModel;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final LifecycleOwner activity;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public ConcurrentHashMap<String, Bitmap> bitmapCache;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity$AppListAdapter$AppViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "icon", "j", "I", "iconWork", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "J", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "Lcom/coui/appcompat/couiswitch/COUISwitch;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/couiswitch/COUISwitch;", "G", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "couiSwitch", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AppViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final ImageView icon;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final ImageView iconWork;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final TextView title;

            /* renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final COUISwitch couiSwitch;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AppViewHolder(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.icon);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.icon = (ImageView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.icon_work);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.iconWork = (ImageView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.app_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.title = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.near_switch);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.couiSwitch = (COUISwitch) viewFindViewById4;
            }

            @NotNull
            /* renamed from: G, reason: from getter */
            public final COUISwitch getCouiSwitch() {
                return this.couiSwitch;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final ImageView getIcon() {
                return this.icon;
            }

            @NotNull
            /* renamed from: I, reason: from getter */
            public final ImageView getIconWork() {
                return this.iconWork;
            }

            @NotNull
            /* renamed from: J, reason: from getter */
            public final TextView getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiAppListActivity$AppListAdapter$a", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements COUISwitch.d {
            public final /* synthetic */ RecyclerView.ViewHolder a;
            public final /* synthetic */ AppListAdapter b;
            public final /* synthetic */ AppMuteState c;
            public final /* synthetic */ String d;

            public a(RecyclerView.ViewHolder viewHolder, AppListAdapter appListAdapter, AppMuteState appMuteState, String str) {
                this.a = viewHolder;
                this.b = appListAdapter;
                this.c = appMuteState;
                this.d = str;
            }

            public static final Unit e(String str, RecyclerView.ViewHolder viewHolder, Boolean bool) {
                f2b.o("NTF_SyncAdapter", "onStartLoading: " + str + ", muteAppNotifications=" + bool);
                AppViewHolder appViewHolder = (AppViewHolder) viewHolder;
                appViewHolder.getCouiSwitch().H();
                appViewHolder.getCouiSwitch().setChecked(bool.booleanValue() ^ true);
                return Unit.INSTANCE;
            }

            public static final Unit f(String str, RecyclerView.ViewHolder viewHolder, Boolean bool) {
                f2b.o("NTF_SyncAdapter", "onStartLoading: " + str + ", unMuteAppNotifications=" + bool);
                AppViewHolder appViewHolder = (AppViewHolder) viewHolder;
                appViewHolder.getCouiSwitch().H();
                COUISwitch couiSwitch = appViewHolder.getCouiSwitch();
                Intrinsics.checkNotNull(bool);
                couiSwitch.setChecked(bool.booleanValue());
                return Unit.INSTANCE;
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void a() {
                if (((AppViewHolder) this.a).getCouiSwitch().isChecked()) {
                    LiveData<Boolean> liveData = this.b.getNotificationModel().muteAppNotifications(this.c.getApp()).toLiveData();
                    LifecycleOwner activity = this.b.getActivity();
                    final String str = this.d;
                    final RecyclerView.ViewHolder viewHolder = this.a;
                    liveData.observe(activity, new v1d(new Function1() { // from class: com.oplus.aiunit.vision.t1d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NotificationWuyiAppListActivity.AppListAdapter.a.e(str, viewHolder, (Boolean) obj);
                        }
                    }));
                    return;
                }
                LiveData<Boolean> liveData2 = this.b.getNotificationModel().unmuteAppNotifications(this.c.getApp()).toLiveData();
                LifecycleOwner activity2 = this.b.getActivity();
                final String str2 = this.d;
                final RecyclerView.ViewHolder viewHolder2 = this.a;
                liveData2.observe(activity2, new v1d(new Function1() { // from class: com.oplus.aiunit.vision.u1d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationWuyiAppListActivity.AppListAdapter.a.f(str2, viewHolder2, (Boolean) obj);
                    }
                }));
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void b() {
                f2b.o("NTF_SyncAdapter", "onStopLoading: ");
            }
        }

        public /* synthetic */ AppListAdapter(NotificationFilteringModel notificationFilteringModel, LifecycleOwner lifecycleOwner, NotificationListDiffer notificationListDiffer, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(notificationFilteringModel, lifecycleOwner, (i & 4) != 0 ? new NotificationListDiffer() : notificationListDiffer);
        }

        @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return getCurrentList().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            AppMuteState appMuteState = getCurrentList().get(holder.getAbsoluteAdapterPosition());
            AppViewHolder appViewHolder = (AppViewHolder) holder;
            String packageName = appMuteState.getApp().getPackageName();
            if (appMuteState.getApp().getIcon() != null && this.bitmapCache.containsKey(packageName)) {
                appViewHolder.getIcon().setImageBitmap(this.bitmapCache.get(packageName));
            }
            appViewHolder.getTitle().setText(appMuteState.getApp().getName());
            appViewHolder.getCouiSwitch().setLoadingStyle(true);
            appViewHolder.getCouiSwitch().setChecked(true ^ appMuteState.isMuted());
            appViewHolder.getIconWork().setVisibility(appMuteState.getApp().getType() == AppType.PHONE_WORK_PROFILE ? 0 : 8);
            appViewHolder.getCouiSwitch().setOnLoadingStateChangedListener(new a(holder, this, appMuteState, packageName));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.notificaion_sync_adaper_app, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new AppViewHolder(viewInflate);
        }

        @NotNull
        /* renamed from: s, reason: from getter */
        public final LifecycleOwner getActivity() {
            return this.activity;
        }

        @NotNull
        /* renamed from: t, reason: from getter */
        public final NotificationFilteringModel getNotificationModel() {
            return this.notificationModel;
        }

        public final void u(@NotNull ConcurrentHashMap<String, Bitmap> cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
            this.bitmapCache = cache;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppListAdapter(@NotNull NotificationFilteringModel notificationModel, @NotNull LifecycleOwner activity, @NotNull NotificationListDiffer diff) {
            super(diff);
            Intrinsics.checkNotNullParameter(notificationModel, "notificationModel");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(diff, "diff");
            this.notificationModel = notificationModel;
            this.activity = activity;
            this.bitmapCache = new ConcurrentHashMap<>();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            super.onBindViewHolder(holder, position, payloads);
            if (payloads.isEmpty()) {
                return;
            }
            ((AppViewHolder) holder).getCouiSwitch().setChecked(!getCurrentList().get(holder.getAbsoluteAdapterPosition()).isMuted());
        }
    }
}
