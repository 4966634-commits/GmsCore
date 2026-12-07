package com.heytap.sporthealth.blib.helper;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUIPreference;
import com.heytap.health.ui.R$layout;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/HCOUIPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "", "useImageView", "<init>", "(Landroid/content/Context;Z)V", "Landroidx/preference/PreferenceViewHolder;", "holder", "", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "", "value", "Z", "Ljava/lang/String;", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "iconUrl", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferenceDSL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/HCOUIPreference\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1524:1\n256#2,2:1525\n*S KotlinDebug\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/HCOUIPreference\n*L\n1309#1:1525,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HCOUIPreference extends COUIPreference {

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public String iconUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HCOUIPreference(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            setLayoutResource(R$layout.lib_ui_health_big_padding_image_view_preference);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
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
