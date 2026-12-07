package com.coui.appcompat.statement;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.statement.COUIStatementPanelStateChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 )2\u00020\u0001:\u0003*+,J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog;", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "Landroid/content/res/Configuration;", "configuration", "", "e", "(Landroid/content/res/Configuration;)V", "Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;", "enumType", "d", "(Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;Landroid/content/res/Configuration;)V", "updateLayoutWhileConfigChange", "", "isShowInMaxHeight", "setIsShowInMaxHeight", "(Z)V", "show", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "isFullPage", "", "j", "I", "oldScreenWidthDp", "k", "oldScreenHeightDp", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$c;", "itemClickListener", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$c;", "getItemClickListener", "()Lcom/coui/appcompat/statement/COUIUserStatementDialog$c;", "setItemClickListener", "(Lcom/coui/appcompat/statement/COUIUserStatementDialog$c;)V", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$b;", "onButtonClickListener", "Lcom/coui/appcompat/statement/COUIUserStatementDialog$b;", "getOnButtonClickListener", "()Lcom/coui/appcompat/statement/COUIUserStatementDialog$b;", "setOnButtonClickListener", "(Lcom/coui/appcompat/statement/COUIUserStatementDialog$b;)V", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public class COUIUserStatementDialog extends COUIBottomSheetDialog {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isFullPage;

    /* renamed from: j, reason: from kotlin metadata */
    public int oldScreenWidthDp;

    /* renamed from: k, reason: from kotlin metadata */
    public int oldScreenHeightDp;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$b;", "", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface b {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/coui/appcompat/statement/COUIUserStatementDialog$c;", "", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface c {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.values().length];
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SMALL_LAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SPLIT_SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.TINY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum enumType, Configuration configuration) {
        int i = d.$EnumSwitchMapping$0[enumType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i == 4) {
            throw null;
        }
        throw null;
    }

    public final void e(Configuration configuration) {
        if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp) && configuration.screenWidthDp < COUIStatementPanelStateChangeListener.INSTANCE.a().getValue()) {
            d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.TINY, configuration);
            return;
        }
        if (!this.isFullPage) {
            d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.MINI, configuration);
            return;
        }
        if (!COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext())) && configuration.orientation == 2) {
            int i = configuration.screenLayout;
            if ((i & 15) == 2 && (i & 48) == 32) {
                super.setIsShowInMaxHeight(this.isFullPage);
                setIsInTinyScreen(false, false);
                d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SMALL_LAND, configuration);
                return;
            }
        }
        if (configuration.screenHeightDp <= COUIStatementPanelStateChangeListener.INSTANCE.b().getValue()) {
            super.setIsShowInMaxHeight(this.isFullPage);
            setIsInTinyScreen(false, false);
            d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.SPLIT_SCREEN, configuration);
        } else {
            super.setIsShowInMaxHeight(this.isFullPage);
            setIsInTinyScreen(false, false);
            d(COUIStatementPanelStateChangeListener.PanelStatusTypeEnum.NORMAL, configuration);
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    @Deprecated
    public void setIsShowInMaxHeight(boolean isShowInMaxHeight) {
        super.setIsShowInMaxHeight(isShowInMaxHeight);
        this.isFullPage = isShowInMaxHeight;
    }

    public final void setItemClickListener(@Nullable c cVar) {
    }

    public final void setOnButtonClickListener(@Nullable b bVar) {
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        if (COUIResponsiveUtils.isSmallScreenDp(getContext().getResources().getConfiguration().screenWidthDp) && getContext().getResources().getConfiguration().screenWidthDp < COUIStatementPanelStateChangeListener.INSTANCE.a().getValue()) {
            setIsInTinyScreen(true, false);
            super.setIsShowInMaxHeight(true);
        }
        super.show();
        Configuration configuration = getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        e(configuration);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog
    public void updateLayoutWhileConfigChange(@NotNull Configuration configuration) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super.updateLayoutWhileConfigChange(configuration);
        if (getContext().getResources().getConfiguration().screenWidthDp == configuration.screenWidthDp) {
            int i = getContext().getResources().getConfiguration().screenHeightDp;
            int i2 = configuration.screenHeightDp;
            if (i == i2) {
                int i3 = configuration.screenWidthDp;
                if (i3 == this.oldScreenWidthDp && i2 == this.oldScreenHeightDp) {
                    return;
                }
                this.oldScreenWidthDp = i3;
                this.oldScreenHeightDp = i2;
                e(configuration);
            }
        }
    }
}
