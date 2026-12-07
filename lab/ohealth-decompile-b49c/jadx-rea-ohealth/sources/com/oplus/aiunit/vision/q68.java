package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.Window;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.webview.extension.activity.DefaultStyleFragment;
import com.heytap.webview.extension.activity.StyleRegister;
import com.heytap.webview.extension.fragment.WebExtFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/q68;", "", "<init>", "()V", "Ljava/lang/Class;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "fragmentClass", "Landroidx/fragment/app/FragmentActivity;", "c", "(Ljava/lang/Class;)Ljava/lang/Class;", "", "style", "b", "(Ljava/lang/String;)Ljava/lang/Class;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Class;", "Landroid/content/Context;", "context", "", "attrRes", "Landroid/graphics/drawable/Drawable;", "d", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroid/app/Activity;", "activity", "", "dark", "", "e", "(Landroid/app/Activity;Z)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class q68 {

    @NotNull
    public static final q68 a = new q68();

    @NotNull
    public final Class<? extends WebExtFragment> a() {
        Class<? extends WebExtFragment> fragment$lib_webext_release = StyleRegister.INSTANCE.getFragment$lib_webext_release("default");
        return fragment$lib_webext_release == null ? DefaultStyleFragment.class : fragment$lib_webext_release;
    }

    @Nullable
    public final Class<? extends WebExtFragment> b(@NotNull String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return StyleRegister.INSTANCE.getFragment$lib_webext_release(style);
    }

    @Nullable
    public final Class<? extends FragmentActivity> c(@NotNull Class<? extends WebExtFragment> fragmentClass) {
        Class<? extends FragmentActivity> clsActivity;
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        zql zqlVar = (zql) fragmentClass.getAnnotation(zql.class);
        if (zqlVar == null || (clsActivity = zqlVar.activity()) == null || !FragmentActivity.class.isAssignableFrom(clsActivity)) {
            return null;
        }
        return clsActivity;
    }

    @Nullable
    public final Drawable d(@Nullable Context context, int attrRes) {
        int i;
        Drawable drawable = null;
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{attrRes});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttributes(attrs)");
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(0);
            if (typedValuePeekValue != null) {
                Intrinsics.checkNotNullExpressionValue(typedValuePeekValue, "peekValue(0)");
                if (typedValuePeekValue.type != 2 && (i = typedValuePeekValue.resourceId) != 0) {
                    drawable = AppCompatResources.getDrawable(context, i);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return drawable;
    }

    @TargetApi(23)
    public final void e(@Nullable Activity activity, boolean dark) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        if (dark) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
        } else {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-8193));
        }
    }
}
