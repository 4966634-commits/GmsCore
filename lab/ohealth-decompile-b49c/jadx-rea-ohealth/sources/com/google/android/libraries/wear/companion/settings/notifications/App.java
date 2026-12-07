package com.google.android.libraries.wear.companion.settings.notifications;

import android.graphics.drawable.Drawable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003JI\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u00020\f8G¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\f8F¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019¨\u0006+"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/App;", "", "name", "", "packageName", "icon", "Landroid/graphics/drawable/Drawable;", "type", "Lcom/google/android/libraries/wear/companion/settings/notifications/AppType;", "optimizedIcon", "Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "permissionType", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationPermissionStateType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/google/android/libraries/wear/companion/settings/notifications/AppType;Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationPermissionStateType;)V", "getName", "()Ljava/lang/String;", "getPackageName", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getType", "()Lcom/google/android/libraries/wear/companion/settings/notifications/AppType;", "getOptimizedIcon", "()Lcom/google/android/libraries/wear/companion/common/images/RecyclableDrawable;", "getPermissionType", "()Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationPermissionStateType;", "defaultNotificationPermission", "getDefaultNotificationPermission$annotations", "()V", "getDefaultNotificationPermission", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class App {

    /* renamed from: zza, reason: from toString */
    private final String name;

    /* renamed from: zzb, reason: from toString */
    private final String packageName;

    /* renamed from: zzc, reason: from toString */
    private final Drawable icon;

    /* renamed from: zzd, reason: from toString */
    private final AppType type;

    /* renamed from: zze, reason: from toString */
    private final RecyclableDrawable optimizedIcon;

    /* renamed from: zzf, reason: from toString */
    private final NotificationPermissionStateType permissionType;

    public App(String name, String packageName, Drawable drawable, AppType type, RecyclableDrawable recyclableDrawable, NotificationPermissionStateType permissionType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        this.name = name;
        this.packageName = packageName;
        this.icon = drawable;
        this.type = type;
        this.optimizedIcon = recyclableDrawable;
        this.permissionType = permissionType;
    }

    public static /* synthetic */ App copy$default(App app, String str, String str2, Drawable drawable, AppType appType, RecyclableDrawable recyclableDrawable, NotificationPermissionStateType notificationPermissionStateType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = app.name;
        }
        if ((i & 2) != 0) {
            str2 = app.packageName;
        }
        if ((i & 4) != 0) {
            drawable = app.icon;
        }
        if ((i & 8) != 0) {
            appType = app.type;
        }
        if ((i & 16) != 0) {
            recyclableDrawable = app.optimizedIcon;
        }
        if ((i & 32) != 0) {
            notificationPermissionStateType = app.permissionType;
        }
        RecyclableDrawable recyclableDrawable2 = recyclableDrawable;
        NotificationPermissionStateType notificationPermissionStateType2 = notificationPermissionStateType;
        return app.copy(str, str2, drawable, appType, recyclableDrawable2, notificationPermissionStateType2);
    }

    public static /* synthetic */ void getDefaultNotificationPermission$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component3, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final AppType getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final RecyclableDrawable getOptimizedIcon() {
        return this.optimizedIcon;
    }

    /* renamed from: component6, reason: from getter */
    public final NotificationPermissionStateType getPermissionType() {
        return this.permissionType;
    }

    public final App copy(String name, String packageName, Drawable icon, AppType type, RecyclableDrawable optimizedIcon, NotificationPermissionStateType permissionType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        return new App(name, packageName, icon, type, optimizedIcon, permissionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof App)) {
            return false;
        }
        App app = (App) other;
        return Intrinsics.areEqual(this.name, app.name) && Intrinsics.areEqual(this.packageName, app.packageName) && Intrinsics.areEqual(this.icon, app.icon) && this.type == app.type && Intrinsics.areEqual(this.optimizedIcon, app.optimizedIcon) && this.permissionType == app.permissionType;
    }

    public final NotificationPermissionStateType getDefaultNotificationPermission() {
        return this.permissionType;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final RecyclableDrawable getOptimizedIcon() {
        return this.optimizedIcon;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Deprecated(message = "Field renamed to defaultNotificationPermission", replaceWith = @ReplaceWith(expression = "defaultNotificationPermission", imports = {}))
    public final NotificationPermissionStateType getPermissionType() {
        return this.permissionType;
    }

    public final AppType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.name.hashCode() * 31) + this.packageName.hashCode();
        Drawable drawable = this.icon;
        int iHashCode2 = ((((iHashCode * 31) + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.type.hashCode()) * 31;
        RecyclableDrawable recyclableDrawable = this.optimizedIcon;
        return ((iHashCode2 + (recyclableDrawable != null ? recyclableDrawable.hashCode() : 0)) * 31) + this.permissionType.hashCode();
    }

    public String toString() {
        String str = this.name;
        int length = String.valueOf(str).length();
        String str2 = this.packageName;
        int length2 = String.valueOf(str2).length();
        Drawable drawable = this.icon;
        int length3 = String.valueOf(drawable).length();
        AppType appType = this.type;
        int length4 = String.valueOf(appType).length();
        RecyclableDrawable recyclableDrawable = this.optimizedIcon;
        int length5 = String.valueOf(recyclableDrawable).length();
        NotificationPermissionStateType notificationPermissionStateType = this.permissionType;
        StringBuilder sb = new StringBuilder(length + 23 + length2 + 7 + length3 + 7 + length4 + 16 + length5 + 17 + String.valueOf(notificationPermissionStateType).length() + 1);
        sb.append("App(name=");
        sb.append(str);
        sb.append(", packageName=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", type=");
        sb.append(appType);
        sb.append(", optimizedIcon=");
        sb.append(recyclableDrawable);
        sb.append(", permissionType=");
        sb.append(notificationPermissionStateType);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ App(String str, String str2, Drawable drawable, AppType appType, RecyclableDrawable recyclableDrawable, NotificationPermissionStateType notificationPermissionStateType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, drawable, appType, (i & 16) != 0 ? null : recyclableDrawable, (i & 32) != 0 ? NotificationPermissionStateType.UNKNOWN : notificationPermissionStateType);
    }
}
