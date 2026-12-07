package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001\u0019Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010$\"\u0004\b&\u0010'R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b(\u0010$R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\"\u001a\u0004\b%\u0010$\"\u0004\b)\u0010'R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010$¨\u0006+"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "", "", "appName", "packageName", "providerName", "Landroid/graphics/drawable/Drawable;", "providerIcon", "providerComponentName", "", "isSelf", "isCurrent", "isGroup", "isExpand", "isTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;ZZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "e", "d", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "f", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "g", "k", "(Z)V", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "j", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProviderApp {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String providerName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Drawable providerIcon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String providerComponentName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isSelf;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean isCurrent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isGroup;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public boolean isExpand;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isTitle;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b$a;", "", "<init>", "()V", "", "appName", "", "isSelf", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "c", "(Ljava/lang/String;Z)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "packageName", "d", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;", "providerAppImpl", "isCurrent", "b", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;ZZ)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(ComplicationProviderAppImpl providerAppImpl) {
            hnp.d("WidgetListView", "complication: " + providerAppImpl);
            if (providerAppImpl.getProviderIcon() == null) {
                hnp.b("WidgetListView", "providerIcon is null!");
            } else if (providerAppImpl.getProviderIcon().getIntrinsicWidth() <= 0 || providerAppImpl.getProviderIcon().getIntrinsicHeight() <= 0) {
                hnp.b("WidgetsListAdapter", "providerIcon is zero");
            }
        }

        @NotNull
        public final ProviderApp b(@NotNull ComplicationProviderAppImpl providerAppImpl, boolean isSelf, boolean isCurrent) {
            Intrinsics.checkNotNullParameter(providerAppImpl, "providerAppImpl");
            a(providerAppImpl);
            return new ProviderApp(providerAppImpl.getAppName(), providerAppImpl.getPackageName(), providerAppImpl.getProviderName(), providerAppImpl.getProviderIcon(), providerAppImpl.getProviderComponentName(), isSelf, isCurrent, false, false, false, 896, null);
        }

        @NotNull
        public final ProviderApp c(@NotNull String appName, boolean isSelf) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            return new ProviderApp(appName, null, null, null, null, isSelf, false, true, false, false, 862, null);
        }

        @NotNull
        public final ProviderApp d(@NotNull String appName, @NotNull String packageName) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new ProviderApp(appName, packageName, null, null, null, false, false, false, false, true, 508, null);
        }

        public Companion() {
        }
    }

    public ProviderApp() {
        this(null, null, null, null, null, false, false, false, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getProviderComponentName() {
        return this.providerComponentName;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Drawable getProviderIcon() {
        return this.providerIcon;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderApp)) {
            return false;
        }
        ProviderApp providerApp = (ProviderApp) other;
        return Intrinsics.areEqual(this.appName, providerApp.appName) && Intrinsics.areEqual(this.packageName, providerApp.packageName) && Intrinsics.areEqual(this.providerName, providerApp.providerName) && Intrinsics.areEqual(this.providerIcon, providerApp.providerIcon) && Intrinsics.areEqual(this.providerComponentName, providerApp.providerComponentName) && this.isSelf == providerApp.isSelf && this.isCurrent == providerApp.isCurrent && this.isGroup == providerApp.isGroup && this.isExpand == providerApp.isExpand && this.isTitle == providerApp.isTitle;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsExpand() {
        return this.isExpand;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsGroup() {
        return this.isGroup;
    }

    public int hashCode() {
        int iHashCode = ((((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.providerName.hashCode()) * 31;
        Drawable drawable = this.providerIcon;
        return ((((((((((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.providerComponentName.hashCode()) * 31) + Boolean.hashCode(this.isSelf)) * 31) + Boolean.hashCode(this.isCurrent)) * 31) + Boolean.hashCode(this.isGroup)) * 31) + Boolean.hashCode(this.isExpand)) * 31) + Boolean.hashCode(this.isTitle);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsSelf() {
        return this.isSelf;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsTitle() {
        return this.isTitle;
    }

    public final void k(boolean z) {
        this.isCurrent = z;
    }

    public final void l(boolean z) {
        this.isExpand = z;
    }

    @NotNull
    public String toString() {
        return "ProviderApp(appName=" + this.appName + ", packageName=" + this.packageName + ", providerName=" + this.providerName + ", providerIcon=" + this.providerIcon + ", providerComponentName=" + this.providerComponentName + ", isSelf=" + this.isSelf + ", isCurrent=" + this.isCurrent + ", isGroup=" + this.isGroup + ", isExpand=" + this.isExpand + ", isTitle=" + this.isTitle + ")";
    }

    public ProviderApp(@NotNull String appName, @NotNull String packageName, @NotNull String providerName, @Nullable Drawable drawable, @NotNull String providerComponentName, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerComponentName, "providerComponentName");
        this.appName = appName;
        this.packageName = packageName;
        this.providerName = providerName;
        this.providerIcon = drawable;
        this.providerComponentName = providerComponentName;
        this.isSelf = z;
        this.isCurrent = z2;
        this.isGroup = z3;
        this.isExpand = z4;
        this.isTitle = z5;
    }

    public /* synthetic */ ProviderApp(String str, String str2, String str3, Drawable drawable, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : drawable, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? false : z5);
    }
}
