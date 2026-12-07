package com.coui.component.responsiveui.window;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WindowHeightSizeClass {

    @JvmField
    @NotNull
    public static final WindowHeightSizeClass Compact;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final WindowHeightSizeClass Expanded;

    @JvmField
    @NotNull
    public static final WindowHeightSizeClass Medium;
    public static final boolean b;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String value;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0010J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass$Companion;", "", "()V", "Compact", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "DEBUG", "", "Expanded", "Medium", "TAG", "", "fromHeight", "context", "Landroid/content/Context;", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "Lcom/coui/component/responsiveui/unit/Dp;", "heightDp", "", "_hide_fromHeight", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmName(name = "_hide_fromHeight")
        @NotNull
        public final WindowHeightSizeClass _hide_fromHeight(float heightDp) {
            return heightDp < Breakpoints.BP_MEDIUM_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Compact : heightDp < Breakpoints.BP_EXPANDED_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Medium : WindowHeightSizeClass.Expanded;
        }

        @NotNull
        public final WindowHeightSizeClass fromHeight(@NotNull Dp height) {
            Intrinsics.checkNotNullParameter(height, "height");
            if (WindowHeightSizeClass.b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + height);
            }
            if (height.getValue() >= 0.0f) {
                return _hide_fromHeight(height.getValue());
            }
            Log.e("WindowHeightSizeClass", "height :" + height.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowHeightSizeClass.Compact;
        }

        public Companion() {
        }

        @NotNull
        public final WindowHeightSizeClass fromHeight(@NotNull Context context, int height) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (WindowHeightSizeClass.b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + height + " pixel");
            }
            if (height < 0) {
                Log.e("WindowHeightSizeClass", "height :" + height + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
                return WindowHeightSizeClass.Compact;
            }
            return _hide_fromHeight(height / context.getResources().getDisplayMetrics().density);
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowHeightSizeClass("Compact");
        Medium = new WindowHeightSizeClass("Medium");
        Expanded = new WindowHeightSizeClass("Expanded");
    }

    public WindowHeightSizeClass(String str) {
        this.value = str;
    }

    @NotNull
    public String toString() {
        return this.value + " window base-height";
    }
}
