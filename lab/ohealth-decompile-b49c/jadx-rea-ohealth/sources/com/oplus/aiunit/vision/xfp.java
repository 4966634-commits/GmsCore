package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.heytap.webview.extension.activity.WebExtActivity;
import com.heytap.webview.extension.fragment.WebExtFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0012\b\u0002\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b \u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\fH\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010$R \u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010'\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010)R \u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010%¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/xfp;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "e", "(Landroid/net/Uri;)Lcom/oplus/aiunit/vision/xfp;", "", "styleName", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/xfp;", "Ljava/lang/Class;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragmentClass", "Landroidx/fragment/app/FragmentActivity;", "activityClass", "c", "(Ljava/lang/Class;Ljava/lang/Class;)Lcom/oplus/aiunit/vision/xfp;", "Landroid/os/Bundle;", "bundle", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Bundle;)Lcom/oplus/aiunit/vision/xfp;", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)Z", "Lcom/heytap/webview/extension/activity/WebExtActivity;", "actCls", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Ljava/lang/Class;)Z", "g", "", "b", "(Landroid/content/Context;Ljava/lang/Class;)V", "Landroid/net/Uri;", "Ljava/lang/Class;", "Landroid/os/Bundle;", "extBundle", "", "I", CityBean.FLAG, "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xfp {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Uri uri;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Class<? extends WebExtFragment> fragmentClass;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Bundle extBundle = new Bundle();

    /* renamed from: d, reason: from kotlin metadata */
    public int flag;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Class<? extends FragmentActivity> activityClass;

    @NotNull
    public final xfp a(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.extBundle.putAll(bundle);
        return this;
    }

    public final void b(Context context, Class<? extends FragmentActivity> activityClass) {
        Intent intentAddFlags = new Intent(context, activityClass).putExtra("$webext_uri", this.uri).putExtra("$webext_fragment", this.fragmentClass).putExtra("$webext_ext_bundle", this.extBundle).addFlags(this.flag);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "Intent(context, activity…          .addFlags(flag)");
        context.startActivity(intentAddFlags);
    }

    @NotNull
    public final xfp c(@NotNull Class<? extends WebExtFragment> fragmentClass, @NotNull Class<? extends FragmentActivity> activityClass) {
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        this.activityClass = activityClass;
        this.fragmentClass = fragmentClass;
        return this;
    }

    @NotNull
    public final xfp d(@NotNull String styleName) {
        Intrinsics.checkNotNullParameter(styleName, "styleName");
        this.fragmentClass = q68.a.b(styleName);
        return this;
    }

    @NotNull
    public final xfp e(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        return this;
    }

    public final boolean f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = this.uri;
        if (uri != null) {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                context.startActivity(intent);
                return true;
            }
        }
        return false;
    }

    public final boolean g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return h(context, null);
    }

    public final boolean h(@NotNull Context context, @Nullable Class<? extends WebExtActivity> actCls) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = this.uri;
        if (uri != null) {
            Class<? extends WebExtFragment> clsA = this.fragmentClass;
            if (clsA == null) {
                clsA = q68.a.a();
            }
            Class<? extends WebExtFragment> cls = clsA;
            Class<? extends FragmentActivity> clsC = this.activityClass;
            if (clsC == null && (clsC = q68.a.c(cls)) == null) {
                clsC = WebExtActivity.class;
            }
            Class<? extends FragmentActivity> cls2 = actCls == null ? clsC : actCls;
            if (!wfp.a.d().a(context, new RouterData(uri, cls, cls2, this.extBundle, this.flag))) {
                b(context, cls2);
                return true;
            }
        }
        return false;
    }
}
