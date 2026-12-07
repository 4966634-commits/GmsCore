package com.heytap.webview.extension.activity;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.fragment.WebExtFragment;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.aiunit.vision.q68;
import com.oplus.aiunit.vision.xfp;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "style", "", "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
final class BaseStyleFragment$open$1$1 extends Lambda implements Function3<Uri, String, Bundle, Unit> {
    final /* synthetic */ a $apiObject;
    final /* synthetic */ FragmentActivity $context;
    final /* synthetic */ BaseStyleFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseStyleFragment$open$1$1(a aVar, BaseStyleFragment baseStyleFragment, FragmentActivity fragmentActivity) {
        super(3);
        this.$apiObject = aVar;
        this.this$0 = baseStyleFragment;
        this.$context = fragmentActivity;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri, String str, Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        invoke2(uri, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Uri uri, @NotNull String style, @NotNull Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        q68 q68Var = q68.a;
        Class<? extends WebExtFragment> clsB = q68Var.b(style);
        if (clsB == null) {
            clsB = q68Var.a();
        }
        Class<? extends FragmentActivity> clsC = q68Var.c(clsB);
        if (!this.$apiObject.b("main", false)) {
            BaseStyleFragment baseStyleFragment = this.this$0;
            FragmentActivity context = this.$context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (baseStyleFragment.i0(clsC, context)) {
                WebExtFragment.a aVarC = new WebExtFragment.a().a(bundle).c(uri);
                FragmentActivity context2 = this.$context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                this.this$0.j0().push(aVarC.b(context2, clsB));
                return;
            }
        }
        xfp xfpVarA = new xfp().e(uri).a(bundle);
        if (clsC == null) {
            clsC = WebExtActivity.class;
        }
        xfp xfpVarC = xfpVarA.c(clsB, clsC);
        FragmentActivity context3 = this.$context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        xfpVarC.g(context3);
    }
}
