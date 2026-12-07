package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.heytap.webview.extension.fragment.WebExtFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u0018\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b \u0010\u0013¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/a7h;", "", "Landroid/net/Uri;", "uri", "Ljava/lang/Class;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragment", "Landroidx/fragment/app/FragmentActivity;", "activity", "Landroid/os/Bundle;", "extBundle", "", CityBean.FLAG, "<init>", "(Landroid/net/Uri;Ljava/lang/Class;Ljava/lang/Class;Landroid/os/Bundle;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "b", "Ljava/lang/Class;", "d", "()Ljava/lang/Class;", "c", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "I", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.a7h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RouterData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Class<? extends WebExtFragment> fragment;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Class<? extends FragmentActivity> activity;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bundle extBundle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int flag;

    public RouterData(@NotNull Uri uri, @NotNull Class<? extends WebExtFragment> fragment, @NotNull Class<? extends FragmentActivity> activity, @NotNull Bundle extBundle, int i) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extBundle, "extBundle");
        this.uri = uri;
        this.fragment = fragment;
        this.activity = activity;
        this.extBundle = extBundle;
        this.flag = i;
    }

    @NotNull
    public final Class<? extends FragmentActivity> a() {
        return this.activity;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Bundle getExtBundle() {
        return this.extBundle;
    }

    /* renamed from: c, reason: from getter */
    public final int getFlag() {
        return this.flag;
    }

    @NotNull
    public final Class<? extends WebExtFragment> d() {
        return this.fragment;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouterData)) {
            return false;
        }
        RouterData routerData = (RouterData) other;
        return Intrinsics.areEqual(this.uri, routerData.uri) && Intrinsics.areEqual(this.fragment, routerData.fragment) && Intrinsics.areEqual(this.activity, routerData.activity) && Intrinsics.areEqual(this.extBundle, routerData.extBundle) && this.flag == routerData.flag;
    }

    public int hashCode() {
        return (((((((this.uri.hashCode() * 31) + this.fragment.hashCode()) * 31) + this.activity.hashCode()) * 31) + this.extBundle.hashCode()) * 31) + Integer.hashCode(this.flag);
    }

    @NotNull
    public String toString() {
        return "RouterData(uri=" + this.uri + ", fragment=" + this.fragment + ", activity=" + this.activity + ", extBundle=" + this.extBundle + ", flag=" + this.flag + ')';
    }
}
