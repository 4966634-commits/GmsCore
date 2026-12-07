package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0014B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;", "", "", "appName", "packageName", "providerName", "Landroid/graphics/drawable/Drawable;", "providerIcon", "providerComponentName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "e", "d", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ComplicationProviderAppImpl {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProviderApp;", "providerApp", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProvider;", "provider", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProviderApp;Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationProvider;)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ComplicationProviderAppImpl a(@NotNull ComplicationProviderApp providerApp, @NotNull ComplicationProvider provider) {
            Intrinsics.checkNotNullParameter(providerApp, "providerApp");
            Intrinsics.checkNotNullParameter(provider, "provider");
            return new ComplicationProviderAppImpl(providerApp.getName(), providerApp.getPackageName(), provider.getName(), provider.getIcon(), provider.getComponentName());
        }

        public Companion() {
        }
    }

    public ComplicationProviderAppImpl() {
        this(null, null, null, null, null, 31, null);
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
        if (!(other instanceof ComplicationProviderAppImpl)) {
            return false;
        }
        ComplicationProviderAppImpl complicationProviderAppImpl = (ComplicationProviderAppImpl) other;
        return Intrinsics.areEqual(this.appName, complicationProviderAppImpl.appName) && Intrinsics.areEqual(this.packageName, complicationProviderAppImpl.packageName) && Intrinsics.areEqual(this.providerName, complicationProviderAppImpl.providerName) && Intrinsics.areEqual(this.providerIcon, complicationProviderAppImpl.providerIcon) && Intrinsics.areEqual(this.providerComponentName, complicationProviderAppImpl.providerComponentName);
    }

    public int hashCode() {
        int iHashCode = ((((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.providerName.hashCode()) * 31;
        Drawable drawable = this.providerIcon;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.providerComponentName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComplicationProviderAppImpl(appName=" + this.appName + ", packageName=" + this.packageName + ", providerName=" + this.providerName + ", providerIcon=" + this.providerIcon + ", providerComponentName=" + this.providerComponentName + ")";
    }

    public ComplicationProviderAppImpl(@NotNull String appName, @NotNull String packageName, @NotNull String providerName, @Nullable Drawable drawable, @NotNull String providerComponentName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(providerComponentName, "providerComponentName");
        this.appName = appName;
        this.packageName = packageName;
        this.providerName = providerName;
        this.providerIcon = drawable;
        this.providerComponentName = providerComponentName;
    }

    public /* synthetic */ ComplicationProviderAppImpl(String str, String str2, String str3, Drawable drawable, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : drawable, (i & 16) != 0 ? "" : str4);
    }
}
