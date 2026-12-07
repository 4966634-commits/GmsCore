package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.webview.extension.fragment.WebExtFragment;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/lsl;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragment", "", "d", "(Lcom/heytap/webview/extension/fragment/WebExtFragment;)V", "e", "f", "()Lcom/heytap/webview/extension/fragment/WebExtFragment;", "", "b", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "webViewSaveState", "c", "(Landroid/os/Bundle;Z)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/FragmentManager;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class lsl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FragmentActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FragmentManager fragmentManager;

    public lsl(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
        this.fragmentManager = supportFragmentManager;
    }

    public final String a() {
        return String.valueOf(SystemClock.uptimeMillis());
    }

    public final boolean b() {
        WebExtFragment webExtFragmentF = f();
        if (webExtFragmentF != null) {
            return webExtFragmentF.goBack();
        }
        return false;
    }

    public final void c(@Nullable Bundle savedInstanceState, boolean webViewSaveState) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Serializable serializableExtra = this.activity.getIntent().getSerializableExtra("$webext_fragment");
        Class cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
        Uri uri = (Uri) this.activity.getIntent().getParcelableExtra("$webext_uri");
        if (uri == null) {
            uri = Uri.parse("");
        }
        if (savedInstanceState != null || cls == null) {
            return;
        }
        WebExtFragment.a aVar = new WebExtFragment.a();
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        WebExtFragment webExtFragmentB = aVar.c(uri).a(this.activity.getIntent().getBundleExtra("$webext_ext_bundle")).b(this.activity, cls);
        if (!webViewSaveState) {
            webExtFragmentB.setWebViewSaveInstanceState(false);
        }
        this.fragmentManager.beginTransaction().add(com.heytap.webview.extension.R$id.webext_activity_decor, webExtFragmentB, "@webext_root_tag").commitAllowingStateLoss();
    }

    public final void d(@NotNull WebExtFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Intrinsics.areEqual(fragment.getTag(), "@webext_root_tag")) {
            this.activity.finish();
        } else {
            this.fragmentManager.popBackStackImmediate();
        }
    }

    public final void e(@NotNull WebExtFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String strA = a();
        this.fragmentManager.beginTransaction().add(com.heytap.webview.extension.R$id.webext_activity_decor, fragment, strA).addToBackStack(strA).commitAllowingStateLoss();
    }

    @Nullable
    public final WebExtFragment f() {
        String name;
        int backStackEntryCount = this.fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount <= 0) {
            return (WebExtFragment) this.fragmentManager.findFragmentByTag("@webext_root_tag");
        }
        FragmentManager.BackStackEntry backStackEntryAt = this.fragmentManager.getBackStackEntryAt(backStackEntryCount - 1);
        if (backStackEntryAt == null || (name = backStackEntryAt.getName()) == null) {
            return null;
        }
        return (WebExtFragment) this.fragmentManager.findFragmentByTag(name);
    }
}
