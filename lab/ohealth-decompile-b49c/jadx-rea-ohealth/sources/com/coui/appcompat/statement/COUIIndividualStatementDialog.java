package com.coui.appcompat.statement;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.support.statement.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 '2\u00020\u0001:\u0002()J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/coui/appcompat/statement/COUIIndividualStatementDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "Landroid/content/res/Configuration;", "configuration", "", "d", "(Landroid/content/res/Configuration;)Z", "isInSmallLand", "", "e", "(Z)V", "f", "(Landroid/content/res/Configuration;)V", "onAttachedToWindow", "()V", "updateLayoutWhileConfigChange", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/button/COUIButton;", "bottomButton", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "exitButton", "Landroid/widget/LinearLayout;", "k", "Landroid/widget/LinearLayout;", "smallLandButtonLayout", CmcdData.STREAM_TYPE_LIVE, "Z", CmcdData.OBJECT_TYPE_MANIFEST, "isInSmallPortrait", "Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$b;", "onButtonClickListener", "Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$b;", "getOnButtonClickListener", "()Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$b;", "setOnButtonClickListener", "(Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$b;)V", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIIndividualStatementDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIIndividualStatementDialog.kt\ncom/coui/appcompat/statement/COUIIndividualStatementDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1864#2,3:385\n*S KotlinDebug\n*F\n+ 1 COUIIndividualStatementDialog.kt\ncom/coui/appcompat/statement/COUIIndividualStatementDialog\n*L\n298#1:385,3\n*E\n"})
/* loaded from: classes9.dex */
public class COUIIndividualStatementDialog extends COUIBottomSheetDialog {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public COUIButton bottomButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public TextView exitButton;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public LinearLayout smallLandButtonLayout;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isInSmallLand;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isInSmallPortrait;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/coui/appcompat/statement/COUIIndividualStatementDialog$b;", "", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface b {
    }

    public final boolean d(Configuration configuration) {
        return configuration.smallestScreenWidthDp < 480;
    }

    public final void e(boolean isInSmallLand) {
        this.exitButton.setVisibility(isInSmallLand ? 8 : 0);
        this.bottomButton.setVisibility(isInSmallLand ? 8 : 0);
        this.smallLandButtonLayout.setVisibility(isInSmallLand ? 0 : 8);
    }

    public final void f(Configuration configuration) {
        boolean z = false;
        boolean z2 = d(configuration) && !COUIPanelMultiWindowUtils.isPortrait(configuration);
        if (this.isInSmallLand != z2) {
            this.isInSmallLand = z2;
            e(z2);
        }
        if (d(configuration) && COUIPanelMultiWindowUtils.isPortrait(configuration)) {
            z = true;
        }
        if (this.isInSmallPortrait != z) {
            this.isInSmallPortrait = z;
            COUIButton cOUIButton = this.bottomButton;
            ViewGroup.LayoutParams layoutParams = cOUIButton.getLayoutParams();
            layoutParams.width = this.isInSmallPortrait ? cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_button_width) : cOUIButton.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_component_statement_large_button_width);
            cOUIButton.setLayoutParams(layoutParams);
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        Configuration configuration = getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        f(configuration);
    }

    public final void setOnButtonClickListener(@Nullable b bVar) {
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    public void updateLayoutWhileConfigChange(@NotNull Configuration configuration) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.updateLayoutWhileConfigChange(configuration);
        f(configuration);
    }
}
