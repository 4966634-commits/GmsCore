package com.heytap.health.watch.notification.impl.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.INotificationDataCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter;
import com.heytap.health.watch.notification.impl.ui.a;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l1d;
import com.oplus.aiunit.vision.pwc;
import com.oplus.aiunit.vision.uv5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004/012B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00150&j\b\u0012\u0004\u0012\u00020\u0015`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00063"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/oplus/aiunit/vision/pwc;", "ability", "<init>", "(Lcom/oplus/aiunit/vision/pwc;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "dataList", "z", "(Ljava/util/List;)V", "getItemViewType", "(I)I", "y", "()V", "item", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "couiSwitch", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;ILcom/coui/appcompat/couiswitch/COUISwitch;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/pwc;", "x", "()Lcom/oplus/aiunit/vision/pwc;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "data", "k", "I", "currentJumpPosition", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "AppViewHolder", "SwitchViewHolder", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationSyncAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final pwc ability;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Item> data;

    /* renamed from: k, reason: from kotlin metadata */
    public int currentJumpPosition;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$AppViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "icon", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "Lcom/coui/appcompat/couiswitch/COUISwitch;", "k", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "G", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "couiSwitch", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AppViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ImageView icon;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final COUISwitch couiSwitch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.icon = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.app_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.near_switch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            COUISwitch cOUISwitch = (COUISwitch) viewFindViewById3;
            this.couiSwitch = cOUISwitch;
            cOUISwitch.setLoadingStyle(true);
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
        public final TextView getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$SwitchViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "j", "G", DataCollection.CONTENT, "Lcom/coui/appcompat/couiswitch/COUISwitch;", "k", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "H", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "couiSwitch", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SwitchViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView content;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final COUISwitch couiSwitch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SwitchViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById2;
            this.content = textView;
            View viewFindViewById3 = itemView.findViewById(R$id.near_switch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            COUISwitch cOUISwitch = (COUISwitch) viewFindViewById3;
            this.couiSwitch = cOUISwitch;
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            cOUISwitch.setLoadingStyle(true);
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final COUISwitch getCouiSwitch() {
            return this.couiSwitch;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\r\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010 \u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\fR\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "", "", "itemType", "", "packageName", "appName", "", "switchStatus", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "setItemType", "(I)V", "b", "Ljava/lang/String;", "d", "Z", "e", "()Z", "g", "(Z)V", "f", DBHealthReviewPlan.TITLE, "", "()Ljava/lang/CharSequence;", DataCollection.CONTENT, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter$b, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int itemType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String packageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String appName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public boolean switchStatus;

        public Item(int i, @NotNull String packageName, @Nullable String str, boolean z) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.itemType = i;
            this.packageName = packageName;
            this.appName = str;
            this.switchStatus = z;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @NotNull
        public final CharSequence b() {
            String string = "";
            if (this.itemType <= 0) {
                String str = this.appName;
                return str == null ? "" : str;
            }
            String str2 = this.packageName;
            switch (str2.hashCode()) {
                case -946668966:
                    if (str2.equals("wrist_off_push")) {
                        string = jf8.a().getString(R$string.settings_sync_notification_no_push_wrist_off_message);
                        break;
                    }
                    break;
                case -730694534:
                    if (str2.equals("main_switch")) {
                        string = jf8.a().getString(R$string.settings_notification_guide_msg);
                        break;
                    }
                    break;
                case 848062631:
                    if (str2.equals("screen_on_push")) {
                        string = jf8.a().getString(R$string.settings_sync_notification_no_push_screen_on_message);
                        break;
                    }
                    break;
                case 991960676:
                    if (str2.equals("light_up")) {
                        string = jf8.a().getString(R$string.settings_light_up_tips);
                        break;
                    }
                    break;
            }
            Intrinsics.checkNotNull(string);
            return string;
        }

        /* renamed from: c, reason: from getter */
        public final int getItemType() {
            return this.itemType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getSwitchStatus() {
            return this.switchStatus;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.itemType == item.itemType && Intrinsics.areEqual(this.packageName, item.packageName) && Intrinsics.areEqual(this.appName, item.appName) && this.switchStatus == item.switchStatus;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @NotNull
        public final String f() {
            if (this.itemType <= 0) {
                String str = this.appName;
                return str == null ? "" : str;
            }
            String str2 = this.packageName;
            switch (str2.hashCode()) {
                case -946668966:
                    if (str2.equals("wrist_off_push")) {
                        String string = jf8.a().getString(R$string.settings_sync_notification_no_push_wrist_off_title);
                        Intrinsics.checkNotNull(string);
                        return string;
                    }
                    return "";
                case -730694534:
                    if (str2.equals("main_switch")) {
                        String string2 = jf8.a().getString(com.heytap.health.watch.notification.R$string.settings_sync_notification);
                        Intrinsics.checkNotNull(string2);
                        return string2;
                    }
                    return "";
                case 848062631:
                    if (str2.equals("screen_on_push")) {
                        String string3 = jf8.a().getString(R$string.settings_sync_notification_no_push_screen_on_title);
                        Intrinsics.checkNotNull(string3);
                        return string3;
                    }
                    return "";
                case 991960676:
                    if (str2.equals("light_up")) {
                        String string4 = jf8.a().getString(R$string.settings_light_up);
                        Intrinsics.checkNotNull(string4);
                        return string4;
                    }
                    return "";
                default:
                    return "";
            }
        }

        public final void g(boolean z) {
            this.switchStatus = z;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.itemType) * 31) + this.packageName.hashCode()) * 31;
            String str = this.appName;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.switchStatus);
        }

        @NotNull
        public String toString() {
            return "Item(itemType=" + this.itemType + ", packageName=" + this.packageName + ", appName=" + this.appName + ", switchStatus=" + this.switchStatus + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$c", "Lcom/heytap/health/watch/notification/impl/ui/a$a;", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a.InterfaceC0417a {
        public final /* synthetic */ RecyclerView.ViewHolder a;

        public c(RecyclerView.ViewHolder viewHolder) {
            this.a = viewHolder;
        }

        public static final void c(RecyclerView.ViewHolder viewHolder, Drawable drawable) {
            ((AppViewHolder) viewHolder).getIcon().setImageDrawable(drawable);
        }

        @Override // com.heytap.health.watch.notification.impl.ui.a.InterfaceC0417a
        public void a(final Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            final RecyclerView.ViewHolder viewHolder = this.a;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.m0d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationSyncAdapter.c.c(viewHolder, drawable);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J/\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$onBindViewHolder$2", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "", "result", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;", "bean", "Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$AppViewHolder;", "holder", "switchStatus", "e", "(ZLcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$b;Lcom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$AppViewHolder;Z)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter$onBindViewHolder$2, reason: invalid class name */
    public static final class AnonymousClass2 implements COUISwitch.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ RecyclerView.ViewHolder c;
        public final /* synthetic */ Context d;

        public AnonymousClass2(int i, RecyclerView.ViewHolder viewHolder, Context context) {
            this.b = i;
            this.c = viewHolder;
            this.d = context;
        }

        public static final void f(AppViewHolder appViewHolder) throws Resources.NotFoundException {
            appViewHolder.getCouiSwitch().H();
            appViewHolder.getCouiSwitch().toggle();
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            f2b.o("NTF_SyncAdapter", "onStartLoading: ");
            Object obj = NotificationSyncAdapter.this.data.get(this.b);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final Item item = (Item) obj;
            final boolean switchStatus = item.getSwitchStatus();
            final RecyclerView.ViewHolder viewHolder = this.c;
            final NotificationSyncAdapter notificationSyncAdapter = NotificationSyncAdapter.this;
            com.heytap.health.watch.notification.c.a.f(item.getPackageName(), !switchStatus, new INotificationBooleanCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter$onBindViewHolder$2$onStartLoading$1
                @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
                public void onResult(boolean result) {
                    this.this$0.e(result, item, (NotificationSyncAdapter.AppViewHolder) viewHolder, switchStatus);
                    Object ability = notificationSyncAdapter.getAbility();
                    if (ability instanceof uv5) {
                        if (((uv5) ability).B4()) {
                            l1d.a.n(item.getPackageName(), !switchStatus);
                        }
                    } else {
                        throw new RuntimeException(ability + " not is " + uv5.class.getCanonicalName());
                    }
                }
            });
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
            f2b.o("NTF_SyncAdapter", "onStopLoading: ");
        }

        public final void e(boolean result, Item bean, final AppViewHolder holder, boolean switchStatus) {
            if (result) {
                NotificationSyncAdapter.this.A(bean, holder.getAdapterPosition(), holder.getCouiSwitch());
                return;
            }
            f2b.v("NTF_SyncAdapter", "onResult: set switch fail");
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n0d
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    NotificationSyncAdapter.AnonymousClass2.f(holder);
                }
            });
            if (switchStatus) {
                iin.e(this.d.getString(R$string.settings_sync_notification_disable_fail));
            } else {
                iin.e(this.d.getString(R$string.settings_sync_notification_enable_fail));
            }
        }
    }

    public NotificationSyncAdapter(@NotNull pwc ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.ability = ability;
        this.data = new ArrayList<>();
    }

    public static final void B(Item item, COUISwitch cOUISwitch, int i, NotificationSyncAdapter notificationSyncAdapter) {
        item.g(!item.getSwitchStatus());
        cOUISwitch.H();
        if (i == 0) {
            notificationSyncAdapter.notifyDataSetChanged();
        } else {
            notificationSyncAdapter.notifyItemChanged(i);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void A(final Item item, final int position, final COUISwitch couiSwitch) {
        f2b.o("NTF_SyncAdapter", "toggle: " + position + Consistents.SPLIT_DOS + item.getPackageName() + ", old status=" + item.getSwitchStatus());
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l0d
            @Override // java.lang.Runnable
            public final void run() {
                NotificationSyncAdapter.B(item, couiSwitch, position, this);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Iterator<Item> it = this.data.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Item next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Item item = next;
            if (item.getItemType() == 1000 && !item.getSwitchStatus()) {
                return 1;
            }
        }
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int itemType = this.data.get(position).getItemType();
        if (itemType == 0) {
            return 0;
        }
        int i = 950;
        if (itemType != 950) {
            i = 960;
            if (itemType != 960) {
                i = 995;
                if (itemType != 995) {
                    return 1;
                }
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int adapterPosition = holder.getAdapterPosition();
        Item item = this.data.get(adapterPosition);
        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
        Item item2 = item;
        final Context contextA = jf8.a();
        if (getItemViewType(adapterPosition) == 0) {
            AppViewHolder appViewHolder = (AppViewHolder) holder;
            a.a.c(item2.getPackageName(), new c(holder));
            appViewHolder.getTitle().setText(item2.f());
            appViewHolder.getCouiSwitch().setChecked(item2.getSwitchStatus());
            appViewHolder.getCouiSwitch().setOnLoadingStateChangedListener(new AnonymousClass2(adapterPosition, holder, contextA));
            return;
        }
        SwitchViewHolder switchViewHolder = (SwitchViewHolder) holder;
        if (item2.getItemType() == 1000) {
            switchViewHolder.getTitle().setTypeface(Typeface.defaultFromStyle(1));
        } else {
            switchViewHolder.getTitle().setTypeface(Typeface.defaultFromStyle(0));
        }
        switchViewHolder.getTitle().setText(item2.f());
        switchViewHolder.getContent().setText(item2.b());
        switchViewHolder.getCouiSwitch().setChecked(item2.getSwitchStatus());
        switchViewHolder.getCouiSwitch().setOnLoadingStateChangedListener(new COUISwitch.d() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter.onBindViewHolder.3
            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void a() {
                f2b.o("NTF_SyncAdapter", "onStartLoading: ");
                Object obj = NotificationSyncAdapter.this.data.get(((SwitchViewHolder) holder).getAdapterPosition());
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                Item item3 = (Item) obj;
                com.heytap.health.watch.notification.c.a.f(item3.getPackageName(), !item3.getSwitchStatus(), new NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1(NotificationSyncAdapter.this, item3, holder, contextA));
            }

            @Override // com.coui.appcompat.couiswitch.COUISwitch.d
            public void b() {
                f2b.o("NTF_SyncAdapter", "onStopLoading: ");
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.notificaion_sync_adaper_app, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new AppViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.notificaion_sync_adaper_switch, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new SwitchViewHolder(viewInflate2);
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final pwc getAbility() {
        return this.ability;
    }

    public final void y() {
        f2b.o("NTF_SyncAdapter", "notifyJumpChange: position " + this.currentJumpPosition);
        int i = this.currentJumpPosition;
        if (i > 0) {
            Item item = this.data.get(i);
            Intrinsics.checkNotNullExpressionValue(item, "get(...)");
            final Item item2 = item;
            int itemType = item2.getItemType();
            com.heytap.health.watch.notification.c.a.d(itemType != 950 ? itemType != 960 ? "cloud_msg" : "breeno" : "flashback", new INotificationDataCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter$notifyJumpChange$1
                @Override // com.heytap.health.watch.notification.INotificationDataCallback
                public void onResult(List<NotificationRoomBean> list) {
                    NotificationRoomBean notificationRoomBean;
                    if (list == null || (notificationRoomBean = list.get(0)) == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(new CoroutineName("NTF_SyncAdapter").plus(Dispatchers.getMain())), null, null, new NotificationSyncAdapter$notifyJumpChange$1$onResult$1$1(item2, notificationRoomBean, this, null), 3, null);
                }
            });
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void z(@NotNull List<Item> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.data.clear();
        this.data.addAll(dataList);
        notifyDataSetChanged();
    }
}
