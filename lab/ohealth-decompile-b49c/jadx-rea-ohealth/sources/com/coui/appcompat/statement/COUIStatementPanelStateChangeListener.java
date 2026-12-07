package com.coui.appcompat.statement;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b`\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "PanelStatusTypeEnum", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public interface COUIStatementPanelStateChangeListener {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$PanelStatusTypeEnum;", "", "(Ljava/lang/String;I)V", "INIT", "NORMAL", "SMALL_LAND", "SPLIT_SCREEN", "MINI", "TINY", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum PanelStatusTypeEnum {
        INIT,
        NORMAL,
        SMALL_LAND,
        SPLIT_SCREEN,
        MINI,
        TINY
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$a;", "", "<init>", "()V", "Lcom/coui/component/responsiveui/unit/Dp;", "b", "Lcom/coui/component/responsiveui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/coui/component/responsiveui/unit/Dp;", "SCREN_DP_MINI_WIDTH", "c", "SCREN_DP_SPLIT_HEIGHT", "d", "getSCREN_DP_DEFAULT_HEIGHT", "SCREN_DP_DEFAULT_HEIGHT", "e", "getSCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT", "SCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCOUIStatementPanelStateChangeListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIStatementPanelStateChangeListener.kt\ncom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$Companion\n+ 2 Dp.kt\ncom/coui/component/responsiveui/unit/DpKt\n*L\n1#1,99:1\n57#2:100\n57#2:101\n57#2:102\n57#2:103\n*S KotlinDebug\n*F\n+ 1 COUIStatementPanelStateChangeListener.kt\ncom/coui/appcompat/statement/COUIStatementPanelStateChangeListener$Companion\n*L\n31#1:100\n34#1:101\n36#1:102\n39#1:103\n*E\n"})
    /* renamed from: com.coui.appcompat.statement.COUIStatementPanelStateChangeListener$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Dp SCREN_DP_MINI_WIDTH = new Dp(207);

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Dp SCREN_DP_SPLIT_HEIGHT = new Dp(600);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Dp SCREN_DP_DEFAULT_HEIGHT = new Dp(670);

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Dp SCREN_DP_SMALL_LAND_SINGLE_LINE_HEIGHT = new Dp(300);

        @NotNull
        public final Dp a() {
            return SCREN_DP_MINI_WIDTH;
        }

        @NotNull
        public final Dp b() {
            return SCREN_DP_SPLIT_HEIGHT;
        }
    }
}
