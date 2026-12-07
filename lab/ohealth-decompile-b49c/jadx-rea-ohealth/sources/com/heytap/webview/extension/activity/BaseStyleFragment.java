package com.heytap.webview.extension.activity;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.webview.extension.fragment.WebExtFragment;
import com.oplus.aiunit.vision.q68;
import com.oplus.aiunit.vision.yr9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u001b\u001a\u00020\u00112\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0004@BX\u0084.¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/webview/extension/activity/BaseStyleFragment;", "Lcom/heytap/webview/extension/fragment/WebExtFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", DBHealthReviewPlan.TITLE, "onReceivedTitle", "(Ljava/lang/String;)V", "", "dark", "k0", "(Z)V", "show", "l0", "Ljava/lang/Class;", "Landroidx/fragment/app/FragmentActivity;", "activityClass", "activity", "i0", "(Ljava/lang/Class;Landroidx/fragment/app/FragmentActivity;)Z", "Lcom/oplus/aiunit/vision/yr9;", "<set-?>", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/yr9;", "j0", "()Lcom/oplus/aiunit/vision/yr9;", "fragmentHost", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "getToolbar", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "setToolbar", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "toolbar", "k", "Z", "titleSetByUser", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public class BaseStyleFragment extends WebExtFragment {

    /* renamed from: i, reason: from kotlin metadata */
    public yr9 fragmentHost;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean titleSetByUser;

    public final boolean i0(Class<? extends FragmentActivity> activityClass, FragmentActivity activity) {
        return activityClass == null || activityClass == activity.getClass();
    }

    @NotNull
    public final yr9 j0() {
        yr9 yr9Var = this.fragmentHost;
        if (yr9Var != null) {
            return yr9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragmentHost");
        return null;
    }

    public final void k0(boolean dark) {
        q68.a.e(getActivity(), dark);
    }

    public final void l0(boolean show) {
        if (show) {
            COUIToolbar cOUIToolbar = this.toolbar;
            if (cOUIToolbar == null) {
                return;
            }
            cOUIToolbar.setNavigationIcon(q68.a.d(getActivity(), R.attr.homeAsUpIndicator));
            return;
        }
        COUIToolbar cOUIToolbar2 = this.toolbar;
        if (cOUIToolbar2 == null) {
            return;
        }
        cOUIToolbar2.setNavigationIcon((Drawable) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.fragmentHost = (yr9) context;
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.titleSetByUser = !TextUtils.isEmpty((arguments == null || (string = arguments.getString("DefaultStyle.title")) == null) ? null : StringsKt.trim((CharSequence) string).toString());
    }

    @Override // com.heytap.webview.extension.fragment.WebExtFragment
    public void onReceivedTitle(@Nullable String title) {
        COUIToolbar cOUIToolbar;
        if (this.titleSetByUser || TextUtils.isEmpty(title) || (cOUIToolbar = this.toolbar) == null) {
            return;
        }
        cOUIToolbar.setTitle(title);
    }

    public final void setToolbar(@Nullable COUIToolbar cOUIToolbar) {
        this.toolbar = cOUIToolbar;
    }
}
