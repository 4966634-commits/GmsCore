package com.heytap.sporthealth.blib.helper;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/HCOUISwitchLoadingPreference;", "Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/preference/PreferenceViewHolder;", "holder", "", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlin/jvm/functions/Function2;)V", "success", "o", "(Z)V", "", "value", "t", "Ljava/lang/String;", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "iconUrl", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferenceDSL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/HCOUISwitchLoadingPreference\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,1524:1\n256#2,2:1525\n200#3:1527\n*S KotlinDebug\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/HCOUISwitchLoadingPreference\n*L\n1404#1:1525,2\n1418#1:1527\n*E\n"})
/* loaded from: classes10.dex */
public final class HCOUISwitchLoadingPreference extends COUISwitchLoadingPreference {

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public String iconUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HCOUISwitchLoadingPreference(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setPersistent(false);
    }

    public static final boolean n(HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Function2 function2, Preference preference) {
        Context context = hCOUISwitchLoadingPreference.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        Intrinsics.checkNotNull(appCompatActivity);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new HCOUISwitchLoadingPreference$onClickSuspend$1$1(function2, hCOUISwitchLoadingPreference, null), 3, null);
        return true;
    }

    public static final void p(HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, boolean z) {
        hCOUISwitchLoadingPreference.j();
        if (z) {
            return;
        }
        hCOUISwitchLoadingPreference.setChecked(!hCOUISwitchLoadingPreference.isChecked());
    }

    public final void m(@NotNull final Function2<? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.kl8
            @Override // androidx.preference.Preference.OnPreferenceClickListener
            public final boolean onPreferenceClick(Preference preference) {
                return HCOUISwitchLoadingPreference.n(this.a, action, preference);
            }
        });
    }

    public final void o(final boolean success) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jl8
            @Override // java.lang.Runnable
            public final void run() {
                HCOUISwitchLoadingPreference.p(this.i, success);
            }
        });
    }

    @Override // com.coui.appcompat.preference.COUISwitchLoadingPreference, androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    public void onBindViewHolder(@NotNull PreferenceViewHolder holder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder);
        String str = this.iconUrl;
        if (str != null) {
            View viewFindViewById = holder.findViewById(R.id.icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            ImageView imageView = (ImageView) viewFindViewById;
            imageView.setVisibility(0);
            imageView.setMinimumWidth(w0h.b(36.0f));
            imageView.setMinimumHeight(imageView.getMinimumWidth());
            com.bumptech.glide.a.u(holder.itemView).x(str).e0(getIcon()).I0(imageView);
        }
    }
}
